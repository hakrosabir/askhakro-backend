package com.neusoft.assignmentpro.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.neusoft.assignmentpro.dto.LoginUserinfo;
import com.neusoft.assignmentpro.entity.Userinfoa;
import com.neusoft.assignmentpro.mapper.UserinfoaMapper;
import com.neusoft.assignmentpro.service.UserinfoaService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author Sabir
 * @since 2025-09-27
 */
@Service
public class UserinfoaServiceImpl extends ServiceImpl<UserinfoaMapper, Userinfoa> implements UserinfoaService {

    @Autowired
    UserinfoaMapper userinfoaMapper;

    @Override
    public int verifyUser(LoginUserinfo loginUserinfo) {

        QueryWrapper<Userinfoa> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",loginUserinfo.getUsername());
        queryWrapper.eq("password",loginUserinfo.getPassword());
        Userinfoa userinfoa =userinfoaMapper.selectOne(queryWrapper);
        if (userinfoa!=null)
        {
            return 0;
        }else {

            return 1;
        }
    }

    @Override
    public int verifyUser2(LoginUserinfo loginUserinfo) {
      // Userinfoa userinfoa = userinfoaMapper.verifyLoginUserinfo1(loginUserinfo);
        Userinfoa userinfoa = userinfoaMapper.verifyLoginUserinfo2(loginUserinfo);
        if (userinfoa==null){
            return 0;
        }
        else
        {
            return 1;
        }
    }

    @Override
    public int checkUserinfoByUsername(String username) {

      Userinfoa userinfoa= userinfoaMapper.selectByUsername(username);

        if (userinfoa==null){
            return 0;
        }
        else
        {
            return 1;
        }



    }

    @Override
    public int checkUserinfoByUsername2(String username) {
        // Generate SQL by Java way
        // Select * from '' where username = #{name}
        // where ----> queryWrapper

        QueryWrapper<Userinfoa> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username",username);


        Userinfoa userinfoa= userinfoaMapper.selectOne(queryWrapper);
        if (userinfoa==null){
            return 0;
        }else{
            return 1;
        }

    }
}
