package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.FunctionOrBuilder;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

public final class ProtoBuf$Function extends ExtendableMessage<ProtoBuf$Function> implements FunctionOrBuilder {
    public static Parser<ProtoBuf$Function> PARSER = new ProtoBuf$Function$1();
    private static final ProtoBuf$Function defaultInstance = new ProtoBuf$Function(true);
    private int bitField0_;
    private Contract contract_;
    private int flags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private int oldFlags_;
    private int receiverTypeId_;
    private ProtoBuf$Type receiverType_;
    private int returnTypeId_;
    private ProtoBuf$Type returnType_;
    private List<ProtoBuf$TypeParameter> typeParameter_;
    private TypeTable typeTable_;
    private final ByteString unknownFields;
    private List<ProtoBuf$ValueParameter> valueParameter_;
    private List<Integer> versionRequirement_;

    public static final class Builder extends ExtendableBuilder<ProtoBuf$Function, Builder> implements FunctionOrBuilder {
        private int bitField0_;
        private Contract contract_ = Contract.getDefaultInstance();
        private int flags_ = 6;
        private int name_;
        private int oldFlags_ = 6;
        private int receiverTypeId_;
        private ProtoBuf$Type receiverType_ = ProtoBuf$Type.getDefaultInstance();
        private int returnTypeId_;
        private ProtoBuf$Type returnType_ = ProtoBuf$Type.getDefaultInstance();
        private List<ProtoBuf$TypeParameter> typeParameter_ = Collections.emptyList();
        private TypeTable typeTable_ = TypeTable.getDefaultInstance();
        private List<ProtoBuf$ValueParameter> valueParameter_ = Collections.emptyList();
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

        public ProtoBuf$Function getDefaultInstanceForType() {
            return ProtoBuf$Function.getDefaultInstance();
        }

        public ProtoBuf$Function build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$Function buildPartial() {
            ProtoBuf$Function protoBuf$Function = new ProtoBuf$Function((ExtendableBuilder) this);
            int i = this.bitField0_;
            int i2 = 1;
            if ((i & 1) != 1) {
                i2 = 0;
            }
            protoBuf$Function.flags_ = this.flags_;
            if ((i & 2) == 2) {
                i2 |= 2;
            }
            protoBuf$Function.oldFlags_ = this.oldFlags_;
            if ((i & 4) == 4) {
                i2 |= 4;
            }
            protoBuf$Function.name_ = this.name_;
            if ((i & 8) == 8) {
                i2 |= 8;
            }
            protoBuf$Function.returnType_ = this.returnType_;
            if ((i & 16) == 16) {
                i2 |= 16;
            }
            protoBuf$Function.returnTypeId_ = this.returnTypeId_;
            if ((this.bitField0_ & 32) == 32) {
                this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                this.bitField0_ &= -33;
            }
            protoBuf$Function.typeParameter_ = this.typeParameter_;
            if ((i & 64) == 64) {
                i2 |= 32;
            }
            protoBuf$Function.receiverType_ = this.receiverType_;
            if ((i & 128) == 128) {
                i2 |= 64;
            }
            protoBuf$Function.receiverTypeId_ = this.receiverTypeId_;
            if ((this.bitField0_ & 256) == 256) {
                this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
                this.bitField0_ &= -257;
            }
            protoBuf$Function.valueParameter_ = this.valueParameter_;
            if ((i & 512) == 512) {
                i2 |= 128;
            }
            protoBuf$Function.typeTable_ = this.typeTable_;
            if ((this.bitField0_ & 1024) == 1024) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                this.bitField0_ &= -1025;
            }
            protoBuf$Function.versionRequirement_ = this.versionRequirement_;
            if ((i & 2048) == 2048) {
                i2 |= 256;
            }
            protoBuf$Function.contract_ = this.contract_;
            protoBuf$Function.bitField0_ = i2;
            return protoBuf$Function;
        }

