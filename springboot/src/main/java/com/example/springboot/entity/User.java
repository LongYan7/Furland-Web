package com.example.springboot.entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;

@Data

public class User {
    // 这里的要和数据库类型一一对应
    private String id;
    @Setter
    @Getter
    private String username;
    @Setter
    @Getter
    private String QQ;
    @Setter
    @Getter
    private String email;
    @Setter
    @Getter
    private String UUID;
    @Setter
    @Getter
    private String password;
    @Setter
    @Getter
    private String gender;
    @Setter
    @Getter
    private Date birthdayDate;
    @Setter
    @Getter
    private Integer isAdmin;
    @Setter
    @Getter
    private Integer isBanned;
    @Setter
    @Getter
    private Integer isDestoryed;
    @Setter
    @Getter
    private Date createdDate;
    @Setter
    @Getter
    private Date lastLoginDate;

}
