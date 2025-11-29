package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeAliasOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

public final class ProtoBuf$TypeAlias extends ExtendableMessage<ProtoBuf$TypeAlias> implements TypeAliasOrBuilder {
    public static Parser<ProtoBuf$TypeAlias> PARSER = new ProtoBuf$TypeAlias$1();
    private static final ProtoBuf$TypeAlias defaultInstance = new ProtoBuf$TypeAlias(true);
    private List<Annotation> annotation_;
    private int bitField0_;
    private int expandedTypeId_;
    private ProtoBuf$Type expandedType_;
    private int flags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private List<ProtoBuf$TypeParameter> typeParameter_;
    private int underlyingTypeId_;
    private ProtoBuf$Type underlyingType_;
    private final ByteString unknownFields;
    private List<Integer> versionRequirement_;

    public static final class Builder extends ExtendableBuilder<ProtoBuf$TypeAlias, Builder> implements TypeAliasOrBuilder {
        private List<Annotation> annotation_ = Collections.emptyList();
        private int bitField0_;
        private int expandedTypeId_;
        private ProtoBuf$Type expandedType_ = ProtoBuf$Type.getDefaultInstance();
        private int flags_ = 6;
        private int name_;
        private List<ProtoBuf$TypeParameter> typeParameter_ = Collections.emptyList();
        private int underlyingTypeId_;
        private ProtoBuf$Type underlyingType_ = ProtoBuf$Type.getDefaultInstance();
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

        public ProtoBuf$TypeAlias getDefaultInstanceForType() {
            return ProtoBuf$TypeAlias.getDefaultInstance();
        }

        public ProtoBuf$TypeAlias build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$TypeAlias buildPartial() {
            ProtoBuf$TypeAlias protoBuf$TypeAlias = new ProtoBuf$TypeAlias((ExtendableBuilder) this);
            int i = this.bitField0_;
            int i2 = 1;
            if ((i & 1) != 1) {
                i2 = 0;
            }
            protoBuf$TypeAlias.flags_ = this.flags_;
            if ((i & 2) == 2) {
                i2 |= 2;
            }
            protoBuf$TypeAlias.name_ = this.name_;
            if ((this.bitField0_ & 4) == 4) {
                this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                this.bitField0_ &= -5;
            }
            protoBuf$TypeAlias.typeParameter_ = this.typeParameter_;
            if ((i & 8) == 8) {
                i2 |= 4;
            }
            protoBuf$TypeAlias.underlyingType_ = this.underlyingType_;
            if ((i & 16) == 16) {
                i2 |= 8;
            }
            protoBuf$TypeAlias.underlyingTypeId_ = this.underlyingTypeId_;
            if ((i & 32) == 32) {
                i2 |= 16;
            }
            protoBuf$TypeAlias.expandedType_ = this.expandedType_;
            if ((i & 64) == 64) {
                i2 |= 32;
            }
            protoBuf$TypeAlias.expandedTypeId_ = this.expandedTypeId_;
            if ((this.bitField0_ & 128) == 128) {
                this.annotation_ = Collections.unmodifiableList(this.annotation_);
                this.bitField0_ &= -129;
            }
            protoBuf$TypeAlias.annotation_ = this.annotation_;
            if ((this.bitField0_ & 256) == 256) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                this.bitField0_ &= -257;
            }
            protoBuf$TypeAlias.versionRequirement_ = this.versionRequirement_;
            protoBuf$TypeAlias.bitField0_ = i2;
            return protoBuf$TypeAlias;
        }

