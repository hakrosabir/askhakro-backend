package com.neusoft.assignmentpro.controller;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neusoft.assignmentpro.dto.LoginUserinfo;
import com.neusoft.assignmentpro.entity.Userinfoa;
import com.neusoft.assignmentpro.service.UserinfoaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author Sabir
 * @since 2025-09-27
 */

@CrossOrigin
@RestController
@RequestMapping("/userinfoa")
public class UserinfoaController {

    @Autowired
    UserinfoaService userinfoaService;




    // Sign Up
    @PostMapping("/signup")
    public String signup(@RequestBody Userinfoa user) {

        // Check if username already exists
        QueryWrapper<Userinfoa> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", user.getUsername());
        List<Userinfoa> existingUsers = userinfoaService.list(queryWrapper);

        if (existingUsers.size() > 0) {
            return "user_exists";
        }

        // Save new user (like your existing save operations)
        boolean saved = userinfoaService.save(user);
        return saved ? "success" : "fail";
    }







    @GetMapping("/login1")
    public String login1 (String username, String password){

        QueryWrapper<Userinfoa> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",username).eq("password",password);
        List<Userinfoa> list = userinfoaService.list(queryWrapper);
        if (list.size()>0){
            return "success";
        }else {
            return "fail";
        }

    }



    @GetMapping("/login2")
    public String login2 (LoginUserinfo loginUserinfo){   // set the userinfo as entity

        QueryWrapper<Userinfoa> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",loginUserinfo.getUsername());
        queryWrapper.eq("password",loginUserinfo.getPassword());


        List<Userinfoa> list = userinfoaService.list(queryWrapper);
        if (list.size()>0){
            return "success";
        }else {
            return "fail";
        }

    }

    // post mapping

    @PostMapping("/login3")
    public String login3 (@RequestBody LoginUserinfo loginUserinfo){   // set the userinfo as entity

        QueryWrapper<Userinfoa> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",loginUserinfo.getUsername());
        queryWrapper.eq("password",loginUserinfo.getPassword());


        List<Userinfoa> list = userinfoaService.list(queryWrapper);
        if (list.size()>0){
            return "success";
        }else {
            return "fail";
        }

    }

// return info to user view





    @PostMapping("/login4")
    public List<Userinfoa> login4 (@RequestBody LoginUserinfo loginUserinfo){   // set the userinfo as entity

        QueryWrapper<Userinfoa> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",loginUserinfo.getUsername());
        queryWrapper.eq("password",loginUserinfo.getPassword());
        List<Userinfoa> list = userinfoaService.list(queryWrapper);
        if (list.size()>0)
        {
            return list;
        }else {
            return null;
        }

    }


    @PostMapping("/login5")
    public Userinfoa login5 (@RequestBody LoginUserinfo loginUserinfo){   // set the userinfo as entity

        QueryWrapper<Userinfoa> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",loginUserinfo.getUsername());
        queryWrapper.eq("password",loginUserinfo.getPassword());
        Userinfoa userinfoa = userinfoaService.getOne(queryWrapper);
        if (userinfoa!=null)
        {
            return userinfoa;
        }else {
            return null;
        }

    }


    @PostMapping("/login6")
    public Userinfoa login5 (@RequestBody Userinfoa userinfoadto){   // set the userinfo as entity

        QueryWrapper<Userinfoa> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",userinfoadto.getUsername());
        queryWrapper.eq("password",userinfoadto.getPassword());
        Userinfoa userinfoa = userinfoaService.getOne(queryWrapper);
        if (userinfoa!=null)
        {
            return userinfoa;
        }else {
            return null;
        }

    }




    @PostMapping("/login7")
    public String login7 (@RequestBody LoginUserinfo loginUserinfo){
        int statusCode = userinfoaService.verifyUser(loginUserinfo);

        if (statusCode==0)
        {
            return "Ok";
        }
        else {
            return "fail";
        }

    }




    @PostMapping("/login8")
    public String login8 (@RequestBody LoginUserinfo loginUserinfo){
        int statusCode = userinfoaService.verifyUser2(loginUserinfo);

        if (statusCode==1)
        {
            return "Ok";
        }
        else {
            return "fail";
        }

    }





    @GetMapping("/showUserinfo")
    public String showUserinfo(){
        List list = userinfoaService.list();
        return list.toString();
    }

    @GetMapping("/checkUsername")
    public String checkUserName(String name){
        int statusCode = userinfoaService.checkUserinfoByUsername(name);
        if(statusCode == 0){
            return "can't find user";
        }
        else{
            return "ok";
        }
    }


    @GetMapping("/checkUsername2")
    public String checkUserName2(String name){
        int statusCode = userinfoaService.checkUserinfoByUsername2(name);
        if(statusCode == 0){
            return "can't find user";
        }
        else{
            return "ok";
        }
    }


    @GetMapping("/checkUsername3")
    public String checkUserName3(String name){
        QueryWrapper<Userinfoa> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",name);

        Userinfoa userinfoa =  userinfoaService.getOne(queryWrapper);

        if(userinfoa == null){
            return "can't find user";
        }
        else{
            return "ok";
        }
    }


}
