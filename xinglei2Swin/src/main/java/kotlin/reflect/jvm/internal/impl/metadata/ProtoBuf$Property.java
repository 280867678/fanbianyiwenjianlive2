package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PropertyOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

public final class ProtoBuf$Property extends ExtendableMessage<ProtoBuf$Property> implements PropertyOrBuilder {
    public static Parser<ProtoBuf$Property> PARSER = new ProtoBuf$Property$1();
    private static final ProtoBuf$Property defaultInstance = new ProtoBuf$Property(true);
    private int bitField0_;
    private int flags_;
    private int getterFlags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private int oldFlags_;
    private int receiverTypeId_;
    private ProtoBuf$Type receiverType_;
    private int returnTypeId_;
    private ProtoBuf$Type returnType_;
    private int setterFlags_;
    private ProtoBuf$ValueParameter setterValueParameter_;
    private List<ProtoBuf$TypeParameter> typeParameter_;
    private final ByteString unknownFields;
    private List<Integer> versionRequirement_;

    public static final class Builder extends ExtendableBuilder<ProtoBuf$Property, Builder> implements PropertyOrBuilder {
        private int bitField0_;
        private int flags_ = 518;
        private int getterFlags_;
        private int name_;
        private int oldFlags_ = 2054;
        private int receiverTypeId_;
        private ProtoBuf$Type receiverType_ = ProtoBuf$Type.getDefaultInstance();
        private int returnTypeId_;
        private ProtoBuf$Type returnType_ = ProtoBuf$Type.getDefaultInstance();
        private int setterFlags_;
        private ProtoBuf$ValueParameter setterValueParameter_ = ProtoBuf$ValueParameter.getDefaultInstance();
        private List<ProtoBuf$TypeParameter> typeParameter_ = Collections.emptyList();
        private List<Integer> versionRequirement_ = Collections.emptyList();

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

        public ProtoBuf$Property getDefaultInstanceForType() {
            return ProtoBuf$Property.getDefaultInstance();
        }

        public ProtoBuf$Property build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$Property buildPartial() {
            ProtoBuf$Property protoBuf$Property = new ProtoBuf$Property((ExtendableBuilder) this);
            int i = this.bitField0_;
            int i2 = 1;
            if ((i & 1) != 1) {
                i2 = 0;
            }
            protoBuf$Property.flags_ = this.flags_;
            if ((i & 2) == 2) {
                i2 |= 2;
            }
            protoBuf$Property.oldFlags_ = this.oldFlags_;
            if ((i & 4) == 4) {
                i2 |= 4;
            }
            protoBuf$Property.name_ = this.name_;
            if ((i & 8) == 8) {
                i2 |= 8;
            }
            protoBuf$Property.returnType_ = this.returnType_;
            if ((i & 16) == 16) {
                i2 |= 16;
            }
            protoBuf$Property.returnTypeId_ = this.returnTypeId_;
            if ((this.bitField0_ & 32) == 32) {
                this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                this.bitField0_ &= -33;
            }
            protoBuf$Property.typeParameter_ = this.typeParameter_;
            if ((i & 64) == 64) {
                i2 |= 32;
            }
            protoBuf$Property.receiverType_ = this.receiverType_;
            if ((i & 128) == 128) {
                i2 |= 64;
            }
            protoBuf$Property.receiverTypeId_ = this.receiverTypeId_;
            if ((i & 256) == 256) {
                i2 |= 128;
            }
            protoBuf$Property.setterValueParameter_ = this.setterValueParameter_;
            if ((i & 512) == 512) {
                i2 |= 256;
            }
            protoBuf$Property.getterFlags_ = this.getterFlags_;
            if ((i & 1024) == 1024) {
                i2 |= 512;
            }
            protoBuf$Property.setterFlags_ = this.setterFlags_;
            if ((this.bitField0_ & 2048) == 2048) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                this.bitField0_ &= -2049;
            }
            protoBuf$Property.versionRequirement_ = this.versionRequirement_;
            protoBuf$Property.bitField0_ = i2;
            return protoBuf$Property;
        }

