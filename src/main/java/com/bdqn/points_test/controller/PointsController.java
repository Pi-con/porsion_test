package com.bdqn.points_test.controller;

import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.service.UsersService;
import com.bdqn.points_test.util.PageUtil;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


/**
 * Controller  用作页面跳转链接
 * */


@Controller
public class PointsController {

    @Autowired
    private com.bdqn.points_test.service.PointsService pointsService;
    UsersService usersService;
    PageUtil pageUtil = new PageUtil();
    @RequestMapping("/")
    public String index() {
        return "login";
    }
    @RequestMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
    @RequestMapping("/distributing_points")
    public String distributing_points(Model model) {
        List<UsersEntity> username = pointsService.getUsername();
        model.addAttribute("usernameList",username);
        return "distributing_points";
    }
    @RequestMapping("/Edit_User")
    public String Edit_User() {
        return "Edit_User";
    }
    @RequestMapping("/my")
    public String my() {
        return "my";
    }
    @RequestMapping("/points")
    public String points(@RequestParam(required = false, defaultValue = "1") int offset, Model model) {
        int getSumPoints=pointsService.getTotalRecords();
        pageUtil.setSumRecording(getSumPoints);
        model.addAttribute("pages",pageUtil.getPages());
        model.addAttribute("offset",offset);
        return "points";
    }
    @RequestMapping("/transactions")
    public String transactions() {
        return "transactions";
    }
    @RequestMapping("/user_add")
    public String user_add() {
        return "user_add";
    }
    @RequestMapping("/users")
    public String users(Model model,@RequestParam(required = false, defaultValue = "1") int offset) {
        int getSumPoints=pointsService.getTotalRecords();
        pageUtil.setSumRecording(getSumPoints);
        model.addAttribute("pages",pageUtil.getPages());
        model.addAttribute("offset",offset);
        return "users";
    }
    @RequestMapping("/points_adjust")
    public String points_adjust(@RequestParam int user_id,@RequestParam int current_points, Model model) {
        model.addAttribute("current_points",current_points);
        System.out.println("当前积分："+current_points);
        model.addAttribute("user_id",user_id);
        return "points_adjust";
    }
    @RequestMapping("/transactions_exchange")
    public String transactions_exchange() {
        return "transactions_exchange";
    }
    @RequestMapping("/users_adjuts")
    public String users_adjuts(@RequestParam int user_id,Model model) {
        model.addAttribute("user_id",user_id);
        return "users_adjuts";
    }
}
