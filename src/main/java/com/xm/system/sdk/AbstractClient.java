package com.xm.system.sdk;

import cn.hutool.json.JSONUtil;

import lombok.Getter;

public abstract class AbstractClient implements Client {

    @Getter
    protected final Aes aes;

    protected final ConfigProperties configProperties;

    public AbstractClient(ConfigProperties properties) {
        this.configProperties = properties;
        this.aes = new Aes(properties.getAppKey(), properties.getAppSecret());
    }

    protected <T> T decrypt(String data, Class<T> clazz) throws Exception {
        String decrypt = getAes().decrypt(data);
        return JSONUtil.toBean(decrypt, clazz);
    }

}
