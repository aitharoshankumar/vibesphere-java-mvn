package com.vibesphere.controller;

import com.vibesphere.model.User;
import com.vibesphere.service.S3Service;
import com.vibesphere.service.UserService;
import com.vibesphere.util.FileUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class AuthController {
    private final UserService userService;
    private final S3Service s3;

    public AuthController(UserService userService, S3Service s3) {
        this.userService = userService;
        this.s3 = s3;
    }

    @GetMapping("/register")
    public String showRegister(Model m){ m.addAttribute("user", new User()); return "register"; }

    @PostMapping("/register")
    public String register(@ModelAttribute User user,
                           @RequestParam("profilePic") MultipartFile profilePic,
                           @RequestParam("banner") MultipartFile banner,
                           Model model) throws Exception {
        // basic checks
        if(userService.findByUsername(user.getUsername()) != null){
            model.addAttribute("error","Username already exists");
            return "register";
        }
        // upload profile and banner to S3 if present
        if(profilePic != null && !profilePic.isEmpty()){
            String url = s3.uploadFile("profiles", profilePic.getOriginalFilename(), profilePic.getInputStream(), profilePic.getSize(), profilePic.getContentType());
            user.setProfilePicUrl(url);
        }
        if(banner != null && !banner.isEmpty()){
            String url = s3.uploadFile("banners", banner.getOriginalFilename(), banner.getInputStream(), banner.getSize(), banner.getContentType());
            user.setBannerUrl(url);
        }

        userService.register(user);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage(){ return "login"; }
}