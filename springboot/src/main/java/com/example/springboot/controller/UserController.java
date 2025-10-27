package com.example.springboot.controller;

import com.example.springboot.common.Result;
import com.example.springboot.controller.request.UserLoginRequest;
import com.example.springboot.controller.request.UserPageRequest;
import com.example.springboot.entity.User;
import com.example.springboot.entity.DTO.UserDTO;
import com.example.springboot.exception.ServiceException;
import com.example.springboot.service.IUserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// 后端解决跨域报错，输入下面注解
@CrossOrigin
@RestController
@RequestMapping("/user") // 给这个接口一个统一前缀，防止网页在请求时在SpringbootApplication和这个Controller里不知道调用哪个
public class UserController {

    @Resource
    IUserService userService;

    @PostMapping("/add")
    public Result save(@RequestBody User user) {
        userService.save(user);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody User user) {
        userService.update(user);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        userService.delete(id);
        return Result.success();
    }

    @GetMapping("/{id}") // 二级前缀
    public Result getById(@PathVariable Integer id) {
        User user = userService.getById(id);
        return Result.success(user);
    }

    // 前端首先调用这个端口，转到UserService
    @GetMapping("/list") // 二级前缀
    public Result list() {
        List<User> users = userService.list();
        return Result.success(users);
    }

    @GetMapping("/page") // 二级前缀
    public Result page(UserPageRequest userPageRequest) {
        return Result.success(userService.page(userPageRequest));
    }

    @GetMapping("/uuid/{UUID}")
    public Result getByUUID(@PathVariable String UUID) {
        UserDTO user = userService.getByUUID(UUID);
        return Result.success(user);
    }

    @PostMapping("/login")
    public Result loginInUsername(@RequestBody UserLoginRequest userLoginRequest) {
        try {
            UserDTO userDTO = userService.loginInUsername(userLoginRequest.getUsername(), userLoginRequest.getPassword());
            return Result.success(userDTO);
        }catch (ServiceException e){
            return Result.error(e.getMessage());
        }
    }
}
