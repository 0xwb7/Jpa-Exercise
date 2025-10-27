package org.example.jpaexample.service;

import lombok.RequiredArgsConstructor;
import org.example.jpaexample.domain.Music;
import org.example.jpaexample.domain.Singer;
import org.example.jpaexample.dto.MusicInfoResponseDto;
import org.example.jpaexample.dto.MusicSaveRequestDto;
import org.example.jpaexample.repository.MusicRepository;
import org.example.jpaexample.repository.SingerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MusicService {

    private final MusicRepository musicRepository;
    private final SingerRepository singerRepository;

    @Transactional
    public MusicInfoResponseDto saveMusic(MusicSaveRequestDto musicSaveRequestDto) {
        Singer singer = singerRepository.findById(musicSaveRequestDto.getSingerId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 가수입니다."));

        Music music = Music.builder()
                .singer(singer)
                .title(musicSaveRequestDto.getTitle())
                .build();

        musicRepository.save(music);

        return MusicInfoResponseDto.from(music);
    }

    @Transactional(readOnly = true)
    public MusicInfoResponseDto getMusic(Long musicId) {
        Music music = musicRepository.findById(musicId)
                .orElseThrow(() -> new IllegalArgumentException("요청하신 음악 정보를 찾을 수 없습니다."));

        return MusicInfoResponseDto.from(music);
    }

    @Transactional
    public MusicInfoResponseDto updateMusic(Long musicId, MusicSaveRequestDto musicSaveRequestDto) {
        Music music = musicRepository.findById(musicId)
                .orElseThrow(() -> new IllegalArgumentException("요청하신 음악 정보를 찾을 수 없습니다."));

        Singer singer = singerRepository.findById(musicSaveRequestDto.getSingerId())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 가수입니다."));

        music.update(musicSaveRequestDto.getTitle(), singer);

        return MusicInfoResponseDto.from(music);
    }

    @Transactional
    public void deleteMusic(Long musicId) {
        musicRepository.deleteById(musicId);
    }

    @Transactional(readOnly = true)
    public List<MusicInfoResponseDto> getAllMusic() {
        return musicRepository.findAll()
                .stream()
                .map(MusicInfoResponseDto::from)
                .toList();
    }
}
