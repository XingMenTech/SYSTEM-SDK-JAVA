package com.xm.system.sdk.http;

import cn.hutool.http.HttpException;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpStatus;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.xm.system.sdk.AbstractClient;
import com.xm.system.sdk.ConfigProperties;
import com.xm.system.sdk.models.AdminRole;
import com.xm.system.sdk.models.AdminUser;
import com.xm.system.sdk.models.ApiParam;
import com.xm.system.sdk.models.MenuTreeModel;
import lombok.extern.slf4j.Slf4j;

import java.awt.*;
import java.util.List;
import java.util.Objects;

@Slf4j
public class SystemHttpClient extends AbstractClient {


    private static final String LOGIN_API = "/admin/api/login";
    private static final String LOGOUT_API = "/admin/api/logout";
    private static final String CHECK_TOKEN_API = "/admin/api/checkToken";
    private static final String USER_ROLES_API = "/admin/api/getUserRoles";
    private static final String USER_PERMISSIONS_API = "/admin/api/getUserPermissions";
    private static final String USER_MENU_API = "/admin/api/getUserMenu";
    private static final String ROLE_MENU_API = "/admin/api/getRoleMenu";
    private static final String USER_LIST_API = "/admin/api/getUserList";


    private final String host;

    public SystemHttpClient(ConfigProperties properties) {
        super(properties);
        this.host = configProperties.getApiUrl();
    }

    @Override
    public AdminUser.Info login(String userName, String password) throws Exception {
        log.info("Calling login with appKey: {}", aes.getAppKey());
        ApiParam.LoginParam req = ApiParam.LoginParam.builder().header(ApiParam.RpcHeader.builder().uuid("33333333").build()).userName(userName).password(password).build();
        String resp = doRequest(LOGIN_API, req);
        return JSONUtil.toBean(resp, AdminUser.Info.class);
    }

    @Override
    public void logout(String token) throws Exception {
        log.info("Calling logout with appKey: {}", aes.getAppKey());
        ApiParam.RpcHeader req = ApiParam.RpcHeader.builder().uuid("33333333").token(token).build();
        doRequest(LOGOUT_API, req);
    }

    @Override
    public AdminUser.Info checkToken(String token) throws Exception {
        log.info("Calling checkToken with appKey: {}", aes.getAppKey());
        ApiParam.RpcHeader req = ApiParam.RpcHeader.builder().uuid("33333333").token(token).build();
        String resp = doRequest(CHECK_TOKEN_API, req);
        return JSONUtil.toBean(resp, AdminUser.Info.class);
    }

    @Override
    public List<AdminRole> getUserRoles(String token) throws Exception {
        log.info("Calling getUserRoles with appKey: {}", aes.getAppKey());
        ApiParam.RpcHeader req = ApiParam.RpcHeader.builder().uuid("33333333").token(token).build();
        String resp = doRequest(USER_ROLES_API, req);
        return JSONUtil.toList(resp, AdminRole.class);
    }

    @Override
    public List<String> getUserPermissions(String token) throws Exception {
        log.info("Calling getUserPermissions with appKey: {}", aes.getAppKey());
        ApiParam.RpcHeader req = ApiParam.RpcHeader.builder().uuid("33333333").token(token).build();
        String resp = doRequest(USER_PERMISSIONS_API, req);
        return JSONUtil.toList(resp, String.class);
    }

    @Override
    public List<MenuTreeModel> getUserMenu(String token) throws Exception {
        log.info("Calling getUserMenu with appKey: {}", aes.getAppKey());
        ApiParam.RpcHeader req = ApiParam.RpcHeader.builder().uuid("33333333").token(token).build();
        String resp = doRequest(USER_MENU_API, req);
        return JSONUtil.toList(resp, MenuTreeModel.class);
    }

    @Override
    public List<MenuTreeModel> getRoleMenu(String token, Long roleId) throws Exception {
        log.info("Calling getRoleMenu with appKey: {}", aes.getAppKey());
        ApiParam.RoleMenuParam req = ApiParam.RoleMenuParam.builder().header(ApiParam.RpcHeader.builder().uuid("33333333").token(token).build()).roleId(roleId).build();
        String resp = doRequest(ROLE_MENU_API, req);
        return JSONUtil.toList(resp, MenuTreeModel.class);
    }

    @Override
    public AdminUser.ListResp userList(String name, String loginName, Long roleId) throws Exception {
        log.info("Calling userList with appKey: {}", aes.getAppKey());
        ApiParam.UserListParam req = ApiParam.UserListParam.builder().header(ApiParam.RpcHeader.builder().uuid("33333333").build()).name(name).loginName(loginName).roleId(roleId).build();
        String resp = doRequest(USER_LIST_API, req);
        return JSONUtil.toBean(resp, AdminUser.ListResp.class);
    }

    private String doRequest(String url, Object param) throws Exception {
        PayParam.PayParamBuilder builder = PayParam.builder().appKey(aes.getAppKey());
        if (Objects.nonNull(param)) {
            String jsonStr = JSONUtil.toJsonStr(param);
            log.info("Calling channelQuery with param: {}", jsonStr);
            String data = aes.encrypt(jsonStr);
            builder = builder.data(data);
        }

        PayParam request = builder.build();
        String reqStr = JSONUtil.toJsonStr(request);
        HttpResponse response = HttpUtil.createPost(host + url)
                .contentType("application/json")
                .body(reqStr)
                .execute();

        if (response.getStatus() != HttpStatus.HTTP_OK) {
            throw new HttpException("code:" + response.getStatus() + " message:" + response.body());
        }

        String data = response.body();
        PayResp resp = JSONUtil.toBean(data, PayResp.class);
        if (resp.getCode() != HttpStatus.HTTP_OK) {
            throw new RuntimeException("code:" + resp.getCode() + " message:" + resp.getMessage());
        }

        return aes.decrypt(resp.getData());
    }

}
