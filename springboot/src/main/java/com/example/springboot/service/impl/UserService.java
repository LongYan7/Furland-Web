package com.example.springboot.service.impl;

import com.example.springboot.controller.request.BaseRequest;
import com.example.springboot.controller.request.UserPageRequest;
import com.example.springboot.entity.DTO.UserDTO;
import com.example.springboot.entity.User;
import com.example.springboot.exception.ServiceException;
import com.example.springboot.mapper.UserMapper;
import com.example.springboot.service.IUserService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.naming.ServiceUnavailableException;
import java.util.List;

@Service
public class UserService implements IUserService {

    @Resource
    UserMapper userMapper;

    // 从UserController那边，继续转到UserMapper去
    @Override
    public List<User> list() {
        return userMapper.list();
    }

    @Override
    public PageInfo<User> page(BaseRequest baseRequest) {
        PageHelper.startPage(baseRequest.getPageNum(), baseRequest.getPageSize());
        List<User> users = userMapper.listByCondition(baseRequest);
        return new PageInfo<>(users);
    }

    @Override
    public void save(User user) {
        userMapper.save(user);
    }

    @Override
    public User getById(Integer id) {
        return userMapper.getById(id);
    }

    @Override
    public void update(User user) {
        userMapper.updateById(user);
    }

    @Override
    public void delete(Integer id) {
        userMapper.deleteById(id);
    }

    @Override
    public UserDTO getByUUID(String UUID) { return userMapper.getByUUID(UUID); }

    public UserDTO loginInUsername(String username, String password) {
        User user = userMapper.getByUsername(username);

        System.out.println("获取到的用户名:" + username + ", 获取到的密码:" + password);

        if(user == null) {
            throw new ServiceException("用户名不存在！");
        }
        if(!password.equals(user.getPassword())) {
            throw new ServiceException("密码错误！");
        }
        UserDTO userDTO = new UserDTO();
        // 这里看能不能改改
        //BeanUtils.copyProperties(user, userDTO);
        userDTO.setUsername(username);
        userDTO.setUUID(user.getUUID());
        userDTO.setId(Integer.parseInt(user.getId()));
        userDTO.setQQ(user.getQQ());
        userDTO.setEmail(user.getEmail());
        userDTO.setBirthdayDate(user.getBirthdayDate());
        userDTO.setIsAdmin(user.getIsAdmin());
        userDTO.setIsBanned(user.getIsBanned());
        userDTO.setIsDestoryed(user.getIsDestoryed());
        
        System.out.println("返回的用户名:" + userDTO.getUsername() + ", 返回的UUID:" + user.getUUID());

        return userDTO;
    }
}
