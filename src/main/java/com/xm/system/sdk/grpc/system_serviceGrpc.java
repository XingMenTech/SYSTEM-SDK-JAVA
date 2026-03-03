package com.xm.system.sdk.grpc;

import static io.grpc.stub.ServerCalls.*;
import static io.grpc.MethodDescriptor.generateFullMethodName;
import static io.grpc.MethodDescriptor.MethodType;
import  io.grpc.MethodDescriptor;
import io.grpc.stub.AbstractStub.StubFactory;
import static io.grpc.stub.ClientCalls.*;
import io.grpc.stub.StreamObserver;
import io.grpc.stub.AbstractFutureStub;
import io.grpc.stub.annotations.GrpcGenerated;
/**
 *
 */
@GrpcGenerated
public final class system_serviceGrpc {

    private system_serviceGrpc() {
    }

    public static final String SERVICE_NAME = "pb.system_service";

    // Static method descriptors that strictly reflect the proto.
    private static volatile MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getLoginMethod;

    @io.grpc.stub.annotations.RpcMethod(
            fullMethodName = SERVICE_NAME + '/' + "Login",
            requestType = SystemClient.rpc_param.class,
            responseType = SystemClient.rpc_resp.class,
            methodType = MethodType.UNARY)
    public static MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getLoginMethod() {
        MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getLoginMethod;
        if ((getLoginMethod = system_serviceGrpc.getLoginMethod) == null) {
            synchronized (system_serviceGrpc.class) {
                if ((getLoginMethod = system_serviceGrpc.getLoginMethod) == null) {
                    system_serviceGrpc.getLoginMethod = getLoginMethod =
                            MethodDescriptor.<SystemClient.rpc_param, SystemClient.rpc_resp>newBuilder()
                                    .setType(MethodType.UNARY)
                                    .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Login"))
                                    .setSampledToLocalTracing(true)
                                    .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_param.getDefaultInstance()))
                                    .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_resp.getDefaultInstance()))
                                    .setSchemaDescriptor(new system_serviceMethodDescriptorSupplier("Login"))
                                    .build();
                }
            }
        }
        return getLoginMethod;
    }

    private static volatile MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getLogoutMethod;

    @io.grpc.stub.annotations.RpcMethod(
            fullMethodName = SERVICE_NAME + '/' + "Logout",
            requestType = SystemClient.rpc_param.class,
            responseType = SystemClient.rpc_resp.class,
            methodType = MethodType.UNARY)
    public static MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getLogoutMethod() {
        MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getLogoutMethod;
        if ((getLogoutMethod = system_serviceGrpc.getLogoutMethod) == null) {
            synchronized (system_serviceGrpc.class) {
                if ((getLogoutMethod = system_serviceGrpc.getLogoutMethod) == null) {
                    system_serviceGrpc.getLogoutMethod = getLogoutMethod =
                            MethodDescriptor.<SystemClient.rpc_param, SystemClient.rpc_resp>newBuilder()
                                    .setType(MethodType.UNARY)
                                    .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Logout"))
                                    .setSampledToLocalTracing(true)
                                    .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_param.getDefaultInstance()))
                                    .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_resp.getDefaultInstance()))
                                    .setSchemaDescriptor(new system_serviceMethodDescriptorSupplier("Logout"))
                                    .build();
                }
            }
        }
        return getLogoutMethod;
    }

    private static volatile MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getCheckTokenMethod;

    @io.grpc.stub.annotations.RpcMethod(
            fullMethodName = SERVICE_NAME + '/' + "CheckToken",
            requestType = SystemClient.rpc_param.class,
            responseType = SystemClient.rpc_resp.class,
            methodType = MethodType.UNARY)
    public static MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getCheckTokenMethod() {
        MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getCheckTokenMethod;
        if ((getCheckTokenMethod = system_serviceGrpc.getCheckTokenMethod) == null) {
            synchronized (system_serviceGrpc.class) {
                if ((getCheckTokenMethod = system_serviceGrpc.getCheckTokenMethod) == null) {
                    system_serviceGrpc.getCheckTokenMethod = getCheckTokenMethod =
                            MethodDescriptor.<SystemClient.rpc_param, SystemClient.rpc_resp>newBuilder()
                                    .setType(MethodType.UNARY)
                                    .setFullMethodName(generateFullMethodName(SERVICE_NAME, "CheckToken"))
                                    .setSampledToLocalTracing(true)
                                    .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_param.getDefaultInstance()))
                                    .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_resp.getDefaultInstance()))
                                    .setSchemaDescriptor(new system_serviceMethodDescriptorSupplier("CheckToken"))
                                    .build();
                }
            }
        }
        return getCheckTokenMethod;
    }

    private static volatile MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getGetUserRolesMethod;

    @io.grpc.stub.annotations.RpcMethod(
            fullMethodName = SERVICE_NAME + '/' + "GetUserRoles",
            requestType = SystemClient.rpc_param.class,
            responseType = SystemClient.rpc_resp.class,
            methodType = MethodType.UNARY)
    public static MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getGetUserRolesMethod() {
        MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getGetUserRolesMethod;
        if ((getGetUserRolesMethod = system_serviceGrpc.getGetUserRolesMethod) == null) {
            synchronized (system_serviceGrpc.class) {
                if ((getGetUserRolesMethod = system_serviceGrpc.getGetUserRolesMethod) == null) {
                    system_serviceGrpc.getGetUserRolesMethod = getGetUserRolesMethod =
                            MethodDescriptor.<SystemClient.rpc_param, SystemClient.rpc_resp>newBuilder()
                                    .setType(MethodType.UNARY)
                                    .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUserRoles"))
                                    .setSampledToLocalTracing(true)
                                    .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_param.getDefaultInstance()))
                                    .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_resp.getDefaultInstance()))
                                    .setSchemaDescriptor(new system_serviceMethodDescriptorSupplier("GetUserRoles"))
                                    .build();
                }
            }
        }
        return getGetUserRolesMethod;
    }

    private static volatile MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getGetUserPermissionsMethod;

    @io.grpc.stub.annotations.RpcMethod(
            fullMethodName = SERVICE_NAME + '/' + "GetUserPermissions",
            requestType = SystemClient.rpc_param.class,
            responseType = SystemClient.rpc_resp.class,
            methodType = MethodType.UNARY)
    public static MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getGetUserPermissionsMethod() {
        MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getGetUserPermissionsMethod;
        if ((getGetUserPermissionsMethod = system_serviceGrpc.getGetUserPermissionsMethod) == null) {
            synchronized (system_serviceGrpc.class) {
                if ((getGetUserPermissionsMethod = system_serviceGrpc.getGetUserPermissionsMethod) == null) {
                    system_serviceGrpc.getGetUserPermissionsMethod = getGetUserPermissionsMethod =
                            MethodDescriptor.<SystemClient.rpc_param, SystemClient.rpc_resp>newBuilder()
                                    .setType(MethodType.UNARY)
                                    .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUserPermissions"))
                                    .setSampledToLocalTracing(true)
                                    .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_param.getDefaultInstance()))
                                    .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_resp.getDefaultInstance()))
                                    .setSchemaDescriptor(new system_serviceMethodDescriptorSupplier("GetUserPermissions"))
                                    .build();
                }
            }
        }
        return getGetUserPermissionsMethod;
    }

    private static volatile MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getGetUserMenuMethod;

    @io.grpc.stub.annotations.RpcMethod(
            fullMethodName = SERVICE_NAME + '/' + "GetUserMenu",
            requestType = SystemClient.rpc_param.class,
            responseType = SystemClient.rpc_resp.class,
            methodType = MethodType.UNARY)
    public static MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getGetUserMenuMethod() {
        MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getGetUserMenuMethod;
        if ((getGetUserMenuMethod = system_serviceGrpc.getGetUserMenuMethod) == null) {
            synchronized (system_serviceGrpc.class) {
                if ((getGetUserMenuMethod = system_serviceGrpc.getGetUserMenuMethod) == null) {
                    system_serviceGrpc.getGetUserMenuMethod = getGetUserMenuMethod =
                            MethodDescriptor.<SystemClient.rpc_param, SystemClient.rpc_resp>newBuilder()
                                    .setType(MethodType.UNARY)
                                    .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetUserMenu"))
                                    .setSampledToLocalTracing(true)
                                    .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_param.getDefaultInstance()))
                                    .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_resp.getDefaultInstance()))
                                    .setSchemaDescriptor(new system_serviceMethodDescriptorSupplier("GetUserMenu"))
                                    .build();
                }
            }
        }
        return getGetUserMenuMethod;
    }

    private static volatile MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getGetRoleMenuMethod;

    @io.grpc.stub.annotations.RpcMethod(
            fullMethodName = SERVICE_NAME + '/' + "GetRoleMenu",
            requestType = SystemClient.rpc_param.class,
            responseType = SystemClient.rpc_resp.class,
            methodType = MethodType.UNARY)
    public static MethodDescriptor<SystemClient.rpc_param,
            SystemClient.rpc_resp> getGetRoleMenuMethod() {
        MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getGetRoleMenuMethod;
        if ((getGetRoleMenuMethod = system_serviceGrpc.getGetRoleMenuMethod) == null) {
            synchronized (system_serviceGrpc.class) {
                if ((getGetRoleMenuMethod = system_serviceGrpc.getGetRoleMenuMethod) == null) {
                    system_serviceGrpc.getGetRoleMenuMethod = getGetRoleMenuMethod =
                            MethodDescriptor.<SystemClient.rpc_param, SystemClient.rpc_resp>newBuilder()
                                    .setType(MethodType.UNARY)
                                    .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetRoleMenu"))
                                    .setSampledToLocalTracing(true)
                                    .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_param.getDefaultInstance()))
                                    .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                                            SystemClient.rpc_resp.getDefaultInstance()))
                                    .setSchemaDescriptor(new system_serviceMethodDescriptorSupplier("GetRoleMenu"))
                                    .build();
                }
            }
        }
        return getGetRoleMenuMethod;
    }

    private static volatile MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getUserListMethod;

    @io.grpc.stub.annotations.RpcMethod(
            fullMethodName = SERVICE_NAME + '/' + "UserList",
            requestType = SystemClient.rpc_param.class,
            responseType = SystemClient.rpc_resp.class,
            methodType = MethodType.UNARY)
    public static MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getUserListMethod() {
        MethodDescriptor<SystemClient.rpc_param, SystemClient.rpc_resp> getUserListMethod;
        if ((getUserListMethod = system_serviceGrpc.getUserListMethod) == null) {
            synchronized (system_serviceGrpc.class) {
                if ((getUserListMethod = system_serviceGrpc.getUserListMethod) == null) {
                    system_serviceGrpc.getUserListMethod = getUserListMethod =
                            MethodDescriptor.<SystemClient.rpc_param, SystemClient.rpc_resp>newBuilder()
                                    .setType(MethodType.UNARY)
                                    .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UserList"))
                                    .setSampledToLocalTracing(true)
                                    .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(SystemClient.rpc_param.getDefaultInstance()))
                                    .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(SystemClient.rpc_resp.getDefaultInstance()))
                                    .setSchemaDescriptor(new system_serviceMethodDescriptorSupplier("UserList"))
                                    .build();
                }
            }
        }
        return getUserListMethod;
    }

    /**
     * Creates a new async stub that supports all call types for the service
     */
    public static system_serviceStub newStub(io.grpc.Channel channel) {
        StubFactory<system_serviceStub> factory =
                new StubFactory<system_serviceStub>() {
                    @Override
                    public system_serviceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                        return new system_serviceStub(channel, callOptions);
                    }
                };
        return system_serviceStub.newStub(factory, channel);
    }

    /**
     * Creates a new blocking-style stub that supports all types of calls on the service
     */
    public static system_serviceBlockingV2Stub newBlockingV2Stub(
            io.grpc.Channel channel) {
        StubFactory<system_serviceBlockingV2Stub> factory =
                new StubFactory<system_serviceBlockingV2Stub>() {
                    @Override
                    public system_serviceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
                        return new system_serviceBlockingV2Stub(channel, callOptions);
                    }
                };
        return system_serviceBlockingV2Stub.newStub(factory, channel);
    }

    /**
     * Creates a new blocking-style stub that supports unary and streaming output calls on the service
     */
    public static system_serviceBlockingStub newBlockingStub(
            io.grpc.Channel channel) {
        StubFactory<system_serviceBlockingStub> factory = system_serviceBlockingStub::new;
        return system_serviceBlockingStub.newStub(factory, channel);
    }

    /**
     * Creates a new ListenableFuture-style stub that supports unary calls on the service
     */
    public static system_serviceFutureStub newFutureStub(
            io.grpc.Channel channel) {
        StubFactory<system_serviceFutureStub> factory = system_serviceFutureStub::new;
        return system_serviceFutureStub.newStub(factory, channel);
    }

    /**
     *
     */
    public interface AsyncService {

        /**
         * <pre>
         * 用户登陆
         * </pre>
         */
        default void login(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnimplementedUnaryCall(getLoginMethod(), responseObserver);
        }

        /**
         * <pre>
         * 用户退出登陆
         * </pre>
         */
        default void logout(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnimplementedUnaryCall(getLogoutMethod(), responseObserver);
        }

        /**
         * <pre>
         * 验证token
         * </pre>
         */
        default void checkToken(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnimplementedUnaryCall(getCheckTokenMethod(), responseObserver);
        }

        /**
         * <pre>
         * 获取用户角色列表
         * </pre>
         */
        default void getUserRoles(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnimplementedUnaryCall(getGetUserRolesMethod(), responseObserver);
        }

        /**
         * <pre>
         * 查询用户权限列表
         * </pre>
         */
        default void getUserPermissions(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnimplementedUnaryCall(getGetUserPermissionsMethod(), responseObserver);
        }

        /**
         * <pre>
         * 查询用户菜单列表
         * </pre>
         */
        default void getUserMenu(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnimplementedUnaryCall(getGetUserMenuMethod(), responseObserver);
        }

        /**
         * <pre>
         * 查询角色菜单列表
         * </pre>
         */
        default void getRoleMenu(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnimplementedUnaryCall(getGetRoleMenuMethod(), responseObserver);
        }

        /**
         * <pre>
         * 查询角色下的用户列表
         * </pre>
         */
        default void userList(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnimplementedUnaryCall(getUserListMethod(), responseObserver);
        }
    }

    /**
     * Base class for the server implementation of the service system_service.
     */
    public static abstract class system_serviceImplBase implements io.grpc.BindableService, AsyncService {

        @Override
        public final io.grpc.ServerServiceDefinition bindService() {
            return system_serviceGrpc.bindService(this);
        }
    }

    /**
     * A stub to allow clients to do asynchronous rpc calls to service system_service.
     */
    public static final class system_serviceStub extends io.grpc.stub.AbstractAsyncStub<system_serviceStub> {
        private system_serviceStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @Override
        protected system_serviceStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new system_serviceStub(channel, callOptions);
        }

        /**
         * <pre>
         * 用户登陆
         * </pre>
         */
        public void login(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnaryCall(getChannel().newCall(getLoginMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * 用户退出登陆
         * </pre>
         */
        public void logout(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnaryCall(getChannel().newCall(getLogoutMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * 验证token
         * </pre>
         */
        public void checkToken(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnaryCall(getChannel().newCall(getCheckTokenMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * 获取用户角色列表
         * </pre>
         */
        public void getUserRoles(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnaryCall(getChannel().newCall(getGetUserRolesMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * 查询用户权限列表
         * </pre>
         */
        public void getUserPermissions(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnaryCall(getChannel().newCall(getGetUserPermissionsMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * 查询用户菜单列表
         * </pre>
         */
        public void getUserMenu(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnaryCall(getChannel().newCall(getGetUserMenuMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * 查询角色菜单列表
         * </pre>
         */
        public void getRoleMenu(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnaryCall(getChannel().newCall(getGetRoleMenuMethod(), getCallOptions()), request, responseObserver);
        }

        /**
         * <pre>
         * 查询角色下的用户列表
         * </pre>
         */
        public void userList(SystemClient.rpc_param request, StreamObserver<SystemClient.rpc_resp> responseObserver) {
            asyncUnaryCall(getChannel().newCall(getUserListMethod(), getCallOptions()), request, responseObserver);
        }
    }

    /**
     * A stub to allow clients to do synchronous rpc calls to service system_service.
     */
    public static final class system_serviceBlockingV2Stub extends io.grpc.stub.AbstractBlockingStub<system_serviceBlockingV2Stub> {
        private system_serviceBlockingV2Stub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @Override
        protected system_serviceBlockingV2Stub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new system_serviceBlockingV2Stub(channel, callOptions);
        }

        /**
         * <pre>
         * 用户登陆
         * </pre>
         */
        public SystemClient.rpc_resp login(SystemClient.rpc_param request) throws io.grpc.StatusException {
            return blockingV2UnaryCall(getChannel(), getLoginMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 用户退出登陆
         * </pre>
         */
        public SystemClient.rpc_resp logout(SystemClient.rpc_param request) throws io.grpc.StatusException {
            return blockingV2UnaryCall(getChannel(), getLogoutMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 验证token
         * </pre>
         */
        public SystemClient.rpc_resp checkToken(SystemClient.rpc_param request) throws io.grpc.StatusException {
            return blockingV2UnaryCall(getChannel(), getCheckTokenMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 获取用户角色列表
         * </pre>
         */
        public SystemClient.rpc_resp getUserRoles(SystemClient.rpc_param request) throws io.grpc.StatusException {
            return blockingV2UnaryCall(getChannel(), getGetUserRolesMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 查询用户权限列表
         * </pre>
         */
        public SystemClient.rpc_resp getUserPermissions(SystemClient.rpc_param request) throws io.grpc.StatusException {
            return blockingV2UnaryCall(getChannel(), getGetUserPermissionsMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 查询用户菜单列表
         * </pre>
         */
        public SystemClient.rpc_resp getUserMenu(SystemClient.rpc_param request) throws io.grpc.StatusException {
            return blockingV2UnaryCall(getChannel(), getGetUserMenuMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 查询角色菜单列表
         * </pre>
         */
        public SystemClient.rpc_resp getRoleMenu(SystemClient.rpc_param request) throws io.grpc.StatusException {
            return blockingV2UnaryCall(getChannel(), getGetRoleMenuMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 查询角色下的用户列表
         * </pre>
         */
        public SystemClient.rpc_resp userList(SystemClient.rpc_param request) throws io.grpc.StatusException {
            return blockingV2UnaryCall(getChannel(), getUserListMethod(), getCallOptions(), request);
        }
    }

    /**
     * A stub to allow clients to do limited synchronous rpc calls to service system_service.
     */
    public static final class system_serviceBlockingStub extends io.grpc.stub.AbstractBlockingStub<system_serviceBlockingStub> {
        private system_serviceBlockingStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @Override
        protected system_serviceBlockingStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new system_serviceBlockingStub(channel, callOptions);
        }

        /**
         * <pre>
         * 用户登陆
         * </pre>
         */
        public SystemClient.rpc_resp login(SystemClient.rpc_param request) {
            return blockingUnaryCall(getChannel(), getLoginMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 用户退出登陆
         * </pre>
         */
        public SystemClient.rpc_resp logout(SystemClient.rpc_param request) {
            return blockingUnaryCall(getChannel(), getLogoutMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 验证token
         * </pre>
         */
        public SystemClient.rpc_resp checkToken(SystemClient.rpc_param request) {
            return blockingUnaryCall(getChannel(), getCheckTokenMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 获取用户角色列表
         * </pre>
         */
        public SystemClient.rpc_resp getUserRoles(SystemClient.rpc_param request) {
            return blockingUnaryCall(getChannel(), getGetUserRolesMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 查询用户权限列表
         * </pre>
         */
        public SystemClient.rpc_resp getUserPermissions(SystemClient.rpc_param request) {
            return blockingUnaryCall(getChannel(), getGetUserPermissionsMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 查询用户菜单列表
         * </pre>
         */
        public SystemClient.rpc_resp getUserMenu(SystemClient.rpc_param request) {
            return blockingUnaryCall(getChannel(), getGetUserMenuMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 查询角色菜单列表
         * </pre>
         */
        public SystemClient.rpc_resp getRoleMenu(SystemClient.rpc_param request) {
            return blockingUnaryCall(getChannel(), getGetRoleMenuMethod(), getCallOptions(), request);
        }

        /**
         * <pre>
         * 查询角色下的用户列表
         * </pre>
         */
        public SystemClient.rpc_resp userList(SystemClient.rpc_param request) {
            return blockingUnaryCall(getChannel(), getUserListMethod(), getCallOptions(), request);
        }
    }

    /**
     * A stub to allow clients to do ListenableFuture-style rpc calls to service system_service.
     */
    public static final class system_serviceFutureStub extends AbstractFutureStub<system_serviceFutureStub> {
        private system_serviceFutureStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            super(channel, callOptions);
        }

        @Override
        protected system_serviceFutureStub build(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
            return new system_serviceFutureStub(channel, callOptions);
        }

        /**
         * <pre>
         * 用户登陆
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<SystemClient.rpc_resp> login(SystemClient.rpc_param request) {
            return futureUnaryCall(getChannel().newCall(getLoginMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * 用户退出登陆
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<SystemClient.rpc_resp> logout(SystemClient.rpc_param request) {
            return futureUnaryCall(getChannel().newCall(getLogoutMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * 验证token
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<SystemClient.rpc_resp> checkToken(SystemClient.rpc_param request) {
            return futureUnaryCall(getChannel().newCall(getCheckTokenMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * 获取用户角色列表
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<SystemClient.rpc_resp> getUserRoles(SystemClient.rpc_param request) {
            return futureUnaryCall(getChannel().newCall(getGetUserRolesMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * 查询用户权限列表
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<SystemClient.rpc_resp> getUserPermissions(SystemClient.rpc_param request) {
            return futureUnaryCall(getChannel().newCall(getGetUserPermissionsMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * 查询用户菜单列表
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<SystemClient.rpc_resp> getUserMenu(SystemClient.rpc_param request) {
            return futureUnaryCall(getChannel().newCall(getGetUserMenuMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * 查询角色菜单列表
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<SystemClient.rpc_resp> getRoleMenu(SystemClient.rpc_param request) {
            return futureUnaryCall(getChannel().newCall(getGetRoleMenuMethod(), getCallOptions()), request);
        }

        /**
         * <pre>
         * 查询角色下的用户列表
         * </pre>
         */
        public com.google.common.util.concurrent.ListenableFuture<SystemClient.rpc_resp> userList(SystemClient.rpc_param request) {
            return futureUnaryCall(getChannel().newCall(getUserListMethod(), getCallOptions()), request);
        }
    }

    private static final int METHODID_LOGIN = 0;
    private static final int METHODID_LOGOUT = 1;
    private static final int METHODID_CHECK_TOKEN = 2;
    private static final int METHODID_GET_USER_ROLES = 3;
    private static final int METHODID_GET_USER_PERMISSIONS = 4;
    private static final int METHODID_GET_USER_MENU = 5;
    private static final int METHODID_GET_ROLE_MENU = 6;
    private static final int METHODID_USER_LIST = 7;

    private static final class MethodHandlers<Req, Resp> implements
            UnaryMethod<Req, Resp>,
            ServerStreamingMethod<Req, Resp>,
            ClientStreamingMethod<Req, Resp>,
            BidiStreamingMethod<Req, Resp> {
        private final AsyncService serviceImpl;
        private final int methodId;

        MethodHandlers(AsyncService serviceImpl, int methodId) {
            this.serviceImpl = serviceImpl;
            this.methodId = methodId;
        }

        @Override
        @SuppressWarnings("unchecked")
        public void invoke(Req request, StreamObserver<Resp> responseObserver) {
            switch (methodId) {
                case METHODID_LOGIN:
                    serviceImpl.login((SystemClient.rpc_param) request, (StreamObserver<SystemClient.rpc_resp>) responseObserver);
                    break;
                case METHODID_LOGOUT:
                    serviceImpl.logout((SystemClient.rpc_param) request, (StreamObserver<SystemClient.rpc_resp>) responseObserver);
                    break;
                case METHODID_CHECK_TOKEN:
                    serviceImpl.checkToken((SystemClient.rpc_param) request, (StreamObserver<SystemClient.rpc_resp>) responseObserver);
                    break;
                case METHODID_GET_USER_ROLES:
                    serviceImpl.getUserRoles((SystemClient.rpc_param) request, (StreamObserver<SystemClient.rpc_resp>) responseObserver);
                    break;
                case METHODID_GET_USER_PERMISSIONS:
                    serviceImpl.getUserPermissions((SystemClient.rpc_param) request, (StreamObserver<SystemClient.rpc_resp>) responseObserver);
                    break;
                case METHODID_GET_USER_MENU:
                    serviceImpl.getUserMenu((SystemClient.rpc_param) request, (StreamObserver<SystemClient.rpc_resp>) responseObserver);
                    break;
                case METHODID_GET_ROLE_MENU:
                    serviceImpl.getRoleMenu((SystemClient.rpc_param) request, (StreamObserver<SystemClient.rpc_resp>) responseObserver);
                    break;
                case METHODID_USER_LIST:
                    serviceImpl.userList((SystemClient.rpc_param) request, (StreamObserver<SystemClient.rpc_resp>) responseObserver);
                    break;
                default:
                    throw new AssertionError();
            }
        }

        @Override
        public StreamObserver<Req> invoke(StreamObserver<Resp> responseObserver) {
            throw new AssertionError();
        }
    }

    public static io.grpc.ServerServiceDefinition bindService(AsyncService service) {
        return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
                .addMethod(
                        getLoginMethod(),
                        asyncUnaryCall(new MethodHandlers<>(service, METHODID_LOGIN)))
                .addMethod(
                        getLogoutMethod(),
                        asyncUnaryCall(new MethodHandlers<>(service, METHODID_LOGOUT)))
                .addMethod(
                        getCheckTokenMethod(),
                        asyncUnaryCall(new MethodHandlers<>(service, METHODID_CHECK_TOKEN)))
                .addMethod(
                        getGetUserRolesMethod(),
                        asyncUnaryCall(new MethodHandlers<>(service, METHODID_GET_USER_ROLES)))
                .addMethod(
                        getGetUserPermissionsMethod(),
                        asyncUnaryCall(new MethodHandlers<>(service, METHODID_GET_USER_PERMISSIONS)))
                .addMethod(
                        getGetUserMenuMethod(),
                        asyncUnaryCall(new MethodHandlers<>(service, METHODID_GET_USER_MENU)))
                .addMethod(
                        getGetRoleMenuMethod(),
                        asyncUnaryCall(new MethodHandlers<>(service, METHODID_GET_ROLE_MENU)))
                .addMethod(
                        getUserListMethod(),
                        asyncUnaryCall(new MethodHandlers<>(service, METHODID_USER_LIST)))
                .build();
    }

    private static abstract class system_serviceBaseDescriptorSupplier
            implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
        system_serviceBaseDescriptorSupplier() {
        }

        @Override
        public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
            return SystemClient.getDescriptor();
        }

        @Override
        public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
            return getFileDescriptor().findServiceByName("system_service");
        }
    }

    private static final class system_serviceFileDescriptorSupplier
            extends system_serviceBaseDescriptorSupplier {
        system_serviceFileDescriptorSupplier() {
        }
    }

    private static final class system_serviceMethodDescriptorSupplier
            extends system_serviceBaseDescriptorSupplier
            implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
        private final String methodName;

        system_serviceMethodDescriptorSupplier(String methodName) {
            this.methodName = methodName;
        }

        @Override
        public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
            return getServiceDescriptor().findMethodByName(methodName);
        }
    }

    private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

    public static io.grpc.ServiceDescriptor getServiceDescriptor() {
        io.grpc.ServiceDescriptor result = serviceDescriptor;
        if (result == null) {
            synchronized (system_serviceGrpc.class) {
                result = serviceDescriptor;
                if (result == null) {
                    serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
                            .setSchemaDescriptor(new system_serviceFileDescriptorSupplier())
                            .addMethod(getLoginMethod())
                            .addMethod(getLogoutMethod())
                            .addMethod(getCheckTokenMethod())
                            .addMethod(getGetUserRolesMethod())
                            .addMethod(getGetUserPermissionsMethod())
                            .addMethod(getGetUserMenuMethod())
                            .addMethod(getGetRoleMenuMethod())
                            .addMethod(getUserListMethod())
                            .build();
                }
            }
        }
        return result;
    }
}