        public Builder mergeFrom(ProtoBuf$Property protoBuf$Property) {
            if (protoBuf$Property == ProtoBuf$Property.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$Property.hasFlags()) {
                setFlags(protoBuf$Property.getFlags());
            }
            if (protoBuf$Property.hasOldFlags()) {
                setOldFlags(protoBuf$Property.getOldFlags());
            }
            if (protoBuf$Property.hasName()) {
                setName(protoBuf$Property.getName());
            }
            if (protoBuf$Property.hasReturnType()) {
                mergeReturnType(protoBuf$Property.getReturnType());
            }
            if (protoBuf$Property.hasReturnTypeId()) {
                setReturnTypeId(protoBuf$Property.getReturnTypeId());
            }
            if (!protoBuf$Property.typeParameter_.isEmpty()) {
                if (this.typeParameter_.isEmpty()) {
                    this.typeParameter_ = protoBuf$Property.typeParameter_;
                    this.bitField0_ &= -33;
                } else {
                    ensureTypeParameterIsMutable();
                    this.typeParameter_.addAll(protoBuf$Property.typeParameter_);
                }
            }
            if (protoBuf$Property.hasReceiverType()) {
                mergeReceiverType(protoBuf$Property.getReceiverType());
            }
            if (protoBuf$Property.hasReceiverTypeId()) {
                setReceiverTypeId(protoBuf$Property.getReceiverTypeId());
            }
            if (protoBuf$Property.hasSetterValueParameter()) {
                mergeSetterValueParameter(protoBuf$Property.getSetterValueParameter());
            }
            if (protoBuf$Property.hasGetterFlags()) {
                setGetterFlags(protoBuf$Property.getGetterFlags());
            }
            if (protoBuf$Property.hasSetterFlags()) {
                setSetterFlags(protoBuf$Property.getSetterFlags());
            }
            if (!protoBuf$Property.versionRequirement_.isEmpty()) {
                if (this.versionRequirement_.isEmpty()) {
                    this.versionRequirement_ = protoBuf$Property.versionRequirement_;
                    this.bitField0_ &= -2049;
                } else {
                    ensureVersionRequirementIsMutable();
                    this.versionRequirement_.addAll(protoBuf$Property.versionRequirement_);
                }
            }
            mergeExtensionFields(protoBuf$Property);
            setUnknownFields(getUnknownFields().concat(protoBuf$Property.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            if (!hasName()) {
                return false;
            }
            if (hasReturnType() && !getReturnType().isInitialized()) {
                return false;
            }
            for (int i = 0; i < getTypeParameterCount(); i++) {
                if (!getTypeParameter(i).isInitialized()) {
                    return false;
                }
            }
            if (hasReceiverType() && !getReceiverType().isInitialized()) {
                return false;
            }
            if ((!hasSetterValueParameter() || getSetterValueParameter().isInitialized()) && extensionsAreInitialized()) {
                return true;
            }
            return false;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$Property protoBuf$Property;
            ProtoBuf$Property protoBuf$Property2 = null;
            try {
                ProtoBuf$Property protoBuf$Property3 = (ProtoBuf$Property) ProtoBuf$Property.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$Property3 != null) {
                    mergeFrom(protoBuf$Property3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$Property = (ProtoBuf$Property) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$Property2 = protoBuf$Property;
            }
            if (protoBuf$Property2 != null) {
                mergeFrom(protoBuf$Property2);
            }
            throw codedInputStream2;
        }

        public Builder setFlags(int i) {
            this.bitField0_ |= 1;
            this.flags_ = i;
            return this;
        }

        public Builder setOldFlags(int i) {
            this.bitField0_ |= 2;
            this.oldFlags_ = i;
            return this;
        }

        public boolean hasName() {
            return (this.bitField0_ & 4) == 4;
        }

        public Builder setName(int i) {
            this.bitField0_ |= 4;
            this.name_ = i;
            return this;
        }

        public boolean hasReturnType() {
            return (this.bitField0_ & 8) == 8;
        }

        public ProtoBuf$Type getReturnType() {
            return this.returnType_;
        }

        public Builder mergeReturnType(ProtoBuf$Type protoBuf$Type) {
            if ((this.bitField0_ & 8) != 8 || this.returnType_ == ProtoBuf$Type.getDefaultInstance()) {
                this.returnType_ = protoBuf$Type;
            } else {
                this.returnType_ = ProtoBuf$Type.newBuilder(this.returnType_).mergeFrom(protoBuf$Type).buildPartial();
            }
            this.bitField0_ |= 8;
            return this;
        }

        public Builder setReturnTypeId(int i) {
            this.bitField0_ |= 16;
            this.returnTypeId_ = i;
            return this;
        }

        private void ensureTypeParameterIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
                this.typeParameter_ = new ArrayList(this.typeParameter_);
                this.bitField0_ |= 32;
            }
        }

        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }

