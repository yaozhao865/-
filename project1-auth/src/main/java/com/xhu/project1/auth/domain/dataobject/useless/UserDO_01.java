package com.xhu.project1.auth.domain.dataobject.useless;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDO_01 {
    private Long id;

    private String username;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;
}