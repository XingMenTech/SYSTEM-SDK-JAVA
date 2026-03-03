package com.xm.system.sdk.models;

import cn.hutool.core.annotation.Alias;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.security.Permissions;

@Data
public class AdminUser implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long userId;
    private String userName;
    private String userPhone;
    private String userEmail;
    private String nickName;
    private String avatar;
    private Integer sex;
    private java.util.List<AdminRole> roles;
    private java.util.List<String> permissions;


    @Data
    public static class Info implements Serializable {
        private static final long serialVersionUID = 1L;
        private ApiParam.RpcHeader header;
        private Long userId;
        private String userName;
        private String userPhone;
        private String userEmail;
        private String nickName;
        private String avatar;
        private Integer sex;
    }


    @Data
    public static class ListResp implements Serializable {
        private static final long serialVersionUID = 1L;

        private Long total;
        private java.util.List<Info> list;
    }
}
