package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeParameterOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

public final class ProtoBuf$TypeParameter extends ExtendableMessage<ProtoBuf$TypeParameter> implements TypeParameterOrBuilder {
    public static Parser<ProtoBuf$TypeParameter> PARSER = new ProtoBuf$TypeParameter$1();
    private static final ProtoBuf$TypeParameter defaultInstance = new ProtoBuf$TypeParameter(true);
    private int bitField0_;
    private int id_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private boolean reified_;
    private final ByteString unknownFields;
    private int upperBoundIdMemoizedSerializedSize;
    private List<Integer> upperBoundId_;
    private List<ProtoBuf$Type> upperBound_;
    private ProtoBuf$TypeParameter$Variance variance_;

    public static final class Builder extends ExtendableBuilder<ProtoBuf$TypeParameter, Builder> implements TypeParameterOrBuilder {
        private int bitField0_;
        private int id_;
        private int name_;
        private boolean reified_;
        private List<Integer> upperBoundId_ = Collections.emptyList();
        private List<ProtoBuf$Type> upperBound_ = Collections.emptyList();
        private ProtoBuf$TypeParameter$Variance variance_ = ProtoBuf$TypeParameter$Variance.INV;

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

        public ProtoBuf$TypeParameter getDefaultInstanceForType() {
            return ProtoBuf$TypeParameter.getDefaultInstance();
        }

        public ProtoBuf$TypeParameter build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$TypeParameter buildPartial() {
            ProtoBuf$TypeParameter protoBuf$TypeParameter = new ProtoBuf$TypeParameter((ExtendableBuilder) this);
            int i = this.bitField0_;
            int i2 = 1;
            if ((i & 1) != 1) {
                i2 = 0;
            }
            protoBuf$TypeParameter.id_ = this.id_;
            if ((i & 2) == 2) {
                i2 |= 2;
            }
            protoBuf$TypeParameter.name_ = this.name_;
            if ((i & 4) == 4) {
                i2 |= 4;
            }
            protoBuf$TypeParameter.reified_ = this.reified_;
            if ((i & 8) == 8) {
                i2 |= 8;
            }
            protoBuf$TypeParameter.variance_ = this.variance_;
            if ((this.bitField0_ & 16) == 16) {
                this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
                this.bitField0_ &= -17;
            }
            protoBuf$TypeParameter.upperBound_ = this.upperBound_;
            if ((this.bitField0_ & 32) == 32) {
                this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
                this.bitField0_ &= -33;
            }
            protoBuf$TypeParameter.upperBoundId_ = this.upperBoundId_;
            protoBuf$TypeParameter.bitField0_ = i2;
            return protoBuf$TypeParameter;
        }

