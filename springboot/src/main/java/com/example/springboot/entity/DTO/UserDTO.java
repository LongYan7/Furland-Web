package com.example.springboot.entity.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;

@Data
public class UserDTO {
    @Setter
    @Getter
    private Integer id;
    @Setter
    @Getter
    private String Username;
    @Setter
    @Getter
    private String UUID;
    @Setter
    @Getter
    private String QQ;
    @Setter
    @Getter
    private String Email;
    @Setter
    @Getter
    private Date BirthdayDate;
    @Setter
    @Getter
    private Integer IsAdmin;
    @Setter
    @Getter
    private Integer IsBanned;
    @Setter
    @Getter
    private Integer IsDestoryed;
}
