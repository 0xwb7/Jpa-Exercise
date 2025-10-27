package org.example.jpaexample.service;

import lombok.RequiredArgsConstructor;
import org.example.jpaexample.domain.Singer;
import org.example.jpaexample.dto.SingerInfoResponseDto;
import org.example.jpaexample.dto.SingerSaveRequestDto;
import org.example.jpaexample.repository.SingerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SingerService {

    private final SingerRepository singerRepository;

    @Transactional
    public SingerInfoResponseDto saveSinger(SingerSaveRequestDto singerSaveRequestDto) {
        Singer singer = Singer.builder()
                .name(singerSaveRequestDto.getName())
                .debutYear(singerSaveRequestDto.getDebutYear())
                .build();

        singerRepository.save(singer);

        return SingerInfoResponseDto.from(singer);
    }

    @Transactional
    public void deleteSinger(Long singerId) {
        singerRepository.deleteById(singerId);
    }
}