        public Builder mergeFrom(ProtoBuf$TypeAlias protoBuf$TypeAlias) {
            if (protoBuf$TypeAlias == ProtoBuf$TypeAlias.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$TypeAlias.hasFlags()) {
                setFlags(protoBuf$TypeAlias.getFlags());
            }
            if (protoBuf$TypeAlias.hasName()) {
                setName(protoBuf$TypeAlias.getName());
            }
            if (!protoBuf$TypeAlias.typeParameter_.isEmpty()) {
                if (this.typeParameter_.isEmpty()) {
                    this.typeParameter_ = protoBuf$TypeAlias.typeParameter_;
                    this.bitField0_ &= -5;
                } else {
                    ensureTypeParameterIsMutable();
                    this.typeParameter_.addAll(protoBuf$TypeAlias.typeParameter_);
                }
            }
            if (protoBuf$TypeAlias.hasUnderlyingType()) {
                mergeUnderlyingType(protoBuf$TypeAlias.getUnderlyingType());
            }
            if (protoBuf$TypeAlias.hasUnderlyingTypeId()) {
                setUnderlyingTypeId(protoBuf$TypeAlias.getUnderlyingTypeId());
            }
            if (protoBuf$TypeAlias.hasExpandedType()) {
                mergeExpandedType(protoBuf$TypeAlias.getExpandedType());
            }
            if (protoBuf$TypeAlias.hasExpandedTypeId()) {
                setExpandedTypeId(protoBuf$TypeAlias.getExpandedTypeId());
            }
            if (!protoBuf$TypeAlias.annotation_.isEmpty()) {
                if (this.annotation_.isEmpty()) {
                    this.annotation_ = protoBuf$TypeAlias.annotation_;
                    this.bitField0_ &= -129;
                } else {
                    ensureAnnotationIsMutable();
                    this.annotation_.addAll(protoBuf$TypeAlias.annotation_);
                }
            }
            if (!protoBuf$TypeAlias.versionRequirement_.isEmpty()) {
                if (this.versionRequirement_.isEmpty()) {
                    this.versionRequirement_ = protoBuf$TypeAlias.versionRequirement_;
                    this.bitField0_ &= -257;
                } else {
                    ensureVersionRequirementIsMutable();
                    this.versionRequirement_.addAll(protoBuf$TypeAlias.versionRequirement_);
                }
            }
            mergeExtensionFields(protoBuf$TypeAlias);
            setUnknownFields(getUnknownFields().concat(protoBuf$TypeAlias.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            if (!hasName()) {
                return false;
            }
            int i;
            for (i = 0; i < getTypeParameterCount(); i++) {
                if (!getTypeParameter(i).isInitialized()) {
                    return false;
                }
            }
            if (hasUnderlyingType() && !getUnderlyingType().isInitialized()) {
                return false;
            }
            if (hasExpandedType() && !getExpandedType().isInitialized()) {
                return false;
            }
            for (i = 0; i < getAnnotationCount(); i++) {
                if (!getAnnotation(i).isInitialized()) {
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                return true;
            }
            return false;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$TypeAlias protoBuf$TypeAlias;
            ProtoBuf$TypeAlias protoBuf$TypeAlias2 = null;
            try {
                ProtoBuf$TypeAlias protoBuf$TypeAlias3 = (ProtoBuf$TypeAlias) ProtoBuf$TypeAlias.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$TypeAlias3 != null) {
                    mergeFrom(protoBuf$TypeAlias3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$TypeAlias = (ProtoBuf$TypeAlias) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$TypeAlias2 = protoBuf$TypeAlias;
            }
            if (protoBuf$TypeAlias2 != null) {
                mergeFrom(protoBuf$TypeAlias2);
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

        private void ensureTypeParameterIsMutable() {
            if ((this.bitField0_ & 4) != 4) {
                this.typeParameter_ = new ArrayList(this.typeParameter_);
                this.bitField0_ |= 4;
            }
        }

        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }

        public ProtoBuf$TypeParameter getTypeParameter(int i) {
            return (ProtoBuf$TypeParameter) this.typeParameter_.get(i);
        }

        public boolean hasUnderlyingType() {
            return (this.bitField0_ & 8) == 8;
        }

        public ProtoBuf$Type getUnderlyingType() {
            return this.underlyingType_;
        }

        public Builder mergeUnderlyingType(ProtoBuf$Type protoBuf$Type) {
            if ((this.bitField0_ & 8) != 8 || this.underlyingType_ == ProtoBuf$Type.getDefaultInstance()) {
                this.underlyingType_ = protoBuf$Type;
            } else {
                this.underlyingType_ = ProtoBuf$Type.newBuilder(this.underlyingType_).mergeFrom(protoBuf$Type).buildPartial();
            }
            this.bitField0_ |= 8;
            return this;
        }

        public Builder setUnderlyingTypeId(int i) {
            this.bitField0_ |= 16;
            this.underlyingTypeId_ = i;
            return this;
        }

        public boolean hasExpandedType() {
            return (this.bitField0_ & 32) == 32;
        }

        public ProtoBuf$Type getExpandedType() {
            return this.expandedType_;
        }

        public Builder mergeExpandedType(ProtoBuf$Type protoBuf$Type) {
            if ((this.bitField0_ & 32) != 32 || this.expandedType_ == ProtoBuf$Type.getDefaultInstance()) {
                this.expandedType_ = protoBuf$Type;
            } else {
                this.expandedType_ = ProtoBuf$Type.newBuilder(this.expandedType_).mergeFrom(protoBuf$Type).buildPartial();
            }
            this.bitField0_ |= 32;
            return this;
        }

        public Builder setExpandedTypeId(int i) {
            this.bitField0_ |= 64;
            this.expandedTypeId_ = i;
            return this;
        }

        private void ensureAnnotationIsMutable() {
            if ((this.bitField0_ & 128) != 128) {
                this.annotation_ = new ArrayList(this.annotation_);
                this.bitField0_ |= 128;
            }
        }

        public int getAnnotationCount() {
            return this.annotation_.size();
        }

        public Annotation getAnnotation(int i) {
            return (Annotation) this.annotation_.get(i);
        }

        private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 256) != 256) {
                this.versionRequirement_ = new ArrayList(this.versionRequirement_);
                this.bitField0_ |= 256;
            }
        }
    }

    private ProtoBuf$TypeAlias(ExtendableBuilder<ProtoBuf$TypeAlias, ?> extendableBuilder) {
        super(extendableBuilder);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = extendableBuilder.getUnknownFields();
    }

    private ProtoBuf$TypeAlias(boolean z) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$TypeAlias getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$TypeAlias getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$TypeAlias(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r12, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r13) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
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
        r5 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        r6 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        r7 = 4;
        if (r3 != 0) goto L_0x018e;
    L_0x001d:
        r8 = r12.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        switch(r8) {
            case 0: goto L_0x0137;
            case 8: goto L_0x012a;
            case 16: goto L_0x011c;
            case 26: goto L_0x0102;
            case 34: goto L_0x00d9;
            case 40: goto L_0x00cb;
            case 50: goto L_0x00a0;
            case 56: goto L_0x0092;
            case 66: goto L_0x0079;
            case 248: goto L_0x005e;
            case 250: goto L_0x002b;
            default: goto L_0x0025;
        };	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x0025:
        r5 = r11.parseUnknownField(r12, r2, r13, r8);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x013a;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x002b:
        r8 = r12.readRawVarint32();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r12.pushLimit(r8);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9 = r4 & 256;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        if (r9 == r6) goto L_0x0046;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x0037:
        r9 = r12.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        if (r9 <= 0) goto L_0x0046;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x003d:
        r9 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.versionRequirement_ = r9;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r4 = r4 | 256;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x0046:
        r9 = r12.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        if (r9 <= 0) goto L_0x005a;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x004c:
        r9 = r11.versionRequirement_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r10 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r10 = java.lang.Integer.valueOf(r10);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9.add(r10);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x0046;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x005a:
        r12.popLimit(r8);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x005e:
        r8 = r4 & 256;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        if (r8 == r6) goto L_0x006b;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x0062:
        r8 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.versionRequirement_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r4 = r4 | 256;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x006b:
        r8 = r11.versionRequirement_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9 = java.lang.Integer.valueOf(r9);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8.add(r9);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x0079:
        r8 = r4 & 128;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        if (r8 == r5) goto L_0x0086;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x007d:
        r8 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.annotation_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r4 = r4 | 128;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x0086:
        r8 = r11.annotation_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9 = r12.readMessage(r9, r13);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8.add(r9);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x0092:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r8 | 32;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.expandedTypeId_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x00a0:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r10 = 16;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r8 & r10;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        if (r8 != r10) goto L_0x00ad;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x00a7:
        r8 = r11.expandedType_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9 = r8.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x00ad:
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r12.readMessage(r8, r13);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.expandedType_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        if (r9 == 0) goto L_0x00c4;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x00b9:
        r8 = r11.expandedType_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9.mergeFrom(r8);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r9.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.expandedType_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x00c4:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r8 | r10;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x00cb:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r8 | 8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.underlyingTypeId_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x00d9:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r8 & r7;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        if (r8 != r7) goto L_0x00e4;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x00de:
        r8 = r11.underlyingType_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9 = r8.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x00e4:
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r12.readMessage(r8, r13);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.underlyingType_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        if (r9 == 0) goto L_0x00fb;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x00f0:
        r8 = r11.underlyingType_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9.mergeFrom(r8);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r9.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.underlyingType_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x00fb:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r8 | r7;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x0102:
        r8 = r4 & 4;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        if (r8 == r7) goto L_0x010f;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x0106:
        r8 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.typeParameter_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r4 = r4 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x010f:
        r8 = r11.typeParameter_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r9 = r12.readMessage(r9, r13);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8.add(r9);	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x011c:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r8 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.name_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
    L_0x012a:
        r8 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r8 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.bitField0_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r8 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        r11.flags_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x014e, IOException -> 0x013f }
        goto L_0x0016;
    L_0x0137:
        r3 = 1;
        goto L_0x0016;
    L_0x013a:
        if (r5 != 0) goto L_0x0016;
    L_0x013c:
        goto L_0x0137;
    L_0x013d:
        r12 = move-exception;
        goto L_0x0154;
    L_0x013f:
        r12 = move-exception;
        r13 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x013d }
        r12 = r12.getMessage();	 Catch:{ all -> 0x013d }
        r13.<init>(r12);	 Catch:{ all -> 0x013d }
        r12 = r13.setUnfinishedMessage(r11);	 Catch:{ all -> 0x013d }
        throw r12;	 Catch:{ all -> 0x013d }
    L_0x014e:
        r12 = move-exception;	 Catch:{ all -> 0x013d }
        r12 = r12.setUnfinishedMessage(r11);	 Catch:{ all -> 0x013d }
        throw r12;	 Catch:{ all -> 0x013d }
    L_0x0154:
        r13 = r4 & 4;
        if (r13 != r7) goto L_0x0160;
    L_0x0158:
        r13 = r11.typeParameter_;
        r13 = java.util.Collections.unmodifiableList(r13);
        r11.typeParameter_ = r13;
    L_0x0160:
        r13 = r4 & 128;
        if (r13 != r5) goto L_0x016c;
    L_0x0164:
        r13 = r11.annotation_;
        r13 = java.util.Collections.unmodifiableList(r13);
        r11.annotation_ = r13;
    L_0x016c:
        r13 = r4 & 256;
        if (r13 != r6) goto L_0x0178;
    L_0x0170:
        r13 = r11.versionRequirement_;
        r13 = java.util.Collections.unmodifiableList(r13);
        r11.versionRequirement_ = r13;
    L_0x0178:
        r2.flush();	 Catch:{ IOException -> 0x017b, all -> 0x0182 }
    L_0x017b:
        r13 = r0.toByteString();
        r11.unknownFields = r13;
        goto L_0x018a;
    L_0x0182:
        r12 = move-exception;
        r13 = r0.toByteString();
        r11.unknownFields = r13;
        throw r12;
    L_0x018a:
        r11.makeExtensionsImmutable();
        throw r12;
    L_0x018e:
        r12 = r4 & 4;
        if (r12 != r7) goto L_0x019a;
    L_0x0192:
        r12 = r11.typeParameter_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r11.typeParameter_ = r12;
    L_0x019a:
        r12 = r4 & 128;
        if (r12 != r5) goto L_0x01a6;
    L_0x019e:
        r12 = r11.annotation_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r11.annotation_ = r12;
    L_0x01a6:
        r12 = r4 & 256;
        if (r12 != r6) goto L_0x01b2;
    L_0x01aa:
        r12 = r11.versionRequirement_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r11.versionRequirement_ = r12;
    L_0x01b2:
        r2.flush();	 Catch:{ IOException -> 0x01b5, all -> 0x01bc }
    L_0x01b5:
        r12 = r0.toByteString();
        r11.unknownFields = r12;
        goto L_0x01c4;
    L_0x01bc:
        r12 = move-exception;
        r13 = r0.toByteString();
        r11.unknownFields = r13;
        throw r12;
    L_0x01c4:
        r11.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$TypeAlias> getParserForType() {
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

    public List<ProtoBuf$TypeParameter> getTypeParameterList() {
        return this.typeParameter_;
    }

    public int getTypeParameterCount() {
        return this.typeParameter_.size();
    }

    public ProtoBuf$TypeParameter getTypeParameter(int i) {
        return (ProtoBuf$TypeParameter) this.typeParameter_.get(i);
    }

    public boolean hasUnderlyingType() {
        return (this.bitField0_ & 4) == 4;
    }

    public ProtoBuf$Type getUnderlyingType() {
        return this.underlyingType_;
    }

    public boolean hasUnderlyingTypeId() {
        return (this.bitField0_ & 8) == 8;
    }

    public int getUnderlyingTypeId() {
        return this.underlyingTypeId_;
    }

    public boolean hasExpandedType() {
        return (this.bitField0_ & 16) == 16;
    }

    public ProtoBuf$Type getExpandedType() {
        return this.expandedType_;
    }

    public boolean hasExpandedTypeId() {
        return (this.bitField0_ & 32) == 32;
    }

    public int getExpandedTypeId() {
        return this.expandedTypeId_;
    }

    public List<Annotation> getAnnotationList() {
        return this.annotation_;
    }

    public int getAnnotationCount() {
        return this.annotation_.size();
    }

    public Annotation getAnnotation(int i) {
        return (Annotation) this.annotation_.get(i);
    }

    public List<Integer> getVersionRequirementList() {
        return this.versionRequirement_;
    }

    private void initFields() {
        this.flags_ = 6;
        this.name_ = 0;
        this.typeParameter_ = Collections.emptyList();
        this.underlyingType_ = ProtoBuf$Type.getDefaultInstance();
        this.underlyingTypeId_ = 0;
        this.expandedType_ = ProtoBuf$Type.getDefaultInstance();
        this.expandedTypeId_ = 0;
        this.annotation_ = Collections.emptyList();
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
        if (hasName()) {
            int i = 0;
            while (i < getTypeParameterCount()) {
                if (getTypeParameter(i).isInitialized()) {
                    i++;
                } else {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (hasUnderlyingType() && !getUnderlyingType().isInitialized()) {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            } else if (!hasExpandedType() || getExpandedType().isInitialized()) {
                i = 0;
                while (i < getAnnotationCount()) {
                    if (getAnnotation(i).isInitialized()) {
                        i++;
                    } else {
                        this.memoizedIsInitialized = (byte) 0;
                        return false;
                    }
                }
                if (extensionsAreInitialized()) {
                    this.memoizedIsInitialized = (byte) 1;
                    return true;
                }
                this.memoizedIsInitialized = (byte) 0;
                return false;
            } else {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i;
        getSerializedSize();
        ExtensionWriter newExtensionWriter = newExtensionWriter();
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.writeInt32(1, this.flags_);
        }
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.writeInt32(2, this.name_);
        }
        for (i = 0; i < this.typeParameter_.size(); i++) {
            codedOutputStream.writeMessage(3, (MessageLite) this.typeParameter_.get(i));
        }
        if ((this.bitField0_ & 4) == 4) {
            codedOutputStream.writeMessage(4, this.underlyingType_);
        }
        if ((this.bitField0_ & 8) == 8) {
            codedOutputStream.writeInt32(5, this.underlyingTypeId_);
        }
        if ((this.bitField0_ & 16) == 16) {
            codedOutputStream.writeMessage(6, this.expandedType_);
        }
        if ((this.bitField0_ & 32) == 32) {
            codedOutputStream.writeInt32(7, this.expandedTypeId_);
        }
        for (i = 0; i < this.annotation_.size(); i++) {
            codedOutputStream.writeMessage(8, (MessageLite) this.annotation_.get(i));
        }
        for (int i2 = 0; i2 < this.versionRequirement_.size(); i2++) {
            codedOutputStream.writeInt32(31, ((Integer) this.versionRequirement_.get(i2)).intValue());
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
        i = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.flags_) + 0 : 0;
        if ((this.bitField0_ & 2) == 2) {
            i += CodedOutputStream.computeInt32Size(2, this.name_);
        }
        int i3 = i;
        for (i = 0; i < this.typeParameter_.size(); i++) {
            i3 += CodedOutputStream.computeMessageSize(3, (MessageLite) this.typeParameter_.get(i));
        }
        if ((this.bitField0_ & 4) == 4) {
            i3 += CodedOutputStream.computeMessageSize(4, this.underlyingType_);
        }
        if ((this.bitField0_ & 8) == 8) {
            i3 += CodedOutputStream.computeInt32Size(5, this.underlyingTypeId_);
        }
        if ((this.bitField0_ & 16) == 16) {
            i3 += CodedOutputStream.computeMessageSize(6, this.expandedType_);
        }
        if ((this.bitField0_ & 32) == 32) {
            i3 += CodedOutputStream.computeInt32Size(7, this.expandedTypeId_);
        }
        for (i = 0; i < this.annotation_.size(); i++) {
            i3 += CodedOutputStream.computeMessageSize(8, (MessageLite) this.annotation_.get(i));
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

    public static ProtoBuf$TypeAlias parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ProtoBuf$TypeAlias) PARSER.parseDelimitedFrom(inputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return Builder.create();
    }

    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Builder newBuilder(ProtoBuf$TypeAlias protoBuf$TypeAlias) {
        return newBuilder().mergeFrom(protoBuf$TypeAlias);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
