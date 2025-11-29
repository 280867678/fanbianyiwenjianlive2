package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessageOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLiteMap;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLiteOrBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.ProtocolStringList;

public final class ProtoBuf {

    public interface AnnotationOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class Annotation extends GeneratedMessageLite implements AnnotationOrBuilder {
        public static Parser<Annotation> PARSER = new AbstractParser<Annotation>() {
            public Annotation parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Annotation(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Annotation defaultInstance = new Annotation(true);
        private List<Argument> argument_;
        private int bitField0_;
        private int id_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private final ByteString unknownFields;

        public interface ArgumentOrBuilder extends MessageLiteOrBuilder {
        }

        public static final class Argument extends GeneratedMessageLite implements ArgumentOrBuilder {
            public static Parser<Argument> PARSER = new AbstractParser<Argument>() {
                public Argument parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new Argument(codedInputStream, extensionRegistryLite);
                }
            };
            private static final Argument defaultInstance = new Argument(true);
            private int bitField0_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private int nameId_;
            private final ByteString unknownFields;
            private Value value_;

            public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<Argument, Builder> implements ArgumentOrBuilder {
                private int bitField0_;
                private int nameId_;
                private Value value_ = Value.getDefaultInstance();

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

                public Argument getDefaultInstanceForType() {
                    return Argument.getDefaultInstance();
                }

                public Argument build() {
                    MessageLite buildPartial = buildPartial();
                    if (buildPartial.isInitialized()) {
                        return buildPartial;
                    }
                    throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
                }

                public Argument buildPartial() {
                    Argument argument = new Argument((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                    int i = this.bitField0_;
                    int i2 = 1;
                    if ((i & 1) != 1) {
                        i2 = 0;
                    }
                    argument.nameId_ = this.nameId_;
                    if ((i & 2) == 2) {
                        i2 |= 2;
                    }
                    argument.value_ = this.value_;
                    argument.bitField0_ = i2;
                    return argument;
                }

                public Builder mergeFrom(Argument argument) {
                    if (argument == Argument.getDefaultInstance()) {
                        return this;
                    }
                    if (argument.hasNameId()) {
                        setNameId(argument.getNameId());
                    }
                    if (argument.hasValue()) {
                        mergeValue(argument.getValue());
                    }
                    setUnknownFields(getUnknownFields().concat(argument.unknownFields));
                    return this;
                }

                public final boolean isInitialized() {
                    if (hasNameId() && hasValue() && getValue().isInitialized()) {
                        return true;
                    }
                    return false;
                }

                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    Argument argument;
                    Argument argument2 = null;
                    try {
                        Argument argument3 = (Argument) Argument.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (argument3 != null) {
                            mergeFrom(argument3);
                        }
                        return this;
                    } catch (CodedInputStream codedInputStream2) {
                        argument = (Argument) codedInputStream2.getUnfinishedMessage();
                        throw codedInputStream2;
                    } catch (Throwable th) {
                        codedInputStream2 = th;
                        argument2 = argument;
                    }
                    if (argument2 != null) {
                        mergeFrom(argument2);
                    }
                    throw codedInputStream2;
                }

                public boolean hasNameId() {
                    return (this.bitField0_ & 1) == 1;
                }

                public Builder setNameId(int i) {
                    this.bitField0_ |= 1;
                    this.nameId_ = i;
                    return this;
                }

                public boolean hasValue() {
                    return (this.bitField0_ & 2) == 2;
                }

                public Value getValue() {
                    return this.value_;
                }

                public Builder mergeValue(Value value) {
                    if ((this.bitField0_ & 2) != 2 || this.value_ == Value.getDefaultInstance()) {
                        this.value_ = value;
                    } else {
                        this.value_ = Value.newBuilder(this.value_).mergeFrom(value).buildPartial();
                    }
                    this.bitField0_ |= 2;
                    return this;
                }
            }

            public interface ValueOrBuilder extends MessageLiteOrBuilder {
            }

            public static final class Value extends GeneratedMessageLite implements ValueOrBuilder {
                public static Parser<Value> PARSER = new AbstractParser<Value>() {
                    public Value parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                        return new Value(codedInputStream, extensionRegistryLite);
                    }
                };
                private static final Value defaultInstance = new Value(true);
                private Annotation annotation_;
                private int arrayDimensionCount_;
                private List<Value> arrayElement_;
                private int bitField0_;
                private int classId_;
                private double doubleValue_;
                private int enumValueId_;
                private int flags_;
                private float floatValue_;
                private long intValue_;
                private byte memoizedIsInitialized;
                private int memoizedSerializedSize;
                private int stringValue_;
                private Type type_;
                private final ByteString unknownFields;

                public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<Value, Builder> implements ValueOrBuilder {
                    private Annotation annotation_ = Annotation.getDefaultInstance();
                    private int arrayDimensionCount_;
                    private List<Value> arrayElement_ = Collections.emptyList();
                    private int bitField0_;
                    private int classId_;
                    private double doubleValue_;
                    private int enumValueId_;
                    private int flags_;
                    private float floatValue_;
                    private long intValue_;
                    private int stringValue_;
                    private Type type_ = Type.BYTE;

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

                    public Value getDefaultInstanceForType() {
                        return Value.getDefaultInstance();
                    }

                    public Value build() {
                        MessageLite buildPartial = buildPartial();
                        if (buildPartial.isInitialized()) {
                            return buildPartial;
                        }
                        throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
                    }

                    public Value buildPartial() {
                        Value value = new Value((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                        int i = this.bitField0_;
                        int i2 = 1;
                        if ((i & 1) != 1) {
                            i2 = 0;
                        }
                        value.type_ = this.type_;
                        if ((i & 2) == 2) {
                            i2 |= 2;
                        }
                        value.intValue_ = this.intValue_;
                        if ((i & 4) == 4) {
                            i2 |= 4;
                        }
                        value.floatValue_ = this.floatValue_;
                        if ((i & 8) == 8) {
                            i2 |= 8;
                        }
                        value.doubleValue_ = this.doubleValue_;
                        if ((i & 16) == 16) {
                            i2 |= 16;
                        }
                        value.stringValue_ = this.stringValue_;
                        if ((i & 32) == 32) {
                            i2 |= 32;
                        }
                        value.classId_ = this.classId_;
                        if ((i & 64) == 64) {
                            i2 |= 64;
                        }
                        value.enumValueId_ = this.enumValueId_;
                        if ((i & 128) == 128) {
                            i2 |= 128;
                        }
                        value.annotation_ = this.annotation_;
                        if ((this.bitField0_ & 256) == 256) {
                            this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                            this.bitField0_ &= -257;
                        }
                        value.arrayElement_ = this.arrayElement_;
                        if ((i & 512) == 512) {
                            i2 |= 256;
                        }
                        value.arrayDimensionCount_ = this.arrayDimensionCount_;
                        if ((i & 1024) == 1024) {
                            i2 |= 512;
                        }
                        value.flags_ = this.flags_;
                        value.bitField0_ = i2;
                        return value;
                    }

                    public Builder mergeFrom(Value value) {
                        if (value == Value.getDefaultInstance()) {
                            return this;
                        }
                        if (value.hasType()) {
                            setType(value.getType());
                        }
                        if (value.hasIntValue()) {
                            setIntValue(value.getIntValue());
                        }
                        if (value.hasFloatValue()) {
                            setFloatValue(value.getFloatValue());
                        }
                        if (value.hasDoubleValue()) {
                            setDoubleValue(value.getDoubleValue());
                        }
                        if (value.hasStringValue()) {
                            setStringValue(value.getStringValue());
                        }
                        if (value.hasClassId()) {
                            setClassId(value.getClassId());
                        }
                        if (value.hasEnumValueId()) {
                            setEnumValueId(value.getEnumValueId());
                        }
                        if (value.hasAnnotation()) {
                            mergeAnnotation(value.getAnnotation());
                        }
                        if (!value.arrayElement_.isEmpty()) {
                            if (this.arrayElement_.isEmpty()) {
                                this.arrayElement_ = value.arrayElement_;
                                this.bitField0_ &= -257;
                            } else {
                                ensureArrayElementIsMutable();
                                this.arrayElement_.addAll(value.arrayElement_);
                            }
                        }
                        if (value.hasArrayDimensionCount()) {
                            setArrayDimensionCount(value.getArrayDimensionCount());
                        }
                        if (value.hasFlags()) {
                            setFlags(value.getFlags());
                        }
                        setUnknownFields(getUnknownFields().concat(value.unknownFields));
                        return this;
                    }

                    public final boolean isInitialized() {
                        if (hasAnnotation() && !getAnnotation().isInitialized()) {
                            return false;
                        }
                        for (int i = 0; i < getArrayElementCount(); i++) {
                            if (!getArrayElement(i).isInitialized()) {
                                return false;
                            }
                        }
                        return true;
                    }

                    public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                        Value value;
                        Value value2 = null;
                        try {
                            Value value3 = (Value) Value.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                            if (value3 != null) {
                                mergeFrom(value3);
                            }
                            return this;
                        } catch (CodedInputStream codedInputStream2) {
                            value = (Value) codedInputStream2.getUnfinishedMessage();
                            throw codedInputStream2;
                        } catch (Throwable th) {
                            codedInputStream2 = th;
                            value2 = value;
                        }
                        if (value2 != null) {
                            mergeFrom(value2);
                        }
                        throw codedInputStream2;
                    }

                    public Builder setType(Type type) {
                        if (type != null) {
                            this.bitField0_ |= 1;
                            this.type_ = type;
                            return this;
                        }
                        throw new NullPointerException();
                    }

                    public Builder setIntValue(long j) {
                        this.bitField0_ |= 2;
                        this.intValue_ = j;
                        return this;
                    }

                    public Builder setFloatValue(float f) {
                        this.bitField0_ |= 4;
                        this.floatValue_ = f;
                        return this;
                    }

                    public Builder setDoubleValue(double d) {
                        this.bitField0_ |= 8;
                        this.doubleValue_ = d;
                        return this;
                    }

                    public Builder setStringValue(int i) {
                        this.bitField0_ |= 16;
                        this.stringValue_ = i;
                        return this;
                    }

                    public Builder setClassId(int i) {
                        this.bitField0_ |= 32;
                        this.classId_ = i;
                        return this;
                    }

                    public Builder setEnumValueId(int i) {
                        this.bitField0_ |= 64;
                        this.enumValueId_ = i;
                        return this;
                    }

                    public boolean hasAnnotation() {
                        return (this.bitField0_ & 128) == 128;
                    }

                    public Annotation getAnnotation() {
                        return this.annotation_;
                    }

                    public Builder mergeAnnotation(Annotation annotation) {
                        if ((this.bitField0_ & 128) != 128 || this.annotation_ == Annotation.getDefaultInstance()) {
                            this.annotation_ = annotation;
                        } else {
                            this.annotation_ = Annotation.newBuilder(this.annotation_).mergeFrom(annotation).buildPartial();
                        }
                        this.bitField0_ |= 128;
                        return this;
                    }

                    private void ensureArrayElementIsMutable() {
                        if ((this.bitField0_ & 256) != 256) {
                            this.arrayElement_ = new ArrayList(this.arrayElement_);
                            this.bitField0_ |= 256;
                        }
                    }

                    public int getArrayElementCount() {
                        return this.arrayElement_.size();
                    }

                    public Value getArrayElement(int i) {
                        return (Value) this.arrayElement_.get(i);
                    }

                    public Builder setArrayDimensionCount(int i) {
                        this.bitField0_ |= 512;
                        this.arrayDimensionCount_ = i;
                        return this;
                    }

                    public Builder setFlags(int i) {
                        this.bitField0_ |= 1024;
                        this.flags_ = i;
                        return this;
                    }
                }

                public enum Type implements EnumLite {
                    BYTE(0, 0),
                    CHAR(1, 1),
                    SHORT(2, 2),
                    INT(3, 3),
                    LONG(4, 4),
                    FLOAT(5, 5),
                    DOUBLE(6, 6),
                    BOOLEAN(7, 7),
                    STRING(8, 8),
                    CLASS(9, 9),
                    ENUM(10, 10),
                    ANNOTATION(11, 11),
                    ARRAY(12, 12);
                    
                    private static EnumLiteMap<Type> internalValueMap;
                    private final int value;

                    static {
                        internalValueMap = new EnumLiteMap<Type>() {
                            public Type findValueByNumber(int i) {
                                return Type.valueOf(i);
                            }
                        };
                    }

                    public final int getNumber() {
                        return this.value;
                    }

                    public static Type valueOf(int i) {
                        switch (i) {
                            case 0:
                                return BYTE;
                            case 1:
                                return CHAR;
                            case 2:
                                return SHORT;
                            case 3:
                                return INT;
                            case 4:
                                return LONG;
                            case 5:
                                return FLOAT;
                            case 6:
                                return DOUBLE;
                            case 7:
                                return BOOLEAN;
                            case 8:
                                return STRING;
                            case 9:
                                return CLASS;
                            case 10:
                                return ENUM;
                            case 11:
                                return ANNOTATION;
                            case 12:
                                return ARRAY;
                            default:
                                return 0;
                        }
                    }

                    private Type(int i, int i2) {
                        this.value = i2;
                    }
                }

                private Value(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
                    super(builder);
                    this.memoizedIsInitialized = (byte) -1;
                    this.memoizedSerializedSize = -1;
                    this.unknownFields = builder.getUnknownFields();
                }

                private Value(boolean z) {
                    this.memoizedIsInitialized = (byte) -1;
                    this.memoizedSerializedSize = -1;
                    this.unknownFields = ByteString.EMPTY;
                }

                public static Value getDefaultInstance() {
                    return defaultInstance;
                }

                public Value getDefaultInstanceForType() {
                    return defaultInstance;
                }

                private Value(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r10, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r11) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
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
                    r4 = 0;
                L_0x0016:
                    r5 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
                    if (r3 != 0) goto L_0x0131;
                L_0x001a:
                    r6 = r10.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    switch(r6) {
                        case 0: goto L_0x00f2;
                        case 8: goto L_0x00d7;
                        case 16: goto L_0x00c9;
                        case 29: goto L_0x00bb;
                        case 33: goto L_0x00ad;
                        case 40: goto L_0x009f;
                        case 48: goto L_0x0091;
                        case 56: goto L_0x0084;
                        case 66: goto L_0x0059;
                        case 74: goto L_0x0040;
                        case 80: goto L_0x0033;
                        case 88: goto L_0x0027;
                        default: goto L_0x0021;
                    };	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x0021:
                    r5 = r9.parseUnknownField(r10, r2, r11, r6);	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x00f5;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x0027:
                    r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6 | r5;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r10.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.arrayDimensionCount_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x0033:
                    r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6 | 512;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r10.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.flags_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x0040:
                    r6 = r4 & 256;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    if (r6 == r5) goto L_0x004d;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x0044:
                    r6 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.arrayElement_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r4 = r4 | 256;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x004d:
                    r6 = r9.arrayElement_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r7 = PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r7 = r10.readMessage(r7, r11);	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6.add(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x0059:
                    r6 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r7 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r8 = 128; // 0x80 float:1.794E-43 double:6.32E-322;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r7 = r7 & r8;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    if (r7 != r8) goto L_0x0067;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x0061:
                    r6 = r9.annotation_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x0067:
                    r7 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r7 = r10.readMessage(r7, r11);	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r7 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation) r7;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.annotation_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    if (r6 == 0) goto L_0x007e;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x0073:
                    r7 = r9.annotation_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6.mergeFrom(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.annotation_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x007e:
                    r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6 | r8;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x0084:
                    r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6 | 64;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r10.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.enumValueId_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x0091:
                    r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6 | 32;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r10.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.classId_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x009f:
                    r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6 | 16;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r10.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.stringValue_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x00ad:
                    r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6 | 8;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r10.readDouble();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.doubleValue_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x00bb:
                    r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r10.readFloat();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.floatValue_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x00c9:
                    r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r10.readSInt64();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.intValue_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x00d7:
                    r7 = r10.readEnum();	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.Type.valueOf(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    if (r8 != 0) goto L_0x00e9;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x00e1:
                    r2.writeRawVarint32(r6);	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r2.writeRawVarint32(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                L_0x00e9:
                    r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r6 = r6 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    r9.type_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x0109, IOException -> 0x00fa }
                    goto L_0x0016;
                L_0x00f2:
                    r3 = 1;
                    goto L_0x0016;
                L_0x00f5:
                    if (r5 != 0) goto L_0x0016;
                L_0x00f7:
                    goto L_0x00f2;
                L_0x00f8:
                    r10 = move-exception;
                    goto L_0x010f;
                L_0x00fa:
                    r10 = move-exception;
                    r11 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x00f8 }
                    r10 = r10.getMessage();	 Catch:{ all -> 0x00f8 }
                    r11.<init>(r10);	 Catch:{ all -> 0x00f8 }
                    r10 = r11.setUnfinishedMessage(r9);	 Catch:{ all -> 0x00f8 }
                    throw r10;	 Catch:{ all -> 0x00f8 }
                L_0x0109:
                    r10 = move-exception;	 Catch:{ all -> 0x00f8 }
                    r10 = r10.setUnfinishedMessage(r9);	 Catch:{ all -> 0x00f8 }
                    throw r10;	 Catch:{ all -> 0x00f8 }
                L_0x010f:
                    r11 = r4 & 256;
                    if (r11 != r5) goto L_0x011b;
                L_0x0113:
                    r11 = r9.arrayElement_;
                    r11 = java.util.Collections.unmodifiableList(r11);
                    r9.arrayElement_ = r11;
                L_0x011b:
                    r2.flush();	 Catch:{ IOException -> 0x011e, all -> 0x0125 }
                L_0x011e:
                    r11 = r0.toByteString();
                    r9.unknownFields = r11;
                    goto L_0x012d;
                L_0x0125:
                    r10 = move-exception;
                    r11 = r0.toByteString();
                    r9.unknownFields = r11;
                    throw r10;
                L_0x012d:
                    r9.makeExtensionsImmutable();
                    throw r10;
                L_0x0131:
                    r10 = r4 & 256;
                    if (r10 != r5) goto L_0x013d;
                L_0x0135:
                    r10 = r9.arrayElement_;
                    r10 = java.util.Collections.unmodifiableList(r10);
                    r9.arrayElement_ = r10;
                L_0x013d:
                    r2.flush();	 Catch:{ IOException -> 0x0140, all -> 0x0147 }
                L_0x0140:
                    r10 = r0.toByteString();
                    r9.unknownFields = r10;
                    goto L_0x014f;
                L_0x0147:
                    r10 = move-exception;
                    r11 = r0.toByteString();
                    r9.unknownFields = r11;
                    throw r10;
                L_0x014f:
                    r9.makeExtensionsImmutable();
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
                }

                static {
                    defaultInstance.initFields();
                }

                public Parser<Value> getParserForType() {
                    return PARSER;
                }

                public boolean hasType() {
                    return (this.bitField0_ & 1) == 1;
                }

                public Type getType() {
                    return this.type_;
                }

                public boolean hasIntValue() {
                    return (this.bitField0_ & 2) == 2;
                }

                public long getIntValue() {
                    return this.intValue_;
                }

                public boolean hasFloatValue() {
                    return (this.bitField0_ & 4) == 4;
                }

                public float getFloatValue() {
                    return this.floatValue_;
                }

                public boolean hasDoubleValue() {
                    return (this.bitField0_ & 8) == 8;
                }

                public double getDoubleValue() {
                    return this.doubleValue_;
                }

                public boolean hasStringValue() {
                    return (this.bitField0_ & 16) == 16;
                }

                public int getStringValue() {
                    return this.stringValue_;
                }

                public boolean hasClassId() {
                    return (this.bitField0_ & 32) == 32;
                }

                public int getClassId() {
                    return this.classId_;
                }

                public boolean hasEnumValueId() {
                    return (this.bitField0_ & 64) == 64;
                }

                public int getEnumValueId() {
                    return this.enumValueId_;
                }

                public boolean hasAnnotation() {
                    return (this.bitField0_ & 128) == 128;
                }

                public Annotation getAnnotation() {
                    return this.annotation_;
                }

                public List<Value> getArrayElementList() {
                    return this.arrayElement_;
                }

                public int getArrayElementCount() {
                    return this.arrayElement_.size();
                }

                public Value getArrayElement(int i) {
                    return (Value) this.arrayElement_.get(i);
                }

                public boolean hasArrayDimensionCount() {
                    return (this.bitField0_ & 256) == 256;
                }

                public int getArrayDimensionCount() {
                    return this.arrayDimensionCount_;
                }

                public boolean hasFlags() {
                    return (this.bitField0_ & 512) == 512;
                }

                public int getFlags() {
                    return this.flags_;
                }

                private void initFields() {
                    this.type_ = Type.BYTE;
                    this.intValue_ = 0;
                    this.floatValue_ = 0.0f;
                    this.doubleValue_ = 0.0d;
                    this.stringValue_ = 0;
                    this.classId_ = 0;
                    this.enumValueId_ = 0;
                    this.annotation_ = Annotation.getDefaultInstance();
                    this.arrayElement_ = Collections.emptyList();
                    this.arrayDimensionCount_ = 0;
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
                    if (!hasAnnotation() || getAnnotation().isInitialized()) {
                        int i = 0;
                        while (i < getArrayElementCount()) {
                            if (getArrayElement(i).isInitialized()) {
                                i++;
                            } else {
                                this.memoizedIsInitialized = (byte) 0;
                                return false;
                            }
                        }
                        this.memoizedIsInitialized = (byte) 1;
                        return true;
                    }
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }

                public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                    getSerializedSize();
                    if ((this.bitField0_ & 1) == 1) {
                        codedOutputStream.writeEnum(1, this.type_.getNumber());
                    }
                    if ((this.bitField0_ & 2) == 2) {
                        codedOutputStream.writeSInt64(2, this.intValue_);
                    }
                    if ((this.bitField0_ & 4) == 4) {
                        codedOutputStream.writeFloat(3, this.floatValue_);
                    }
                    if ((this.bitField0_ & 8) == 8) {
                        codedOutputStream.writeDouble(4, this.doubleValue_);
                    }
                    if ((this.bitField0_ & 16) == 16) {
                        codedOutputStream.writeInt32(5, this.stringValue_);
                    }
                    if ((this.bitField0_ & 32) == 32) {
                        codedOutputStream.writeInt32(6, this.classId_);
                    }
                    if ((this.bitField0_ & 64) == 64) {
                        codedOutputStream.writeInt32(7, this.enumValueId_);
                    }
                    if ((this.bitField0_ & 128) == 128) {
                        codedOutputStream.writeMessage(8, this.annotation_);
                    }
                    for (int i = 0; i < this.arrayElement_.size(); i++) {
                        codedOutputStream.writeMessage(9, (MessageLite) this.arrayElement_.get(i));
                    }
                    if ((this.bitField0_ & 512) == 512) {
                        codedOutputStream.writeInt32(10, this.flags_);
                    }
                    if ((this.bitField0_ & 256) == 256) {
                        codedOutputStream.writeInt32(11, this.arrayDimensionCount_);
                    }
                    codedOutputStream.writeRawBytes(this.unknownFields);
                }

                public int getSerializedSize() {
                    int i = this.memoizedSerializedSize;
                    if (i != -1) {
                        return i;
                    }
                    int i2 = 0;
                    i = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeEnumSize(1, this.type_.getNumber()) + 0 : 0;
                    if ((this.bitField0_ & 2) == 2) {
                        i += CodedOutputStream.computeSInt64Size(2, this.intValue_);
                    }
                    if ((this.bitField0_ & 4) == 4) {
                        i += CodedOutputStream.computeFloatSize(3, this.floatValue_);
                    }
                    if ((this.bitField0_ & 8) == 8) {
                        i += CodedOutputStream.computeDoubleSize(4, this.doubleValue_);
                    }
                    if ((this.bitField0_ & 16) == 16) {
                        i += CodedOutputStream.computeInt32Size(5, this.stringValue_);
                    }
                    if ((this.bitField0_ & 32) == 32) {
                        i += CodedOutputStream.computeInt32Size(6, this.classId_);
                    }
                    if ((this.bitField0_ & 64) == 64) {
                        i += CodedOutputStream.computeInt32Size(7, this.enumValueId_);
                    }
                    if ((this.bitField0_ & 128) == 128) {
                        i += CodedOutputStream.computeMessageSize(8, this.annotation_);
                    }
                    while (i2 < this.arrayElement_.size()) {
                        i += CodedOutputStream.computeMessageSize(9, (MessageLite) this.arrayElement_.get(i2));
                        i2++;
                    }
                    if ((this.bitField0_ & 512) == 512) {
                        i += CodedOutputStream.computeInt32Size(10, this.flags_);
                    }
                    if ((this.bitField0_ & 256) == 256) {
                        i += CodedOutputStream.computeInt32Size(11, this.arrayDimensionCount_);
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

                public static Builder newBuilder(Value value) {
                    return newBuilder().mergeFrom(value);
                }

                public Builder toBuilder() {
                    return newBuilder(this);
                }
            }

            private Argument(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }

            private Argument(boolean z) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }

            public static Argument getDefaultInstance() {
                return defaultInstance;
            }

            public Argument getDefaultInstanceForType() {
                return defaultInstance;
            }

            private Argument(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r8, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r9) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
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
                if (r3 != 0) goto L_0x0091;
            L_0x0017:
                r4 = r8.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                if (r4 == 0) goto L_0x0062;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
            L_0x001d:
                r5 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                if (r4 == r5) goto L_0x0056;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
            L_0x0021:
                r5 = 18;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                if (r4 == r5) goto L_0x002c;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
            L_0x0025:
                r4 = r7.parseUnknownField(r8, r2, r9, r4);	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                if (r4 != 0) goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
            L_0x002b:
                goto L_0x0062;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
            L_0x002c:
                r4 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r5 = r7.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r6 = 2;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r5 = r5 & r6;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                if (r5 != r6) goto L_0x0039;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
            L_0x0033:
                r4 = r7.value_;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r4 = r4.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
            L_0x0039:
                r5 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r5 = r8.readMessage(r5, r9);	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r5 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.Value) r5;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r7.value_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                if (r4 == 0) goto L_0x0050;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
            L_0x0045:
                r5 = r7.value_;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r4.mergeFrom(r5);	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r4 = r4.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r7.value_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
            L_0x0050:
                r4 = r7.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r4 = r4 | r6;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r7.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
            L_0x0056:
                r4 = r7.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r4 = r4 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r7.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r4 = r8.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                r7.nameId_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0075, IOException -> 0x0066 }
                goto L_0x0015;
            L_0x0062:
                r3 = 1;
                goto L_0x0015;
            L_0x0064:
                r8 = move-exception;
                goto L_0x007b;
            L_0x0066:
                r8 = move-exception;
                r9 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x0064 }
                r8 = r8.getMessage();	 Catch:{ all -> 0x0064 }
                r9.<init>(r8);	 Catch:{ all -> 0x0064 }
                r8 = r9.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0064 }
                throw r8;	 Catch:{ all -> 0x0064 }
            L_0x0075:
                r8 = move-exception;	 Catch:{ all -> 0x0064 }
                r8 = r8.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0064 }
                throw r8;	 Catch:{ all -> 0x0064 }
            L_0x007b:
                r2.flush();	 Catch:{ IOException -> 0x007e, all -> 0x0085 }
            L_0x007e:
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                goto L_0x008d;
            L_0x0085:
                r8 = move-exception;
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                throw r8;
            L_0x008d:
                r7.makeExtensionsImmutable();
                throw r8;
            L_0x0091:
                r2.flush();	 Catch:{ IOException -> 0x0094, all -> 0x009b }
            L_0x0094:
                r8 = r0.toByteString();
                r7.unknownFields = r8;
                goto L_0x00a3;
            L_0x009b:
                r8 = move-exception;
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                throw r8;
            L_0x00a3:
                r7.makeExtensionsImmutable();
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
            }

            static {
                defaultInstance.initFields();
            }

            public Parser<Argument> getParserForType() {
                return PARSER;
            }

            public boolean hasNameId() {
                return (this.bitField0_ & 1) == 1;
            }

            public int getNameId() {
                return this.nameId_;
            }

            public boolean hasValue() {
                return (this.bitField0_ & 2) == 2;
            }

            public Value getValue() {
                return this.value_;
            }

            private void initFields() {
                this.nameId_ = 0;
                this.value_ = Value.getDefaultInstance();
            }

            public final boolean isInitialized() {
                byte b = this.memoizedIsInitialized;
                if (b == (byte) 1) {
                    return true;
                }
                if (b == (byte) 0) {
                    return false;
                }
                if (!hasNameId()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                } else if (!hasValue()) {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                } else if (getValue().isInitialized()) {
                    this.memoizedIsInitialized = (byte) 1;
                    return true;
                } else {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }

            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.writeInt32(1, this.nameId_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.writeMessage(2, this.value_);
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
                    i = 0 + CodedOutputStream.computeInt32Size(1, this.nameId_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    i += CodedOutputStream.computeMessageSize(2, this.value_);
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

            public static Builder newBuilder(Argument argument) {
                return newBuilder().mergeFrom(argument);
            }

            public Builder toBuilder() {
                return newBuilder(this);
            }
        }

        public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<Annotation, Builder> implements AnnotationOrBuilder {
            private List<Argument> argument_ = Collections.emptyList();
            private int bitField0_;
            private int id_;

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

            public Annotation getDefaultInstanceForType() {
                return Annotation.getDefaultInstance();
            }

            public Annotation build() {
                MessageLite buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Annotation buildPartial() {
                Annotation annotation = new Annotation((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                int i = 1;
                if ((this.bitField0_ & 1) != 1) {
                    i = 0;
                }
                annotation.id_ = this.id_;
                if ((this.bitField0_ & 2) == 2) {
                    this.argument_ = Collections.unmodifiableList(this.argument_);
                    this.bitField0_ &= -3;
                }
                annotation.argument_ = this.argument_;
                annotation.bitField0_ = i;
                return annotation;
            }

            public Builder mergeFrom(Annotation annotation) {
                if (annotation == Annotation.getDefaultInstance()) {
                    return this;
                }
                if (annotation.hasId()) {
                    setId(annotation.getId());
                }
                if (!annotation.argument_.isEmpty()) {
                    if (this.argument_.isEmpty()) {
                        this.argument_ = annotation.argument_;
                        this.bitField0_ &= -3;
                    } else {
                        ensureArgumentIsMutable();
                        this.argument_.addAll(annotation.argument_);
                    }
                }
                setUnknownFields(getUnknownFields().concat(annotation.unknownFields));
                return this;
            }

            public final boolean isInitialized() {
                if (!hasId()) {
                    return false;
                }
                for (int i = 0; i < getArgumentCount(); i++) {
                    if (!getArgument(i).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                Annotation annotation;
                Annotation annotation2 = null;
                try {
                    Annotation annotation3 = (Annotation) Annotation.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                    if (annotation3 != null) {
                        mergeFrom(annotation3);
                    }
                    return this;
                } catch (CodedInputStream codedInputStream2) {
                    annotation = (Annotation) codedInputStream2.getUnfinishedMessage();
                    throw codedInputStream2;
                } catch (Throwable th) {
                    codedInputStream2 = th;
                    annotation2 = annotation;
                }
                if (annotation2 != null) {
                    mergeFrom(annotation2);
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

            private void ensureArgumentIsMutable() {
                if ((this.bitField0_ & 2) != 2) {
                    this.argument_ = new ArrayList(this.argument_);
                    this.bitField0_ |= 2;
                }
            }

            public int getArgumentCount() {
                return this.argument_.size();
            }

            public Argument getArgument(int i) {
                return (Argument) this.argument_.get(i);
            }
        }

        private Annotation(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private Annotation(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Annotation getDefaultInstance() {
            return defaultInstance;
        }

        public Annotation getDefaultInstanceForType() {
            return defaultInstance;
        }

        private Annotation(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r9, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r10) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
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
            r5 = 2;
            if (r3 != 0) goto L_0x008e;
        L_0x0019:
            r6 = r9.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            if (r6 == 0) goto L_0x0053;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
        L_0x001f:
            r7 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            if (r6 == r7) goto L_0x0047;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
        L_0x0023:
            r7 = 18;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            if (r6 == r7) goto L_0x002e;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
        L_0x0027:
            r5 = r8.parseUnknownField(r9, r2, r10, r6);	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            if (r5 != 0) goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
        L_0x002d:
            goto L_0x0053;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
        L_0x002e:
            r6 = r4 & 2;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            if (r6 == r5) goto L_0x003b;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
        L_0x0032:
            r6 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            r6.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            r8.argument_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            r4 = r4 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
        L_0x003b:
            r6 = r8.argument_;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            r7 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.Argument.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            r7 = r9.readMessage(r7, r10);	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            r6.add(r7);	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
        L_0x0047:
            r6 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            r6 = r6 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            r8.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            r6 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            r8.id_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0066, IOException -> 0x0057 }
            goto L_0x0016;
        L_0x0053:
            r3 = 1;
            goto L_0x0016;
        L_0x0055:
            r9 = move-exception;
            goto L_0x006c;
        L_0x0057:
            r9 = move-exception;
            r10 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x0055 }
            r9 = r9.getMessage();	 Catch:{ all -> 0x0055 }
            r10.<init>(r9);	 Catch:{ all -> 0x0055 }
            r9 = r10.setUnfinishedMessage(r8);	 Catch:{ all -> 0x0055 }
            throw r9;	 Catch:{ all -> 0x0055 }
        L_0x0066:
            r9 = move-exception;	 Catch:{ all -> 0x0055 }
            r9 = r9.setUnfinishedMessage(r8);	 Catch:{ all -> 0x0055 }
            throw r9;	 Catch:{ all -> 0x0055 }
        L_0x006c:
            r10 = r4 & 2;
            if (r10 != r5) goto L_0x0078;
        L_0x0070:
            r10 = r8.argument_;
            r10 = java.util.Collections.unmodifiableList(r10);
            r8.argument_ = r10;
        L_0x0078:
            r2.flush();	 Catch:{ IOException -> 0x007b, all -> 0x0082 }
        L_0x007b:
            r10 = r0.toByteString();
            r8.unknownFields = r10;
            goto L_0x008a;
        L_0x0082:
            r9 = move-exception;
            r10 = r0.toByteString();
            r8.unknownFields = r10;
            throw r9;
        L_0x008a:
            r8.makeExtensionsImmutable();
            throw r9;
        L_0x008e:
            r9 = r4 & 2;
            if (r9 != r5) goto L_0x009a;
        L_0x0092:
            r9 = r8.argument_;
            r9 = java.util.Collections.unmodifiableList(r9);
            r8.argument_ = r9;
        L_0x009a:
            r2.flush();	 Catch:{ IOException -> 0x009d, all -> 0x00a4 }
        L_0x009d:
            r9 = r0.toByteString();
            r8.unknownFields = r9;
            goto L_0x00ac;
        L_0x00a4:
            r9 = move-exception;
            r10 = r0.toByteString();
            r8.unknownFields = r10;
            throw r9;
        L_0x00ac:
            r8.makeExtensionsImmutable();
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
        }

        static {
            defaultInstance.initFields();
        }

        public Parser<Annotation> getParserForType() {
            return PARSER;
        }

        public boolean hasId() {
            return (this.bitField0_ & 1) == 1;
        }

        public int getId() {
            return this.id_;
        }

        public List<Argument> getArgumentList() {
            return this.argument_;
        }

        public int getArgumentCount() {
            return this.argument_.size();
        }

        public Argument getArgument(int i) {
            return (Argument) this.argument_.get(r2);
        }

        private void initFields() {
            this.id_ = 0;
            this.argument_ = Collections.emptyList();
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == (byte) 1) {
                return true;
            }
            if (b == (byte) 0) {
                return false;
            }
            if (hasId()) {
                int i = 0;
                while (i < getArgumentCount()) {
                    if (getArgument(i).isInitialized()) {
                        i++;
                    } else {
                        this.memoizedIsInitialized = (byte) 0;
                        return false;
                    }
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                r4.writeInt32(1, this.id_);
            }
            for (int i = 0; i < this.argument_.size(); i++) {
                r4.writeMessage(2, (MessageLite) this.argument_.get(i));
            }
            r4.writeRawBytes(this.unknownFields);
        }

        public int getSerializedSize() {
            int i = this.memoizedSerializedSize;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            i = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.id_) + 0 : 0;
            while (i2 < this.argument_.size()) {
                i += CodedOutputStream.computeMessageSize(2, (MessageLite) this.argument_.get(i2));
                i2++;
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

        public static Builder newBuilder(Annotation annotation) {
            return newBuilder().mergeFrom(r1);
        }

        public Builder toBuilder() {
            return newBuilder(this);
        }
    }

    public interface ClassOrBuilder extends ExtendableMessageOrBuilder {
    }

    public interface ConstructorOrBuilder extends ExtendableMessageOrBuilder {
    }

    public interface ContractOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class Contract extends GeneratedMessageLite implements ContractOrBuilder {
        public static Parser<Contract> PARSER = new AbstractParser<Contract>() {
            public Contract parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Contract(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Contract defaultInstance = new Contract(true);
        private List<Effect> effect_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private final ByteString unknownFields;

        public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<Contract, Builder> implements ContractOrBuilder {
            private int bitField0_;
            private List<Effect> effect_ = Collections.emptyList();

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

            public Contract getDefaultInstanceForType() {
                return Contract.getDefaultInstance();
            }

            public Contract build() {
                MessageLite buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Contract buildPartial() {
                Contract contract = new Contract((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                if ((this.bitField0_ & 1) == 1) {
                    this.effect_ = Collections.unmodifiableList(this.effect_);
                    this.bitField0_ &= -2;
                }
                contract.effect_ = this.effect_;
                return contract;
            }

            public Builder mergeFrom(Contract contract) {
                if (contract == Contract.getDefaultInstance()) {
                    return this;
                }
                if (!contract.effect_.isEmpty()) {
                    if (this.effect_.isEmpty()) {
                        this.effect_ = contract.effect_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureEffectIsMutable();
                        this.effect_.addAll(contract.effect_);
                    }
                }
                setUnknownFields(getUnknownFields().concat(contract.unknownFields));
                return this;
            }

            public final boolean isInitialized() {
                for (int i = 0; i < getEffectCount(); i++) {
                    if (!getEffect(i).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                Contract contract;
                Contract contract2 = null;
                try {
                    Contract contract3 = (Contract) Contract.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                    if (contract3 != null) {
                        mergeFrom(contract3);
                    }
                    return this;
                } catch (CodedInputStream codedInputStream2) {
                    contract = (Contract) codedInputStream2.getUnfinishedMessage();
                    throw codedInputStream2;
                } catch (Throwable th) {
                    codedInputStream2 = th;
                    contract2 = contract;
                }
                if (contract2 != null) {
                    mergeFrom(contract2);
                }
                throw codedInputStream2;
            }

            private void ensureEffectIsMutable() {
                if ((this.bitField0_ & 1) != 1) {
                    this.effect_ = new ArrayList(this.effect_);
                    this.bitField0_ |= 1;
                }
            }

            public int getEffectCount() {
                return this.effect_.size();
            }

            public Effect getEffect(int i) {
                return (Effect) this.effect_.get(i);
            }
        }

        private Contract(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private Contract(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Contract getDefaultInstance() {
            return defaultInstance;
        }

        public Contract getDefaultInstanceForType() {
            return defaultInstance;
        }

        private Contract(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r8, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r9) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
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
            r4 = 0;
        L_0x0016:
            if (r3 != 0) goto L_0x007d;
        L_0x0018:
            r5 = r8.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            if (r5 == 0) goto L_0x0042;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
        L_0x001e:
            r6 = 10;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            if (r5 == r6) goto L_0x0029;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
        L_0x0022:
            r5 = r7.parseUnknownField(r8, r2, r9, r5);	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            if (r5 != 0) goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
        L_0x0028:
            goto L_0x0042;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
        L_0x0029:
            r5 = r4 & 1;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            if (r5 == r1) goto L_0x0036;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
        L_0x002d:
            r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            r7.effect_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            r4 = r4 | 1;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
        L_0x0036:
            r5 = r7.effect_;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            r6 = r8.readMessage(r6, r9);	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            r5.add(r6);	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            goto L_0x0016;
        L_0x0042:
            r3 = 1;
            goto L_0x0016;
        L_0x0044:
            r8 = move-exception;
            goto L_0x005b;
        L_0x0046:
            r8 = move-exception;
            r9 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x0044 }
            r8 = r8.getMessage();	 Catch:{ all -> 0x0044 }
            r9.<init>(r8);	 Catch:{ all -> 0x0044 }
            r8 = r9.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0044 }
            throw r8;	 Catch:{ all -> 0x0044 }
        L_0x0055:
            r8 = move-exception;	 Catch:{ all -> 0x0044 }
            r8 = r8.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0044 }
            throw r8;	 Catch:{ all -> 0x0044 }
        L_0x005b:
            r9 = r4 & 1;
            if (r9 != r1) goto L_0x0067;
        L_0x005f:
            r9 = r7.effect_;
            r9 = java.util.Collections.unmodifiableList(r9);
            r7.effect_ = r9;
        L_0x0067:
            r2.flush();	 Catch:{ IOException -> 0x006a, all -> 0x0071 }
        L_0x006a:
            r9 = r0.toByteString();
            r7.unknownFields = r9;
            goto L_0x0079;
        L_0x0071:
            r8 = move-exception;
            r9 = r0.toByteString();
            r7.unknownFields = r9;
            throw r8;
        L_0x0079:
            r7.makeExtensionsImmutable();
            throw r8;
        L_0x007d:
            r8 = r4 & 1;
            if (r8 != r1) goto L_0x0089;
        L_0x0081:
            r8 = r7.effect_;
            r8 = java.util.Collections.unmodifiableList(r8);
            r7.effect_ = r8;
        L_0x0089:
            r2.flush();	 Catch:{ IOException -> 0x008c, all -> 0x0093 }
        L_0x008c:
            r8 = r0.toByteString();
            r7.unknownFields = r8;
            goto L_0x009b;
        L_0x0093:
            r8 = move-exception;
            r9 = r0.toByteString();
            r7.unknownFields = r9;
            throw r8;
        L_0x009b:
            r7.makeExtensionsImmutable();
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Contract.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
        }

        static {
            defaultInstance.initFields();
        }

        public Parser<Contract> getParserForType() {
            return PARSER;
        }

        public int getEffectCount() {
            return this.effect_.size();
        }

        public Effect getEffect(int i) {
            return (Effect) this.effect_.get(i);
        }

        private void initFields() {
            this.effect_ = Collections.emptyList();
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
            while (i < getEffectCount()) {
                if (getEffect(i).isInitialized()) {
                    i++;
                } else {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            for (int i = 0; i < this.effect_.size(); i++) {
                codedOutputStream.writeMessage(1, (MessageLite) this.effect_.get(i));
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }

        public int getSerializedSize() {
            int i = this.memoizedSerializedSize;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            for (i = 0; i < this.effect_.size(); i++) {
                i2 += CodedOutputStream.computeMessageSize(1, (MessageLite) this.effect_.get(i));
            }
            i2 += this.unknownFields.size();
            this.memoizedSerializedSize = i2;
            return i2;
        }

        public static Builder newBuilder() {
            return Builder.create();
        }

        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder(Contract contract) {
            return newBuilder().mergeFrom(contract);
        }

        public Builder toBuilder() {
            return newBuilder(this);
        }
    }

    public interface EffectOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class Effect extends GeneratedMessageLite implements EffectOrBuilder {
        public static Parser<Effect> PARSER = new AbstractParser<Effect>() {
            public Effect parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Effect(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Effect defaultInstance = new Effect(true);
        private int bitField0_;
        private Expression conclusionOfConditionalEffect_;
        private List<Expression> effectConstructorArgument_;
        private EffectType effectType_;
        private InvocationKind kind_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private final ByteString unknownFields;

        public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<Effect, Builder> implements EffectOrBuilder {
            private int bitField0_;
            private Expression conclusionOfConditionalEffect_ = Expression.getDefaultInstance();
            private List<Expression> effectConstructorArgument_ = Collections.emptyList();
            private EffectType effectType_ = EffectType.RETURNS_CONSTANT;
            private InvocationKind kind_ = InvocationKind.AT_MOST_ONCE;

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

            public Effect getDefaultInstanceForType() {
                return Effect.getDefaultInstance();
            }

            public Effect build() {
                MessageLite buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Effect buildPartial() {
                Effect effect = new Effect((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                int i = this.bitField0_;
                int i2 = 1;
                if ((i & 1) != 1) {
                    i2 = 0;
                }
                effect.effectType_ = this.effectType_;
                if ((this.bitField0_ & 2) == 2) {
                    this.effectConstructorArgument_ = Collections.unmodifiableList(this.effectConstructorArgument_);
                    this.bitField0_ &= -3;
                }
                effect.effectConstructorArgument_ = this.effectConstructorArgument_;
                if ((i & 4) == 4) {
                    i2 |= 2;
                }
                effect.conclusionOfConditionalEffect_ = this.conclusionOfConditionalEffect_;
                if ((i & 8) == 8) {
                    i2 |= 4;
                }
                effect.kind_ = this.kind_;
                effect.bitField0_ = i2;
                return effect;
            }

            public Builder mergeFrom(Effect effect) {
                if (effect == Effect.getDefaultInstance()) {
                    return this;
                }
                if (effect.hasEffectType()) {
                    setEffectType(effect.getEffectType());
                }
                if (!effect.effectConstructorArgument_.isEmpty()) {
                    if (this.effectConstructorArgument_.isEmpty()) {
                        this.effectConstructorArgument_ = effect.effectConstructorArgument_;
                        this.bitField0_ &= -3;
                    } else {
                        ensureEffectConstructorArgumentIsMutable();
                        this.effectConstructorArgument_.addAll(effect.effectConstructorArgument_);
                    }
                }
                if (effect.hasConclusionOfConditionalEffect()) {
                    mergeConclusionOfConditionalEffect(effect.getConclusionOfConditionalEffect());
                }
                if (effect.hasKind()) {
                    setKind(effect.getKind());
                }
                setUnknownFields(getUnknownFields().concat(effect.unknownFields));
                return this;
            }

            public final boolean isInitialized() {
                for (int i = 0; i < getEffectConstructorArgumentCount(); i++) {
                    if (!getEffectConstructorArgument(i).isInitialized()) {
                        return false;
                    }
                }
                if (!hasConclusionOfConditionalEffect() || getConclusionOfConditionalEffect().isInitialized()) {
                    return true;
                }
                return false;
            }

            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                Effect effect;
                Effect effect2 = null;
                try {
                    Effect effect3 = (Effect) Effect.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                    if (effect3 != null) {
                        mergeFrom(effect3);
                    }
                    return this;
                } catch (CodedInputStream codedInputStream2) {
                    effect = (Effect) codedInputStream2.getUnfinishedMessage();
                    throw codedInputStream2;
                } catch (Throwable th) {
                    codedInputStream2 = th;
                    effect2 = effect;
                }
                if (effect2 != null) {
                    mergeFrom(effect2);
                }
                throw codedInputStream2;
            }

            public Builder setEffectType(EffectType effectType) {
                if (effectType != null) {
                    this.bitField0_ |= 1;
                    this.effectType_ = effectType;
                    return this;
                }
                throw new NullPointerException();
            }

            private void ensureEffectConstructorArgumentIsMutable() {
                if ((this.bitField0_ & 2) != 2) {
                    this.effectConstructorArgument_ = new ArrayList(this.effectConstructorArgument_);
                    this.bitField0_ |= 2;
                }
            }

            public int getEffectConstructorArgumentCount() {
                return this.effectConstructorArgument_.size();
            }

            public Expression getEffectConstructorArgument(int i) {
                return (Expression) this.effectConstructorArgument_.get(i);
            }

            public boolean hasConclusionOfConditionalEffect() {
                return (this.bitField0_ & 4) == 4;
            }

            public Expression getConclusionOfConditionalEffect() {
                return this.conclusionOfConditionalEffect_;
            }

            public Builder mergeConclusionOfConditionalEffect(Expression expression) {
                if ((this.bitField0_ & 4) != 4 || this.conclusionOfConditionalEffect_ == Expression.getDefaultInstance()) {
                    this.conclusionOfConditionalEffect_ = expression;
                } else {
                    this.conclusionOfConditionalEffect_ = Expression.newBuilder(this.conclusionOfConditionalEffect_).mergeFrom(expression).buildPartial();
                }
                this.bitField0_ |= 4;
                return this;
            }

            public Builder setKind(InvocationKind invocationKind) {
                if (invocationKind != null) {
                    this.bitField0_ |= 8;
                    this.kind_ = invocationKind;
                    return this;
                }
                throw new NullPointerException();
            }
        }

        public enum EffectType implements EnumLite {
            RETURNS_CONSTANT(0, 0),
            CALLS(1, 1),
            RETURNS_NOT_NULL(2, 2);
            
            private static EnumLiteMap<EffectType> internalValueMap;
            private final int value;

            static {
                internalValueMap = new EnumLiteMap<EffectType>() {
                    public EffectType findValueByNumber(int i) {
                        return EffectType.valueOf(i);
                    }
                };
            }

            public final int getNumber() {
                return this.value;
            }

            public static EffectType valueOf(int i) {
                if (i == 0) {
                    return RETURNS_CONSTANT;
                }
                if (i != 1) {
                    return i != 2 ? 0 : RETURNS_NOT_NULL;
                } else {
                    return CALLS;
                }
            }

            private EffectType(int i, int i2) {
                this.value = i2;
            }
        }

        public enum InvocationKind implements EnumLite {
            AT_MOST_ONCE(0, 0),
            EXACTLY_ONCE(1, 1),
            AT_LEAST_ONCE(2, 2);
            
            private static EnumLiteMap<InvocationKind> internalValueMap;
            private final int value;

            static {
                internalValueMap = new EnumLiteMap<InvocationKind>() {
                    public InvocationKind findValueByNumber(int i) {
                        return InvocationKind.valueOf(i);
                    }
                };
            }

            public final int getNumber() {
                return this.value;
            }

            public static InvocationKind valueOf(int i) {
                if (i == 0) {
                    return AT_MOST_ONCE;
                }
                if (i != 1) {
                    return i != 2 ? 0 : AT_LEAST_ONCE;
                } else {
                    return EXACTLY_ONCE;
                }
            }

            private InvocationKind(int i, int i2) {
                this.value = i2;
            }
        }

        private Effect(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private Effect(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Effect getDefaultInstance() {
            return defaultInstance;
        }

        public Effect getDefaultInstanceForType() {
            return defaultInstance;
        }

        private Effect(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r10, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r11) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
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
            r4 = 0;
        L_0x0016:
            r5 = 2;
            if (r3 != 0) goto L_0x00ea;
        L_0x0019:
            r6 = r10.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            if (r6 == 0) goto L_0x00ae;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x001f:
            r7 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            if (r6 == r7) goto L_0x0093;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0023:
            r7 = 18;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            if (r6 == r7) goto L_0x007a;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0027:
            r7 = 26;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            if (r6 == r7) goto L_0x0051;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x002b:
            r7 = 32;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            if (r6 == r7) goto L_0x0037;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x002f:
            r5 = r9.parseUnknownField(r10, r2, r11, r6);	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            if (r5 != 0) goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0035:
            goto L_0x00ae;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0037:
            r7 = r10.readEnum();	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.InvocationKind.valueOf(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            if (r8 != 0) goto L_0x0048;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0041:
            r2.writeRawVarint32(r6);	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r2.writeRawVarint32(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0048:
            r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r6 = r6 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r9.kind_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0051:
            r6 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r7 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r7 = r7 & r5;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            if (r7 != r5) goto L_0x005d;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0057:
            r6 = r9.conclusionOfConditionalEffect_;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r6 = r6.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x005d:
            r7 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r7 = r10.readMessage(r7, r11);	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r7 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression) r7;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r9.conclusionOfConditionalEffect_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            if (r6 == 0) goto L_0x0074;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0069:
            r7 = r9.conclusionOfConditionalEffect_;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r6.mergeFrom(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r6 = r6.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r9.conclusionOfConditionalEffect_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0074:
            r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r6 = r6 | r5;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x007a:
            r6 = r4 & 2;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            if (r6 == r5) goto L_0x0087;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x007e:
            r6 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r6.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r9.effectConstructorArgument_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r4 = r4 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0087:
            r6 = r9.effectConstructorArgument_;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r7 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r7 = r10.readMessage(r7, r11);	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r6.add(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x0093:
            r7 = r10.readEnum();	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.EffectType.valueOf(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            if (r8 != 0) goto L_0x00a5;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x009d:
            r2.writeRawVarint32(r6);	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r2.writeRawVarint32(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
        L_0x00a5:
            r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r6 = r6 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            r9.effectType_ = r8;	 Catch:{ InvalidProtocolBufferException -> 0x00c2, IOException -> 0x00b3 }
            goto L_0x0016;
        L_0x00ae:
            r3 = 1;
            goto L_0x0016;
        L_0x00b1:
            r10 = move-exception;
            goto L_0x00c8;
        L_0x00b3:
            r10 = move-exception;
            r11 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x00b1 }
            r10 = r10.getMessage();	 Catch:{ all -> 0x00b1 }
            r11.<init>(r10);	 Catch:{ all -> 0x00b1 }
            r10 = r11.setUnfinishedMessage(r9);	 Catch:{ all -> 0x00b1 }
            throw r10;	 Catch:{ all -> 0x00b1 }
        L_0x00c2:
            r10 = move-exception;	 Catch:{ all -> 0x00b1 }
            r10 = r10.setUnfinishedMessage(r9);	 Catch:{ all -> 0x00b1 }
            throw r10;	 Catch:{ all -> 0x00b1 }
        L_0x00c8:
            r11 = r4 & 2;
            if (r11 != r5) goto L_0x00d4;
        L_0x00cc:
            r11 = r9.effectConstructorArgument_;
            r11 = java.util.Collections.unmodifiableList(r11);
            r9.effectConstructorArgument_ = r11;
        L_0x00d4:
            r2.flush();	 Catch:{ IOException -> 0x00d7, all -> 0x00de }
        L_0x00d7:
            r11 = r0.toByteString();
            r9.unknownFields = r11;
            goto L_0x00e6;
        L_0x00de:
            r10 = move-exception;
            r11 = r0.toByteString();
            r9.unknownFields = r11;
            throw r10;
        L_0x00e6:
            r9.makeExtensionsImmutable();
            throw r10;
        L_0x00ea:
            r10 = r4 & 2;
            if (r10 != r5) goto L_0x00f6;
        L_0x00ee:
            r10 = r9.effectConstructorArgument_;
            r10 = java.util.Collections.unmodifiableList(r10);
            r9.effectConstructorArgument_ = r10;
        L_0x00f6:
            r2.flush();	 Catch:{ IOException -> 0x00f9, all -> 0x0100 }
        L_0x00f9:
            r10 = r0.toByteString();
            r9.unknownFields = r10;
            goto L_0x0108;
        L_0x0100:
            r10 = move-exception;
            r11 = r0.toByteString();
            r9.unknownFields = r11;
            throw r10;
        L_0x0108:
            r9.makeExtensionsImmutable();
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Effect.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
        }

        static {
            defaultInstance.initFields();
        }

        public Parser<Effect> getParserForType() {
            return PARSER;
        }

        public boolean hasEffectType() {
            return (this.bitField0_ & 1) == 1;
        }

        public EffectType getEffectType() {
            return this.effectType_;
        }

        public int getEffectConstructorArgumentCount() {
            return this.effectConstructorArgument_.size();
        }

        public Expression getEffectConstructorArgument(int i) {
            return (Expression) this.effectConstructorArgument_.get(i);
        }

        public boolean hasConclusionOfConditionalEffect() {
            return (this.bitField0_ & 2) == 2;
        }

        public Expression getConclusionOfConditionalEffect() {
            return this.conclusionOfConditionalEffect_;
        }

        public boolean hasKind() {
            return (this.bitField0_ & 4) == 4;
        }

        public InvocationKind getKind() {
            return this.kind_;
        }

        private void initFields() {
            this.effectType_ = EffectType.RETURNS_CONSTANT;
            this.effectConstructorArgument_ = Collections.emptyList();
            this.conclusionOfConditionalEffect_ = Expression.getDefaultInstance();
            this.kind_ = InvocationKind.AT_MOST_ONCE;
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
            while (i < getEffectConstructorArgumentCount()) {
                if (getEffectConstructorArgument(i).isInitialized()) {
                    i++;
                } else {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            if (!hasConclusionOfConditionalEffect() || getConclusionOfConditionalEffect().isInitialized()) {
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeEnum(1, this.effectType_.getNumber());
            }
            for (int i = 0; i < this.effectConstructorArgument_.size(); i++) {
                codedOutputStream.writeMessage(2, (MessageLite) this.effectConstructorArgument_.get(i));
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeMessage(3, this.conclusionOfConditionalEffect_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeEnum(4, this.kind_.getNumber());
            }
            codedOutputStream.writeRawBytes(this.unknownFields);
        }

        public int getSerializedSize() {
            int i = this.memoizedSerializedSize;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            i = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeEnumSize(1, this.effectType_.getNumber()) + 0 : 0;
            while (i2 < this.effectConstructorArgument_.size()) {
                i += CodedOutputStream.computeMessageSize(2, (MessageLite) this.effectConstructorArgument_.get(i2));
                i2++;
            }
            if ((this.bitField0_ & 2) == 2) {
                i += CodedOutputStream.computeMessageSize(3, this.conclusionOfConditionalEffect_);
            }
            if ((this.bitField0_ & 4) == 4) {
                i += CodedOutputStream.computeEnumSize(4, this.kind_.getNumber());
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

        public static Builder newBuilder(Effect effect) {
            return newBuilder().mergeFrom(effect);
        }

        public Builder toBuilder() {
            return newBuilder(this);
        }
    }

    public interface EnumEntryOrBuilder extends ExtendableMessageOrBuilder {
    }

    public interface ExpressionOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class Expression extends GeneratedMessageLite implements ExpressionOrBuilder {
        public static Parser<Expression> PARSER = new AbstractParser<Expression>() {
            public Expression parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new Expression(codedInputStream, extensionRegistryLite);
            }
        };
        private static final Expression defaultInstance = new Expression(true);
        private List<Expression> andArgument_;
        private int bitField0_;
        private ConstantValue constantValue_;
        private int flags_;
        private int isInstanceTypeId_;
        private ProtoBuf$Type isInstanceType_;
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<Expression> orArgument_;
        private final ByteString unknownFields;
        private int valueParameterReference_;

        public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<Expression, Builder> implements ExpressionOrBuilder {
            private List<Expression> andArgument_ = Collections.emptyList();
            private int bitField0_;
            private ConstantValue constantValue_ = ConstantValue.TRUE;
            private int flags_;
            private int isInstanceTypeId_;
            private ProtoBuf$Type isInstanceType_ = ProtoBuf$Type.getDefaultInstance();
            private List<Expression> orArgument_ = Collections.emptyList();
            private int valueParameterReference_;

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

            public Expression getDefaultInstanceForType() {
                return Expression.getDefaultInstance();
            }

            public Expression build() {
                MessageLite buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public Expression buildPartial() {
                Expression expression = new Expression((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                int i = this.bitField0_;
                int i2 = 1;
                if ((i & 1) != 1) {
                    i2 = 0;
                }
                expression.flags_ = this.flags_;
                if ((i & 2) == 2) {
                    i2 |= 2;
                }
                expression.valueParameterReference_ = this.valueParameterReference_;
                if ((i & 4) == 4) {
                    i2 |= 4;
                }
                expression.constantValue_ = this.constantValue_;
                if ((i & 8) == 8) {
                    i2 |= 8;
                }
                expression.isInstanceType_ = this.isInstanceType_;
                if ((i & 16) == 16) {
                    i2 |= 16;
                }
                expression.isInstanceTypeId_ = this.isInstanceTypeId_;
                if ((this.bitField0_ & 32) == 32) {
                    this.andArgument_ = Collections.unmodifiableList(this.andArgument_);
                    this.bitField0_ &= -33;
                }
                expression.andArgument_ = this.andArgument_;
                if ((this.bitField0_ & 64) == 64) {
                    this.orArgument_ = Collections.unmodifiableList(this.orArgument_);
                    this.bitField0_ &= -65;
                }
                expression.orArgument_ = this.orArgument_;
                expression.bitField0_ = i2;
                return expression;
            }

            public Builder mergeFrom(Expression expression) {
                if (expression == Expression.getDefaultInstance()) {
                    return this;
                }
                if (expression.hasFlags()) {
                    setFlags(expression.getFlags());
                }
                if (expression.hasValueParameterReference()) {
                    setValueParameterReference(expression.getValueParameterReference());
                }
                if (expression.hasConstantValue()) {
                    setConstantValue(expression.getConstantValue());
                }
                if (expression.hasIsInstanceType()) {
                    mergeIsInstanceType(expression.getIsInstanceType());
                }
                if (expression.hasIsInstanceTypeId()) {
                    setIsInstanceTypeId(expression.getIsInstanceTypeId());
                }
                if (!expression.andArgument_.isEmpty()) {
                    if (this.andArgument_.isEmpty()) {
                        this.andArgument_ = expression.andArgument_;
                        this.bitField0_ &= -33;
                    } else {
                        ensureAndArgumentIsMutable();
                        this.andArgument_.addAll(expression.andArgument_);
                    }
                }
                if (!expression.orArgument_.isEmpty()) {
                    if (this.orArgument_.isEmpty()) {
                        this.orArgument_ = expression.orArgument_;
                        this.bitField0_ &= -65;
                    } else {
                        ensureOrArgumentIsMutable();
                        this.orArgument_.addAll(expression.orArgument_);
                    }
                }
                setUnknownFields(getUnknownFields().concat(expression.unknownFields));
                return this;
            }

            public final boolean isInitialized() {
                if (hasIsInstanceType() && !getIsInstanceType().isInitialized()) {
                    return false;
                }
                int i;
                for (i = 0; i < getAndArgumentCount(); i++) {
                    if (!getAndArgument(i).isInitialized()) {
                        return false;
                    }
                }
                for (i = 0; i < getOrArgumentCount(); i++) {
                    if (!getOrArgument(i).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                Expression expression;
                Expression expression2 = null;
                try {
                    Expression expression3 = (Expression) Expression.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                    if (expression3 != null) {
                        mergeFrom(expression3);
                    }
                    return this;
                } catch (CodedInputStream codedInputStream2) {
                    expression = (Expression) codedInputStream2.getUnfinishedMessage();
                    throw codedInputStream2;
                } catch (Throwable th) {
                    codedInputStream2 = th;
                    expression2 = expression;
                }
                if (expression2 != null) {
                    mergeFrom(expression2);
                }
                throw codedInputStream2;
            }

            public Builder setFlags(int i) {
                this.bitField0_ |= 1;
                this.flags_ = i;
                return this;
            }

            public Builder setValueParameterReference(int i) {
                this.bitField0_ |= 2;
                this.valueParameterReference_ = i;
                return this;
            }

            public Builder setConstantValue(ConstantValue constantValue) {
                if (constantValue != null) {
                    this.bitField0_ |= 4;
                    this.constantValue_ = constantValue;
                    return this;
                }
                throw new NullPointerException();
            }

            public boolean hasIsInstanceType() {
                return (this.bitField0_ & 8) == 8;
            }

            public ProtoBuf$Type getIsInstanceType() {
                return this.isInstanceType_;
            }

            public Builder mergeIsInstanceType(ProtoBuf$Type protoBuf$Type) {
                if ((this.bitField0_ & 8) != 8 || this.isInstanceType_ == ProtoBuf$Type.getDefaultInstance()) {
                    this.isInstanceType_ = protoBuf$Type;
                } else {
                    this.isInstanceType_ = ProtoBuf$Type.newBuilder(this.isInstanceType_).mergeFrom(protoBuf$Type).buildPartial();
                }
                this.bitField0_ |= 8;
                return this;
            }

            public Builder setIsInstanceTypeId(int i) {
                this.bitField0_ |= 16;
                this.isInstanceTypeId_ = i;
                return this;
            }

            private void ensureAndArgumentIsMutable() {
                if ((this.bitField0_ & 32) != 32) {
                    this.andArgument_ = new ArrayList(this.andArgument_);
                    this.bitField0_ |= 32;
                }
            }

            public int getAndArgumentCount() {
                return this.andArgument_.size();
            }

            public Expression getAndArgument(int i) {
                return (Expression) this.andArgument_.get(i);
            }

            private void ensureOrArgumentIsMutable() {
                if ((this.bitField0_ & 64) != 64) {
                    this.orArgument_ = new ArrayList(this.orArgument_);
                    this.bitField0_ |= 64;
                }
            }

            public int getOrArgumentCount() {
                return this.orArgument_.size();
            }

            public Expression getOrArgument(int i) {
                return (Expression) this.orArgument_.get(i);
            }
        }

        public enum ConstantValue implements EnumLite {
            TRUE(0, 0),
            FALSE(1, 1),
            NULL(2, 2);
            
            private static EnumLiteMap<ConstantValue> internalValueMap;
            private final int value;

            static {
                internalValueMap = new EnumLiteMap<ConstantValue>() {
                    public ConstantValue findValueByNumber(int i) {
                        return ConstantValue.valueOf(i);
                    }
                };
            }

            public final int getNumber() {
                return this.value;
            }

            public static ConstantValue valueOf(int i) {
                if (i == 0) {
                    return TRUE;
                }
                if (i != 1) {
                    return i != 2 ? 0 : NULL;
                } else {
                    return FALSE;
                }
            }

            private ConstantValue(int i, int i2) {
                this.value = i2;
            }
        }

        private Expression(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = builder.getUnknownFields();
        }

        private Expression(boolean z) {
            this.memoizedIsInitialized = (byte) -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
        }

        public static Expression getDefaultInstance() {
            return defaultInstance;
        }

        public Expression getDefaultInstanceForType() {
            return defaultInstance;
        }

        private Expression(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r12, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r13) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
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
            r5 = 64;
            r6 = 32;
            if (r3 != 0) goto L_0x012d;
        L_0x001c:
            r7 = r12.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r7 == 0) goto L_0x00e5;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x0022:
            r8 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r7 == r8) goto L_0x00d8;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x0026:
            r9 = 16;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r7 == r9) goto L_0x00ca;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x002a:
            r10 = 24;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r7 == r10) goto L_0x00ae;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x002e:
            r10 = 34;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r7 == r10) goto L_0x0084;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x0032:
            r8 = 40;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r7 == r8) goto L_0x0078;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x0036:
            r8 = 50;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r7 == r8) goto L_0x005f;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x003a:
            r8 = 58;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r7 == r8) goto L_0x0046;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x003e:
            r5 = r11.parseUnknownField(r12, r2, r13, r7);	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r5 != 0) goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x0044:
            goto L_0x00e5;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x0046:
            r7 = r4 & 64;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r7 == r5) goto L_0x0053;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x004a:
            r7 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.orArgument_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r4 = r4 | 64;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x0053:
            r7 = r11.orArgument_;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r8 = PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r8 = r12.readMessage(r8, r13);	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7.add(r8);	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x005f:
            r7 = r4 & 32;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r7 == r6) goto L_0x006c;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x0063:
            r7 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.andArgument_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r4 = r4 | 32;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x006c:
            r7 = r11.andArgument_;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r8 = PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r8 = r12.readMessage(r8, r13);	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7.add(r8);	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x0078:
            r7 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7 = r7 | r9;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.isInstanceTypeId_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x0084:
            r7 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r9 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r9 = r9 & r8;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r9 != r8) goto L_0x0090;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x008a:
            r7 = r11.isInstanceType_;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7 = r7.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x0090:
            r9 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r9 = r12.readMessage(r9, r13);	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r9 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type) r9;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.isInstanceType_ = r9;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r7 == 0) goto L_0x00a7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x009c:
            r9 = r11.isInstanceType_;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7.mergeFrom(r9);	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7 = r7.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.isInstanceType_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x00a7:
            r7 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7 = r7 | r8;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x00ae:
            r8 = r12.readEnum();	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r9 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression.ConstantValue.valueOf(r8);	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            if (r9 != 0) goto L_0x00c0;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x00b8:
            r2.writeRawVarint32(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r2.writeRawVarint32(r8);	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x00c0:
            r7 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7 = r7 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.constantValue_ = r9;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x00ca:
            r7 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7 = r7 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.valueParameterReference_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
        L_0x00d8:
            r7 = r11.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7 = r7 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r7 = r12.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            r11.flags_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00f9, IOException -> 0x00ea }
            goto L_0x0016;
        L_0x00e5:
            r3 = 1;
            goto L_0x0016;
        L_0x00e8:
            r12 = move-exception;
            goto L_0x00ff;
        L_0x00ea:
            r12 = move-exception;
            r13 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x00e8 }
            r12 = r12.getMessage();	 Catch:{ all -> 0x00e8 }
            r13.<init>(r12);	 Catch:{ all -> 0x00e8 }
            r12 = r13.setUnfinishedMessage(r11);	 Catch:{ all -> 0x00e8 }
            throw r12;	 Catch:{ all -> 0x00e8 }
        L_0x00f9:
            r12 = move-exception;	 Catch:{ all -> 0x00e8 }
            r12 = r12.setUnfinishedMessage(r11);	 Catch:{ all -> 0x00e8 }
            throw r12;	 Catch:{ all -> 0x00e8 }
        L_0x00ff:
            r13 = r4 & 32;
            if (r13 != r6) goto L_0x010b;
        L_0x0103:
            r13 = r11.andArgument_;
            r13 = java.util.Collections.unmodifiableList(r13);
            r11.andArgument_ = r13;
        L_0x010b:
            r13 = r4 & 64;
            if (r13 != r5) goto L_0x0117;
        L_0x010f:
            r13 = r11.orArgument_;
            r13 = java.util.Collections.unmodifiableList(r13);
            r11.orArgument_ = r13;
        L_0x0117:
            r2.flush();	 Catch:{ IOException -> 0x011a, all -> 0x0121 }
        L_0x011a:
            r13 = r0.toByteString();
            r11.unknownFields = r13;
            goto L_0x0129;
        L_0x0121:
            r12 = move-exception;
            r13 = r0.toByteString();
            r11.unknownFields = r13;
            throw r12;
        L_0x0129:
            r11.makeExtensionsImmutable();
            throw r12;
        L_0x012d:
            r12 = r4 & 32;
            if (r12 != r6) goto L_0x0139;
        L_0x0131:
            r12 = r11.andArgument_;
            r12 = java.util.Collections.unmodifiableList(r12);
            r11.andArgument_ = r12;
        L_0x0139:
            r12 = r4 & 64;
            if (r12 != r5) goto L_0x0145;
        L_0x013d:
            r12 = r11.orArgument_;
            r12 = java.util.Collections.unmodifiableList(r12);
            r11.orArgument_ = r12;
        L_0x0145:
            r2.flush();	 Catch:{ IOException -> 0x0148, all -> 0x014f }
        L_0x0148:
            r12 = r0.toByteString();
            r11.unknownFields = r12;
            goto L_0x0157;
        L_0x014f:
            r12 = move-exception;
            r13 = r0.toByteString();
            r11.unknownFields = r13;
            throw r12;
        L_0x0157:
            r11.makeExtensionsImmutable();
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Expression.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
        }

        static {
            defaultInstance.initFields();
        }

        public Parser<Expression> getParserForType() {
            return PARSER;
        }

        public boolean hasFlags() {
            return (this.bitField0_ & 1) == 1;
        }

        public int getFlags() {
            return this.flags_;
        }

        public boolean hasValueParameterReference() {
            return (this.bitField0_ & 2) == 2;
        }

        public int getValueParameterReference() {
            return this.valueParameterReference_;
        }

        public boolean hasConstantValue() {
            return (this.bitField0_ & 4) == 4;
        }

        public ConstantValue getConstantValue() {
            return this.constantValue_;
        }

        public boolean hasIsInstanceType() {
            return (this.bitField0_ & 8) == 8;
        }

        public ProtoBuf$Type getIsInstanceType() {
            return this.isInstanceType_;
        }

        public boolean hasIsInstanceTypeId() {
            return (this.bitField0_ & 16) == 16;
        }

        public int getIsInstanceTypeId() {
            return this.isInstanceTypeId_;
        }

        public int getAndArgumentCount() {
            return this.andArgument_.size();
        }

        public Expression getAndArgument(int i) {
            return (Expression) this.andArgument_.get(i);
        }

        public int getOrArgumentCount() {
            return this.orArgument_.size();
        }

        public Expression getOrArgument(int i) {
            return (Expression) this.orArgument_.get(i);
        }

        private void initFields() {
            this.flags_ = 0;
            this.valueParameterReference_ = 0;
            this.constantValue_ = ConstantValue.TRUE;
            this.isInstanceType_ = ProtoBuf$Type.getDefaultInstance();
            this.isInstanceTypeId_ = 0;
            this.andArgument_ = Collections.emptyList();
            this.orArgument_ = Collections.emptyList();
        }

        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == (byte) 1) {
                return true;
            }
            if (b == (byte) 0) {
                return false;
            }
            if (!hasIsInstanceType() || getIsInstanceType().isInitialized()) {
                int i = 0;
                while (i < getAndArgumentCount()) {
                    if (getAndArgument(i).isInitialized()) {
                        i++;
                    } else {
                        this.memoizedIsInitialized = (byte) 0;
                        return false;
                    }
                }
                i = 0;
                while (i < getOrArgumentCount()) {
                    if (getOrArgument(i).isInitialized()) {
                        i++;
                    } else {
                        this.memoizedIsInitialized = (byte) 0;
                        return false;
                    }
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
                codedOutputStream.writeInt32(1, this.flags_);
            }
            if ((this.bitField0_ & 2) == 2) {
                codedOutputStream.writeInt32(2, this.valueParameterReference_);
            }
            if ((this.bitField0_ & 4) == 4) {
                codedOutputStream.writeEnum(3, this.constantValue_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                codedOutputStream.writeMessage(4, this.isInstanceType_);
            }
            if ((this.bitField0_ & 16) == 16) {
                codedOutputStream.writeInt32(5, this.isInstanceTypeId_);
            }
            for (int i = 0; i < this.andArgument_.size(); i++) {
                codedOutputStream.writeMessage(6, (MessageLite) this.andArgument_.get(i));
            }
            for (int i2 = 0; i2 < this.orArgument_.size(); i2++) {
                codedOutputStream.writeMessage(7, (MessageLite) this.orArgument_.get(i2));
            }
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
                i += CodedOutputStream.computeInt32Size(2, this.valueParameterReference_);
            }
            if ((this.bitField0_ & 4) == 4) {
                i += CodedOutputStream.computeEnumSize(3, this.constantValue_.getNumber());
            }
            if ((this.bitField0_ & 8) == 8) {
                i += CodedOutputStream.computeMessageSize(4, this.isInstanceType_);
            }
            if ((this.bitField0_ & 16) == 16) {
                i += CodedOutputStream.computeInt32Size(5, this.isInstanceTypeId_);
            }
            int i3 = i;
            for (i = 0; i < this.andArgument_.size(); i++) {
                i3 += CodedOutputStream.computeMessageSize(6, (MessageLite) this.andArgument_.get(i));
            }
            while (i2 < this.orArgument_.size()) {
                i3 += CodedOutputStream.computeMessageSize(7, (MessageLite) this.orArgument_.get(i2));
                i2++;
            }
            i3 += this.unknownFields.size();
            this.memoizedSerializedSize = i3;
            return i3;
        }

        public static Builder newBuilder() {
            return Builder.create();
        }

        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder(Expression expression) {
            return newBuilder().mergeFrom(expression);
        }

        public Builder toBuilder() {
            return newBuilder(this);
        }
    }

    public interface FunctionOrBuilder extends ExtendableMessageOrBuilder {
    }

    public enum MemberKind implements EnumLite {
        DECLARATION(0, 0),
        FAKE_OVERRIDE(1, 1),
        DELEGATION(2, 2),
        SYNTHESIZED(3, 3);
        
        private static EnumLiteMap<MemberKind> internalValueMap;
        private final int value;

        static {
            internalValueMap = new EnumLiteMap<MemberKind>() {
                public MemberKind findValueByNumber(int i) {
                    return MemberKind.valueOf(i);
                }
            };
        }

        public final int getNumber() {
            return this.value;
        }

        public static MemberKind valueOf(int i) {
            if (i == 0) {
                return DECLARATION;
            }
            if (i == 1) {
                return FAKE_OVERRIDE;
            }
            if (i != 2) {
                return i != 3 ? 0 : SYNTHESIZED;
            } else {
                return DELEGATION;
            }
        }

        private MemberKind(int i, int i2) {
            this.value = i2;
        }
    }

    public enum Modality implements EnumLite {
        FINAL(0, 0),
        OPEN(1, 1),
        ABSTRACT(2, 2),
        SEALED(3, 3);
        
        private static EnumLiteMap<Modality> internalValueMap;
        private final int value;

        static {
            internalValueMap = new EnumLiteMap<Modality>() {
                public Modality findValueByNumber(int i) {
                    return Modality.valueOf(i);
                }
            };
        }

        public final int getNumber() {
            return this.value;
        }

        public static Modality valueOf(int i) {
            if (i == 0) {
                return FINAL;
            }
            if (i == 1) {
                return OPEN;
            }
            if (i != 2) {
                return i != 3 ? 0 : SEALED;
            } else {
                return ABSTRACT;
            }
        }

        private Modality(int i, int i2) {
            this.value = i2;
        }
    }

    public interface PackageFragmentOrBuilder extends ExtendableMessageOrBuilder {
    }

    public interface PackageOrBuilder extends ExtendableMessageOrBuilder {
    }

    public interface PropertyOrBuilder extends ExtendableMessageOrBuilder {
    }

    public interface QualifiedNameTableOrBuilder extends MessageLiteOrBuilder {
    }

    public static final class QualifiedNameTable extends GeneratedMessageLite implements QualifiedNameTableOrBuilder {
        public static Parser<QualifiedNameTable> PARSER = new AbstractParser<QualifiedNameTable>() {
            public QualifiedNameTable parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return new QualifiedNameTable(codedInputStream, extensionRegistryLite);
            }
        };
        private static final QualifiedNameTable defaultInstance = new QualifiedNameTable(true);
        private byte memoizedIsInitialized;
        private int memoizedSerializedSize;
        private List<QualifiedName> qualifiedName_;
        private final ByteString unknownFields;

        public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<QualifiedNameTable, Builder> implements QualifiedNameTableOrBuilder {
            private int bitField0_;
            private List<QualifiedName> qualifiedName_ = Collections.emptyList();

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

            public QualifiedNameTable getDefaultInstanceForType() {
                return QualifiedNameTable.getDefaultInstance();
            }

            public QualifiedNameTable build() {
                MessageLite buildPartial = buildPartial();
                if (buildPartial.isInitialized()) {
                    return buildPartial;
                }
                throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
            }

            public QualifiedNameTable buildPartial() {
                QualifiedNameTable qualifiedNameTable = new QualifiedNameTable((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                if ((this.bitField0_ & 1) == 1) {
                    this.qualifiedName_ = Collections.unmodifiableList(this.qualifiedName_);
                    this.bitField0_ &= -2;
                }
                qualifiedNameTable.qualifiedName_ = this.qualifiedName_;
                return qualifiedNameTable;
            }

            public Builder mergeFrom(QualifiedNameTable qualifiedNameTable) {
                if (qualifiedNameTable == QualifiedNameTable.getDefaultInstance()) {
                    return this;
                }
                if (!qualifiedNameTable.qualifiedName_.isEmpty()) {
                    if (this.qualifiedName_.isEmpty()) {
                        this.qualifiedName_ = qualifiedNameTable.qualifiedName_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureQualifiedNameIsMutable();
                        this.qualifiedName_.addAll(qualifiedNameTable.qualifiedName_);
                    }
                }
                setUnknownFields(getUnknownFields().concat(qualifiedNameTable.unknownFields));
                return this;
            }

            public final boolean isInitialized() {
                for (int i = 0; i < getQualifiedNameCount(); i++) {
                    if (!getQualifiedName(i).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                QualifiedNameTable qualifiedNameTable;
                QualifiedNameTable qualifiedNameTable2 = null;
                try {
                    QualifiedNameTable qualifiedNameTable3 = (QualifiedNameTable) QualifiedNameTable.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                    if (qualifiedNameTable3 != null) {
                        mergeFrom(qualifiedNameTable3);
                    }
                    return this;
                } catch (CodedInputStream codedInputStream2) {
                    qualifiedNameTable = (QualifiedNameTable) codedInputStream2.getUnfinishedMessage();
                    throw codedInputStream2;
                } catch (Throwable th) {
                    codedInputStream2 = th;
                    qualifiedNameTable2 = qualifiedNameTable;
                }
                if (qualifiedNameTable2 != null) {
                    mergeFrom(qualifiedNameTable2);
                }
                throw codedInputStream2;
            }

            private void ensureQualifiedNameIsMutable() {
                if ((this.bitField0_ & 1) != 1) {
                    this.qualifiedName_ = new ArrayList(this.qualifiedName_);
                    this.bitField0_ |= 1;
                }
            }

            public int getQualifiedNameCount() {
                return this.qualifiedName_.size();
            }

            public QualifiedName getQualifiedName(int i) {
                return (QualifiedName) this.qualifiedName_.get(i);
            }
        }

        public interface QualifiedNameOrBuilder extends MessageLiteOrBuilder {
        }

        public static final class QualifiedName extends GeneratedMessageLite implements QualifiedNameOrBuilder {
            public static Parser<QualifiedName> PARSER = new AbstractParser<QualifiedName>() {
                public QualifiedName parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new QualifiedName(codedInputStream, extensionRegistryLite);
                }
            };
            private static final QualifiedName defaultInstance = new QualifiedName(true);
            private int bitField0_;
            private Kind kind_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private int parentQualifiedName_;
            private int shortName_;
            private final ByteString unknownFields;

            public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<QualifiedName, Builder> implements QualifiedNameOrBuilder {
                private int bitField0_;
                private Kind kind_ = Kind.PACKAGE;
                private int parentQualifiedName_ = -1;
                private int shortName_;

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

                public QualifiedName getDefaultInstanceForType() {
                    return QualifiedName.getDefaultInstance();
                }

                public QualifiedName build() {
                    MessageLite buildPartial = buildPartial();
                    if (buildPartial.isInitialized()) {
                        return buildPartial;
                    }
                    throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
                }

                public QualifiedName buildPartial() {
                    QualifiedName qualifiedName = new QualifiedName((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                    int i = this.bitField0_;
                    int i2 = 1;
                    if ((i & 1) != 1) {
                        i2 = 0;
                    }
                    qualifiedName.parentQualifiedName_ = this.parentQualifiedName_;
                    if ((i & 2) == 2) {
                        i2 |= 2;
                    }
                    qualifiedName.shortName_ = this.shortName_;
                    if ((i & 4) == 4) {
                        i2 |= 4;
                    }
                    qualifiedName.kind_ = this.kind_;
                    qualifiedName.bitField0_ = i2;
                    return qualifiedName;
                }

                public Builder mergeFrom(QualifiedName qualifiedName) {
                    if (qualifiedName == QualifiedName.getDefaultInstance()) {
                        return this;
                    }
                    if (qualifiedName.hasParentQualifiedName()) {
                        setParentQualifiedName(qualifiedName.getParentQualifiedName());
                    }
                    if (qualifiedName.hasShortName()) {
                        setShortName(qualifiedName.getShortName());
                    }
                    if (qualifiedName.hasKind()) {
                        setKind(qualifiedName.getKind());
                    }
                    setUnknownFields(getUnknownFields().concat(qualifiedName.unknownFields));
                    return this;
                }

                public final boolean isInitialized() {
                    return hasShortName();
                }

                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    QualifiedName qualifiedName;
                    QualifiedName qualifiedName2 = null;
                    try {
                        QualifiedName qualifiedName3 = (QualifiedName) QualifiedName.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (qualifiedName3 != null) {
                            mergeFrom(qualifiedName3);
                        }
                        return this;
                    } catch (CodedInputStream codedInputStream2) {
                        qualifiedName = (QualifiedName) codedInputStream2.getUnfinishedMessage();
                        throw codedInputStream2;
                    } catch (
/*
Method generation error in method: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.Builder.mergeFrom(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$QualifiedNameTable$QualifiedName$Builder
java.lang.NullPointerException
	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:126)
	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:310)
	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:292)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:63)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(RegionGen.java:87)
	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:53)
	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:187)
	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:330)
	at jadx.core.codegen.ClassGen.addMethods(ClassGen.java:267)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:230)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.addInnerClasses(ClassGen.java:243)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:229)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.addInnerClasses(ClassGen.java:243)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:229)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.addInnerClasses(ClassGen.java:243)
	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:229)
	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:120)
	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:85)
	at jadx.core.codegen.CodeGen.visit(CodeGen.java:19)
	at jadx.core.ProcessClass.process(ProcessClass.java:40)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)

*/

                    public Builder setParentQualifiedName(int i) {
                        this.bitField0_ |= 1;
                        this.parentQualifiedName_ = r2;
                        return this;
                    }

                    public boolean hasShortName() {
                        return (this.bitField0_ & 2) == 2;
                    }

                    public Builder setShortName(int i) {
                        this.bitField0_ |= 2;
                        this.shortName_ = r2;
                        return this;
                    }

                    public Builder setKind(Kind kind) {
                        if (r2 != null) {
                            this.bitField0_ |= 4;
                            this.kind_ = r2;
                            return this;
                        }
                        throw new NullPointerException();
                    }
                }

                public enum Kind implements EnumLite {
                    CLASS(0, 0),
                    PACKAGE(1, 1),
                    LOCAL(2, 2);
                    
                    private static EnumLiteMap<Kind> internalValueMap;
                    private final int value;

                    static {
                        internalValueMap = new EnumLiteMap<Kind>() {
                            public Kind findValueByNumber(int i) {
                                return Kind.valueOf(r1);
                            }
                        };
                    }

                    public final int getNumber() {
                        return this.value;
                    }

                    public static Kind valueOf(int i) {
                        if (r1 == 0) {
                            return CLASS;
                        }
                        if (r1 != 1) {
                            return r1 != 2 ? 0 : LOCAL;
                        } else {
                            return PACKAGE;
                        }
                    }

                    private Kind(int i, int i2) {
                        this.value = r4;
                    }
                }

                private QualifiedName(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
                    super(r2);
                    this.memoizedIsInitialized = (byte) -1;
                    this.memoizedSerializedSize = -1;
                    this.unknownFields = r2.getUnknownFields();
                }

                private QualifiedName(boolean z) {
                    this.memoizedIsInitialized = (byte) -1;
                    this.memoizedSerializedSize = -1;
                    this.unknownFields = ByteString.EMPTY;
                }

                public static QualifiedName getDefaultInstance() {
                    return defaultInstance;
                }

                public QualifiedName getDefaultInstanceForType() {
                    return defaultInstance;
                }

                private QualifiedName(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r8, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r9) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
                    /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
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
                    if (r3 != 0) goto L_0x0092;
                L_0x0017:
                    r4 = r8.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    if (r4 == 0) goto L_0x0063;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                L_0x001d:
                    r5 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    if (r4 == r5) goto L_0x0057;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                L_0x0021:
                    r5 = 16;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    if (r4 == r5) goto L_0x004a;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                L_0x0025:
                    r5 = 24;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    if (r4 == r5) goto L_0x0030;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                L_0x0029:
                    r4 = r7.parseUnknownField(r8, r2, r9, r4);	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    if (r4 != 0) goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                L_0x002f:
                    goto L_0x0063;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                L_0x0030:
                    r5 = r8.readEnum();	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.Kind.valueOf(r5);	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    if (r6 != 0) goto L_0x0041;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                L_0x003a:
                    r2.writeRawVarint32(r4);	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r2.writeRawVarint32(r5);	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                L_0x0041:
                    r4 = r7.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r4 = r4 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r7.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r7.kind_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                L_0x004a:
                    r4 = r7.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r4 = r4 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r7.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r4 = r8.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r7.shortName_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                L_0x0057:
                    r4 = r7.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r4 = r4 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r7.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r4 = r8.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    r7.parentQualifiedName_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x0076, IOException -> 0x0067 }
                    goto L_0x0015;
                L_0x0063:
                    r3 = 1;
                    goto L_0x0015;
                L_0x0065:
                    r8 = move-exception;
                    goto L_0x007c;
                L_0x0067:
                    r8 = move-exception;
                    r9 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x0065 }
                    r8 = r8.getMessage();	 Catch:{ all -> 0x0065 }
                    r9.<init>(r8);	 Catch:{ all -> 0x0065 }
                    r8 = r9.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0065 }
                    throw r8;	 Catch:{ all -> 0x0065 }
                L_0x0076:
                    r8 = move-exception;	 Catch:{ all -> 0x0065 }
                    r8 = r8.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0065 }
                    throw r8;	 Catch:{ all -> 0x0065 }
                L_0x007c:
                    r2.flush();	 Catch:{ IOException -> 0x007f, all -> 0x0086 }
                L_0x007f:
                    r9 = r0.toByteString();
                    r7.unknownFields = r9;
                    goto L_0x008e;
                L_0x0086:
                    r8 = move-exception;
                    r9 = r0.toByteString();
                    r7.unknownFields = r9;
                    throw r8;
                L_0x008e:
                    r7.makeExtensionsImmutable();
                    throw r8;
                L_0x0092:
                    r2.flush();	 Catch:{ IOException -> 0x0095, all -> 0x009c }
                L_0x0095:
                    r8 = r0.toByteString();
                    r7.unknownFields = r8;
                    goto L_0x00a4;
                L_0x009c:
                    r8 = move-exception;
                    r9 = r0.toByteString();
                    r7.unknownFields = r9;
                    throw r8;
                L_0x00a4:
                    r7.makeExtensionsImmutable();
                    return;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
                }

                static {
                    defaultInstance.initFields();
                }

                public Parser<QualifiedName> getParserForType() {
                    return PARSER;
                }

                public boolean hasParentQualifiedName() {
                    return (this.bitField0_ & 1) == 1;
                }

                public int getParentQualifiedName() {
                    return this.parentQualifiedName_;
                }

                public boolean hasShortName() {
                    return (this.bitField0_ & 2) == 2;
                }

                public int getShortName() {
                    return this.shortName_;
                }

                public boolean hasKind() {
                    return (this.bitField0_ & 4) == 4;
                }

                public Kind getKind() {
                    return this.kind_;
                }

                private void initFields() {
                    this.parentQualifiedName_ = -1;
                    this.shortName_ = 0;
                    this.kind_ = Kind.PACKAGE;
                }

                public final boolean isInitialized() {
                    byte b = this.memoizedIsInitialized;
                    if (b == (byte) 1) {
                        return true;
                    }
                    if (b == (byte) 0) {
                        return false;
                    }
                    if (hasShortName()) {
                        this.memoizedIsInitialized = (byte) 1;
                        return true;
                    }
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }

                public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                    getSerializedSize();
                    if ((this.bitField0_ & 1) == 1) {
                        r3.writeInt32(1, this.parentQualifiedName_);
                    }
                    if ((this.bitField0_ & 2) == 2) {
                        r3.writeInt32(2, this.shortName_);
                    }
                    if ((this.bitField0_ & 4) == 4) {
                        r3.writeEnum(3, this.kind_.getNumber());
                    }
                    r3.writeRawBytes(this.unknownFields);
                }

                public int getSerializedSize() {
                    int i = this.memoizedSerializedSize;
                    if (i != -1) {
                        return i;
                    }
                    i = 0;
                    if ((this.bitField0_ & 1) == 1) {
                        i = 0 + CodedOutputStream.computeInt32Size(1, this.parentQualifiedName_);
                    }
                    if ((this.bitField0_ & 2) == 2) {
                        i += CodedOutputStream.computeInt32Size(2, this.shortName_);
                    }
                    if ((this.bitField0_ & 4) == 4) {
                        i += CodedOutputStream.computeEnumSize(3, this.kind_.getNumber());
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

                public static Builder newBuilder(QualifiedName qualifiedName) {
                    return newBuilder().mergeFrom(r1);
                }

                public Builder toBuilder() {
                    return newBuilder(this);
                }
            }

            private QualifiedNameTable(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
                super(r2);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = r2.getUnknownFields();
            }

            private QualifiedNameTable(boolean z) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }

            public static QualifiedNameTable getDefaultInstance() {
                return defaultInstance;
            }

            public QualifiedNameTable getDefaultInstanceForType() {
                return defaultInstance;
            }

            private QualifiedNameTable(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r8, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r9) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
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
                r4 = 0;
            L_0x0016:
                if (r3 != 0) goto L_0x007d;
            L_0x0018:
                r5 = r8.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                if (r5 == 0) goto L_0x0042;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x001e:
                r6 = 10;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                if (r5 == r6) goto L_0x0029;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x0022:
                r5 = r7.parseUnknownField(r8, r2, r9, r5);	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                if (r5 != 0) goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x0028:
                goto L_0x0042;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x0029:
                r5 = r4 & 1;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                if (r5 == r1) goto L_0x0036;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x002d:
                r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r7.qualifiedName_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r4 = r4 | 1;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x0036:
                r5 = r7.qualifiedName_;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r6 = r8.readMessage(r6, r9);	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r5.add(r6);	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                goto L_0x0016;
            L_0x0042:
                r3 = 1;
                goto L_0x0016;
            L_0x0044:
                r8 = move-exception;
                goto L_0x005b;
            L_0x0046:
                r8 = move-exception;
                r9 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x0044 }
                r8 = r8.getMessage();	 Catch:{ all -> 0x0044 }
                r9.<init>(r8);	 Catch:{ all -> 0x0044 }
                r8 = r9.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0044 }
                throw r8;	 Catch:{ all -> 0x0044 }
            L_0x0055:
                r8 = move-exception;	 Catch:{ all -> 0x0044 }
                r8 = r8.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0044 }
                throw r8;	 Catch:{ all -> 0x0044 }
            L_0x005b:
                r9 = r4 & 1;
                if (r9 != r1) goto L_0x0067;
            L_0x005f:
                r9 = r7.qualifiedName_;
                r9 = java.util.Collections.unmodifiableList(r9);
                r7.qualifiedName_ = r9;
            L_0x0067:
                r2.flush();	 Catch:{ IOException -> 0x006a, all -> 0x0071 }
            L_0x006a:
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                goto L_0x0079;
            L_0x0071:
                r8 = move-exception;
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                throw r8;
            L_0x0079:
                r7.makeExtensionsImmutable();
                throw r8;
            L_0x007d:
                r8 = r4 & 1;
                if (r8 != r1) goto L_0x0089;
            L_0x0081:
                r8 = r7.qualifiedName_;
                r8 = java.util.Collections.unmodifiableList(r8);
                r7.qualifiedName_ = r8;
            L_0x0089:
                r2.flush();	 Catch:{ IOException -> 0x008c, all -> 0x0093 }
            L_0x008c:
                r8 = r0.toByteString();
                r7.unknownFields = r8;
                goto L_0x009b;
            L_0x0093:
                r8 = move-exception;
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                throw r8;
            L_0x009b:
                r7.makeExtensionsImmutable();
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
            }

            static {
                defaultInstance.initFields();
            }

            public Parser<QualifiedNameTable> getParserForType() {
                return PARSER;
            }

            public int getQualifiedNameCount() {
                return this.qualifiedName_.size();
            }

            public QualifiedName getQualifiedName(int i) {
                return (QualifiedName) this.qualifiedName_.get(r2);
            }

            private void initFields() {
                this.qualifiedName_ = Collections.emptyList();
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
                while (i < getQualifiedNameCount()) {
                    if (getQualifiedName(i).isInitialized()) {
                        i++;
                    } else {
                        this.memoizedIsInitialized = (byte) 0;
                        return false;
                    }
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                for (int i = 0; i < this.qualifiedName_.size(); i++) {
                    r4.writeMessage(1, (MessageLite) this.qualifiedName_.get(i));
                }
                r4.writeRawBytes(this.unknownFields);
            }

            public int getSerializedSize() {
                int i = this.memoizedSerializedSize;
                if (i != -1) {
                    return i;
                }
                int i2 = 0;
                for (i = 0; i < this.qualifiedName_.size(); i++) {
                    i2 += CodedOutputStream.computeMessageSize(1, (MessageLite) this.qualifiedName_.get(i));
                }
                i2 += this.unknownFields.size();
                this.memoizedSerializedSize = i2;
                return i2;
            }

            public static Builder newBuilder() {
                return Builder.create();
            }

            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder(QualifiedNameTable qualifiedNameTable) {
                return newBuilder().mergeFrom(r1);
            }

            public Builder toBuilder() {
                return newBuilder(this);
            }
        }

        public interface StringTableOrBuilder extends MessageLiteOrBuilder {
        }

        public static final class StringTable extends GeneratedMessageLite implements StringTableOrBuilder {
            public static Parser<StringTable> PARSER = new AbstractParser<StringTable>() {
                public StringTable parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new StringTable(codedInputStream, extensionRegistryLite);
                }
            };
            private static final StringTable defaultInstance = new StringTable(true);
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private LazyStringList string_;
            private final ByteString unknownFields;

            public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<StringTable, Builder> implements StringTableOrBuilder {
                private int bitField0_;
                private LazyStringList string_ = LazyStringArrayList.EMPTY;

                private void maybeForceBuilderInitialization() {
                }

                public final boolean isInitialized() {
                    return true;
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

                public StringTable getDefaultInstanceForType() {
                    return StringTable.getDefaultInstance();
                }

                public StringTable build() {
                    MessageLite buildPartial = buildPartial();
                    if (buildPartial.isInitialized()) {
                        return buildPartial;
                    }
                    throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
                }

                public StringTable buildPartial() {
                    StringTable stringTable = new StringTable((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                    if ((this.bitField0_ & 1) == 1) {
                        this.string_ = this.string_.getUnmodifiableView();
                        this.bitField0_ &= -2;
                    }
                    stringTable.string_ = this.string_;
                    return stringTable;
                }

                public Builder mergeFrom(StringTable stringTable) {
                    if (stringTable == StringTable.getDefaultInstance()) {
                        return this;
                    }
                    if (!stringTable.string_.isEmpty()) {
                        if (this.string_.isEmpty()) {
                            this.string_ = stringTable.string_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureStringIsMutable();
                            this.string_.addAll(stringTable.string_);
                        }
                    }
                    setUnknownFields(getUnknownFields().concat(stringTable.unknownFields));
                    return this;
                }

                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    StringTable stringTable;
                    StringTable stringTable2 = null;
                    try {
                        StringTable stringTable3 = (StringTable) StringTable.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (stringTable3 != null) {
                            mergeFrom(stringTable3);
                        }
                        return this;
                    } catch (CodedInputStream codedInputStream2) {
                        stringTable = (StringTable) codedInputStream2.getUnfinishedMessage();
                        throw codedInputStream2;
                    } catch (Throwable th) {
                        codedInputStream2 = th;
                        stringTable2 = stringTable;
                    }
                    if (stringTable2 != null) {
                        mergeFrom(stringTable2);
                    }
                    throw codedInputStream2;
                }

                private void ensureStringIsMutable() {
                    if ((this.bitField0_ & 1) != 1) {
                        this.string_ = new LazyStringArrayList(this.string_);
                        this.bitField0_ |= 1;
                    }
                }
            }

            private StringTable(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }

            private StringTable(boolean z) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }

            public static StringTable getDefaultInstance() {
                return defaultInstance;
            }

            public StringTable getDefaultInstanceForType() {
                return defaultInstance;
            }

            private StringTable(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r8, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r9) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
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
                r4 = 0;
            L_0x0016:
                if (r3 != 0) goto L_0x007b;
            L_0x0018:
                r5 = r8.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
                if (r5 == 0) goto L_0x0040;	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
            L_0x001e:
                r6 = 10;	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
                if (r5 == r6) goto L_0x0029;	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
            L_0x0022:
                r5 = r7.parseUnknownField(r8, r2, r9, r5);	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
                if (r5 != 0) goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
            L_0x0028:
                goto L_0x0040;	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
            L_0x0029:
                r5 = r8.readBytes();	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
                r6 = r4 & 1;	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
                if (r6 == r1) goto L_0x003a;	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
            L_0x0031:
                r6 = new kotlin.reflect.jvm.internal.impl.protobuf.LazyStringArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
                r6.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
                r7.string_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
                r4 = r4 | 1;	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
            L_0x003a:
                r6 = r7.string_;	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
                r6.add(r5);	 Catch:{ InvalidProtocolBufferException -> 0x0053, IOException -> 0x0044 }
                goto L_0x0016;
            L_0x0040:
                r3 = 1;
                goto L_0x0016;
            L_0x0042:
                r8 = move-exception;
                goto L_0x0059;
            L_0x0044:
                r8 = move-exception;
                r9 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x0042 }
                r8 = r8.getMessage();	 Catch:{ all -> 0x0042 }
                r9.<init>(r8);	 Catch:{ all -> 0x0042 }
                r8 = r9.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0042 }
                throw r8;	 Catch:{ all -> 0x0042 }
            L_0x0053:
                r8 = move-exception;	 Catch:{ all -> 0x0042 }
                r8 = r8.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0042 }
                throw r8;	 Catch:{ all -> 0x0042 }
            L_0x0059:
                r9 = r4 & 1;
                if (r9 != r1) goto L_0x0065;
            L_0x005d:
                r9 = r7.string_;
                r9 = r9.getUnmodifiableView();
                r7.string_ = r9;
            L_0x0065:
                r2.flush();	 Catch:{ IOException -> 0x0068, all -> 0x006f }
            L_0x0068:
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                goto L_0x0077;
            L_0x006f:
                r8 = move-exception;
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                throw r8;
            L_0x0077:
                r7.makeExtensionsImmutable();
                throw r8;
            L_0x007b:
                r8 = r4 & 1;
                if (r8 != r1) goto L_0x0087;
            L_0x007f:
                r8 = r7.string_;
                r8 = r8.getUnmodifiableView();
                r7.string_ = r8;
            L_0x0087:
                r2.flush();	 Catch:{ IOException -> 0x008a, all -> 0x0091 }
            L_0x008a:
                r8 = r0.toByteString();
                r7.unknownFields = r8;
                goto L_0x0099;
            L_0x0091:
                r8 = move-exception;
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                throw r8;
            L_0x0099:
                r7.makeExtensionsImmutable();
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
            }

            static {
                defaultInstance.initFields();
            }

            public Parser<StringTable> getParserForType() {
                return PARSER;
            }

            public ProtocolStringList getStringList() {
                return this.string_;
            }

            public String getString(int i) {
                return (String) this.string_.get(i);
            }

            private void initFields() {
                this.string_ = LazyStringArrayList.EMPTY;
            }

            public final boolean isInitialized() {
                byte b = this.memoizedIsInitialized;
                if (b == (byte) 1) {
                    return true;
                }
                if (b == (byte) 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                for (int i = 0; i < this.string_.size(); i++) {
                    codedOutputStream.writeBytes(1, this.string_.getByteString(i));
                }
                codedOutputStream.writeRawBytes(this.unknownFields);
            }

            public int getSerializedSize() {
                int i = this.memoizedSerializedSize;
                if (i != -1) {
                    return i;
                }
                int i2 = 0;
                for (int i3 = 0; i3 < this.string_.size(); i3++) {
                    i2 += CodedOutputStream.computeBytesSizeNoTag(this.string_.getByteString(i3));
                }
                i = ((0 + i2) + (getStringList().size() * 1)) + this.unknownFields.size();
                this.memoizedSerializedSize = i;
                return i;
            }

            public static Builder newBuilder() {
                return Builder.create();
            }

            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder(StringTable stringTable) {
                return newBuilder().mergeFrom(stringTable);
            }

            public Builder toBuilder() {
                return newBuilder(this);
            }
        }

        public interface TypeAliasOrBuilder extends ExtendableMessageOrBuilder {
        }

        public interface TypeOrBuilder extends ExtendableMessageOrBuilder {
        }

        public interface TypeParameterOrBuilder extends ExtendableMessageOrBuilder {
        }

        public interface TypeTableOrBuilder extends MessageLiteOrBuilder {
        }

        public static final class TypeTable extends GeneratedMessageLite implements TypeTableOrBuilder {
            public static Parser<TypeTable> PARSER = new AbstractParser<TypeTable>() {
                public TypeTable parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new TypeTable(codedInputStream, extensionRegistryLite);
                }
            };
            private static final TypeTable defaultInstance = new TypeTable(true);
            private int bitField0_;
            private int firstNullable_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private List<ProtoBuf$Type> type_;
            private final ByteString unknownFields;

            public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<TypeTable, Builder> implements TypeTableOrBuilder {
                private int bitField0_;
                private int firstNullable_ = -1;
                private List<ProtoBuf$Type> type_ = Collections.emptyList();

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

                public TypeTable getDefaultInstanceForType() {
                    return TypeTable.getDefaultInstance();
                }

                public TypeTable build() {
                    MessageLite buildPartial = buildPartial();
                    if (buildPartial.isInitialized()) {
                        return buildPartial;
                    }
                    throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
                }

                public TypeTable buildPartial() {
                    TypeTable typeTable = new TypeTable((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                    int i = this.bitField0_;
                    int i2 = 1;
                    if ((i & 1) == 1) {
                        this.type_ = Collections.unmodifiableList(this.type_);
                        this.bitField0_ &= -2;
                    }
                    typeTable.type_ = this.type_;
                    if ((i & 2) != 2) {
                        i2 = 0;
                    }
                    typeTable.firstNullable_ = this.firstNullable_;
                    typeTable.bitField0_ = i2;
                    return typeTable;
                }

                public Builder mergeFrom(TypeTable typeTable) {
                    if (typeTable == TypeTable.getDefaultInstance()) {
                        return this;
                    }
                    if (!typeTable.type_.isEmpty()) {
                        if (this.type_.isEmpty()) {
                            this.type_ = typeTable.type_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureTypeIsMutable();
                            this.type_.addAll(typeTable.type_);
                        }
                    }
                    if (typeTable.hasFirstNullable()) {
                        setFirstNullable(typeTable.getFirstNullable());
                    }
                    setUnknownFields(getUnknownFields().concat(typeTable.unknownFields));
                    return this;
                }

                public final boolean isInitialized() {
                    for (int i = 0; i < getTypeCount(); i++) {
                        if (!getType(i).isInitialized()) {
                            return false;
                        }
                    }
                    return true;
                }

                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    TypeTable typeTable;
                    TypeTable typeTable2 = null;
                    try {
                        TypeTable typeTable3 = (TypeTable) TypeTable.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (typeTable3 != null) {
                            mergeFrom(typeTable3);
                        }
                        return this;
                    } catch (CodedInputStream codedInputStream2) {
                        typeTable = (TypeTable) codedInputStream2.getUnfinishedMessage();
                        throw codedInputStream2;
                    } catch (Throwable th) {
                        codedInputStream2 = th;
                        typeTable2 = typeTable;
                    }
                    if (typeTable2 != null) {
                        mergeFrom(typeTable2);
                    }
                    throw codedInputStream2;
                }

                private void ensureTypeIsMutable() {
                    if ((this.bitField0_ & 1) != 1) {
                        this.type_ = new ArrayList(this.type_);
                        this.bitField0_ |= 1;
                    }
                }

                public int getTypeCount() {
                    return this.type_.size();
                }

                public ProtoBuf$Type getType(int i) {
                    return (ProtoBuf$Type) this.type_.get(i);
                }

                public Builder setFirstNullable(int i) {
                    this.bitField0_ |= 2;
                    this.firstNullable_ = i;
                    return this;
                }
            }

            private TypeTable(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }

            private TypeTable(boolean z) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }

            public static TypeTable getDefaultInstance() {
                return defaultInstance;
            }

            public TypeTable getDefaultInstanceForType() {
                return defaultInstance;
            }

            private TypeTable(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r8, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r9) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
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
                r4 = 0;
            L_0x0016:
                if (r3 != 0) goto L_0x008d;
            L_0x0018:
                r5 = r8.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                if (r5 == 0) goto L_0x0052;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
            L_0x001e:
                r6 = 10;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                if (r5 == r6) goto L_0x0039;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
            L_0x0022:
                r6 = 16;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                if (r5 == r6) goto L_0x002d;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
            L_0x0026:
                r5 = r7.parseUnknownField(r8, r2, r9, r5);	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                if (r5 != 0) goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
            L_0x002c:
                goto L_0x0052;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
            L_0x002d:
                r5 = r7.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                r5 = r5 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                r7.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                r5 = r8.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                r7.firstNullable_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
            L_0x0039:
                r5 = r4 & 1;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                if (r5 == r1) goto L_0x0046;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
            L_0x003d:
                r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                r7.type_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                r4 = r4 | 1;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
            L_0x0046:
                r5 = r7.type_;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                r6 = r8.readMessage(r6, r9);	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                r5.add(r6);	 Catch:{ InvalidProtocolBufferException -> 0x0065, IOException -> 0x0056 }
                goto L_0x0016;
            L_0x0052:
                r3 = 1;
                goto L_0x0016;
            L_0x0054:
                r8 = move-exception;
                goto L_0x006b;
            L_0x0056:
                r8 = move-exception;
                r9 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x0054 }
                r8 = r8.getMessage();	 Catch:{ all -> 0x0054 }
                r9.<init>(r8);	 Catch:{ all -> 0x0054 }
                r8 = r9.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0054 }
                throw r8;	 Catch:{ all -> 0x0054 }
            L_0x0065:
                r8 = move-exception;	 Catch:{ all -> 0x0054 }
                r8 = r8.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0054 }
                throw r8;	 Catch:{ all -> 0x0054 }
            L_0x006b:
                r9 = r4 & 1;
                if (r9 != r1) goto L_0x0077;
            L_0x006f:
                r9 = r7.type_;
                r9 = java.util.Collections.unmodifiableList(r9);
                r7.type_ = r9;
            L_0x0077:
                r2.flush();	 Catch:{ IOException -> 0x007a, all -> 0x0081 }
            L_0x007a:
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                goto L_0x0089;
            L_0x0081:
                r8 = move-exception;
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                throw r8;
            L_0x0089:
                r7.makeExtensionsImmutable();
                throw r8;
            L_0x008d:
                r8 = r4 & 1;
                if (r8 != r1) goto L_0x0099;
            L_0x0091:
                r8 = r7.type_;
                r8 = java.util.Collections.unmodifiableList(r8);
                r7.type_ = r8;
            L_0x0099:
                r2.flush();	 Catch:{ IOException -> 0x009c, all -> 0x00a3 }
            L_0x009c:
                r8 = r0.toByteString();
                r7.unknownFields = r8;
                goto L_0x00ab;
            L_0x00a3:
                r8 = move-exception;
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                throw r8;
            L_0x00ab:
                r7.makeExtensionsImmutable();
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
            }

            static {
                defaultInstance.initFields();
            }

            public Parser<TypeTable> getParserForType() {
                return PARSER;
            }

            public List<ProtoBuf$Type> getTypeList() {
                return this.type_;
            }

            public int getTypeCount() {
                return this.type_.size();
            }

            public ProtoBuf$Type getType(int i) {
                return (ProtoBuf$Type) this.type_.get(i);
            }

            public boolean hasFirstNullable() {
                return (this.bitField0_ & 1) == 1;
            }

            public int getFirstNullable() {
                return this.firstNullable_;
            }

            private void initFields() {
                this.type_ = Collections.emptyList();
                this.firstNullable_ = -1;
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
                while (i < getTypeCount()) {
                    if (getType(i).isInitialized()) {
                        i++;
                    } else {
                        this.memoizedIsInitialized = (byte) 0;
                        return false;
                    }
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                for (int i = 0; i < this.type_.size(); i++) {
                    codedOutputStream.writeMessage(1, (MessageLite) this.type_.get(i));
                }
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.writeInt32(2, this.firstNullable_);
                }
                codedOutputStream.writeRawBytes(this.unknownFields);
            }

            public int getSerializedSize() {
                int i = this.memoizedSerializedSize;
                if (i != -1) {
                    return i;
                }
                int i2 = 0;
                for (i = 0; i < this.type_.size(); i++) {
                    i2 += CodedOutputStream.computeMessageSize(1, (MessageLite) this.type_.get(i));
                }
                if ((this.bitField0_ & 1) == 1) {
                    i2 += CodedOutputStream.computeInt32Size(2, this.firstNullable_);
                }
                i2 += this.unknownFields.size();
                this.memoizedSerializedSize = i2;
                return i2;
            }

            public static Builder newBuilder() {
                return Builder.create();
            }

            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder(TypeTable typeTable) {
                return newBuilder().mergeFrom(typeTable);
            }

            public Builder toBuilder() {
                return newBuilder(this);
            }
        }

        public interface ValueParameterOrBuilder extends ExtendableMessageOrBuilder {
        }

        public interface VersionRequirementOrBuilder extends MessageLiteOrBuilder {
        }

        public static final class VersionRequirement extends GeneratedMessageLite implements VersionRequirementOrBuilder {
            public static Parser<VersionRequirement> PARSER = new AbstractParser<VersionRequirement>() {
                public VersionRequirement parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new VersionRequirement(codedInputStream, extensionRegistryLite);
                }
            };
            private static final VersionRequirement defaultInstance = new VersionRequirement(true);
            private int bitField0_;
            private int errorCode_;
            private Level level_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private int message_;
            private final ByteString unknownFields;
            private int versionFull_;
            private VersionKind versionKind_;
            private int version_;

            public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<VersionRequirement, Builder> implements VersionRequirementOrBuilder {
                private int bitField0_;
                private int errorCode_;
                private Level level_ = Level.ERROR;
                private int message_;
                private int versionFull_;
                private VersionKind versionKind_ = VersionKind.LANGUAGE_VERSION;
                private int version_;

                private void maybeForceBuilderInitialization() {
                }

                public final boolean isInitialized() {
                    return true;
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

                public VersionRequirement getDefaultInstanceForType() {
                    return VersionRequirement.getDefaultInstance();
                }

                public VersionRequirement build() {
                    MessageLite buildPartial = buildPartial();
                    if (buildPartial.isInitialized()) {
                        return buildPartial;
                    }
                    throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
                }

                public VersionRequirement buildPartial() {
                    VersionRequirement versionRequirement = new VersionRequirement((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                    int i = this.bitField0_;
                    int i2 = 1;
                    if ((i & 1) != 1) {
                        i2 = 0;
                    }
                    versionRequirement.version_ = this.version_;
                    if ((i & 2) == 2) {
                        i2 |= 2;
                    }
                    versionRequirement.versionFull_ = this.versionFull_;
                    if ((i & 4) == 4) {
                        i2 |= 4;
                    }
                    versionRequirement.level_ = this.level_;
                    if ((i & 8) == 8) {
                        i2 |= 8;
                    }
                    versionRequirement.errorCode_ = this.errorCode_;
                    if ((i & 16) == 16) {
                        i2 |= 16;
                    }
                    versionRequirement.message_ = this.message_;
                    if ((i & 32) == 32) {
                        i2 |= 32;
                    }
                    versionRequirement.versionKind_ = this.versionKind_;
                    versionRequirement.bitField0_ = i2;
                    return versionRequirement;
                }

                public Builder mergeFrom(VersionRequirement versionRequirement) {
                    if (versionRequirement == VersionRequirement.getDefaultInstance()) {
                        return this;
                    }
                    if (versionRequirement.hasVersion()) {
                        setVersion(versionRequirement.getVersion());
                    }
                    if (versionRequirement.hasVersionFull()) {
                        setVersionFull(versionRequirement.getVersionFull());
                    }
                    if (versionRequirement.hasLevel()) {
                        setLevel(versionRequirement.getLevel());
                    }
                    if (versionRequirement.hasErrorCode()) {
                        setErrorCode(versionRequirement.getErrorCode());
                    }
                    if (versionRequirement.hasMessage()) {
                        setMessage(versionRequirement.getMessage());
                    }
                    if (versionRequirement.hasVersionKind()) {
                        setVersionKind(versionRequirement.getVersionKind());
                    }
                    setUnknownFields(getUnknownFields().concat(versionRequirement.unknownFields));
                    return this;
                }

                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    VersionRequirement versionRequirement;
                    VersionRequirement versionRequirement2 = null;
                    try {
                        VersionRequirement versionRequirement3 = (VersionRequirement) VersionRequirement.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (versionRequirement3 != null) {
                            mergeFrom(versionRequirement3);
                        }
                        return this;
                    } catch (CodedInputStream codedInputStream2) {
                        versionRequirement = (VersionRequirement) codedInputStream2.getUnfinishedMessage();
                        throw codedInputStream2;
                    } catch (Throwable th) {
                        codedInputStream2 = th;
                        versionRequirement2 = versionRequirement;
                    }
                    if (versionRequirement2 != null) {
                        mergeFrom(versionRequirement2);
                    }
                    throw codedInputStream2;
                }

                public Builder setVersion(int i) {
                    this.bitField0_ |= 1;
                    this.version_ = i;
                    return this;
                }

                public Builder setVersionFull(int i) {
                    this.bitField0_ |= 2;
                    this.versionFull_ = i;
                    return this;
                }

                public Builder setLevel(Level level) {
                    if (level != null) {
                        this.bitField0_ |= 4;
                        this.level_ = level;
                        return this;
                    }
                    throw new NullPointerException();
                }

                public Builder setErrorCode(int i) {
                    this.bitField0_ |= 8;
                    this.errorCode_ = i;
                    return this;
                }

                public Builder setMessage(int i) {
                    this.bitField0_ |= 16;
                    this.message_ = i;
                    return this;
                }

                public Builder setVersionKind(VersionKind versionKind) {
                    if (versionKind != null) {
                        this.bitField0_ |= 32;
                        this.versionKind_ = versionKind;
                        return this;
                    }
                    throw new NullPointerException();
                }
            }

            public enum Level implements EnumLite {
                WARNING(0, 0),
                ERROR(1, 1),
                HIDDEN(2, 2);
                
                private static EnumLiteMap<Level> internalValueMap;
                private final int value;

                static {
                    internalValueMap = new EnumLiteMap<Level>() {
                        public Level findValueByNumber(int i) {
                            return Level.valueOf(i);
                        }
                    };
                }

                public final int getNumber() {
                    return this.value;
                }

                public static Level valueOf(int i) {
                    if (i == 0) {
                        return WARNING;
                    }
                    if (i != 1) {
                        return i != 2 ? 0 : HIDDEN;
                    } else {
                        return ERROR;
                    }
                }

                private Level(int i, int i2) {
                    this.value = i2;
                }
            }

            public enum VersionKind implements EnumLite {
                LANGUAGE_VERSION(0, 0),
                COMPILER_VERSION(1, 1),
                API_VERSION(2, 2);
                
                private static EnumLiteMap<VersionKind> internalValueMap;
                private final int value;

                static {
                    internalValueMap = new EnumLiteMap<VersionKind>() {
                        public VersionKind findValueByNumber(int i) {
                            return VersionKind.valueOf(i);
                        }
                    };
                }

                public final int getNumber() {
                    return this.value;
                }

                public static VersionKind valueOf(int i) {
                    if (i == 0) {
                        return LANGUAGE_VERSION;
                    }
                    if (i != 1) {
                        return i != 2 ? 0 : API_VERSION;
                    } else {
                        return COMPILER_VERSION;
                    }
                }

                private VersionKind(int i, int i2) {
                    this.value = i2;
                }
            }

            private VersionRequirement(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }

            private VersionRequirement(boolean z) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }

            public static VersionRequirement getDefaultInstance() {
                return defaultInstance;
            }

            public VersionRequirement getDefaultInstanceForType() {
                return defaultInstance;
            }

            private VersionRequirement(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r9, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r10) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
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
            L_0x0015:
                if (r3 != 0) goto L_0x00d1;
            L_0x0017:
                r4 = r9.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                if (r4 == 0) goto L_0x00a1;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x001d:
                r5 = 8;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                if (r4 == r5) goto L_0x0094;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x0021:
                r6 = 16;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                if (r4 == r6) goto L_0x0087;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x0025:
                r7 = 24;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                if (r4 == r7) goto L_0x006d;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x0029:
                r7 = 32;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                if (r4 == r7) goto L_0x0061;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x002d:
                r5 = 40;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                if (r4 == r5) goto L_0x0055;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x0031:
                r5 = 48;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                if (r4 == r5) goto L_0x003c;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x0035:
                r4 = r8.parseUnknownField(r9, r2, r10, r4);	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                if (r4 != 0) goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x003b:
                goto L_0x00a1;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x003c:
                r5 = r9.readEnum();	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.VersionKind.valueOf(r5);	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                if (r6 != 0) goto L_0x004d;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x0046:
                r2.writeRawVarint32(r4);	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r2.writeRawVarint32(r5);	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x004d:
                r4 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r4 = r4 | r7;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.versionKind_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x0055:
                r4 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r4 = r4 | r6;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r4 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.message_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x0061:
                r4 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r4 = r4 | r5;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r4 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.errorCode_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x006d:
                r5 = r9.readEnum();	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.Level.valueOf(r5);	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                if (r6 != 0) goto L_0x007e;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x0077:
                r2.writeRawVarint32(r4);	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r2.writeRawVarint32(r5);	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x007e:
                r4 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r4 = r4 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.level_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x0087:
                r4 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r4 = r4 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r4 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.versionFull_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                goto L_0x0015;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
            L_0x0094:
                r4 = r8.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r4 = r4 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.bitField0_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r4 = r9.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                r8.version_ = r4;	 Catch:{ InvalidProtocolBufferException -> 0x00b5, IOException -> 0x00a6 }
                goto L_0x0015;
            L_0x00a1:
                r3 = 1;
                goto L_0x0015;
            L_0x00a4:
                r9 = move-exception;
                goto L_0x00bb;
            L_0x00a6:
                r9 = move-exception;
                r10 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x00a4 }
                r9 = r9.getMessage();	 Catch:{ all -> 0x00a4 }
                r10.<init>(r9);	 Catch:{ all -> 0x00a4 }
                r9 = r10.setUnfinishedMessage(r8);	 Catch:{ all -> 0x00a4 }
                throw r9;	 Catch:{ all -> 0x00a4 }
            L_0x00b5:
                r9 = move-exception;	 Catch:{ all -> 0x00a4 }
                r9 = r9.setUnfinishedMessage(r8);	 Catch:{ all -> 0x00a4 }
                throw r9;	 Catch:{ all -> 0x00a4 }
            L_0x00bb:
                r2.flush();	 Catch:{ IOException -> 0x00be, all -> 0x00c5 }
            L_0x00be:
                r10 = r0.toByteString();
                r8.unknownFields = r10;
                goto L_0x00cd;
            L_0x00c5:
                r9 = move-exception;
                r10 = r0.toByteString();
                r8.unknownFields = r10;
                throw r9;
            L_0x00cd:
                r8.makeExtensionsImmutable();
                throw r9;
            L_0x00d1:
                r2.flush();	 Catch:{ IOException -> 0x00d4, all -> 0x00db }
            L_0x00d4:
                r9 = r0.toByteString();
                r8.unknownFields = r9;
                goto L_0x00e3;
            L_0x00db:
                r9 = move-exception;
                r10 = r0.toByteString();
                r8.unknownFields = r10;
                throw r9;
            L_0x00e3:
                r8.makeExtensionsImmutable();
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
            }

            static {
                defaultInstance.initFields();
            }

            public Parser<VersionRequirement> getParserForType() {
                return PARSER;
            }

            public boolean hasVersion() {
                return (this.bitField0_ & 1) == 1;
            }

            public int getVersion() {
                return this.version_;
            }

            public boolean hasVersionFull() {
                return (this.bitField0_ & 2) == 2;
            }

            public int getVersionFull() {
                return this.versionFull_;
            }

            public boolean hasLevel() {
                return (this.bitField0_ & 4) == 4;
            }

            public Level getLevel() {
                return this.level_;
            }

            public boolean hasErrorCode() {
                return (this.bitField0_ & 8) == 8;
            }

            public int getErrorCode() {
                return this.errorCode_;
            }

            public boolean hasMessage() {
                return (this.bitField0_ & 16) == 16;
            }

            public int getMessage() {
                return this.message_;
            }

            public boolean hasVersionKind() {
                return (this.bitField0_ & 32) == 32;
            }

            public VersionKind getVersionKind() {
                return this.versionKind_;
            }

            private void initFields() {
                this.version_ = 0;
                this.versionFull_ = 0;
                this.level_ = Level.ERROR;
                this.errorCode_ = 0;
                this.message_ = 0;
                this.versionKind_ = VersionKind.LANGUAGE_VERSION;
            }

            public final boolean isInitialized() {
                byte b = this.memoizedIsInitialized;
                if (b == (byte) 1) {
                    return true;
                }
                if (b == (byte) 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                if ((this.bitField0_ & 1) == 1) {
                    codedOutputStream.writeInt32(1, this.version_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    codedOutputStream.writeInt32(2, this.versionFull_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    codedOutputStream.writeEnum(3, this.level_.getNumber());
                }
                if ((this.bitField0_ & 8) == 8) {
                    codedOutputStream.writeInt32(4, this.errorCode_);
                }
                if ((this.bitField0_ & 16) == 16) {
                    codedOutputStream.writeInt32(5, this.message_);
                }
                if ((this.bitField0_ & 32) == 32) {
                    codedOutputStream.writeEnum(6, this.versionKind_.getNumber());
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
                    i = 0 + CodedOutputStream.computeInt32Size(1, this.version_);
                }
                if ((this.bitField0_ & 2) == 2) {
                    i += CodedOutputStream.computeInt32Size(2, this.versionFull_);
                }
                if ((this.bitField0_ & 4) == 4) {
                    i += CodedOutputStream.computeEnumSize(3, this.level_.getNumber());
                }
                if ((this.bitField0_ & 8) == 8) {
                    i += CodedOutputStream.computeInt32Size(4, this.errorCode_);
                }
                if ((this.bitField0_ & 16) == 16) {
                    i += CodedOutputStream.computeInt32Size(5, this.message_);
                }
                if ((this.bitField0_ & 32) == 32) {
                    i += CodedOutputStream.computeEnumSize(6, this.versionKind_.getNumber());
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

            public static Builder newBuilder(VersionRequirement versionRequirement) {
                return newBuilder().mergeFrom(versionRequirement);
            }

            public Builder toBuilder() {
                return newBuilder(this);
            }
        }

        public interface VersionRequirementTableOrBuilder extends MessageLiteOrBuilder {
        }

        public static final class VersionRequirementTable extends GeneratedMessageLite implements VersionRequirementTableOrBuilder {
            public static Parser<VersionRequirementTable> PARSER = new AbstractParser<VersionRequirementTable>() {
                public VersionRequirementTable parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    return new VersionRequirementTable(codedInputStream, extensionRegistryLite);
                }
            };
            private static final VersionRequirementTable defaultInstance = new VersionRequirementTable(true);
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private List<VersionRequirement> requirement_;
            private final ByteString unknownFields;

            public static final class Builder extends kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder<VersionRequirementTable, Builder> implements VersionRequirementTableOrBuilder {
                private int bitField0_;
                private List<VersionRequirement> requirement_ = Collections.emptyList();

                private void maybeForceBuilderInitialization() {
                }

                public final boolean isInitialized() {
                    return true;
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

                public VersionRequirementTable getDefaultInstanceForType() {
                    return VersionRequirementTable.getDefaultInstance();
                }

                public VersionRequirementTable build() {
                    MessageLite buildPartial = buildPartial();
                    if (buildPartial.isInitialized()) {
                        return buildPartial;
                    }
                    throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
                }

                public VersionRequirementTable buildPartial() {
                    VersionRequirementTable versionRequirementTable = new VersionRequirementTable((kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder) this);
                    if ((this.bitField0_ & 1) == 1) {
                        this.requirement_ = Collections.unmodifiableList(this.requirement_);
                        this.bitField0_ &= -2;
                    }
                    versionRequirementTable.requirement_ = this.requirement_;
                    return versionRequirementTable;
                }

                public Builder mergeFrom(VersionRequirementTable versionRequirementTable) {
                    if (versionRequirementTable == VersionRequirementTable.getDefaultInstance()) {
                        return this;
                    }
                    if (!versionRequirementTable.requirement_.isEmpty()) {
                        if (this.requirement_.isEmpty()) {
                            this.requirement_ = versionRequirementTable.requirement_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureRequirementIsMutable();
                            this.requirement_.addAll(versionRequirementTable.requirement_);
                        }
                    }
                    setUnknownFields(getUnknownFields().concat(versionRequirementTable.unknownFields));
                    return this;
                }

                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    VersionRequirementTable versionRequirementTable;
                    VersionRequirementTable versionRequirementTable2 = null;
                    try {
                        VersionRequirementTable versionRequirementTable3 = (VersionRequirementTable) VersionRequirementTable.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                        if (versionRequirementTable3 != null) {
                            mergeFrom(versionRequirementTable3);
                        }
                        return this;
                    } catch (CodedInputStream codedInputStream2) {
                        versionRequirementTable = (VersionRequirementTable) codedInputStream2.getUnfinishedMessage();
                        throw codedInputStream2;
                    } catch (Throwable th) {
                        codedInputStream2 = th;
                        versionRequirementTable2 = versionRequirementTable;
                    }
                    if (versionRequirementTable2 != null) {
                        mergeFrom(versionRequirementTable2);
                    }
                    throw codedInputStream2;
                }

                private void ensureRequirementIsMutable() {
                    if ((this.bitField0_ & 1) != 1) {
                        this.requirement_ = new ArrayList(this.requirement_);
                        this.bitField0_ |= 1;
                    }
                }
            }

            private VersionRequirementTable(kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.Builder builder) {
                super(builder);
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = builder.getUnknownFields();
            }

            private VersionRequirementTable(boolean z) {
                this.memoizedIsInitialized = (byte) -1;
                this.memoizedSerializedSize = -1;
                this.unknownFields = ByteString.EMPTY;
            }

            public static VersionRequirementTable getDefaultInstance() {
                return defaultInstance;
            }

            public VersionRequirementTable getDefaultInstanceForType() {
                return defaultInstance;
            }

            private VersionRequirementTable(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r8, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r9) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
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
                r4 = 0;
            L_0x0016:
                if (r3 != 0) goto L_0x007d;
            L_0x0018:
                r5 = r8.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                if (r5 == 0) goto L_0x0042;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x001e:
                r6 = 10;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                if (r5 == r6) goto L_0x0029;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x0022:
                r5 = r7.parseUnknownField(r8, r2, r9, r5);	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                if (r5 != 0) goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x0028:
                goto L_0x0042;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x0029:
                r5 = r4 & 1;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                if (r5 == r1) goto L_0x0036;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x002d:
                r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r7.requirement_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r4 = r4 | 1;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
            L_0x0036:
                r5 = r7.requirement_;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r6 = r8.readMessage(r6, r9);	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                r5.add(r6);	 Catch:{ InvalidProtocolBufferException -> 0x0055, IOException -> 0x0046 }
                goto L_0x0016;
            L_0x0042:
                r3 = 1;
                goto L_0x0016;
            L_0x0044:
                r8 = move-exception;
                goto L_0x005b;
            L_0x0046:
                r8 = move-exception;
                r9 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x0044 }
                r8 = r8.getMessage();	 Catch:{ all -> 0x0044 }
                r9.<init>(r8);	 Catch:{ all -> 0x0044 }
                r8 = r9.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0044 }
                throw r8;	 Catch:{ all -> 0x0044 }
            L_0x0055:
                r8 = move-exception;	 Catch:{ all -> 0x0044 }
                r8 = r8.setUnfinishedMessage(r7);	 Catch:{ all -> 0x0044 }
                throw r8;	 Catch:{ all -> 0x0044 }
            L_0x005b:
                r9 = r4 & 1;
                if (r9 != r1) goto L_0x0067;
            L_0x005f:
                r9 = r7.requirement_;
                r9 = java.util.Collections.unmodifiableList(r9);
                r7.requirement_ = r9;
            L_0x0067:
                r2.flush();	 Catch:{ IOException -> 0x006a, all -> 0x0071 }
            L_0x006a:
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                goto L_0x0079;
            L_0x0071:
                r8 = move-exception;
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                throw r8;
            L_0x0079:
                r7.makeExtensionsImmutable();
                throw r8;
            L_0x007d:
                r8 = r4 & 1;
                if (r8 != r1) goto L_0x0089;
            L_0x0081:
                r8 = r7.requirement_;
                r8 = java.util.Collections.unmodifiableList(r8);
                r7.requirement_ = r8;
            L_0x0089:
                r2.flush();	 Catch:{ IOException -> 0x008c, all -> 0x0093 }
            L_0x008c:
                r8 = r0.toByteString();
                r7.unknownFields = r8;
                goto L_0x009b;
            L_0x0093:
                r8 = move-exception;
                r9 = r0.toByteString();
                r7.unknownFields = r9;
                throw r8;
            L_0x009b:
                r7.makeExtensionsImmutable();
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
            }

            static {
                defaultInstance.initFields();
            }

            public Parser<VersionRequirementTable> getParserForType() {
                return PARSER;
            }

            public List<VersionRequirement> getRequirementList() {
                return this.requirement_;
            }

            public int getRequirementCount() {
                return this.requirement_.size();
            }

            private void initFields() {
                this.requirement_ = Collections.emptyList();
            }

            public final boolean isInitialized() {
                byte b = this.memoizedIsInitialized;
                if (b == (byte) 1) {
                    return true;
                }
                if (b == (byte) 0) {
                    return false;
                }
                this.memoizedIsInitialized = (byte) 1;
                return true;
            }

            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                getSerializedSize();
                for (int i = 0; i < this.requirement_.size(); i++) {
                    codedOutputStream.writeMessage(1, (MessageLite) this.requirement_.get(i));
                }
                codedOutputStream.writeRawBytes(this.unknownFields);
            }

            public int getSerializedSize() {
                int i = this.memoizedSerializedSize;
                if (i != -1) {
                    return i;
                }
                int i2 = 0;
                for (i = 0; i < this.requirement_.size(); i++) {
                    i2 += CodedOutputStream.computeMessageSize(1, (MessageLite) this.requirement_.get(i));
                }
                i2 += this.unknownFields.size();
                this.memoizedSerializedSize = i2;
                return i2;
            }

            public static Builder newBuilder() {
                return Builder.create();
            }

            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder(VersionRequirementTable versionRequirementTable) {
                return newBuilder().mergeFrom(versionRequirementTable);
            }

            public Builder toBuilder() {
                return newBuilder(this);
            }
        }

        public enum Visibility implements EnumLite {
            INTERNAL(0, 0),
            PRIVATE(1, 1),
            PROTECTED(2, 2),
            PUBLIC(3, 3),
            PRIVATE_TO_THIS(4, 4),
            LOCAL(5, 5);
            
            private static EnumLiteMap<Visibility> internalValueMap;
            private final int value;

            static {
                internalValueMap = new EnumLiteMap<Visibility>() {
                    public Visibility findValueByNumber(int i) {
                        return Visibility.valueOf(i);
                    }
                };
            }

            public final int getNumber() {
                return this.value;
            }

            public static Visibility valueOf(int i) {
                if (i == 0) {
                    return INTERNAL;
                }
                if (i == 1) {
                    return PRIVATE;
                }
                if (i == 2) {
                    return PROTECTED;
                }
                if (i == 3) {
                    return PUBLIC;
                }
                if (i != 4) {
                    return i != 5 ? 0 : LOCAL;
                } else {
                    return PRIVATE_TO_THIS;
                }
            }

            private Visibility(int i, int i2) {
                this.value = i2;
            }
        }
    }
