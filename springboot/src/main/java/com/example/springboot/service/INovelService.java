package com.example.springboot.service;

import com.example.springboot.controller.request.BaseRequest;
import com.example.springboot.entity.DTO.NovelDTO;
import com.example.springboot.entity.Novel;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface INovelService {

    List<Novel> listNovels();
    List<NovelDTO>listNovelsWithTags();

    PageInfo<Novel> page(BaseRequest baseRequest);

    void save(Novel novel);

    Novel getById(Integer id);

    void update(Novel novel);

    void delete(Integer id);
}
