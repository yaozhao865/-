package com.xhu.project1.auth;

import com.xhu.framework.common.util.JsonUtils;
import com.xhu.project1.auth.domain.dataobject.useless.UserDO_01;
import com.xhu.project1.auth.domain.mapper.useless.UserDOMapper_01;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
@MapperScan("com.xhu.project1.auth.domain.mapper")
@SpringBootTest
@Slf4j
/*自动为你生成一个日志对象（Logger），
让你不用每次都手动写那行又长又烦人地初始化代码。*/
class Project1AuthApplicationTests_01 {
    @Resource/*按名字使用Bean,并且初始化*/
    private UserDOMapper_01 userDOMapper;
    @Test
    void testInsert(){
        UserDO_01 userDO01 = UserDO_01.builder()
                .username("jack")
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();
        userDOMapper.insert(userDO01);
    }
    //userDOMapper.insert(userDO);
    /*这是一句基础语法错误，java的语句只能在方法体中执行*/
    @Test
    void testSelect(){
        UserDO_01 userDO01 =userDOMapper.selectByPrimaryKey(1L);
        log.info("UserL{}", JsonUtils.toJsonString(userDO01));
    }

    @Test
    void testUpdate(){
        UserDO_01 userDO011 =userDOMapper.selectByPrimaryKey(1L);
        UserDO_01 userDO01 = UserDO_01.builder()
                .id(1L)
                .username("jack_update")
                        .createTime(userDO011.getCreateTime())
                                .updateTime(LocalDateTime.now())
                                        .build();
        log.info("UserL{}", JsonUtils.toJsonString(userDO01));
    }

}
