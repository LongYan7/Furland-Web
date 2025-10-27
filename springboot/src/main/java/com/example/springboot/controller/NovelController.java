package com.example.springboot.controller;

import com.example.springboot.common.Result;
import com.example.springboot.entity.DTO.NovelDTO;
import com.example.springboot.entity.Novel;
import com.example.springboot.service.INovelService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// 后端解决跨域报错，输入下面注解
@CrossOrigin
@RestController
@RequestMapping("/novel") // 给这个接口一个统一前缀，防止网页在请求时在SpringbootApplication和这个Controller里不知道调用哪个
public class NovelController {

    @Resource
    INovelService novelService;

    @PostMapping("/add")
    public Result save(@RequestBody Novel novel) {
        novelService.save(novel);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Novel novel) {
        novelService.update(novel);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        novelService.delete(id);
        return Result.success();
    }

    @GetMapping("/{id}") // 二级前缀
    public Result getById(@PathVariable Integer id) {
        Novel novel = novelService.getById(id);
        return Result.success(novel);
    }

    @GetMapping("/list") // 二级前缀
    public Result listNovels() {
        List<Novel> novels = novelService.listNovels();
        return Result.success(novels);
    }

    @GetMapping("/list-with-tags")
    public Result listNovelsWithTags() {
        List<NovelDTO> novels = novelService.listNovelsWithTags();
        return Result.success(novels);
    }
}