        public ProtoBuf$TypeParameter getTypeParameter(int i) {
            return (ProtoBuf$TypeParameter) this.typeParameter_.get(i);
        }

        public boolean hasReceiverType() {
            return (this.bitField0_ & 64) == 64;
        }

        public ProtoBuf$Type getReceiverType() {
            return this.receiverType_;
        }

        public Builder mergeReceiverType(ProtoBuf$Type protoBuf$Type) {
            if ((this.bitField0_ & 64) != 64 || this.receiverType_ == ProtoBuf$Type.getDefaultInstance()) {
                this.receiverType_ = protoBuf$Type;
            } else {
                this.receiverType_ = ProtoBuf$Type.newBuilder(this.receiverType_).mergeFrom(protoBuf$Type).buildPartial();
            }
            this.bitField0_ |= 64;
            return this;
        }

        public Builder setReceiverTypeId(int i) {
            this.bitField0_ |= 128;
            this.receiverTypeId_ = i;
            return this;
        }

        public boolean hasSetterValueParameter() {
            return (this.bitField0_ & 256) == 256;
        }

        public ProtoBuf$ValueParameter getSetterValueParameter() {
            return this.setterValueParameter_;
        }

        public Builder mergeSetterValueParameter(ProtoBuf$ValueParameter protoBuf$ValueParameter) {
            if ((this.bitField0_ & 256) != 256 || this.setterValueParameter_ == ProtoBuf$ValueParameter.getDefaultInstance()) {
                this.setterValueParameter_ = protoBuf$ValueParameter;
            } else {
                this.setterValueParameter_ = ProtoBuf$ValueParameter.newBuilder(this.setterValueParameter_).mergeFrom(protoBuf$ValueParameter).buildPartial();
            }
            this.bitField0_ |= 256;
            return this;
        }

        public Builder setGetterFlags(int i) {
            this.bitField0_ |= 512;
            this.getterFlags_ = i;
            return this;
        }

        public Builder setSetterFlags(int i) {
            this.bitField0_ |= 1024;
            this.setterFlags_ = i;
            return this;
        }

