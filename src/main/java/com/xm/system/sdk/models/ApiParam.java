package com.xm.system.sdk.models;

import cn.hutool.core.annotation.Alias;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

public class ApiParam implements Serializable {
    private static final long serialVersionUID = 1L;

    @Data
    @Builder
    public static class RpcHeader implements Serializable {
        private static final long serialVersionUID = 0L;
        private String token;
        private String uuid;
    }

    @Data
    @Builder
    public static class LoginParam implements Serializable {
        private static final long serialVersionUID = 1L;
        private RpcHeader header;
        @Alias("user_name")
        private String userName;
        private String password;
    }

    @Data
    @Builder
    public static class RoleMenuParam implements Serializable {
        private static final long serialVersionUID = 1L;

        private RpcHeader header;
        @Alias("role_id")
        private Long roleId;
    }

    @Data
    @Builder
    public static class UserListParam implements Serializable {
        private static final long serialVersionUID = 1L;
        private RpcHeader header;
        @Alias("user_name")
        private String name;
        @Alias("login_name")
        private String loginName;
        @Alias("role_id")
        private Long roleId;
    }
}
