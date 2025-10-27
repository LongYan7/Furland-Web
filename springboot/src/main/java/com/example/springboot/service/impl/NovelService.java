package com.example.springboot.service.impl;

import com.example.springboot.controller.request.BaseRequest;
import com.example.springboot.entity.DTO.NovelDTO;
import com.example.springboot.entity.Novel;
import com.example.springboot.mapper.NovelMapper;
import com.example.springboot.service.INovelService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NovelService implements INovelService {

    @Resource
    NovelMapper novelMapper;

    @Override
    public List<Novel> listNovels() {
        // 这里要做try catch处理
        return novelMapper.listNovels();
    }

    @Override
    public List<NovelDTO> listNovelsWithTags() {
        return novelMapper.listNovelsWithTags();
    }

    @Override
    public PageInfo<Novel> page(BaseRequest baseRequest) {
        PageHelper.startPage(baseRequest.getPageNum(), baseRequest.getPageSize());
        List<Novel> admins = novelMapper.listByCondition(baseRequest);
        return new PageInfo<>(admins);
    }

    @Override
    public void save(Novel novel) {
        novelMapper.save(novel);
    }

    @Override
    public Novel getById(Integer id) {
        return novelMapper.getById(id);
    }

    @Override
    public void update(Novel admin) {
        novelMapper.updateById(admin);
    }

    @Override
    public void delete(Integer id) {
        novelMapper.deleteById(id);
    }

}
