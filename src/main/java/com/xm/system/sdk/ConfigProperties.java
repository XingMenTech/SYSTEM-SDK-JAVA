package com.xm.system.sdk;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ConfigProperties implements Serializable {
    private static final long serialVersionUID = 0L;

    /**
     * 客户端类型
     */
    private ClientType clientType;

    /**
     * 接口地址
     */
    private String apiUrl;
    /**
     * 应用KEY
     */
    private String appKey;
    /**
     * 应用密钥
     */
    private String appSecret;
}
