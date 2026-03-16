package com.xhu.project1.auth.controller.useless;

import cn.dev33.satoken.stp.StpUtil;
import com.xhu.framework.biz.operationlog.aspect.ApiOperationLog;
import com.xhu.framework.common.response.Response;
import com.xhu.project1.auth.controller.User;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
public class TestController_01 {
    @GetMapping("/test")
    @ApiOperationLog(description = "接口测试")
    public Response<String> test(){
        return Response.success("The interface is OK");

    }

    @GetMapping("test1")
    @ApiOperationLog(description = "接口测试1")
    public Response<User> test1(){
        return Response.success(User.builder()
                .name("zhaoyao")
                .createTime(LocalDateTime.now())
                .build());
    }

    @PostMapping("/test2")
    @ApiOperationLog(description = "测试接口2")
    public Response<User> test2(@RequestBody User user){
        return Response.success(user);
    }

    @GetMapping("/user/doLogin")
    public String doLogin(String username, String password) {
        // 登录测试
        if("zhang".equals(username) && "123456".equals(password)) {
            StpUtil.login(10001);
            return "登录成功";
        }
        return "登录失败";
    }

    // http://localhost:8080/user/isLogin
    @RequestMapping("/user/isLogin")
    public String isLogin() {
        return "当前会话是否登录：" + StpUtil.isLogin();
    }

}
