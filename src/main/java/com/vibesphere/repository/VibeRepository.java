package com.vibesphere.repository;

import com.vibesphere.model.Vibe;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VibeRepository extends JpaRepository<Vibe, Long> {
    List<Vibe> findAllByOrderByCreatedAtDesc();
}
