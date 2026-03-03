package com.xm.system.sdk;

import com.xm.system.sdk.http.SystemHttpClient;
import com.xm.system.sdk.models.AdminRole;
import com.xm.system.sdk.models.AdminUser;
import com.xm.system.sdk.models.MenuTreeModel;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertNotNull;

/**
 * SystemServiceGrpcClient 测试类
 *
 * @author SYSTEM SDK Team
 */
public class GrpcClientTest {
    
    private static Client client;

    @Before
    public void initClient() {
//        client = new SystemGrpcClient(ExampleParam.grpcConfig);
        client = new SystemHttpClient(ExampleParam.httpConfig);
    }
    
    @Test
    public void testLogin() throws Exception {
        AdminUser.Info result = client.login("admin","admin123");
        assertNotNull("Login result should not be null", result);
        System.out.println("Login result: " + result);
    }
    
    @Test
    public void testLogout() throws Exception {
        client.logout("TK-1-SCTKSF3JFFM0N");
    }
    
    @Test
    public void testCheckToken() throws Exception {
        AdminUser.Info result = client.checkToken("TK-1-SCTKSF3JFFM0N");
        assertNotNull("CheckToken result should not be null", result);
        System.out.println("CheckToken result: " + result);
    }
    
    @Test
    public void testGetUserRoles() throws Exception {
        List<AdminRole> result = client.getUserRoles("TK-1-SCTKSF3JFFM0N");
        assertNotNull("GetUserRoles result should not be null", result);
        System.out.println("GetUserRoles result: " + result);
    }
    
    @Test
    public void testGetUserPermissions() throws Exception {
        List<String> result = client.getUserPermissions("TK-1-SCTKSF3JFFM0N");
        assertNotNull("GetUserPermissions result should not be null", result);
        System.out.println("GetUserPermissions result: " + result);
    }
    
    @Test
    public void testGetUserMenu() throws Exception {
        List<MenuTreeModel> result = client.getUserMenu("TK-1-SCTKSF3JFFM0N");
        assertNotNull("GetUserMenu result should not be null", result);
        System.out.println("GetUserMenu result: " + result);
    }
    
    @Test
    public void testGetRoleMenu() throws Exception {
        List<MenuTreeModel> result = client.getRoleMenu("TK-1-SCTKSF3JFFM0N", null);
        assertNotNull("GetRoleMenu result should not be null", result);
        System.out.println("GetRoleMenu result: " + result);
    }
    
    @Test
    public void testUserList() throws Exception {
        AdminUser.ListResp result = client.userList("", "", 2L);
        assertNotNull("UserList result should not be null", result);
        System.out.println("UserList result: " + result);
    }

}