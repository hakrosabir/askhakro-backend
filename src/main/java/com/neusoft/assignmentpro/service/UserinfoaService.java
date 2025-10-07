package com.neusoft.assignmentpro.service;

import com.neusoft.assignmentpro.dto.LoginUserinfo;
import com.neusoft.assignmentpro.entity.Userinfoa;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author Sabir
 * @since 2025-09-27
 */
@Service

public interface UserinfoaService extends IService<Userinfoa> {

    public int verifyUser(LoginUserinfo loginUserinfo);
    public int verifyUser2(LoginUserinfo loginUserinfo);
    public int checkUserinfoByUsername(String username);
    public int checkUserinfoByUsername2(String username);
}
