# SYSTEM SDK Java

SYSTEM API 的官方 Java SDK，提供 gRPC 和 HTTP 两种通信方式，支持完整的系统管理功能。

## 项目简介

本 SDK 为 Java 应用提供便捷的 SYSTEM 服务访问能力，封装了用户认证、权限管理、菜单查询等核心功能，支持 AES 加密传输，确保数据安全。

## 核心特性

- ✅ **双协议支持** - 同时支持 gRPC 和 HTTP/HTTPS 协议
- ✅ **安全加密** - AES-CBC-PKCS5 加密传输，保障数据安全
- ✅ **高性能** - 基于 gRPC 的高性能 RPC 调用
- ✅ **工具集成** - 集成 Hutool 工具库简化开发
- ✅ **类型丰富** - 完整的数据模型定义
- ✅ **异常处理** - 完善的异常处理和错误码机制

## 环境要求

- Java 11 或更高版本
- Maven 3.6+

## 安装

在 `pom.xml` 中添加依赖：

```xml
<dependency>
    <groupId>com.xm.system</groupId>
    <artifactId>system-sdk-java</artifactId>
    <version>0.0.1</version>
</dependency>
```

## 快速开始

### 1. 配置参数

```java
// 创建配置对象
ConfigProperties properties = new ConfigProperties();
properties.setApiUrl("localhost:9090"); // gRPC 地址或 HTTP 地址
properties.setAppKey("your-app-key");   // 应用密钥
properties.setAppSecret("your-secret"); // 应用密钥（用于 AES 加密）
```

### 2. 使用 gRPC 客户端

```java
import com.xm.system.sdk.grpc.SystemGrpcClient;
import com.xm.system.sdk.ConfigProperties;
import com.xm.system.sdk.models.AdminUser;

public class GrpcExample {
    public static void main(String[] args) throws Exception {
        // 初始化配置
        ConfigProperties properties = new ConfigProperties();
        properties.setApiUrl("localhost:9090");
        properties.setAppKey("your-app-key");
        properties.setAppSecret("your-secret");
        
        // 创建 gRPC 客户端
        SystemGrpcClient client = new SystemGrpcClient(properties);
        
        try {
            // 用户登录
            AdminUser.Info userInfo = client.login("admin", "123456");
            System.out.println("登录成功，用户 ID: " + userInfo.getUserId());
            
            // 获取用户角色
            List<AdminRole> roles = client.getUserRoles(userInfo.getToken());
            System.out.println("用户角色数：" + roles.size());
            
            // 获取用户权限
            List<String> permissions = client.getUserPermissions(userInfo.getToken());
            System.out.println("权限列表：" + permissions);
            
            // 获取用户菜单
            List<MenuTreeModel> menus = client.getUserMenu(userInfo.getToken());
            System.out.println("菜单数量：" + menus.size());
            
        } finally {
            // 清理资源
            client.shutdown();
        }
    }
}
```

### 3. 使用 HTTP 客户端

```java
import com.xm.system.sdk.http.SystemHttpClient;
import com.xm.system.sdk.ConfigProperties;
import com.xm.system.sdk.models.AdminUser;

public class HttpExample {
    public static void main(String[] args) throws Exception {
        // 初始化配置
        ConfigProperties properties = new ConfigProperties();
        properties.setApiUrl("http://localhost:8080"); // HTTP 地址
        properties.setAppKey("your-app-key");
        properties.setAppSecret("your-secret");
        
        // 创建 HTTP 客户端
        SystemHttpClient client = new SystemHttpClient(properties);
        
        try {
            // 用户登录
            AdminUser.Info userInfo = client.login("admin", "123456");
            System.out.println("登录成功，Token: " + userInfo.getToken());
            
            // 验证 Token
            AdminUser.Info checkInfo = client.checkToken(userInfo.getToken());
            System.out.println("Token 有效，用户：" + checkInfo.getUserName());
            
            // 获取用户角色菜单
            List<MenuTreeModel> roleMenus = client.getRoleMenu(
                userInfo.getToken(), 
                1L // 角色 ID
            );
            System.out.println("角色菜单数量：" + roleMenus.size());
            
            // 查询用户列表
            AdminUser.ListResp userList = client.userList(
                "张三",      // 姓名
                "zhangsan",  // 登录名
                1L           // 角色 ID
            );
            System.out.println("用户总数：" + userList.getTotal());
            System.out.println("用户列表：" + userList.getList());
            
        } catch (Exception e) {
            System.err.println("操作失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
}
```

## API 参考

### Client 接口方法

所有客户端都实现了以下核心方法：

| 方法 | 说明 | 参数 | 返回值 |
|------|------|------|--------|
| `login(userName, password)` | 用户登录 | 用户名、密码 | `AdminUser.Info` |
| `logout(token)` | 用户退出 | Token | void |
| `checkToken(token)` | 验证 Token | Token | `AdminUser.Info` |
| `getUserRoles(token)` | 获取用户角色 | Token | `List<AdminRole>` |
| `getUserPermissions(token)` | 获取用户权限 | Token | `List<String>` |
| `getUserMenu(token)` | 获取用户菜单 | Token | `List<MenuTreeModel>` |
| `getRoleMenu(token, roleId)` | 获取角色菜单 | Token、角色 ID | `List<MenuTreeModel>` |
| `userList(name, loginName, roleId)` | 查询用户列表 | 姓名、登录名、角色 ID | `AdminUser.ListResp` |

### 数据模型

