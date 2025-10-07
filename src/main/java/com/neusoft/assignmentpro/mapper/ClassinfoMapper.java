package com.neusoft.assignmentpro.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.assignmentpro.entity.Classinfo;
import org.apache.ibatis.annotations.Mapper;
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

public interface ClassinfoMapper extends BaseMapper<Classinfo> {

}
