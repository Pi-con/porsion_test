package com.bdqn.points_test.controller;

import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.service.UsersService;
import com.bdqn.points_test.util.AppConfig;
import com.bdqn.points_test.util.PageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户管理RestController用作数据传输
 * */
@RestController
@RequestMapping("/UsersApi")
public class UsersControllerApi {
    @Autowired
    UsersService usersService;
    PageUtil pageUtil = new PageUtil();
    @Resource
    private AppConfig appConfig;

    /**
     * 显示查询全部
     * @return
     */
    @RequestMapping("/UsersListAll")
    public Object ListAll(@RequestParam(defaultValue = "1") int offset){
        return usersService.getAll(offset,pageUtil.getPageSize());
    }


    /**
     * 添加功能
     * @param usersEntity
     * @return
     */
    @RequestMapping("/addUser")
    public Object addUser(@RequestBody UsersEntity usersEntity) {

        Map<String,Object> map = new HashMap<>();
        try {
            usersService.UserAdd(usersEntity);
            map.put("success",true);
            map.put("msg","添加成功");
        }catch (Exception e){
            map.put("success",false);
            map.put("msg","添加失败"+e.getMessage());
        }
        return map;
    }


    /**
     * 修改状态功能
     * @param usersEntity
     * @return
     */
    @RequestMapping("/UpStatus")
    public Object UpStatus(@RequestBody UsersEntity usersEntity){
        Map<String,Object> map = new HashMap<>();
        try {
            usersService.UserStatus(usersEntity);
            map.put("success",true);
            map.put("msg","修改成功");
        }catch (Exception e){
            map.put("success",false);
            map.put("msg","修改失败"+e.getMessage());
        }
        return map;
    }


}
