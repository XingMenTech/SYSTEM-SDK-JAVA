package com.xm.system.sdk.grpc;

import com.google.protobuf.*;
import lombok.Getter;


@Getter
public final class SystemClient {
    private SystemClient() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite registry) {
    }

    public static void registerAllExtensions(ExtensionRegistry registry) {
        registerAllExtensions((ExtensionRegistryLite) registry);
    }

    public interface RpcHeaderOrBuilder extends MessageOrBuilder {

        /**
         * <code>string uuid = 1;</code>
         *
         * @return The uuid.
         */
        String getUuid();

        /**
         * <code>string uuid = 1;</code>
         *
         * @return The bytes for uuid.
         */
        ByteString
        getUuidBytes();

        /**
         * <code>string token = 2;</code>
         *
         * @return The token.
         */
        String getToken();

        /**
         * <code>string token = 2;</code>
         *
         * @return The bytes for token.
         */
        ByteString
        getTokenBytes();
    }

    /**
     * Protobuf type {@code pb.RpcHeader}
     */
    public static final class RpcHeader extends GeneratedMessageV3 implements RpcHeaderOrBuilder {
        private static final long serialVersionUID = 0L;

        // Use RpcHeader.newBuilder() to construct.
        private RpcHeader(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private RpcHeader() {
            uuid_ = "";
            token_ = "";
        }

        @Override
        @SuppressWarnings({"unused"})
        protected Object newInstance(UnusedPrivateParameter unused) {
            return new RpcHeader();
        }

        @Override
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private RpcHeader(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new NullPointerException();
            }
            UnknownFieldSet.Builder unknownFields = UnknownFieldSet.newBuilder();
            try {
                boolean done = false;
                while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0:
                            done = true;
                            break;
                        case 10: {

                            uuid_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 18: {

                            token_ = input.readStringRequireUtf8();
                            break;
                        }
                        default: {
                            if (!parseUnknownField(
                                    input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                            break;
                        }
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            } catch (UninitializedMessageException e) {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(this);
            } catch (java.io.IOException e) {
                throw new InvalidProtocolBufferException(
                        e).setUnfinishedMessage(this);
            } finally {
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }

        public static Descriptors.Descriptor getDescriptor() {
            return SystemClient.internal_static_pb_RpcHeader_descriptor;
        }

        @Override
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemClient.internal_static_pb_RpcHeader_fieldAccessorTable
                    .ensureFieldAccessorsInitialized(
                            SystemClient.RpcHeader.class, SystemClient.RpcHeader.Builder.class);
        }

        public static final int UUID_FIELD_NUMBER = 1;
        private volatile Object uuid_;

        /**
         * <code>string uuid = 1;</code>
         *
         * @return The uuid.
         */
        @Override
        public String getUuid() {
            Object ref = uuid_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                uuid_ = s;
                return s;
            }
        }

        /**
         * <code>string uuid = 1;</code>
         *
         * @return The bytes for uuid.
         */
        @Override
        public ByteString getUuidBytes() {
            Object ref = uuid_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String) ref);
                uuid_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int TOKEN_FIELD_NUMBER = 2;
        private volatile Object token_;

        /**
         * <code>string token = 2;</code>
         *
         * @return The token.
         */
        @Override
        public String getToken() {
            Object ref = token_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                token_ = s;
                return s;
            }
        }

        /**
         * <code>string token = 2;</code>
         *
         * @return The bytes for token.
         */
        @Override
        public ByteString getTokenBytes() {
            Object ref = token_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String) ref);
                token_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        private byte memoizedIsInitialized = -1;

        @Override
        public boolean isInitialized() {
            byte isInitialized = memoizedIsInitialized;
            if (isInitialized == 1) return true;
            if (isInitialized == 0) return false;

            memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws java.io.IOException {
            if (!GeneratedMessageV3.isStringEmpty(uuid_)) {
                GeneratedMessageV3.writeString(output, 1, uuid_);
            }
            if (!GeneratedMessageV3.isStringEmpty(token_)) {
                GeneratedMessageV3.writeString(output, 2, token_);
            }
            unknownFields.writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = memoizedSize;
            if (size != -1) return size;

            size = 0;
            if (!GeneratedMessageV3.isStringEmpty(uuid_)) {
                size += GeneratedMessageV3.computeStringSize(1, uuid_);
            }
            if (!GeneratedMessageV3.isStringEmpty(token_)) {
                size += GeneratedMessageV3.computeStringSize(2, token_);
            }
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemClient.RpcHeader)) {
                return super.equals(obj);
            }
            SystemClient.RpcHeader other = (SystemClient.RpcHeader) obj;

            if (!getUuid().equals(other.getUuid())) return false;
            if (!getToken().equals(other.getToken())) return false;
            return unknownFields.equals(other.unknownFields);
        }

        @Override
        public int hashCode() {
            if (memoizedHashCode != 0) {
                return memoizedHashCode;
            }
            int hash = 41;
            hash = (19 * hash) + getDescriptor().hashCode();
            hash = (37 * hash) + UUID_FIELD_NUMBER;
            hash = (53 * hash) + getUuid().hashCode();
            hash = (37 * hash) + TOKEN_FIELD_NUMBER;
            hash = (53 * hash) + getToken().hashCode();
            hash = (29 * hash) + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static SystemClient.RpcHeader parseFrom(java.nio.ByteBuffer data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.RpcHeader parseFrom(java.nio.ByteBuffer data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.RpcHeader parseFrom(ByteString data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.RpcHeader parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.RpcHeader parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.RpcHeader parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.RpcHeader parseFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.RpcHeader parseFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.RpcHeader parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input);
        }

        public static SystemClient.RpcHeader parseDelimitedFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.RpcHeader parseFrom(CodedInputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.RpcHeader parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SystemClient.RpcHeader prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE
                    ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(BuilderParent parent) {
            return new Builder(parent);
        }

        /**
         * Protobuf type {@code pb.RpcHeader}
         */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SystemClient.RpcHeaderOrBuilder {
            public static Descriptors.Descriptor getDescriptor() {
                return SystemClient.internal_static_pb_RpcHeader_descriptor;
            }

            @Override
            protected FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemClient.internal_static_pb_RpcHeader_fieldAccessorTable
                        .ensureFieldAccessorsInitialized(
                                SystemClient.RpcHeader.class, SystemClient.RpcHeader.Builder.class);
            }

            // Construct using pb.Rpcpb.RpcHeader.newBuilder()
            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(BuilderParent parent) {
                super(parent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override
            public Builder clear() {
                super.clear();
                uuid_ = "";

                token_ = "";

                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return SystemClient.internal_static_pb_RpcHeader_descriptor;
            }

            @Override
            public SystemClient.RpcHeader getDefaultInstanceForType() {
                return SystemClient.RpcHeader.getDefaultInstance();
            }

            @Override
            public SystemClient.RpcHeader build() {
                SystemClient.RpcHeader result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SystemClient.RpcHeader buildPartial() {
                SystemClient.RpcHeader result = new SystemClient.RpcHeader(this);
                result.uuid_ = uuid_;
                result.token_ = token_;
                onBuilt();
                return result;
            }

            @Override
            public Builder clone() {
                return super.clone();
            }

            @Override
            public Builder setField(Descriptors.FieldDescriptor field, Object value) {
                return super.setField(field, value);
            }

            @Override
            public Builder clearField(Descriptors.FieldDescriptor field) {
                return super.clearField(field);
            }

            @Override
            public Builder clearOneof(Descriptors.OneofDescriptor oneof) {
                return super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value) {
                return super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value) {
                return super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SystemClient.RpcHeader) {
                    return mergeFrom((SystemClient.RpcHeader) other);
                } else {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(SystemClient.RpcHeader other) {
                if (other == SystemClient.RpcHeader.getDefaultInstance()) return this;
                if (!other.getUuid().isEmpty()) {
                    uuid_ = other.uuid_;
                    onChanged();
                }
                if (!other.getToken().isEmpty()) {
                    token_ = other.token_;
                    onChanged();
                }
                this.mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override
            public boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                SystemClient.RpcHeader parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                } catch (InvalidProtocolBufferException e) {
                    parsedMessage = (SystemClient.RpcHeader) e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private Object uuid_ = "";

            /**
             * <code>string uuid = 1;</code>
             *
             * @return The uuid.
             */
            public String getUuid() {
                Object ref = uuid_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    uuid_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string uuid = 1;</code>
             *
             * @return The bytes for uuid.
             */
            public ByteString getUuidBytes() {
                Object ref = uuid_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String) ref);
                    uuid_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string uuid = 1;</code>
             *
             * @param value The uuid to set.
             * @return This builder for chaining.
             */
            public Builder setUuid(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                uuid_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string uuid = 1;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearUuid() {

                uuid_ = getDefaultInstance().getUuid();
                onChanged();
                return this;
            }

            /**
             * <code>string uuid = 1;</code>
             *
             * @param value The bytes for uuid to set.
             * @return This builder for chaining.
             */
            public Builder setUuidBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                uuid_ = value;
                onChanged();
                return this;
            }

            private Object token_ = "";

            /**
             * <code>string token = 2;</code>
             *
             * @return The token.
             */
            public String getToken() {
                Object ref = token_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    token_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string token = 2;</code>
             *
             * @return The bytes for token.
             */
            public ByteString getTokenBytes() {
                Object ref = token_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String) ref);
                    token_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string token = 2;</code>
             *
             * @param value The token to set.
             * @return This builder for chaining.
             */
            public Builder setToken(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                token_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string token = 2;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearToken() {

                token_ = getDefaultInstance().getToken();
                onChanged();
                return this;
            }

            /**
             * <code>string token = 2;</code>
             *
             * @param value The bytes for token to set.
             * @return This builder for chaining.
             */
            public Builder setTokenBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                token_ = value;
                onChanged();
                return this;
            }

            @Override
            public Builder setUnknownFields(final UnknownFieldSet unknownFields) {
                return super.setUnknownFields(unknownFields);
            }

            @Override
            public Builder mergeUnknownFields(final UnknownFieldSet unknownFields) {
                return super.mergeUnknownFields(unknownFields);
            }

            // @@protoc_insertion_point(builder_scope:pb.RpcHeader)
        }

        // @@protoc_insertion_point(class_scope:pb.RpcHeader)
        private static final SystemClient.RpcHeader DEFAULT_INSTANCE;

        static {
            DEFAULT_INSTANCE = new SystemClient.RpcHeader();
        }

        public static SystemClient.RpcHeader getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private static final Parser<RpcHeader> PARSER = new AbstractParser<RpcHeader>() {
            @Override
            public RpcHeader parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return new RpcHeader(input, extensionRegistry);
            }
        };

        public static Parser<RpcHeader> parser() {
            return PARSER;
        }

        @Override
        public Parser<RpcHeader> getParserForType() {
            return PARSER;
        }

        @Override
        public SystemClient.RpcHeader getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

    }

    public interface rpc_paramOrBuilder extends MessageOrBuilder {

        /**
         * <code>string app_key = 1;</code>
         *
         * @return The appKey.
         */
        String getAppKey();

        /**
         * <code>string app_key = 1;</code>
         *
         * @return The bytes for appKey.
         */
        ByteString
        getAppKeyBytes();

        /**
         * <code>string data = 2;</code>
         *
         * @return The data.
         */
        String getData();

        /**
         * <code>string data = 2;</code>
         *
         * @return The bytes for data.
         */
        ByteString
        getDataBytes();
    }

    /**
     * Protobuf type {@code pb.rpc_param}
     */
    public static final class rpc_param extends GeneratedMessageV3 implements rpc_paramOrBuilder {
        private static final long serialVersionUID = 0L;

        // Use rpc_param.newBuilder() to construct.
        private rpc_param(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private rpc_param() {
            appKey_ = "";
            data_ = "";
        }

        @Override
        @SuppressWarnings({"unused"})
        protected Object newInstance(UnusedPrivateParameter unused) {
            return new rpc_param();
        }

        @Override
        public UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private rpc_param(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new NullPointerException();
            }
            UnknownFieldSet.Builder unknownFields = UnknownFieldSet.newBuilder();
            try {
                boolean done = false;
                while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0:
                            done = true;
                            break;
                        case 10: {

                            appKey_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 18: {

                            data_ = input.readStringRequireUtf8();
                            break;
                        }
                        default: {
                            if (!parseUnknownField(
                                    input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                            break;
                        }
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            } catch (UninitializedMessageException e) {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(this);
            } catch (java.io.IOException e) {
                throw new InvalidProtocolBufferException(
                        e).setUnfinishedMessage(this);
            } finally {
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }

        public static Descriptors.Descriptor getDescriptor() {
            return SystemClient.internal_static_pb_rpc_param_descriptor;
        }

        @Override
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemClient.internal_static_pb_rpc_param_fieldAccessorTable
                    .ensureFieldAccessorsInitialized(
                            SystemClient.rpc_param.class, SystemClient.rpc_param.Builder.class);
        }

        public static final int APP_KEY_FIELD_NUMBER = 1;
        private volatile Object appKey_;

        /**
         * <code>string app_key = 1;</code>
         *
         * @return The appKey.
         */
        @Override
        public String getAppKey() {
            Object ref = appKey_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                appKey_ = s;
                return s;
            }
        }

        /**
         * <code>string app_key = 1;</code>
         *
         * @return The bytes for appKey.
         */
        @Override
        public ByteString getAppKeyBytes() {
            Object ref = appKey_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String) ref);
                appKey_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int DATA_FIELD_NUMBER = 2;
        private volatile Object data_;

        /**
         * <code>string data = 2;</code>
         *
         * @return The data.
         */
        @Override
        public String getData() {
            Object ref = data_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                data_ = s;
                return s;
            }
        }

        /**
         * <code>string data = 2;</code>
         *
         * @return The bytes for data.
         */
        @Override
        public ByteString getDataBytes() {
            Object ref = data_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                data_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        private byte memoizedIsInitialized = -1;

        @Override
        public boolean isInitialized() {
            byte isInitialized = memoizedIsInitialized;
            if (isInitialized == 1) return true;
            if (isInitialized == 0) return false;

            memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws java.io.IOException {
            if (!GeneratedMessageV3.isStringEmpty(appKey_)) {
                GeneratedMessageV3.writeString(output, 1, appKey_);
            }
            if (!GeneratedMessageV3.isStringEmpty(data_)) {
                GeneratedMessageV3.writeString(output, 2, data_);
            }
            unknownFields.writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = memoizedSize;
            if (size != -1) return size;

            size = 0;
            if (!GeneratedMessageV3.isStringEmpty(appKey_)) {
                size += GeneratedMessageV3.computeStringSize(1, appKey_);
            }
            if (!GeneratedMessageV3.isStringEmpty(data_)) {
                size += GeneratedMessageV3.computeStringSize(2, data_);
            }
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemClient.rpc_param)) {
                return super.equals(obj);
            }
            SystemClient.rpc_param other = (SystemClient.rpc_param) obj;

            if (!getAppKey().equals(other.getAppKey())) return false;
            if (!getData().equals(other.getData())) return false;
            return unknownFields.equals(other.unknownFields);
        }

        @Override
        public int hashCode() {
            if (memoizedHashCode != 0) {
                return memoizedHashCode;
            }
            int hash = 41;
            hash = (19 * hash) + getDescriptor().hashCode();
            hash = (37 * hash) + APP_KEY_FIELD_NUMBER;
            hash = (53 * hash) + getAppKey().hashCode();
            hash = (37 * hash) + DATA_FIELD_NUMBER;
            hash = (53 * hash) + getData().hashCode();
            hash = (29 * hash) + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static SystemClient.rpc_param parseFrom(java.nio.ByteBuffer data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.rpc_param parseFrom(java.nio.ByteBuffer data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.rpc_param parseFrom(ByteString data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.rpc_param parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.rpc_param parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.rpc_param parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.rpc_param parseFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.rpc_param parseFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.rpc_param parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input);
        }

        public static SystemClient.rpc_param parseDelimitedFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.rpc_param parseFrom(CodedInputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.rpc_param parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SystemClient.rpc_param prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE
                    ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(BuilderParent parent) {
            return new Builder(parent);
        }

        /**
         * Protobuf type {@code pb.rpc_param}
         */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements
                // @@protoc_insertion_point(builder_implements:pb.rpc_param)
                SystemClient.rpc_paramOrBuilder {
            public static Descriptors.Descriptor getDescriptor() {
                return SystemClient.internal_static_pb_rpc_param_descriptor;
            }

            @Override
            protected FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemClient.internal_static_pb_rpc_param_fieldAccessorTable
                        .ensureFieldAccessorsInitialized(
                                SystemClient.rpc_param.class, SystemClient.rpc_param.Builder.class);
            }

            // Construct using pb.Rpcpb.rpc_param.newBuilder()
            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(BuilderParent parent) {
                super(parent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override
            public Builder clear() {
                super.clear();
                appKey_ = "";

                data_ = "";

                return this;
            }

            @Override
            public Descriptors.Descriptor
            getDescriptorForType() {
                return SystemClient.internal_static_pb_rpc_param_descriptor;
            }

            @Override
            public SystemClient.rpc_param getDefaultInstanceForType() {
                return SystemClient.rpc_param.getDefaultInstance();
            }

            @Override
            public SystemClient.rpc_param build() {
                SystemClient.rpc_param result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SystemClient.rpc_param buildPartial() {
                SystemClient.rpc_param result = new SystemClient.rpc_param(this);
                result.appKey_ = appKey_;
                result.data_ = data_;
                onBuilt();
                return result;
            }

            @Override
            public Builder clone() {
                return super.clone();
            }

            @Override
            public Builder setField(
                    Descriptors.FieldDescriptor field,
                    Object value) {
                return super.setField(field, value);
            }

            @Override
            public Builder clearField(
                    Descriptors.FieldDescriptor field) {
                return super.clearField(field);
            }

            @Override
            public Builder clearOneof(
                    Descriptors.OneofDescriptor oneof) {
                return super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(
                    Descriptors.FieldDescriptor field,
                    int index, Object value) {
                return super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(
                    Descriptors.FieldDescriptor field,
                    Object value) {
                return super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SystemClient.rpc_param) {
                    return mergeFrom((SystemClient.rpc_param) other);
                } else {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(SystemClient.rpc_param other) {
                if (other == SystemClient.rpc_param.getDefaultInstance()) return this;
                if (!other.getAppKey().isEmpty()) {
                    appKey_ = other.appKey_;
                    onChanged();
                }
                if (!other.getData().isEmpty()) {
                    data_ = other.data_;
                    onChanged();
                }
                this.mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override
            public final boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(
                    CodedInputStream input,
                    ExtensionRegistryLite extensionRegistry)
                    throws java.io.IOException {
                SystemClient.rpc_param parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                } catch (InvalidProtocolBufferException e) {
                    parsedMessage = (SystemClient.rpc_param) e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private Object appKey_ = "";

            /**
             * <code>string app_key = 1;</code>
             *
             * @return The appKey.
             */
            public String getAppKey() {
                Object ref = appKey_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    appKey_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string app_key = 1;</code>
             *
             * @return The bytes for appKey.
             */
            public ByteString
            getAppKeyBytes() {
                Object ref = appKey_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    appKey_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string app_key = 1;</code>
             *
             * @param value The appKey to set.
             * @return This builder for chaining.
             */
            public Builder setAppKey(
                    String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                appKey_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string app_key = 1;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearAppKey() {

                appKey_ = getDefaultInstance().getAppKey();
                onChanged();
                return this;
            }

            /**
             * <code>string app_key = 1;</code>
             *
             * @param value The bytes for appKey to set.
             * @return This builder for chaining.
             */
            public Builder setAppKeyBytes(
                    ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                appKey_ = value;
                onChanged();
                return this;
            }

            private Object data_ = "";

            /**
             * <code>string data = 2;</code>
             *
             * @return The data.
             */
            public String getData() {
                Object ref = data_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    data_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string data = 2;</code>
             *
             * @return The bytes for data.
             */
            public ByteString
            getDataBytes() {
                Object ref = data_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    data_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string data = 2;</code>
             *
             * @param value The data to set.
             * @return This builder for chaining.
             */
            public Builder setData(
                    String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                data_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string data = 2;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearData() {

                data_ = getDefaultInstance().getData();
                onChanged();
                return this;
            }

            /**
             * <code>string data = 2;</code>
             *
             * @param value The bytes for data to set.
             * @return This builder for chaining.
             */
            public Builder setDataBytes(
                    ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                data_ = value;
                onChanged();
                return this;
            }

            @Override
            public final Builder setUnknownFields(final UnknownFieldSet unknownFields) {
                return super.setUnknownFields(unknownFields);
            }

            @Override
            public Builder mergeUnknownFields(final UnknownFieldSet unknownFields) {
                return super.mergeUnknownFields(unknownFields);
            }


            // @@protoc_insertion_point(builder_scope:pb.rpc_param)
        }

        // @@protoc_insertion_point(class_scope:pb.rpc_param)
        private static final SystemClient.rpc_param DEFAULT_INSTANCE;

        static {
            DEFAULT_INSTANCE = new SystemClient.rpc_param();
        }

        public static SystemClient.rpc_param getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private static final Parser<rpc_param> PARSER = new AbstractParser<rpc_param>() {
            @Override
            public rpc_param parsePartialFrom(
                    CodedInputStream input,
                    ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException {
                return new rpc_param(input, extensionRegistry);
            }
        };

        public static Parser<rpc_param> parser() {
            return PARSER;
        }

        @Override
        public Parser<rpc_param> getParserForType() {
            return PARSER;
        }

        @Override
        public SystemClient.rpc_param getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

    }

    public interface rpc_respOrBuilder extends MessageOrBuilder {

        /**
         * <code>int32 code = 1;</code>
         *
         * @return The code.
         */
        int getCode();

        /**
         * <code>string message = 2;</code>
         *
         * @return The message.
         */
        String getMessage();

        /**
         * <code>string message = 2;</code>
         *
         * @return The bytes for message.
         */
        ByteString
        getMessageBytes();

        /**
         * <code>string data = 3;</code>
         *
         * @return The data.
         */
        String getData();

        /**
         * <code>string data = 3;</code>
         *
         * @return The bytes for data.
         */
        ByteString
        getDataBytes();
    }

    /**
     * Protobuf type {@code pb.rpc_resp}
     */
    public static final class rpc_resp extends GeneratedMessageV3 implements rpc_respOrBuilder {
        private static final long serialVersionUID = 0L;

        // Use rpc_resp.newBuilder() to construct.
        private rpc_resp(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private rpc_resp() {
            message_ = "";
            data_ = "";
        }

        @Override
        @SuppressWarnings({"unused"})
        protected Object newInstance(
                UnusedPrivateParameter unused) {
            return new rpc_resp();
        }

        @Override
        public final UnknownFieldSet
        getUnknownFields() {
            return this.unknownFields;
        }

        private rpc_resp(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new NullPointerException();
            }
            UnknownFieldSet.Builder unknownFields = UnknownFieldSet.newBuilder();
            try {
                boolean done = false;
                while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0:
                            done = true;
                            break;
                        case 8: {

                            code_ = input.readInt32();
                            break;
                        }
                        case 18: {

                            message_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 26: {

                            data_ = input.readStringRequireUtf8();
                            break;
                        }
                        default: {
                            if (!parseUnknownField(
                                    input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                            break;
                        }
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            } catch (UninitializedMessageException e) {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(this);
            } catch (java.io.IOException e) {
                throw new InvalidProtocolBufferException(
                        e).setUnfinishedMessage(this);
            } finally {
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }

        public static Descriptors.Descriptor getDescriptor() {
            return SystemClient.internal_static_pb_rpc_resp_descriptor;
        }

        @Override
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemClient.internal_static_pb_rpc_resp_fieldAccessorTable
                    .ensureFieldAccessorsInitialized(
                            SystemClient.rpc_resp.class, SystemClient.rpc_resp.Builder.class);
        }

        public static final int CODE_FIELD_NUMBER = 1;
        private int code_;

        /**
         * <code>int32 code = 1;</code>
         *
         * @return The code.
         */
        @Override
        public int getCode() {
            return code_;
        }

        public static final int MESSAGE_FIELD_NUMBER = 2;
        private volatile Object message_;

        /**
         * <code>string message = 2;</code>
         *
         * @return The message.
         */
        @Override
        public String getMessage() {
            Object ref = message_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                message_ = s;
                return s;
            }
        }

        /**
         * <code>string message = 2;</code>
         *
         * @return The bytes for message.
         */
        @Override
        public ByteString getMessageBytes() {
            Object ref = message_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                message_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int DATA_FIELD_NUMBER = 3;
        private volatile Object data_;

        /**
         * <code>string data = 3;</code>
         *
         * @return The data.
         */
        @Override
        public String getData() {
            Object ref = data_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                data_ = s;
                return s;
            }
        }

        /**
         * <code>string data = 3;</code>
         *
         * @return The bytes for data.
         */
        @Override
        public ByteString getDataBytes() {
            Object ref = data_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                data_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        private byte memoizedIsInitialized = -1;

        @Override
        public boolean isInitialized() {
            byte isInitialized = memoizedIsInitialized;
            if (isInitialized == 1) return true;
            if (isInitialized == 0) return false;

            memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws java.io.IOException {
            if (code_ != 0) {
                output.writeInt32(1, code_);
            }
            if (!GeneratedMessageV3.isStringEmpty(message_)) {
                GeneratedMessageV3.writeString(output, 2, message_);
            }
            if (!GeneratedMessageV3.isStringEmpty(data_)) {
                GeneratedMessageV3.writeString(output, 3, data_);
            }
            unknownFields.writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = memoizedSize;
            if (size != -1) return size;

            size = 0;
            if (code_ != 0) {
                size += CodedOutputStream
                        .computeInt32Size(1, code_);
            }
            if (!GeneratedMessageV3.isStringEmpty(message_)) {
                size += GeneratedMessageV3.computeStringSize(2, message_);
            }
            if (!GeneratedMessageV3.isStringEmpty(data_)) {
                size += GeneratedMessageV3.computeStringSize(3, data_);
            }
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemClient.rpc_resp)) {
                return super.equals(obj);
            }
            SystemClient.rpc_resp other = (SystemClient.rpc_resp) obj;

            if (getCode() != other.getCode()) return false;
            if (!getMessage().equals(other.getMessage())) return false;
            if (!getData().equals(other.getData())) return false;
            return unknownFields.equals(other.unknownFields);
        }

        @Override
        public int hashCode() {
            if (memoizedHashCode != 0) {
                return memoizedHashCode;
            }
            int hash = 41;
            hash = (19 * hash) + getDescriptor().hashCode();
            hash = (37 * hash) + CODE_FIELD_NUMBER;
            hash = (53 * hash) + getCode();
            hash = (37 * hash) + MESSAGE_FIELD_NUMBER;
            hash = (53 * hash) + getMessage().hashCode();
            hash = (37 * hash) + DATA_FIELD_NUMBER;
            hash = (53 * hash) + getData().hashCode();
            hash = (29 * hash) + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static SystemClient.rpc_resp parseFrom(java.nio.ByteBuffer data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.rpc_resp parseFrom(java.nio.ByteBuffer data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.rpc_resp parseFrom(ByteString data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.rpc_resp parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.rpc_resp parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.rpc_resp parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.rpc_resp parseFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.rpc_resp parseFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.rpc_resp parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input);
        }

        public static SystemClient.rpc_resp parseDelimitedFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.rpc_resp parseFrom(CodedInputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.rpc_resp parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SystemClient.rpc_resp prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE
                    ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(BuilderParent parent) {
            return new Builder(parent);
        }

        /**
         * Protobuf type {@code pb.rpc_resp}
         */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements
                // @@protoc_insertion_point(builder_implements:pb.rpc_resp)
                SystemClient.rpc_respOrBuilder {
            public static Descriptors.Descriptor getDescriptor() {
                return SystemClient.internal_static_pb_rpc_resp_descriptor;
            }

            @Override
            protected FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemClient.internal_static_pb_rpc_resp_fieldAccessorTable
                        .ensureFieldAccessorsInitialized(
                                SystemClient.rpc_resp.class, SystemClient.rpc_resp.Builder.class);
            }

            // Construct using pb.Rpcpb.rpc_resp.newBuilder()
            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(BuilderParent parent) {
                super(parent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override
            public Builder clear() {
                super.clear();
                code_ = 0;

                message_ = "";

                data_ = "";

                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return SystemClient.internal_static_pb_rpc_resp_descriptor;
            }

            @Override
            public SystemClient.rpc_resp getDefaultInstanceForType() {
                return SystemClient.rpc_resp.getDefaultInstance();
            }

            @Override
            public SystemClient.rpc_resp build() {
                SystemClient.rpc_resp result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SystemClient.rpc_resp buildPartial() {
                SystemClient.rpc_resp result = new SystemClient.rpc_resp(this);
                result.code_ = code_;
                result.message_ = message_;
                result.data_ = data_;
                onBuilt();
                return result;
            }

            @Override
            public Builder clone() {
                return super.clone();
            }

            @Override
            public Builder setField(Descriptors.FieldDescriptor field, Object value) {
                return super.setField(field, value);
            }

            @Override
            public Builder clearField(Descriptors.FieldDescriptor field) {
                return super.clearField(field);
            }

            @Override
            public Builder clearOneof(Descriptors.OneofDescriptor oneof) {
                return super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value) {
                return super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value) {
                return super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SystemClient.rpc_resp) {
                    return mergeFrom((SystemClient.rpc_resp) other);
                } else {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(SystemClient.rpc_resp other) {
                if (other == SystemClient.rpc_resp.getDefaultInstance()) return this;
                if (other.getCode() != 0) {
                    setCode(other.getCode());
                }
                if (!other.getMessage().isEmpty()) {
                    message_ = other.message_;
                    onChanged();
                }
                if (!other.getData().isEmpty()) {
                    data_ = other.data_;
                    onChanged();
                }
                this.mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override
            public boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                SystemClient.rpc_resp parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                } catch (InvalidProtocolBufferException e) {
                    parsedMessage = (SystemClient.rpc_resp) e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private int code_;

            /**
             * <code>int32 code = 1;</code>
             *
             * @return The code.
             */
            @Override
            public int getCode() {
                return code_;
            }

            /**
             * <code>int32 code = 1;</code>
             *
             * @param value The code to set.
             * @return This builder for chaining.
             */
            public Builder setCode(int value) {

                code_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>int32 code = 1;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearCode() {

                code_ = 0;
                onChanged();
                return this;
            }

            private Object message_ = "";

            /**
             * <code>string message = 2;</code>
             *
             * @return The message.
             */
            public String getMessage() {
                Object ref = message_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    message_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string message = 2;</code>
             *
             * @return The bytes for message.
             */
            public ByteString getMessageBytes() {
                Object ref = message_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    message_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string message = 2;</code>
             *
             * @param value The message to set.
             * @return This builder for chaining.
             */
            public Builder setMessage(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                message_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string message = 2;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearMessage() {

                message_ = getDefaultInstance().getMessage();
                onChanged();
                return this;
            }

            /**
             * <code>string message = 2;</code>
             *
             * @param value The bytes for message to set.
             * @return This builder for chaining.
             */
            public Builder setMessageBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                message_ = value;
                onChanged();
                return this;
            }

            private Object data_ = "";

            /**
             * <code>string data = 3;</code>
             *
             * @return The data.
             */
            public String getData() {
                Object ref = data_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    data_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string data = 3;</code>
             *
             * @return The bytes for data.
             */
            public ByteString getDataBytes() {
                Object ref = data_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    data_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string data = 3;</code>
             *
             * @param value The data to set.
             * @return This builder for chaining.
             */
            public Builder setData(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                data_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string data = 3;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearData() {

                data_ = getDefaultInstance().getData();
                onChanged();
                return this;
            }

            /**
             * <code>string data = 3;</code>
             *
             * @param value The bytes for data to set.
             * @return This builder for chaining.
             */
            public Builder setDataBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                data_ = value;
                onChanged();
                return this;
            }

            @Override
            public Builder setUnknownFields(final UnknownFieldSet unknownFields) {
                return super.setUnknownFields(unknownFields);
            }

            @Override
            public Builder mergeUnknownFields(final UnknownFieldSet unknownFields) {
                return super.mergeUnknownFields(unknownFields);
            }

            // @@protoc_insertion_point(builder_scope:pb.rpc_resp)
        }

        // @@protoc_insertion_point(class_scope:pb.rpc_resp)
        private static final SystemClient.rpc_resp DEFAULT_INSTANCE;

        static {
            DEFAULT_INSTANCE = new SystemClient.rpc_resp();
        }

        public static SystemClient.rpc_resp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private static final Parser<rpc_resp> PARSER = new AbstractParser<rpc_resp>() {
            @Override
            public rpc_resp parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return new rpc_resp(input, extensionRegistry);
            }
        };

        public static Parser<rpc_resp> parser() {
            return PARSER;
        }

        @Override
        public Parser<rpc_resp> getParserForType() {
            return PARSER;
        }

        @Override
        public SystemClient.rpc_resp getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

    }

    public interface LoginReqOrBuilder extends MessageOrBuilder {

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return Whether the header field is set.
         */
        boolean hasHeader();

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return The header.
         */
        SystemClient.RpcHeader getHeader();

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         */
        SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder();

        /**
         * <pre>
         * 用户名
         * </pre>
         *
         * <code>string user_name = 2;</code>
         *
         * @return The userName.
         */
        String getUserName();

        /**
         * <pre>
         * 用户名
         * </pre>
         *
         * <code>string user_name = 2;</code>
         *
         * @return The bytes for userName.
         */
        ByteString
        getUserNameBytes();

        /**
         * <pre>
         * 密码
         * </pre>
         *
         * <code>string password = 3;</code>
         *
         * @return The password.
         */
        String getPassword();

        /**
         * <pre>
         * 密码
         * </pre>
         *
         * <code>string password = 3;</code>
         *
         * @return The bytes for password.
         */
        ByteString
        getPasswordBytes();
    }

    /**
     * Protobuf type {@code pb.LoginReq}
     */
    public static final class LoginReq extends GeneratedMessageV3 implements LoginReqOrBuilder {
        private static final long serialVersionUID = 0L;

        // Use LoginReq.newBuilder() to construct.
        private LoginReq(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private LoginReq() {
            userName_ = "";
            password_ = "";
        }

        @Override
        @SuppressWarnings({"unused"})
        protected Object newInstance(UnusedPrivateParameter unused) {
            return new LoginReq();
        }

        @Override
        public UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private LoginReq(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new NullPointerException();
            }
            UnknownFieldSet.Builder unknownFields = UnknownFieldSet.newBuilder();
            try {
                boolean done = false;
                while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0:
                            done = true;
                            break;
                        case 10: {
                            SystemClient.RpcHeader.Builder subBuilder = null;
                            if (header_ != null) {
                                subBuilder = header_.toBuilder();
                            }
                            header_ = input.readMessage(SystemClient.RpcHeader.parser(), extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(header_);
                                header_ = subBuilder.buildPartial();
                            }

                            break;
                        }
                        case 18: {

                            userName_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 26: {

                            password_ = input.readStringRequireUtf8();
                            break;
                        }
                        default: {
                            if (!parseUnknownField(
                                    input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                            break;
                        }
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            } catch (UninitializedMessageException e) {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(this);
            } catch (java.io.IOException e) {
                throw new InvalidProtocolBufferException(
                        e).setUnfinishedMessage(this);
            } finally {
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }

        public static Descriptors.Descriptor getDescriptor() {
            return SystemClient.internal_static_pb_LoginReq_descriptor;
        }

        @Override
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemClient.internal_static_pb_LoginReq_fieldAccessorTable
                    .ensureFieldAccessorsInitialized(
                            SystemClient.LoginReq.class, SystemClient.LoginReq.Builder.class);
        }

        public static final int HEADER_FIELD_NUMBER = 1;
        private SystemClient.RpcHeader header_;

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return Whether the header field is set.
         */
        @Override
        public boolean hasHeader() {
            return header_ != null;
        }

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return The header.
         */
        @Override
        public SystemClient.RpcHeader getHeader() {
            return header_ == null ? SystemClient.RpcHeader.getDefaultInstance() : header_;
        }

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         */
        @Override
        public SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder() {
            return getHeader();
        }

        public static final int USER_NAME_FIELD_NUMBER = 2;
        private volatile Object userName_;

        /**
         * <pre>
         * 用户名
         * </pre>
         *
         * <code>string user_name = 2;</code>
         *
         * @return The userName.
         */
        @Override
        public String getUserName() {
            Object ref = userName_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs = (ByteString) ref;
                String s = bs.toStringUtf8();
                userName_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 用户名
         * </pre>
         *
         * <code>string user_name = 2;</code>
         *
         * @return The bytes for userName.
         */
        @Override
        public ByteString getUserNameBytes() {
            Object ref = userName_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String) ref);
                userName_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int PASSWORD_FIELD_NUMBER = 3;
        private volatile Object password_;

        /**
         * <pre>
         * 密码
         * </pre>
         *
         * <code>string password = 3;</code>
         *
         * @return The password.
         */
        @Override
        public String getPassword() {
            Object ref = password_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs = (ByteString) ref;
                String s = bs.toStringUtf8();
                password_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 密码
         * </pre>
         *
         * <code>string password = 3;</code>
         *
         * @return The bytes for password.
         */
        @Override
        public ByteString getPasswordBytes() {
            Object ref = password_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String) ref);
                password_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        private byte memoizedIsInitialized = -1;

        @Override
        public boolean isInitialized() {
            byte isInitialized = memoizedIsInitialized;
            if (isInitialized == 1) return true;
            if (isInitialized == 0) return false;

            memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws java.io.IOException {
            if (header_ != null) {
                output.writeMessage(1, getHeader());
            }
            if (!GeneratedMessageV3.isStringEmpty(userName_)) {
                GeneratedMessageV3.writeString(output, 2, userName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(password_)) {
                GeneratedMessageV3.writeString(output, 3, password_);
            }
            unknownFields.writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = memoizedSize;
            if (size != -1) return size;

            size = 0;
            if (header_ != null) {
                size += CodedOutputStream
                        .computeMessageSize(1, getHeader());
            }
            if (!GeneratedMessageV3.isStringEmpty(userName_)) {
                size += GeneratedMessageV3.computeStringSize(2, userName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(password_)) {
                size += GeneratedMessageV3.computeStringSize(3, password_);
            }
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemClient.LoginReq)) {
                return super.equals(obj);
            }
            SystemClient.LoginReq other = (SystemClient.LoginReq) obj;

            if (hasHeader() != other.hasHeader()) return false;
            if (hasHeader()) {
                if (!getHeader()
                        .equals(other.getHeader())) return false;
            }
            if (!getUserName().equals(other.getUserName())) return false;
            if (!getPassword().equals(other.getPassword())) return false;
            return unknownFields.equals(other.unknownFields);
        }

        @Override
        public int hashCode() {
            if (memoizedHashCode != 0) {
                return memoizedHashCode;
            }
            int hash = 41;
            hash = (19 * hash) + getDescriptor().hashCode();
            if (hasHeader()) {
                hash = (37 * hash) + HEADER_FIELD_NUMBER;
                hash = (53 * hash) + getHeader().hashCode();
            }
            hash = (37 * hash) + USER_NAME_FIELD_NUMBER;
            hash = (53 * hash) + getUserName().hashCode();
            hash = (37 * hash) + PASSWORD_FIELD_NUMBER;
            hash = (53 * hash) + getPassword().hashCode();
            hash = (29 * hash) + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static SystemClient.LoginReq parseFrom(java.nio.ByteBuffer data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.LoginReq parseFrom(java.nio.ByteBuffer data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.LoginReq parseFrom(ByteString data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.LoginReq parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.LoginReq parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.LoginReq parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.LoginReq parseFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.LoginReq parseFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.LoginReq parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input);
        }

        public static SystemClient.LoginReq parseDelimitedFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.LoginReq parseFrom(CodedInputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.LoginReq parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SystemClient.LoginReq prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE
                    ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(BuilderParent parent) {
            return new Builder(parent);
        }

        /**
         * Protobuf type {@code pb.LoginReq}
         */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements
                // @@protoc_insertion_point(builder_implements:pb.LoginReq)
                SystemClient.LoginReqOrBuilder {
            public static Descriptors.Descriptor getDescriptor() {
                return SystemClient.internal_static_pb_LoginReq_descriptor;
            }

            @Override
            protected FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemClient.internal_static_pb_LoginReq_fieldAccessorTable
                        .ensureFieldAccessorsInitialized(
                                SystemClient.LoginReq.class, SystemClient.LoginReq.Builder.class);
            }

            // Construct using pb.Rpcpb.LoginReq.newBuilder()
            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(BuilderParent parent) {
                super(parent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3
                        .alwaysUseFieldBuilders) {
                }
            }

            @Override
            public Builder clear() {
                super.clear();
                if (headerBuilder_ == null) {
                    header_ = null;
                } else {
                    header_ = null;
                    headerBuilder_ = null;
                }
                userName_ = "";

                password_ = "";

                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return SystemClient.internal_static_pb_LoginReq_descriptor;
            }

            @Override
            public SystemClient.LoginReq getDefaultInstanceForType() {
                return SystemClient.LoginReq.getDefaultInstance();
            }

            @Override
            public SystemClient.LoginReq build() {
                SystemClient.LoginReq result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SystemClient.LoginReq buildPartial() {
                SystemClient.LoginReq result = new SystemClient.LoginReq(this);
                if (headerBuilder_ == null) {
                    result.header_ = header_;
                } else {
                    result.header_ = headerBuilder_.build();
                }
                result.userName_ = userName_;
                result.password_ = password_;
                onBuilt();
                return result;
            }

            @Override
            public Builder clone() {
                return super.clone();
            }

            @Override
            public Builder setField(Descriptors.FieldDescriptor field, Object value) {
                return super.setField(field, value);
            }

            @Override
            public Builder clearField(Descriptors.FieldDescriptor field) {
                return super.clearField(field);
            }

            @Override
            public Builder clearOneof(Descriptors.OneofDescriptor oneof) {
                return super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value) {
                return super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value) {
                return super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SystemClient.LoginReq) {
                    return mergeFrom((SystemClient.LoginReq) other);
                } else {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(SystemClient.LoginReq other) {
                if (other == SystemClient.LoginReq.getDefaultInstance()) return this;
                if (other.hasHeader()) {
                    mergeHeader(other.getHeader());
                }
                if (!other.getUserName().isEmpty()) {
                    userName_ = other.userName_;
                    onChanged();
                }
                if (!other.getPassword().isEmpty()) {
                    password_ = other.password_;
                    onChanged();
                }
                this.mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override
            public boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                SystemClient.LoginReq parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                } catch (InvalidProtocolBufferException e) {
                    parsedMessage = (SystemClient.LoginReq) e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private SystemClient.RpcHeader header_;
            private SingleFieldBuilderV3<RpcHeader, RpcHeader.Builder, RpcHeaderOrBuilder> headerBuilder_;

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             *
             * @return Whether the header field is set.
             */
            public boolean hasHeader() {
                return headerBuilder_ != null || header_ != null;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             *
             * @return The header.
             */
            public SystemClient.RpcHeader getHeader() {
                if (headerBuilder_ == null) {
                    return header_ == null ? SystemClient.RpcHeader.getDefaultInstance() : header_;
                } else {
                    return headerBuilder_.getMessage();
                }
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder setHeader(SystemClient.RpcHeader value) {
                if (headerBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    header_ = value;
                    onChanged();
                } else {
                    headerBuilder_.setMessage(value);
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder setHeader(SystemClient.RpcHeader.Builder builderForValue) {
                if (headerBuilder_ == null) {
                    header_ = builderForValue.build();
                    onChanged();
                } else {
                    headerBuilder_.setMessage(builderForValue.build());
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder mergeHeader(SystemClient.RpcHeader value) {
                if (headerBuilder_ == null) {
                    if (header_ != null) {
                        header_ =
                                SystemClient.RpcHeader.newBuilder(header_).mergeFrom(value).buildPartial();
                    } else {
                        header_ = value;
                    }
                    onChanged();
                } else {
                    headerBuilder_.mergeFrom(value);
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder clearHeader() {
                if (headerBuilder_ == null) {
                    header_ = null;
                    onChanged();
                } else {
                    header_ = null;
                    headerBuilder_ = null;
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public SystemClient.RpcHeader.Builder getHeaderBuilder() {

                onChanged();
                return getHeaderFieldBuilder().getBuilder();
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder() {
                if (headerBuilder_ != null) {
                    return headerBuilder_.getMessageOrBuilder();
                } else {
                    return header_ == null ?
                            SystemClient.RpcHeader.getDefaultInstance() : header_;
                }
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            private SingleFieldBuilderV3<RpcHeader, RpcHeader.Builder, RpcHeaderOrBuilder> getHeaderFieldBuilder() {
                if (headerBuilder_ == null) {
                    headerBuilder_ = new SingleFieldBuilderV3<>(
                            getHeader(),
                            getParentForChildren(),
                            isClean());
                    header_ = null;
                }
                return headerBuilder_;
            }

            private Object userName_ = "";

            /**
             * <pre>
             * 用户名
             * </pre>
             *
             * <code>string user_name = 2;</code>
             *
             * @return The userName.
             */
            public String getUserName() {
                Object ref = userName_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    userName_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 用户名
             * </pre>
             *
             * <code>string user_name = 2;</code>
             *
             * @return The bytes for userName.
             */
            public ByteString getUserNameBytes() {
                Object ref = userName_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    userName_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 用户名
             * </pre>
             *
             * <code>string user_name = 2;</code>
             *
             * @param value The userName to set.
             * @return This builder for chaining.
             */
            public Builder setUserName(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                userName_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 用户名
             * </pre>
             *
             * <code>string user_name = 2;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearUserName() {

                userName_ = getDefaultInstance().getUserName();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 用户名
             * </pre>
             *
             * <code>string user_name = 2;</code>
             *
             * @param value The bytes for userName to set.
             * @return This builder for chaining.
             */
            public Builder setUserNameBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                userName_ = value;
                onChanged();
                return this;
            }

            private Object password_ = "";

            /**
             * <pre>
             * 密码
             * </pre>
             *
             * <code>string password = 3;</code>
             *
             * @return The password.
             */
            public String getPassword() {
                Object ref = password_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    password_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 密码
             * </pre>
             *
             * <code>string password = 3;</code>
             *
             * @return The bytes for password.
             */
            public ByteString getPasswordBytes() {
                Object ref = password_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    password_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 密码
             * </pre>
             *
             * <code>string password = 3;</code>
             *
             * @param value The password to set.
             * @return This builder for chaining.
             */
            public Builder setPassword(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                password_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 密码
             * </pre>
             *
             * <code>string password = 3;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearPassword() {

                password_ = getDefaultInstance().getPassword();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 密码
             * </pre>
             *
             * <code>string password = 3;</code>
             *
             * @param value The bytes for password to set.
             * @return This builder for chaining.
             */
            public Builder setPasswordBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                password_ = value;
                onChanged();
                return this;
            }

            @Override
            public Builder setUnknownFields(final UnknownFieldSet unknownFields) {
                return super.setUnknownFields(unknownFields);
            }

            @Override
            public Builder mergeUnknownFields(final UnknownFieldSet unknownFields) {
                return super.mergeUnknownFields(unknownFields);
            }


            // @@protoc_insertion_point(builder_scope:pb.LoginReq)
        }

        // @@protoc_insertion_point(class_scope:pb.LoginReq)
        private static final SystemClient.LoginReq DEFAULT_INSTANCE;

        static {
            DEFAULT_INSTANCE = new SystemClient.LoginReq();
        }

        public static SystemClient.LoginReq getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private static final Parser<LoginReq> PARSER = new AbstractParser<LoginReq>() {
            @Override
            public LoginReq parsePartialFrom(
                    CodedInputStream input,
                    ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException {
                return new LoginReq(input, extensionRegistry);
            }
        };

        public static Parser<LoginReq> parser() {
            return PARSER;
        }

        @Override
        public Parser<LoginReq> getParserForType() {
            return PARSER;
        }

        @Override
        public SystemClient.LoginReq getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

    }

    public interface UserRoleMenuReqOrBuilder extends MessageOrBuilder {

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return Whether the header field is set.
         */
        boolean hasHeader();

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return The header.
         */
        SystemClient.RpcHeader getHeader();

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         */
        SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder();

        /**
         * <pre>
         * 角色ID
         * </pre>
         *
         * <code>int64 role_id = 2;</code>
         *
         * @return The roleId.
         */
        long getRoleId();
    }

    /**
     * Protobuf type {@code pb.UserRoleMenuReq}
     */
    public static final class UserRoleMenuReq extends GeneratedMessageV3 implements UserRoleMenuReqOrBuilder {
        private static final long serialVersionUID = 0L;

        // Use UserRoleMenuReq.newBuilder() to construct.
        private UserRoleMenuReq(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private UserRoleMenuReq() {
        }

        @Override
        @SuppressWarnings({"unused"})
        protected Object newInstance(UnusedPrivateParameter unused) {
            return new UserRoleMenuReq();
        }

        @Override
        public UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private UserRoleMenuReq(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new NullPointerException();
            }
            UnknownFieldSet.Builder unknownFields =
                    UnknownFieldSet.newBuilder();
            try {
                boolean done = false;
                while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0:
                            done = true;
                            break;
                        case 10: {
                            SystemClient.RpcHeader.Builder subBuilder = null;
                            if (header_ != null) {
                                subBuilder = header_.toBuilder();
                            }
                            header_ = input.readMessage(SystemClient.RpcHeader.parser(), extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(header_);
                                header_ = subBuilder.buildPartial();
                            }

                            break;
                        }
                        case 16: {

                            roleId_ = input.readInt64();
                            break;
                        }
                        default: {
                            if (!parseUnknownField(
                                    input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                            break;
                        }
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            } catch (UninitializedMessageException e) {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(this);
            } catch (java.io.IOException e) {
                throw new InvalidProtocolBufferException(
                        e).setUnfinishedMessage(this);
            } finally {
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }

        public static Descriptors.Descriptor getDescriptor() {
            return SystemClient.internal_static_pb_UserRoleMenuReq_descriptor;
        }

        @Override
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemClient.internal_static_pb_UserRoleMenuReq_fieldAccessorTable
                    .ensureFieldAccessorsInitialized(
                            SystemClient.UserRoleMenuReq.class, SystemClient.UserRoleMenuReq.Builder.class);
        }

        public static final int HEADER_FIELD_NUMBER = 1;
        private SystemClient.RpcHeader header_;

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return Whether the header field is set.
         */
        @Override
        public boolean hasHeader() {
            return header_ != null;
        }

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return The header.
         */
        @Override
        public SystemClient.RpcHeader getHeader() {
            return header_ == null ? SystemClient.RpcHeader.getDefaultInstance() : header_;
        }

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         */
        @Override
        public SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder() {
            return getHeader();
        }

        public static final int ROLE_ID_FIELD_NUMBER = 2;
        private long roleId_;

        /**
         * <pre>
         * 角色ID
         * </pre>
         *
         * <code>int64 role_id = 2;</code>
         *
         * @return The roleId.
         */
        @Override
        public long getRoleId() {
            return roleId_;
        }

        private byte memoizedIsInitialized = -1;

        @Override
        public boolean isInitialized() {
            byte isInitialized = memoizedIsInitialized;
            if (isInitialized == 1) return true;
            if (isInitialized == 0) return false;

            memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws java.io.IOException {
            if (header_ != null) {
                output.writeMessage(1, getHeader());
            }
            if (roleId_ != 0L) {
                output.writeInt64(2, roleId_);
            }
            unknownFields.writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = memoizedSize;
            if (size != -1) return size;

            size = 0;
            if (header_ != null) {
                size += CodedOutputStream
                        .computeMessageSize(1, getHeader());
            }
            if (roleId_ != 0L) {
                size += CodedOutputStream
                        .computeInt64Size(2, roleId_);
            }
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemClient.UserRoleMenuReq)) {
                return super.equals(obj);
            }
            SystemClient.UserRoleMenuReq other = (SystemClient.UserRoleMenuReq) obj;

            if (hasHeader() != other.hasHeader()) return false;
            if (hasHeader()) {
                if (!getHeader()
                        .equals(other.getHeader())) return false;
            }
            if (getRoleId() != other.getRoleId()) return false;
            return unknownFields.equals(other.unknownFields);
        }

        @Override
        public int hashCode() {
            if (memoizedHashCode != 0) {
                return memoizedHashCode;
            }
            int hash = 41;
            hash = (19 * hash) + getDescriptor().hashCode();
            if (hasHeader()) {
                hash = (37 * hash) + HEADER_FIELD_NUMBER;
                hash = (53 * hash) + getHeader().hashCode();
            }
            hash = (37 * hash) + ROLE_ID_FIELD_NUMBER;
            hash = (53 * hash) + Internal.hashLong(
                    getRoleId());
            hash = (29 * hash) + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static SystemClient.UserRoleMenuReq parseFrom(java.nio.ByteBuffer data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.UserRoleMenuReq parseFrom(java.nio.ByteBuffer data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.UserRoleMenuReq parseFrom(ByteString data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.UserRoleMenuReq parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.UserRoleMenuReq parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.UserRoleMenuReq parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.UserRoleMenuReq parseFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.UserRoleMenuReq parseFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.UserRoleMenuReq parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input);
        }

        public static SystemClient.UserRoleMenuReq parseDelimitedFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.UserRoleMenuReq parseFrom(CodedInputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.UserRoleMenuReq parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SystemClient.UserRoleMenuReq prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE
                    ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(BuilderParent parent) {
            Builder builder = new Builder(parent);
            return builder;
        }

        /**
         * Protobuf type {@code pb.UserRoleMenuReq}
         */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements
                // @@protoc_insertion_point(builder_implements:pb.UserRoleMenuReq)
                SystemClient.UserRoleMenuReqOrBuilder {
            public static Descriptors.Descriptor getDescriptor() {
                return SystemClient.internal_static_pb_UserRoleMenuReq_descriptor;
            }

            @Override
            protected FieldAccessorTable
            internalGetFieldAccessorTable() {
                return SystemClient.internal_static_pb_UserRoleMenuReq_fieldAccessorTable
                        .ensureFieldAccessorsInitialized(
                                SystemClient.UserRoleMenuReq.class, SystemClient.UserRoleMenuReq.Builder.class);
            }

            // Construct using pb.Rpcpb.UserRoleMenuReq.newBuilder()
            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(
                    BuilderParent parent) {
                super(parent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3
                        .alwaysUseFieldBuilders) {
                }
            }

            @Override
            public Builder clear() {
                super.clear();
                if (headerBuilder_ == null) {
                    header_ = null;
                } else {
                    header_ = null;
                    headerBuilder_ = null;
                }
                roleId_ = 0L;

                return this;
            }

            @Override
            public Descriptors.Descriptor
            getDescriptorForType() {
                return SystemClient.internal_static_pb_UserRoleMenuReq_descriptor;
            }

            @Override
            public SystemClient.UserRoleMenuReq getDefaultInstanceForType() {
                return SystemClient.UserRoleMenuReq.getDefaultInstance();
            }

            @Override
            public SystemClient.UserRoleMenuReq build() {
                SystemClient.UserRoleMenuReq result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SystemClient.UserRoleMenuReq buildPartial() {
                SystemClient.UserRoleMenuReq result = new SystemClient.UserRoleMenuReq(this);
                if (headerBuilder_ == null) {
                    result.header_ = header_;
                } else {
                    result.header_ = headerBuilder_.build();
                }
                result.roleId_ = roleId_;
                onBuilt();
                return result;
            }

            @Override
            public Builder clone() {
                return super.clone();
            }

            @Override
            public Builder setField(
                    Descriptors.FieldDescriptor field,
                    Object value) {
                return super.setField(field, value);
            }

            @Override
            public Builder clearField(
                    Descriptors.FieldDescriptor field) {
                return super.clearField(field);
            }

            @Override
            public Builder clearOneof(
                    Descriptors.OneofDescriptor oneof) {
                return super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(
                    Descriptors.FieldDescriptor field,
                    int index, Object value) {
                return super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(
                    Descriptors.FieldDescriptor field,
                    Object value) {
                return super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SystemClient.UserRoleMenuReq) {
                    return mergeFrom((SystemClient.UserRoleMenuReq) other);
                } else {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(SystemClient.UserRoleMenuReq other) {
                if (other == SystemClient.UserRoleMenuReq.getDefaultInstance()) return this;
                if (other.hasHeader()) {
                    mergeHeader(other.getHeader());
                }
                if (other.getRoleId() != 0L) {
                    setRoleId(other.getRoleId());
                }
                this.mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override
            public final boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(
                    CodedInputStream input,
                    ExtensionRegistryLite extensionRegistry)
                    throws java.io.IOException {
                SystemClient.UserRoleMenuReq parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                } catch (InvalidProtocolBufferException e) {
                    parsedMessage = (SystemClient.UserRoleMenuReq) e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private SystemClient.RpcHeader header_;
            private SingleFieldBuilderV3<RpcHeader, RpcHeader.Builder, RpcHeaderOrBuilder> headerBuilder_;

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             *
             * @return Whether the header field is set.
             */
            public boolean hasHeader() {
                return headerBuilder_ != null || header_ != null;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             *
             * @return The header.
             */
            public SystemClient.RpcHeader getHeader() {
                if (headerBuilder_ == null) {
                    return header_ == null ? SystemClient.RpcHeader.getDefaultInstance() : header_;
                } else {
                    return headerBuilder_.getMessage();
                }
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder setHeader(SystemClient.RpcHeader value) {
                if (headerBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    header_ = value;
                    onChanged();
                } else {
                    headerBuilder_.setMessage(value);
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder setHeader(
                    SystemClient.RpcHeader.Builder builderForValue) {
                if (headerBuilder_ == null) {
                    header_ = builderForValue.build();
                    onChanged();
                } else {
                    headerBuilder_.setMessage(builderForValue.build());
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder mergeHeader(SystemClient.RpcHeader value) {
                if (headerBuilder_ == null) {
                    if (header_ != null) {
                        header_ =
                                SystemClient.RpcHeader.newBuilder(header_).mergeFrom(value).buildPartial();
                    } else {
                        header_ = value;
                    }
                    onChanged();
                } else {
                    headerBuilder_.mergeFrom(value);
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder clearHeader() {
                if (headerBuilder_ == null) {
                    header_ = null;
                    onChanged();
                } else {
                    header_ = null;
                    headerBuilder_ = null;
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public SystemClient.RpcHeader.Builder getHeaderBuilder() {

                onChanged();
                return getHeaderFieldBuilder().getBuilder();
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder() {
                if (headerBuilder_ != null) {
                    return headerBuilder_.getMessageOrBuilder();
                } else {
                    return header_ == null ?
                            SystemClient.RpcHeader.getDefaultInstance() : header_;
                }
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            private SingleFieldBuilderV3<RpcHeader, RpcHeader.Builder, RpcHeaderOrBuilder> getHeaderFieldBuilder() {
                if (headerBuilder_ == null) {
                    headerBuilder_ = new SingleFieldBuilderV3<
                            RpcHeader, RpcHeader.Builder, RpcHeaderOrBuilder>(
                            getHeader(),
                            getParentForChildren(),
                            isClean());
                    header_ = null;
                }
                return headerBuilder_;
            }

            private long roleId_;

            /**
             * <pre>
             * 角色ID
             * </pre>
             *
             * <code>int64 role_id = 2;</code>
             *
             * @return The roleId.
             */
            @Override
            public long getRoleId() {
                return roleId_;
            }

            /**
             * <pre>
             * 角色ID
             * </pre>
             *
             * <code>int64 role_id = 2;</code>
             *
             * @param value The roleId to set.
             * @return This builder for chaining.
             */
            public Builder setRoleId(long value) {

                roleId_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 角色ID
             * </pre>
             *
             * <code>int64 role_id = 2;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearRoleId() {

                roleId_ = 0L;
                onChanged();
                return this;
            }

            @Override
            public Builder setUnknownFields(
                    final UnknownFieldSet unknownFields) {
                return super.setUnknownFields(unknownFields);
            }

            @Override
            public Builder mergeUnknownFields(
                    final UnknownFieldSet unknownFields) {
                return super.mergeUnknownFields(unknownFields);
            }


            // @@protoc_insertion_point(builder_scope:pb.UserRoleMenuReq)
        }

        // @@protoc_insertion_point(class_scope:pb.UserRoleMenuReq)
        private static final SystemClient.UserRoleMenuReq DEFAULT_INSTANCE;

        static {
            DEFAULT_INSTANCE = new SystemClient.UserRoleMenuReq();
        }

        public static SystemClient.UserRoleMenuReq getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private static final Parser<UserRoleMenuReq> PARSER = new AbstractParser<UserRoleMenuReq>() {
            @Override
            public UserRoleMenuReq parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException {
                return new UserRoleMenuReq(input, extensionRegistry);
            }
        };

        public static Parser<UserRoleMenuReq> parser() {
            return PARSER;
        }

        @Override
        public Parser<UserRoleMenuReq> getParserForType() {
            return PARSER;
        }

        @Override
        public SystemClient.UserRoleMenuReq getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

    }

    public interface UserListReqOrBuilder extends MessageOrBuilder {

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return Whether the header field is set.
         */
        boolean hasHeader();

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return The header.
         */
        SystemClient.RpcHeader getHeader();

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         */
        SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder();

        /**
         * <pre>
         * 角色ID
         * </pre>
         *
         * <code>int64 role_id = 2;</code>
         *
         * @return The roleId.
         */
        long getRoleId();

        /**
         * <code>string user_name = 3;</code>
         *
         * @return The userName.
         */
        String getUserName();

        /**
         * <code>string user_name = 3;</code>
         *
         * @return The bytes for userName.
         */
        ByteString getUserNameBytes();

        /**
         * <code>string login_name = 4;</code>
         *
         * @return The loginName.
         */
        String getLoginName();

        /**
         * <code>string login_name = 4;</code>
         *
         * @return The bytes for loginName.
         */
        ByteString getLoginNameBytes();

        /**
         * <code>int64 job_num = 5;</code>
         *
         * @return The jobNum.
         */
        long getJobNum();
    }

    /**
     * Protobuf type {@code pb.UserListReq}
     */
    public static final class UserListReq extends GeneratedMessageV3 implements UserListReqOrBuilder {
        private static final long serialVersionUID = 0L;

        // Use UserListReq.newBuilder() to construct.
        private UserListReq(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private UserListReq() {
            userName_ = "";
            loginName_ = "";
        }

        @Override
        @SuppressWarnings({"unused"})
        protected Object newInstance(UnusedPrivateParameter unused) {
            return new UserListReq();
        }

        @Override
        public UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private UserListReq(CodedInputStream input, ExtensionRegistryLite extensionRegistry)

                throws InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new NullPointerException();
            }
            UnknownFieldSet.Builder unknownFields = UnknownFieldSet.newBuilder();
            try {
                boolean done = false;
                while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0:
                            done = true;
                            break;
                        case 10: {
                            SystemClient.RpcHeader.Builder subBuilder = null;
                            if (header_ != null) {
                                subBuilder = header_.toBuilder();
                            }
                            header_ = input.readMessage(SystemClient.RpcHeader.parser(), extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(header_);
                                header_ = subBuilder.buildPartial();
                            }

                            break;
                        }
                        case 16: {

                            roleId_ = input.readInt64();
                            break;
                        }
                        case 26: {
                            userName_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 34: {
                            loginName_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 40: {

                            jobNum_ = input.readInt64();
                            break;
                        }
                        default: {
                            if (!parseUnknownField(
                                    input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                            break;
                        }
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            } catch (UninitializedMessageException e) {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(this);
            } catch (java.io.IOException e) {
                throw new InvalidProtocolBufferException(
                        e).setUnfinishedMessage(this);
            } finally {
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }

        public static Descriptors.Descriptor getDescriptor() {
            return SystemClient.internal_static_pb_UserListReq_descriptor;
        }

        @Override
        protected FieldAccessorTable
        internalGetFieldAccessorTable() {
            return SystemClient.internal_static_pb_UserListReq_fieldAccessorTable
                    .ensureFieldAccessorsInitialized(
                            SystemClient.UserListReq.class, SystemClient.UserListReq.Builder.class);
        }

        public static final int HEADER_FIELD_NUMBER = 1;
        private SystemClient.RpcHeader header_;

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return Whether the header field is set.
         */
        @Override
        public boolean hasHeader() {
            return header_ != null;
        }

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return The header.
         */
        @Override
        public SystemClient.RpcHeader getHeader() {
            return header_ == null ? SystemClient.RpcHeader.getDefaultInstance() : header_;
        }

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         */
        @Override
        public SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder() {
            return getHeader();
        }

        public static final int ROLE_ID_FIELD_NUMBER = 2;
        private long roleId_;

        /**
         * <pre>
         * 角色ID
         * </pre>
         *
         * <code>int64 role_id = 2;</code>
         *
         * @return The roleId.
         */
        @Override
        public long getRoleId() {
            return roleId_;
        }

        public static final int USER_NAME_FIELD_NUMBER = 3;
        private volatile Object userName_;

        /**
         * <code>string user_name = 3;</code>
         *
         * @return The userName.
         */
        @Override
        public String getUserName() {
            Object ref = userName_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                userName_ = s;
                return s;
            }
        }

        /**
         * <code>string user_name = 3;</code>
         *
         * @return The bytes for userName.
         */
        @Override
        public ByteString
        getUserNameBytes() {
            Object ref = userName_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String) ref);
                userName_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int LOGIN_NAME_FIELD_NUMBER = 4;
        private volatile Object loginName_;

        /**
         * <code>string login_name = 4;</code>
         *
         * @return The loginName.
         */
        @Override
        public String getLoginName() {
            Object ref = loginName_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                loginName_ = s;
                return s;
            }
        }

        /**
         * <code>string login_name = 4;</code>
         *
         * @return The bytes for loginName.
         */
        @Override
        public ByteString
        getLoginNameBytes() {
            Object ref = loginName_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                loginName_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int JOB_NUM_FIELD_NUMBER = 5;
        private long jobNum_;

        /**
         * <code>int64 job_num = 5;</code>
         *
         * @return The jobNum.
         */
        @Override
        public long getJobNum() {
            return jobNum_;
        }

        private byte memoizedIsInitialized = -1;

        @Override
        public final boolean isInitialized() {
            byte isInitialized = memoizedIsInitialized;
            if (isInitialized == 1) return true;
            if (isInitialized == 0) return false;

            memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output)
                throws java.io.IOException {
            if (header_ != null) {
                output.writeMessage(1, getHeader());
            }
            if (roleId_ != 0L) {
                output.writeInt64(2, roleId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userName_)) {
                GeneratedMessageV3.writeString(output, 3, userName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(loginName_)) {
                GeneratedMessageV3.writeString(output, 4, loginName_);
            }
            if (jobNum_ != 0L) {
                output.writeInt64(5, jobNum_);
            }
            unknownFields.writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = memoizedSize;
            if (size != -1) return size;

            size = 0;
            if (header_ != null) {
                size += CodedOutputStream
                        .computeMessageSize(1, getHeader());
            }
            if (roleId_ != 0L) {
                size += CodedOutputStream
                        .computeInt64Size(2, roleId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userName_)) {
                size += GeneratedMessageV3.computeStringSize(3, userName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(loginName_)) {
                size += GeneratedMessageV3.computeStringSize(4, loginName_);
            }
            if (jobNum_ != 0L) {
                size += CodedOutputStream
                        .computeInt64Size(5, jobNum_);
            }
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemClient.UserListReq)) {
                return super.equals(obj);
            }
            SystemClient.UserListReq other = (SystemClient.UserListReq) obj;

            if (hasHeader() != other.hasHeader()) return false;
            if (hasHeader()) {
                if (!getHeader()
                        .equals(other.getHeader())) return false;
            }
            if (getRoleId()
                    != other.getRoleId()) return false;
            if (!getUserName()
                    .equals(other.getUserName())) return false;
            if (!getLoginName()
                    .equals(other.getLoginName())) return false;
            if (getJobNum()
                    != other.getJobNum()) return false;
            if (!unknownFields.equals(other.unknownFields)) return false;
            return true;
        }

        @Override
        public int hashCode() {
            if (memoizedHashCode != 0) {
                return memoizedHashCode;
            }
            int hash = 41;
            hash = (19 * hash) + getDescriptor().hashCode();
            if (hasHeader()) {
                hash = (37 * hash) + HEADER_FIELD_NUMBER;
                hash = (53 * hash) + getHeader().hashCode();
            }
            hash = (37 * hash) + ROLE_ID_FIELD_NUMBER;
            hash = (53 * hash) + Internal.hashLong(
                    getRoleId());
            hash = (37 * hash) + USER_NAME_FIELD_NUMBER;
            hash = (53 * hash) + getUserName().hashCode();
            hash = (37 * hash) + LOGIN_NAME_FIELD_NUMBER;
            hash = (53 * hash) + getLoginName().hashCode();
            hash = (37 * hash) + JOB_NUM_FIELD_NUMBER;
            hash = (53 * hash) + Internal.hashLong(
                    getJobNum());
            hash = (29 * hash) + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static SystemClient.UserListReq parseFrom(
                java.nio.ByteBuffer data)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.UserListReq parseFrom(
                java.nio.ByteBuffer data,
                ExtensionRegistryLite extensionRegistry)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.UserListReq parseFrom(
                ByteString data)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.UserListReq parseFrom(
                ByteString data,
                ExtensionRegistryLite extensionRegistry)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.UserListReq parseFrom(byte[] data)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.UserListReq parseFrom(
                byte[] data,
                ExtensionRegistryLite extensionRegistry)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.UserListReq parseFrom(java.io.InputStream input)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.UserListReq parseFrom(
                java.io.InputStream input,
                ExtensionRegistryLite extensionRegistry)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.UserListReq parseDelimitedFrom(java.io.InputStream input)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input);
        }

        public static SystemClient.UserListReq parseDelimitedFrom(
                java.io.InputStream input,
                ExtensionRegistryLite extensionRegistry)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.UserListReq parseFrom(
                CodedInputStream input)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.UserListReq parseFrom(
                CodedInputStream input,
                ExtensionRegistryLite extensionRegistry)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SystemClient.UserListReq prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE
                    ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(
                BuilderParent parent) {
            Builder builder = new Builder(parent);
            return builder;
        }

        /**
         * Protobuf type {@code pb.UserListReq}
         */
        public static final class Builder extends
                GeneratedMessageV3.Builder<Builder> implements
                // @@protoc_insertion_point(builder_implements:pb.UserListReq)
                SystemClient.UserListReqOrBuilder {
            public static Descriptors.Descriptor getDescriptor() {
                return SystemClient.internal_static_pb_UserListReq_descriptor;
            }

            @Override
            protected FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemClient.internal_static_pb_UserListReq_fieldAccessorTable
                        .ensureFieldAccessorsInitialized(
                                SystemClient.UserListReq.class, SystemClient.UserListReq.Builder.class);
            }

            // Construct using pb.Rpcpb.UserListReq.newBuilder()
            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(BuilderParent parent) {
                super(parent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3
                        .alwaysUseFieldBuilders) {
                }
            }

            @Override
            public Builder clear() {
                super.clear();
                if (headerBuilder_ == null) {
                    header_ = null;
                } else {
                    header_ = null;
                    headerBuilder_ = null;
                }
                roleId_ = 0L;

                userName_ = "";

                loginName_ = "";

                jobNum_ = 0L;

                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return SystemClient.internal_static_pb_UserListReq_descriptor;
            }

            @Override
            public SystemClient.UserListReq getDefaultInstanceForType() {
                return SystemClient.UserListReq.getDefaultInstance();
            }

            @Override
            public SystemClient.UserListReq build() {
                SystemClient.UserListReq result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SystemClient.UserListReq buildPartial() {
                SystemClient.UserListReq result = new SystemClient.UserListReq(this);
                if (headerBuilder_ == null) {
                    result.header_ = header_;
                } else {
                    result.header_ = headerBuilder_.build();
                }
                result.roleId_ = roleId_;
                result.userName_ = userName_;
                result.loginName_ = loginName_;
                result.jobNum_ = jobNum_;
                onBuilt();
                return result;
            }

            @Override
            public Builder clone() {
                return super.clone();
            }

            @Override
            public Builder setField(Descriptors.FieldDescriptor field, Object value) {
                return super.setField(field, value);
            }

            @Override
            public Builder clearField(Descriptors.FieldDescriptor field) {
                return super.clearField(field);
            }

            @Override
            public Builder clearOneof(Descriptors.OneofDescriptor oneof) {
                return super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value) {
                return super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value) {
                return super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SystemClient.UserListReq) {
                    return mergeFrom((SystemClient.UserListReq) other);
                } else {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(SystemClient.UserListReq other) {
                if (other == SystemClient.UserListReq.getDefaultInstance()) return this;
                if (other.hasHeader()) {
                    mergeHeader(other.getHeader());
                }
                if (other.getRoleId() != 0L) {
                    setRoleId(other.getRoleId());
                }
                if (!other.getUserName().isEmpty()) {
                    userName_ = other.userName_;
                    onChanged();
                }
                if (!other.getLoginName().isEmpty()) {
                    loginName_ = other.loginName_;
                    onChanged();
                }
                if (other.getJobNum() != 0L) {
                    setJobNum(other.getJobNum());
                }
                this.mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override
            public boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                SystemClient.UserListReq parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                } catch (InvalidProtocolBufferException e) {
                    parsedMessage = (SystemClient.UserListReq) e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private SystemClient.RpcHeader header_;
            private SingleFieldBuilderV3<RpcHeader, RpcHeader.Builder, RpcHeaderOrBuilder> headerBuilder_;

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             *
             * @return Whether the header field is set.
             */
            public boolean hasHeader() {
                return headerBuilder_ != null || header_ != null;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             *
             * @return The header.
             */
            public SystemClient.RpcHeader getHeader() {
                if (headerBuilder_ == null) {
                    return header_ == null ? SystemClient.RpcHeader.getDefaultInstance() : header_;
                } else {
                    return headerBuilder_.getMessage();
                }
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder setHeader(SystemClient.RpcHeader value) {
                if (headerBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    header_ = value;
                    onChanged();
                } else {
                    headerBuilder_.setMessage(value);
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder setHeader(SystemClient.RpcHeader.Builder builderForValue) {
                if (headerBuilder_ == null) {
                    header_ = builderForValue.build();
                    onChanged();
                } else {
                    headerBuilder_.setMessage(builderForValue.build());
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder mergeHeader(SystemClient.RpcHeader value) {
                if (headerBuilder_ == null) {
                    if (header_ != null) {
                        header_ =
                                SystemClient.RpcHeader.newBuilder(header_).mergeFrom(value).buildPartial();
                    } else {
                        header_ = value;
                    }
                    onChanged();
                } else {
                    headerBuilder_.mergeFrom(value);
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder clearHeader() {
                if (headerBuilder_ == null) {
                    header_ = null;
                    onChanged();
                } else {
                    header_ = null;
                    headerBuilder_ = null;
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public SystemClient.RpcHeader.Builder getHeaderBuilder() {

                onChanged();
                return getHeaderFieldBuilder().getBuilder();
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder() {
                if (headerBuilder_ != null) {
                    return headerBuilder_.getMessageOrBuilder();
                } else {
                    return header_ == null ?
                            SystemClient.RpcHeader.getDefaultInstance() : header_;
                }
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            private SingleFieldBuilderV3<RpcHeader, RpcHeader.Builder, RpcHeaderOrBuilder> getHeaderFieldBuilder() {
                if (headerBuilder_ == null) {
                    headerBuilder_ = new SingleFieldBuilderV3<
                            RpcHeader, RpcHeader.Builder, RpcHeaderOrBuilder>(
                            getHeader(),
                            getParentForChildren(),
                            isClean());
                    header_ = null;
                }
                return headerBuilder_;
            }

            private long roleId_;

            /**
             * <pre>
             * 角色ID
             * </pre>
             *
             * <code>int64 role_id = 2;</code>
             *
             * @return The roleId.
             */
            @Override
            public long getRoleId() {
                return roleId_;
            }

            /**
             * <pre>
             * 角色ID
             * </pre>
             *
             * <code>int64 role_id = 2;</code>
             *
             * @param value The roleId to set.
             * @return This builder for chaining.
             */
            public Builder setRoleId(long value) {

                roleId_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 角色ID
             * </pre>
             *
             * <code>int64 role_id = 2;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearRoleId() {

                roleId_ = 0L;
                onChanged();
                return this;
            }

            private Object userName_ = "";

            /**
             * <code>string user_name = 3;</code>
             *
             * @return The userName.
             */
            public String getUserName() {
                Object ref = userName_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    userName_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string user_name = 3;</code>
             *
             * @return The bytes for userName.
             */
            public ByteString getUserNameBytes() {
                Object ref = userName_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    userName_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string user_name = 3;</code>
             *
             * @param value The userName to set.
             * @return This builder for chaining.
             */
            public Builder setUserName(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                userName_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string user_name = 3;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearUserName() {

                userName_ = getDefaultInstance().getUserName();
                onChanged();
                return this;
            }

            /**
             * <code>string user_name = 3;</code>
             *
             * @param value The bytes for userName to set.
             * @return This builder for chaining.
             */
            public Builder setUserNameBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                userName_ = value;
                onChanged();
                return this;
            }

            private Object loginName_ = "";

            /**
             * <code>string login_name = 4;</code>
             *
             * @return The loginName.
             */
            public String getLoginName() {
                Object ref = loginName_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    loginName_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string login_name = 4;</code>
             *
             * @return The bytes for loginName.
             */
            public ByteString getLoginNameBytes() {
                Object ref = loginName_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    loginName_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string login_name = 4;</code>
             *
             * @param value The loginName to set.
             * @return This builder for chaining.
             */
            public Builder setLoginName(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                loginName_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string login_name = 4;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearLoginName() {

                loginName_ = getDefaultInstance().getLoginName();
                onChanged();
                return this;
            }

            /**
             * <code>string login_name = 4;</code>
             *
             * @param value The bytes for loginName to set.
             * @return This builder for chaining.
             */
            public Builder setLoginNameBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                loginName_ = value;
                onChanged();
                return this;
            }

            private long jobNum_;

            /**
             * <code>int64 job_num = 5;</code>
             *
             * @return The jobNum.
             */
            @Override
            public long getJobNum() {
                return jobNum_;
            }

            /**
             * <code>int64 job_num = 5;</code>
             *
             * @param value The jobNum to set.
             * @return This builder for chaining.
             */
            public Builder setJobNum(long value) {

                jobNum_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>int64 job_num = 5;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearJobNum() {

                jobNum_ = 0L;
                onChanged();
                return this;
            }

            @Override
            public Builder setUnknownFields(final UnknownFieldSet unknownFields) {
                return super.setUnknownFields(unknownFields);
            }

            @Override
            public Builder mergeUnknownFields(final UnknownFieldSet unknownFields) {
                return super.mergeUnknownFields(unknownFields);
            }

            // @@protoc_insertion_point(builder_scope:pb.UserListReq)
        }

        // @@protoc_insertion_point(class_scope:pb.UserListReq)
        private static final SystemClient.UserListReq DEFAULT_INSTANCE;

        static {
            DEFAULT_INSTANCE = new SystemClient.UserListReq();
        }

        public static SystemClient.UserListReq getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private static final Parser<UserListReq> PARSER = new AbstractParser<UserListReq>() {
            @Override
            public UserListReq parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return new UserListReq(input, extensionRegistry);
            }
        };

        public static Parser<UserListReq> parser() {
            return PARSER;
        }

        @Override
        public Parser<UserListReq> getParserForType() {
            return PARSER;
        }

        @Override
        public SystemClient.UserListReq getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

    }

    public interface UserListRespOrBuilder extends MessageOrBuilder {

        /**
         * <code>int64 total = 2;</code>
         *
         * @return The total.
         */
        long getTotal();

        /**
         * <code>repeated .pb.AdminUserInfo list = 4;</code>
         */
        java.util.List<AdminUserInfo> getListList();

        /**
         * <code>repeated .pb.AdminUserInfo list = 4;</code>
         */
        SystemClient.AdminUserInfo getList(int index);

        /**
         * <code>repeated .pb.AdminUserInfo list = 4;</code>
         */
        int getListCount();

        /**
         * <code>repeated .pb.AdminUserInfo list = 4;</code>
         */
        java.util.List<? extends AdminUserInfoOrBuilder> getListOrBuilderList();

        /**
         * <code>repeated .pb.AdminUserInfo list = 4;</code>
         */
        SystemClient.AdminUserInfoOrBuilder getListOrBuilder(int index);
    }

    /**
     * Protobuf type {@code pb.UserListResp}
     */
    public static final class UserListResp extends GeneratedMessageV3 implements UserListRespOrBuilder {
        private static final long serialVersionUID = 0L;

        // Use UserListResp.newBuilder() to construct.
        private UserListResp(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private UserListResp() {
            list_ = java.util.Collections.emptyList();
        }

        @Override
        @SuppressWarnings({"unused"})
        protected Object newInstance(UnusedPrivateParameter unused) {
            return new UserListResp();
        }

        @Override
        public UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private UserListResp(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new NullPointerException();
            }
            int mutable_bitField0_ = 0;
            UnknownFieldSet.Builder unknownFields = UnknownFieldSet.newBuilder();
            try {
                boolean done = false;
                while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0:
                            done = true;
                            break;
                        case 16: {

                            total_ = input.readInt64();
                            break;
                        }
                        case 34: {
                            if ((mutable_bitField0_ & 0x00000001) == 0) {
                                list_ = new java.util.ArrayList<AdminUserInfo>();
                                mutable_bitField0_ |= 0x00000001;
                            }
                            list_.add(
                                    input.readMessage(SystemClient.AdminUserInfo.parser(), extensionRegistry));
                            break;
                        }
                        default: {
                            if (!parseUnknownField(
                                    input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                            break;
                        }
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            } catch (UninitializedMessageException e) {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(this);
            } catch (java.io.IOException e) {
                throw new InvalidProtocolBufferException(
                        e).setUnfinishedMessage(this);
            } finally {
                if (((mutable_bitField0_ & 0x00000001) != 0)) {
                    list_ = java.util.Collections.unmodifiableList(list_);
                }
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }

        public static Descriptors.Descriptor getDescriptor() {
            return SystemClient.internal_static_pb_UserListResp_descriptor;
        }

        @Override
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemClient.internal_static_pb_UserListResp_fieldAccessorTable
                    .ensureFieldAccessorsInitialized(
                            SystemClient.UserListResp.class, SystemClient.UserListResp.Builder.class);
        }

        public static final int TOTAL_FIELD_NUMBER = 2;
        private long total_;

        /**
         * <code>int64 total = 2;</code>
         *
         * @return The total.
         */
        @Override
        public long getTotal() {
            return total_;
        }

        public static final int LIST_FIELD_NUMBER = 4;
        private java.util.List<AdminUserInfo> list_;

        /**
         * <code>repeated .pb.AdminUserInfo list = 4;</code>
         */
        @Override
        public java.util.List<AdminUserInfo> getListList() {
            return list_;
        }

        /**
         * <code>repeated .pb.AdminUserInfo list = 4;</code>
         */
        @Override
        public java.util.List<? extends AdminUserInfoOrBuilder> getListOrBuilderList() {
            return list_;
        }

        /**
         * <code>repeated .pb.AdminUserInfo list = 4;</code>
         */
        @Override
        public int getListCount() {
            return list_.size();
        }

        /**
         * <code>repeated .pb.AdminUserInfo list = 4;</code>
         */
        @Override
        public SystemClient.AdminUserInfo getList(int index) {
            return list_.get(index);
        }

        /**
         * <code>repeated .pb.AdminUserInfo list = 4;</code>
         */
        @Override
        public SystemClient.AdminUserInfoOrBuilder getListOrBuilder(int index) {
            return list_.get(index);
        }

        private byte memoizedIsInitialized = -1;

        @Override
        public boolean isInitialized() {
            byte isInitialized = memoizedIsInitialized;
            if (isInitialized == 1) return true;
            if (isInitialized == 0) return false;

            memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws java.io.IOException {
            if (total_ != 0L) {
                output.writeInt64(2, total_);
            }
            for (AdminUserInfo adminUserInfo : list_) {
                output.writeMessage(4, adminUserInfo);
            }
            unknownFields.writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = memoizedSize;
            if (size != -1) return size;

            size = 0;
            if (total_ != 0L) {
                size += CodedOutputStream
                        .computeInt64Size(2, total_);
            }
            for (AdminUserInfo adminUserInfo : list_) {
                size += CodedOutputStream
                        .computeMessageSize(4, adminUserInfo);
            }
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemClient.UserListResp)) {
                return super.equals(obj);
            }
            SystemClient.UserListResp other = (SystemClient.UserListResp) obj;

            if (getTotal() != other.getTotal()) return false;
            if (!getListList().equals(other.getListList())) return false;
            return unknownFields.equals(other.unknownFields);
        }

        @Override
        public int hashCode() {
            if (memoizedHashCode != 0) {
                return memoizedHashCode;
            }
            int hash = 41;
            hash = (19 * hash) + getDescriptor().hashCode();
            hash = (37 * hash) + TOTAL_FIELD_NUMBER;
            hash = (53 * hash) + Internal.hashLong(
                    getTotal());
            if (getListCount() > 0) {
                hash = (37 * hash) + LIST_FIELD_NUMBER;
                hash = (53 * hash) + getListList().hashCode();
            }
            hash = (29 * hash) + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static SystemClient.UserListResp parseFrom(java.nio.ByteBuffer data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.UserListResp parseFrom(java.nio.ByteBuffer data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.UserListResp parseFrom(ByteString data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.UserListResp parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.UserListResp parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.UserListResp parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.UserListResp parseFrom(java.io.InputStream input)throws java.io.IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static SystemClient.UserListResp parseFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.UserListResp parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static SystemClient.UserListResp parseDelimitedFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.UserListResp parseFrom(CodedInputStream input) throws java.io.IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static SystemClient.UserListResp parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SystemClient.UserListResp prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(BuilderParent parent) {
            return new Builder(parent);
        }

        /**
         * Protobuf type {@code pb.UserListResp}
         */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements
                // @@protoc_insertion_point(builder_implements:pb.UserListResp)
                SystemClient.UserListRespOrBuilder {
            public static Descriptors.Descriptor getDescriptor() {
                return SystemClient.internal_static_pb_UserListResp_descriptor;
            }

            @Override
            protected FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemClient.internal_static_pb_UserListResp_fieldAccessorTable
                        .ensureFieldAccessorsInitialized(
                                SystemClient.UserListResp.class, SystemClient.UserListResp.Builder.class);
            }

            // Construct using pb.Rpcpb.UserListResp.newBuilder()
            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(BuilderParent parent) {
                super(parent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                    getListFieldBuilder();
                }
            }

            @Override
            public Builder clear() {
                super.clear();
                total_ = 0L;

                if (listBuilder_ == null) {
                    list_ = java.util.Collections.emptyList();
                    bitField0_ = (bitField0_ & ~0x00000001);
                } else {
                    listBuilder_.clear();
                }
                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return SystemClient.internal_static_pb_UserListResp_descriptor;
            }

            @Override
            public SystemClient.UserListResp getDefaultInstanceForType() {
                return SystemClient.UserListResp.getDefaultInstance();
            }

            @Override
            public SystemClient.UserListResp build() {
                SystemClient.UserListResp result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SystemClient.UserListResp buildPartial() {
                SystemClient.UserListResp result = new SystemClient.UserListResp(this);
                int from_bitField0_ = bitField0_;
                result.total_ = total_;
                if (listBuilder_ == null) {
                    if (((bitField0_ & 0x00000001) != 0)) {
                        list_ = java.util.Collections.unmodifiableList(list_);
                        bitField0_ = (bitField0_ & ~0x00000001);
                    }
                    result.list_ = list_;
                } else {
                    result.list_ = listBuilder_.build();
                }
                onBuilt();
                return result;
            }

            @Override
            public Builder clone() {
                return super.clone();
            }

            @Override
            public Builder setField(Descriptors.FieldDescriptor field, Object value) {
                return super.setField(field, value);
            }

            @Override
            public Builder clearField(Descriptors.FieldDescriptor field) {
                return super.clearField(field);
            }

            @Override
            public Builder clearOneof(Descriptors.OneofDescriptor oneof) {
                return super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value) {
                return super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value) {
                return super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SystemClient.UserListResp) {
                    return mergeFrom((SystemClient.UserListResp) other);
                } else {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(SystemClient.UserListResp other) {
                if (other == SystemClient.UserListResp.getDefaultInstance()) return this;
                if (other.getTotal() != 0L) {
                    setTotal(other.getTotal());
                }
                if (listBuilder_ == null) {
                    if (!other.list_.isEmpty()) {
                        if (list_.isEmpty()) {
                            list_ = other.list_;
                            bitField0_ = (bitField0_ & ~0x00000001);
                        } else {
                            ensureListIsMutable();
                            list_.addAll(other.list_);
                        }
                        onChanged();
                    }
                } else {
                    if (!other.list_.isEmpty()) {
                        if (listBuilder_.isEmpty()) {
                            listBuilder_.dispose();
                            listBuilder_ = null;
                            list_ = other.list_;
                            bitField0_ = (bitField0_ & ~0x00000001);
                            listBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getListFieldBuilder() : null;
                        } else {
                            listBuilder_.addAllMessages(other.list_);
                        }
                    }
                }
                this.mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override
            public boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                SystemClient.UserListResp parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                } catch (InvalidProtocolBufferException e) {
                    parsedMessage = (SystemClient.UserListResp) e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private int bitField0_;

            private long total_;

            /**
             * <code>int64 total = 2;</code>
             *
             * @return The total.
             */
            @Override
            public long getTotal() {
                return total_;
            }

            /**
             * <code>int64 total = 2;</code>
             *
             * @param value The total to set.
             * @return This builder for chaining.
             */
            public Builder setTotal(long value) {
                total_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>int64 total = 2;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearTotal() {
                total_ = 0L;
                onChanged();
                return this;
            }

            private java.util.List<AdminUserInfo> list_ = java.util.Collections.emptyList();

            private void ensureListIsMutable() {
                if ((bitField0_ & 0x00000001) == 0) {
                    list_ = new java.util.ArrayList<AdminUserInfo>(list_);
                    bitField0_ |= 0x00000001;
                }
            }

            private RepeatedFieldBuilderV3<AdminUserInfo, AdminUserInfo.Builder, AdminUserInfoOrBuilder> listBuilder_;

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public java.util.List<AdminUserInfo> getListList() {
                if (listBuilder_ == null) {
                    return java.util.Collections.unmodifiableList(list_);
                } else {
                    return listBuilder_.getMessageList();
                }
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public int getListCount() {
                if (listBuilder_ == null) {
                    return list_.size();
                } else {
                    return listBuilder_.getCount();
                }
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public SystemClient.AdminUserInfo getList(int index) {
                if (listBuilder_ == null) {
                    return list_.get(index);
                } else {
                    return listBuilder_.getMessage(index);
                }
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public Builder setList(int index, SystemClient.AdminUserInfo value) {
                if (listBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    ensureListIsMutable();
                    list_.set(index, value);
                    onChanged();
                } else {
                    listBuilder_.setMessage(index, value);
                }
                return this;
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public Builder setList(int index, SystemClient.AdminUserInfo.Builder builderForValue) {
                if (listBuilder_ == null) {
                    ensureListIsMutable();
                    list_.set(index, builderForValue.build());
                    onChanged();
                } else {
                    listBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public Builder addList(SystemClient.AdminUserInfo value) {
                if (listBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    ensureListIsMutable();
                    list_.add(value);
                    onChanged();
                } else {
                    listBuilder_.addMessage(value);
                }
                return this;
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public Builder addList(int index, SystemClient.AdminUserInfo value) {
                if (listBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    ensureListIsMutable();
                    list_.add(index, value);
                    onChanged();
                } else {
                    listBuilder_.addMessage(index, value);
                }
                return this;
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public Builder addList(SystemClient.AdminUserInfo.Builder builderForValue) {
                if (listBuilder_ == null) {
                    ensureListIsMutable();
                    list_.add(builderForValue.build());
                    onChanged();
                } else {
                    listBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public Builder addList(int index, SystemClient.AdminUserInfo.Builder builderForValue) {
                if (listBuilder_ == null) {
                    ensureListIsMutable();
                    list_.add(index, builderForValue.build());
                    onChanged();
                } else {
                    listBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public Builder addAllList(Iterable<? extends AdminUserInfo> values) {
                if (listBuilder_ == null) {
                    ensureListIsMutable();
                    AbstractMessageLite.Builder.addAll(
                            values, list_);
                    onChanged();
                } else {
                    listBuilder_.addAllMessages(values);
                }
                return this;
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public Builder clearList() {
                if (listBuilder_ == null) {
                    list_ = java.util.Collections.emptyList();
                    bitField0_ = (bitField0_ & ~0x00000001);
                    onChanged();
                } else {
                    listBuilder_.clear();
                }
                return this;
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public Builder removeList(int index) {
                if (listBuilder_ == null) {
                    ensureListIsMutable();
                    list_.remove(index);
                    onChanged();
                } else {
                    listBuilder_.remove(index);
                }
                return this;
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public SystemClient.AdminUserInfo.Builder getListBuilder(int index) {
                return getListFieldBuilder().getBuilder(index);
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public SystemClient.AdminUserInfoOrBuilder getListOrBuilder(int index) {
                if (listBuilder_ == null) {
                    return list_.get(index);
                } else {
                    return listBuilder_.getMessageOrBuilder(index);
                }
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public java.util.List<? extends AdminUserInfoOrBuilder> getListOrBuilderList() {
                if (listBuilder_ != null) {
                    return listBuilder_.getMessageOrBuilderList();
                } else {
                    return java.util.Collections.unmodifiableList(list_);
                }
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public SystemClient.AdminUserInfo.Builder addListBuilder() {
                return getListFieldBuilder().addBuilder(
                        SystemClient.AdminUserInfo.getDefaultInstance());
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public SystemClient.AdminUserInfo.Builder addListBuilder(int index) {
                return getListFieldBuilder().addBuilder(
                        index, SystemClient.AdminUserInfo.getDefaultInstance());
            }

            /**
             * <code>repeated .pb.AdminUserInfo list = 4;</code>
             */
            public java.util.List<AdminUserInfo.Builder> getListBuilderList() {
                return getListFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<AdminUserInfo, AdminUserInfo.Builder, AdminUserInfoOrBuilder> getListFieldBuilder() {
                if (listBuilder_ == null) {
                    listBuilder_ = new RepeatedFieldBuilderV3<
                            AdminUserInfo, AdminUserInfo.Builder, AdminUserInfoOrBuilder>(
                            list_,
                            ((bitField0_ & 0x00000001) != 0),
                            getParentForChildren(),
                            isClean());
                    list_ = null;
                }
                return listBuilder_;
            }

            @Override
            public Builder setUnknownFields(final UnknownFieldSet unknownFields) {
                return super.setUnknownFields(unknownFields);
            }

            @Override
            public Builder mergeUnknownFields(final UnknownFieldSet unknownFields) {
                return super.mergeUnknownFields(unknownFields);
            }

            // @@protoc_insertion_point(builder_scope:pb.UserListResp)
        }

        // @@protoc_insertion_point(class_scope:pb.UserListResp)
        private static final SystemClient.UserListResp DEFAULT_INSTANCE;

        static {
            DEFAULT_INSTANCE = new SystemClient.UserListResp();
        }

        public static SystemClient.UserListResp getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private static final Parser<UserListResp> PARSER = new AbstractParser<UserListResp>() {
            @Override
            public UserListResp parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return new UserListResp(input, extensionRegistry);
            }
        };

        public static Parser<UserListResp> parser() {
            return PARSER;
        }

        @Override
        public Parser<UserListResp> getParserForType() {
            return PARSER;
        }

        @Override
        public SystemClient.UserListResp getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

    }

    public interface AdminUserOrBuilder extends MessageOrBuilder {

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return Whether the header field is set.
         */
        boolean hasHeader();

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return The header.
         */
        SystemClient.RpcHeader getHeader();

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         */
        SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder();

        /**
         * <pre>
         * 用户ID
         * </pre>
         *
         * <code>int64 user_id = 2;</code>
         *
         * @return The userId.
         */
        long getUserId();

        /**
         * <pre>
         * 姓名
         * </pre>
         *
         * <code>string user_name = 3;</code>
         *
         * @return The userName.
         */
        String getUserName();

        /**
         * <pre>
         * 姓名
         * </pre>
         *
         * <code>string user_name = 3;</code>
         *
         * @return The bytes for userName.
         */
        ByteString
        getUserNameBytes();

        /**
         * <pre>
         * 手机号
         * </pre>
         *
         * <code>string user_phone = 4;</code>
         *
         * @return The userPhone.
         */
        String getUserPhone();

        /**
         * <pre>
         * 手机号
         * </pre>
         *
         * <code>string user_phone = 4;</code>
         *
         * @return The bytes for userPhone.
         */
        ByteString
        getUserPhoneBytes();

        /**
         * <pre>
         * 邮箱
         * </pre>
         *
         * <code>string user_email = 5;</code>
         *
         * @return The userEmail.
         */
        String getUserEmail();

        /**
         * <pre>
         * 邮箱
         * </pre>
         *
         * <code>string user_email = 5;</code>
         *
         * @return The bytes for userEmail.
         */
        ByteString
        getUserEmailBytes();

        /**
         * <pre>
         * 昵称
         * </pre>
         *
         * <code>string nick_name = 6;</code>
         *
         * @return The nickName.
         */
        String getNickName();

        /**
         * <pre>
         * 昵称
         * </pre>
         *
         * <code>string nick_name = 6;</code>
         *
         * @return The bytes for nickName.
         */
        ByteString
        getNickNameBytes();

        /**
         * <pre>
         * 头像
         * </pre>
         *
         * <code>string avatar = 7;</code>
         *
         * @return The avatar.
         */
        String getAvatar();

        /**
         * <pre>
         * 头像
         * </pre>
         *
         * <code>string avatar = 7;</code>
         *
         * @return The bytes for avatar.
         */
        ByteString
        getAvatarBytes();

        /**
         * <pre>
         * 性别
         * </pre>
         *
         * <code>int32 sex = 8;</code>
         *
         * @return The sex.
         */
        int getSex();

        /**
         * <pre>
         * 角色ID列表
         * </pre>
         *
         * <code>repeated .pb.AdminRole roles = 9;</code>
         */
        java.util.List<AdminRole>
        getRolesList();

        /**
         * <pre>
         * 角色ID列表
         * </pre>
         *
         * <code>repeated .pb.AdminRole roles = 9;</code>
         */
        SystemClient.AdminRole getRoles(int index);

        /**
         * <pre>
         * 角色ID列表
         * </pre>
         *
         * <code>repeated .pb.AdminRole roles = 9;</code>
         */
        int getRolesCount();

        /**
         * <pre>
         * 角色ID列表
         * </pre>
         *
         * <code>repeated .pb.AdminRole roles = 9;</code>
         */
        java.util.List<? extends AdminRoleOrBuilder>
        getRolesOrBuilderList();

        /**
         * <pre>
         * 角色ID列表
         * </pre>
         *
         * <code>repeated .pb.AdminRole roles = 9;</code>
         */
        SystemClient.AdminRoleOrBuilder getRolesOrBuilder(
                int index);

        /**
         * <pre>
         * 权限字符列表
         * </pre>
         *
         * <code>repeated string permissions = 10;</code>
         *
         * @return A list containing the permissions.
         */
        java.util.List<String>
        getPermissionsList();

        /**
         * <pre>
         * 权限字符列表
         * </pre>
         *
         * <code>repeated string permissions = 10;</code>
         *
         * @return The count of permissions.
         */
        int getPermissionsCount();

        /**
         * <pre>
         * 权限字符列表
         * </pre>
         *
         * <code>repeated string permissions = 10;</code>
         *
         * @param index The index of the element to return.
         * @return The permissions at the given index.
         */
        String getPermissions(int index);

        /**
         * <pre>
         * 权限字符列表
         * </pre>
         *
         * <code>repeated string permissions = 10;</code>
         *
         * @param index The index of the value to return.
         * @return The bytes of the permissions at the given index.
         */
        ByteString
        getPermissionsBytes(int index);
    }

    /**
     * Protobuf type {@code pb.AdminUser}
     */
    public static final class AdminUser extends GeneratedMessageV3 implements AdminUserOrBuilder {
        private static final long serialVersionUID = 0L;

        // Use AdminUser.newBuilder() to construct.
        private AdminUser(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private AdminUser() {
            userName_ = "";
            userPhone_ = "";
            userEmail_ = "";
            nickName_ = "";
            avatar_ = "";
            roles_ = java.util.Collections.emptyList();
            permissions_ = LazyStringArrayList.EMPTY;
        }

        @Override
        @SuppressWarnings({"unused"})
        protected Object newInstance(UnusedPrivateParameter unused) {
            return new AdminUser();
        }

        @Override
        public UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private AdminUser(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new NullPointerException();
            }
            int mutable_bitField0_ = 0;
            UnknownFieldSet.Builder unknownFields = UnknownFieldSet.newBuilder();
            try {
                boolean done = false;
                while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0:
                            done = true;
                            break;
                        case 10: {
                            SystemClient.RpcHeader.Builder subBuilder = null;
                            if (header_ != null) {
                                subBuilder = header_.toBuilder();
                            }
                            header_ = input.readMessage(SystemClient.RpcHeader.parser(), extensionRegistry);
                            if (subBuilder != null) {
                                subBuilder.mergeFrom(header_);
                                header_ = subBuilder.buildPartial();
                            }

                            break;
                        }
                        case 16: {

                            userId_ = input.readInt64();
                            break;
                        }
                        case 26: {

                            userName_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 34: {

                            userPhone_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 42: {

                            userEmail_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 50: {

                            nickName_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 58: {

                            avatar_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 64: {

                            sex_ = input.readInt32();
                            break;
                        }
                        case 74: {
                            if ((mutable_bitField0_ & 0x00000001) == 0) {
                                roles_ = new java.util.ArrayList<AdminRole>();
                                mutable_bitField0_ |= 0x00000001;
                            }
                            roles_.add(
                                    input.readMessage(SystemClient.AdminRole.parser(), extensionRegistry));
                            break;
                        }
                        case 82: {
                            String s = input.readStringRequireUtf8();
                            if ((mutable_bitField0_ & 0x00000002) == 0) {
                                permissions_ = new LazyStringArrayList();
                                mutable_bitField0_ |= 0x00000002;
                            }
                            permissions_.add(s);
                            break;
                        }
                        default: {
                            if (!parseUnknownField(
                                    input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                            break;
                        }
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            } catch (UninitializedMessageException e) {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(this);
            } catch (java.io.IOException e) {
                throw new InvalidProtocolBufferException(
                        e).setUnfinishedMessage(this);
            } finally {
                if (((mutable_bitField0_ & 0x00000001) != 0)) {
                    roles_ = java.util.Collections.unmodifiableList(roles_);
                }
                if (((mutable_bitField0_ & 0x00000002) != 0)) {
                    permissions_ = permissions_.getUnmodifiableView();
                }
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }

        public static Descriptors.Descriptor getDescriptor() {
            return SystemClient.internal_static_pb_AdminUser_descriptor;
        }

        @Override
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemClient.internal_static_pb_AdminUser_fieldAccessorTable
                    .ensureFieldAccessorsInitialized(
                            SystemClient.AdminUser.class, SystemClient.AdminUser.Builder.class);
        }

        public static final int HEADER_FIELD_NUMBER = 1;
        private SystemClient.RpcHeader header_;

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return Whether the header field is set.
         */
        @Override
        public boolean hasHeader() {
            return header_ != null;
        }

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         *
         * @return The header.
         */
        @Override
        public SystemClient.RpcHeader getHeader() {
            return header_ == null ? SystemClient.RpcHeader.getDefaultInstance() : header_;
        }

        /**
         * <code>.pb.RpcHeader header = 1;</code>
         */
        @Override
        public SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder() {
            return getHeader();
        }

        public static final int USER_ID_FIELD_NUMBER = 2;
        private long userId_;

        /**
         * <pre>
         * 用户ID
         * </pre>
         *
         * <code>int64 user_id = 2;</code>
         *
         * @return The userId.
         */
        @Override
        public long getUserId() {
            return userId_;
        }

        public static final int USER_NAME_FIELD_NUMBER = 3;
        private volatile Object userName_;

        /**
         * <pre>
         * 姓名
         * </pre>
         *
         * <code>string user_name = 3;</code>
         *
         * @return The userName.
         */
        @Override
        public String getUserName() {
            Object ref = userName_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                userName_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 姓名
         * </pre>
         *
         * <code>string user_name = 3;</code>
         *
         * @return The bytes for userName.
         */
        @Override
        public ByteString getUserNameBytes() {
            Object ref = userName_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                userName_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int USER_PHONE_FIELD_NUMBER = 4;
        private volatile Object userPhone_;

        /**
         * <pre>
         * 手机号
         * </pre>
         *
         * <code>string user_phone = 4;</code>
         *
         * @return The userPhone.
         */
        @Override
        public String getUserPhone() {
            Object ref = userPhone_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                userPhone_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 手机号
         * </pre>
         *
         * <code>string user_phone = 4;</code>
         *
         * @return The bytes for userPhone.
         */
        @Override
        public ByteString getUserPhoneBytes() {
            Object ref = userPhone_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                userPhone_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int USER_EMAIL_FIELD_NUMBER = 5;
        private volatile Object userEmail_;

        /**
         * <pre>
         * 邮箱
         * </pre>
         *
         * <code>string user_email = 5;</code>
         *
         * @return The userEmail.
         */
        @Override
        public String getUserEmail() {
            Object ref = userEmail_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                userEmail_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 邮箱
         * </pre>
         *
         * <code>string user_email = 5;</code>
         *
         * @return The bytes for userEmail.
         */
        @Override
        public ByteString getUserEmailBytes() {
            Object ref = userEmail_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                userEmail_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int NICK_NAME_FIELD_NUMBER = 6;
        private volatile Object nickName_;

        /**
         * <pre>
         * 昵称
         * </pre>
         *
         * <code>string nick_name = 6;</code>
         *
         * @return The nickName.
         */
        @Override
        public String getNickName() {
            Object ref = nickName_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                nickName_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 昵称
         * </pre>
         *
         * <code>string nick_name = 6;</code>
         *
         * @return The bytes for nickName.
         */
        @Override
        public ByteString getNickNameBytes() {
            Object ref = nickName_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                nickName_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int AVATAR_FIELD_NUMBER = 7;
        private volatile Object avatar_;

        /**
         * <pre>
         * 头像
         * </pre>
         *
         * <code>string avatar = 7;</code>
         *
         * @return The avatar.
         */
        @Override
        public String getAvatar() {
            Object ref = avatar_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                avatar_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 头像
         * </pre>
         *
         * <code>string avatar = 7;</code>
         *
         * @return The bytes for avatar.
         */
        @Override
        public ByteString getAvatarBytes() {
            Object ref = avatar_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                avatar_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int SEX_FIELD_NUMBER = 8;
        private int sex_;

        /**
         * <pre>
         * 性别
         * </pre>
         *
         * <code>int32 sex = 8;</code>
         *
         * @return The sex.
         */
        @Override
        public int getSex() {
            return sex_;
        }

        public static final int ROLES_FIELD_NUMBER = 9;
        private java.util.List<AdminRole> roles_;

        /**
         * <pre>
         * 角色ID列表
         * </pre>
         *
         * <code>repeated .pb.AdminRole roles = 9;</code>
         */
        @Override
        public java.util.List<AdminRole> getRolesList() {
            return roles_;
        }

        /**
         * <pre>
         * 角色ID列表
         * </pre>
         *
         * <code>repeated .pb.AdminRole roles = 9;</code>
         */
        @Override
        public java.util.List<? extends AdminRoleOrBuilder> getRolesOrBuilderList() {
            return roles_;
        }

        /**
         * <pre>
         * 角色ID列表
         * </pre>
         *
         * <code>repeated .pb.AdminRole roles = 9;</code>
         */
        @Override
        public int getRolesCount() {
            return roles_.size();
        }

        /**
         * <pre>
         * 角色ID列表
         * </pre>
         *
         * <code>repeated .pb.AdminRole roles = 9;</code>
         */
        @Override
        public SystemClient.AdminRole getRoles(int index) {
            return roles_.get(index);
        }

        /**
         * <pre>
         * 角色ID列表
         * </pre>
         *
         * <code>repeated .pb.AdminRole roles = 9;</code>
         */
        @Override
        public SystemClient.AdminRoleOrBuilder getRolesOrBuilder(int index) {
            return roles_.get(index);
        }

        public static final int PERMISSIONS_FIELD_NUMBER = 10;
        private LazyStringList permissions_;

        /**
         * <pre>
         * 权限字符列表
         * </pre>
         *
         * <code>repeated string permissions = 10;</code>
         *
         * @return A list containing the permissions.
         */
        public ProtocolStringList getPermissionsList() {
            return permissions_;
        }

        /**
         * <pre>
         * 权限字符列表
         * </pre>
         *
         * <code>repeated string permissions = 10;</code>
         *
         * @return The count of permissions.
         */
        public int getPermissionsCount() {
            return permissions_.size();
        }

        /**
         * <pre>
         * 权限字符列表
         * </pre>
         *
         * <code>repeated string permissions = 10;</code>
         *
         * @param index The index of the element to return.
         * @return The permissions at the given index.
         */
        public String getPermissions(int index) {
            return permissions_.get(index);
        }

        /**
         * <pre>
         * 权限字符列表
         * </pre>
         *
         * <code>repeated string permissions = 10;</code>
         *
         * @param index The index of the value to return.
         * @return The bytes of the permissions at the given index.
         */
        public ByteString getPermissionsBytes(int index) {
            return permissions_.getByteString(index);
        }

        private byte memoizedIsInitialized = -1;

        @Override
        public final boolean isInitialized() {
            byte isInitialized = memoizedIsInitialized;
            if (isInitialized == 1) return true;
            if (isInitialized == 0) return false;

            memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws java.io.IOException {
            if (header_ != null) {
                output.writeMessage(1, getHeader());
            }
            if (userId_ != 0L) {
                output.writeInt64(2, userId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userName_)) {
                GeneratedMessageV3.writeString(output, 3, userName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userPhone_)) {
                GeneratedMessageV3.writeString(output, 4, userPhone_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userEmail_)) {
                GeneratedMessageV3.writeString(output, 5, userEmail_);
            }
            if (!GeneratedMessageV3.isStringEmpty(nickName_)) {
                GeneratedMessageV3.writeString(output, 6, nickName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(avatar_)) {
                GeneratedMessageV3.writeString(output, 7, avatar_);
            }
            if (sex_ != 0) {
                output.writeInt32(8, sex_);
            }
            for (AdminRole adminRole : roles_) {
                output.writeMessage(9, adminRole);
            }
            for (int i = 0; i < permissions_.size(); i++) {
                GeneratedMessageV3.writeString(output, 10, permissions_.getRaw(i));
            }
            unknownFields.writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = memoizedSize;
            if (size != -1) return size;

            size = 0;
            if (header_ != null) {
                size += CodedOutputStream
                        .computeMessageSize(1, getHeader());
            }
            if (userId_ != 0L) {
                size += CodedOutputStream
                        .computeInt64Size(2, userId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userName_)) {
                size += GeneratedMessageV3.computeStringSize(3, userName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userPhone_)) {
                size += GeneratedMessageV3.computeStringSize(4, userPhone_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userEmail_)) {
                size += GeneratedMessageV3.computeStringSize(5, userEmail_);
            }
            if (!GeneratedMessageV3.isStringEmpty(nickName_)) {
                size += GeneratedMessageV3.computeStringSize(6, nickName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(avatar_)) {
                size += GeneratedMessageV3.computeStringSize(7, avatar_);
            }
            if (sex_ != 0) {
                size += CodedOutputStream
                        .computeInt32Size(8, sex_);
            }
            for (AdminRole adminRole : roles_) {
                size += CodedOutputStream
                        .computeMessageSize(9, adminRole);
            }
            {
                int dataSize = 0;
                for (int i = 0; i < permissions_.size(); i++) {
                    dataSize += computeStringSizeNoTag(permissions_.getRaw(i));
                }
                size += dataSize;
                size += getPermissionsList().size();
            }
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemClient.AdminUser)) {
                return super.equals(obj);
            }
            SystemClient.AdminUser other = (SystemClient.AdminUser) obj;

            if (hasHeader() != other.hasHeader()) return false;
            if (hasHeader()) {
                if (!getHeader()
                        .equals(other.getHeader())) return false;
            }
            if (getUserId() != other.getUserId()) return false;
            if (!getUserName().equals(other.getUserName())) return false;
            if (!getUserPhone().equals(other.getUserPhone())) return false;
            if (!getUserEmail().equals(other.getUserEmail())) return false;
            if (!getNickName().equals(other.getNickName())) return false;
            if (!getAvatar().equals(other.getAvatar())) return false;
            if (getSex() != other.getSex()) return false;
            if (!getRolesList().equals(other.getRolesList())) return false;
            if (!getPermissionsList().equals(other.getPermissionsList())) return false;
            return unknownFields.equals(other.unknownFields);
        }

        @Override
        public int hashCode() {
            if (memoizedHashCode != 0) {
                return memoizedHashCode;
            }
            int hash = 41;
            hash = (19 * hash) + getDescriptor().hashCode();
            if (hasHeader()) {
                hash = (37 * hash) + HEADER_FIELD_NUMBER;
                hash = (53 * hash) + getHeader().hashCode();
            }
            hash = (37 * hash) + USER_ID_FIELD_NUMBER;
            hash = (53 * hash) + Internal.hashLong(
                    getUserId());
            hash = (37 * hash) + USER_NAME_FIELD_NUMBER;
            hash = (53 * hash) + getUserName().hashCode();
            hash = (37 * hash) + USER_PHONE_FIELD_NUMBER;
            hash = (53 * hash) + getUserPhone().hashCode();
            hash = (37 * hash) + USER_EMAIL_FIELD_NUMBER;
            hash = (53 * hash) + getUserEmail().hashCode();
            hash = (37 * hash) + NICK_NAME_FIELD_NUMBER;
            hash = (53 * hash) + getNickName().hashCode();
            hash = (37 * hash) + AVATAR_FIELD_NUMBER;
            hash = (53 * hash) + getAvatar().hashCode();
            hash = (37 * hash) + SEX_FIELD_NUMBER;
            hash = (53 * hash) + getSex();
            if (getRolesCount() > 0) {
                hash = (37 * hash) + ROLES_FIELD_NUMBER;
                hash = (53 * hash) + getRolesList().hashCode();
            }
            if (getPermissionsCount() > 0) {
                hash = (37 * hash) + PERMISSIONS_FIELD_NUMBER;
                hash = (53 * hash) + getPermissionsList().hashCode();
            }
            hash = (29 * hash) + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static SystemClient.AdminUser parseFrom(java.nio.ByteBuffer data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.AdminUser parseFrom(java.nio.ByteBuffer data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.AdminUser parseFrom(ByteString data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.AdminUser parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.AdminUser parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.AdminUser parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.AdminUser parseFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.AdminUser parseFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.AdminUser parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input);
        }

        public static SystemClient.AdminUser parseDelimitedFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.AdminUser parseFrom(CodedInputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.AdminUser parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SystemClient.AdminUser prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE
                    ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(BuilderParent parent) {
            return new Builder(parent);
        }

        /**
         * Protobuf type {@code pb.AdminUser}
         */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements
                // @@protoc_insertion_point(builder_implements:pb.AdminUser)
                SystemClient.AdminUserOrBuilder {
            public static Descriptors.Descriptor getDescriptor() {
                return SystemClient.internal_static_pb_AdminUser_descriptor;
            }

            @Override
            protected FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemClient.internal_static_pb_AdminUser_fieldAccessorTable
                        .ensureFieldAccessorsInitialized(
                                SystemClient.AdminUser.class, SystemClient.AdminUser.Builder.class);
            }

            // Construct using pb.Rpcpb.AdminUser.newBuilder()
            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(BuilderParent parent) {
                super(parent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3
                        .alwaysUseFieldBuilders) {
                    getRolesFieldBuilder();
                }
            }

            @Override
            public Builder clear() {
                super.clear();
                if (headerBuilder_ == null) {
                    header_ = null;
                } else {
                    header_ = null;
                    headerBuilder_ = null;
                }
                userId_ = 0L;

                userName_ = "";

                userPhone_ = "";

                userEmail_ = "";

                nickName_ = "";

                avatar_ = "";

                sex_ = 0;

                if (rolesBuilder_ == null) {
                    roles_ = java.util.Collections.emptyList();
                    bitField0_ = (bitField0_ & ~0x00000001);
                } else {
                    rolesBuilder_.clear();
                }
                permissions_ = LazyStringArrayList.EMPTY;
                bitField0_ = (bitField0_ & ~0x00000002);
                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return SystemClient.internal_static_pb_AdminUser_descriptor;
            }

            @Override
            public SystemClient.AdminUser getDefaultInstanceForType() {
                return SystemClient.AdminUser.getDefaultInstance();
            }

            @Override
            public SystemClient.AdminUser build() {
                SystemClient.AdminUser result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SystemClient.AdminUser buildPartial() {
                SystemClient.AdminUser result = new SystemClient.AdminUser(this);
                int from_bitField0_ = bitField0_;
                if (headerBuilder_ == null) {
                    result.header_ = header_;
                } else {
                    result.header_ = headerBuilder_.build();
                }
                result.userId_ = userId_;
                result.userName_ = userName_;
                result.userPhone_ = userPhone_;
                result.userEmail_ = userEmail_;
                result.nickName_ = nickName_;
                result.avatar_ = avatar_;
                result.sex_ = sex_;
                if (rolesBuilder_ == null) {
                    if (((bitField0_ & 0x00000001) != 0)) {
                        roles_ = java.util.Collections.unmodifiableList(roles_);
                        bitField0_ = (bitField0_ & ~0x00000001);
                    }
                    result.roles_ = roles_;
                } else {
                    result.roles_ = rolesBuilder_.build();
                }
                if (((bitField0_ & 0x00000002) != 0)) {
                    permissions_ = permissions_.getUnmodifiableView();
                    bitField0_ = (bitField0_ & ~0x00000002);
                }
                result.permissions_ = permissions_;
                onBuilt();
                return result;
            }

            @Override
            public Builder clone() {
                return super.clone();
            }

            @Override
            public Builder setField(Descriptors.FieldDescriptor field, Object value) {
                return super.setField(field, value);
            }

            @Override
            public Builder clearField(Descriptors.FieldDescriptor field) {
                return super.clearField(field);
            }

            @Override
            public Builder clearOneof(Descriptors.OneofDescriptor oneof) {
                return super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value) {
                return super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value) {
                return super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SystemClient.AdminUser) {
                    return mergeFrom((SystemClient.AdminUser) other);
                } else {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(SystemClient.AdminUser other) {
                if (other == SystemClient.AdminUser.getDefaultInstance()) return this;
                if (other.hasHeader()) {
                    mergeHeader(other.getHeader());
                }
                if (other.getUserId() != 0L) {
                    setUserId(other.getUserId());
                }
                if (!other.getUserName().isEmpty()) {
                    userName_ = other.userName_;
                    onChanged();
                }
                if (!other.getUserPhone().isEmpty()) {
                    userPhone_ = other.userPhone_;
                    onChanged();
                }
                if (!other.getUserEmail().isEmpty()) {
                    userEmail_ = other.userEmail_;
                    onChanged();
                }
                if (!other.getNickName().isEmpty()) {
                    nickName_ = other.nickName_;
                    onChanged();
                }
                if (!other.getAvatar().isEmpty()) {
                    avatar_ = other.avatar_;
                    onChanged();
                }
                if (other.getSex() != 0) {
                    setSex(other.getSex());
                }
                if (rolesBuilder_ == null) {
                    if (!other.roles_.isEmpty()) {
                        if (roles_.isEmpty()) {
                            roles_ = other.roles_;
                            bitField0_ = (bitField0_ & ~0x00000001);
                        } else {
                            ensureRolesIsMutable();
                            roles_.addAll(other.roles_);
                        }
                        onChanged();
                    }
                } else {
                    if (!other.roles_.isEmpty()) {
                        if (rolesBuilder_.isEmpty()) {
                            rolesBuilder_.dispose();
                            rolesBuilder_ = null;
                            roles_ = other.roles_;
                            bitField0_ = (bitField0_ & ~0x00000001);
                            rolesBuilder_ =
                                    GeneratedMessageV3.alwaysUseFieldBuilders ? getRolesFieldBuilder() : null;
                        } else {
                            rolesBuilder_.addAllMessages(other.roles_);
                        }
                    }
                }
                if (!other.permissions_.isEmpty()) {
                    if (permissions_.isEmpty()) {
                        permissions_ = other.permissions_;
                        bitField0_ = (bitField0_ & ~0x00000002);
                    } else {
                        ensurePermissionsIsMutable();
                        permissions_.addAll(other.permissions_);
                    }
                    onChanged();
                }
                this.mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override
            public boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                SystemClient.AdminUser parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                } catch (InvalidProtocolBufferException e) {
                    parsedMessage = (SystemClient.AdminUser) e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private int bitField0_;

            private SystemClient.RpcHeader header_;
            private SingleFieldBuilderV3<RpcHeader, RpcHeader.Builder, RpcHeaderOrBuilder> headerBuilder_;

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             *
             * @return Whether the header field is set.
             */
            public boolean hasHeader() {
                return headerBuilder_ != null || header_ != null;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             *
             * @return The header.
             */
            public SystemClient.RpcHeader getHeader() {
                if (headerBuilder_ == null) {
                    return header_ == null ? SystemClient.RpcHeader.getDefaultInstance() : header_;
                } else {
                    return headerBuilder_.getMessage();
                }
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder setHeader(SystemClient.RpcHeader value) {
                if (headerBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    header_ = value;
                    onChanged();
                } else {
                    headerBuilder_.setMessage(value);
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder setHeader(SystemClient.RpcHeader.Builder builderForValue) {
                if (headerBuilder_ == null) {
                    header_ = builderForValue.build();
                    onChanged();
                } else {
                    headerBuilder_.setMessage(builderForValue.build());
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder mergeHeader(SystemClient.RpcHeader value) {
                if (headerBuilder_ == null) {
                    if (header_ != null) {
                        header_ =
                                SystemClient.RpcHeader.newBuilder(header_).mergeFrom(value).buildPartial();
                    } else {
                        header_ = value;
                    }
                    onChanged();
                } else {
                    headerBuilder_.mergeFrom(value);
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public Builder clearHeader() {
                if (headerBuilder_ == null) {
                    header_ = null;
                    onChanged();
                } else {
                    header_ = null;
                    headerBuilder_ = null;
                }

                return this;
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public SystemClient.RpcHeader.Builder getHeaderBuilder() {

                onChanged();
                return getHeaderFieldBuilder().getBuilder();
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            public SystemClient.RpcHeaderOrBuilder getHeaderOrBuilder() {
                if (headerBuilder_ != null) {
                    return headerBuilder_.getMessageOrBuilder();
                } else {
                    return header_ == null ?
                            SystemClient.RpcHeader.getDefaultInstance() : header_;
                }
            }

            /**
             * <code>.pb.RpcHeader header = 1;</code>
             */
            private SingleFieldBuilderV3<RpcHeader, RpcHeader.Builder, RpcHeaderOrBuilder> getHeaderFieldBuilder() {
                if (headerBuilder_ == null) {
                    headerBuilder_ = new SingleFieldBuilderV3<>(
                            getHeader(),
                            getParentForChildren(),
                            isClean());
                    header_ = null;
                }
                return headerBuilder_;
            }

            private long userId_;

            /**
             * <pre>
             * 用户ID
             * </pre>
             *
             * <code>int64 user_id = 2;</code>
             *
             * @return The userId.
             */
            @Override
            public long getUserId() {
                return userId_;
            }

            /**
             * <pre>
             * 用户ID
             * </pre>
             *
             * <code>int64 user_id = 2;</code>
             *
             * @param value The userId to set.
             * @return This builder for chaining.
             */
            public Builder setUserId(long value) {

                userId_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 用户ID
             * </pre>
             *
             * <code>int64 user_id = 2;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearUserId() {

                userId_ = 0L;
                onChanged();
                return this;
            }

            private Object userName_ = "";

            /**
             * <pre>
             * 姓名
             * </pre>
             *
             * <code>string user_name = 3;</code>
             *
             * @return The userName.
             */
            public String getUserName() {
                Object ref = userName_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    userName_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 姓名
             * </pre>
             *
             * <code>string user_name = 3;</code>
             *
             * @return The bytes for userName.
             */
            public ByteString getUserNameBytes() {
                Object ref = userName_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    userName_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 姓名
             * </pre>
             *
             * <code>string user_name = 3;</code>
             *
             * @param value The userName to set.
             * @return This builder for chaining.
             */
            public Builder setUserName(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                userName_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 姓名
             * </pre>
             *
             * <code>string user_name = 3;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearUserName() {

                userName_ = getDefaultInstance().getUserName();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 姓名
             * </pre>
             *
             * <code>string user_name = 3;</code>
             *
             * @param value The bytes for userName to set.
             * @return This builder for chaining.
             */
            public Builder setUserNameBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                userName_ = value;
                onChanged();
                return this;
            }

            private Object userPhone_ = "";

            /**
             * <pre>
             * 手机号
             * </pre>
             *
             * <code>string user_phone = 4;</code>
             *
             * @return The userPhone.
             */
            public String getUserPhone() {
                Object ref = userPhone_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    userPhone_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 手机号
             * </pre>
             *
             * <code>string user_phone = 4;</code>
             *
             * @return The bytes for userPhone.
             */
            public ByteString getUserPhoneBytes() {
                Object ref = userPhone_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    userPhone_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 手机号
             * </pre>
             *
             * <code>string user_phone = 4;</code>
             *
             * @param value The userPhone to set.
             * @return This builder for chaining.
             */
            public Builder setUserPhone(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                userPhone_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 手机号
             * </pre>
             *
             * <code>string user_phone = 4;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearUserPhone() {

                userPhone_ = getDefaultInstance().getUserPhone();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 手机号
             * </pre>
             *
             * <code>string user_phone = 4;</code>
             *
             * @param value The bytes for userPhone to set.
             * @return This builder for chaining.
             */
            public Builder setUserPhoneBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                userPhone_ = value;
                onChanged();
                return this;
            }

            private Object userEmail_ = "";

            /**
             * <pre>
             * 邮箱
             * </pre>
             *
             * <code>string user_email = 5;</code>
             *
             * @return The userEmail.
             */
            public String getUserEmail() {
                Object ref = userEmail_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    userEmail_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 邮箱
             * </pre>
             *
             * <code>string user_email = 5;</code>
             *
             * @return The bytes for userEmail.
             */
            public ByteString getUserEmailBytes() {
                Object ref = userEmail_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    userEmail_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 邮箱
             * </pre>
             *
             * <code>string user_email = 5;</code>
             *
             * @param value The userEmail to set.
             * @return This builder for chaining.
             */
            public Builder setUserEmail(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                userEmail_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 邮箱
             * </pre>
             *
             * <code>string user_email = 5;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearUserEmail() {

                userEmail_ = getDefaultInstance().getUserEmail();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 邮箱
             * </pre>
             *
             * <code>string user_email = 5;</code>
             *
             * @param value The bytes for userEmail to set.
             * @return This builder for chaining.
             */
            public Builder setUserEmailBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                userEmail_ = value;
                onChanged();
                return this;
            }

            private Object nickName_ = "";

            /**
             * <pre>
             * 昵称
             * </pre>
             *
             * <code>string nick_name = 6;</code>
             *
             * @return The nickName.
             */
            public String getNickName() {
                Object ref = nickName_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    nickName_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 昵称
             * </pre>
             *
             * <code>string nick_name = 6;</code>
             *
             * @return The bytes for nickName.
             */
            public ByteString getNickNameBytes() {
                Object ref = nickName_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    nickName_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 昵称
             * </pre>
             *
             * <code>string nick_name = 6;</code>
             *
             * @param value The nickName to set.
             * @return This builder for chaining.
             */
            public Builder setNickName(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                nickName_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 昵称
             * </pre>
             *
             * <code>string nick_name = 6;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearNickName() {

                nickName_ = getDefaultInstance().getNickName();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 昵称
             * </pre>
             *
             * <code>string nick_name = 6;</code>
             *
             * @param value The bytes for nickName to set.
             * @return This builder for chaining.
             */
            public Builder setNickNameBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                nickName_ = value;
                onChanged();
                return this;
            }

            private Object avatar_ = "";

            /**
             * <pre>
             * 头像
             * </pre>
             *
             * <code>string avatar = 7;</code>
             *
             * @return The avatar.
             */
            public String getAvatar() {
                Object ref = avatar_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    avatar_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 头像
             * </pre>
             *
             * <code>string avatar = 7;</code>
             *
             * @return The bytes for avatar.
             */
            public ByteString getAvatarBytes() {
                Object ref = avatar_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    avatar_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 头像
             * </pre>
             *
             * <code>string avatar = 7;</code>
             *
             * @param value The avatar to set.
             * @return This builder for chaining.
             */
            public Builder setAvatar(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                avatar_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 头像
             * </pre>
             *
             * <code>string avatar = 7;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearAvatar() {

                avatar_ = getDefaultInstance().getAvatar();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 头像
             * </pre>
             *
             * <code>string avatar = 7;</code>
             *
             * @param value The bytes for avatar to set.
             * @return This builder for chaining.
             */
            public Builder setAvatarBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                avatar_ = value;
                onChanged();
                return this;
            }

            private int sex_;

            /**
             * <pre>
             * 性别
             * </pre>
             *
             * <code>int32 sex = 8;</code>
             *
             * @return The sex.
             */
            @Override
            public int getSex() {
                return sex_;
            }

            /**
             * <pre>
             * 性别
             * </pre>
             *
             * <code>int32 sex = 8;</code>
             *
             * @param value The sex to set.
             * @return This builder for chaining.
             */
            public Builder setSex(int value) {

                sex_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 性别
             * </pre>
             *
             * <code>int32 sex = 8;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearSex() {

                sex_ = 0;
                onChanged();
                return this;
            }

            private java.util.List<AdminRole> roles_ = java.util.Collections.emptyList();

            private void ensureRolesIsMutable() {
                if ((bitField0_ & 0x00000001) == 0) {
                    roles_ = new java.util.ArrayList<>(roles_);
                    bitField0_ |= 0x00000001;
                }
            }

            private RepeatedFieldBuilderV3<AdminRole, AdminRole.Builder, AdminRoleOrBuilder> rolesBuilder_;

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public java.util.List<AdminRole> getRolesList() {
                if (rolesBuilder_ == null) {
                    return java.util.Collections.unmodifiableList(roles_);
                } else {
                    return rolesBuilder_.getMessageList();
                }
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public int getRolesCount() {
                if (rolesBuilder_ == null) {
                    return roles_.size();
                } else {
                    return rolesBuilder_.getCount();
                }
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public SystemClient.AdminRole getRoles(int index) {
                if (rolesBuilder_ == null) {
                    return roles_.get(index);
                } else {
                    return rolesBuilder_.getMessage(index);
                }
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public Builder setRoles(int index, SystemClient.AdminRole value) {
                if (rolesBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    ensureRolesIsMutable();
                    roles_.set(index, value);
                    onChanged();
                } else {
                    rolesBuilder_.setMessage(index, value);
                }
                return this;
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public Builder setRoles(int index, SystemClient.AdminRole.Builder builderForValue) {
                if (rolesBuilder_ == null) {
                    ensureRolesIsMutable();
                    roles_.set(index, builderForValue.build());
                    onChanged();
                } else {
                    rolesBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public Builder addRoles(SystemClient.AdminRole value) {
                if (rolesBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    ensureRolesIsMutable();
                    roles_.add(value);
                    onChanged();
                } else {
                    rolesBuilder_.addMessage(value);
                }
                return this;
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public Builder addRoles(int index, SystemClient.AdminRole value) {
                if (rolesBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    ensureRolesIsMutable();
                    roles_.add(index, value);
                    onChanged();
                } else {
                    rolesBuilder_.addMessage(index, value);
                }
                return this;
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public Builder addRoles(SystemClient.AdminRole.Builder builderForValue) {
                if (rolesBuilder_ == null) {
                    ensureRolesIsMutable();
                    roles_.add(builderForValue.build());
                    onChanged();
                } else {
                    rolesBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public Builder addRoles(int index, SystemClient.AdminRole.Builder builderForValue) {
                if (rolesBuilder_ == null) {
                    ensureRolesIsMutable();
                    roles_.add(index, builderForValue.build());
                    onChanged();
                } else {
                    rolesBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public Builder addAllRoles(Iterable<? extends AdminRole> values) {
                if (rolesBuilder_ == null) {
                    ensureRolesIsMutable();
                    AbstractMessageLite.Builder.addAll(
                            values, roles_);
                    onChanged();
                } else {
                    rolesBuilder_.addAllMessages(values);
                }
                return this;
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public Builder clearRoles() {
                if (rolesBuilder_ == null) {
                    roles_ = java.util.Collections.emptyList();
                    bitField0_ = (bitField0_ & ~0x00000001);
                    onChanged();
                } else {
                    rolesBuilder_.clear();
                }
                return this;
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public Builder removeRoles(int index) {
                if (rolesBuilder_ == null) {
                    ensureRolesIsMutable();
                    roles_.remove(index);
                    onChanged();
                } else {
                    rolesBuilder_.remove(index);
                }
                return this;
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public SystemClient.AdminRole.Builder getRolesBuilder(int index) {
                return getRolesFieldBuilder().getBuilder(index);
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public SystemClient.AdminRoleOrBuilder getRolesOrBuilder(int index) {
                if (rolesBuilder_ == null) {
                    return roles_.get(index);
                } else {
                    return rolesBuilder_.getMessageOrBuilder(index);
                }
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public java.util.List<? extends AdminRoleOrBuilder> getRolesOrBuilderList() {
                if (rolesBuilder_ != null) {
                    return rolesBuilder_.getMessageOrBuilderList();
                } else {
                    return java.util.Collections.unmodifiableList(roles_);
                }
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public SystemClient.AdminRole.Builder addRolesBuilder() {
                return getRolesFieldBuilder().addBuilder(
                        SystemClient.AdminRole.getDefaultInstance());
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public SystemClient.AdminRole.Builder addRolesBuilder(int index) {
                return getRolesFieldBuilder().addBuilder(
                        index, SystemClient.AdminRole.getDefaultInstance());
            }

            /**
             * <pre>
             * 角色ID列表
             * </pre>
             *
             * <code>repeated .pb.AdminRole roles = 9;</code>
             */
            public java.util.List<AdminRole.Builder> getRolesBuilderList() {
                return getRolesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<AdminRole, AdminRole.Builder, AdminRoleOrBuilder> getRolesFieldBuilder() {
                if (rolesBuilder_ == null) {
                    rolesBuilder_ = new RepeatedFieldBuilderV3<>(
                            roles_,
                            ((bitField0_ & 0x00000001) != 0),
                            getParentForChildren(),
                            isClean());
                    roles_ = null;
                }
                return rolesBuilder_;
            }

            private LazyStringList permissions_ = LazyStringArrayList.EMPTY;

            private void ensurePermissionsIsMutable() {
                if ((bitField0_ & 0x00000002) == 0) {
                    permissions_ = new LazyStringArrayList(permissions_);
                    bitField0_ |= 0x00000002;
                }
            }

            /**
             * <pre>
             * 权限字符列表
             * </pre>
             *
             * <code>repeated string permissions = 10;</code>
             *
             * @return A list containing the permissions.
             */
            public ProtocolStringList getPermissionsList() {
                return permissions_.getUnmodifiableView();
            }

            /**
             * <pre>
             * 权限字符列表
             * </pre>
             *
             * <code>repeated string permissions = 10;</code>
             *
             * @return The count of permissions.
             */
            public int getPermissionsCount() {
                return permissions_.size();
            }

            /**
             * <pre>
             * 权限字符列表
             * </pre>
             *
             * <code>repeated string permissions = 10;</code>
             *
             * @param index The index of the element to return.
             * @return The permissions at the given index.
             */
            public String getPermissions(int index) {
                return permissions_.get(index);
            }

            /**
             * <pre>
             * 权限字符列表
             * </pre>
             *
             * <code>repeated string permissions = 10;</code>
             *
             * @param index The index of the value to return.
             * @return The bytes of the permissions at the given index.
             */
            public ByteString getPermissionsBytes(int index) {
                return permissions_.getByteString(index);
            }

            /**
             * <pre>
             * 权限字符列表
             * </pre>
             *
             * <code>repeated string permissions = 10;</code>
             *
             * @param index The index to set the value at.
             * @param value The permissions to set.
             * @return This builder for chaining.
             */
            public Builder setPermissions(int index, String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ensurePermissionsIsMutable();
                permissions_.set(index, value);
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 权限字符列表
             * </pre>
             *
             * <code>repeated string permissions = 10;</code>
             *
             * @param value The permissions to add.
             * @return This builder for chaining.
             */
            public Builder addPermissions(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                ensurePermissionsIsMutable();
                permissions_.add(value);
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 权限字符列表
             * </pre>
             *
             * <code>repeated string permissions = 10;</code>
             *
             * @param values The permissions to add.
             * @return This builder for chaining.
             */
            public Builder addAllPermissions(Iterable<String> values) {
                ensurePermissionsIsMutable();
                AbstractMessageLite.Builder.addAll(
                        values, permissions_);
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 权限字符列表
             * </pre>
             *
             * <code>repeated string permissions = 10;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearPermissions() {
                permissions_ = LazyStringArrayList.EMPTY;
                bitField0_ = (bitField0_ & ~0x00000002);
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 权限字符列表
             * </pre>
             *
             * <code>repeated string permissions = 10;</code>
             *
             * @param value The bytes of the permissions to add.
             * @return This builder for chaining.
             */
            public Builder addPermissionsBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);
                ensurePermissionsIsMutable();
                permissions_.add(value);
                onChanged();
                return this;
            }

            @Override
            public Builder setUnknownFields(final UnknownFieldSet unknownFields) {
                return super.setUnknownFields(unknownFields);
            }

            @Override
            public Builder mergeUnknownFields(final UnknownFieldSet unknownFields) {
                return super.mergeUnknownFields(unknownFields);
            }

            // @@protoc_insertion_point(builder_scope:pb.AdminUser)
        }

        // @@protoc_insertion_point(class_scope:pb.AdminUser)
        private static final SystemClient.AdminUser DEFAULT_INSTANCE;

        static {
            DEFAULT_INSTANCE = new SystemClient.AdminUser();
        }

        public static SystemClient.AdminUser getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private static final Parser<AdminUser> PARSER = new AbstractParser<AdminUser>() {
            @Override
            public AdminUser parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException {
                return new AdminUser(input, extensionRegistry);
            }
        };

        public static Parser<AdminUser> parser() {
            return PARSER;
        }

        @Override
        public Parser<AdminUser> getParserForType() {
            return PARSER;
        }

        @Override
        public SystemClient.AdminUser getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

    }

    public interface AdminUserInfoOrBuilder extends MessageOrBuilder {

        /**
         * <pre>
         * 用户ID
         * </pre>
         *
         * <code>int64 user_id = 2;</code>
         *
         * @return The userId.
         */
        long getUserId();

        /**
         * <pre>
         * 姓名
         * </pre>
         *
         * <code>string user_name = 3;</code>
         *
         * @return The userName.
         */
        String getUserName();

        /**
         * <pre>
         * 姓名
         * </pre>
         *
         * <code>string user_name = 3;</code>
         *
         * @return The bytes for userName.
         */
        ByteString
        getUserNameBytes();

        /**
         * <pre>
         * 手机号
         * </pre>
         *
         * <code>string user_phone = 4;</code>
         *
         * @return The userPhone.
         */
        String getUserPhone();

        /**
         * <pre>
         * 手机号
         * </pre>
         *
         * <code>string user_phone = 4;</code>
         *
         * @return The bytes for userPhone.
         */
        ByteString
        getUserPhoneBytes();

        /**
         * <pre>
         * 邮箱
         * </pre>
         *
         * <code>string user_email = 5;</code>
         *
         * @return The userEmail.
         */
        String getUserEmail();

        /**
         * <pre>
         * 邮箱
         * </pre>
         *
         * <code>string user_email = 5;</code>
         *
         * @return The bytes for userEmail.
         */
        ByteString
        getUserEmailBytes();

        /**
         * <pre>
         * 昵称
         * </pre>
         *
         * <code>string nick_name = 6;</code>
         *
         * @return The nickName.
         */
        String getNickName();

        /**
         * <pre>
         * 昵称
         * </pre>
         *
         * <code>string nick_name = 6;</code>
         *
         * @return The bytes for nickName.
         */
        ByteString
        getNickNameBytes();

        /**
         * <pre>
         * 头像
         * </pre>
         *
         * <code>string avatar = 7;</code>
         *
         * @return The avatar.
         */
        String getAvatar();

        /**
         * <pre>
         * 头像
         * </pre>
         *
         * <code>string avatar = 7;</code>
         *
         * @return The bytes for avatar.
         */
        ByteString
        getAvatarBytes();

        /**
         * <pre>
         * 性别
         * </pre>
         *
         * <code>int32 sex = 8;</code>
         *
         * @return The sex.
         */
        int getSex();
    }

    /**
     * Protobuf type {@code pb.AdminUserInfo}
     */
    public static final class AdminUserInfo extends GeneratedMessageV3 implements AdminUserInfoOrBuilder {
        private static final long serialVersionUID = 0L;

        // Use AdminUserInfo.newBuilder() to construct.
        private AdminUserInfo(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private AdminUserInfo() {
            userName_ = "";
            userPhone_ = "";
            userEmail_ = "";
            nickName_ = "";
            avatar_ = "";
        }

        @Override
        @SuppressWarnings({"unused"})
        protected Object newInstance(
                UnusedPrivateParameter unused) {
            return new AdminUserInfo();
        }

        @Override
        public final UnknownFieldSet
        getUnknownFields() {
            return this.unknownFields;
        }

        private AdminUserInfo(
                CodedInputStream input,
                ExtensionRegistryLite extensionRegistry)

                throws InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new NullPointerException();
            }
            UnknownFieldSet.Builder unknownFields =
                    UnknownFieldSet.newBuilder();
            try {
                boolean done = false;
                while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0:
                            done = true;
                            break;
                        case 16: {

                            userId_ = input.readInt64();
                            break;
                        }
                        case 26: {
                            String s = input.readStringRequireUtf8();

                            userName_ = s;
                            break;
                        }
                        case 34: {
                            String s = input.readStringRequireUtf8();

                            userPhone_ = s;
                            break;
                        }
                        case 42: {
                            String s = input.readStringRequireUtf8();

                            userEmail_ = s;
                            break;
                        }
                        case 50: {
                            String s = input.readStringRequireUtf8();

                            nickName_ = s;
                            break;
                        }
                        case 58: {
                            String s = input.readStringRequireUtf8();

                            avatar_ = s;
                            break;
                        }
                        case 64: {

                            sex_ = input.readInt32();
                            break;
                        }
                        default: {
                            if (!parseUnknownField(
                                    input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                            break;
                        }
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            } catch (UninitializedMessageException e) {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(this);
            } catch (java.io.IOException e) {
                throw new InvalidProtocolBufferException(
                        e).setUnfinishedMessage(this);
            } finally {
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }

        public static Descriptors.Descriptor
        getDescriptor() {
            return SystemClient.internal_static_pb_AdminUserInfo_descriptor;
        }

        @Override
        protected FieldAccessorTable
        internalGetFieldAccessorTable() {
            return SystemClient.internal_static_pb_AdminUserInfo_fieldAccessorTable
                    .ensureFieldAccessorsInitialized(
                            SystemClient.AdminUserInfo.class, SystemClient.AdminUserInfo.Builder.class);
        }

        public static final int USER_ID_FIELD_NUMBER = 2;
        private long userId_;

        /**
         * <pre>
         * 用户ID
         * </pre>
         *
         * <code>int64 user_id = 2;</code>
         *
         * @return The userId.
         */
        @Override
        public long getUserId() {
            return userId_;
        }

        public static final int USER_NAME_FIELD_NUMBER = 3;
        private volatile Object userName_;

        /**
         * <pre>
         * 姓名
         * </pre>
         *
         * <code>string user_name = 3;</code>
         *
         * @return The userName.
         */
        @Override
        public String getUserName() {
            Object ref = userName_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                userName_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 姓名
         * </pre>
         *
         * <code>string user_name = 3;</code>
         *
         * @return The bytes for userName.
         */
        @Override
        public ByteString
        getUserNameBytes() {
            Object ref = userName_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                userName_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int USER_PHONE_FIELD_NUMBER = 4;
        private volatile Object userPhone_;

        /**
         * <pre>
         * 手机号
         * </pre>
         *
         * <code>string user_phone = 4;</code>
         *
         * @return The userPhone.
         */
        @Override
        public String getUserPhone() {
            Object ref = userPhone_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                userPhone_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 手机号
         * </pre>
         *
         * <code>string user_phone = 4;</code>
         *
         * @return The bytes for userPhone.
         */
        @Override
        public ByteString
        getUserPhoneBytes() {
            Object ref = userPhone_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                userPhone_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int USER_EMAIL_FIELD_NUMBER = 5;
        private volatile Object userEmail_;

        /**
         * <pre>
         * 邮箱
         * </pre>
         *
         * <code>string user_email = 5;</code>
         *
         * @return The userEmail.
         */
        @Override
        public String getUserEmail() {
            Object ref = userEmail_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                userEmail_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 邮箱
         * </pre>
         *
         * <code>string user_email = 5;</code>
         *
         * @return The bytes for userEmail.
         */
        @Override
        public ByteString
        getUserEmailBytes() {
            Object ref = userEmail_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                userEmail_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int NICK_NAME_FIELD_NUMBER = 6;
        private volatile Object nickName_;

        /**
         * <pre>
         * 昵称
         * </pre>
         *
         * <code>string nick_name = 6;</code>
         *
         * @return The nickName.
         */
        @Override
        public String getNickName() {
            Object ref = nickName_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                nickName_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 昵称
         * </pre>
         *
         * <code>string nick_name = 6;</code>
         *
         * @return The bytes for nickName.
         */
        @Override
        public ByteString
        getNickNameBytes() {
            Object ref = nickName_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                nickName_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int AVATAR_FIELD_NUMBER = 7;
        private volatile Object avatar_;

        /**
         * <pre>
         * 头像
         * </pre>
         *
         * <code>string avatar = 7;</code>
         *
         * @return The avatar.
         */
        @Override
        public String getAvatar() {
            Object ref = avatar_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                avatar_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 头像
         * </pre>
         *
         * <code>string avatar = 7;</code>
         *
         * @return The bytes for avatar.
         */
        @Override
        public ByteString
        getAvatarBytes() {
            Object ref = avatar_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                avatar_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int SEX_FIELD_NUMBER = 8;
        private int sex_;

        /**
         * <pre>
         * 性别
         * </pre>
         *
         * <code>int32 sex = 8;</code>
         *
         * @return The sex.
         */
        @Override
        public int getSex() {
            return sex_;
        }

        private byte memoizedIsInitialized = -1;

        @Override
        public final boolean isInitialized() {
            byte isInitialized = memoizedIsInitialized;
            if (isInitialized == 1) return true;
            if (isInitialized == 0) return false;

            memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output)
                throws java.io.IOException {
            if (userId_ != 0L) {
                output.writeInt64(2, userId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userName_)) {
                GeneratedMessageV3.writeString(output, 3, userName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userPhone_)) {
                GeneratedMessageV3.writeString(output, 4, userPhone_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userEmail_)) {
                GeneratedMessageV3.writeString(output, 5, userEmail_);
            }
            if (!GeneratedMessageV3.isStringEmpty(nickName_)) {
                GeneratedMessageV3.writeString(output, 6, nickName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(avatar_)) {
                GeneratedMessageV3.writeString(output, 7, avatar_);
            }
            if (sex_ != 0) {
                output.writeInt32(8, sex_);
            }
            unknownFields.writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = memoizedSize;
            if (size != -1) return size;

            size = 0;
            if (userId_ != 0L) {
                size += CodedOutputStream
                        .computeInt64Size(2, userId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userName_)) {
                size += GeneratedMessageV3.computeStringSize(3, userName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userPhone_)) {
                size += GeneratedMessageV3.computeStringSize(4, userPhone_);
            }
            if (!GeneratedMessageV3.isStringEmpty(userEmail_)) {
                size += GeneratedMessageV3.computeStringSize(5, userEmail_);
            }
            if (!GeneratedMessageV3.isStringEmpty(nickName_)) {
                size += GeneratedMessageV3.computeStringSize(6, nickName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(avatar_)) {
                size += GeneratedMessageV3.computeStringSize(7, avatar_);
            }
            if (sex_ != 0) {
                size += CodedOutputStream
                        .computeInt32Size(8, sex_);
            }
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemClient.AdminUserInfo)) {
                return super.equals(obj);
            }
            SystemClient.AdminUserInfo other = (SystemClient.AdminUserInfo) obj;

            if (getUserId()
                    != other.getUserId()) return false;
            if (!getUserName()
                    .equals(other.getUserName())) return false;
            if (!getUserPhone()
                    .equals(other.getUserPhone())) return false;
            if (!getUserEmail()
                    .equals(other.getUserEmail())) return false;
            if (!getNickName()
                    .equals(other.getNickName())) return false;
            if (!getAvatar()
                    .equals(other.getAvatar())) return false;
            if (getSex()
                    != other.getSex()) return false;
            if (!unknownFields.equals(other.unknownFields)) return false;
            return true;
        }

        @Override
        public int hashCode() {
            if (memoizedHashCode != 0) {
                return memoizedHashCode;
            }
            int hash = 41;
            hash = (19 * hash) + getDescriptor().hashCode();
            hash = (37 * hash) + USER_ID_FIELD_NUMBER;
            hash = (53 * hash) + Internal.hashLong(
                    getUserId());
            hash = (37 * hash) + USER_NAME_FIELD_NUMBER;
            hash = (53 * hash) + getUserName().hashCode();
            hash = (37 * hash) + USER_PHONE_FIELD_NUMBER;
            hash = (53 * hash) + getUserPhone().hashCode();
            hash = (37 * hash) + USER_EMAIL_FIELD_NUMBER;
            hash = (53 * hash) + getUserEmail().hashCode();
            hash = (37 * hash) + NICK_NAME_FIELD_NUMBER;
            hash = (53 * hash) + getNickName().hashCode();
            hash = (37 * hash) + AVATAR_FIELD_NUMBER;
            hash = (53 * hash) + getAvatar().hashCode();
            hash = (37 * hash) + SEX_FIELD_NUMBER;
            hash = (53 * hash) + getSex();
            hash = (29 * hash) + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static SystemClient.AdminUserInfo parseFrom(
                java.nio.ByteBuffer data)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.AdminUserInfo parseFrom(
                java.nio.ByteBuffer data,
                ExtensionRegistryLite extensionRegistry)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.AdminUserInfo parseFrom(
                ByteString data)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.AdminUserInfo parseFrom(
                ByteString data,
                ExtensionRegistryLite extensionRegistry)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.AdminUserInfo parseFrom(byte[] data)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.AdminUserInfo parseFrom(
                byte[] data,
                ExtensionRegistryLite extensionRegistry)

                throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.AdminUserInfo parseFrom(java.io.InputStream input)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.AdminUserInfo parseFrom(
                java.io.InputStream input,
                ExtensionRegistryLite extensionRegistry)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.AdminUserInfo parseDelimitedFrom(java.io.InputStream input)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input);
        }

        public static SystemClient.AdminUserInfo parseDelimitedFrom(
                java.io.InputStream input,
                ExtensionRegistryLite extensionRegistry)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.AdminUserInfo parseFrom(
                CodedInputStream input)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.AdminUserInfo parseFrom(
                CodedInputStream input,
                ExtensionRegistryLite extensionRegistry)
                throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SystemClient.AdminUserInfo prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE
                    ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(
                BuilderParent parent) {
            Builder builder = new Builder(parent);
            return builder;
        }

        /**
         * Protobuf type {@code pb.AdminUserInfo}
         */
        public static final class Builder extends
                GeneratedMessageV3.Builder<Builder> implements
                // @@protoc_insertion_point(builder_implements:pb.AdminUserInfo)
                SystemClient.AdminUserInfoOrBuilder {
            public static Descriptors.Descriptor getDescriptor() {
                return SystemClient.internal_static_pb_AdminUserInfo_descriptor;
            }

            @Override
            protected FieldAccessorTable
            internalGetFieldAccessorTable() {
                return SystemClient.internal_static_pb_AdminUserInfo_fieldAccessorTable
                        .ensureFieldAccessorsInitialized(
                                SystemClient.AdminUserInfo.class, SystemClient.AdminUserInfo.Builder.class);
            }

            // Construct using pb.Rpcpb.AdminUserInfo.newBuilder()
            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(
                    BuilderParent parent) {
                super(parent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3
                        .alwaysUseFieldBuilders) {
                }
            }

            @Override
            public Builder clear() {
                super.clear();
                userId_ = 0L;

                userName_ = "";

                userPhone_ = "";

                userEmail_ = "";

                nickName_ = "";

                avatar_ = "";

                sex_ = 0;

                return this;
            }

            @Override
            public Descriptors.Descriptor
            getDescriptorForType() {
                return SystemClient.internal_static_pb_AdminUserInfo_descriptor;
            }

            @Override
            public SystemClient.AdminUserInfo getDefaultInstanceForType() {
                return SystemClient.AdminUserInfo.getDefaultInstance();
            }

            @Override
            public SystemClient.AdminUserInfo build() {
                SystemClient.AdminUserInfo result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SystemClient.AdminUserInfo buildPartial() {
                SystemClient.AdminUserInfo result = new SystemClient.AdminUserInfo(this);
                result.userId_ = userId_;
                result.userName_ = userName_;
                result.userPhone_ = userPhone_;
                result.userEmail_ = userEmail_;
                result.nickName_ = nickName_;
                result.avatar_ = avatar_;
                result.sex_ = sex_;
                onBuilt();
                return result;
            }

            @Override
            public Builder clone() {
                return super.clone();
            }

            @Override
            public Builder setField(
                    Descriptors.FieldDescriptor field,
                    Object value) {
                return super.setField(field, value);
            }

            @Override
            public Builder clearField(
                    Descriptors.FieldDescriptor field) {
                return super.clearField(field);
            }

            @Override
            public Builder clearOneof(
                    Descriptors.OneofDescriptor oneof) {
                return super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(
                    Descriptors.FieldDescriptor field,
                    int index, Object value) {
                return super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(
                    Descriptors.FieldDescriptor field,
                    Object value) {
                return super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SystemClient.AdminUserInfo) {
                    return mergeFrom((SystemClient.AdminUserInfo) other);
                } else {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(SystemClient.AdminUserInfo other) {
                if (other == SystemClient.AdminUserInfo.getDefaultInstance()) return this;
                if (other.getUserId() != 0L) {
                    setUserId(other.getUserId());
                }
                if (!other.getUserName().isEmpty()) {
                    userName_ = other.userName_;
                    onChanged();
                }
                if (!other.getUserPhone().isEmpty()) {
                    userPhone_ = other.userPhone_;
                    onChanged();
                }
                if (!other.getUserEmail().isEmpty()) {
                    userEmail_ = other.userEmail_;
                    onChanged();
                }
                if (!other.getNickName().isEmpty()) {
                    nickName_ = other.nickName_;
                    onChanged();
                }
                if (!other.getAvatar().isEmpty()) {
                    avatar_ = other.avatar_;
                    onChanged();
                }
                if (other.getSex() != 0) {
                    setSex(other.getSex());
                }
                this.mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override
            public final boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(
                    CodedInputStream input,
                    ExtensionRegistryLite extensionRegistry)
                    throws java.io.IOException {
                SystemClient.AdminUserInfo parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                } catch (InvalidProtocolBufferException e) {
                    parsedMessage = (SystemClient.AdminUserInfo) e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private long userId_;

            /**
             * <pre>
             * 用户ID
             * </pre>
             *
             * <code>int64 user_id = 2;</code>
             *
             * @return The userId.
             */
            @Override
            public long getUserId() {
                return userId_;
            }

            /**
             * <pre>
             * 用户ID
             * </pre>
             *
             * <code>int64 user_id = 2;</code>
             *
             * @param value The userId to set.
             * @return This builder for chaining.
             */
            public Builder setUserId(long value) {

                userId_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 用户ID
             * </pre>
             *
             * <code>int64 user_id = 2;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearUserId() {

                userId_ = 0L;
                onChanged();
                return this;
            }

            private Object userName_ = "";

            /**
             * <pre>
             * 姓名
             * </pre>
             *
             * <code>string user_name = 3;</code>
             *
             * @return The userName.
             */
            public String getUserName() {
                Object ref = userName_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    userName_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 姓名
             * </pre>
             *
             * <code>string user_name = 3;</code>
             *
             * @return The bytes for userName.
             */
            public ByteString
            getUserNameBytes() {
                Object ref = userName_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    userName_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 姓名
             * </pre>
             *
             * <code>string user_name = 3;</code>
             *
             * @param value The userName to set.
             * @return This builder for chaining.
             */
            public Builder setUserName(
                    String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                userName_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 姓名
             * </pre>
             *
             * <code>string user_name = 3;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearUserName() {

                userName_ = getDefaultInstance().getUserName();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 姓名
             * </pre>
             *
             * <code>string user_name = 3;</code>
             *
             * @param value The bytes for userName to set.
             * @return This builder for chaining.
             */
            public Builder setUserNameBytes(
                    ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                userName_ = value;
                onChanged();
                return this;
            }

            private Object userPhone_ = "";

            /**
             * <pre>
             * 手机号
             * </pre>
             *
             * <code>string user_phone = 4;</code>
             *
             * @return The userPhone.
             */
            public String getUserPhone() {
                Object ref = userPhone_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    userPhone_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 手机号
             * </pre>
             *
             * <code>string user_phone = 4;</code>
             *
             * @return The bytes for userPhone.
             */
            public ByteString
            getUserPhoneBytes() {
                Object ref = userPhone_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    userPhone_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 手机号
             * </pre>
             *
             * <code>string user_phone = 4;</code>
             *
             * @param value The userPhone to set.
             * @return This builder for chaining.
             */
            public Builder setUserPhone(
                    String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                userPhone_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 手机号
             * </pre>
             *
             * <code>string user_phone = 4;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearUserPhone() {

                userPhone_ = getDefaultInstance().getUserPhone();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 手机号
             * </pre>
             *
             * <code>string user_phone = 4;</code>
             *
             * @param value The bytes for userPhone to set.
             * @return This builder for chaining.
             */
            public Builder setUserPhoneBytes(
                    ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                userPhone_ = value;
                onChanged();
                return this;
            }

            private Object userEmail_ = "";

            /**
             * <pre>
             * 邮箱
             * </pre>
             *
             * <code>string user_email = 5;</code>
             *
             * @return The userEmail.
             */
            public String getUserEmail() {
                Object ref = userEmail_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    userEmail_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 邮箱
             * </pre>
             *
             * <code>string user_email = 5;</code>
             *
             * @return The bytes for userEmail.
             */
            public ByteString
            getUserEmailBytes() {
                Object ref = userEmail_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    userEmail_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 邮箱
             * </pre>
             *
             * <code>string user_email = 5;</code>
             *
             * @param value The userEmail to set.
             * @return This builder for chaining.
             */
            public Builder setUserEmail(
                    String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                userEmail_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 邮箱
             * </pre>
             *
             * <code>string user_email = 5;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearUserEmail() {

                userEmail_ = getDefaultInstance().getUserEmail();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 邮箱
             * </pre>
             *
             * <code>string user_email = 5;</code>
             *
             * @param value The bytes for userEmail to set.
             * @return This builder for chaining.
             */
            public Builder setUserEmailBytes(
                    ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                userEmail_ = value;
                onChanged();
                return this;
            }

            private Object nickName_ = "";

            /**
             * <pre>
             * 昵称
             * </pre>
             *
             * <code>string nick_name = 6;</code>
             *
             * @return The nickName.
             */
            public String getNickName() {
                Object ref = nickName_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    nickName_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 昵称
             * </pre>
             *
             * <code>string nick_name = 6;</code>
             *
             * @return The bytes for nickName.
             */
            public ByteString
            getNickNameBytes() {
                Object ref = nickName_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    nickName_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 昵称
             * </pre>
             *
             * <code>string nick_name = 6;</code>
             *
             * @param value The nickName to set.
             * @return This builder for chaining.
             */
            public Builder setNickName(
                    String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                nickName_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 昵称
             * </pre>
             *
             * <code>string nick_name = 6;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearNickName() {

                nickName_ = getDefaultInstance().getNickName();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 昵称
             * </pre>
             *
             * <code>string nick_name = 6;</code>
             *
             * @param value The bytes for nickName to set.
             * @return This builder for chaining.
             */
            public Builder setNickNameBytes(
                    ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                nickName_ = value;
                onChanged();
                return this;
            }

            private Object avatar_ = "";

            /**
             * <pre>
             * 头像
             * </pre>
             *
             * <code>string avatar = 7;</code>
             *
             * @return The avatar.
             */
            public String getAvatar() {
                Object ref = avatar_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    avatar_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 头像
             * </pre>
             *
             * <code>string avatar = 7;</code>
             *
             * @return The bytes for avatar.
             */
            public ByteString
            getAvatarBytes() {
                Object ref = avatar_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    avatar_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 头像
             * </pre>
             *
             * <code>string avatar = 7;</code>
             *
             * @param value The avatar to set.
             * @return This builder for chaining.
             */
            public Builder setAvatar(
                    String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                avatar_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 头像
             * </pre>
             *
             * <code>string avatar = 7;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearAvatar() {

                avatar_ = getDefaultInstance().getAvatar();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 头像
             * </pre>
             *
             * <code>string avatar = 7;</code>
             *
             * @param value The bytes for avatar to set.
             * @return This builder for chaining.
             */
            public Builder setAvatarBytes(
                    ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                avatar_ = value;
                onChanged();
                return this;
            }

            private int sex_;

            /**
             * <pre>
             * 性别
             * </pre>
             *
             * <code>int32 sex = 8;</code>
             *
             * @return The sex.
             */
            @Override
            public int getSex() {
                return sex_;
            }

            /**
             * <pre>
             * 性别
             * </pre>
             *
             * <code>int32 sex = 8;</code>
             *
             * @param value The sex to set.
             * @return This builder for chaining.
             */
            public Builder setSex(int value) {

                sex_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 性别
             * </pre>
             *
             * <code>int32 sex = 8;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearSex() {

                sex_ = 0;
                onChanged();
                return this;
            }

            @Override
            public Builder setUnknownFields(final UnknownFieldSet unknownFields) {
                return super.setUnknownFields(unknownFields);
            }

            @Override
            public Builder mergeUnknownFields(final UnknownFieldSet unknownFields) {
                return super.mergeUnknownFields(unknownFields);
            }


            // @@protoc_insertion_point(builder_scope:pb.AdminUserInfo)
        }

        // @@protoc_insertion_point(class_scope:pb.AdminUserInfo)
        private static final SystemClient.AdminUserInfo DEFAULT_INSTANCE;

        static {
            DEFAULT_INSTANCE = new SystemClient.AdminUserInfo();
        }

        public static SystemClient.AdminUserInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private static final Parser<AdminUserInfo>
                PARSER = new AbstractParser<AdminUserInfo>() {
            @Override
            public AdminUserInfo parsePartialFrom(
                    CodedInputStream input,
                    ExtensionRegistryLite extensionRegistry)
                    throws InvalidProtocolBufferException {
                return new AdminUserInfo(input, extensionRegistry);
            }
        };

        public static Parser<AdminUserInfo> parser() {
            return PARSER;
        }

        @Override
        public Parser<AdminUserInfo> getParserForType() {
            return PARSER;
        }

        @Override
        public SystemClient.AdminUserInfo getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

    }

    public interface AdminRoleOrBuilder extends MessageOrBuilder {

        /**
         * <pre>
         * 角色ID
         * </pre>
         *
         * <code>int64 role_id = 2;</code>
         *
         * @return The roleId.
         */
        long getRoleId();

        /**
         * <pre>
         * 角色名称
         * </pre>
         *
         * <code>string role_name = 3;</code>
         *
         * @return The roleName.
         */
        String getRoleName();

        /**
         * <pre>
         * 角色名称
         * </pre>
         *
         * <code>string role_name = 3;</code>
         *
         * @return The bytes for roleName.
         */
        ByteString getRoleNameBytes();
    }

    /**
     * Protobuf type {@code pb.AdminRole}
     */
    public static final class AdminRole extends GeneratedMessageV3 implements AdminRoleOrBuilder {
        private static final long serialVersionUID = 0L;

        // Use AdminRole.newBuilder() to construct.
        private AdminRole(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private AdminRole() {
            roleName_ = "";
        }

        @Override
        @SuppressWarnings({"unused"})
        protected Object newInstance(UnusedPrivateParameter unused) {
            return new AdminRole();
        }

        @Override
        public UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private AdminRole(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new NullPointerException();
            }
            UnknownFieldSet.Builder unknownFields =
                    UnknownFieldSet.newBuilder();
            try {
                boolean done = false;
                while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0:
                            done = true;
                            break;
                        case 16: {

                            roleId_ = input.readInt64();
                            break;
                        }
                        case 26: {

                            roleName_ = input.readStringRequireUtf8();
                            break;
                        }
                        default: {
                            if (!parseUnknownField(input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                            break;
                        }
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            } catch (UninitializedMessageException e) {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(this);
            } catch (java.io.IOException e) {
                throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
            } finally {
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }

        public static Descriptors.Descriptor getDescriptor() {
            return SystemClient.internal_static_pb_AdminRole_descriptor;
        }

        @Override
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemClient.internal_static_pb_AdminRole_fieldAccessorTable
                    .ensureFieldAccessorsInitialized(
                            SystemClient.AdminRole.class, SystemClient.AdminRole.Builder.class);
        }

        public static final int ROLE_ID_FIELD_NUMBER = 2;
        private long roleId_;

        /**
         * <pre>
         * 角色ID
         * </pre>
         *
         * <code>int64 role_id = 2;</code>
         *
         * @return The roleId.
         */
        @Override
        public long getRoleId() {
            return roleId_;
        }

        public static final int ROLE_NAME_FIELD_NUMBER = 3;
        private volatile Object roleName_;

        /**
         * <pre>
         * 角色名称
         * </pre>
         *
         * <code>string role_name = 3;</code>
         *
         * @return The roleName.
         */
        @Override
        public String getRoleName() {
            Object ref = roleName_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs = (ByteString) ref;
                String s = bs.toStringUtf8();
                roleName_ = s;
                return s;
            }
        }

        /**
         * <pre>
         * 角色名称
         * </pre>
         *
         * <code>string role_name = 3;</code>
         *
         * @return The bytes for roleName.
         */
        @Override
        public ByteString getRoleNameBytes() {
            Object ref = roleName_;
            if (ref instanceof String) {
                ByteString b = ByteString.copyFromUtf8((String) ref);
                roleName_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        private byte memoizedIsInitialized = -1;

        @Override
        public boolean isInitialized() {
            byte isInitialized = memoizedIsInitialized;
            if (isInitialized == 1) return true;
            if (isInitialized == 0) return false;

            memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws java.io.IOException {
            if (roleId_ != 0L) {
                output.writeInt64(2, roleId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(roleName_)) {
                GeneratedMessageV3.writeString(output, 3, roleName_);
            }
            unknownFields.writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = memoizedSize;
            if (size != -1) return size;

            size = 0;
            if (roleId_ != 0L) {
                size += CodedOutputStream.computeInt64Size(2, roleId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(roleName_)) {
                size += GeneratedMessageV3.computeStringSize(3, roleName_);
            }
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemClient.AdminRole)) {
                return super.equals(obj);
            }
            SystemClient.AdminRole other = (SystemClient.AdminRole) obj;

            if (getRoleId() != other.getRoleId()) return false;
            if (!getRoleName().equals(other.getRoleName())) return false;
            return unknownFields.equals(other.unknownFields);
        }

        @Override
        public int hashCode() {
            if (memoizedHashCode != 0) {
                return memoizedHashCode;
            }
            int hash = 41;
            hash = (19 * hash) + getDescriptor().hashCode();
            hash = (37 * hash) + ROLE_ID_FIELD_NUMBER;
            hash = (53 * hash) + Internal.hashLong(getRoleId());
            hash = (37 * hash) + ROLE_NAME_FIELD_NUMBER;
            hash = (53 * hash) + getRoleName().hashCode();
            hash = (29 * hash) + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static SystemClient.AdminRole parseFrom(java.nio.ByteBuffer data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.AdminRole parseFrom(java.nio.ByteBuffer data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.AdminRole parseFrom(ByteString data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.AdminRole parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.AdminRole parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.AdminRole parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.AdminRole parseFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static SystemClient.AdminRole parseFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.AdminRole parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input);
        }

        public static SystemClient.AdminRole parseDelimitedFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.AdminRole parseFrom(CodedInputStream input) throws java.io.IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input);
        }

        public static SystemClient.AdminRole parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SystemClient.AdminRole prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(BuilderParent parent) {
            return new Builder(parent);
        }

        /**
         * Protobuf type {@code pb.AdminRole}
         */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SystemClient.AdminRoleOrBuilder {
            public static Descriptors.Descriptor getDescriptor() {
                return SystemClient.internal_static_pb_AdminRole_descriptor;
            }

            @Override
            protected FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemClient.internal_static_pb_AdminRole_fieldAccessorTable
                        .ensureFieldAccessorsInitialized(
                                SystemClient.AdminRole.class, SystemClient.AdminRole.Builder.class);
            }

            // Construct using pb.Rpcpb.AdminRole.newBuilder()
            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(BuilderParent parent) {
                super(parent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
            }

            @Override
            public Builder clear() {
                super.clear();
                roleId_ = 0L;

                roleName_ = "";

                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return SystemClient.internal_static_pb_AdminRole_descriptor;
            }

            @Override
            public SystemClient.AdminRole getDefaultInstanceForType() {
                return SystemClient.AdminRole.getDefaultInstance();
            }

            @Override
            public SystemClient.AdminRole build() {
                SystemClient.AdminRole result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SystemClient.AdminRole buildPartial() {
                SystemClient.AdminRole result = new SystemClient.AdminRole(this);
                result.roleId_ = roleId_;
                result.roleName_ = roleName_;
                onBuilt();
                return result;
            }

            @Override
            public Builder clone() {
                return super.clone();
            }

            @Override
            public Builder setField(Descriptors.FieldDescriptor field, Object value) {
                return super.setField(field, value);
            }

            @Override
            public Builder clearField(Descriptors.FieldDescriptor field) {
                return super.clearField(field);
            }

            @Override
            public Builder clearOneof(Descriptors.OneofDescriptor oneof) {
                return super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value) {
                return super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value) {
                return super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SystemClient.AdminRole) {
                    return mergeFrom((SystemClient.AdminRole) other);
                } else {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(SystemClient.AdminRole other) {
                if (other == SystemClient.AdminRole.getDefaultInstance()) return this;
                if (other.getRoleId() != 0L) {
                    setRoleId(other.getRoleId());
                }
                if (!other.getRoleName().isEmpty()) {
                    roleName_ = other.roleName_;
                    onChanged();
                }
                this.mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override
            public boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                SystemClient.AdminRole parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                } catch (InvalidProtocolBufferException e) {
                    parsedMessage = (SystemClient.AdminRole) e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private long roleId_;

            /**
             * <pre>
             * 角色ID
             * </pre>
             *
             * <code>int64 role_id = 2;</code>
             *
             * @return The roleId.
             */
            @Override
            public long getRoleId() {
                return roleId_;
            }

            /**
             * <pre>
             * 角色ID
             * </pre>
             *
             * <code>int64 role_id = 2;</code>
             *
             * @param value The roleId to set.
             * @return This builder for chaining.
             */
            public Builder setRoleId(long value) {

                roleId_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 角色ID
             * </pre>
             *
             * <code>int64 role_id = 2;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearRoleId() {

                roleId_ = 0L;
                onChanged();
                return this;
            }

            private Object roleName_ = "";

            /**
             * <pre>
             * 角色名称
             * </pre>
             *
             * <code>string role_name = 3;</code>
             *
             * @return The roleName.
             */
            public String getRoleName() {
                Object ref = roleName_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    roleName_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <pre>
             * 角色名称
             * </pre>
             *
             * <code>string role_name = 3;</code>
             *
             * @return The bytes for roleName.
             */
            public ByteString getRoleNameBytes() {
                Object ref = roleName_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    roleName_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <pre>
             * 角色名称
             * </pre>
             *
             * <code>string role_name = 3;</code>
             *
             * @param value The roleName to set.
             * @return This builder for chaining.
             */
            public Builder setRoleName(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                roleName_ = value;
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 角色名称
             * </pre>
             *
             * <code>string role_name = 3;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearRoleName() {

                roleName_ = getDefaultInstance().getRoleName();
                onChanged();
                return this;
            }

            /**
             * <pre>
             * 角色名称
             * </pre>
             *
             * <code>string role_name = 3;</code>
             *
             * @param value The bytes for roleName to set.
             * @return This builder for chaining.
             */
            public Builder setRoleNameBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                roleName_ = value;
                onChanged();
                return this;
            }

            @Override
            public Builder setUnknownFields(final UnknownFieldSet unknownFields) {
                return super.setUnknownFields(unknownFields);
            }

            @Override
            public Builder mergeUnknownFields(final UnknownFieldSet unknownFields) {
                return super.mergeUnknownFields(unknownFields);
            }

            // @@protoc_insertion_point(builder_scope:pb.AdminRole)
        }

        // @@protoc_insertion_point(class_scope:pb.AdminRole)
        private static final SystemClient.AdminRole DEFAULT_INSTANCE;

        static {
            DEFAULT_INSTANCE = new SystemClient.AdminRole();
        }

        public static SystemClient.AdminRole getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private static final Parser<AdminRole> PARSER = new AbstractParser<>() {
            @Override
            public AdminRole parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return new AdminRole(input, extensionRegistry);
            }
        };

        public static Parser<AdminRole> parser() {
            return PARSER;
        }

        @Override
        public Parser<AdminRole> getParserForType() {
            return PARSER;
        }

        @Override
        public SystemClient.AdminRole getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

    }

    public interface MenuTreeModelOrBuilder extends MessageOrBuilder {

        /**
         * <code>int64 id = 1;</code>
         *
         * @return The id.
         */
        long getId();

        /**
         * <code>string name = 2;</code>
         *
         * @return The name.
         */
        String getName();

        /**
         * <code>string name = 2;</code>
         *
         * @return The bytes for name.
         */
        ByteString getNameBytes();

        /**
         * <code>string name_en = 3;</code>
         *
         * @return The nameEn.
         */
        String getNameEn();

        /**
         * <code>string name_en = 3;</code>
         *
         * @return The bytes for nameEn.
         */
        ByteString getNameEnBytes();

        /**
         * <code>string icon = 4;</code>
         *
         * @return The icon.
         */
        String getIcon();

        /**
         * <code>string icon = 4;</code>
         *
         * @return The bytes for icon.
         */
        ByteString getIconBytes();

        /**
         * <code>string path = 5;</code>
         *
         * @return The path.
         */
        String getPath();

        /**
         * <code>string path = 5;</code>
         *
         * @return The bytes for path.
         */
        ByteString getPathBytes();

        /**
         * <code>bool hidden = 6;</code>
         *
         * @return The hidden.
         */
        boolean getHidden();

        /**
         * <code>string redirect = 7;</code>
         *
         * @return The redirect.
         */
        String getRedirect();

        /**
         * <code>string redirect = 7;</code>
         *
         * @return The bytes for redirect.
         */
        ByteString getRedirectBytes();

        /**
         * <code>string component = 8;</code>
         *
         * @return The component.
         */
        String getComponent();

        /**
         * <code>string component = 8;</code>
         *
         * @return The bytes for component.
         */
        ByteString getComponentBytes();

        /**
         * <code>string query = 9;</code>
         *
         * @return The query.
         */
        String getQuery();

        /**
         * <code>string query = 9;</code>
         *
         * @return The bytes for query.
         */
        ByteString getQueryBytes();

        /**
         * <code>bool always_show = 10;</code>
         *
         * @return The alwaysShow.
         */
        boolean getAlwaysShow();

        /**
         * <code>repeated .pb.MenuTreeModel children = 12;</code>
         */
        java.util.List<MenuTreeModel> getChildrenList();

        /**
         * <code>repeated .pb.MenuTreeModel children = 12;</code>
         */
        SystemClient.MenuTreeModel getChildren(int index);

        /**
         * <code>repeated .pb.MenuTreeModel children = 12;</code>
         */
        int getChildrenCount();

        /**
         * <code>repeated .pb.MenuTreeModel children = 12;</code>
         */
        java.util.List<? extends MenuTreeModelOrBuilder> getChildrenOrBuilderList();

        /**
         * <code>repeated .pb.MenuTreeModel children = 12;</code>
         */
        SystemClient.MenuTreeModelOrBuilder getChildrenOrBuilder(int index);
    }

    /**
     * Protobuf type {@code pb.MenuTreeModel}
     */
    public static final class MenuTreeModel extends GeneratedMessageV3 implements MenuTreeModelOrBuilder {
        private static final long serialVersionUID = 0L;

        // Use MenuTreeModel.newBuilder() to construct.
        private MenuTreeModel(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
        }

        private MenuTreeModel() {
            name_ = "";
            nameEn_ = "";
            icon_ = "";
            path_ = "";
            redirect_ = "";
            component_ = "";
            query_ = "";
            children_ = java.util.Collections.emptyList();
        }

        @Override
        @SuppressWarnings({"unused"})
        protected Object newInstance(UnusedPrivateParameter unused) {
            return new MenuTreeModel();
        }

        @Override
        public UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        private MenuTreeModel(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            this();
            if (extensionRegistry == null) {
                throw new NullPointerException();
            }
            int mutable_bitField0_ = 0;
            UnknownFieldSet.Builder unknownFields = UnknownFieldSet.newBuilder();
            try {
                boolean done = false;
                while (!done) {
                    int tag = input.readTag();
                    switch (tag) {
                        case 0:
                            done = true;
                            break;
                        case 8: {

                            id_ = input.readInt64();
                            break;
                        }
                        case 18: {
                            name_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 26: {
                            nameEn_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 34: {
                            icon_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 42: {
                            path_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 48: {

                            hidden_ = input.readBool();
                            break;
                        }
                        case 58: {
                            redirect_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 66: {
                            component_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 74: {
                            query_ = input.readStringRequireUtf8();
                            break;
                        }
                        case 80: {

                            alwaysShow_ = input.readBool();
                            break;
                        }
                        case 98: {
                            if ((mutable_bitField0_ & 0x00000001) == 0) {
                                children_ = new java.util.ArrayList<MenuTreeModel>();
                                mutable_bitField0_ |= 0x00000001;
                            }
                            children_.add(input.readMessage(SystemClient.MenuTreeModel.parser(), extensionRegistry));
                            break;
                        }
                        default: {
                            if (!parseUnknownField(
                                    input, unknownFields, extensionRegistry, tag)) {
                                done = true;
                            }
                            break;
                        }
                    }
                }
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(this);
            } catch (UninitializedMessageException e) {
                throw e.asInvalidProtocolBufferException().setUnfinishedMessage(this);
            } catch (java.io.IOException e) {
                throw new InvalidProtocolBufferException(e).setUnfinishedMessage(this);
            } finally {
                if (((mutable_bitField0_ & 0x00000001) != 0)) {
                    children_ = java.util.Collections.unmodifiableList(children_);
                }
                this.unknownFields = unknownFields.build();
                makeExtensionsImmutable();
            }
        }

        public static Descriptors.Descriptor getDescriptor() {
            return SystemClient.internal_static_pb_MenuTreeModel_descriptor;
        }

        @Override
        protected FieldAccessorTable internalGetFieldAccessorTable() {
            return SystemClient.internal_static_pb_MenuTreeModel_fieldAccessorTable
                    .ensureFieldAccessorsInitialized(
                            SystemClient.MenuTreeModel.class, SystemClient.MenuTreeModel.Builder.class);
        }

        public static final int ID_FIELD_NUMBER = 1;
        private long id_;

        /**
         * <code>int64 id = 1;</code>
         *
         * @return The id.
         */
        @Override
        public long getId() {
            return id_;
        }

        public static final int NAME_FIELD_NUMBER = 2;
        private volatile Object name_;

        /**
         * <code>string name = 2;</code>
         *
         * @return The name.
         */
        @Override
        public String getName() {
            Object ref = name_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                name_ = s;
                return s;
            }
        }

        /**
         * <code>string name = 2;</code>
         *
         * @return The bytes for name.
         */
        @Override
        public ByteString getNameBytes() {
            Object ref = name_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                name_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int NAME_EN_FIELD_NUMBER = 3;
        private volatile Object nameEn_;

        /**
         * <code>string name_en = 3;</code>
         *
         * @return The nameEn.
         */
        @Override
        public String getNameEn() {
            Object ref = nameEn_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                nameEn_ = s;
                return s;
            }
        }

        /**
         * <code>string name_en = 3;</code>
         *
         * @return The bytes for nameEn.
         */
        @Override
        public ByteString getNameEnBytes() {
            Object ref = nameEn_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                nameEn_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int ICON_FIELD_NUMBER = 4;
        private volatile Object icon_;

        /**
         * <code>string icon = 4;</code>
         *
         * @return The icon.
         */
        @Override
        public String getIcon() {
            Object ref = icon_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                icon_ = s;
                return s;
            }
        }

        /**
         * <code>string icon = 4;</code>
         *
         * @return The bytes for icon.
         */
        @Override
        public ByteString getIconBytes() {
            Object ref = icon_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                icon_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int PATH_FIELD_NUMBER = 5;
        private volatile Object path_;

        /**
         * <code>string path = 5;</code>
         *
         * @return The path.
         */
        @Override
        public String getPath() {
            Object ref = path_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                path_ = s;
                return s;
            }
        }

        /**
         * <code>string path = 5;</code>
         *
         * @return The bytes for path.
         */
        @Override
        public ByteString getPathBytes() {
            Object ref = path_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                path_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int HIDDEN_FIELD_NUMBER = 6;
        private boolean hidden_;

        /**
         * <code>bool hidden = 6;</code>
         *
         * @return The hidden.
         */
        @Override
        public boolean getHidden() {
            return hidden_;
        }

        public static final int REDIRECT_FIELD_NUMBER = 7;
        private volatile Object redirect_;

        /**
         * <code>string redirect = 7;</code>
         *
         * @return The redirect.
         */
        @Override
        public String getRedirect() {
            Object ref = redirect_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                redirect_ = s;
                return s;
            }
        }

        /**
         * <code>string redirect = 7;</code>
         *
         * @return The bytes for redirect.
         */
        @Override
        public ByteString getRedirectBytes() {
            Object ref = redirect_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                redirect_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int COMPONENT_FIELD_NUMBER = 8;
        private volatile Object component_;

        /**
         * <code>string component = 8;</code>
         *
         * @return The component.
         */
        @Override
        public String getComponent() {
            Object ref = component_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                component_ = s;
                return s;
            }
        }

        /**
         * <code>string component = 8;</code>
         *
         * @return The bytes for component.
         */
        @Override
        public ByteString getComponentBytes() {
            Object ref = component_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                component_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int QUERY_FIELD_NUMBER = 9;
        private volatile Object query_;

        /**
         * <code>string query = 9;</code>
         *
         * @return The query.
         */
        @Override
        public String getQuery() {
            Object ref = query_;
            if (ref instanceof String) {
                return (String) ref;
            } else {
                ByteString bs =
                        (ByteString) ref;
                String s = bs.toStringUtf8();
                query_ = s;
                return s;
            }
        }

        /**
         * <code>string query = 9;</code>
         *
         * @return The bytes for query.
         */
        @Override
        public ByteString getQueryBytes() {
            Object ref = query_;
            if (ref instanceof String) {
                ByteString b =
                        ByteString.copyFromUtf8(
                                (String) ref);
                query_ = b;
                return b;
            } else {
                return (ByteString) ref;
            }
        }

        public static final int ALWAYS_SHOW_FIELD_NUMBER = 10;
        private boolean alwaysShow_;

        /**
         * <code>bool always_show = 10;</code>
         *
         * @return The alwaysShow.
         */
        @Override
        public boolean getAlwaysShow() {
            return alwaysShow_;
        }

        public static final int CHILDREN_FIELD_NUMBER = 12;
        private java.util.List<MenuTreeModel> children_;

        /**
         * <code>repeated .pb.MenuTreeModel children = 12;</code>
         */
        @Override
        public java.util.List<MenuTreeModel> getChildrenList() {
            return children_;
        }

        /**
         * <code>repeated .pb.MenuTreeModel children = 12;</code>
         */
        @Override
        public java.util.List<? extends MenuTreeModelOrBuilder> getChildrenOrBuilderList() {
            return children_;
        }

        /**
         * <code>repeated .pb.MenuTreeModel children = 12;</code>
         */
        @Override
        public int getChildrenCount() {
            return children_.size();
        }

        /**
         * <code>repeated .pb.MenuTreeModel children = 12;</code>
         */
        @Override
        public SystemClient.MenuTreeModel getChildren(int index) {
            return children_.get(index);
        }

        /**
         * <code>repeated .pb.MenuTreeModel children = 12;</code>
         */
        @Override
        public SystemClient.MenuTreeModelOrBuilder getChildrenOrBuilder(int index) {
            return children_.get(index);
        }

        private byte memoizedIsInitialized = -1;

        @Override
        public boolean isInitialized() {
            byte isInitialized = memoizedIsInitialized;
            if (isInitialized == 1) return true;
            if (isInitialized == 0) return false;

            memoizedIsInitialized = 1;
            return true;
        }

        @Override
        public void writeTo(CodedOutputStream output) throws java.io.IOException {
            if (id_ != 0L) {
                output.writeInt64(1, id_);
            }
            if (!GeneratedMessageV3.isStringEmpty(name_)) {
                GeneratedMessageV3.writeString(output, 2, name_);
            }
            if (!GeneratedMessageV3.isStringEmpty(nameEn_)) {
                GeneratedMessageV3.writeString(output, 3, nameEn_);
            }
            if (!GeneratedMessageV3.isStringEmpty(icon_)) {
                GeneratedMessageV3.writeString(output, 4, icon_);
            }
            if (!GeneratedMessageV3.isStringEmpty(path_)) {
                GeneratedMessageV3.writeString(output, 5, path_);
            }
            if (hidden_) {
                output.writeBool(6, hidden_);
            }
            if (!GeneratedMessageV3.isStringEmpty(redirect_)) {
                GeneratedMessageV3.writeString(output, 7, redirect_);
            }
            if (!GeneratedMessageV3.isStringEmpty(component_)) {
                GeneratedMessageV3.writeString(output, 8, component_);
            }
            if (!GeneratedMessageV3.isStringEmpty(query_)) {
                GeneratedMessageV3.writeString(output, 9, query_);
            }
            if (alwaysShow_) {
                output.writeBool(10, alwaysShow_);
            }
            for (MenuTreeModel menuTreeModel : children_) {
                output.writeMessage(12, menuTreeModel);
            }
            unknownFields.writeTo(output);
        }

        @Override
        public int getSerializedSize() {
            int size = memoizedSize;
            if (size != -1) return size;

            size = 0;
            if (id_ != 0L) {
                size += CodedOutputStream
                        .computeInt64Size(1, id_);
            }
            if (!GeneratedMessageV3.isStringEmpty(name_)) {
                size += GeneratedMessageV3.computeStringSize(2, name_);
            }
            if (!GeneratedMessageV3.isStringEmpty(nameEn_)) {
                size += GeneratedMessageV3.computeStringSize(3, nameEn_);
            }
            if (!GeneratedMessageV3.isStringEmpty(icon_)) {
                size += GeneratedMessageV3.computeStringSize(4, icon_);
            }
            if (!GeneratedMessageV3.isStringEmpty(path_)) {
                size += GeneratedMessageV3.computeStringSize(5, path_);
            }
            if (hidden_) {
                size += CodedOutputStream
                        .computeBoolSize(6, hidden_);
            }
            if (!GeneratedMessageV3.isStringEmpty(redirect_)) {
                size += GeneratedMessageV3.computeStringSize(7, redirect_);
            }
            if (!GeneratedMessageV3.isStringEmpty(component_)) {
                size += GeneratedMessageV3.computeStringSize(8, component_);
            }
            if (!GeneratedMessageV3.isStringEmpty(query_)) {
                size += GeneratedMessageV3.computeStringSize(9, query_);
            }
            if (alwaysShow_) {
                size += CodedOutputStream
                        .computeBoolSize(10, alwaysShow_);
            }
            for (MenuTreeModel menuTreeModel : children_) {
                size += CodedOutputStream
                        .computeMessageSize(12, menuTreeModel);
            }
            size += unknownFields.getSerializedSize();
            memoizedSize = size;
            return size;
        }

        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SystemClient.MenuTreeModel)) {
                return super.equals(obj);
            }
            SystemClient.MenuTreeModel other = (SystemClient.MenuTreeModel) obj;

            if (getId() != other.getId()) return false;
            if (!getName().equals(other.getName())) return false;
            if (!getNameEn().equals(other.getNameEn())) return false;
            if (!getIcon().equals(other.getIcon())) return false;
            if (!getPath().equals(other.getPath())) return false;
            if (getHidden() != other.getHidden()) return false;
            if (!getRedirect().equals(other.getRedirect())) return false;
            if (!getComponent().equals(other.getComponent())) return false;
            if (!getQuery().equals(other.getQuery())) return false;
            if (getAlwaysShow() != other.getAlwaysShow()) return false;
            if (!getChildrenList().equals(other.getChildrenList())) return false;
            return unknownFields.equals(other.unknownFields);
        }

        @Override
        public int hashCode() {
            if (memoizedHashCode != 0) {
                return memoizedHashCode;
            }
            int hash = 41;
            hash = (19 * hash) + getDescriptor().hashCode();
            hash = (37 * hash) + ID_FIELD_NUMBER;
            hash = (53 * hash) + Internal.hashLong(
                    getId());
            hash = (37 * hash) + NAME_FIELD_NUMBER;
            hash = (53 * hash) + getName().hashCode();
            hash = (37 * hash) + NAME_EN_FIELD_NUMBER;
            hash = (53 * hash) + getNameEn().hashCode();
            hash = (37 * hash) + ICON_FIELD_NUMBER;
            hash = (53 * hash) + getIcon().hashCode();
            hash = (37 * hash) + PATH_FIELD_NUMBER;
            hash = (53 * hash) + getPath().hashCode();
            hash = (37 * hash) + HIDDEN_FIELD_NUMBER;
            hash = (53 * hash) + Internal.hashBoolean(
                    getHidden());
            hash = (37 * hash) + REDIRECT_FIELD_NUMBER;
            hash = (53 * hash) + getRedirect().hashCode();
            hash = (37 * hash) + COMPONENT_FIELD_NUMBER;
            hash = (53 * hash) + getComponent().hashCode();
            hash = (37 * hash) + QUERY_FIELD_NUMBER;
            hash = (53 * hash) + getQuery().hashCode();
            hash = (37 * hash) + ALWAYS_SHOW_FIELD_NUMBER;
            hash = (53 * hash) + Internal.hashBoolean(
                    getAlwaysShow());
            if (getChildrenCount() > 0) {
                hash = (37 * hash) + CHILDREN_FIELD_NUMBER;
                hash = (53 * hash) + getChildrenList().hashCode();
            }
            hash = (29 * hash) + unknownFields.hashCode();
            memoizedHashCode = hash;
            return hash;
        }

        public static SystemClient.MenuTreeModel parseFrom(java.nio.ByteBuffer data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.MenuTreeModel parseFrom(java.nio.ByteBuffer data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.MenuTreeModel parseFrom(ByteString data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.MenuTreeModel parseFrom(ByteString data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.MenuTreeModel parseFrom(byte[] data) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data);
        }

        public static SystemClient.MenuTreeModel parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(data, extensionRegistry);
        }

        public static SystemClient.MenuTreeModel parseFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.MenuTreeModel parseFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.MenuTreeModel parseDelimitedFrom(java.io.InputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input);
        }

        public static SystemClient.MenuTreeModel parseDelimitedFrom(java.io.InputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseDelimitedWithIOException(PARSER, input, extensionRegistry);
        }

        public static SystemClient.MenuTreeModel parseFrom(CodedInputStream input) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input);
        }

        public static SystemClient.MenuTreeModel parseFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
            return GeneratedMessageV3
                    .parseWithIOException(PARSER, input, extensionRegistry);
        }

        @Override
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SystemClient.MenuTreeModel prototype) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(prototype);
        }

        @Override
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE
                    ? new Builder() : new Builder().mergeFrom(this);
        }

        @Override
        protected Builder newBuilderForType(BuilderParent parent) {
            return new Builder(parent);
        }

        /**
         * Protobuf type {@code pb.MenuTreeModel}
         */
        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements
                // @@protoc_insertion_point(builder_implements:pb.MenuTreeModel)
                SystemClient.MenuTreeModelOrBuilder {
            public static Descriptors.Descriptor getDescriptor() {
                return SystemClient.internal_static_pb_MenuTreeModel_descriptor;
            }

            @Override
            protected FieldAccessorTable internalGetFieldAccessorTable() {
                return SystemClient.internal_static_pb_MenuTreeModel_fieldAccessorTable
                        .ensureFieldAccessorsInitialized(
                                SystemClient.MenuTreeModel.class, SystemClient.MenuTreeModel.Builder.class);
            }

            // Construct using pb.Rpcpb.MenuTreeModel.newBuilder()
            private Builder() {
                maybeForceBuilderInitialization();
            }

            private Builder(BuilderParent parent) {
                super(parent);
                maybeForceBuilderInitialization();
            }

            private void maybeForceBuilderInitialization() {
                if (GeneratedMessageV3
                        .alwaysUseFieldBuilders) {
                    getChildrenFieldBuilder();
                }
            }

            @Override
            public Builder clear() {
                super.clear();
                id_ = 0L;

                name_ = "";

                nameEn_ = "";

                icon_ = "";

                path_ = "";

                hidden_ = false;

                redirect_ = "";

                component_ = "";

                query_ = "";

                alwaysShow_ = false;

                if (childrenBuilder_ == null) {
                    children_ = java.util.Collections.emptyList();
                    bitField0_ = (bitField0_ & ~0x00000001);
                } else {
                    childrenBuilder_.clear();
                }
                return this;
            }

            @Override
            public Descriptors.Descriptor getDescriptorForType() {
                return SystemClient.internal_static_pb_MenuTreeModel_descriptor;
            }

            @Override
            public SystemClient.MenuTreeModel getDefaultInstanceForType() {
                return SystemClient.MenuTreeModel.getDefaultInstance();
            }

            @Override
            public SystemClient.MenuTreeModel build() {
                SystemClient.MenuTreeModel result = buildPartial();
                if (!result.isInitialized()) {
                    throw newUninitializedMessageException(result);
                }
                return result;
            }

            @Override
            public SystemClient.MenuTreeModel buildPartial() {
                SystemClient.MenuTreeModel result = new SystemClient.MenuTreeModel(this);
                int from_bitField0_ = bitField0_;
                result.id_ = id_;
                result.name_ = name_;
                result.nameEn_ = nameEn_;
                result.icon_ = icon_;
                result.path_ = path_;
                result.hidden_ = hidden_;
                result.redirect_ = redirect_;
                result.component_ = component_;
                result.query_ = query_;
                result.alwaysShow_ = alwaysShow_;
                if (childrenBuilder_ == null) {
                    if (((bitField0_ & 0x00000001) != 0)) {
                        children_ = java.util.Collections.unmodifiableList(children_);
                        bitField0_ = (bitField0_ & ~0x00000001);
                    }
                    result.children_ = children_;
                } else {
                    result.children_ = childrenBuilder_.build();
                }
                onBuilt();
                return result;
            }

            @Override
            public Builder clone() {
                return super.clone();
            }

            @Override
            public Builder setField(Descriptors.FieldDescriptor field, Object value) {
                return super.setField(field, value);
            }

            @Override
            public Builder clearField(Descriptors.FieldDescriptor field) {
                return super.clearField(field);
            }

            @Override
            public Builder clearOneof(Descriptors.OneofDescriptor oneof) {
                return super.clearOneof(oneof);
            }

            @Override
            public Builder setRepeatedField(Descriptors.FieldDescriptor field, int index, Object value) {
                return super.setRepeatedField(field, index, value);
            }

            @Override
            public Builder addRepeatedField(Descriptors.FieldDescriptor field, Object value) {
                return super.addRepeatedField(field, value);
            }

            @Override
            public Builder mergeFrom(Message other) {
                if (other instanceof SystemClient.MenuTreeModel) {
                    return mergeFrom((SystemClient.MenuTreeModel) other);
                } else {
                    super.mergeFrom(other);
                    return this;
                }
            }

            public Builder mergeFrom(SystemClient.MenuTreeModel other) {
                if (other == SystemClient.MenuTreeModel.getDefaultInstance()) return this;
                if (other.getId() != 0L) {
                    setId(other.getId());
                }
                if (!other.getName().isEmpty()) {
                    name_ = other.name_;
                    onChanged();
                }
                if (!other.getNameEn().isEmpty()) {
                    nameEn_ = other.nameEn_;
                    onChanged();
                }
                if (!other.getIcon().isEmpty()) {
                    icon_ = other.icon_;
                    onChanged();
                }
                if (!other.getPath().isEmpty()) {
                    path_ = other.path_;
                    onChanged();
                }
                if (other.getHidden()) {
                    setHidden(true);
                }
                if (!other.getRedirect().isEmpty()) {
                    redirect_ = other.redirect_;
                    onChanged();
                }
                if (!other.getComponent().isEmpty()) {
                    component_ = other.component_;
                    onChanged();
                }
                if (!other.getQuery().isEmpty()) {
                    query_ = other.query_;
                    onChanged();
                }
                if (other.getAlwaysShow()) {
                    setAlwaysShow(true);
                }
                if (childrenBuilder_ == null) {
                    if (!other.children_.isEmpty()) {
                        if (children_.isEmpty()) {
                            children_ = other.children_;
                            bitField0_ = (bitField0_ & ~0x00000001);
                        } else {
                            ensureChildrenIsMutable();
                            children_.addAll(other.children_);
                        }
                        onChanged();
                    }
                } else {
                    if (!other.children_.isEmpty()) {
                        if (childrenBuilder_.isEmpty()) {
                            childrenBuilder_.dispose();
                            childrenBuilder_ = null;
                            children_ = other.children_;
                            bitField0_ = (bitField0_ & ~0x00000001);
                            childrenBuilder_ =
                                    GeneratedMessageV3.alwaysUseFieldBuilders ?
                                            getChildrenFieldBuilder() : null;
                        } else {
                            childrenBuilder_.addAllMessages(other.children_);
                        }
                    }
                }
                this.mergeUnknownFields(other.unknownFields);
                onChanged();
                return this;
            }

            @Override
            public boolean isInitialized() {
                return true;
            }

            @Override
            public Builder mergeFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws java.io.IOException {
                SystemClient.MenuTreeModel parsedMessage = null;
                try {
                    parsedMessage = PARSER.parsePartialFrom(input, extensionRegistry);
                } catch (InvalidProtocolBufferException e) {
                    parsedMessage = (SystemClient.MenuTreeModel) e.getUnfinishedMessage();
                    throw e.unwrapIOException();
                } finally {
                    if (parsedMessage != null) {
                        mergeFrom(parsedMessage);
                    }
                }
                return this;
            }

            private int bitField0_;

            private long id_;

            /**
             * <code>int64 id = 1;</code>
             *
             * @return The id.
             */
            @Override
            public long getId() {
                return id_;
            }

            /**
             * <code>int64 id = 1;</code>
             *
             * @param value The id to set.
             * @return This builder for chaining.
             */
            public Builder setId(long value) {
                id_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>int64 id = 1;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearId() {

                id_ = 0L;
                onChanged();
                return this;
            }

            private Object name_ = "";

            /**
             * <code>string name = 2;</code>
             *
             * @return The name.
             */
            public String getName() {
                Object ref = name_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    name_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string name = 2;</code>
             *
             * @return The bytes for name.
             */
            public ByteString getNameBytes() {
                Object ref = name_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    name_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string name = 2;</code>
             *
             * @param value The name to set.
             * @return This builder for chaining.
             */
            public Builder setName(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                name_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string name = 2;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearName() {

                name_ = getDefaultInstance().getName();
                onChanged();
                return this;
            }

            /**
             * <code>string name = 2;</code>
             *
             * @param value The bytes for name to set.
             * @return This builder for chaining.
             */
            public Builder setNameBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                name_ = value;
                onChanged();
                return this;
            }

            private Object nameEn_ = "";

            /**
             * <code>string name_en = 3;</code>
             *
             * @return The nameEn.
             */
            public String getNameEn() {
                Object ref = nameEn_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    nameEn_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string name_en = 3;</code>
             *
             * @return The bytes for nameEn.
             */
            public ByteString getNameEnBytes() {
                Object ref = nameEn_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    nameEn_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string name_en = 3;</code>
             *
             * @param value The nameEn to set.
             * @return This builder for chaining.
             */
            public Builder setNameEn(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                nameEn_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string name_en = 3;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearNameEn() {

                nameEn_ = getDefaultInstance().getNameEn();
                onChanged();
                return this;
            }

            /**
             * <code>string name_en = 3;</code>
             *
             * @param value The bytes for nameEn to set.
             * @return This builder for chaining.
             */
            public Builder setNameEnBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                nameEn_ = value;
                onChanged();
                return this;
            }

            private Object icon_ = "";

            /**
             * <code>string icon = 4;</code>
             *
             * @return The icon.
             */
            public String getIcon() {
                Object ref = icon_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    icon_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string icon = 4;</code>
             *
             * @return The bytes for icon.
             */
            public ByteString getIconBytes() {
                Object ref = icon_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    icon_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string icon = 4;</code>
             *
             * @param value The icon to set.
             * @return This builder for chaining.
             */
            public Builder setIcon(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                icon_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string icon = 4;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearIcon() {

                icon_ = getDefaultInstance().getIcon();
                onChanged();
                return this;
            }

            /**
             * <code>string icon = 4;</code>
             *
             * @param value The bytes for icon to set.
             * @return This builder for chaining.
             */
            public Builder setIconBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                icon_ = value;
                onChanged();
                return this;
            }

            private Object path_ = "";

            /**
             * <code>string path = 5;</code>
             *
             * @return The path.
             */
            public String getPath() {
                Object ref = path_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    path_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string path = 5;</code>
             *
             * @return The bytes for path.
             */
            public ByteString getPathBytes() {
                Object ref = path_;
                if (ref instanceof String) {
                    ByteString b =
                            ByteString.copyFromUtf8(
                                    (String) ref);
                    path_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string path = 5;</code>
             *
             * @param value The path to set.
             * @return This builder for chaining.
             */
            public Builder setPath(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                path_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string path = 5;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearPath() {

                path_ = getDefaultInstance().getPath();
                onChanged();
                return this;
            }

            /**
             * <code>string path = 5;</code>
             *
             * @param value The bytes for path to set.
             * @return This builder for chaining.
             */
            public Builder setPathBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                path_ = value;
                onChanged();
                return this;
            }

            private boolean hidden_;

            /**
             * <code>bool hidden = 6;</code>
             *
             * @return The hidden.
             */
            @Override
            public boolean getHidden() {
                return hidden_;
            }

            /**
             * <code>bool hidden = 6;</code>
             *
             * @param value The hidden to set.
             * @return This builder for chaining.
             */
            public Builder setHidden(boolean value) {

                hidden_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>bool hidden = 6;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearHidden() {

                hidden_ = false;
                onChanged();
                return this;
            }

            private Object redirect_ = "";

            /**
             * <code>string redirect = 7;</code>
             *
             * @return The redirect.
             */
            public String getRedirect() {
                Object ref = redirect_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    redirect_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string redirect = 7;</code>
             *
             * @return The bytes for redirect.
             */
            public ByteString getRedirectBytes() {
                Object ref = redirect_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String) ref);
                    redirect_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string redirect = 7;</code>
             *
             * @param value The redirect to set.
             * @return This builder for chaining.
             */
            public Builder setRedirect(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                redirect_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string redirect = 7;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearRedirect() {

                redirect_ = getDefaultInstance().getRedirect();
                onChanged();
                return this;
            }

            /**
             * <code>string redirect = 7;</code>
             *
             * @param value The bytes for redirect to set.
             * @return This builder for chaining.
             */
            public Builder setRedirectBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                redirect_ = value;
                onChanged();
                return this;
            }

            private Object component_ = "";

            /**
             * <code>string component = 8;</code>
             *
             * @return The component.
             */
            public String getComponent() {
                Object ref = component_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    component_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string component = 8;</code>
             *
             * @return The bytes for component.
             */
            public ByteString getComponentBytes() {
                Object ref = component_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String) ref);
                    component_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string component = 8;</code>
             *
             * @param value The component to set.
             * @return This builder for chaining.
             */
            public Builder setComponent(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                component_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string component = 8;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearComponent() {

                component_ = getDefaultInstance().getComponent();
                onChanged();
                return this;
            }

            /**
             * <code>string component = 8;</code>
             *
             * @param value The bytes for component to set.
             * @return This builder for chaining.
             */
            public Builder setComponentBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                component_ = value;
                onChanged();
                return this;
            }

            private Object query_ = "";

            /**
             * <code>string query = 9;</code>
             *
             * @return The query.
             */
            public String getQuery() {
                Object ref = query_;
                if (!(ref instanceof String)) {
                    ByteString bs =
                            (ByteString) ref;
                    String s = bs.toStringUtf8();
                    query_ = s;
                    return s;
                } else {
                    return (String) ref;
                }
            }

            /**
             * <code>string query = 9;</code>
             *
             * @return The bytes for query.
             */
            public ByteString getQueryBytes() {
                Object ref = query_;
                if (ref instanceof String) {
                    ByteString b = ByteString.copyFromUtf8((String) ref);
                    query_ = b;
                    return b;
                } else {
                    return (ByteString) ref;
                }
            }

            /**
             * <code>string query = 9;</code>
             *
             * @param value The query to set.
             * @return This builder for chaining.
             */
            public Builder setQuery(String value) {
                if (value == null) {
                    throw new NullPointerException();
                }

                query_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>string query = 9;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearQuery() {

                query_ = getDefaultInstance().getQuery();
                onChanged();
                return this;
            }

            /**
             * <code>string query = 9;</code>
             *
             * @param value The bytes for query to set.
             * @return This builder for chaining.
             */
            public Builder setQueryBytes(ByteString value) {
                if (value == null) {
                    throw new NullPointerException();
                }
                checkByteStringIsUtf8(value);

                query_ = value;
                onChanged();
                return this;
            }

            private boolean alwaysShow_;

            /**
             * <code>bool always_show = 10;</code>
             *
             * @return The alwaysShow.
             */
            @Override
            public boolean getAlwaysShow() {
                return alwaysShow_;
            }

            /**
             * <code>bool always_show = 10;</code>
             *
             * @param value The alwaysShow to set.
             * @return This builder for chaining.
             */
            public Builder setAlwaysShow(boolean value) {

                alwaysShow_ = value;
                onChanged();
                return this;
            }

            /**
             * <code>bool always_show = 10;</code>
             *
             * @return This builder for chaining.
             */
            public Builder clearAlwaysShow() {

                alwaysShow_ = false;
                onChanged();
                return this;
            }

            private java.util.List<MenuTreeModel> children_ = java.util.Collections.emptyList();

            private void ensureChildrenIsMutable() {
                if ((bitField0_ & 0x00000001) == 0) {
                    children_ = new java.util.ArrayList<MenuTreeModel>(children_);
                    bitField0_ |= 0x00000001;
                }
            }

            private RepeatedFieldBuilderV3<MenuTreeModel, Builder, MenuTreeModelOrBuilder> childrenBuilder_;

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public java.util.List<MenuTreeModel> getChildrenList() {
                if (childrenBuilder_ == null) {
                    return java.util.Collections.unmodifiableList(children_);
                } else {
                    return childrenBuilder_.getMessageList();
                }
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public int getChildrenCount() {
                if (childrenBuilder_ == null) {
                    return children_.size();
                } else {
                    return childrenBuilder_.getCount();
                }
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public SystemClient.MenuTreeModel getChildren(int index) {
                if (childrenBuilder_ == null) {
                    return children_.get(index);
                } else {
                    return childrenBuilder_.getMessage(index);
                }
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public Builder setChildren(int index, SystemClient.MenuTreeModel value) {
                if (childrenBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    ensureChildrenIsMutable();
                    children_.set(index, value);
                    onChanged();
                } else {
                    childrenBuilder_.setMessage(index, value);
                }
                return this;
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public Builder setChildren(int index, SystemClient.MenuTreeModel.Builder builderForValue) {
                if (childrenBuilder_ == null) {
                    ensureChildrenIsMutable();
                    children_.set(index, builderForValue.build());
                    onChanged();
                } else {
                    childrenBuilder_.setMessage(index, builderForValue.build());
                }
                return this;
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public Builder addChildren(SystemClient.MenuTreeModel value) {
                if (childrenBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    ensureChildrenIsMutable();
                    children_.add(value);
                    onChanged();
                } else {
                    childrenBuilder_.addMessage(value);
                }
                return this;
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public Builder addChildren(int index, SystemClient.MenuTreeModel value) {
                if (childrenBuilder_ == null) {
                    if (value == null) {
                        throw new NullPointerException();
                    }
                    ensureChildrenIsMutable();
                    children_.add(index, value);
                    onChanged();
                } else {
                    childrenBuilder_.addMessage(index, value);
                }
                return this;
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public Builder addChildren(SystemClient.MenuTreeModel.Builder builderForValue) {
                if (childrenBuilder_ == null) {
                    ensureChildrenIsMutable();
                    children_.add(builderForValue.build());
                    onChanged();
                } else {
                    childrenBuilder_.addMessage(builderForValue.build());
                }
                return this;
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public Builder addChildren(int index, SystemClient.MenuTreeModel.Builder builderForValue) {
                if (childrenBuilder_ == null) {
                    ensureChildrenIsMutable();
                    children_.add(index, builderForValue.build());
                    onChanged();
                } else {
                    childrenBuilder_.addMessage(index, builderForValue.build());
                }
                return this;
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public Builder addAllChildren(Iterable<? extends MenuTreeModel> values) {
                if (childrenBuilder_ == null) {
                    ensureChildrenIsMutable();
                    AbstractMessageLite.Builder.addAll(
                            values, children_);
                    onChanged();
                } else {
                    childrenBuilder_.addAllMessages(values);
                }
                return this;
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public Builder clearChildren() {
                if (childrenBuilder_ == null) {
                    children_ = java.util.Collections.emptyList();
                    bitField0_ = (bitField0_ & ~0x00000001);
                    onChanged();
                } else {
                    childrenBuilder_.clear();
                }
                return this;
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public Builder removeChildren(int index) {
                if (childrenBuilder_ == null) {
                    ensureChildrenIsMutable();
                    children_.remove(index);
                    onChanged();
                } else {
                    childrenBuilder_.remove(index);
                }
                return this;
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public SystemClient.MenuTreeModel.Builder getChildrenBuilder(int index) {
                return getChildrenFieldBuilder().getBuilder(index);
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public SystemClient.MenuTreeModelOrBuilder getChildrenOrBuilder(int index) {
                if (childrenBuilder_ == null) {
                    return children_.get(index);
                } else {
                    return childrenBuilder_.getMessageOrBuilder(index);
                }
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public java.util.List<? extends MenuTreeModelOrBuilder> getChildrenOrBuilderList() {
                if (childrenBuilder_ != null) {
                    return childrenBuilder_.getMessageOrBuilderList();
                } else {
                    return java.util.Collections.unmodifiableList(children_);
                }
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public SystemClient.MenuTreeModel.Builder addChildrenBuilder() {
                return getChildrenFieldBuilder().addBuilder(
                        SystemClient.MenuTreeModel.getDefaultInstance());
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public SystemClient.MenuTreeModel.Builder addChildrenBuilder(int index) {
                return getChildrenFieldBuilder().addBuilder(
                        index, SystemClient.MenuTreeModel.getDefaultInstance());
            }

            /**
             * <code>repeated .pb.MenuTreeModel children = 12;</code>
             */
            public java.util.List<Builder> getChildrenBuilderList() {
                return getChildrenFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<MenuTreeModel, Builder, MenuTreeModelOrBuilder> getChildrenFieldBuilder() {
                if (childrenBuilder_ == null) {
                    childrenBuilder_ = new RepeatedFieldBuilderV3<>(
                            children_,
                            ((bitField0_ & 0x00000001) != 0),
                            getParentForChildren(),
                            isClean());
                    children_ = null;
                }
                return childrenBuilder_;
            }

            @Override
            public Builder setUnknownFields(final UnknownFieldSet unknownFields) {
                return super.setUnknownFields(unknownFields);
            }

            @Override
            public Builder mergeUnknownFields(final UnknownFieldSet unknownFields) {
                return super.mergeUnknownFields(unknownFields);
            }


            // @@protoc_insertion_point(builder_scope:pb.MenuTreeModel)
        }

        // @@protoc_insertion_point(class_scope:pb.MenuTreeModel)
        private static final SystemClient.MenuTreeModel DEFAULT_INSTANCE;

        static {
            DEFAULT_INSTANCE = new SystemClient.MenuTreeModel();
        }

        public static SystemClient.MenuTreeModel getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private static final Parser<MenuTreeModel> PARSER = new AbstractParser<MenuTreeModel>() {
            @Override
            public MenuTreeModel parsePartialFrom(CodedInputStream input, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
                return new MenuTreeModel(input, extensionRegistry);
            }
        };

        public static Parser<MenuTreeModel> parser() {
            return PARSER;
        }

        @Override
        public Parser<MenuTreeModel> getParserForType() {
            return PARSER;
        }

        @Override
        public SystemClient.MenuTreeModel getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

    }

    private static final Descriptors.Descriptor internal_static_pb_RpcHeader_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_pb_RpcHeader_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_pb_rpc_param_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_pb_rpc_param_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_pb_rpc_resp_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_pb_rpc_resp_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_pb_LoginReq_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_pb_LoginReq_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_pb_UserRoleMenuReq_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_pb_UserRoleMenuReq_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_pb_UserListReq_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_pb_UserListReq_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_pb_UserListResp_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_pb_UserListResp_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_pb_AdminUser_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_pb_AdminUser_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_pb_AdminUserInfo_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_pb_AdminUserInfo_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_pb_AdminRole_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_pb_AdminRole_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_pb_MenuTreeModel_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_pb_MenuTreeModel_fieldAccessorTable;

    @Getter
    private static final Descriptors.FileDescriptor descriptor;

    static {
        String[] descriptorData = {
                "\n\013rpcpb.proto\022\002pb\"(\n\tRpcHeader\022\014\n\004uuid\030\001" +
                        " \001(\t\022\r\n\005token\030\002 \001(\t\"*\n\trpc_param\022\017\n\007app_" +
                        "key\030\001 \001(\t\022\014\n\004data\030\002 \001(\t\"7\n\010rpc_resp\022\014\n\004c" +
                        "ode\030\001 \001(\005\022\017\n\007message\030\002 \001(\t\022\014\n\004data\030\003 \001(\t" +
                        "\"N\n\010LoginReq\022\035\n\006header\030\001 \001(\0132\r.pb.RpcHea" +
                        "der\022\021\n\tuser_name\030\002 \001(\t\022\020\n\010password\030\003 \001(\t" +
                        "\"A\n\017UserRoleMenuReq\022\035\n\006header\030\001 \001(\0132\r.pb" +
                        ".RpcHeader\022\017\n\007role_id\030\002 \001(\003\"u\n\013UserListR" +
                        "eq\022\035\n\006header\030\001 \001(\0132\r.pb.RpcHeader\022\017\n\007rol" +
                        "e_id\030\002 \001(\003\022\021\n\tuser_name\030\003 \001(\t\022\022\n\nlogin_n" +
                        "ame\030\004 \001(\t\022\017\n\007job_num\030\005 \001(\003\">\n\014UserListRe" +
                        "sp\022\r\n\005total\030\002 \001(\003\022\037\n\004list\030\004 \003(\0132\021.pb.Adm" +
                        "inUserInfo\"\331\001\n\tAdminUser\022\035\n\006header\030\001 \001(\013" +
                        "2\r.pb.RpcHeader\022\017\n\007user_id\030\002 \001(\003\022\021\n\tuser" +
                        "_name\030\003 \001(\t\022\022\n\nuser_phone\030\004 \001(\t\022\022\n\nuser_" +
                        "email\030\005 \001(\t\022\021\n\tnick_name\030\006 \001(\t\022\016\n\006avatar" +
                        "\030\007 \001(\t\022\013\n\003sex\030\010 \001(\005\022\034\n\005roles\030\t \003(\0132\r.pb." +
                        "AdminRole\022\023\n\013permissions\030\n \003(\t\"\213\001\n\rAdmin" +
                        "UserInfo\022\017\n\007user_id\030\002 \001(\003\022\021\n\tuser_name\030\003" +
                        " \001(\t\022\022\n\nuser_phone\030\004 \001(\t\022\022\n\nuser_email\030\005" +
                        " \001(\t\022\021\n\tnick_name\030\006 \001(\t\022\016\n\006avatar\030\007 \001(\t\022" +
                        "\013\n\003sex\030\010 \001(\005\"/\n\tAdminRole\022\017\n\007role_id\030\002 \001" +
                        "(\003\022\021\n\trole_name\030\003 \001(\t\"\324\001\n\rMenuTreeModel\022" +
                        "\n\n\002id\030\001 \001(\003\022\014\n\004name\030\002 \001(\t\022\017\n\007name_en\030\003 \001" +
                        "(\t\022\014\n\004icon\030\004 \001(\t\022\014\n\004path\030\005 \001(\t\022\016\n\006hidden" +
                        "\030\006 \001(\010\022\020\n\010redirect\030\007 \001(\t\022\021\n\tcomponent\030\010 " +
                        "\001(\t\022\r\n\005query\030\t \001(\t\022\023\n\013always_show\030\n \001(\010\022" +
                        "#\n\010children\030\014 \003(\0132\021.pb.MenuTreeModel2\371\002\n" +
                        "\016system_service\022&\n\005Login\022\r.pb.rpc_param\032" +
                        "\014.pb.rpc_resp\"\000\022\'\n\006Logout\022\r.pb.rpc_param" +
                        "\032\014.pb.rpc_resp\"\000\022+\n\nCheckToken\022\r.pb.rpc_" +
                        "param\032\014.pb.rpc_resp\"\000\022-\n\014GetUserRoles\022\r." +
                        "pb.rpc_param\032\014.pb.rpc_resp\"\000\0223\n\022GetUserP" +
                        "ermissions\022\r.pb.rpc_param\032\014.pb.rpc_resp\"" +
                        "\000\022,\n\013GetUserMenu\022\r.pb.rpc_param\032\014.pb.rpc" +
                        "_resp\"\000\022,\n\013GetRoleMenu\022\r.pb.rpc_param\032\014." +
                        "pb.rpc_resp\"\000\022)\n\010UserList\022\r.pb.rpc_param" +
                        "\032\014.pb.rpc_resp\"\000B\007Z\005./;pbb\006proto3"
        };
        descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(descriptorData, new Descriptors.FileDescriptor[]{});
        internal_static_pb_RpcHeader_descriptor = getDescriptor().getMessageTypes().get(0);
        internal_static_pb_RpcHeader_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_pb_RpcHeader_descriptor, new String[]{"Uuid", "Token",});
        internal_static_pb_rpc_param_descriptor = getDescriptor().getMessageTypes().get(1);
        internal_static_pb_rpc_param_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_pb_rpc_param_descriptor, new String[]{"AppKey", "Data",});
        internal_static_pb_rpc_resp_descriptor = getDescriptor().getMessageTypes().get(2);
        internal_static_pb_rpc_resp_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_pb_rpc_resp_descriptor, new String[]{"Code", "Message", "Data",});
        internal_static_pb_LoginReq_descriptor = getDescriptor().getMessageTypes().get(3);
        internal_static_pb_LoginReq_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_pb_LoginReq_descriptor, new String[]{"Header", "UserName", "Password",});
        internal_static_pb_UserRoleMenuReq_descriptor = getDescriptor().getMessageTypes().get(4);
        internal_static_pb_UserRoleMenuReq_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_pb_UserRoleMenuReq_descriptor, new String[]{"Header", "RoleId",});
        internal_static_pb_UserListReq_descriptor = getDescriptor().getMessageTypes().get(5);
        internal_static_pb_UserListReq_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_pb_UserListReq_descriptor, new String[]{"Header", "RoleId", "UserName", "LoginName", "JobNum",});
        internal_static_pb_UserListResp_descriptor = getDescriptor().getMessageTypes().get(6);
        internal_static_pb_UserListResp_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_pb_UserListResp_descriptor, new String[]{"Total", "List",});
        internal_static_pb_AdminUser_descriptor = getDescriptor().getMessageTypes().get(7);
        internal_static_pb_AdminUser_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_pb_AdminUser_descriptor, new String[]{"Header", "UserId", "UserName", "UserPhone", "UserEmail", "NickName", "Avatar", "Sex", "Roles", "Permissions",});
        internal_static_pb_AdminUserInfo_descriptor = getDescriptor().getMessageTypes().get(8);
        internal_static_pb_AdminUserInfo_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_pb_AdminUserInfo_descriptor, new String[]{"UserId", "UserName", "UserPhone", "UserEmail", "NickName", "Avatar", "Sex",});
        internal_static_pb_AdminRole_descriptor = getDescriptor().getMessageTypes().get(9);
        internal_static_pb_AdminRole_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_pb_AdminRole_descriptor, new String[]{"RoleId", "RoleName",});
        internal_static_pb_MenuTreeModel_descriptor = getDescriptor().getMessageTypes().get(10);
        internal_static_pb_MenuTreeModel_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(internal_static_pb_MenuTreeModel_descriptor, new String[]{"Id", "Name", "NameEn", "Icon", "Path", "Hidden", "Redirect", "Component", "Query", "AlwaysShow", "Children",});
    }

    // @@protoc_insertion_point(outer_class_scope)
}
