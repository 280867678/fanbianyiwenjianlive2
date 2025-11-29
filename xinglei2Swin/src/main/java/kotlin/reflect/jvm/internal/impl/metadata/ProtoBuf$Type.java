package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

public final class ProtoBuf$Type extends ExtendableMessage<ProtoBuf$Type> implements TypeOrBuilder {
    public static Parser<ProtoBuf$Type> PARSER = new ProtoBuf$Type$1();
    private static final ProtoBuf$Type defaultInstance = new ProtoBuf$Type(true);
    private int abbreviatedTypeId_;
    private ProtoBuf$Type abbreviatedType_;
    private List<ProtoBuf$Type$Argument> argument_;
    private int bitField0_;
    private int className_;
    private int flags_;
    private int flexibleTypeCapabilitiesId_;
    private int flexibleUpperBoundId_;
    private ProtoBuf$Type flexibleUpperBound_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private boolean nullable_;
    private int outerTypeId_;
    private ProtoBuf$Type outerType_;
    private int typeAliasName_;
    private int typeParameterName_;
    private int typeParameter_;
    private final ByteString unknownFields;

    public static final class Builder extends ExtendableBuilder<ProtoBuf$Type, Builder> implements TypeOrBuilder {
        private int abbreviatedTypeId_;
        private ProtoBuf$Type abbreviatedType_ = ProtoBuf$Type.getDefaultInstance();
        private List<ProtoBuf$Type$Argument> argument_ = Collections.emptyList();
        private int bitField0_;
        private int className_;
        private int flags_;
        private int flexibleTypeCapabilitiesId_;
        private int flexibleUpperBoundId_;
        private ProtoBuf$Type flexibleUpperBound_ = ProtoBuf$Type.getDefaultInstance();
        private boolean nullable_;
        private int outerTypeId_;
        private ProtoBuf$Type outerType_ = ProtoBuf$Type.getDefaultInstance();
        private int typeAliasName_;
        private int typeParameterName_;
        private int typeParameter_;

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

        public ProtoBuf$Type getDefaultInstanceForType() {
            return ProtoBuf$Type.getDefaultInstance();
        }

        public ProtoBuf$Type build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$Type buildPartial() {
            ProtoBuf$Type protoBuf$Type = new ProtoBuf$Type((ExtendableBuilder) this);
            int i = this.bitField0_;
            int i2 = 1;
            if ((i & 1) == 1) {
                this.argument_ = Collections.unmodifiableList(this.argument_);
                this.bitField0_ &= -2;
            }
            protoBuf$Type.argument_ = this.argument_;
            if ((i & 2) != 2) {
                i2 = 0;
            }
            protoBuf$Type.nullable_ = this.nullable_;
            if ((i & 4) == 4) {
                i2 |= 2;
            }
            protoBuf$Type.flexibleTypeCapabilitiesId_ = this.flexibleTypeCapabilitiesId_;
            if ((i & 8) == 8) {
                i2 |= 4;
            }
            protoBuf$Type.flexibleUpperBound_ = this.flexibleUpperBound_;
            if ((i & 16) == 16) {
                i2 |= 8;
            }
            protoBuf$Type.flexibleUpperBoundId_ = this.flexibleUpperBoundId_;
            if ((i & 32) == 32) {
                i2 |= 16;
            }
            protoBuf$Type.className_ = this.className_;
            if ((i & 64) == 64) {
                i2 |= 32;
            }
            protoBuf$Type.typeParameter_ = this.typeParameter_;
            if ((i & 128) == 128) {
                i2 |= 64;
            }
            protoBuf$Type.typeParameterName_ = this.typeParameterName_;
            if ((i & 256) == 256) {
                i2 |= 128;
            }
            protoBuf$Type.typeAliasName_ = this.typeAliasName_;
            if ((i & 512) == 512) {
                i2 |= 256;
            }
            protoBuf$Type.outerType_ = this.outerType_;
            if ((i & 1024) == 1024) {
                i2 |= 512;
            }
            protoBuf$Type.outerTypeId_ = this.outerTypeId_;
            if ((i & 2048) == 2048) {
                i2 |= 1024;
            }
            protoBuf$Type.abbreviatedType_ = this.abbreviatedType_;
            if ((i & 4096) == 4096) {
                i2 |= 2048;
            }
            protoBuf$Type.abbreviatedTypeId_ = this.abbreviatedTypeId_;
            if ((i & 8192) == 8192) {
                i2 |= 4096;
            }
            protoBuf$Type.flags_ = this.flags_;
            protoBuf$Type.bitField0_ = i2;
            return protoBuf$Type;
        }

