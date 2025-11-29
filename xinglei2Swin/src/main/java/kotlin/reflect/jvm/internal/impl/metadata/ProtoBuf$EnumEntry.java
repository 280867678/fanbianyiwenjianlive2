package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.EnumEntryOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

public final class ProtoBuf$EnumEntry extends ExtendableMessage<ProtoBuf$EnumEntry> implements EnumEntryOrBuilder {
    public static Parser<ProtoBuf$EnumEntry> PARSER = new ProtoBuf$EnumEntry$1();
    private static final ProtoBuf$EnumEntry defaultInstance = new ProtoBuf$EnumEntry(true);
    private int bitField0_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int name_;
    private final ByteString unknownFields;

    public static final class Builder extends ExtendableBuilder<ProtoBuf$EnumEntry, Builder> implements EnumEntryOrBuilder {
        private int bitField0_;
        private int name_;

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

        public ProtoBuf$EnumEntry getDefaultInstanceForType() {
            return ProtoBuf$EnumEntry.getDefaultInstance();
        }

        public ProtoBuf$EnumEntry build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$EnumEntry buildPartial() {
            ProtoBuf$EnumEntry protoBuf$EnumEntry = new ProtoBuf$EnumEntry((ExtendableBuilder) this);
            int i = 1;
            if ((this.bitField0_ & 1) != 1) {
                i = 0;
            }
            protoBuf$EnumEntry.name_ = this.name_;
            protoBuf$EnumEntry.bitField0_ = i;
            return protoBuf$EnumEntry;
        }

        public Builder mergeFrom(ProtoBuf$EnumEntry protoBuf$EnumEntry) {
            if (protoBuf$EnumEntry == ProtoBuf$EnumEntry.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$EnumEntry.hasName()) {
                setName(protoBuf$EnumEntry.getName());
            }
            mergeExtensionFields(protoBuf$EnumEntry);
            setUnknownFields(getUnknownFields().concat(protoBuf$EnumEntry.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            return extensionsAreInitialized();
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$EnumEntry protoBuf$EnumEntry;
            ProtoBuf$EnumEntry protoBuf$EnumEntry2 = null;
            try {
                ProtoBuf$EnumEntry protoBuf$EnumEntry3 = (ProtoBuf$EnumEntry) ProtoBuf$EnumEntry.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$EnumEntry3 != null) {
                    mergeFrom(protoBuf$EnumEntry3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$EnumEntry = (ProtoBuf$EnumEntry) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$EnumEntry2 = protoBuf$EnumEntry;
            }
            if (protoBuf$EnumEntry2 != null) {
                mergeFrom(protoBuf$EnumEntry2);
            }
            throw codedInputStream2;
        }

        public Builder setName(int i) {
            this.bitField0_ |= 1;
            this.name_ = i;
            return this;
        }
    }

    private ProtoBuf$EnumEntry(ExtendableBuilder<ProtoBuf$EnumEntry, ?> extendableBuilder) {
        super(extendableBuilder);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = extendableBuilder.getUnknownFields();
    }

    private ProtoBuf$EnumEntry(boolean z) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$EnumEntry getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$EnumEntry getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$EnumEntry(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r7, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r8) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r6.<init>();
        r0 = -1;
        r6.memoizedIsInitialized = r0;
        r6.memoizedSerializedSize = r0;
        r6.initFields();
        r0 = kotlin.reflect.jvm.internal.impl.protobuf.ByteString.newOutput();
        r1 = 1;
        r2 = kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream.newInstance(r0, r1);
        r3 = 0;
    L_0x0015:
        if (r3 != 0) goto L_0x0063;
    L_0x0017:
        r4 = r7.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
        if (r4 == 0) goto L_0x0034;	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
    L_0x001d:
        r5 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
        if (r4 == r5) goto L_0x0028;	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
    L_0x0021:
        r4 = r6.parseUnknownField(r7, r2, r8, r4);	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
        if (r4 != 0) goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
    L_0x0027:
        goto L_0x0034;	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
    L_0x0028:
        r4 = r6.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
        r4 = r4 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
        r6.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
        r4 = r7.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
        r6.name_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0047, IOException -> 0x0038 }
        goto L_0x0015;
    L_0x0034:
        r3 = 1;
        goto L_0x0015;
    L_0x0036:
        r7 = move-exception;
        goto L_0x004d;
    L_0x0038:
        r7 = move-exception;
        r8 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x0036 }
        r7 = r7.getMessage();	 Catch:{ all -> 0x0036 }
        r8.<init>(r7);	 Catch:{ all -> 0x0036 }
        r7 = r8.setUnfinishedMessage(r6);	 Catch:{ all -> 0x0036 }
        throw r7;	 Catch:{ all -> 0x0036 }
    L_0x0047:
        r7 = move-exception;	 Catch:{ all -> 0x0036 }
        r7 = r7.setUnfinishedMessage(r6);	 Catch:{ all -> 0x0036 }
        throw r7;	 Catch:{ all -> 0x0036 }
    L_0x004d:
        r2.flush();	 Catch:{ IOException -> 0x0050, all -> 0x0057 }
    L_0x0050:
        r8 = r0.toByteString();
        r6.unknownFields = r8;
        goto L_0x005f;
    L_0x0057:
        r7 = move-exception;
        r8 = r0.toByteString();
        r6.unknownFields = r8;
        throw r7;
    L_0x005f:
        r6.makeExtensionsImmutable();
        throw r7;
    L_0x0063:
        r2.flush();	 Catch:{ IOException -> 0x0066, all -> 0x006d }
    L_0x0066:
        r7 = r0.toByteString();
        r6.unknownFields = r7;
        goto L_0x0075;
    L_0x006d:
        r7 = move-exception;
        r8 = r0.toByteString();
        r6.unknownFields = r8;
        throw r7;
    L_0x0075:
        r6.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$EnumEntry> getParserForType() {
        return PARSER;
    }

    public boolean hasName() {
        return (this.bitField0_ & 1) == 1;
    }

    public int getName() {
        return this.name_;
    }

    private void initFields() {
        this.name_ = 0;
    }

    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == (byte) 1) {
            return true;
        }
        if (b == (byte) 0) {
            return false;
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
            codedOutputStream.writeInt32(1, this.name_);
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
            i = 0 + CodedOutputStream.computeInt32Size(1, this.name_);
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

    public static Builder newBuilder(ProtoBuf$EnumEntry protoBuf$EnumEntry) {
        return newBuilder().mergeFrom(protoBuf$EnumEntry);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
