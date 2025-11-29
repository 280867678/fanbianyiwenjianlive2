package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageOrBuilder;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableBuilder;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite.ExtendableMessage.ExtensionWriter;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;

public final class ProtoBuf$Package extends ExtendableMessage<ProtoBuf$Package> implements PackageOrBuilder {
    public static Parser<ProtoBuf$Package> PARSER = new ProtoBuf$Package$1();
    private static final ProtoBuf$Package defaultInstance = new ProtoBuf$Package(true);
    private int bitField0_;
    private List<ProtoBuf$Function> function_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private List<ProtoBuf$Property> property_;
    private List<ProtoBuf$TypeAlias> typeAlias_;
    private TypeTable typeTable_;
    private final ByteString unknownFields;
    private VersionRequirementTable versionRequirementTable_;

    public static final class Builder extends ExtendableBuilder<ProtoBuf$Package, Builder> implements PackageOrBuilder {
        private int bitField0_;
        private List<ProtoBuf$Function> function_ = Collections.emptyList();
        private List<ProtoBuf$Property> property_ = Collections.emptyList();
        private List<ProtoBuf$TypeAlias> typeAlias_ = Collections.emptyList();
        private TypeTable typeTable_ = TypeTable.getDefaultInstance();
        private VersionRequirementTable versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();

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

        public ProtoBuf$Package getDefaultInstanceForType() {
            return ProtoBuf$Package.getDefaultInstance();
        }

        public ProtoBuf$Package build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$Package buildPartial() {
            ProtoBuf$Package protoBuf$Package = new ProtoBuf$Package((ExtendableBuilder) this);
            int i = this.bitField0_;
            int i2 = 1;
            if ((i & 1) == 1) {
                this.function_ = Collections.unmodifiableList(this.function_);
                this.bitField0_ &= -2;
            }
            protoBuf$Package.function_ = this.function_;
            if ((this.bitField0_ & 2) == 2) {
                this.property_ = Collections.unmodifiableList(this.property_);
                this.bitField0_ &= -3;
            }
            protoBuf$Package.property_ = this.property_;
            if ((this.bitField0_ & 4) == 4) {
                this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                this.bitField0_ &= -5;
            }
            protoBuf$Package.typeAlias_ = this.typeAlias_;
            if ((i & 8) != 8) {
                i2 = 0;
            }
            protoBuf$Package.typeTable_ = this.typeTable_;
            if ((i & 16) == 16) {
                i2 |= 2;
            }
            protoBuf$Package.versionRequirementTable_ = this.versionRequirementTable_;
            protoBuf$Package.bitField0_ = i2;
            return protoBuf$Package;
        }

        public Builder mergeFrom(ProtoBuf$Package protoBuf$Package) {
            if (protoBuf$Package == ProtoBuf$Package.getDefaultInstance()) {
                return this;
            }
            if (!protoBuf$Package.function_.isEmpty()) {
                if (this.function_.isEmpty()) {
                    this.function_ = protoBuf$Package.function_;
                    this.bitField0_ &= -2;
                } else {
                    ensureFunctionIsMutable();
                    this.function_.addAll(protoBuf$Package.function_);
                }
            }
            if (!protoBuf$Package.property_.isEmpty()) {
                if (this.property_.isEmpty()) {
                    this.property_ = protoBuf$Package.property_;
                    this.bitField0_ &= -3;
                } else {
                    ensurePropertyIsMutable();
                    this.property_.addAll(protoBuf$Package.property_);
                }
            }
            if (!protoBuf$Package.typeAlias_.isEmpty()) {
                if (this.typeAlias_.isEmpty()) {
                    this.typeAlias_ = protoBuf$Package.typeAlias_;
                    this.bitField0_ &= -5;
                } else {
                    ensureTypeAliasIsMutable();
                    this.typeAlias_.addAll(protoBuf$Package.typeAlias_);
                }
            }
            if (protoBuf$Package.hasTypeTable()) {
                mergeTypeTable(protoBuf$Package.getTypeTable());
            }
            if (protoBuf$Package.hasVersionRequirementTable()) {
                mergeVersionRequirementTable(protoBuf$Package.getVersionRequirementTable());
            }
            mergeExtensionFields(protoBuf$Package);
            setUnknownFields(getUnknownFields().concat(protoBuf$Package.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            int i;
            for (i = 0; i < getFunctionCount(); i++) {
                if (!getFunction(i).isInitialized()) {
                    return false;
                }
            }
            for (i = 0; i < getPropertyCount(); i++) {
                if (!getProperty(i).isInitialized()) {
                    return false;
                }
            }
            for (i = 0; i < getTypeAliasCount(); i++) {
                if (!getTypeAlias(i).isInitialized()) {
                    return false;
                }
            }
            if ((!hasTypeTable() || getTypeTable().isInitialized()) && extensionsAreInitialized()) {
                return true;
            }
            return false;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$Package protoBuf$Package;
            ProtoBuf$Package protoBuf$Package2 = null;
            try {
                ProtoBuf$Package protoBuf$Package3 = (ProtoBuf$Package) ProtoBuf$Package.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$Package3 != null) {
                    mergeFrom(protoBuf$Package3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$Package = (ProtoBuf$Package) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$Package2 = protoBuf$Package;
            }
            if (protoBuf$Package2 != null) {
                mergeFrom(protoBuf$Package2);
            }
            throw codedInputStream2;
        }

        private void ensureFunctionIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
                this.function_ = new ArrayList(this.function_);
                this.bitField0_ |= 1;
            }
        }

        public int getFunctionCount() {
            return this.function_.size();
        }

        public ProtoBuf$Function getFunction(int i) {
            return (ProtoBuf$Function) this.function_.get(i);
        }

        private void ensurePropertyIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
                this.property_ = new ArrayList(this.property_);
                this.bitField0_ |= 2;
            }
        }

