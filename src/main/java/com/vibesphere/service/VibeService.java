package com.vibesphere.service;

import com.vibesphere.model.*;
import com.vibesphere.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VibeService {
    private final VibeRepository vibeRepository;
    private final CommentRepository commentRepository;
    private final MochaRepository mochaRepository;

    public VibeService(VibeRepository vr, CommentRepository cr, MochaRepository mr){
        this.vibeRepository = vr; this.commentRepository = cr; this.mochaRepository = mr;
    }

    public Vibe save(Vibe v){ return vibeRepository.save(v); }

    public List<Vibe> allVibes(){ return vibeRepository.findAllByOrderByCreatedAtDesc(); }

    public Comment addComment(Vibe vibe, User user, String text){
        Comment c = new Comment();
        c.setVibe(vibe); c.setAuthor(user); c.setText(text);
        return commentRepository.save(c);
    }

    public boolean toggleMocha(Vibe vibe, User user){
        var existing = mochaRepository.findByVibeAndUser(vibe, user);
        if(existing.isPresent()){
            mochaRepository.delete(existing.get());
            return false;
        } else {
            Mocha m = new Mocha();
            m.setVibe(vibe); m.setUser(user);
            mochaRepository.save(m);
            return true;
        }
    }

    public long countMochas(Vibe vibe){
        return mochaRepository.findByVibe(vibe).size();
    }
}
