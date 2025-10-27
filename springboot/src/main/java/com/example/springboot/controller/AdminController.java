package com.example.springboot.controller;

import com.example.springboot.common.Result;
import com.example.springboot.controller.request.AdminPageRequest;
import com.example.springboot.entity.Admin;
import com.example.springboot.service.IAdminService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// 后端解决跨域报错，输入下面注解
@CrossOrigin
@RestController
@RequestMapping("/admin") // 给这个接口一个统一前缀，防止网页在请求时在SpringbootApplication和这个Controller里不知道调用哪个
public class AdminController {

    @Resource
    IAdminService adminService;

    @PostMapping("/add")
    public Result save(@RequestBody Admin admin) {
        adminService.save(admin);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Admin admin) {
        adminService.update(admin);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        adminService.delete(id);
        return Result.success();
    }

    @GetMapping("/{id}") // 二级前缀
    public Result getById(@PathVariable Integer id) {
        Admin admin = adminService.getById(id);
        return Result.success(admin);
    }

    // 前端首先调用这个端口，转到AdminService
    @GetMapping("/list") // 二级前缀
    public Result list() {
        List<Admin> admins = adminService.list();
        return Result.success(admins);
    }

    @GetMapping("/page") // 二级前缀
    public Result page(AdminPageRequest adminPageRequest) {
        return Result.success(adminService.page(adminPageRequest));
    }
}
