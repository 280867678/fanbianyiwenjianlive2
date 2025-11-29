package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragmentOrBuilder;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

public final class ProtoBuf$PackageFragment extends ExtendableMessage<ProtoBuf$PackageFragment> implements PackageFragmentOrBuilder {
    public static Parser<ProtoBuf$PackageFragment> PARSER = new ProtoBuf$PackageFragment$1();
    private static final ProtoBuf$PackageFragment defaultInstance = new ProtoBuf$PackageFragment(true);
    private int bitField0_;
    private List<ProtoBuf$Class> class__;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private ProtoBuf$Package package_;
    private QualifiedNameTable qualifiedNames_;
    private StringTable strings_;
    private final ByteString unknownFields;

    public static final class Builder extends ExtendableBuilder<ProtoBuf$PackageFragment, Builder> implements PackageFragmentOrBuilder {
        private int bitField0_;
        private List<ProtoBuf$Class> class__ = Collections.emptyList();
        private ProtoBuf$Package package_ = ProtoBuf$Package.getDefaultInstance();
        private QualifiedNameTable qualifiedNames_ = QualifiedNameTable.getDefaultInstance();
        private StringTable strings_ = StringTable.getDefaultInstance();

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

        public ProtoBuf$PackageFragment getDefaultInstanceForType() {
            return ProtoBuf$PackageFragment.getDefaultInstance();
        }

        public ProtoBuf$PackageFragment build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$PackageFragment buildPartial() {
            ProtoBuf$PackageFragment protoBuf$PackageFragment = new ProtoBuf$PackageFragment((ExtendableBuilder) this);
            int i = this.bitField0_;
            int i2 = 1;
            if ((i & 1) != 1) {
                i2 = 0;
            }
            protoBuf$PackageFragment.strings_ = this.strings_;
            if ((i & 2) == 2) {
                i2 |= 2;
            }
            protoBuf$PackageFragment.qualifiedNames_ = this.qualifiedNames_;
            if ((i & 4) == 4) {
                i2 |= 4;
            }
            protoBuf$PackageFragment.package_ = this.package_;
            if ((this.bitField0_ & 8) == 8) {
                this.class__ = Collections.unmodifiableList(this.class__);
                this.bitField0_ &= -9;
            }
            protoBuf$PackageFragment.class__ = this.class__;
            protoBuf$PackageFragment.bitField0_ = i2;
            return protoBuf$PackageFragment;
        }

