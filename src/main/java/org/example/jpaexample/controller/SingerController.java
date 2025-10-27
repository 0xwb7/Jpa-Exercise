package org.example.jpaexample.controller;

import lombok.RequiredArgsConstructor;
import org.example.jpaexample.dto.SingerInfoResponseDto;
import org.example.jpaexample.dto.SingerSaveRequestDto;
import org.example.jpaexample.service.SingerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/singers")
public class SingerController {

    private final SingerService singerService;

    @PostMapping
    public ResponseEntity<SingerInfoResponseDto> saveSinger(@RequestBody SingerSaveRequestDto singerSaveRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(singerService.saveSinger(singerSaveRequestDto));
    }

    @DeleteMapping("/{singerId}")
    public ResponseEntity<SingerInfoResponseDto> deleteSingerById(@PathVariable Long singerId) {
        singerService.deleteSinger(singerId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