        public Builder mergeFrom(ProtoBuf$TypeParameter protoBuf$TypeParameter) {
            if (protoBuf$TypeParameter == ProtoBuf$TypeParameter.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$TypeParameter.hasId()) {
                setId(protoBuf$TypeParameter.getId());
            }
            if (protoBuf$TypeParameter.hasName()) {
                setName(protoBuf$TypeParameter.getName());
            }
            if (protoBuf$TypeParameter.hasReified()) {
                setReified(protoBuf$TypeParameter.getReified());
            }
            if (protoBuf$TypeParameter.hasVariance()) {
                setVariance(protoBuf$TypeParameter.getVariance());
            }
            if (!protoBuf$TypeParameter.upperBound_.isEmpty()) {
                if (this.upperBound_.isEmpty()) {
                    this.upperBound_ = protoBuf$TypeParameter.upperBound_;
                    this.bitField0_ &= -17;
                } else {
                    ensureUpperBoundIsMutable();
                    this.upperBound_.addAll(protoBuf$TypeParameter.upperBound_);
                }
            }
            if (!protoBuf$TypeParameter.upperBoundId_.isEmpty()) {
                if (this.upperBoundId_.isEmpty()) {
                    this.upperBoundId_ = protoBuf$TypeParameter.upperBoundId_;
                    this.bitField0_ &= -33;
                } else {
                    ensureUpperBoundIdIsMutable();
                    this.upperBoundId_.addAll(protoBuf$TypeParameter.upperBoundId_);
                }
            }
            mergeExtensionFields(protoBuf$TypeParameter);
            setUnknownFields(getUnknownFields().concat(protoBuf$TypeParameter.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            if (!hasId() || !hasName()) {
                return false;
            }
            for (int i = 0; i < getUpperBoundCount(); i++) {
                if (!getUpperBound(i).isInitialized()) {
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                return true;
            }
            return false;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$TypeParameter protoBuf$TypeParameter;
            ProtoBuf$TypeParameter protoBuf$TypeParameter2 = null;
            try {
                ProtoBuf$TypeParameter protoBuf$TypeParameter3 = (ProtoBuf$TypeParameter) ProtoBuf$TypeParameter.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$TypeParameter3 != null) {
                    mergeFrom(protoBuf$TypeParameter3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$TypeParameter = (ProtoBuf$TypeParameter) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$TypeParameter2 = protoBuf$TypeParameter;
            }
            if (protoBuf$TypeParameter2 != null) {
                mergeFrom(protoBuf$TypeParameter2);
            }
            throw codedInputStream2;
        }

        public boolean hasId() {
            return (this.bitField0_ & 1) == 1;
        }

        public Builder setId(int i) {
            this.bitField0_ |= 1;
            this.id_ = i;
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

        public Builder setReified(boolean z) {
            this.bitField0_ |= 4;
            this.reified_ = z;
            return this;
        }

        public Builder setVariance(ProtoBuf$TypeParameter$Variance protoBuf$TypeParameter$Variance) {
            if (protoBuf$TypeParameter$Variance != null) {
                this.bitField0_ |= 8;
                this.variance_ = protoBuf$TypeParameter$Variance;
                return this;
            }
            throw new NullPointerException();
        }

        private void ensureUpperBoundIsMutable() {
            if ((this.bitField0_ & 16) != 16) {
                this.upperBound_ = new ArrayList(this.upperBound_);
                this.bitField0_ |= 16;
            }
        }

        public int getUpperBoundCount() {
            return this.upperBound_.size();
        }

        public ProtoBuf$Type getUpperBound(int i) {
            return (ProtoBuf$Type) this.upperBound_.get(i);
        }

        private void ensureUpperBoundIdIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
                this.upperBoundId_ = new ArrayList(this.upperBoundId_);
                this.bitField0_ |= 32;
            }
        }
    }

    private ProtoBuf$TypeParameter(ExtendableBuilder<ProtoBuf$TypeParameter, ?> extendableBuilder) {
        super(extendableBuilder);
        this.upperBoundIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = extendableBuilder.getUnknownFields();
    }

    private ProtoBuf$TypeParameter(boolean z) {
        this.upperBoundIdMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$TypeParameter getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$TypeParameter getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$TypeParameter(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r12, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r13) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        r11.<init>();
        r0 = -1;
        r11.upperBoundIdMemoizedSerializedSize = r0;
        r11.memoizedIsInitialized = r0;
        r11.memoizedSerializedSize = r0;
        r11.initFields();
        r0 = kotlin.reflect.jvm.internal.impl.protobuf.ByteString.newOutput();
        r1 = 1;
        r2 = kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream.newInstance(r0, r1);
        r3 = 0;
        r4 = 0;
    L_0x0018:
        r5 = 16;
        r6 = 32;
        if (r3 != 0) goto L_0x0138;
    L_0x001e:
        r7 = r12.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r7 == 0) goto L_0x00f0;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0024:
        r8 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r7 == r8) goto L_0x00e3;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0028:
        if (r7 == r5) goto L_0x00d5;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x002a:
        r9 = 24;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r7 == r9) goto L_0x00c7;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x002e:
        if (r7 == r6) goto L_0x00ac;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0030:
        r8 = 42;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r7 == r8) goto L_0x0092;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0034:
        r8 = 48;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r7 == r8) goto L_0x0077;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0038:
        r8 = 50;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r7 == r8) goto L_0x0044;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x003c:
        r5 = r11.parseUnknownField(r12, r2, r13, r7);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r5 != 0) goto L_0x0018;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0042:
        goto L_0x00f0;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0044:
        r7 = r12.readRawVarint32();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7 = r12.pushLimit(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r8 = r4 & 32;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r8 == r6) goto L_0x005f;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0050:
        r8 = r12.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r8 <= 0) goto L_0x005f;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0056:
        r8 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r8.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r11.upperBoundId_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r4 = r4 | 32;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x005f:
        r8 = r12.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r8 <= 0) goto L_0x0073;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0065:
        r8 = r11.upperBoundId_;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r9 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r9 = java.lang.Integer.valueOf(r9);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r8.add(r9);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        goto L_0x005f;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0073:
        r12.popLimit(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        goto L_0x0018;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0077:
        r7 = r4 & 32;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r7 == r6) goto L_0x0084;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x007b:
        r7 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r11.upperBoundId_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r4 = r4 | 32;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0084:
        r7 = r11.upperBoundId_;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r8 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r8 = java.lang.Integer.valueOf(r8);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7.add(r8);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        goto L_0x0018;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0092:
        r7 = r4 & 16;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r7 == r5) goto L_0x009f;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x0096:
        r7 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r11.upperBound_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r4 = r4 | 16;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x009f:
        r7 = r11.upperBound_;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r8 = r12.readMessage(r8, r13);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7.add(r8);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        goto L_0x0018;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x00ac:
        r9 = r12.readEnum();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r10 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter$Variance.valueOf(r9);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        if (r10 != 0) goto L_0x00be;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x00b6:
        r2.writeRawVarint32(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r2.writeRawVarint32(r9);	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        goto L_0x0018;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x00be:
        r7 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7 = r7 | r8;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r11.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r11.variance_ = r10;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        goto L_0x0018;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x00c7:
        r7 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7 = r7 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r11.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7 = r12.readBool();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r11.reified_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        goto L_0x0018;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x00d5:
        r7 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7 = r7 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r11.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r11.name_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        goto L_0x0018;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
    L_0x00e3:
        r7 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7 = r7 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r11.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r7 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        r11.id_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0104, IOException -> 0x00f5 }
        goto L_0x0018;
    L_0x00f0:
        r3 = 1;
        goto L_0x0018;
    L_0x00f3:
        r12 = move-exception;
        goto L_0x010a;
    L_0x00f5:
        r12 = move-exception;
        r13 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x00f3 }
        r12 = r12.getMessage();	 Catch:{ all -> 0x00f3 }
        r13.<init>(r12);	 Catch:{ all -> 0x00f3 }
        r12 = r13.setUnfinishedMessage(r11);	 Catch:{ all -> 0x00f3 }
        throw r12;	 Catch:{ all -> 0x00f3 }
    L_0x0104:
        r12 = move-exception;	 Catch:{ all -> 0x00f3 }
        r12 = r12.setUnfinishedMessage(r11);	 Catch:{ all -> 0x00f3 }
        throw r12;	 Catch:{ all -> 0x00f3 }
    L_0x010a:
        r13 = r4 & 16;
        if (r13 != r5) goto L_0x0116;
    L_0x010e:
        r13 = r11.upperBound_;
        r13 = java.util.Collections.unmodifiableList(r13);
        r11.upperBound_ = r13;
    L_0x0116:
        r13 = r4 & 32;
        if (r13 != r6) goto L_0x0122;
    L_0x011a:
        r13 = r11.upperBoundId_;
        r13 = java.util.Collections.unmodifiableList(r13);
        r11.upperBoundId_ = r13;
    L_0x0122:
        r2.flush();	 Catch:{ IOException -> 0x0125, all -> 0x012c }
    L_0x0125:
        r13 = r0.toByteString();
        r11.unknownFields = r13;
        goto L_0x0134;
    L_0x012c:
        r12 = move-exception;
        r13 = r0.toByteString();
        r11.unknownFields = r13;
        throw r12;
    L_0x0134:
        r11.makeExtensionsImmutable();
        throw r12;
    L_0x0138:
        r12 = r4 & 16;
        if (r12 != r5) goto L_0x0144;
    L_0x013c:
        r12 = r11.upperBound_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r11.upperBound_ = r12;
    L_0x0144:
        r12 = r4 & 32;
        if (r12 != r6) goto L_0x0150;
    L_0x0148:
        r12 = r11.upperBoundId_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r11.upperBoundId_ = r12;
    L_0x0150:
        r2.flush();	 Catch:{ IOException -> 0x0153, all -> 0x015a }
    L_0x0153:
        r12 = r0.toByteString();
        r11.unknownFields = r12;
        goto L_0x0162;
    L_0x015a:
        r12 = move-exception;
        r13 = r0.toByteString();
        r11.unknownFields = r13;
        throw r12;
    L_0x0162:
        r11.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$TypeParameter> getParserForType() {
        return PARSER;
    }

    public boolean hasId() {
        return (this.bitField0_ & 1) == 1;
    }

    public int getId() {
        return this.id_;
    }

    public boolean hasName() {
        return (this.bitField0_ & 2) == 2;
    }

    public int getName() {
        return this.name_;
    }

    public boolean hasReified() {
        return (this.bitField0_ & 4) == 4;
    }

    public boolean getReified() {
        return this.reified_;
    }

    public boolean hasVariance() {
        return (this.bitField0_ & 8) == 8;
    }

    public ProtoBuf$TypeParameter$Variance getVariance() {
        return this.variance_;
    }

    public List<ProtoBuf$Type> getUpperBoundList() {
        return this.upperBound_;
    }

    public int getUpperBoundCount() {
        return this.upperBound_.size();
    }

    public ProtoBuf$Type getUpperBound(int i) {
        return (ProtoBuf$Type) this.upperBound_.get(i);
    }

    public List<Integer> getUpperBoundIdList() {
        return this.upperBoundId_;
    }

    private void initFields() {
        this.id_ = 0;
        this.name_ = 0;
        this.reified_ = false;
        this.variance_ = ProtoBuf$TypeParameter$Variance.INV;
        this.upperBound_ = Collections.emptyList();
        this.upperBoundId_ = Collections.emptyList();
    }

    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == (byte) 1) {
            return true;
        }
        if (b == (byte) 0) {
            return false;
        }
        if (!hasId()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        } else if (hasName()) {
            int i = 0;
            while (i < getUpperBoundCount()) {
                if (getUpperBound(i).isInitialized()) {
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

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        ExtensionWriter newExtensionWriter = newExtensionWriter();
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.writeInt32(1, this.id_);
        }
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.writeInt32(2, this.name_);
        }
        if ((this.bitField0_ & 4) == 4) {
            codedOutputStream.writeBool(3, this.reified_);
        }
        if ((this.bitField0_ & 8) == 8) {
            codedOutputStream.writeEnum(4, this.variance_.getNumber());
        }
        int i = 0;
        for (int i2 = 0; i2 < this.upperBound_.size(); i2++) {
            codedOutputStream.writeMessage(5, (MessageLite) this.upperBound_.get(i2));
        }
        if (getUpperBoundIdList().size() > 0) {
            codedOutputStream.writeRawVarint32(50);
            codedOutputStream.writeRawVarint32(this.upperBoundIdMemoizedSerializedSize);
        }
        while (i < this.upperBoundId_.size()) {
            codedOutputStream.writeInt32NoTag(((Integer) this.upperBoundId_.get(i)).intValue());
            i++;
        }
        newExtensionWriter.writeUntil(1000, codedOutputStream);
        codedOutputStream.writeRawBytes(this.unknownFields);
    }

    public int getSerializedSize() {
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        i = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.id_) + 0 : 0;
        if ((this.bitField0_ & 2) == 2) {
            i += CodedOutputStream.computeInt32Size(2, this.name_);
        }
        if ((this.bitField0_ & 4) == 4) {
            i += CodedOutputStream.computeBoolSize(3, this.reified_);
        }
        if ((this.bitField0_ & 8) == 8) {
            i += CodedOutputStream.computeEnumSize(4, this.variance_.getNumber());
        }
        int i3 = i;
        for (i = 0; i < this.upperBound_.size(); i++) {
            i3 += CodedOutputStream.computeMessageSize(5, (MessageLite) this.upperBound_.get(i));
        }
        i = 0;
        while (i2 < this.upperBoundId_.size()) {
            i += CodedOutputStream.computeInt32SizeNoTag(((Integer) this.upperBoundId_.get(i2)).intValue());
            i2++;
        }
        i3 += i;
        if (!getUpperBoundIdList().isEmpty()) {
            i3 = (i3 + 1) + CodedOutputStream.computeInt32SizeNoTag(i);
        }
        this.upperBoundIdMemoizedSerializedSize = i;
        i3 = (i3 + extensionsSerializedSize()) + this.unknownFields.size();
        this.memoizedSerializedSize = i3;
        return i3;
    }

    public static Builder newBuilder() {
        return Builder.create();
    }

    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Builder newBuilder(ProtoBuf$TypeParameter protoBuf$TypeParameter) {
        return newBuilder().mergeFrom(protoBuf$TypeParameter);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
