package com.neusoft.assignmentpro.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.assignmentpro.dto.LoginUserinfo;
import com.neusoft.assignmentpro.entity.Userinfoa;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author Sabir
 * @since 2025-09-27
 */


@Mapper
@Repository


public interface UserinfoaMapper extends BaseMapper<Userinfoa> {

  public Userinfoa selectByUsername(String username);

  public Userinfoa verifyLoginUserinfo1(LoginUserinfo userinfo);

  @Select(" select * from userinfoa where username = #{username} and password = #{password}")
  public Userinfoa verifyLoginUserinfo2(LoginUserinfo userinfo);
}
