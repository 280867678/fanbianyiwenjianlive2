package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ConstructorOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

public final class ProtoBuf$Constructor extends ExtendableMessage<ProtoBuf$Constructor> implements ConstructorOrBuilder {
    public static Parser<ProtoBuf$Constructor> PARSER = new ProtoBuf$Constructor$1();
    private static final ProtoBuf$Constructor defaultInstance = new ProtoBuf$Constructor(true);
    private int bitField0_;
    private int flags_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private final ByteString unknownFields;
    private List<ProtoBuf$ValueParameter> valueParameter_;
    private List<Integer> versionRequirement_;

    public static final class Builder extends ExtendableBuilder<ProtoBuf$Constructor, Builder> implements ConstructorOrBuilder {
        private int bitField0_;
        private int flags_ = 6;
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

        public ProtoBuf$Constructor getDefaultInstanceForType() {
            return ProtoBuf$Constructor.getDefaultInstance();
        }

        public ProtoBuf$Constructor build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$Constructor buildPartial() {
            ProtoBuf$Constructor protoBuf$Constructor = new ProtoBuf$Constructor((ExtendableBuilder) this);
            int i = 1;
            if ((this.bitField0_ & 1) != 1) {
                i = 0;
            }
            protoBuf$Constructor.flags_ = this.flags_;
            if ((this.bitField0_ & 2) == 2) {
                this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
                this.bitField0_ &= -3;
            }
            protoBuf$Constructor.valueParameter_ = this.valueParameter_;
            if ((this.bitField0_ & 4) == 4) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                this.bitField0_ &= -5;
            }
            protoBuf$Constructor.versionRequirement_ = this.versionRequirement_;
            protoBuf$Constructor.bitField0_ = i;
            return protoBuf$Constructor;
        }

