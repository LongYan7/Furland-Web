package com.example.springboot.entity.DTO;

import lombok.Data;

import java.util.List;

@Data
public class NovelDTO {
    private Integer id;
    private String NovelID;
    private String Title;
    private String Route;
    private String Status;

    private String Tags;
}
