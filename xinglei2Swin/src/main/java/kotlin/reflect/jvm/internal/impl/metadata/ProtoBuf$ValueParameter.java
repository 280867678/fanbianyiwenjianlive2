package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ValueParameterOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

public final class ProtoBuf$ValueParameter extends ExtendableMessage<ProtoBuf$ValueParameter> implements ValueParameterOrBuilder {
    public static Parser<ProtoBuf$ValueParameter> PARSER = new ProtoBuf$ValueParameter$1();
    private static final ProtoBuf$ValueParameter defaultInstance = new ProtoBuf$ValueParameter(true);
    private int bitField0_;
    private int flags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private int typeId_;
    private ProtoBuf$Type type_;
    private final ByteString unknownFields;
    private int varargElementTypeId_;
    private ProtoBuf$Type varargElementType_;

    public static final class Builder extends ExtendableBuilder<ProtoBuf$ValueParameter, Builder> implements ValueParameterOrBuilder {
        private int bitField0_;
        private int flags_;
        private int name_;
        private int typeId_;
        private ProtoBuf$Type type_ = ProtoBuf$Type.getDefaultInstance();
        private int varargElementTypeId_;
        private ProtoBuf$Type varargElementType_ = ProtoBuf$Type.getDefaultInstance();

        private void maybeForceBuilderInitialization() {
        }

        private Builder() {
            maybeForceBuilderInitialization();
        }

        private static Builder create() {
            return new Builder();
        }

        public Builder clone() {
            return create().mergeFrom(buildPartial());
        }

        public ProtoBuf$ValueParameter getDefaultInstanceForType() {
            return ProtoBuf$ValueParameter.getDefaultInstance();
        }

        public ProtoBuf$ValueParameter build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$ValueParameter buildPartial() {
            ProtoBuf$ValueParameter protoBuf$ValueParameter = new ProtoBuf$ValueParameter((ExtendableBuilder) this);
            int i = this.bitField0_;
            int i2 = 1;
            if ((i & 1) != 1) {
                i2 = 0;
            }
            protoBuf$ValueParameter.flags_ = this.flags_;
            if ((i & 2) == 2) {
                i2 |= 2;
            }
            protoBuf$ValueParameter.name_ = this.name_;
            if ((i & 4) == 4) {
                i2 |= 4;
            }
            protoBuf$ValueParameter.type_ = this.type_;
            if ((i & 8) == 8) {
                i2 |= 8;
            }
            protoBuf$ValueParameter.typeId_ = this.typeId_;
            if ((i & 16) == 16) {
                i2 |= 16;
            }
            protoBuf$ValueParameter.varargElementType_ = this.varargElementType_;
            if ((i & 32) == 32) {
                i2 |= 32;
            }
            protoBuf$ValueParameter.varargElementTypeId_ = this.varargElementTypeId_;
            protoBuf$ValueParameter.bitField0_ = i2;
            return protoBuf$ValueParameter;
        }