        public Builder mergeFrom(ProtoBuf$Constructor protoBuf$Constructor) {
            if (protoBuf$Constructor == ProtoBuf$Constructor.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$Constructor.hasFlags()) {
                setFlags(protoBuf$Constructor.getFlags());
            }
            if (!protoBuf$Constructor.valueParameter_.isEmpty()) {
                if (this.valueParameter_.isEmpty()) {
                    this.valueParameter_ = protoBuf$Constructor.valueParameter_;
                    this.bitField0_ &= -3;
                } else {
                    ensureValueParameterIsMutable();
                    this.valueParameter_.addAll(protoBuf$Constructor.valueParameter_);
                }
            }
            if (!protoBuf$Constructor.versionRequirement_.isEmpty()) {
                if (this.versionRequirement_.isEmpty()) {
                    this.versionRequirement_ = protoBuf$Constructor.versionRequirement_;
                    this.bitField0_ &= -5;
                } else {
                    ensureVersionRequirementIsMutable();
                    this.versionRequirement_.addAll(protoBuf$Constructor.versionRequirement_);
                }
            }
            mergeExtensionFields(protoBuf$Constructor);
            setUnknownFields(getUnknownFields().concat(protoBuf$Constructor.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            for (int i = 0; i < getValueParameterCount(); i++) {
                if (!getValueParameter(i).isInitialized()) {
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                return true;
            }
            return false;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$Constructor protoBuf$Constructor;
            ProtoBuf$Constructor protoBuf$Constructor2 = null;
            try {
                ProtoBuf$Constructor protoBuf$Constructor3 = (ProtoBuf$Constructor) ProtoBuf$Constructor.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$Constructor3 != null) {
                    mergeFrom(protoBuf$Constructor3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$Constructor = (ProtoBuf$Constructor) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$Constructor2 = protoBuf$Constructor;
            }
            if (protoBuf$Constructor2 != null) {
                mergeFrom(protoBuf$Constructor2);
            }
            throw codedInputStream2;
        }

        public Builder setFlags(int i) {
            this.bitField0_ |= 1;
            this.flags_ = i;
            return this;
        }

        private void ensureValueParameterIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
                this.valueParameter_ = new ArrayList(this.valueParameter_);
                this.bitField0_ |= 2;
            }
        }

        public int getValueParameterCount() {
            return this.valueParameter_.size();
        }

        public ProtoBuf$ValueParameter getValueParameter(int i) {
            return (ProtoBuf$ValueParameter) this.valueParameter_.get(i);
        }

        private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 4) != 4) {
                this.versionRequirement_ = new ArrayList(this.versionRequirement_);
                this.bitField0_ |= 4;
            }
        }
    }

    private ProtoBuf$Constructor(ExtendableBuilder<ProtoBuf$Constructor, ?> extendableBuilder) {
        super(extendableBuilder);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = extendableBuilder.getUnknownFields();
    }

    private ProtoBuf$Constructor(boolean z) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$Constructor getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$Constructor getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$Constructor(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r11, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r12) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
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
        r5 = 2;
        r6 = 4;
        if (r3 != 0) goto L_0x00f5;
    L_0x001a:
        r7 = r11.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        if (r7 == 0) goto L_0x00ad;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0020:
        r8 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        if (r7 == r8) goto L_0x00a0;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0024:
        r8 = 18;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        if (r7 == r8) goto L_0x0086;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0028:
        r8 = 248; // 0xf8 float:3.48E-43 double:1.225E-321;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        if (r7 == r8) goto L_0x006b;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x002c:
        r8 = 250; // 0xfa float:3.5E-43 double:1.235E-321;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        if (r7 == r8) goto L_0x0038;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0030:
        r5 = r10.parseUnknownField(r11, r2, r12, r7);	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        if (r5 != 0) goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0036:
        goto L_0x00ad;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0038:
        r7 = r11.readRawVarint32();	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r7 = r11.pushLimit(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r8 = r4 & 4;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        if (r8 == r6) goto L_0x0053;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0044:
        r8 = r11.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        if (r8 <= 0) goto L_0x0053;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x004a:
        r8 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r8.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r10.versionRequirement_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r4 = r4 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0053:
        r8 = r11.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        if (r8 <= 0) goto L_0x0067;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0059:
        r8 = r10.versionRequirement_;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r9 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r9 = java.lang.Integer.valueOf(r9);	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r8.add(r9);	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        goto L_0x0053;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0067:
        r11.popLimit(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x006b:
        r7 = r4 & 4;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        if (r7 == r6) goto L_0x0078;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x006f:
        r7 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r7.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r10.versionRequirement_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r4 = r4 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0078:
        r7 = r10.versionRequirement_;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r8 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r8 = java.lang.Integer.valueOf(r8);	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r7.add(r8);	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0086:
        r7 = r4 & 2;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        if (r7 == r5) goto L_0x0093;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x008a:
        r7 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r7.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r10.valueParameter_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r4 = r4 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x0093:
        r7 = r10.valueParameter_;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r8 = r11.readMessage(r8, r12);	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r7.add(r8);	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
    L_0x00a0:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r7 = r7 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r7 = r11.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        r10.flags_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00c1, IOException -> 0x00b2 }
        goto L_0x0016;
    L_0x00ad:
        r3 = 1;
        goto L_0x0016;
    L_0x00b0:
        r11 = move-exception;
        goto L_0x00c7;
    L_0x00b2:
        r11 = move-exception;
        r12 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x00b0 }
        r11 = r11.getMessage();	 Catch:{ all -> 0x00b0 }
        r12.<init>(r11);	 Catch:{ all -> 0x00b0 }
        r11 = r12.setUnfinishedMessage(r10);	 Catch:{ all -> 0x00b0 }
        throw r11;	 Catch:{ all -> 0x00b0 }
    L_0x00c1:
        r11 = move-exception;	 Catch:{ all -> 0x00b0 }
        r11 = r11.setUnfinishedMessage(r10);	 Catch:{ all -> 0x00b0 }
        throw r11;	 Catch:{ all -> 0x00b0 }
    L_0x00c7:
        r12 = r4 & 2;
        if (r12 != r5) goto L_0x00d3;
    L_0x00cb:
        r12 = r10.valueParameter_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r10.valueParameter_ = r12;
    L_0x00d3:
        r12 = r4 & 4;
        if (r12 != r6) goto L_0x00df;
    L_0x00d7:
        r12 = r10.versionRequirement_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r10.versionRequirement_ = r12;
    L_0x00df:
        r2.flush();	 Catch:{ IOException -> 0x00e2, all -> 0x00e9 }
    L_0x00e2:
        r12 = r0.toByteString();
        r10.unknownFields = r12;
        goto L_0x00f1;
    L_0x00e9:
        r11 = move-exception;
        r12 = r0.toByteString();
        r10.unknownFields = r12;
        throw r11;
    L_0x00f1:
        r10.makeExtensionsImmutable();
        throw r11;
    L_0x00f5:
        r11 = r4 & 2;
        if (r11 != r5) goto L_0x0101;
    L_0x00f9:
        r11 = r10.valueParameter_;
        r11 = java.util.Collections.unmodifiableList(r11);
        r10.valueParameter_ = r11;
    L_0x0101:
        r11 = r4 & 4;
        if (r11 != r6) goto L_0x010d;
    L_0x0105:
        r11 = r10.versionRequirement_;
        r11 = java.util.Collections.unmodifiableList(r11);
        r10.versionRequirement_ = r11;
    L_0x010d:
        r2.flush();	 Catch:{ IOException -> 0x0110, all -> 0x0117 }
    L_0x0110:
        r11 = r0.toByteString();
        r10.unknownFields = r11;
        goto L_0x011f;
    L_0x0117:
        r11 = move-exception;
        r12 = r0.toByteString();
        r10.unknownFields = r12;
        throw r11;
    L_0x011f:
        r10.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$Constructor> getParserForType() {
        return PARSER;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public int getFlags() {
        return this.flags_;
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

    public List<Integer> getVersionRequirementList() {
        return this.versionRequirement_;
    }

    private void initFields() {
        this.flags_ = 6;
        this.valueParameter_ = Collections.emptyList();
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
        int i = 0;
        while (i < getValueParameterCount()) {
            if (getValueParameter(i).isInitialized()) {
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
    }

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        ExtensionWriter newExtensionWriter = newExtensionWriter();
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.writeInt32(1, this.flags_);
        }
        for (int i = 0; i < this.valueParameter_.size(); i++) {
            codedOutputStream.writeMessage(2, (MessageLite) this.valueParameter_.get(i));
        }
        for (int i2 = 0; i2 < this.versionRequirement_.size(); i2++) {
            codedOutputStream.writeInt32(31, ((Integer) this.versionRequirement_.get(i2)).intValue());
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
        int computeInt32Size = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.flags_) + 0 : 0;
        for (i = 0; i < this.valueParameter_.size(); i++) {
            computeInt32Size += CodedOutputStream.computeMessageSize(2, (MessageLite) this.valueParameter_.get(i));
        }
        i = 0;
        while (i2 < this.versionRequirement_.size()) {
            i += CodedOutputStream.computeInt32SizeNoTag(((Integer) this.versionRequirement_.get(i2)).intValue());
            i2++;
        }
        computeInt32Size = (((computeInt32Size + i) + (getVersionRequirementList().size() * 2)) + extensionsSerializedSize()) + this.unknownFields.size();
        this.memoizedSerializedSize = computeInt32Size;
        return computeInt32Size;
    }

    public static Builder newBuilder() {
        return Builder.create();
    }

    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Builder newBuilder(ProtoBuf$Constructor protoBuf$Constructor) {
        return newBuilder().mergeFrom(protoBuf$Constructor);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
