package com.example.loginregistersystem.controller;

import com.example.loginregistersystem.entity.User;
import com.example.loginregistersystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // 1. 登录页
    @GetMapping("/login")
    public String toLogin() {
        return "login";
    }

    // 2. 登录提交
    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam String captcha,
                          Model model) {
        if (!"8215".equals(captcha)) {
            model.addAttribute("error", "验证码错误");
            return "login";
        }
        User user = userService.findByUsernameAndPassword(username, password);
        if (user != null) {
            return "redirect:/users"; // 登录成功→用户管理页
        } else {
            model.addAttribute("error", "账号或密码错误");
            return "login";
        }
    }

    // 3. 注册页
    @GetMapping("/register")
    public String toRegister() {
        return "register";
    }

    // 4. 注册提交
    @PostMapping("/register")
    public String doRegister(User user) {
        userService.saveUser(user);
        return "redirect:/login"; // 注册成功→登录页
    }

    // 5. 用户管理页
    @GetMapping("/users")
    public String userList(Model model) {
        Page<User> users = userService.getUsersByPage(PageRequest.of(0, 10));
        model.addAttribute("users", users.getContent());
        return "index";
    }

    // 6. 新增用户页
    @GetMapping("/users/add")
    public String toAdd() {
        return "add";
    }

    // 7. 新增提交
    @PostMapping("/users/add")
    public String doAdd(User user) {
        userService.saveUser(user);
        return "redirect:/users"; // 新增成功→管理页
    }

    // 8. 编辑用户页
    @GetMapping("/users/edit/{id}")
    public String toEdit(@PathVariable Long id, Model model) {
        User user = userService.getUserById(id).orElse(new User());
        model.addAttribute("user", user);
        return "edit";
    }

    // 9. 编辑提交
    @PostMapping("/users/edit")
    public String doEdit(User user) {
        userService.saveUser(user);
        return "redirect:/users"; // 编辑成功→管理页
    }

    // 10. 删除用户
    @GetMapping("/users/delete/{id}")
    public String doDelete(@PathVariable Long id) {
        userService.deleteUserById(id);
        return "redirect:/users"; // 删除成功→管理页
    }

    // 11. 退出登录（返回登录页）
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/login";
    }
}