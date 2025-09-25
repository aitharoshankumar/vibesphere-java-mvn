package com.vibesphere.controller;

import com.vibesphere.model.User;
import com.vibesphere.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProfileController {
    private final UserRepository userRepository;
    public ProfileController(UserRepository userRepository){ this.userRepository = userRepository; }

    @GetMapping("/my-sphere/{username}")
    public String profile(@PathVariable String username, Model model){
        User user = userRepository.findByUsername(username).orElse(null);
        model.addAttribute("userProfile", user);
        return "my_sphere";
    }
}
We will add an AJAX controller for mocha/comment operations.

src/main/java/com/vibesphere/controller/ApiController.java

package com.vibesphere.controller;

import com.vibesphere.model.*;
import com.vibesphere.repository.*;
import com.vibesphere.service.VibeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final VibeRepository vibeRepo;
    private final UserRepository userRepo;
    private final VibeService vibeService;
    private final CommentRepository commentRepo;

    public ApiController(VibeRepository vr, UserRepository ur, VibeService vs, CommentRepository cr){
        this.vibeRepo = vr; this.userRepo = ur; this.vibeService = vs; this.commentRepo = cr;
    }

    @PostMapping("/vibe/{id}/mocha")
    public ResponseEntity<?> toggleMocha(@PathVariable Long id, @AuthenticationPrincipal org.springframework.security.core.userdetails.User principal){
        var vibe = vibeRepo.findById(id).orElseThrow();
        var user = userRepo.findByUsername(principal.getUsername()).orElseThrow();
        boolean now = vibeService.toggleMocha(vibe, user);
        long count = vibeService.countMochas(vibe);
        return ResponseEntity.ok().body(new java.util.HashMap<String,Object>() {{
           put("mocha", now);
           put("count", count);
        }});
    }

    @PostMapping("/vibe/{id}/comment")
    public ResponseEntity<?> addComment(@PathVariable Long id, @RequestParam String text, @AuthenticationPrincipal org.springframework.security.core.userdetails.User principal){
        var vibe = vibeRepo.findById(id).orElseThrow();
        var user = userRepo.findByUsername(principal.getUsername()).orElseThrow();
        Comment c = vibeService.addComment(vibe, user, text);
        return ResponseEntity.ok().body(c);
    }
}