        public Builder mergeFrom(ProtoBuf$Function protoBuf$Function) {
            if (protoBuf$Function == ProtoBuf$Function.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$Function.hasFlags()) {
                setFlags(protoBuf$Function.getFlags());
            }
            if (protoBuf$Function.hasOldFlags()) {
                setOldFlags(protoBuf$Function.getOldFlags());
            }
            if (protoBuf$Function.hasName()) {
                setName(protoBuf$Function.getName());
            }
            if (protoBuf$Function.hasReturnType()) {
                mergeReturnType(protoBuf$Function.getReturnType());
            }
            if (protoBuf$Function.hasReturnTypeId()) {
                setReturnTypeId(protoBuf$Function.getReturnTypeId());
            }
            if (!protoBuf$Function.typeParameter_.isEmpty()) {
                if (this.typeParameter_.isEmpty()) {
                    this.typeParameter_ = protoBuf$Function.typeParameter_;
                    this.bitField0_ &= -33;
                } else {
                    ensureTypeParameterIsMutable();
                    this.typeParameter_.addAll(protoBuf$Function.typeParameter_);
                }
            }
            if (protoBuf$Function.hasReceiverType()) {
                mergeReceiverType(protoBuf$Function.getReceiverType());
            }
            if (protoBuf$Function.hasReceiverTypeId()) {
                setReceiverTypeId(protoBuf$Function.getReceiverTypeId());
            }
            if (!protoBuf$Function.valueParameter_.isEmpty()) {
                if (this.valueParameter_.isEmpty()) {
                    this.valueParameter_ = protoBuf$Function.valueParameter_;
                    this.bitField0_ &= -257;
                } else {
                    ensureValueParameterIsMutable();
                    this.valueParameter_.addAll(protoBuf$Function.valueParameter_);
                }
            }
            if (protoBuf$Function.hasTypeTable()) {
                mergeTypeTable(protoBuf$Function.getTypeTable());
            }
            if (!protoBuf$Function.versionRequirement_.isEmpty()) {
                if (this.versionRequirement_.isEmpty()) {
                    this.versionRequirement_ = protoBuf$Function.versionRequirement_;
                    this.bitField0_ &= -1025;
                } else {
                    ensureVersionRequirementIsMutable();
                    this.versionRequirement_.addAll(protoBuf$Function.versionRequirement_);
                }
            }
            if (protoBuf$Function.hasContract()) {
                mergeContract(protoBuf$Function.getContract());
            }
            mergeExtensionFields(protoBuf$Function);
            setUnknownFields(getUnknownFields().concat(protoBuf$Function.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            if (!hasName()) {
                return false;
            }
            if (hasReturnType() && !getReturnType().isInitialized()) {
                return false;
            }
            int i;
            for (i = 0; i < getTypeParameterCount(); i++) {
                if (!getTypeParameter(i).isInitialized()) {
                    return false;
                }
            }
            if (hasReceiverType() && !getReceiverType().isInitialized()) {
                return false;
            }
            for (i = 0; i < getValueParameterCount(); i++) {
                if (!getValueParameter(i).isInitialized()) {
                    return false;
                }
            }
            if (hasTypeTable() && !getTypeTable().isInitialized()) {
                return false;
            }
            if ((!hasContract() || getContract().isInitialized()) && extensionsAreInitialized()) {
                return true;
            }
            return false;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$Function protoBuf$Function;
            ProtoBuf$Function protoBuf$Function2 = null;
            try {
                ProtoBuf$Function protoBuf$Function3 = (ProtoBuf$Function) ProtoBuf$Function.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$Function3 != null) {
                    mergeFrom(protoBuf$Function3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$Function = (ProtoBuf$Function) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$Function2 = protoBuf$Function;
            }
            if (protoBuf$Function2 != null) {
                mergeFrom(protoBuf$Function2);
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

        private void ensureValueParameterIsMutable() {
            if ((this.bitField0_ & 256) != 256) {
                this.valueParameter_ = new ArrayList(this.valueParameter_);
                this.bitField0_ |= 256;
            }
        }

        public int getValueParameterCount() {
            return this.valueParameter_.size();
        }

        public ProtoBuf$ValueParameter getValueParameter(int i) {
            return (ProtoBuf$ValueParameter) this.valueParameter_.get(i);
        }

        public boolean hasTypeTable() {
            return (this.bitField0_ & 512) == 512;
        }

        public TypeTable getTypeTable() {
            return this.typeTable_;
        }

        public Builder mergeTypeTable(TypeTable typeTable) {
            if ((this.bitField0_ & 512) != 512 || this.typeTable_ == TypeTable.getDefaultInstance()) {
                this.typeTable_ = typeTable;
            } else {
                this.typeTable_ = TypeTable.newBuilder(this.typeTable_).mergeFrom(typeTable).buildPartial();
            }
            this.bitField0_ |= 512;
            return this;
        }

        private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 1024) != 1024) {
                this.versionRequirement_ = new ArrayList(this.versionRequirement_);
                this.bitField0_ |= 1024;
            }
        }

        public boolean hasContract() {
            return (this.bitField0_ & 2048) == 2048;
        }

        public Contract getContract() {
            return this.contract_;
        }

        public Builder mergeContract(Contract contract) {
            if ((this.bitField0_ & 2048) != 2048 || this.contract_ == Contract.getDefaultInstance()) {
                this.contract_ = contract;
            } else {
                this.contract_ = Contract.newBuilder(this.contract_).mergeFrom(contract).buildPartial();
            }
            this.bitField0_ |= 2048;
            return this;
        }
    }

    private ProtoBuf$Function(ExtendableBuilder<ProtoBuf$Function, ?> extendableBuilder) {
        super(extendableBuilder);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = extendableBuilder.getUnknownFields();
    }

    private ProtoBuf$Function(boolean z) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$Function getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$Function getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$Function(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r12, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r13) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        r11.<init>();
        r0 = -1;
        r11.memoizedIsInitialized = r0;
        r11.memoizedSerializedSize = r0;
        r11.initFields();
        r0 = kotlin.reflect.jvm.internal.impl.protobuf.ByteString.newOutput();
        r1 = 1;
        r2 = kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream.newInstance(r0, r1);
        r3 = 0;
        r4 = 0;
    L_0x0016:
        r5 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;
        r6 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        r7 = 32;
        if (r3 != 0) goto L_0x01f2;
    L_0x001e:
        r8 = r12.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        switch(r8) {
            case 0: goto L_0x019b;
            case 8: goto L_0x018d;
            case 16: goto L_0x017f;
            case 26: goto L_0x0154;
            case 34: goto L_0x013a;
            case 42: goto L_0x0111;
            case 50: goto L_0x00f7;
            case 56: goto L_0x00e9;
            case 64: goto L_0x00db;
            case 72: goto L_0x00ce;
            case 242: goto L_0x00a3;
            case 248: goto L_0x0087;
            case 250: goto L_0x0054;
            case 258: goto L_0x002c;
            default: goto L_0x0026;
        };	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0026:
        r5 = r11.parseUnknownField(r12, r2, r13, r8);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x019e;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x002c:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 & r6;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r8 != r6) goto L_0x0037;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0031:
        r8 = r11.contract_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = r8.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0037:
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r12.readMessage(r8, r13);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract) r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.contract_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r9 == 0) goto L_0x004e;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0043:
        r8 = r11.contract_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9.mergeFrom(r8);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r9.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.contract_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x004e:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 | r6;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0054:
        r8 = r12.readRawVarint32();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r12.pushLimit(r8);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = r4 & 1024;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r9 == r5) goto L_0x006f;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0060:
        r9 = r12.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r9 <= 0) goto L_0x006f;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0066:
        r9 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.versionRequirement_ = r9;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r4 = r4 | 1024;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x006f:
        r9 = r12.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r9 <= 0) goto L_0x0083;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0075:
        r9 = r11.versionRequirement_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r10 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r10 = java.lang.Integer.valueOf(r10);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9.add(r10);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x006f;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0083:
        r12.popLimit(r8);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0087:
        r8 = r4 & 1024;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r8 == r5) goto L_0x0094;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x008b:
        r8 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.versionRequirement_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r4 = r4 | 1024;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0094:
        r8 = r11.versionRequirement_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = java.lang.Integer.valueOf(r9);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8.add(r9);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x00a3:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r10 = 128; // 0x80 float:1.794E-43 double:6.32E-322;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 & r10;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r8 != r10) goto L_0x00b0;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x00aa:
        r8 = r11.typeTable_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = r8.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x00b0:
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r12.readMessage(r8, r13);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable) r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.typeTable_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r9 == 0) goto L_0x00c7;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x00bc:
        r8 = r11.typeTable_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9.mergeFrom(r8);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r9.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.typeTable_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x00c7:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 | r10;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x00ce:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.flags_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x00db:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 | 64;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.receiverTypeId_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x00e9:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 | 16;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.returnTypeId_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x00f7:
        r8 = r4 & 256;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r8 == r6) goto L_0x0104;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x00fb:
        r8 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.valueParameter_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r4 = r4 | 256;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0104:
        r8 = r11.valueParameter_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = r12.readMessage(r9, r13);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8.add(r9);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0111:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 & r7;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r8 != r7) goto L_0x011c;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0116:
        r8 = r11.receiverType_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = r8.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x011c:
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r12.readMessage(r8, r13);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.receiverType_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r9 == 0) goto L_0x0133;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0128:
        r8 = r11.receiverType_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9.mergeFrom(r8);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r9.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.receiverType_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0133:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 | r7;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x013a:
        r8 = r4 & 32;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r8 == r7) goto L_0x0147;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x013e:
        r8 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.typeParameter_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r4 = r4 | 32;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0147:
        r8 = r11.typeParameter_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = r12.readMessage(r9, r13);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8.add(r9);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0154:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r10 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 & r10;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r8 != r10) goto L_0x0161;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x015b:
        r8 = r11.returnType_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9 = r8.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0161:
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r12.readMessage(r8, r13);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.returnType_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        if (r9 == 0) goto L_0x0178;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x016d:
        r8 = r11.returnType_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r9.mergeFrom(r8);	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r9.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.returnType_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x0178:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 | r10;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x017f:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.name_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
    L_0x018d:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r8 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r8 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        r11.oldFlags_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x01b2, IOException -> 0x01a3 }
        goto L_0x0016;
    L_0x019b:
        r3 = 1;
        goto L_0x0016;
    L_0x019e:
        if (r5 != 0) goto L_0x0016;
    L_0x01a0:
        goto L_0x019b;
    L_0x01a1:
        r12 = move-exception;
        goto L_0x01b8;
    L_0x01a3:
        r12 = move-exception;
        r13 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x01a1 }
        r12 = r12.getMessage();	 Catch:{ all -> 0x01a1 }
        r13.<init>(r12);	 Catch:{ all -> 0x01a1 }
        r12 = r13.setUnfinishedMessage(r11);	 Catch:{ all -> 0x01a1 }
        throw r12;	 Catch:{ all -> 0x01a1 }
    L_0x01b2:
        r12 = move-exception;	 Catch:{ all -> 0x01a1 }
        r12 = r12.setUnfinishedMessage(r11);	 Catch:{ all -> 0x01a1 }
        throw r12;	 Catch:{ all -> 0x01a1 }
    L_0x01b8:
        r13 = r4 & 32;
        if (r13 != r7) goto L_0x01c4;
    L_0x01bc:
        r13 = r11.typeParameter_;
        r13 = java.util.Collections.unmodifiableList(r13);
        r11.typeParameter_ = r13;
    L_0x01c4:
        r13 = r4 & 256;
        if (r13 != r6) goto L_0x01d0;
    L_0x01c8:
        r13 = r11.valueParameter_;
        r13 = java.util.Collections.unmodifiableList(r13);
        r11.valueParameter_ = r13;
    L_0x01d0:
        r13 = r4 & 1024;
        if (r13 != r5) goto L_0x01dc;
    L_0x01d4:
        r13 = r11.versionRequirement_;
        r13 = java.util.Collections.unmodifiableList(r13);
        r11.versionRequirement_ = r13;
    L_0x01dc:
        r2.flush();	 Catch:{ IOException -> 0x01df, all -> 0x01e6 }
    L_0x01df:
        r13 = r0.toByteString();
        r11.unknownFields = r13;
        goto L_0x01ee;
    L_0x01e6:
        r12 = move-exception;
        r13 = r0.toByteString();
        r11.unknownFields = r13;
        throw r12;
    L_0x01ee:
        r11.makeExtensionsImmutable();
        throw r12;
    L_0x01f2:
        r12 = r4 & 32;
        if (r12 != r7) goto L_0x01fe;
    L_0x01f6:
        r12 = r11.typeParameter_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r11.typeParameter_ = r12;
    L_0x01fe:
        r12 = r4 & 256;
        if (r12 != r6) goto L_0x020a;
    L_0x0202:
        r12 = r11.valueParameter_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r11.valueParameter_ = r12;
    L_0x020a:
        r12 = r4 & 1024;
        if (r12 != r5) goto L_0x0216;
    L_0x020e:
        r12 = r11.versionRequirement_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r11.versionRequirement_ = r12;
    L_0x0216:
        r2.flush();	 Catch:{ IOException -> 0x0219, all -> 0x0220 }
    L_0x0219:
        r12 = r0.toByteString();
        r11.unknownFields = r12;
        goto L_0x0228;
    L_0x0220:
        r12 = move-exception;
        r13 = r0.toByteString();
        r11.unknownFields = r13;
        throw r12;
    L_0x0228:
        r11.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$Function> getParserForType() {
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

    public List<ProtoBuf$ValueParameter> getValueParameterList() {
        return this.valueParameter_;
    }

    public int getValueParameterCount() {
        return this.valueParameter_.size();
    }

    public ProtoBuf$ValueParameter getValueParameter(int i) {
        return (ProtoBuf$ValueParameter) this.valueParameter_.get(i);
    }

    public boolean hasTypeTable() {
        return (this.bitField0_ & 128) == 128;
    }

    public TypeTable getTypeTable() {
        return this.typeTable_;
    }

    public List<Integer> getVersionRequirementList() {
        return this.versionRequirement_;
    }

    public boolean hasContract() {
        return (this.bitField0_ & 256) == 256;
    }

    public Contract getContract() {
        return this.contract_;
    }

    private void initFields() {
        this.flags_ = 6;
        this.oldFlags_ = 6;
        this.name_ = 0;
        this.returnType_ = ProtoBuf$Type.getDefaultInstance();
        this.returnTypeId_ = 0;
        this.typeParameter_ = Collections.emptyList();
        this.receiverType_ = ProtoBuf$Type.getDefaultInstance();
        this.receiverTypeId_ = 0;
        this.valueParameter_ = Collections.emptyList();
        this.typeTable_ = TypeTable.getDefaultInstance();
        this.versionRequirement_ = Collections.emptyList();
        this.contract_ = Contract.getDefaultInstance();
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
            if (!hasReceiverType() || getReceiverType().isInitialized()) {
                i = 0;
                while (i < getValueParameterCount()) {
                    if (getValueParameter(i).isInitialized()) {
                        i++;
                    } else {
                        this.memoizedIsInitialized = (byte) 0;
                        return false;
                    }
                }
                if (hasTypeTable() && !getTypeTable().isInitialized()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                } else if (hasContract() && !getContract().isInitialized()) {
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
            this.memoizedIsInitialized = (byte) 0;
            return false;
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
        for (int i3 = 0; i3 < this.valueParameter_.size(); i3++) {
            codedOutputStream.writeMessage(6, (MessageLite) this.valueParameter_.get(i3));
        }
        if ((this.bitField0_ & 16) == 16) {
            codedOutputStream.writeInt32(7, this.returnTypeId_);
        }
        if ((this.bitField0_ & 64) == 64) {
            codedOutputStream.writeInt32(8, this.receiverTypeId_);
        }
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.writeInt32(9, this.flags_);
        }
        if ((this.bitField0_ & 128) == 128) {
            codedOutputStream.writeMessage(30, this.typeTable_);
        }
        while (i < this.versionRequirement_.size()) {
            codedOutputStream.writeInt32(31, ((Integer) this.versionRequirement_.get(i)).intValue());
            i++;
        }
        if ((this.bitField0_ & 256) == 256) {
            codedOutputStream.writeMessage(32, this.contract_);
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
        for (i = 0; i < this.valueParameter_.size(); i++) {
            i3 += CodedOutputStream.computeMessageSize(6, (MessageLite) this.valueParameter_.get(i));
        }
        if ((this.bitField0_ & 16) == 16) {
            i3 += CodedOutputStream.computeInt32Size(7, this.returnTypeId_);
        }
        if ((this.bitField0_ & 64) == 64) {
            i3 += CodedOutputStream.computeInt32Size(8, this.receiverTypeId_);
        }
        if ((this.bitField0_ & 1) == 1) {
            i3 += CodedOutputStream.computeInt32Size(9, this.flags_);
        }
        if ((this.bitField0_ & 128) == 128) {
            i3 += CodedOutputStream.computeMessageSize(30, this.typeTable_);
        }
        i = 0;
        while (i2 < this.versionRequirement_.size()) {
            i += CodedOutputStream.computeInt32SizeNoTag(((Integer) this.versionRequirement_.get(i2)).intValue());
            i2++;
        }
        i3 = (i3 + i) + (getVersionRequirementList().size() * 2);
        if ((this.bitField0_ & 256) == 256) {
            i3 += CodedOutputStream.computeMessageSize(32, this.contract_);
        }
        i3 = (i3 + extensionsSerializedSize()) + this.unknownFields.size();
        this.memoizedSerializedSize = i3;
        return i3;
    }

    public static ProtoBuf$Function parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ProtoBuf$Function) PARSER.parseFrom(inputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return Builder.create();
    }

    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Builder newBuilder(ProtoBuf$Function protoBuf$Function) {
        return newBuilder().mergeFrom(protoBuf$Function);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