        private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 2048) != 2048) {
                this.versionRequirement_ = new ArrayList(this.versionRequirement_);
                this.bitField0_ |= 2048;
            }
        }
    }

    private ProtoBuf$Property(ExtendableBuilder<ProtoBuf$Property, ?> extendableBuilder) {
        super(extendableBuilder);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = extendableBuilder.getUnknownFields();
    }

    private ProtoBuf$Property(boolean z) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$Property getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$Property getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$Property(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r11, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r12) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r10.<init>();
        r0 = -1;
        r10.memoizedIsInitialized = r0;
        r10.memoizedSerializedSize = r0;
        r10.initFields();
        r0 = kotlin.reflect.jvm.internal.impl.protobuf.ByteString.newOutput();
        r1 = 1;
        r2 = kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream.newInstance(r0, r1);
        r3 = 0;
        r4 = 0;
    L_0x0016:
        r5 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;
        r6 = 32;
        if (r3 != 0) goto L_0x01bb;
    L_0x001c:
        r7 = r11.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        switch(r7) {
            case 0: goto L_0x0170;
            case 8: goto L_0x0162;
            case 16: goto L_0x0154;
            case 26: goto L_0x0129;
            case 34: goto L_0x010f;
            case 42: goto L_0x00e6;
            case 50: goto L_0x00bb;
            case 56: goto L_0x00ad;
            case 64: goto L_0x009f;
            case 72: goto L_0x0091;
            case 80: goto L_0x0084;
            case 88: goto L_0x0078;
            case 248: goto L_0x005d;
            case 250: goto L_0x002a;
            default: goto L_0x0024;
        };	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0024:
        r5 = r10.parseUnknownField(r11, r2, r12, r7);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0173;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x002a:
        r7 = r11.readRawVarint32();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r11.pushLimit(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8 = r4 & 2048;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        if (r8 == r5) goto L_0x0045;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0036:
        r8 = r11.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        if (r8 <= 0) goto L_0x0045;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x003c:
        r8 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.versionRequirement_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r4 = r4 | 2048;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0045:
        r8 = r11.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        if (r8 <= 0) goto L_0x0059;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x004b:
        r8 = r10.versionRequirement_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r9 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r9 = java.lang.Integer.valueOf(r9);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8.add(r9);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0045;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0059:
        r11.popLimit(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x005d:
        r7 = r4 & 2048;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        if (r7 == r5) goto L_0x006a;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0061:
        r7 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.versionRequirement_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r4 = r4 | 2048;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x006a:
        r7 = r10.versionRequirement_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8 = java.lang.Integer.valueOf(r8);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7.add(r8);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0078:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.flags_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0084:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 | 64;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.receiverTypeId_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0091:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 | 16;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.returnTypeId_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x009f:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 | 512;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.setterFlags_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x00ad:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 | 256;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.getterFlags_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x00bb:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r9 = 128; // 0x80 float:1.794E-43 double:6.32E-322;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 & r9;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        if (r7 != r9) goto L_0x00c8;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x00c2:
        r7 = r10.setterValueParameter_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8 = r7.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x00c8:
        r7 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r11.readMessage(r7, r12);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter) r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.setterValueParameter_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        if (r8 == 0) goto L_0x00df;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x00d4:
        r7 = r10.setterValueParameter_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8.mergeFrom(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r8.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.setterValueParameter_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x00df:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 | r9;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x00e6:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 & r6;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        if (r7 != r6) goto L_0x00f1;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x00eb:
        r7 = r10.receiverType_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8 = r7.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x00f1:
        r7 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r11.readMessage(r7, r12);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.receiverType_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        if (r8 == 0) goto L_0x0108;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x00fd:
        r7 = r10.receiverType_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8.mergeFrom(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r8.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.receiverType_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0108:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 | r6;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x010f:
        r7 = r4 & 32;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        if (r7 == r6) goto L_0x011c;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0113:
        r7 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.typeParameter_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r4 = r4 | 32;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x011c:
        r7 = r10.typeParameter_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8 = r11.readMessage(r8, r12);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7.add(r8);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0129:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r9 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 & r9;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        if (r7 != r9) goto L_0x0136;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0130:
        r7 = r10.returnType_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8 = r7.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0136:
        r7 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r11.readMessage(r7, r12);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.returnType_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        if (r8 == 0) goto L_0x014d;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0142:
        r7 = r10.returnType_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r8.mergeFrom(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r8.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.returnType_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x014d:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 | r9;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0154:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.name_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
    L_0x0162:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r7 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r7 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        r10.oldFlags_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0187, IOException -> 0x0178 }
        goto L_0x0016;
    L_0x0170:
        r3 = 1;
        goto L_0x0016;
    L_0x0173:
        if (r5 != 0) goto L_0x0016;
    L_0x0175:
        goto L_0x0170;
    L_0x0176:
        r11 = move-exception;
        goto L_0x018d;
    L_0x0178:
        r11 = move-exception;
        r12 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x0176 }
        r11 = r11.getMessage();	 Catch:{ all -> 0x0176 }
        r12.<init>(r11);	 Catch:{ all -> 0x0176 }
        r11 = r12.setUnfinishedMessage(r10);	 Catch:{ all -> 0x0176 }
        throw r11;	 Catch:{ all -> 0x0176 }
    L_0x0187:
        r11 = move-exception;	 Catch:{ all -> 0x0176 }
        r11 = r11.setUnfinishedMessage(r10);	 Catch:{ all -> 0x0176 }
        throw r11;	 Catch:{ all -> 0x0176 }
    L_0x018d:
        r12 = r4 & 32;
        if (r12 != r6) goto L_0x0199;
    L_0x0191:
        r12 = r10.typeParameter_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r10.typeParameter_ = r12;
    L_0x0199:
        r12 = r4 & 2048;
        if (r12 != r5) goto L_0x01a5;
    L_0x019d:
        r12 = r10.versionRequirement_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r10.versionRequirement_ = r12;
    L_0x01a5:
        r2.flush();	 Catch:{ IOException -> 0x01a8, all -> 0x01af }
    L_0x01a8:
        r12 = r0.toByteString();
        r10.unknownFields = r12;
        goto L_0x01b7;
    L_0x01af:
        r11 = move-exception;
        r12 = r0.toByteString();
        r10.unknownFields = r12;
        throw r11;
    L_0x01b7:
        r10.makeExtensionsImmutable();
        throw r11;
    L_0x01bb:
        r11 = r4 & 32;
        if (r11 != r6) goto L_0x01c7;
    L_0x01bf:
        r11 = r10.typeParameter_;
        r11 = java.util.Collections.unmodifiableList(r11);
        r10.typeParameter_ = r11;
    L_0x01c7:
        r11 = r4 & 2048;
        if (r11 != r5) goto L_0x01d3;
    L_0x01cb:
        r11 = r10.versionRequirement_;
        r11 = java.util.Collections.unmodifiableList(r11);
        r10.versionRequirement_ = r11;
    L_0x01d3:
        r2.flush();	 Catch:{ IOException -> 0x01d6, all -> 0x01dd }
    L_0x01d6:
        r11 = r0.toByteString();
        r10.unknownFields = r11;
        goto L_0x01e5;
    L_0x01dd:
        r11 = move-exception;
        r12 = r0.toByteString();
        r10.unknownFields = r12;
        throw r11;
    L_0x01e5:
        r10.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$Property> getParserForType() {
        return PARSER;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public int getFlags() {
        return this.flags_;
    }

    public boolean hasOldFlags() {
        return (this.bitField0_ & 2) == 2;
    }

    public int getOldFlags() {
        return this.oldFlags_;
    }

    public boolean hasName() {
        return (this.bitField0_ & 4) == 4;
    }

    public int getName() {
        return this.name_;
    }

    public boolean hasReturnType() {
        return (this.bitField0_ & 8) == 8;
    }

    public ProtoBuf$Type getReturnType() {
        return this.returnType_;
    }

    public boolean hasReturnTypeId() {
        return (this.bitField0_ & 16) == 16;
    }

    public int getReturnTypeId() {
        return this.returnTypeId_;
    }

    public List<ProtoBuf$TypeParameter> getTypeParameterList() {
        return this.typeParameter_;
    }

    public int getTypeParameterCount() {
        return this.typeParameter_.size();
    }

    public ProtoBuf$TypeParameter getTypeParameter(int i) {
        return (ProtoBuf$TypeParameter) this.typeParameter_.get(i);
    }

    public boolean hasReceiverType() {
        return (this.bitField0_ & 32) == 32;
    }

    public ProtoBuf$Type getReceiverType() {
        return this.receiverType_;
    }

    public boolean hasReceiverTypeId() {
        return (this.bitField0_ & 64) == 64;
    }

    public int getReceiverTypeId() {
        return this.receiverTypeId_;
    }

    public boolean hasSetterValueParameter() {
        return (this.bitField0_ & 128) == 128;
    }

    public ProtoBuf$ValueParameter getSetterValueParameter() {
        return this.setterValueParameter_;
    }

    public boolean hasGetterFlags() {
        return (this.bitField0_ & 256) == 256;
    }

    public int getGetterFlags() {
        return this.getterFlags_;
    }

    public boolean hasSetterFlags() {
        return (this.bitField0_ & 512) == 512;
    }

    public int getSetterFlags() {
        return this.setterFlags_;
    }

    public List<Integer> getVersionRequirementList() {
        return this.versionRequirement_;
    }

    private void initFields() {
        this.flags_ = 518;
        this.oldFlags_ = 2054;
        this.name_ = 0;
        this.returnType_ = ProtoBuf$Type.getDefaultInstance();
        this.returnTypeId_ = 0;
        this.typeParameter_ = Collections.emptyList();
        this.receiverType_ = ProtoBuf$Type.getDefaultInstance();
        this.receiverTypeId_ = 0;
        this.setterValueParameter_ = ProtoBuf$ValueParameter.getDefaultInstance();
        this.getterFlags_ = 0;
        this.setterFlags_ = 0;
        this.versionRequirement_ = Collections.emptyList();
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
        } else if (!hasReturnType() || getReturnType().isInitialized()) {
            int i = 0;
            while (i < getTypeParameterCount()) {
                if (getTypeParameter(i).isInitialized()) {
                    i++;
                } else {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (hasReceiverType() && !getReceiverType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            } else if (hasSetterValueParameter() && !getSetterValueParameter().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            } else if (extensionsAreInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            } else {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        } else {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
    }

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        ExtensionWriter newExtensionWriter = newExtensionWriter();
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.writeInt32(1, this.oldFlags_);
        }
        if ((this.bitField0_ & 4) == 4) {
            codedOutputStream.writeInt32(2, this.name_);
        }
        if ((this.bitField0_ & 8) == 8) {
            codedOutputStream.writeMessage(3, this.returnType_);
        }
        int i = 0;
        for (int i2 = 0; i2 < this.typeParameter_.size(); i2++) {
            codedOutputStream.writeMessage(4, (MessageLite) this.typeParameter_.get(i2));
        }
        if ((this.bitField0_ & 32) == 32) {
            codedOutputStream.writeMessage(5, this.receiverType_);
        }
        if ((this.bitField0_ & 128) == 128) {
            codedOutputStream.writeMessage(6, this.setterValueParameter_);
        }
        if ((this.bitField0_ & 256) == 256) {
            codedOutputStream.writeInt32(7, this.getterFlags_);
        }
        if ((this.bitField0_ & 512) == 512) {
            codedOutputStream.writeInt32(8, this.setterFlags_);
        }
        if ((this.bitField0_ & 16) == 16) {
            codedOutputStream.writeInt32(9, this.returnTypeId_);
        }
        if ((this.bitField0_ & 64) == 64) {
            codedOutputStream.writeInt32(10, this.receiverTypeId_);
        }
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.writeInt32(11, this.flags_);
        }
        while (i < this.versionRequirement_.size()) {
            codedOutputStream.writeInt32(31, ((Integer) this.versionRequirement_.get(i)).intValue());
            i++;
        }
        newExtensionWriter.writeUntil(19000, codedOutputStream);
        codedOutputStream.writeRawBytes(this.unknownFields);
    }

    public int getSerializedSize() {
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        i = (this.bitField0_ & 2) == 2 ? CodedOutputStream.computeInt32Size(1, this.oldFlags_) + 0 : 0;
        if ((this.bitField0_ & 4) == 4) {
            i += CodedOutputStream.computeInt32Size(2, this.name_);
        }
        if ((this.bitField0_ & 8) == 8) {
            i += CodedOutputStream.computeMessageSize(3, this.returnType_);
        }
        int i3 = i;
        for (i = 0; i < this.typeParameter_.size(); i++) {
            i3 += CodedOutputStream.computeMessageSize(4, (MessageLite) this.typeParameter_.get(i));
        }
        if ((this.bitField0_ & 32) == 32) {
            i3 += CodedOutputStream.computeMessageSize(5, this.receiverType_);
        }
        if ((this.bitField0_ & 128) == 128) {
            i3 += CodedOutputStream.computeMessageSize(6, this.setterValueParameter_);
        }
        if ((this.bitField0_ & 256) == 256) {
            i3 += CodedOutputStream.computeInt32Size(7, this.getterFlags_);
        }
        if ((this.bitField0_ & 512) == 512) {
            i3 += CodedOutputStream.computeInt32Size(8, this.setterFlags_);
        }
        if ((this.bitField0_ & 16) == 16) {
            i3 += CodedOutputStream.computeInt32Size(9, this.returnTypeId_);
        }
        if ((this.bitField0_ & 64) == 64) {
            i3 += CodedOutputStream.computeInt32Size(10, this.receiverTypeId_);
        }
        if ((this.bitField0_ & 1) == 1) {
            i3 += CodedOutputStream.computeInt32Size(11, this.flags_);
        }
        i = 0;
        while (i2 < this.versionRequirement_.size()) {
            i += CodedOutputStream.computeInt32SizeNoTag(((Integer) this.versionRequirement_.get(i2)).intValue());
            i2++;
        }
        i3 = (((i3 + i) + (getVersionRequirementList().size() * 2)) + extensionsSerializedSize()) + this.unknownFields.size();
        this.memoizedSerializedSize = i3;
        return i3;
    }

    public static Builder newBuilder() {
        return Builder.create();
    }

    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Builder newBuilder(ProtoBuf$Property protoBuf$Property) {
        return newBuilder().mergeFrom(protoBuf$Property);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
