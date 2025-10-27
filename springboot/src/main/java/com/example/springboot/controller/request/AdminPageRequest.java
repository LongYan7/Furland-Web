package com.example.springboot.controller.request;

import lombok.Data;

// 一定要记得写 @Data 注解，不然SQL语句取不到数据
@Data
public class AdminPageRequest extends BaseRequest{
    private String name;
    private String phone;
    private String email;
}
