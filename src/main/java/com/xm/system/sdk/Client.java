package com.xm.system.sdk;

import com.xm.system.sdk.models.AdminRole;
import com.xm.system.sdk.models.AdminUser;
import com.xm.system.sdk.models.MenuTreeModel;

import java.util.List;

public interface Client {

    /**
     * 用户登录
     *
     * @param userName 应用密钥
     * @param password 应用密钥
     * @return 响应结果
     */
    AdminUser.Info login(String userName, String password) throws Exception;

    /**
     * 用户退出登录
     *
     * @param token 应用密钥
     */
    void logout(String token) throws Exception;

    /**
     * 验证 Token
     *
     * @param token 应用密钥
     * @return 验证结果
     */
    AdminUser.Info checkToken(String token) throws Exception;

    /**
     * 获取用户角色列表
     *
     * @param token 应用密钥
     * @return 角色列表
     */
    List<AdminRole> getUserRoles(String token) throws Exception;

    /**
     * 查询用户权限列表
     *
     * @param token 应用密钥
     * @return 权限列表
     */
    List<String> getUserPermissions(String token) throws Exception;

    /**
     * 查询用户菜单列表
     *
     * @param token 应用密钥
     * @return 菜单列表
     */
    List<MenuTreeModel> getUserMenu(String token) throws Exception;

    /**
     * 查询角色菜单列表
     *
     * @param token  应用密钥
     * @param roleId 请求数据
     * @return 角色菜单列表
     */
    List<MenuTreeModel> getRoleMenu(String token, Long roleId) throws Exception;

    /**
     * 查询角色下的用户列表
     *
     * @param name      应用密钥
     * @param loginName 请求数据
     * @param roleId    请求数据
     * @return 用户列表
     */
    AdminUser.ListResp userList(String name, String loginName, Long roleId) throws Exception;
}
