package com.xm.system.sdk.grpc;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.xm.system.sdk.AbstractClient;
import com.xm.system.sdk.ConfigProperties;
import com.xm.system.sdk.models.AdminRole;
import com.xm.system.sdk.models.AdminUser;
import com.xm.system.sdk.models.ApiParam;
import com.xm.system.sdk.models.MenuTreeModel;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * SYSTEM 服务 gRPC 客户端
 * 基于 rpcpb.proto 生成的 gRPC 客户端封装
 *
 * @author SYSTEM SDK Team
 */
@Slf4j
public class SystemGrpcClient extends AbstractClient {

    private final system_serviceGrpc.system_serviceBlockingStub blockingStub;

    /**
     * 构造函数
     *
     * @param configProperties 服务主机地址
     */
    public SystemGrpcClient(ConfigProperties configProperties) {
        super(configProperties);
        ManagedChannel channel = ManagedChannelBuilder.forTarget(configProperties.getApiUrl())
                .usePlaintext() // For testing purposes. In production, use secure connections
                .keepAliveTime(30, TimeUnit.SECONDS)
                .keepAliveTimeout(5, TimeUnit.SECONDS)
                .keepAliveWithoutCalls(true)
                .maxInboundMessageSize(4 * 1024 * 1024) // 4MB
                .build();
        this.blockingStub = system_serviceGrpc.newBlockingStub(channel);
    }

    public AdminUser.Info login(String userName, String password) throws Exception {
        ApiParam.LoginParam req = ApiParam.LoginParam.builder().header(ApiParam.RpcHeader.builder().uuid("33333333").build()).userName(userName).password(password).build();
        SystemClient.rpc_param request = SystemClient.rpc_param.newBuilder()
                .setAppKey(aes.getAppKey())
                .setData(aes.encrypt(JSONUtil.toJsonStr(req)))
                .build();

        SystemClient.rpc_resp response = blockingStub.login(request);
        log.info("Login request - code: {}, message: {}", response.getCode(), response.getMessage());
        return decrypt(response.getData(), AdminUser.Info.class);
    }

    public void logout(String token) throws Exception {
        ApiParam.RpcHeader req = ApiParam.RpcHeader.builder().uuid("33333333").token(token).build();
        SystemClient.rpc_param request = SystemClient.rpc_param.newBuilder()
                .setAppKey(aes.getAppKey())
                .setData(aes.encrypt(JSONUtil.toJsonStr(req)))
                .build();

        SystemClient.rpc_resp response = blockingStub.logout(request);
        log.info("Logout request - code: {}, message: {}", response.getCode(), response.getMessage());

    }

    public AdminUser.Info checkToken(String token) throws Exception {
        ApiParam.RpcHeader req = ApiParam.RpcHeader.builder().uuid("33333333").token(token).build();
        SystemClient.rpc_param request = SystemClient.rpc_param.newBuilder()
                .setAppKey(aes.getAppKey())
                .setData(aes.encrypt(JSONUtil.toJsonStr(req)))
                .build();

        SystemClient.rpc_resp response = blockingStub.checkToken(request);
        log.info("CheckToken request - code: {}, message: {}", response.getCode(), response.getMessage());
        return decrypt(response.getData(), AdminUser.Info.class);
    }

    public List<AdminRole> getUserRoles(String token) throws Exception {
        ApiParam.RpcHeader req = ApiParam.RpcHeader.builder().uuid("33333333").token(token).build();
        SystemClient.rpc_param request = SystemClient.rpc_param.newBuilder()
                .setAppKey(aes.getAppKey())
                .setData(aes.encrypt(JSONUtil.toJsonStr(req)))
                .build();

        SystemClient.rpc_resp response = blockingStub.getUserRoles(request);
        log.info("GetUserRoles request - code: {}, message: {}", response.getCode(), response.getMessage());

        String data = response.getData();
        String decrypt = aes.decrypt(data);
        JSONArray array = JSONUtil.parseArray(decrypt);
        return array.toList(AdminRole.class);
    }

    public List<String> getUserPermissions(String token) throws Exception {
        ApiParam.RpcHeader req = ApiParam.RpcHeader.builder().uuid("33333333").token(token).build();
        SystemClient.rpc_param request = SystemClient.rpc_param.newBuilder()
                .setAppKey(aes.getAppKey())
                .setData(aes.encrypt(JSONUtil.toJsonStr(req)))
                .build();

        SystemClient.rpc_resp response = blockingStub.getUserPermissions(request);
        log.info("GetUserPermissions request - code: {}, message: {}", response.getCode(), response.getMessage());

        String data = response.getData();
        String decrypt = aes.decrypt(data);
        JSONArray array = JSONUtil.parseArray(decrypt);
        return array.toList(String.class);

    }

    public List<MenuTreeModel> getUserMenu(String token) throws Exception {
        ApiParam.RpcHeader req = ApiParam.RpcHeader.builder().uuid("33333333").token(token).build();
        SystemClient.rpc_param request = SystemClient.rpc_param.newBuilder()
                .setAppKey(aes.getAppKey())
                .setData(aes.encrypt(JSONUtil.toJsonStr(req)))
                .build();

        SystemClient.rpc_resp response = blockingStub.getUserMenu(request);
        log.info("GetUserMenu request - code: {}, message: {}", response.getCode(), response.getMessage());
        String data = response.getData();
        String decrypt = aes.decrypt(data);
        JSONArray array = JSONUtil.parseArray(decrypt);
        return array.toList(MenuTreeModel.class);
    }

    public List<MenuTreeModel> getRoleMenu(String token, Long roleId) throws Exception {
        ApiParam.RoleMenuParam req = ApiParam.RoleMenuParam.builder().header(ApiParam.RpcHeader.builder().uuid("33333333").token(token).build()).roleId(roleId).build();
        SystemClient.rpc_param request = SystemClient.rpc_param.newBuilder()
                .setAppKey(aes.getAppKey())
                .setData(aes.encrypt(JSONUtil.toJsonStr(req)))
                .build();

        SystemClient.rpc_resp response = blockingStub.getRoleMenu(request);
        log.info("GetRoleMenu request - code: {}, message: {}", response.getCode(), response.getMessage());
        String data = response.getData();
        String decrypt = aes.decrypt(data);
        JSONArray array = JSONUtil.parseArray(decrypt);
        return array.toList(MenuTreeModel.class);
    }

    public AdminUser.ListResp userList(String name, String loginName, Long roleId) throws Exception {
        ApiParam.UserListParam req = ApiParam.UserListParam.builder().header(ApiParam.RpcHeader.builder().uuid("33333333").build()).name(name).loginName(loginName).roleId(roleId).build();
        SystemClient.rpc_param request = SystemClient.rpc_param.newBuilder()
                .setAppKey(aes.getAppKey())
                .setData(aes.encrypt(JSONUtil.toJsonStr(req)))
                .build();

        SystemClient.rpc_resp response = blockingStub.userList(request);
        log.info("UserList request - code: {}, message: {}", response.getCode(), response.getMessage());
        return decrypt(response.getData(), AdminUser.ListResp.class);
    }
}