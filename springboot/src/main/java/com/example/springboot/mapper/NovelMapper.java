package com.example.springboot.mapper;


import com.example.springboot.controller.request.BaseRequest;
import com.example.springboot.entity.Novel;
import com.example.springboot.entity.DTO.NovelDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

// 操作数据库
@Mapper
public interface NovelMapper {
    List<Novel> listNovels();
    // DTO - tags
    List<NovelDTO> listNovelsWithTags();

    List<Novel> listByCondition(BaseRequest baseRequest);

    void save(Novel novel);

    Novel getById(Integer id);

    void updateById(Novel admin);

    void deleteById(Integer id);
}