#### AdminUser.Info
用户信息对象：
- `userId` - 用户 ID
- `userName` - 姓名
- `userPhone` - 手机号
- `userEmail` - 邮箱
- `nickName` - 昵称
- `avatar` - 头像
- `sex` - 性别
- `roles` - 角色列表
- `permissions` - 权限列表

#### AdminRole
角色信息：
- `roleId` - 角色 ID
- `roleName` - 角色名称

#### MenuTreeModel
菜单树节点：
- `id` - 菜单 ID
- `name` - 菜单名称（中文）
- `nameEn` - 菜单名称（英文）
- `icon` - 图标
- `path` - 路径
- `hidden` - 是否隐藏
- `redirect` - 重定向地址
- `component` - 组件路径
- `query` - 查询参数
- `alwaysShow` - 是否总是显示
- `children` - 子菜单列表

#### AdminUser.ListResp
用户列表响应：
- `total` - 总记录数
- `list` - 用户信息列表

## 高级用法

### 自定义 gRPC 通道配置

```java
ManagedChannel channel = ManagedChannelBuilder
    .forAddress("grpc-server.com", 9090)
    .usePlaintext()
    .keepAliveTime(30, TimeUnit.SECONDS)
    .keepAliveTimeout(5, TimeUnit.SECONDS)
    .maxInboundMessageSize(4 * 1024 * 1024)
    .build();

system_serviceGrpc.system_serviceBlockingStub stub = 
    system_serviceGrpc.newBlockingStub(channel);
```

### 批量操作示例

```java
// 批量查询多个角色的菜单
List<Long> roleIds = Arrays.asList(1L, 2L, 3L);
for (Long roleId : roleIds) {
    List<MenuTreeModel> menus = client.getRoleMenu(token, roleId);
    System.out.println("角色 " + roleId + " 的菜单：" + menus);
}

// 批量查询用户
String[] names = {"张三", "李四", "王五"};
for (String name : names) {
    AdminUser.ListResp users = client.userList(name, null, 1L);
    System.out.println(name + " 相关的用户：" + users.getTotal());
}
```

### 错误处理

```java
try {
    AdminUser.Info userInfo = client.login("admin", "wrong_password");
} catch (Exception e) {
    // 处理认证失败
    if (e.getMessage().contains("认证失败")) {
        System.err.println("用户名或密码错误");
    } else {
        // 处理网络错误或其他异常
        System.err.println("请求失败：" + e.getMessage());
    }
}
```

## 项目结构

```
src/
├── main/java/com/xm/system/sdk/
│   ├── grpc/                          # gRPC 客户端模块
│   │   ├── SystemGrpcClient.java      # gRPC 实现
│   │   └── system_serviceGrpc.java    # 生成的 gRPC 代码
│   ├── http/                          # HTTP 客户端模块
│   │   └── SystemHttpClient.java      # HTTP 实现
│   ├── models/                        # 数据模型
│   │   ├── AdminUser.java             # 用户模型
│   │   ├── AdminRole.java             # 角色模型
│   │   ├── MenuTreeModel.java         # 菜单模型
│   │   └── ApiParam.java              # API 参数模型
│   ├── AbstractClient.java            # 抽象基类
│   ├── Aes.java                       # AES 加密工具
│   ├── Client.java                    # 客户端接口
│   ├── ClientType.java                # 客户端类型枚举
│   └── ConfigProperties.java          # 配置属性
└── test/java/com/xm/system/sdk/       # 测试代码
```

## 构建和测试

```bash
# 编译项目
mvn clean compile

# 运行测试
mvn test

# 打包
mvn clean package

# 安装到本地仓库
mvn clean install
```

## 技术栈

- **Java 11** - 开发语言
- **gRPC 1.75.0** - RPC 框架
- **Protobuf 3.21.1** - 序列化协议
- **Hutool 5.8.25** - Java 工具库
- **Lombok 1.18.26** - 代码简化工具
- **SLF4J 1.7.36** - 日志框架
- **JUnit 4.13.2** - 单元测试框架

## 安全说明

### AES 加密

SDK 使用 AES-CBC-PKCS5 模式进行数据加密：
- Key: appKey 的前 16 字节
- IV: appSecret 的前 16 字节
- 填充：PKCS5Padding

### 最佳实践

1. **保护密钥** - 不要在代码中硬编码 appKey 和 appSecret
2. **使用环境变量** - 通过环境变量或配置文件管理敏感信息
3. **HTTPS 传输** - 生产环境建议使用 HTTPS 加密传输
4. **定期轮换密钥** - 定期更换 appKey 和 appSecret

## 常见问题

### Q: 如何选择 gRPC 还是 HTTP？

A: 
- **gRPC**: 适合内部服务间调用，性能要求高的场景
- **HTTP**: 适合跨语言、跨平台调用，或需要防火墙穿透的场景

### Q: 遇到 "认证失败" 错误怎么办？

A:
1. 检查 appKey 和 appSecret 是否正确
2. 确认 Token 是否已过期
3. 重新登录获取新的 Token

### Q: 如何调试 SDK？

A:
1. 启用 DEBUG 级别日志
2. 查看加密前的原始数据
3. 使用网络抓包工具分析

## 更新日志

### v0.0.1 (当前版本)
- 初始版本发布
- 支持 gRPC 和 HTTP 双协议
- 完整的用户管理和权限控制
- AES 加密传输支持

## License

MIT License

---

**注意**: 本文档中的示例代码仅供参考，请根据实际业务场景调整使用。生产环境请务必使用安全的密钥管理和 HTTPS 传输。