        public Builder mergeFrom(ProtoBuf$ValueParameter protoBuf$ValueParameter) {
            if (protoBuf$ValueParameter == ProtoBuf$ValueParameter.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$ValueParameter.hasFlags()) {
                setFlags(protoBuf$ValueParameter.getFlags());
            }
            if (protoBuf$ValueParameter.hasName()) {
                setName(protoBuf$ValueParameter.getName());
            }
            if (protoBuf$ValueParameter.hasType()) {
                mergeType(protoBuf$ValueParameter.getType());
            }
            if (protoBuf$ValueParameter.hasTypeId()) {
                setTypeId(protoBuf$ValueParameter.getTypeId());
            }
            if (protoBuf$ValueParameter.hasVarargElementType()) {
                mergeVarargElementType(protoBuf$ValueParameter.getVarargElementType());
            }
            if (protoBuf$ValueParameter.hasVarargElementTypeId()) {
                setVarargElementTypeId(protoBuf$ValueParameter.getVarargElementTypeId());
            }
            mergeExtensionFields(protoBuf$ValueParameter);
            setUnknownFields(getUnknownFields().concat(protoBuf$ValueParameter.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            if (!hasName()) {
                return false;
            }
            if (hasType() && !getType().isInitialized()) {
                return false;
            }
            if ((!hasVarargElementType() || getVarargElementType().isInitialized()) && extensionsAreInitialized()) {
                return true;
            }
            return false;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$ValueParameter protoBuf$ValueParameter;
            ProtoBuf$ValueParameter protoBuf$ValueParameter2 = null;
            try {
                ProtoBuf$ValueParameter protoBuf$ValueParameter3 = (ProtoBuf$ValueParameter) ProtoBuf$ValueParameter.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$ValueParameter3 != null) {
                    mergeFrom(protoBuf$ValueParameter3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$ValueParameter = (ProtoBuf$ValueParameter) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$ValueParameter2 = protoBuf$ValueParameter;
            }
            if (protoBuf$ValueParameter2 != null) {
                mergeFrom(protoBuf$ValueParameter2);
            }
            throw codedInputStream2;
        }

        public Builder setFlags(int i) {
            this.bitField0_ |= 1;
            this.flags_ = i;
            return this;
        }

        public boolean hasName() {
            return (this.bitField0_ & 2) == 2;
        }

        public Builder setName(int i) {
            this.bitField0_ |= 2;
            this.name_ = i;
            return this;
        }

        public boolean hasType() {
            return (this.bitField0_ & 4) == 4;
        }

        public ProtoBuf$Type getType() {
            return this.type_;
        }

        public Builder mergeType(ProtoBuf$Type protoBuf$Type) {
            if ((this.bitField0_ & 4) != 4 || this.type_ == ProtoBuf$Type.getDefaultInstance()) {
                this.type_ = protoBuf$Type;
            } else {
                this.type_ = ProtoBuf$Type.newBuilder(this.type_).mergeFrom(protoBuf$Type).buildPartial();
            }
            this.bitField0_ |= 4;
            return this;
        }

        public Builder setTypeId(int i) {
            this.bitField0_ |= 8;
            this.typeId_ = i;
            return this;
        }

        public boolean hasVarargElementType() {
            return (this.bitField0_ & 16) == 16;
        }

        public ProtoBuf$Type getVarargElementType() {
            return this.varargElementType_;
        }

        public Builder mergeVarargElementType(ProtoBuf$Type protoBuf$Type) {
            if ((this.bitField0_ & 16) != 16 || this.varargElementType_ == ProtoBuf$Type.getDefaultInstance()) {
                this.varargElementType_ = protoBuf$Type;
            } else {
                this.varargElementType_ = ProtoBuf$Type.newBuilder(this.varargElementType_).mergeFrom(protoBuf$Type).buildPartial();
            }
            this.bitField0_ |= 16;
            return this;
        }

        public Builder setVarargElementTypeId(int i) {
            this.bitField0_ |= 32;
            this.varargElementTypeId_ = i;
            return this;
        }
    }

    private ProtoBuf$ValueParameter(ExtendableBuilder<ProtoBuf$ValueParameter, ?> extendableBuilder) {
        super(extendableBuilder);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = extendableBuilder.getUnknownFields();
    }

    private ProtoBuf$ValueParameter(boolean z) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$ValueParameter getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$ValueParameter getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$ValueParameter(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r10, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r11) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r9.<init>();
        r0 = -1;
        r9.memoizedIsInitialized = r0;
        r9.memoizedSerializedSize = r0;
        r9.initFields();
        r0 = kotlin.reflect.jvm.internal.impl.protobuf.ByteString.newOutput();
        r1 = 1;
        r2 = kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream.newInstance(r0, r1);
        r3 = 0;
    L_0x0015:
        if (r3 != 0) goto L_0x00f4;
    L_0x0017:
        r4 = r10.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r4 == 0) goto L_0x00c4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x001d:
        r5 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r4 == r5) goto L_0x00b7;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x0021:
        r6 = 16;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r4 == r6) goto L_0x00a9;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x0025:
        r7 = 26;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r8 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r4 == r7) goto L_0x007f;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x002a:
        r7 = 34;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r4 == r7) goto L_0x0057;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x002e:
        r6 = 40;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r4 == r6) goto L_0x004b;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x0032:
        r5 = 48;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r4 == r5) goto L_0x003e;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x0036:
        r4 = r9.parseUnknownField(r10, r2, r11, r4);	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r4 != 0) goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x003c:
        goto L_0x00c4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x003e:
        r4 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r4 | 32;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r10.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.varargElementTypeId_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x004b:
        r4 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r4 | r5;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r10.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.typeId_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x0057:
        r4 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r4 & r6;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r4 != r6) goto L_0x0062;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x005c:
        r4 = r9.varargElementType_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r8 = r4.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x0062:
        r4 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r10.readMessage(r4, r11);	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.varargElementType_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r8 == 0) goto L_0x0079;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x006e:
        r4 = r9.varargElementType_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r8.mergeFrom(r4);	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r8.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.varargElementType_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x0079:
        r4 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r4 | r6;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x007f:
        r4 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r5 = 4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r4 & r5;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r4 != r5) goto L_0x008b;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x0085:
        r4 = r9.type_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r8 = r4.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x008b:
        r4 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r10.readMessage(r4, r11);	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.type_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        if (r8 == 0) goto L_0x00a2;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x0097:
        r4 = r9.type_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r8.mergeFrom(r4);	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r8.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.type_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x00a2:
        r4 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r4 | r5;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x00a9:
        r4 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r4 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r10.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.name_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
    L_0x00b7:
        r4 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r4 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r4 = r10.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        r9.flags_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00d8, IOException -> 0x00c9 }
        goto L_0x0015;
    L_0x00c4:
        r3 = 1;
        goto L_0x0015;
    L_0x00c7:
        r10 = move-exception;
        goto L_0x00de;
    L_0x00c9:
        r10 = move-exception;
        r11 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x00c7 }
        r10 = r10.getMessage();	 Catch:{ all -> 0x00c7 }
        r11.<init>(r10);	 Catch:{ all -> 0x00c7 }
        r10 = r11.setUnfinishedMessage(r9);	 Catch:{ all -> 0x00c7 }
        throw r10;	 Catch:{ all -> 0x00c7 }
    L_0x00d8:
        r10 = move-exception;	 Catch:{ all -> 0x00c7 }
        r10 = r10.setUnfinishedMessage(r9);	 Catch:{ all -> 0x00c7 }
        throw r10;	 Catch:{ all -> 0x00c7 }
    L_0x00de:
        r2.flush();	 Catch:{ IOException -> 0x00e1, all -> 0x00e8 }
    L_0x00e1:
        r11 = r0.toByteString();
        r9.unknownFields = r11;
        goto L_0x00f0;
    L_0x00e8:
        r10 = move-exception;
        r11 = r0.toByteString();
        r9.unknownFields = r11;
        throw r10;
    L_0x00f0:
        r9.makeExtensionsImmutable();
        throw r10;
    L_0x00f4:
        r2.flush();	 Catch:{ IOException -> 0x00f7, all -> 0x00fe }
    L_0x00f7:
        r10 = r0.toByteString();
        r9.unknownFields = r10;
        goto L_0x0106;
    L_0x00fe:
        r10 = move-exception;
        r11 = r0.toByteString();
        r9.unknownFields = r11;
        throw r10;
    L_0x0106:
        r9.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$ValueParameter> getParserForType() {
        return PARSER;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public int getFlags() {
        return this.flags_;
    }

    public boolean hasName() {
        return (this.bitField0_ & 2) == 2;
    }

    public int getName() {
        return this.name_;
    }

    public boolean hasType() {
        return (this.bitField0_ & 4) == 4;
    }

    public ProtoBuf$Type getType() {
        return this.type_;
    }

    public boolean hasTypeId() {
        return (this.bitField0_ & 8) == 8;
    }

    public int getTypeId() {
        return this.typeId_;
    }

    public boolean hasVarargElementType() {
        return (this.bitField0_ & 16) == 16;
    }

    public ProtoBuf$Type getVarargElementType() {
        return this.varargElementType_;
    }

    public boolean hasVarargElementTypeId() {
        return (this.bitField0_ & 32) == 32;
    }

    public int getVarargElementTypeId() {
        return this.varargElementTypeId_;
    }

    private void initFields() {
        this.flags_ = 0;
        this.name_ = 0;
        this.type_ = ProtoBuf$Type.getDefaultInstance();
        this.typeId_ = 0;
        this.varargElementType_ = ProtoBuf$Type.getDefaultInstance();
        this.varargElementTypeId_ = 0;
    }

    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == (byte) 1) {
            return true;
        }
        if (b == (byte) 0) {
            return false;
        }
        if (!hasName()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        } else if (hasType() && !getType().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        } else if (hasVarargElementType() && !getVarargElementType().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        } else if (extensionsAreInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        } else {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
    }

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        ExtensionWriter newExtensionWriter = newExtensionWriter();
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.writeInt32(1, this.flags_);
        }
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.writeInt32(2, this.name_);
        }
        if ((this.bitField0_ & 4) == 4) {
            codedOutputStream.writeMessage(3, this.type_);
        }
        if ((this.bitField0_ & 16) == 16) {
            codedOutputStream.writeMessage(4, this.varargElementType_);
        }
        if ((this.bitField0_ & 8) == 8) {
            codedOutputStream.writeInt32(5, this.typeId_);
        }
        if ((this.bitField0_ & 32) == 32) {
            codedOutputStream.writeInt32(6, this.varargElementTypeId_);
        }
        newExtensionWriter.writeUntil(200, codedOutputStream);
        codedOutputStream.writeRawBytes(this.unknownFields);
    }

    public int getSerializedSize() {
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        i = 0;
        if ((this.bitField0_ & 1) == 1) {
            i = 0 + CodedOutputStream.computeInt32Size(1, this.flags_);
        }
        if ((this.bitField0_ & 2) == 2) {
            i += CodedOutputStream.computeInt32Size(2, this.name_);
        }
        if ((this.bitField0_ & 4) == 4) {
            i += CodedOutputStream.computeMessageSize(3, this.type_);
        }
        if ((this.bitField0_ & 16) == 16) {
            i += CodedOutputStream.computeMessageSize(4, this.varargElementType_);
        }
        if ((this.bitField0_ & 8) == 8) {
            i += CodedOutputStream.computeInt32Size(5, this.typeId_);
        }
        if ((this.bitField0_ & 32) == 32) {
            i += CodedOutputStream.computeInt32Size(6, this.varargElementTypeId_);
        }
        i = (i + extensionsSerializedSize()) + this.unknownFields.size();
        this.memoizedSerializedSize = i;
        return i;
    }

    public static Builder newBuilder() {
        return Builder.create();
    }

    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Builder newBuilder(ProtoBuf$ValueParameter protoBuf$ValueParameter) {
        return newBuilder().mergeFrom(protoBuf$ValueParameter);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
