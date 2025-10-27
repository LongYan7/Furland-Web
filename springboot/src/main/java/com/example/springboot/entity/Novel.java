package com.example.springboot.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
public class Novel {
    private Integer id;
    @Setter
    @Getter
    private String novelID;
    private String title;
    private String route;
    private String status;

    private String tags;
}