        public int getPropertyCount() {
            return this.property_.size();
        }

        public ProtoBuf$Property getProperty(int i) {
            return (ProtoBuf$Property) this.property_.get(i);
        }

        private void ensureTypeAliasIsMutable() {
            if ((this.bitField0_ & 4) != 4) {
                this.typeAlias_ = new ArrayList(this.typeAlias_);
                this.bitField0_ |= 4;
            }
        }

        public int getTypeAliasCount() {
            return this.typeAlias_.size();
        }

        public ProtoBuf$TypeAlias getTypeAlias(int i) {
            return (ProtoBuf$TypeAlias) this.typeAlias_.get(i);
        }

        public boolean hasTypeTable() {
            return (this.bitField0_ & 8) == 8;
        }

        public TypeTable getTypeTable() {
            return this.typeTable_;
        }

        public Builder mergeTypeTable(TypeTable typeTable) {
            if ((this.bitField0_ & 8) != 8 || this.typeTable_ == TypeTable.getDefaultInstance()) {
                this.typeTable_ = typeTable;
            } else {
                this.typeTable_ = TypeTable.newBuilder(this.typeTable_).mergeFrom(typeTable).buildPartial();
            }
            this.bitField0_ |= 8;
            return this;
        }

        public Builder mergeVersionRequirementTable(VersionRequirementTable versionRequirementTable) {
            if ((this.bitField0_ & 16) != 16 || this.versionRequirementTable_ == VersionRequirementTable.getDefaultInstance()) {
                this.versionRequirementTable_ = versionRequirementTable;
            } else {
                this.versionRequirementTable_ = VersionRequirementTable.newBuilder(this.versionRequirementTable_).mergeFrom(versionRequirementTable).buildPartial();
            }
            this.bitField0_ |= 16;
            return this;
        }
    }

    private ProtoBuf$Package(ExtendableBuilder<ProtoBuf$Package, ?> extendableBuilder) {
        super(extendableBuilder);
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = extendableBuilder.getUnknownFields();
    }

    private ProtoBuf$Package(boolean z) {
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$Package getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$Package getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$Package(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r11, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r12) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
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
        r5 = 4;
        r6 = 2;
        if (r3 != 0) goto L_0x012f;
    L_0x001a:
        r7 = r11.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r7 == 0) goto L_0x00db;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0020:
        r8 = 26;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r7 == r8) goto L_0x00c1;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0024:
        r8 = 34;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r7 == r8) goto L_0x00a7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0028:
        r8 = 42;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r7 == r8) goto L_0x008d;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x002c:
        r8 = 242; // 0xf2 float:3.39E-43 double:1.196E-321;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r9 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r7 == r8) goto L_0x0065;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0031:
        r8 = 258; // 0x102 float:3.62E-43 double:1.275E-321;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r7 == r8) goto L_0x003d;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0035:
        r5 = r10.parseUnknownField(r11, r2, r12, r7);	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r5 != 0) goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x003b:
        goto L_0x00db;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x003d:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7 = r7 & r6;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r7 != r6) goto L_0x0048;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0042:
        r7 = r10.versionRequirementTable_;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r9 = r7.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0048:
        r7 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7 = r11.readMessage(r7, r12);	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable) r7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r10.versionRequirementTable_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r9 == 0) goto L_0x005f;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0054:
        r7 = r10.versionRequirementTable_;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r9.mergeFrom(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7 = r9.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r10.versionRequirementTable_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x005f:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7 = r7 | r6;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0065:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7 = r7 & r1;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r7 != r1) goto L_0x0070;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x006a:
        r7 = r10.typeTable_;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r9 = r7.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0070:
        r7 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7 = r11.readMessage(r7, r12);	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable) r7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r10.typeTable_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r9 == 0) goto L_0x0087;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x007c:
        r7 = r10.typeTable_;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r9.mergeFrom(r7);	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7 = r9.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r10.typeTable_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0087:
        r7 = r10.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7 = r7 | r1;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r10.bitField0_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x008d:
        r7 = r4 & 4;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r7 == r5) goto L_0x009a;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x0091:
        r7 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r10.typeAlias_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r4 = r4 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x009a:
        r7 = r10.typeAlias_;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r8 = r11.readMessage(r8, r12);	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7.add(r8);	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x00a7:
        r7 = r4 & 2;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r7 == r6) goto L_0x00b4;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x00ab:
        r7 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r10.property_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r4 = r4 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x00b4:
        r7 = r10.property_;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r8 = r11.readMessage(r8, r12);	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7.add(r8);	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        goto L_0x0016;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x00c1:
        r7 = r4 & 1;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        if (r7 == r1) goto L_0x00ce;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x00c5:
        r7 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r10.function_ = r7;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r4 = r4 | 1;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
    L_0x00ce:
        r7 = r10.function_;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r8 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r8 = r11.readMessage(r8, r12);	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        r7.add(r8);	 Catch:{ InvalidProtocolBufferException -> 0x00ef, IOException -> 0x00e0 }
        goto L_0x0016;
    L_0x00db:
        r3 = 1;
        goto L_0x0016;
    L_0x00de:
        r11 = move-exception;
        goto L_0x00f5;
    L_0x00e0:
        r11 = move-exception;
        r12 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x00de }
        r11 = r11.getMessage();	 Catch:{ all -> 0x00de }
        r12.<init>(r11);	 Catch:{ all -> 0x00de }
        r11 = r12.setUnfinishedMessage(r10);	 Catch:{ all -> 0x00de }
        throw r11;	 Catch:{ all -> 0x00de }
    L_0x00ef:
        r11 = move-exception;	 Catch:{ all -> 0x00de }
        r11 = r11.setUnfinishedMessage(r10);	 Catch:{ all -> 0x00de }
        throw r11;	 Catch:{ all -> 0x00de }
    L_0x00f5:
        r12 = r4 & 1;
        if (r12 != r1) goto L_0x0101;
    L_0x00f9:
        r12 = r10.function_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r10.function_ = r12;
    L_0x0101:
        r12 = r4 & 2;
        if (r12 != r6) goto L_0x010d;
    L_0x0105:
        r12 = r10.property_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r10.property_ = r12;
    L_0x010d:
        r12 = r4 & 4;
        if (r12 != r5) goto L_0x0119;
    L_0x0111:
        r12 = r10.typeAlias_;
        r12 = java.util.Collections.unmodifiableList(r12);
        r10.typeAlias_ = r12;
    L_0x0119:
        r2.flush();	 Catch:{ IOException -> 0x011c, all -> 0x0123 }
    L_0x011c:
        r12 = r0.toByteString();
        r10.unknownFields = r12;
        goto L_0x012b;
    L_0x0123:
        r11 = move-exception;
        r12 = r0.toByteString();
        r10.unknownFields = r12;
        throw r11;
    L_0x012b:
        r10.makeExtensionsImmutable();
        throw r11;
    L_0x012f:
        r11 = r4 & 1;
        if (r11 != r1) goto L_0x013b;
    L_0x0133:
        r11 = r10.function_;
        r11 = java.util.Collections.unmodifiableList(r11);
        r10.function_ = r11;
    L_0x013b:
        r11 = r4 & 2;
        if (r11 != r6) goto L_0x0147;
    L_0x013f:
        r11 = r10.property_;
        r11 = java.util.Collections.unmodifiableList(r11);
        r10.property_ = r11;
    L_0x0147:
        r11 = r4 & 4;
        if (r11 != r5) goto L_0x0153;
    L_0x014b:
        r11 = r10.typeAlias_;
        r11 = java.util.Collections.unmodifiableList(r11);
        r10.typeAlias_ = r11;
    L_0x0153:
        r2.flush();	 Catch:{ IOException -> 0x0156, all -> 0x015d }
    L_0x0156:
        r11 = r0.toByteString();
        r10.unknownFields = r11;
        goto L_0x0165;
    L_0x015d:
        r11 = move-exception;
        r12 = r0.toByteString();
        r10.unknownFields = r12;
        throw r11;
    L_0x0165:
        r10.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Package.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$Package> getParserForType() {
        return PARSER;
    }

    public List<ProtoBuf$Function> getFunctionList() {
        return this.function_;
    }

    public int getFunctionCount() {
        return this.function_.size();
    }

    public ProtoBuf$Function getFunction(int i) {
        return (ProtoBuf$Function) this.function_.get(i);
    }

    public List<ProtoBuf$Property> getPropertyList() {
        return this.property_;
    }

    public int getPropertyCount() {
        return this.property_.size();
    }

    public ProtoBuf$Property getProperty(int i) {
        return (ProtoBuf$Property) this.property_.get(i);
    }

    public List<ProtoBuf$TypeAlias> getTypeAliasList() {
        return this.typeAlias_;
    }

    public int getTypeAliasCount() {
        return this.typeAlias_.size();
    }

    public ProtoBuf$TypeAlias getTypeAlias(int i) {
        return (ProtoBuf$TypeAlias) this.typeAlias_.get(i);
    }

    public boolean hasTypeTable() {
        return (this.bitField0_ & 1) == 1;
    }

    public TypeTable getTypeTable() {
        return this.typeTable_;
    }

    public boolean hasVersionRequirementTable() {
        return (this.bitField0_ & 2) == 2;
    }

    public VersionRequirementTable getVersionRequirementTable() {
        return this.versionRequirementTable_;
    }

    private void initFields() {
        this.function_ = Collections.emptyList();
        this.property_ = Collections.emptyList();
        this.typeAlias_ = Collections.emptyList();
        this.typeTable_ = TypeTable.getDefaultInstance();
        this.versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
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
        while (i < getFunctionCount()) {
            if (getFunction(i).isInitialized()) {
                i++;
            } else {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        i = 0;
        while (i < getPropertyCount()) {
            if (getProperty(i).isInitialized()) {
                i++;
            } else {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        i = 0;
        while (i < getTypeAliasCount()) {
            if (getTypeAlias(i).isInitialized()) {
                i++;
            } else {
                this.memoizedIsInitialized = (byte) 0;
                return false;
            }
        }
        if (hasTypeTable() && !getTypeTable().isInitialized()) {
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
        int i;
        getSerializedSize();
        ExtensionWriter newExtensionWriter = newExtensionWriter();
        for (i = 0; i < this.function_.size(); i++) {
            codedOutputStream.writeMessage(3, (MessageLite) this.function_.get(i));
        }
        for (i = 0; i < this.property_.size(); i++) {
            codedOutputStream.writeMessage(4, (MessageLite) this.property_.get(i));
        }
        for (int i2 = 0; i2 < this.typeAlias_.size(); i2++) {
            codedOutputStream.writeMessage(5, (MessageLite) this.typeAlias_.get(i2));
        }
        if ((this.bitField0_ & 1) == 1) {
            codedOutputStream.writeMessage(30, this.typeTable_);
        }
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.writeMessage(32, this.versionRequirementTable_);
        }
        newExtensionWriter.writeUntil(200, codedOutputStream);
        codedOutputStream.writeRawBytes(this.unknownFields);
    }

    public int getSerializedSize() {
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int i2;
        int i3 = 0;
        for (i2 = 0; i2 < this.function_.size(); i2++) {
            i3 += CodedOutputStream.computeMessageSize(3, (MessageLite) this.function_.get(i2));
        }
        for (i2 = 0; i2 < this.property_.size(); i2++) {
            i3 += CodedOutputStream.computeMessageSize(4, (MessageLite) this.property_.get(i2));
        }
        for (i = 0; i < this.typeAlias_.size(); i++) {
            i3 += CodedOutputStream.computeMessageSize(5, (MessageLite) this.typeAlias_.get(i));
        }
        if ((this.bitField0_ & 1) == 1) {
            i3 += CodedOutputStream.computeMessageSize(30, this.typeTable_);
        }
        if ((this.bitField0_ & 2) == 2) {
            i3 += CodedOutputStream.computeMessageSize(32, this.versionRequirementTable_);
        }
        i3 = (i3 + extensionsSerializedSize()) + this.unknownFields.size();
        this.memoizedSerializedSize = i3;
        return i3;
    }

    public static ProtoBuf$Package parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ProtoBuf$Package) PARSER.parseFrom(inputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return Builder.create();
    }

    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Builder newBuilder(ProtoBuf$Package protoBuf$Package) {
        return newBuilder().mergeFrom(protoBuf$Package);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