        public Builder mergeFrom(ProtoBuf$Type protoBuf$Type) {
            if (protoBuf$Type == ProtoBuf$Type.getDefaultInstance()) {
                return this;
            }
            if (!protoBuf$Type.argument_.isEmpty()) {
                if (this.argument_.isEmpty()) {
                    this.argument_ = protoBuf$Type.argument_;
                    this.bitField0_ &= -2;
                } else {
                    ensureArgumentIsMutable();
                    this.argument_.addAll(protoBuf$Type.argument_);
                }
            }
            if (protoBuf$Type.hasNullable()) {
                setNullable(protoBuf$Type.getNullable());
            }
            if (protoBuf$Type.hasFlexibleTypeCapabilitiesId()) {
                setFlexibleTypeCapabilitiesId(protoBuf$Type.getFlexibleTypeCapabilitiesId());
            }
            if (protoBuf$Type.hasFlexibleUpperBound()) {
                mergeFlexibleUpperBound(protoBuf$Type.getFlexibleUpperBound());
            }
            if (protoBuf$Type.hasFlexibleUpperBoundId()) {
                setFlexibleUpperBoundId(protoBuf$Type.getFlexibleUpperBoundId());
            }
            if (protoBuf$Type.hasClassName()) {
                setClassName(protoBuf$Type.getClassName());
            }
            if (protoBuf$Type.hasTypeParameter()) {
                setTypeParameter(protoBuf$Type.getTypeParameter());
            }
            if (protoBuf$Type.hasTypeParameterName()) {
                setTypeParameterName(protoBuf$Type.getTypeParameterName());
            }
            if (protoBuf$Type.hasTypeAliasName()) {
                setTypeAliasName(protoBuf$Type.getTypeAliasName());
            }
            if (protoBuf$Type.hasOuterType()) {
                mergeOuterType(protoBuf$Type.getOuterType());
            }
            if (protoBuf$Type.hasOuterTypeId()) {
                setOuterTypeId(protoBuf$Type.getOuterTypeId());
            }
            if (protoBuf$Type.hasAbbreviatedType()) {
                mergeAbbreviatedType(protoBuf$Type.getAbbreviatedType());
            }
            if (protoBuf$Type.hasAbbreviatedTypeId()) {
                setAbbreviatedTypeId(protoBuf$Type.getAbbreviatedTypeId());
            }
            if (protoBuf$Type.hasFlags()) {
                setFlags(protoBuf$Type.getFlags());
            }
            mergeExtensionFields(protoBuf$Type);
            setUnknownFields(getUnknownFields().concat(protoBuf$Type.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            for (int i = 0; i < getArgumentCount(); i++) {
                if (!getArgument(i).isInitialized()) {
                    return false;
                }
            }
            if (hasFlexibleUpperBound() && !getFlexibleUpperBound().isInitialized()) {
                return false;
            }
            if (hasOuterType() && !getOuterType().isInitialized()) {
                return false;
            }
            if ((!hasAbbreviatedType() || getAbbreviatedType().isInitialized()) && extensionsAreInitialized()) {
                return true;
            }
            return false;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$Type protoBuf$Type;
            ProtoBuf$Type protoBuf$Type2 = null;
            try {
                ProtoBuf$Type protoBuf$Type3 = (ProtoBuf$Type) ProtoBuf$Type.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$Type3 != null) {
                    mergeFrom(protoBuf$Type3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$Type = (ProtoBuf$Type) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$Type2 = protoBuf$Type;
            }
            if (protoBuf$Type2 != null) {
                mergeFrom(protoBuf$Type2);
            }
            throw codedInputStream2;
        }

        private void ensureArgumentIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
                this.argument_ = new ArrayList(this.argument_);
                this.bitField0_ |= 1;
            }
        }

        public int getArgumentCount() {
            return this.argument_.size();
        }

        public ProtoBuf$Type$Argument getArgument(int i) {
            return (ProtoBuf$Type$Argument) this.argument_.get(i);
        }

        public Builder setNullable(boolean z) {
            this.bitField0_ |= 2;
            this.nullable_ = z;
            return this;
        }

        public Builder setFlexibleTypeCapabilitiesId(int i) {
            this.bitField0_ |= 4;
            this.flexibleTypeCapabilitiesId_ = i;
            return this;
        }

        public boolean hasFlexibleUpperBound() {
            return (this.bitField0_ & 8) == 8;
        }

        public ProtoBuf$Type getFlexibleUpperBound() {
            return this.flexibleUpperBound_;
        }

        public Builder mergeFlexibleUpperBound(ProtoBuf$Type protoBuf$Type) {
            if ((this.bitField0_ & 8) != 8 || this.flexibleUpperBound_ == ProtoBuf$Type.getDefaultInstance()) {
                this.flexibleUpperBound_ = protoBuf$Type;
            } else {
                this.flexibleUpperBound_ = ProtoBuf$Type.newBuilder(this.flexibleUpperBound_).mergeFrom(protoBuf$Type).buildPartial();
            }
            this.bitField0_ |= 8;
            return this;
        }

        public Builder setFlexibleUpperBoundId(int i) {
            this.bitField0_ |= 16;
            this.flexibleUpperBoundId_ = i;
            return this;
        }

        public Builder setClassName(int i) {
            this.bitField0_ |= 32;
            this.className_ = i;
            return this;
        }

        public Builder setTypeParameter(int i) {
            this.bitField0_ |= 64;
            this.typeParameter_ = i;
            return this;
        }

        public Builder setTypeParameterName(int i) {
            this.bitField0_ |= 128;
            this.typeParameterName_ = i;
            return this;
        }

        public Builder setTypeAliasName(int i) {
            this.bitField0_ |= 256;
            this.typeAliasName_ = i;
            return this;
        }

        public boolean hasOuterType() {
            return (this.bitField0_ & 512) == 512;
        }

        public ProtoBuf$Type getOuterType() {
            return this.outerType_;
        }

        public Builder mergeOuterType(ProtoBuf$Type protoBuf$Type) {
            if ((this.bitField0_ & 512) != 512 || this.outerType_ == ProtoBuf$Type.getDefaultInstance()) {
                this.outerType_ = protoBuf$Type;
            } else {
                this.outerType_ = ProtoBuf$Type.newBuilder(this.outerType_).mergeFrom(protoBuf$Type).buildPartial();
            }
            this.bitField0_ |= 512;
            return this;
        }

        public Builder setOuterTypeId(int i) {
            this.bitField0_ |= 1024;
            this.outerTypeId_ = i;
            return this;
        }

        public boolean hasAbbreviatedType() {
            return (this.bitField0_ & 2048) == 2048;
        }

        public ProtoBuf$Type getAbbreviatedType() {
            return this.abbreviatedType_;
        }

        public Builder mergeAbbreviatedType(ProtoBuf$Type protoBuf$Type) {
            if ((this.bitField0_ & 2048) != 2048 || this.abbreviatedType_ == ProtoBuf$Type.getDefaultInstance()) {
                this.abbreviatedType_ = protoBuf$Type;
            } else {
                this.abbreviatedType_ = ProtoBuf$Type.newBuilder(this.abbreviatedType_).mergeFrom(protoBuf$Type).buildPartial();
            }
            this.bitField0_ |= 2048;
            return this;
        }

        public Builder setAbbreviatedTypeId(int i) {
            this.bitField0_ |= 4096;
            this.abbreviatedTypeId_ = i;
            return this;
        }

        public Builder setFlags(int i) {
            this.bitField0_ |= 8192;
            this.flags_ = i;
            return this;
        }
    }

