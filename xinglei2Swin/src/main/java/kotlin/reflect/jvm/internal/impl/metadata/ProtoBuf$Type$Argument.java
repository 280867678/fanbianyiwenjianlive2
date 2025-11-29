package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

public final class ProtoBuf$Type$Argument extends GeneratedMessageLite implements ProtoBuf$Type$ArgumentOrBuilder {
    public static Parser<ProtoBuf$Type$Argument> PARSER = new AbstractParser<ProtoBuf$Type$Argument>() {
        public ProtoBuf$Type$Argument parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return new ProtoBuf$Type$Argument(codedInputStream, extensionRegistryLite);
        }
    };
    private static final ProtoBuf$Type$Argument defaultInstance = new ProtoBuf$Type$Argument(true);
    private int bitField0_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private Projection projection_;
    private int typeId_;
    private ProtoBuf$Type type_;
    private final ByteString unknownFields;

    public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<ProtoBuf$Type$Argument, Builder> implements ProtoBuf$Type$ArgumentOrBuilder {
        private int bitField0_;
        private Projection projection_ = Projection.INV;
        private int typeId_;
        private ProtoBuf$Type type_ = ProtoBuf$Type.getDefaultInstance();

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

        public ProtoBuf$Type$Argument getDefaultInstanceForType() {
            return ProtoBuf$Type$Argument.getDefaultInstance();
        }

        public ProtoBuf$Type$Argument build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$Type$Argument buildPartial() {
            ProtoBuf$Type$Argument protoBuf$Type$Argument = new ProtoBuf$Type$Argument((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
            int i = this.bitField0_;
            int i2 = 1;
            if ((i & 1) != 1) {
                i2 = 0;
            }
            protoBuf$Type$Argument.projection_ = this.projection_;
            if ((i & 2) == 2) {
                i2 |= 2;
            }
            protoBuf$Type$Argument.type_ = this.type_;
            if ((i & 4) == 4) {
                i2 |= 4;
            }
            protoBuf$Type$Argument.typeId_ = this.typeId_;
            protoBuf$Type$Argument.bitField0_ = i2;
            return protoBuf$Type$Argument;
        }

        public Builder mergeFrom(ProtoBuf$Type$Argument protoBuf$Type$Argument) {
            if (protoBuf$Type$Argument == ProtoBuf$Type$Argument.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$Type$Argument.hasProjection()) {
                setProjection(protoBuf$Type$Argument.getProjection());
            }
            if (protoBuf$Type$Argument.hasType()) {
                mergeType(protoBuf$Type$Argument.getType());
            }
            if (protoBuf$Type$Argument.hasTypeId()) {
                setTypeId(protoBuf$Type$Argument.getTypeId());
            }
            setUnknownFields(getUnknownFields().concat(protoBuf$Type$Argument.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            return !hasType() || getType().isInitialized();
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$Type$Argument protoBuf$Type$Argument;
            ProtoBuf$Type$Argument protoBuf$Type$Argument2 = null;
            try {
                ProtoBuf$Type$Argument protoBuf$Type$Argument3 = (ProtoBuf$Type$Argument) ProtoBuf$Type$Argument.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$Type$Argument3 != null) {
                    mergeFrom(protoBuf$Type$Argument3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$Type$Argument = (ProtoBuf$Type$Argument) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$Type$Argument2 = protoBuf$Type$Argument;
            }
            if (protoBuf$Type$Argument2 != null) {
                mergeFrom(protoBuf$Type$Argument2);
            }
            throw codedInputStream2;
        }

        public Builder setProjection(Projection projection) {
            if (projection != null) {
                this.bitField0_ |= 1;
                this.projection_ = projection;
                return this;
            }
            throw new NullPointerException();
        }

        public boolean hasType() {
            return (this.bitField0_ & 2) == 2;
        }

        public ProtoBuf$Type getType() {
            return this.type_;
        }

        public Builder mergeType(ProtoBuf$Type protoBuf$Type) {
            if ((this.bitField0_ & 2) != 2 || this.type_ == ProtoBuf$Type.getDefaultInstance()) {
                this.type_ = protoBuf$Type;
            } else {
                this.type_ = ProtoBuf$Type.newBuilder(this.type_).mergeFrom(protoBuf$Type).buildPartial();
            }
            this.bitField0_ |= 2;
            return this;
        }

        public Builder setTypeId(int i) {
            this.bitField0_ |= 4;
            this.typeId_ = i;
            return this;
        }
    }

    public enum Projection implements EnumLite {
        IN(0, 0),
        OUT(1, 1),
        INV(2, 2),
        STAR(3, 3);
        
        private static EnumLiteMap<Projection> internalValueMap;
        private final int value;

        static {
            internalValueMap = new EnumLiteMap<Projection>() {
                public Projection findValueByNumber(int i) {
                    return Projection.valueOf(i);
                }
            };
        }

        public final int getNumber() {
            return this.value;
        }

        public static Projection valueOf(int i) {
            if (i == 0) {
                return IN;
            }
            if (i == 1) {
                return OUT;
            }
            if (i != 2) {
                return i != 3 ? 0 : STAR;
            } else {
                return INV;
            }
        }

        private Projection(int i, int i2) {
            this.value = i2;
        }
    }

    private ProtoBuf$Type$Argument(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = builder.getUnknownFields();
    }

    private ProtoBuf$Type$Argument(boolean z) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$Type$Argument getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$Type$Argument getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$Type$Argument(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r8, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r9) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r7.<init>();
        r0 = -1;
        r7.memoizedIsInitialized = r0;
        r7.memoizedSerializedSize = r0;
        r7.initFields();
        r0 = kotlin.reflect.jvm.internal.impl.protobuf.ByteString.newOutput();
        r1 = 1;
        r2 = kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream.newInstance(r0, r1);
        r3 = 0;
    L_0x0015:
        if (r3 != 0) goto L_0x00af;
    L_0x0017:
        r4 = r8.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        if (r4 == 0) goto L_0x0080;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x001d:
        r5 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        if (r4 == r5) goto L_0x0067;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x0021:
        r5 = 18;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        if (r4 == r5) goto L_0x003d;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x0025:
        r5 = 24;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        if (r4 == r5) goto L_0x0030;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x0029:
        r4 = r7.parseUnknownField(r8, r2, r9, r4);	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        if (r4 != 0) goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x002f:
        goto L_0x0080;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x0030:
        r4 = r7.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r4 = r4 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r7.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r4 = r8.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r7.typeId_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x003d:
        r4 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r5 = r7.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r6 = 2;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r5 = r5 & r6;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        if (r5 != r6) goto L_0x004a;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x0044:
        r4 = r7.type_;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r4 = r4.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x004a:
        r5 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r5 = r8.readMessage(r5, r9);	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r5 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r5;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r7.type_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        if (r4 == 0) goto L_0x0061;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x0056:
        r5 = r7.type_;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r4.mergeFrom(r5);	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r4 = r4.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r7.type_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x0061:
        r4 = r7.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r4 = r4 | r6;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r7.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x0067:
        r5 = r8.readEnum();	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.Projection.valueOf(r5);	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        if (r6 != 0) goto L_0x0078;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x0071:
        r2.writeRawVarint32(r4);	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r2.writeRawVarint32(r5);	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
    L_0x0078:
        r4 = r7.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r4 = r4 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r7.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        r7.projection_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0093, IOException -> 0x0084 }
        goto L_0x0015;
    L_0x0080:
        r3 = 1;
        goto L_0x0015;
    L_0x0082:
        r8 = move-exception;
        goto L_0x0099;
    L_0x0084:
        r8 = move-exception;
        r9 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x0082 }
        r8 = r8.getMessage();	 Catch:{ all -> 0x0082 }
        r9.<init>(r8);	 Catch:{ all -> 0x0082 }
        r8 = r9.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0082 }
        throw r8;	 Catch:{ all -> 0x0082 }
    L_0x0093:
        r8 = move-exception;	 Catch:{ all -> 0x0082 }
        r8 = r8.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0082 }
        throw r8;	 Catch:{ all -> 0x0082 }
    L_0x0099:
        r2.flush();	 Catch:{ IOException -> 0x009c, all -> 0x00a3 }
    L_0x009c:
        r9 = r0.toByteString();
        r7.unknownFields = r9;
        goto L_0x00ab;
    L_0x00a3:
        r8 = move-exception;
        r9 = r0.toByteString();
        r7.unknownFields = r9;
        throw r8;
    L_0x00ab:
        r7.makeExtensionsImmutable();
        throw r8;
    L_0x00af:
        r2.flush();	 Catch:{ IOException -> 0x00b2, all -> 0x00b9 }
    L_0x00b2:
        r8 = r0.toByteString();
        r7.unknownFields = r8;
        goto L_0x00c1;
    L_0x00b9:
        r8 = move-exception;
        r9 = r0.toByteString();
        r7.unknownFields = r9;
        throw r8;
    L_0x00c1:
        r7.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$Type$Argument> getParserForType() {
        return PARSER;
    }

    public boolean hasProjection() {
        return (this.bitField0_ & 1) == 1;
    }

    public Projection getProjection() {
        return this.projection_;
    }

    public boolean hasType() {
        return (this.bitField0_ & 2) == 2;
    }

    public ProtoBuf$Type getType() {
        return this.type_;
    }

    public boolean hasTypeId() {
        return (this.bitField0_ & 4) == 4;
    }

    public int getTypeId() {
        return this.typeId_;
    }

    private void initFields() {
        this.projection_ = Projection.INV;
        this.type_ = ProtoBuf$Type.getDefaultInstance();
        this.typeId_ = 0;
    }

    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == (byte) 1) {
            return true;
        }
        if (b == (byte) 0) {
            return false;
        }
        if (!hasType() || getType().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.writeEnum(1, this.projection_.getNumber());
        }
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.writeMessage(2, this.type_);
        }
        if ((this.bitField0_ & 4) == 4) {
            codedOutputStream.writeInt32(3, this.typeId_);
        }
        codedOutputStream.writeRawBytes(this.unknownFields);
    }

    public int getSerializedSize() {
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        i = 0;
        if ((this.bitField0_ & 1) == 1) {
            i = 0 + CodedOutputStream.computeEnumSize(1, this.projection_.getNumber());
        }
        if ((this.bitField0_ & 2) == 2) {
            i += CodedOutputStream.computeMessageSize(2, this.type_);
        }
        if ((this.bitField0_ & 4) == 4) {
            i += CodedOutputStream.computeInt32Size(3, this.typeId_);
        }
        i += this.unknownFields.size();
        this.memoizedSerializedSize = i;
        return i;
    }

    public static Builder newBuilder() {
        return Builder.create();
    }

    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Builder newBuilder(ProtoBuf$Type$Argument protoBuf$Type$Argument) {
        return newBuilder().mergeFrom(protoBuf$Type$Argument);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
