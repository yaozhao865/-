package com.xhu.project1.auth.domain.mapper.useless;

import com.xhu.project1.auth.domain.dataobject.useless.UserDO_01;

public interface UserDOMapper_01 {
    int deleteByPrimaryKey(Long id);

    int insert(UserDO_01 record);

    int insertSelective(UserDO_01 record);

    UserDO_01 selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(UserDO_01 record);

    int updateByPrimaryKey(UserDO_01 record);
}