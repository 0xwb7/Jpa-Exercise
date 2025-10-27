package org.example.jpaexample.controller;

import lombok.RequiredArgsConstructor;
import org.example.jpaexample.dto.MusicInfoResponseDto;
import org.example.jpaexample.dto.MusicSaveRequestDto;
import org.example.jpaexample.service.MusicService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/musics")
public class MusicController {

    private final MusicService musicService;

    @PostMapping
    public ResponseEntity<MusicInfoResponseDto> saveMusic(@RequestBody MusicSaveRequestDto musicSaveRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(musicService.saveMusic(musicSaveRequestDto));
    }

    @GetMapping("/{musicId}")
    public ResponseEntity<MusicInfoResponseDto> getMusic(@PathVariable Long musicId) {
        return ResponseEntity.status(HttpStatus.OK).body(musicService.getMusic(musicId));
    }

    @PatchMapping("/{musicId}")
    public ResponseEntity<?> updateMusic(@PathVariable Long musicId,
                                         @RequestBody MusicSaveRequestDto musicSaveRequestDto) {
        return ResponseEntity.status(HttpStatus.OK).body(musicService.updateMusic(musicId, musicSaveRequestDto));
    }

    @DeleteMapping("/{musicId}")
    public ResponseEntity<MusicInfoResponseDto> deleteMusic(@PathVariable Long musicId) {
        musicService.deleteMusic(musicId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping
    public ResponseEntity<List<MusicInfoResponseDto>> getAllMusic() {
        return ResponseEntity.status(HttpStatus.OK).body(musicService.getAllMusic());
    }
}
