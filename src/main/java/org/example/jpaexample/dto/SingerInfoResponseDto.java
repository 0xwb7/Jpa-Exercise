package org.example.jpaexample.dto;

import lombok.Builder;
import lombok.Getter;
import org.example.jpaexample.domain.Singer;

@Builder
@Getter
public class SingerInfoResponseDto {
    private Long id;
    private String name;
    private int debutYear;

    public static SingerInfoResponseDto from(Singer singer) {
        return SingerInfoResponseDto.builder()
                .id(singer.getId())
                .name(singer.getName())
                .debutYear(singer.getDebutYear())
                .build();
    }
}
