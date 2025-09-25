package com.vibesphere.repository;

import com.vibesphere.model.Mocha;
import com.vibesphere.model.Vibe;
import com.vibesphere.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface MochaRepository extends JpaRepository<Mocha, Long> {
    Optional<Mocha> findByVibeAndUser(Vibe vibe, User user);
    List<Mocha> findByVibe(Vibe vibe);
}
