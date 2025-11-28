package com.bdqn.points_test.controller;

import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.service.LoginService;
import com.bdqn.points_test.service.UsersService;
import com.bdqn.points_test.service.impl.UsersServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/LoginApi")
public class LoginControllerApi {

    @Autowired
    private LoginService loginService;
    private UsersEntity usersEntity;
    @Autowired
    private UsersService usersService;

    public Object userAdd(){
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
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            @RequestParam("captcha") String userCaptcha,
            HttpSession session) {

        Map<String, Object> response = new HashMap<>();

        // 1. 验证验证码
        String sessionCaptcha = (String) session.getAttribute("captcha");
        if (sessionCaptcha == null || !sessionCaptcha.equalsIgnoreCase(userCaptcha)) {
            response.put("success", false);
            response.put("message", "验证码错误");
            return ResponseEntity.ok(response);
        }

        // 2. 验证用户名密码
        UsersEntity user = loginService.loginUser(username, password);
        if (user != null) {
            // 只存储必要信息到session
            session.setAttribute("user", user);
            session.setAttribute("currentUser", user.getUsername());
            session.setAttribute("userId", user.getUser_id());
            session.setAttribute("userType", user.getUserType());

            response.put("success", true);
            response.put("redirectUrl", "/my");
        } else {
            response.put("success", false);
            response.put("message", "用户名或密码错误");
        }

        session.removeAttribute("captcha");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/currentUser")
    public ResponseEntity<Map<String, Object>> getCurrentUser(HttpSession session) {
        String username = (String) session.getAttribute("currentUser");
        if (username != null) {
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("user",session.getAttribute("user"));
            userInfo.put("username", username);
            userInfo.put("id", session.getAttribute("userId"));
            userInfo.put("userType", session.getAttribute("userType"));
            return ResponseEntity.ok(userInfo);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout(HttpSession session) {
        session.invalidate();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/captcha")
    public ResponseEntity<Map<String, String>> generateCaptcha(HttpSession session) {
        String captcha = generateRandomCaptcha();
        session.setAttribute("captcha", captcha);

        Map<String, String> response = new HashMap<>();
        response.put("captcha", captcha);
        return ResponseEntity.ok(response);
    }

    private String generateRandomCaptcha() {
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghjkmnpqrstuvwxyz1234567890";
        StringBuilder captcha = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 4; i++) {
            captcha.append(chars.charAt(random.nextInt(chars.length())));
        }
        return captcha.toString();
    }
    @PostMapping("/getUsertype")
    public Map<String, Object> getUsertype(@RequestParam("username") String username) {
        Map<String, Object> response = new HashMap<>();
        int usertype = loginService.getUsertype(username);
        response.put("usertype", usertype);
        return response;
    }
}