        public Builder mergeFrom(ProtoBuf$PackageFragment protoBuf$PackageFragment) {
            if (protoBuf$PackageFragment == ProtoBuf$PackageFragment.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$PackageFragment.hasStrings()) {
                mergeStrings(protoBuf$PackageFragment.getStrings());
            }
            if (protoBuf$PackageFragment.hasQualifiedNames()) {
                mergeQualifiedNames(protoBuf$PackageFragment.getQualifiedNames());
            }
            if (protoBuf$PackageFragment.hasPackage()) {
                mergePackage(protoBuf$PackageFragment.getPackage());
            }
            if (!protoBuf$PackageFragment.class__.isEmpty()) {
                if (this.class__.isEmpty()) {
                    this.class__ = protoBuf$PackageFragment.class__;
                    this.bitField0_ &= -9;
                } else {
                    ensureClass_IsMutable();
                    this.class__.addAll(protoBuf$PackageFragment.class__);
                }
            }
            mergeExtensionFields(protoBuf$PackageFragment);
            setUnknownFields(getUnknownFields().concat(protoBuf$PackageFragment.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            if (hasQualifiedNames() && !getQualifiedNames().isInitialized()) {
                return false;
            }
            if (hasPackage() && !getPackage().isInitialized()) {
                return false;
            }
            for (int i = 0; i < getClass_Count(); i++) {
                if (!getClass_(i).isInitialized()) {
                    return false;
                }
            }
            if (extensionsAreInitialized()) {
                return true;
            }
            return false;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$PackageFragment protoBuf$PackageFragment;
            ProtoBuf$PackageFragment protoBuf$PackageFragment2 = null;
            try {
                ProtoBuf$PackageFragment protoBuf$PackageFragment3 = (ProtoBuf$PackageFragment) ProtoBuf$PackageFragment.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$PackageFragment3 != null) {
                    mergeFrom(protoBuf$PackageFragment3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$PackageFragment = (ProtoBuf$PackageFragment) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$PackageFragment2 = protoBuf$PackageFragment;
            }
            if (protoBuf$PackageFragment2 != null) {
                mergeFrom(protoBuf$PackageFragment2);
            }
            throw codedInputStream2;
        }

        public Builder mergeStrings(StringTable stringTable) {
            if ((this.bitField0_ & 1) != 1 || this.strings_ == StringTable.getDefaultInstance()) {
                this.strings_ = stringTable;
            } else {
                this.strings_ = StringTable.newBuilder(this.strings_).mergeFrom(stringTable).buildPartial();
            }
            this.bitField0_ |= 1;
            return this;
        }

        public boolean hasQualifiedNames() {
            return (this.bitField0_ & 2) == 2;
        }

        public QualifiedNameTable getQualifiedNames() {
            return this.qualifiedNames_;
        }

        public Builder mergeQualifiedNames(QualifiedNameTable qualifiedNameTable) {
            if ((this.bitField0_ & 2) != 2 || this.qualifiedNames_ == QualifiedNameTable.getDefaultInstance()) {
                this.qualifiedNames_ = qualifiedNameTable;
            } else {
                this.qualifiedNames_ = QualifiedNameTable.newBuilder(this.qualifiedNames_).mergeFrom(qualifiedNameTable).buildPartial();
            }
            this.bitField0_ |= 2;
            return this;
        }

        public boolean hasPackage() {
            return (this.bitField0_ & 4) == 4;
        }

        public ProtoBuf$Package getPackage() {
            return this.package_;
        }

        public Builder mergePackage(ProtoBuf$Package protoBuf$Package) {
            if ((this.bitField0_ & 4) != 4 || this.package_ == ProtoBuf$Package.getDefaultInstance()) {
                this.package_ = protoBuf$Package;
            } else {
                this.package_ = ProtoBuf$Package.newBuilder(this.package_).mergeFrom(protoBuf$Package).buildPartial();
            }
            this.bitField0_ |= 4;
            return this;
        }

        private void ensureClass_IsMutable() {
            if ((this.bitField0_ & 8) != 8) {
                this.class__ = new ArrayList(this.class__);
                this.bitField0_ |= 8;
            }
        }

        public int getClass_Count() {
            return this.class__.size();
        }

        public ProtoBuf$Class getClass_(int i) {
            return (ProtoBuf$Class) this.class__.get(i);
        }
    }

    private ProtoBuf$PackageFragment(ExtendableBuilder<ProtoBuf$PackageFragment, ?> extendableBuilder) {
        super(extendableBuilder);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = extendableBuilder.getUnknownFields();
    }

    private ProtoBuf$PackageFragment(boolean z) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$PackageFragment getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$PackageFragment getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$PackageFragment(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r10, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r11) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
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
        r4 = 0;
    L_0x0016:
        r5 = 8;
        if (r3 != 0) goto L_0x010a;
    L_0x001a:
        r6 = r10.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r6 == 0) goto L_0x00ce;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0020:
        r7 = 10;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r8 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r6 == r7) goto L_0x00a5;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0025:
        r7 = 18;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r6 == r7) goto L_0x007b;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0029:
        r7 = 26;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r6 == r7) goto L_0x0052;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x002d:
        r7 = 34;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r6 == r7) goto L_0x0039;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0031:
        r5 = r9.parseUnknownField(r10, r2, r11, r6);	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r5 != 0) goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0037:
        goto L_0x00ce;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0039:
        r6 = r4 & 8;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r6 == r5) goto L_0x0046;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x003d:
        r6 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r9.class__ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r4 = r4 | 8;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0046:
        r6 = r9.class__;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r7 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r7 = r10.readMessage(r7, r11);	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6.add(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0052:
        r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r7 = 4;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r6 & r7;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r6 != r7) goto L_0x005e;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0058:
        r6 = r9.package_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r8 = r6.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x005e:
        r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r10.readMessage(r6, r11);	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package) r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r9.package_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r8 == 0) goto L_0x0075;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x006a:
        r6 = r9.package_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r8.mergeFrom(r6);	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r8.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r9.package_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0075:
        r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r6 | r7;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x007b:
        r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r7 = 2;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r6 & r7;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r6 != r7) goto L_0x0087;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0081:
        r6 = r9.qualifiedNames_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r8 = r6.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0087:
        r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r10.readMessage(r6, r11);	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable) r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r9.qualifiedNames_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r8 == 0) goto L_0x009e;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x0093:
        r6 = r9.qualifiedNames_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r8.mergeFrom(r6);	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r8.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r9.qualifiedNames_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x009e:
        r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r6 | r7;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x00a5:
        r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r6 & r1;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r6 != r1) goto L_0x00b0;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x00aa:
        r6 = r9.strings_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r8 = r6.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x00b0:
        r6 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r10.readMessage(r6, r11);	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable) r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r9.strings_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        if (r8 == 0) goto L_0x00c7;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x00bc:
        r6 = r9.strings_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r8.mergeFrom(r6);	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r8.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r9.strings_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
    L_0x00c7:
        r6 = r9.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r6 = r6 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        r9.bitField0_ = r6;	 Catch:{ InvalidProtocolBufferException -> 0x00e2, IOException -> 0x00d3 }
        goto L_0x0016;
    L_0x00ce:
        r3 = 1;
        goto L_0x0016;
    L_0x00d1:
        r10 = move-exception;
        goto L_0x00e8;
    L_0x00d3:
        r10 = move-exception;
        r11 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x00d1 }
        r10 = r10.getMessage();	 Catch:{ all -> 0x00d1 }
        r11.<init>(r10);	 Catch:{ all -> 0x00d1 }
        r10 = r11.setUnfinishedMessage(r9);	 Catch:{ all -> 0x00d1 }
        throw r10;	 Catch:{ all -> 0x00d1 }
    L_0x00e2:
        r10 = move-exception;	 Catch:{ all -> 0x00d1 }
        r10 = r10.setUnfinishedMessage(r9);	 Catch:{ all -> 0x00d1 }
        throw r10;	 Catch:{ all -> 0x00d1 }
    L_0x00e8:
        r11 = r4 & 8;
        if (r11 != r5) goto L_0x00f4;
    L_0x00ec:
        r11 = r9.class__;
        r11 = java.util.Collections.unmodifiableList(r11);
        r9.class__ = r11;
    L_0x00f4:
        r2.flush();	 Catch:{ IOException -> 0x00f7, all -> 0x00fe }
    L_0x00f7:
        r11 = r0.toByteString();
        r9.unknownFields = r11;
        goto L_0x0106;
    L_0x00fe:
        r10 = move-exception;
        r11 = r0.toByteString();
        r9.unknownFields = r11;
        throw r10;
    L_0x0106:
        r9.makeExtensionsImmutable();
        throw r10;
    L_0x010a:
        r10 = r4 & 8;
        if (r10 != r5) goto L_0x0116;
    L_0x010e:
        r10 = r9.class__;
        r10 = java.util.Collections.unmodifiableList(r10);
        r9.class__ = r10;
    L_0x0116:
        r2.flush();	 Catch:{ IOException -> 0x0119, all -> 0x0120 }
    L_0x0119:
        r10 = r0.toByteString();
        r9.unknownFields = r10;
        goto L_0x0128;
    L_0x0120:
        r10 = move-exception;
        r11 = r0.toByteString();
        r9.unknownFields = r11;
        throw r10;
    L_0x0128:
        r9.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$PackageFragment> getParserForType() {
        return PARSER;
    }

    public boolean hasStrings() {
        return (this.bitField0_ & 1) == 1;
    }

    public StringTable getStrings() {
        return this.strings_;
    }

    public boolean hasQualifiedNames() {
        return (this.bitField0_ & 2) == 2;
    }

    public QualifiedNameTable getQualifiedNames() {
        return this.qualifiedNames_;
    }

    public boolean hasPackage() {
        return (this.bitField0_ & 4) == 4;
    }

    public ProtoBuf$Package getPackage() {
        return this.package_;
    }

    public List<ProtoBuf$Class> getClass_List() {
        return this.class__;
    }

    public int getClass_Count() {
        return this.class__.size();
    }

    public ProtoBuf$Class getClass_(int i) {
        return (ProtoBuf$Class) this.class__.get(i);
    }

    private void initFields() {
        this.strings_ = StringTable.getDefaultInstance();
        this.qualifiedNames_ = QualifiedNameTable.getDefaultInstance();
        this.package_ = ProtoBuf$Package.getDefaultInstance();
        this.class__ = Collections.emptyList();
    }

    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == (byte) 1) {
            return true;
        }
        if (b == (byte) 0) {
            return false;
        }
        if (hasQualifiedNames() && !getQualifiedNames().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        } else if (!hasPackage() || getPackage().isInitialized()) {
            int i = 0;
            while (i < getClass_Count()) {
                if (getClass_(i).isInitialized()) {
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
            codedOutputStream.writeMessage(1, this.strings_);
        }
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.writeMessage(2, this.qualifiedNames_);
        }
        if ((this.bitField0_ & 4) == 4) {
            codedOutputStream.writeMessage(3, this.package_);
        }
        for (int i = 0; i < this.class__.size(); i++) {
            codedOutputStream.writeMessage(4, (MessageLite) this.class__.get(i));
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
        i = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeMessageSize(1, this.strings_) + 0 : 0;
        if ((this.bitField0_ & 2) == 2) {
            i += CodedOutputStream.computeMessageSize(2, this.qualifiedNames_);
        }
        if ((this.bitField0_ & 4) == 4) {
            i += CodedOutputStream.computeMessageSize(3, this.package_);
        }
        while (i2 < this.class__.size()) {
            i += CodedOutputStream.computeMessageSize(4, (MessageLite) this.class__.get(i2));
            i2++;
        }
        i = (i + extensionsSerializedSize()) + this.unknownFields.size();
        this.memoizedSerializedSize = i;
        return i;
    }

    public static ProtoBuf$PackageFragment parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ProtoBuf$PackageFragment) PARSER.parseFrom(inputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return Builder.create();
    }

    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Builder newBuilder(ProtoBuf$PackageFragment protoBuf$PackageFragment) {
        return newBuilder().mergeFrom(protoBuf$PackageFragment);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
