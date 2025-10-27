package com.example.springboot.mapper;

import com.example.springboot.controller.request.BaseRequest;
import com.example.springboot.controller.request.UserPageRequest;
import com.example.springboot.entity.DTO.UserDTO;
import com.example.springboot.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

// 操作数据库
@Mapper
public interface UserMapper {
    // 通过SQL语句，获得数据返回给 UserService -> UserController -> 前端
    // @Select("select * from user")
    List<User> list();

    // @Select("select * from user where name like concat('%', #{ name }, '%') and uuid like concat('%', #{ uuid }, '%')")
    List<User> listByCondition(BaseRequest baseRequest);

    void save(User user);

    User getById(Integer id);

    void updateById(User user);

    void deleteById(Integer id);

    UserDTO getByUUID(String uuid);

    User getByUsername(String username);
}
