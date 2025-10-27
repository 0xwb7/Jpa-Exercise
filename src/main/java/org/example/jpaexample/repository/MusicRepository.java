package org.example.jpaexample.repository;

import org.example.jpaexample.domain.Music;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MusicRepository extends JpaRepository<Music, Long> {
}