    private ProtoBuf$Type(ExtendableBuilder<ProtoBuf$Type, ?> extendableBuilder) {
        super(extendableBuilder);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = extendableBuilder.getUnknownFields();
    }

    private ProtoBuf$Type(boolean z) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$Type getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$Type getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$Type(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r9, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r10) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r8.<init>();
        r0 = -1;
        r8.memoizedIsInitialized = r0;
        r8.memoizedSerializedSize = r0;
        r8.initFields();
        r0 = kotlin.reflect.jvm.internal.impl.protobuf.ByteString.newOutput();
        r1 = 1;
        r2 = kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream.newInstance(r0, r1);
        r3 = 0;
        r4 = 0;
    L_0x0016:
        if (r3 != 0) goto L_0x0186;
    L_0x0018:
        r5 = r9.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r6 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        switch(r5) {
            case 0: goto L_0x0147;
            case 8: goto L_0x0139;
            case 18: goto L_0x011f;
            case 24: goto L_0x0112;
            case 32: goto L_0x0104;
            case 42: goto L_0x00da;
            case 48: goto L_0x00cc;
            case 56: goto L_0x00be;
            case 64: goto L_0x00b0;
            case 72: goto L_0x00a2;
            case 82: goto L_0x0077;
            case 88: goto L_0x006a;
            case 96: goto L_0x005d;
            case 106: goto L_0x0033;
            case 112: goto L_0x0026;
            default: goto L_0x0020;
        };	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0020:
        r5 = r8.parseUnknownField(r9, r2, r10, r5);	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x014a;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0026:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | 2048;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.abbreviatedTypeId_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0033:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r7 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 & r7;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        if (r5 != r7) goto L_0x0040;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x003a:
        r5 = r8.abbreviatedType_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r6 = r5.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0040:
        r5 = PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readMessage(r5, r10);	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.abbreviatedType_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        if (r6 == 0) goto L_0x0057;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x004c:
        r5 = r8.abbreviatedType_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r6.mergeFrom(r5);	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r6.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.abbreviatedType_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0057:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | r7;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x005d:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | 128;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.typeAliasName_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x006a:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | 512;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.outerTypeId_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0077:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r7 = 256; // 0x100 float:3.59E-43 double:1.265E-321;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 & r7;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        if (r5 != r7) goto L_0x0084;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x007e:
        r5 = r8.outerType_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r6 = r5.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0084:
        r5 = PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readMessage(r5, r10);	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.outerType_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        if (r6 == 0) goto L_0x009b;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0090:
        r5 = r8.outerType_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r6.mergeFrom(r5);	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r6.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.outerType_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x009b:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | r7;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x00a2:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | 64;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.typeParameterName_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x00b0:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | 8;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.flexibleUpperBoundId_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x00be:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | 32;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.typeParameter_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x00cc:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | 16;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.className_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x00da:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r7 = 4;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 & r7;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        if (r5 != r7) goto L_0x00e6;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x00e0:
        r5 = r8.flexibleUpperBound_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r6 = r5.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x00e6:
        r5 = PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readMessage(r5, r10);	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.flexibleUpperBound_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        if (r6 == 0) goto L_0x00fd;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x00f2:
        r5 = r8.flexibleUpperBound_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r6.mergeFrom(r5);	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r6.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.flexibleUpperBound_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x00fd:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | r7;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0104:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.flexibleTypeCapabilitiesId_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0112:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readBool();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.nullable_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x011f:
        r5 = r4 & 1;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        if (r5 == r1) goto L_0x012c;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0123:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.argument_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r4 = r4 | 1;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x012c:
        r5 = r8.argument_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r6 = r9.readMessage(r6, r10);	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5.add(r6);	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
    L_0x0139:
        r5 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r5 | 4096;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r5 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        r8.flags_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x015e, IOException -> 0x014f }
        goto L_0x0016;
    L_0x0147:
        r3 = 1;
        goto L_0x0016;
    L_0x014a:
        if (r5 != 0) goto L_0x0016;
    L_0x014c:
        goto L_0x0147;
    L_0x014d:
        r9 = move-exception;
        goto L_0x0164;
    L_0x014f:
        r9 = move-exception;
        r10 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x014d }
        r9 = r9.getMessage();	 Catch:{ all -> 0x014d }
        r10.<init>(r9);	 Catch:{ all -> 0x014d }
        r9 = r10.setUnfinishedMessage(r8);	 Catch:{ all -> 0x014d }
        throw r9;	 Catch:{ all -> 0x014d }
    L_0x015e:
        r9 = move-exception;	 Catch:{ all -> 0x014d }
        r9 = r9.setUnfinishedMessage(r8);	 Catch:{ all -> 0x014d }
        throw r9;	 Catch:{ all -> 0x014d }
    L_0x0164:
        r10 = r4 & 1;
        if (r10 != r1) goto L_0x0170;
    L_0x0168:
        r10 = r8.argument_;
        r10 = java.util.Collections.unmodifiableList(r10);
        r8.argument_ = r10;
    L_0x0170:
        r2.flush();	 Catch:{ IOException -> 0x0173, all -> 0x017a }
    L_0x0173:
        r10 = r0.toByteString();
        r8.unknownFields = r10;
        goto L_0x0182;
    L_0x017a:
        r9 = move-exception;
        r10 = r0.toByteString();
        r8.unknownFields = r10;
        throw r9;
    L_0x0182:
        r8.makeExtensionsImmutable();
        throw r9;
    L_0x0186:
        r9 = r4 & 1;
        if (r9 != r1) goto L_0x0192;
    L_0x018a:
        r9 = r8.argument_;
        r9 = java.util.Collections.unmodifiableList(r9);
        r8.argument_ = r9;
    L_0x0192:
        r2.flush();	 Catch:{ IOException -> 0x0195, all -> 0x019c }
    L_0x0195:
        r9 = r0.toByteString();
        r8.unknownFields = r9;
        goto L_0x01a4;
    L_0x019c:
        r9 = move-exception;
        r10 = r0.toByteString();
        r8.unknownFields = r10;
        throw r9;
    L_0x01a4:
        r8.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$Type> getParserForType() {
        return PARSER;
    }

    public List<ProtoBuf$Type$Argument> getArgumentList() {
        return this.argument_;
    }

    public int getArgumentCount() {
        return this.argument_.size();
    }

    public ProtoBuf$Type$Argument getArgument(int i) {
        return (ProtoBuf$Type$Argument) this.argument_.get(i);
    }

    public boolean hasNullable() {
        return (this.bitField0_ & 1) == 1;
    }

    public boolean getNullable() {
        return this.nullable_;
    }

    public boolean hasFlexibleTypeCapabilitiesId() {
        return (this.bitField0_ & 2) == 2;
    }

    public int getFlexibleTypeCapabilitiesId() {
        return this.flexibleTypeCapabilitiesId_;
    }

    public boolean hasFlexibleUpperBound() {
        return (this.bitField0_ & 4) == 4;
    }

    public ProtoBuf$Type getFlexibleUpperBound() {
        return this.flexibleUpperBound_;
    }

    public boolean hasFlexibleUpperBoundId() {
        return (this.bitField0_ & 8) == 8;
    }

    public int getFlexibleUpperBoundId() {
        return this.flexibleUpperBoundId_;
    }

    public boolean hasClassName() {
        return (this.bitField0_ & 16) == 16;
    }

    public int getClassName() {
        return this.className_;
    }

    public boolean hasTypeParameter() {
        return (this.bitField0_ & 32) == 32;
    }

    public int getTypeParameter() {
        return this.typeParameter_;
    }

    public boolean hasTypeParameterName() {
        return (this.bitField0_ & 64) == 64;
    }

    public int getTypeParameterName() {
        return this.typeParameterName_;
    }

    public boolean hasTypeAliasName() {
        return (this.bitField0_ & 128) == 128;
    }

    public int getTypeAliasName() {
        return this.typeAliasName_;
    }

    public boolean hasOuterType() {
        return (this.bitField0_ & 256) == 256;
    }

    public ProtoBuf$Type getOuterType() {
        return this.outerType_;
    }

    public boolean hasOuterTypeId() {
        return (this.bitField0_ & 512) == 512;
    }

    public int getOuterTypeId() {
        return this.outerTypeId_;
    }

    public boolean hasAbbreviatedType() {
        return (this.bitField0_ & 1024) == 1024;
    }

    public ProtoBuf$Type getAbbreviatedType() {
        return this.abbreviatedType_;
    }

    public boolean hasAbbreviatedTypeId() {
        return (this.bitField0_ & 2048) == 2048;
    }

    public int getAbbreviatedTypeId() {
        return this.abbreviatedTypeId_;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 4096) == 4096;
    }

    public int getFlags() {
        return this.flags_;
    }

    private void initFields() {
        this.argument_ = Collections.emptyList();
        this.nullable_ = false;
        this.flexibleTypeCapabilitiesId_ = 0;
        this.flexibleUpperBound_ = getDefaultInstance();
        this.flexibleUpperBoundId_ = 0;
        this.className_ = 0;
        this.typeParameter_ = 0;
        this.typeParameterName_ = 0;
        this.typeAliasName_ = 0;
        this.outerType_ = getDefaultInstance();
        this.outerTypeId_ = 0;
        this.abbreviatedType_ = getDefaultInstance();
        this.abbreviatedTypeId_ = 0;
        this.flags_ = 0;
    }

    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == (byte) 1) {
            return true;
        }
        if (b == (byte) 0) {
            return false;
        }
        int i = 0;
        while (i < getArgumentCount()) {
            if (getArgument(i).isInitialized()) {
                i++;
            } else {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (hasFlexibleUpperBound() && !getFlexibleUpperBound().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        } else if (hasOuterType() && !getOuterType().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        } else if (hasAbbreviatedType() && !getAbbreviatedType().isInitialized()) {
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
        if ((this.bitField0_ & 4096) == 4096) {
            codedOutputStream.writeInt32(1, this.flags_);
        }
        for (int i = 0; i < this.argument_.size(); i++) {
            codedOutputStream.writeMessage(2, (MessageLite) this.argument_.get(i));
        }
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.writeBool(3, this.nullable_);
        }
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.writeInt32(4, this.flexibleTypeCapabilitiesId_);
        }
        if ((this.bitField0_ & 4) == 4) {
            codedOutputStream.writeMessage(5, this.flexibleUpperBound_);
        }
        if ((this.bitField0_ & 16) == 16) {
            codedOutputStream.writeInt32(6, this.className_);
        }
        if ((this.bitField0_ & 32) == 32) {
            codedOutputStream.writeInt32(7, this.typeParameter_);
        }
        if ((this.bitField0_ & 8) == 8) {
            codedOutputStream.writeInt32(8, this.flexibleUpperBoundId_);
        }
        if ((this.bitField0_ & 64) == 64) {
            codedOutputStream.writeInt32(9, this.typeParameterName_);
        }
        if ((this.bitField0_ & 256) == 256) {
            codedOutputStream.writeMessage(10, this.outerType_);
        }
        if ((this.bitField0_ & 512) == 512) {
            codedOutputStream.writeInt32(11, this.outerTypeId_);
        }
        if ((this.bitField0_ & 128) == 128) {
            codedOutputStream.writeInt32(12, this.typeAliasName_);
        }
        if ((this.bitField0_ & 1024) == 1024) {
            codedOutputStream.writeMessage(13, this.abbreviatedType_);
        }
        if ((this.bitField0_ & 2048) == 2048) {
            codedOutputStream.writeInt32(14, this.abbreviatedTypeId_);
        }
        newExtensionWriter.writeUntil(200, codedOutputStream);
        codedOutputStream.writeRawBytes(this.unknownFields);
    }

    public int getSerializedSize() {
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        i = (this.bitField0_ & 4096) == 4096 ? CodedOutputStream.computeInt32Size(1, this.flags_) + 0 : 0;
        while (i2 < this.argument_.size()) {
            i += CodedOutputStream.computeMessageSize(2, (MessageLite) this.argument_.get(i2));
            i2++;
        }
        if ((this.bitField0_ & 1) == 1) {
            i += CodedOutputStream.computeBoolSize(3, this.nullable_);
        }
        if ((this.bitField0_ & 2) == 2) {
            i += CodedOutputStream.computeInt32Size(4, this.flexibleTypeCapabilitiesId_);
        }
        if ((this.bitField0_ & 4) == 4) {
            i += CodedOutputStream.computeMessageSize(5, this.flexibleUpperBound_);
        }
        if ((this.bitField0_ & 16) == 16) {
            i += CodedOutputStream.computeInt32Size(6, this.className_);
        }
        if ((this.bitField0_ & 32) == 32) {
            i += CodedOutputStream.computeInt32Size(7, this.typeParameter_);
        }
        if ((this.bitField0_ & 8) == 8) {
            i += CodedOutputStream.computeInt32Size(8, this.flexibleUpperBoundId_);
        }
        if ((this.bitField0_ & 64) == 64) {
            i += CodedOutputStream.computeInt32Size(9, this.typeParameterName_);
        }
        if ((this.bitField0_ & 256) == 256) {
            i += CodedOutputStream.computeMessageSize(10, this.outerType_);
        }
        if ((this.bitField0_ & 512) == 512) {
            i += CodedOutputStream.computeInt32Size(11, this.outerTypeId_);
        }
        if ((this.bitField0_ & 128) == 128) {
            i += CodedOutputStream.computeInt32Size(12, this.typeAliasName_);
        }
        if ((this.bitField0_ & 1024) == 1024) {
            i += CodedOutputStream.computeMessageSize(13, this.abbreviatedType_);
        }
        if ((this.bitField0_ & 2048) == 2048) {
            i += CodedOutputStream.computeInt32Size(14, this.abbreviatedTypeId_);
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

    public static Builder newBuilder(ProtoBuf$Type protoBuf$Type) {
        return newBuilder().mergeFrom(protoBuf$Type);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
