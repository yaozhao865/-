package com.xhu.project1.auth;

import com.alibaba.druid.filter.config.ConfigTools;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Slf4j
public class DruidTests {
    /**
     * Druid 密码加密
     */
    @Test
    @SneakyThrows
    /*可以不用try,catch*/
    void testEncodePassword(){
        String password="1234";
        /*原始秘钥*/
        /*非对称方式进行加密，公钥，可以公开，私钥不可以公开*/
        String[] arr = ConfigTools.genKeyPair(512);
        /*指定秘钥长度512位，返回arr[1]与arr[0]*/

        //私钥,用于加密数据
        log.info("privateKey:{}",arr[0]);
        //公钥，用于解密数据
        log.info("publicKey:{}",arr[1]);

        //通过私钥加密密码
        String encodePassword=ConfigTools.encrypt(arr[0],password);
        log.info("password:{}",encodePassword);
    }
}
