package com.xhu.framework.biz.operationlog.aspect;

import java.lang.annotation.*;

/*这三个注解，成为元注解，定义注解的注解，怎么用，可以贴在哪儿，活多久*/
@Retention(RetentionPolicy.RUNTIME)
/*注解一直保留到程序运行（Runtime）的时候，生命周期，源码，编译级，运行级，如此切面
* 才能正确在运行时记录日志*/
@Target({ElementType.METHOD})
/*限制使用范围，只能在方法上用*/
@Documented
//生成文档时，要把这个注解也写进去这是一个辅助功能。当你使用 javadoc 工具自动生成 API 文档时：
//没有它：文档里只会显示方法名，不会显示方法上打了这个注解。
//有它：文档里会清楚地标记出“这个方法被 @WebLog 标记了”。
public @interface ApiOperationLog {
    /**
     * API 功能描述
     *
     * @return
     */
    String description() default "";
}
