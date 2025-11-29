package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.ClassOrBuilder;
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

public final class ProtoBuf$Class extends ExtendableMessage<ProtoBuf$Class> implements ClassOrBuilder {
    public static Parser<ProtoBuf$Class> PARSER = new ProtoBuf$Class$1();
    private static final ProtoBuf$Class defaultInstance = new ProtoBuf$Class(true);
    private int bitField0_;
    private int companionObjectName_;
    private List<ProtoBuf$Constructor> constructor_;
    private List<ProtoBuf$EnumEntry> enumEntry_;
    private int flags_;
    private int fqName_;
    private List<ProtoBuf$Function> function_;
    private byte memoizedIsInitialized;
    private int memoizedSerializedSize;
    private int nestedClassNameMemoizedSerializedSize;
    private List<Integer> nestedClassName_;
    private List<ProtoBuf$Property> property_;
    private int sealedSubclassFqNameMemoizedSerializedSize;
    private List<Integer> sealedSubclassFqName_;
    private int supertypeIdMemoizedSerializedSize;
    private List<Integer> supertypeId_;
    private List<ProtoBuf$Type> supertype_;
    private List<ProtoBuf$TypeAlias> typeAlias_;
    private List<ProtoBuf$TypeParameter> typeParameter_;
    private TypeTable typeTable_;
    private final ByteString unknownFields;
    private VersionRequirementTable versionRequirementTable_;
    private List<Integer> versionRequirement_;

    public static final class Builder extends ExtendableBuilder<ProtoBuf$Class, Builder> implements ClassOrBuilder {
        private int bitField0_;
        private int companionObjectName_;
        private List<ProtoBuf$Constructor> constructor_ = Collections.emptyList();
        private List<ProtoBuf$EnumEntry> enumEntry_ = Collections.emptyList();
        private int flags_ = 6;
        private int fqName_;
        private List<ProtoBuf$Function> function_ = Collections.emptyList();
        private List<Integer> nestedClassName_ = Collections.emptyList();
        private List<ProtoBuf$Property> property_ = Collections.emptyList();
        private List<Integer> sealedSubclassFqName_ = Collections.emptyList();
        private List<Integer> supertypeId_ = Collections.emptyList();
        private List<ProtoBuf$Type> supertype_ = Collections.emptyList();
        private List<ProtoBuf$TypeAlias> typeAlias_ = Collections.emptyList();
        private List<ProtoBuf$TypeParameter> typeParameter_ = Collections.emptyList();
        private TypeTable typeTable_ = TypeTable.getDefaultInstance();
        private VersionRequirementTable versionRequirementTable_ = VersionRequirementTable.getDefaultInstance();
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

        public ProtoBuf$Class getDefaultInstanceForType() {
            return ProtoBuf$Class.getDefaultInstance();
        }

        public ProtoBuf$Class build() {
            MessageLite buildPartial = buildPartial();
            if (buildPartial.isInitialized()) {
                return buildPartial;
            }
            throw kotlin.reflect.jvm.internal.impl.protobuf.AbstractMessageLite.Builder.newUninitializedMessageException(buildPartial);
        }

        public ProtoBuf$Class buildPartial() {
            ProtoBuf$Class protoBuf$Class = new ProtoBuf$Class((ExtendableBuilder) this);
            int i = this.bitField0_;
            int i2 = 1;
            if ((i & 1) != 1) {
                i2 = 0;
            }
            protoBuf$Class.flags_ = this.flags_;
            if ((i & 2) == 2) {
                i2 |= 2;
            }
            protoBuf$Class.fqName_ = this.fqName_;
            if ((i & 4) == 4) {
                i2 |= 4;
            }
            protoBuf$Class.companionObjectName_ = this.companionObjectName_;
            if ((this.bitField0_ & 8) == 8) {
                this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
                this.bitField0_ &= -9;
            }
            protoBuf$Class.typeParameter_ = this.typeParameter_;
            if ((this.bitField0_ & 16) == 16) {
                this.supertype_ = Collections.unmodifiableList(this.supertype_);
                this.bitField0_ &= -17;
            }
            protoBuf$Class.supertype_ = this.supertype_;
            if ((this.bitField0_ & 32) == 32) {
                this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
                this.bitField0_ &= -33;
            }
            protoBuf$Class.supertypeId_ = this.supertypeId_;
            if ((this.bitField0_ & 64) == 64) {
                this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
                this.bitField0_ &= -65;
            }
            protoBuf$Class.nestedClassName_ = this.nestedClassName_;
            if ((this.bitField0_ & 128) == 128) {
                this.constructor_ = Collections.unmodifiableList(this.constructor_);
                this.bitField0_ &= -129;
            }
            protoBuf$Class.constructor_ = this.constructor_;
            if ((this.bitField0_ & 256) == 256) {
                this.function_ = Collections.unmodifiableList(this.function_);
                this.bitField0_ &= -257;
            }
            protoBuf$Class.function_ = this.function_;
            if ((this.bitField0_ & 512) == 512) {
                this.property_ = Collections.unmodifiableList(this.property_);
                this.bitField0_ &= -513;
            }
            protoBuf$Class.property_ = this.property_;
            if ((this.bitField0_ & 1024) == 1024) {
                this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
                this.bitField0_ &= -1025;
            }
            protoBuf$Class.typeAlias_ = this.typeAlias_;
            if ((this.bitField0_ & 2048) == 2048) {
                this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
                this.bitField0_ &= -2049;
            }
            protoBuf$Class.enumEntry_ = this.enumEntry_;
            if ((this.bitField0_ & 4096) == 4096) {
                this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
                this.bitField0_ &= -4097;
            }
            protoBuf$Class.sealedSubclassFqName_ = this.sealedSubclassFqName_;
            if ((i & 8192) == 8192) {
                i2 |= 8;
            }
            protoBuf$Class.typeTable_ = this.typeTable_;
            if ((this.bitField0_ & 16384) == 16384) {
                this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
                this.bitField0_ &= -16385;
            }
            protoBuf$Class.versionRequirement_ = this.versionRequirement_;
            if ((i & 32768) == 32768) {
                i2 |= 16;
            }
            protoBuf$Class.versionRequirementTable_ = this.versionRequirementTable_;
            protoBuf$Class.bitField0_ = i2;
            return protoBuf$Class;
        }

        public Builder mergeFrom(ProtoBuf$Class protoBuf$Class) {
            if (protoBuf$Class == ProtoBuf$Class.getDefaultInstance()) {
                return this;
            }
            if (protoBuf$Class.hasFlags()) {
                setFlags(protoBuf$Class.getFlags());
            }
            if (protoBuf$Class.hasFqName()) {
                setFqName(protoBuf$Class.getFqName());
            }
            if (protoBuf$Class.hasCompanionObjectName()) {
                setCompanionObjectName(protoBuf$Class.getCompanionObjectName());
            }
            if (!protoBuf$Class.typeParameter_.isEmpty()) {
                if (this.typeParameter_.isEmpty()) {
                    this.typeParameter_ = protoBuf$Class.typeParameter_;
                    this.bitField0_ &= -9;
                } else {
                    ensureTypeParameterIsMutable();
                    this.typeParameter_.addAll(protoBuf$Class.typeParameter_);
                }
            }
            if (!protoBuf$Class.supertype_.isEmpty()) {
                if (this.supertype_.isEmpty()) {
                    this.supertype_ = protoBuf$Class.supertype_;
                    this.bitField0_ &= -17;
                } else {
                    ensureSupertypeIsMutable();
                    this.supertype_.addAll(protoBuf$Class.supertype_);
                }
            }
            if (!protoBuf$Class.supertypeId_.isEmpty()) {
                if (this.supertypeId_.isEmpty()) {
                    this.supertypeId_ = protoBuf$Class.supertypeId_;
                    this.bitField0_ &= -33;
                } else {
                    ensureSupertypeIdIsMutable();
                    this.supertypeId_.addAll(protoBuf$Class.supertypeId_);
                }
            }
            if (!protoBuf$Class.nestedClassName_.isEmpty()) {
                if (this.nestedClassName_.isEmpty()) {
                    this.nestedClassName_ = protoBuf$Class.nestedClassName_;
                    this.bitField0_ &= -65;
                } else {
                    ensureNestedClassNameIsMutable();
                    this.nestedClassName_.addAll(protoBuf$Class.nestedClassName_);
                }
            }
            if (!protoBuf$Class.constructor_.isEmpty()) {
                if (this.constructor_.isEmpty()) {
                    this.constructor_ = protoBuf$Class.constructor_;
                    this.bitField0_ &= -129;
                } else {
                    ensureConstructorIsMutable();
                    this.constructor_.addAll(protoBuf$Class.constructor_);
                }
            }
            if (!protoBuf$Class.function_.isEmpty()) {
                if (this.function_.isEmpty()) {
                    this.function_ = protoBuf$Class.function_;
                    this.bitField0_ &= -257;
                } else {
                    ensureFunctionIsMutable();
                    this.function_.addAll(protoBuf$Class.function_);
                }
            }
            if (!protoBuf$Class.property_.isEmpty()) {
                if (this.property_.isEmpty()) {
                    this.property_ = protoBuf$Class.property_;
                    this.bitField0_ &= -513;
                } else {
                    ensurePropertyIsMutable();
                    this.property_.addAll(protoBuf$Class.property_);
                }
            }
            if (!protoBuf$Class.typeAlias_.isEmpty()) {
                if (this.typeAlias_.isEmpty()) {
                    this.typeAlias_ = protoBuf$Class.typeAlias_;
                    this.bitField0_ &= -1025;
                } else {
                    ensureTypeAliasIsMutable();
                    this.typeAlias_.addAll(protoBuf$Class.typeAlias_);
                }
            }
            if (!protoBuf$Class.enumEntry_.isEmpty()) {
                if (this.enumEntry_.isEmpty()) {
                    this.enumEntry_ = protoBuf$Class.enumEntry_;
                    this.bitField0_ &= -2049;
                } else {
                    ensureEnumEntryIsMutable();
                    this.enumEntry_.addAll(protoBuf$Class.enumEntry_);
                }
            }
            if (!protoBuf$Class.sealedSubclassFqName_.isEmpty()) {
                if (this.sealedSubclassFqName_.isEmpty()) {
                    this.sealedSubclassFqName_ = protoBuf$Class.sealedSubclassFqName_;
                    this.bitField0_ &= -4097;
                } else {
                    ensureSealedSubclassFqNameIsMutable();
                    this.sealedSubclassFqName_.addAll(protoBuf$Class.sealedSubclassFqName_);
                }
            }
            if (protoBuf$Class.hasTypeTable()) {
                mergeTypeTable(protoBuf$Class.getTypeTable());
            }
            if (!protoBuf$Class.versionRequirement_.isEmpty()) {
                if (this.versionRequirement_.isEmpty()) {
                    this.versionRequirement_ = protoBuf$Class.versionRequirement_;
                    this.bitField0_ &= -16385;
                } else {
                    ensureVersionRequirementIsMutable();
                    this.versionRequirement_.addAll(protoBuf$Class.versionRequirement_);
                }
            }
            if (protoBuf$Class.hasVersionRequirementTable()) {
                mergeVersionRequirementTable(protoBuf$Class.getVersionRequirementTable());
            }
            mergeExtensionFields(protoBuf$Class);
            setUnknownFields(getUnknownFields().concat(protoBuf$Class.unknownFields));
            return this;
        }

        public final boolean isInitialized() {
            if (!hasFqName()) {
                return false;
            }
            int i;
            for (i = 0; i < getTypeParameterCount(); i++) {
                if (!getTypeParameter(i).isInitialized()) {
                    return false;
                }
            }
            for (i = 0; i < getSupertypeCount(); i++) {
                if (!getSupertype(i).isInitialized()) {
                    return false;
                }
            }
            for (i = 0; i < getConstructorCount(); i++) {
                if (!getConstructor(i).isInitialized()) {
                    return false;
                }
            }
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
            for (i = 0; i < getEnumEntryCount(); i++) {
                if (!getEnumEntry(i).isInitialized()) {
                    return false;
                }
            }
            if ((!hasTypeTable() || getTypeTable().isInitialized()) && extensionsAreInitialized()) {
                return true;
            }
            return false;
        }

        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            ProtoBuf$Class protoBuf$Class;
            ProtoBuf$Class protoBuf$Class2 = null;
            try {
                ProtoBuf$Class protoBuf$Class3 = (ProtoBuf$Class) ProtoBuf$Class.PARSER.parsePartialFrom(codedInputStream, extensionRegistryLite);
                if (protoBuf$Class3 != null) {
                    mergeFrom(protoBuf$Class3);
                }
                return this;
            } catch (CodedInputStream codedInputStream2) {
                protoBuf$Class = (ProtoBuf$Class) codedInputStream2.getUnfinishedMessage();
                throw codedInputStream2;
            } catch (Throwable th) {
                codedInputStream2 = th;
                protoBuf$Class2 = protoBuf$Class;
            }
            if (protoBuf$Class2 != null) {
                mergeFrom(protoBuf$Class2);
            }
            throw codedInputStream2;
        }

        public Builder setFlags(int i) {
            this.bitField0_ |= 1;
            this.flags_ = i;
            return this;
        }

        public boolean hasFqName() {
            return (this.bitField0_ & 2) == 2;
        }

        public Builder setFqName(int i) {
            this.bitField0_ |= 2;
            this.fqName_ = i;
            return this;
        }

        public Builder setCompanionObjectName(int i) {
            this.bitField0_ |= 4;
            this.companionObjectName_ = i;
            return this;
        }

        private void ensureTypeParameterIsMutable() {
            if ((this.bitField0_ & 8) != 8) {
                this.typeParameter_ = new ArrayList(this.typeParameter_);
                this.bitField0_ |= 8;
            }
        }

        public int getTypeParameterCount() {
            return this.typeParameter_.size();
        }

        public ProtoBuf$TypeParameter getTypeParameter(int i) {
            return (ProtoBuf$TypeParameter) this.typeParameter_.get(i);
        }

        private void ensureSupertypeIsMutable() {
            if ((this.bitField0_ & 16) != 16) {
                this.supertype_ = new ArrayList(this.supertype_);
                this.bitField0_ |= 16;
            }
        }

        public int getSupertypeCount() {
            return this.supertype_.size();
        }

        public ProtoBuf$Type getSupertype(int i) {
            return (ProtoBuf$Type) this.supertype_.get(i);
        }

        private void ensureSupertypeIdIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
                this.supertypeId_ = new ArrayList(this.supertypeId_);
                this.bitField0_ |= 32;
            }
        }

        private void ensureNestedClassNameIsMutable() {
            if ((this.bitField0_ & 64) != 64) {
                this.nestedClassName_ = new ArrayList(this.nestedClassName_);
                this.bitField0_ |= 64;
            }
        }

        private void ensureConstructorIsMutable() {
            if ((this.bitField0_ & 128) != 128) {
                this.constructor_ = new ArrayList(this.constructor_);
                this.bitField0_ |= 128;
            }
        }

        public int getConstructorCount() {
            return this.constructor_.size();
        }

        public ProtoBuf$Constructor getConstructor(int i) {
            return (ProtoBuf$Constructor) this.constructor_.get(i);
        }

        private void ensureFunctionIsMutable() {
            if ((this.bitField0_ & 256) != 256) {
                this.function_ = new ArrayList(this.function_);
                this.bitField0_ |= 256;
            }
        }

        public int getFunctionCount() {
            return this.function_.size();
        }

        public ProtoBuf$Function getFunction(int i) {
            return (ProtoBuf$Function) this.function_.get(i);
        }

        private void ensurePropertyIsMutable() {
            if ((this.bitField0_ & 512) != 512) {
                this.property_ = new ArrayList(this.property_);
                this.bitField0_ |= 512;
            }
        }

        public int getPropertyCount() {
            return this.property_.size();
        }

        public ProtoBuf$Property getProperty(int i) {
            return (ProtoBuf$Property) this.property_.get(i);
        }

        private void ensureTypeAliasIsMutable() {
            if ((this.bitField0_ & 1024) != 1024) {
                this.typeAlias_ = new ArrayList(this.typeAlias_);
                this.bitField0_ |= 1024;
            }
        }

        public int getTypeAliasCount() {
            return this.typeAlias_.size();
        }

        public ProtoBuf$TypeAlias getTypeAlias(int i) {
            return (ProtoBuf$TypeAlias) this.typeAlias_.get(i);
        }

        private void ensureEnumEntryIsMutable() {
            if ((this.bitField0_ & 2048) != 2048) {
                this.enumEntry_ = new ArrayList(this.enumEntry_);
                this.bitField0_ |= 2048;
            }
        }

        public int getEnumEntryCount() {
            return this.enumEntry_.size();
        }

        public ProtoBuf$EnumEntry getEnumEntry(int i) {
            return (ProtoBuf$EnumEntry) this.enumEntry_.get(i);
        }

        private void ensureSealedSubclassFqNameIsMutable() {
            if ((this.bitField0_ & 4096) != 4096) {
                this.sealedSubclassFqName_ = new ArrayList(this.sealedSubclassFqName_);
                this.bitField0_ |= 4096;
            }
        }

        public boolean hasTypeTable() {
            return (this.bitField0_ & 8192) == 8192;
        }

        public TypeTable getTypeTable() {
            return this.typeTable_;
        }

        public Builder mergeTypeTable(TypeTable typeTable) {
            if ((this.bitField0_ & 8192) != 8192 || this.typeTable_ == TypeTable.getDefaultInstance()) {
                this.typeTable_ = typeTable;
            } else {
                this.typeTable_ = TypeTable.newBuilder(this.typeTable_).mergeFrom(typeTable).buildPartial();
            }
            this.bitField0_ |= 8192;
            return this;
        }

        private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 16384) != 16384) {
                this.versionRequirement_ = new ArrayList(this.versionRequirement_);
                this.bitField0_ |= 16384;
            }
        }

        public Builder mergeVersionRequirementTable(VersionRequirementTable versionRequirementTable) {
            if ((this.bitField0_ & 32768) != 32768 || this.versionRequirementTable_ == VersionRequirementTable.getDefaultInstance()) {
                this.versionRequirementTable_ = versionRequirementTable;
            } else {
                this.versionRequirementTable_ = VersionRequirementTable.newBuilder(this.versionRequirementTable_).mergeFrom(versionRequirementTable).buildPartial();
            }
            this.bitField0_ |= 32768;
            return this;
        }
    }

    private ProtoBuf$Class(ExtendableBuilder<ProtoBuf$Class, ?> extendableBuilder) {
        super(extendableBuilder);
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = extendableBuilder.getUnknownFields();
    }

    private ProtoBuf$Class(boolean z) {
        this.supertypeIdMemoizedSerializedSize = -1;
        this.nestedClassNameMemoizedSerializedSize = -1;
        this.sealedSubclassFqNameMemoizedSerializedSize = -1;
        this.memoizedIsInitialized = (byte) -1;
        this.memoizedSerializedSize = -1;
        this.unknownFields = ByteString.EMPTY;
    }

    public static ProtoBuf$Class getDefaultInstance() {
        return defaultInstance;
    }

    public ProtoBuf$Class getDefaultInstanceForType() {
        return defaultInstance;
    }

    private ProtoBuf$Class(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream r18, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite r19) throws kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r17 = this;
        r1 = r17;
        r2 = r18;
        r3 = r19;
        r17.<init>();
        r4 = -1;
        r1.supertypeIdMemoizedSerializedSize = r4;
        r1.nestedClassNameMemoizedSerializedSize = r4;
        r1.sealedSubclassFqNameMemoizedSerializedSize = r4;
        r1.memoizedIsInitialized = r4;
        r1.memoizedSerializedSize = r4;
        r17.initFields();
        r4 = kotlin.reflect.jvm.internal.impl.protobuf.ByteString.newOutput();
        r5 = 1;
        r6 = kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream.newInstance(r4, r5);
        r7 = 0;
        r8 = 0;
    L_0x0022:
        r9 = 2048; // 0x800 float:2.87E-42 double:1.0118E-320;
        r10 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;
        r14 = 16384; // 0x4000 float:2.2959E-41 double:8.0948E-320;
        r15 = 4096; // 0x1000 float:5.74E-42 double:2.0237E-320;
        r5 = 16;
        r13 = 8;
        if (r7 != 0) goto L_0x038d;
    L_0x0030:
        r12 = r18.readTag();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r16 = 0;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        switch(r12) {
            case 0: goto L_0x02c3;
            case 8: goto L_0x02b6;
            case 16: goto L_0x0298;
            case 18: goto L_0x0263;
            case 24: goto L_0x0256;
            case 32: goto L_0x0249;
            case 42: goto L_0x0230;
            case 50: goto L_0x0214;
            case 56: goto L_0x01f6;
            case 58: goto L_0x01c0;
            case 66: goto L_0x01a4;
            case 74: goto L_0x0188;
            case 82: goto L_0x016c;
            case 90: goto L_0x0152;
            case 106: goto L_0x0138;
            case 128: goto L_0x011c;
            case 130: goto L_0x00e8;
            case 242: goto L_0x00bd;
            case 248: goto L_0x00a1;
            case 250: goto L_0x006b;
            case 258: goto L_0x0040;
            default: goto L_0x0039;
        };	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0039:
        r11 = 1;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r1.parseUnknownField(r2, r6, r3, r12);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02c6;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0040:
        r12 = r1.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12 = r12 & r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r12 != r5) goto L_0x004b;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0045:
        r12 = r1.versionRequirementTable_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r16 = r12.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x004b:
        r12 = r16;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r2.readMessage(r11, r3);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirementTable) r11;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.versionRequirementTable_ = r11;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r12 == 0) goto L_0x0064;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0059:
        r11 = r1.versionRequirementTable_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12.mergeFrom(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r12.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.versionRequirementTable_ = r11;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0064:
        r11 = r1.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r11 | r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.bitField0_ = r11;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x006b:
        r11 = r18.readRawVarint32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r2.pushLimit(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12 = r8 & 16384;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r12 == r14) goto L_0x0086;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0077:
        r12 = r18.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r12 <= 0) goto L_0x0086;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x007d:
        r12 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.versionRequirement_ = r12;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 16384;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0086:
        r12 = r18.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r12 <= 0) goto L_0x009c;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x008c:
        r12 = r1.versionRequirement_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r16 = r18.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = java.lang.Integer.valueOf(r16);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12.add(r5);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = 16;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x0086;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x009c:
        r2.popLimit(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x00a1:
        r5 = r8 & 16384;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == r14) goto L_0x00ae;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x00a5:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.versionRequirement_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 16384;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x00ae:
        r5 = r1.versionRequirement_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r18.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = java.lang.Integer.valueOf(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.add(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x00bd:
        r5 = r1.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r5 & r13;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 != r13) goto L_0x00c8;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x00c2:
        r5 = r1.typeTable_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r16 = r5.toBuilder();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x00c8:
        r5 = r16;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r2.readMessage(r11, r3);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = (kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable) r11;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.typeTable_ = r11;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == 0) goto L_0x00e1;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x00d6:
        r11 = r1.typeTable_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.mergeFrom(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r5.buildPartial();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.typeTable_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x00e1:
        r5 = r1.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r5 | r13;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x00e8:
        r5 = r18.readRawVarint32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r2.pushLimit(r5);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r8 & 4096;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r11 == r15) goto L_0x0103;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x00f4:
        r11 = r18.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r11 <= 0) goto L_0x0103;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x00fa:
        r11 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.sealedSubclassFqName_ = r11;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 4096;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0103:
        r11 = r18.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r11 <= 0) goto L_0x0117;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0109:
        r11 = r1.sealedSubclassFqName_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12 = r18.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12 = java.lang.Integer.valueOf(r12);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11.add(r12);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x0103;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0117:
        r2.popLimit(r5);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x011c:
        r5 = r8 & 4096;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == r15) goto L_0x0129;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0120:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.sealedSubclassFqName_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 4096;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0129:
        r5 = r1.sealedSubclassFqName_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r18.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = java.lang.Integer.valueOf(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.add(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0138:
        r5 = r8 & 2048;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == r9) goto L_0x0145;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x013c:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.enumEntry_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 2048;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0145:
        r5 = r1.enumEntry_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$EnumEntry.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r2.readMessage(r11, r3);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.add(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0152:
        r5 = r8 & 1024;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == r10) goto L_0x015f;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0156:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.typeAlias_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 1024;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x015f:
        r5 = r1.typeAlias_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r2.readMessage(r11, r3);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.add(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x016c:
        r5 = r8 & 512;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = 512; // 0x200 float:7.175E-43 double:2.53E-321;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == r11) goto L_0x017b;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0172:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.property_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 512;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x017b:
        r5 = r1.property_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r2.readMessage(r11, r3);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.add(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0188:
        r5 = r8 & 256;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = 256; // 0x100 float:3.59E-43 double:1.265E-321;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == r11) goto L_0x0197;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x018e:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.function_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 256;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0197:
        r5 = r1.function_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r2.readMessage(r11, r3);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.add(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x01a4:
        r5 = r8 & 128;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = 128; // 0x80 float:1.794E-43 double:6.32E-322;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == r11) goto L_0x01b3;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x01aa:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.constructor_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 128;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x01b3:
        r5 = r1.constructor_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r2.readMessage(r11, r3);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.add(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x01c0:
        r5 = r18.readRawVarint32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r2.pushLimit(r5);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r8 & 64;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12 = 64;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r11 == r12) goto L_0x01dd;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x01ce:
        r11 = r18.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r11 <= 0) goto L_0x01dd;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x01d4:
        r11 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.nestedClassName_ = r11;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 64;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x01dd:
        r11 = r18.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r11 <= 0) goto L_0x01f1;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x01e3:
        r11 = r1.nestedClassName_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12 = r18.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12 = java.lang.Integer.valueOf(r12);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11.add(r12);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x01dd;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x01f1:
        r2.popLimit(r5);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x01f6:
        r5 = r8 & 64;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = 64;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == r11) goto L_0x0205;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x01fc:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.nestedClassName_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 64;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0205:
        r5 = r1.nestedClassName_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r18.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = java.lang.Integer.valueOf(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.add(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0214:
        r5 = r8 & 16;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = 16;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == r11) goto L_0x0223;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x021a:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.supertype_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 16;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0223:
        r5 = r1.supertype_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r2.readMessage(r11, r3);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.add(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0230:
        r5 = r8 & 8;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == r13) goto L_0x023d;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0234:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.typeParameter_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 8;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x023d:
        r5 = r1.typeParameter_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter.PARSER;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r2.readMessage(r11, r3);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.add(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0249:
        r5 = r1.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r5 | 4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r18.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.companionObjectName_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0256:
        r5 = r1.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r5 | 2;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r18.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.fqName_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0263:
        r5 = r18.readRawVarint32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r2.pushLimit(r5);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r8 & 32;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12 = 32;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r11 == r12) goto L_0x0280;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0271:
        r11 = r18.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r11 <= 0) goto L_0x0280;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0277:
        r11 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.supertypeId_ = r11;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 32;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0280:
        r11 = r18.getBytesUntilLimit();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r11 <= 0) goto L_0x0294;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0286:
        r11 = r1.supertypeId_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12 = r18.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r12 = java.lang.Integer.valueOf(r12);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11.add(r12);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x0280;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0294:
        r2.popLimit(r5);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02b4;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x0298:
        r5 = r8 & 32;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = 32;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        if (r5 == r11) goto L_0x02a7;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x029e:
        r5 = new java.util.ArrayList;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.<init>();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.supertypeId_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r8 = r8 | 32;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x02a7:
        r5 = r1.supertypeId_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = r18.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = java.lang.Integer.valueOf(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5.add(r11);	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x02b4:
        r11 = 1;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02c9;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
    L_0x02b6:
        r5 = r1.bitField0_;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r11 = 1;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r5 | r11;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.bitField0_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r5 = r18.readInt32();	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        r1.flags_ = r5;	 Catch:{ InvalidProtocolBufferException -> 0x02df, IOException -> 0x02cf }
        goto L_0x02c9;
    L_0x02c3:
        r11 = 1;
    L_0x02c4:
        r7 = 1;
        goto L_0x02c9;
    L_0x02c6:
        if (r5 != 0) goto L_0x02c9;
    L_0x02c8:
        goto L_0x02c4;
    L_0x02c9:
        r5 = 1;
        goto L_0x0022;
    L_0x02cc:
        r0 = move-exception;
        r2 = r0;
        goto L_0x02e6;
    L_0x02cf:
        r0 = move-exception;
        r2 = r0;
        r3 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;	 Catch:{ all -> 0x02cc }
        r2 = r2.getMessage();	 Catch:{ all -> 0x02cc }
        r3.<init>(r2);	 Catch:{ all -> 0x02cc }
        r2 = r3.setUnfinishedMessage(r1);	 Catch:{ all -> 0x02cc }
        throw r2;	 Catch:{ all -> 0x02cc }
    L_0x02df:
        r0 = move-exception;	 Catch:{ all -> 0x02cc }
        r2 = r0;	 Catch:{ all -> 0x02cc }
        r2 = r2.setUnfinishedMessage(r1);	 Catch:{ all -> 0x02cc }
        throw r2;	 Catch:{ all -> 0x02cc }
    L_0x02e6:
        r3 = r8 & 32;
        r5 = 32;
        if (r3 != r5) goto L_0x02f4;
    L_0x02ec:
        r3 = r1.supertypeId_;
        r3 = java.util.Collections.unmodifiableList(r3);
        r1.supertypeId_ = r3;
    L_0x02f4:
        r3 = r8 & 8;
        if (r3 != r13) goto L_0x0300;
    L_0x02f8:
        r3 = r1.typeParameter_;
        r3 = java.util.Collections.unmodifiableList(r3);
        r1.typeParameter_ = r3;
    L_0x0300:
        r3 = r8 & 16;
        r5 = 16;
        if (r3 != r5) goto L_0x030e;
    L_0x0306:
        r3 = r1.supertype_;
        r3 = java.util.Collections.unmodifiableList(r3);
        r1.supertype_ = r3;
    L_0x030e:
        r3 = r8 & 64;
        r5 = 64;
        if (r3 != r5) goto L_0x031c;
    L_0x0314:
        r3 = r1.nestedClassName_;
        r3 = java.util.Collections.unmodifiableList(r3);
        r1.nestedClassName_ = r3;
    L_0x031c:
        r3 = r8 & 128;
        r5 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        if (r3 != r5) goto L_0x032a;
    L_0x0322:
        r3 = r1.constructor_;
        r3 = java.util.Collections.unmodifiableList(r3);
        r1.constructor_ = r3;
    L_0x032a:
        r3 = r8 & 256;
        r5 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        if (r3 != r5) goto L_0x0338;
    L_0x0330:
        r3 = r1.function_;
        r3 = java.util.Collections.unmodifiableList(r3);
        r1.function_ = r3;
    L_0x0338:
        r3 = r8 & 512;
        r5 = 512; // 0x200 float:7.175E-43 double:2.53E-321;
        if (r3 != r5) goto L_0x0346;
    L_0x033e:
        r3 = r1.property_;
        r3 = java.util.Collections.unmodifiableList(r3);
        r1.property_ = r3;
    L_0x0346:
        r3 = r8 & 1024;
        if (r3 != r10) goto L_0x0352;
    L_0x034a:
        r3 = r1.typeAlias_;
        r3 = java.util.Collections.unmodifiableList(r3);
        r1.typeAlias_ = r3;
    L_0x0352:
        r3 = r8 & 2048;
        if (r3 != r9) goto L_0x035e;
    L_0x0356:
        r3 = r1.enumEntry_;
        r3 = java.util.Collections.unmodifiableList(r3);
        r1.enumEntry_ = r3;
    L_0x035e:
        r3 = r8 & 4096;
        if (r3 != r15) goto L_0x036a;
    L_0x0362:
        r3 = r1.sealedSubclassFqName_;
        r3 = java.util.Collections.unmodifiableList(r3);
        r1.sealedSubclassFqName_ = r3;
    L_0x036a:
        r3 = r8 & 16384;
        if (r3 != r14) goto L_0x0376;
    L_0x036e:
        r3 = r1.versionRequirement_;
        r3 = java.util.Collections.unmodifiableList(r3);
        r1.versionRequirement_ = r3;
    L_0x0376:
        r6.flush();	 Catch:{ IOException -> 0x0379, all -> 0x0380 }
    L_0x0379:
        r3 = r4.toByteString();
        r1.unknownFields = r3;
        goto L_0x0389;
    L_0x0380:
        r0 = move-exception;
        r2 = r0;
        r3 = r4.toByteString();
        r1.unknownFields = r3;
        throw r2;
    L_0x0389:
        r17.makeExtensionsImmutable();
        throw r2;
    L_0x038d:
        r2 = r8 & 32;
        r3 = 32;
        if (r2 != r3) goto L_0x039b;
    L_0x0393:
        r2 = r1.supertypeId_;
        r2 = java.util.Collections.unmodifiableList(r2);
        r1.supertypeId_ = r2;
    L_0x039b:
        r2 = r8 & 8;
        if (r2 != r13) goto L_0x03a7;
    L_0x039f:
        r2 = r1.typeParameter_;
        r2 = java.util.Collections.unmodifiableList(r2);
        r1.typeParameter_ = r2;
    L_0x03a7:
        r2 = r8 & 16;
        r3 = 16;
        if (r2 != r3) goto L_0x03b5;
    L_0x03ad:
        r2 = r1.supertype_;
        r2 = java.util.Collections.unmodifiableList(r2);
        r1.supertype_ = r2;
    L_0x03b5:
        r2 = r8 & 64;
        r3 = 64;
        if (r2 != r3) goto L_0x03c3;
    L_0x03bb:
        r2 = r1.nestedClassName_;
        r2 = java.util.Collections.unmodifiableList(r2);
        r1.nestedClassName_ = r2;
    L_0x03c3:
        r2 = r8 & 128;
        r3 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        if (r2 != r3) goto L_0x03d1;
    L_0x03c9:
        r2 = r1.constructor_;
        r2 = java.util.Collections.unmodifiableList(r2);
        r1.constructor_ = r2;
    L_0x03d1:
        r2 = r8 & 256;
        r3 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        if (r2 != r3) goto L_0x03df;
    L_0x03d7:
        r2 = r1.function_;
        r2 = java.util.Collections.unmodifiableList(r2);
        r1.function_ = r2;
    L_0x03df:
        r2 = r8 & 512;
        r3 = 512; // 0x200 float:7.175E-43 double:2.53E-321;
        if (r2 != r3) goto L_0x03ed;
    L_0x03e5:
        r2 = r1.property_;
        r2 = java.util.Collections.unmodifiableList(r2);
        r1.property_ = r2;
    L_0x03ed:
        r2 = r8 & 1024;
        if (r2 != r10) goto L_0x03f9;
    L_0x03f1:
        r2 = r1.typeAlias_;
        r2 = java.util.Collections.unmodifiableList(r2);
        r1.typeAlias_ = r2;
    L_0x03f9:
        r2 = r8 & 2048;
        if (r2 != r9) goto L_0x0405;
    L_0x03fd:
        r2 = r1.enumEntry_;
        r2 = java.util.Collections.unmodifiableList(r2);
        r1.enumEntry_ = r2;
    L_0x0405:
        r2 = r8 & 4096;
        if (r2 != r15) goto L_0x0411;
    L_0x0409:
        r2 = r1.sealedSubclassFqName_;
        r2 = java.util.Collections.unmodifiableList(r2);
        r1.sealedSubclassFqName_ = r2;
    L_0x0411:
        r2 = r8 & 16384;
        if (r2 != r14) goto L_0x041d;
    L_0x0415:
        r2 = r1.versionRequirement_;
        r2 = java.util.Collections.unmodifiableList(r2);
        r1.versionRequirement_ = r2;
    L_0x041d:
        r6.flush();	 Catch:{ IOException -> 0x0420, all -> 0x0427 }
    L_0x0420:
        r2 = r4.toByteString();
        r1.unknownFields = r2;
        goto L_0x0430;
    L_0x0427:
        r0 = move-exception;
        r2 = r0;
        r3 = r4.toByteString();
        r1.unknownFields = r3;
        throw r2;
    L_0x0430:
        r17.makeExtensionsImmutable();
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class.<init>(kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream, kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite):void");
    }

    static {
        defaultInstance.initFields();
    }

    public Parser<ProtoBuf$Class> getParserForType() {
        return PARSER;
    }

    public boolean hasFlags() {
        return (this.bitField0_ & 1) == 1;
    }

    public int getFlags() {
        return this.flags_;
    }

    public boolean hasFqName() {
        return (this.bitField0_ & 2) == 2;
    }

    public int getFqName() {
        return this.fqName_;
    }

    public boolean hasCompanionObjectName() {
        return (this.bitField0_ & 4) == 4;
    }

    public int getCompanionObjectName() {
        return this.companionObjectName_;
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

    public List<ProtoBuf$Type> getSupertypeList() {
        return this.supertype_;
    }

    public int getSupertypeCount() {
        return this.supertype_.size();
    }

    public ProtoBuf$Type getSupertype(int i) {
        return (ProtoBuf$Type) this.supertype_.get(i);
    }

    public List<Integer> getSupertypeIdList() {
        return this.supertypeId_;
    }

    public List<Integer> getNestedClassNameList() {
        return this.nestedClassName_;
    }

    public List<ProtoBuf$Constructor> getConstructorList() {
        return this.constructor_;
    }

    public int getConstructorCount() {
        return this.constructor_.size();
    }

    public ProtoBuf$Constructor getConstructor(int i) {
        return (ProtoBuf$Constructor) this.constructor_.get(i);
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

    public List<ProtoBuf$EnumEntry> getEnumEntryList() {
        return this.enumEntry_;
    }

    public int getEnumEntryCount() {
        return this.enumEntry_.size();
    }

    public ProtoBuf$EnumEntry getEnumEntry(int i) {
        return (ProtoBuf$EnumEntry) this.enumEntry_.get(i);
    }

    public List<Integer> getSealedSubclassFqNameList() {
        return this.sealedSubclassFqName_;
    }

    public boolean hasTypeTable() {
        return (this.bitField0_ & 8) == 8;
    }

    public TypeTable getTypeTable() {
        return this.typeTable_;
    }

    public List<Integer> getVersionRequirementList() {
        return this.versionRequirement_;
    }

    public boolean hasVersionRequirementTable() {
        return (this.bitField0_ & 16) == 16;
    }

    public VersionRequirementTable getVersionRequirementTable() {
        return this.versionRequirementTable_;
    }

    private void initFields() {
        this.flags_ = 6;
        this.fqName_ = 0;
        this.companionObjectName_ = 0;
        this.typeParameter_ = Collections.emptyList();
        this.supertype_ = Collections.emptyList();
        this.supertypeId_ = Collections.emptyList();
        this.nestedClassName_ = Collections.emptyList();
        this.constructor_ = Collections.emptyList();
        this.function_ = Collections.emptyList();
        this.property_ = Collections.emptyList();
        this.typeAlias_ = Collections.emptyList();
        this.enumEntry_ = Collections.emptyList();
        this.sealedSubclassFqName_ = Collections.emptyList();
        this.typeTable_ = TypeTable.getDefaultInstance();
        this.versionRequirement_ = Collections.emptyList();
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
        if (hasFqName()) {
            int i = 0;
            while (i < getTypeParameterCount()) {
                if (getTypeParameter(i).isInitialized()) {
                    i++;
                } else {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            i = 0;
            while (i < getSupertypeCount()) {
                if (getSupertype(i).isInitialized()) {
                    i++;
                } else {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            i = 0;
            while (i < getConstructorCount()) {
                if (getConstructor(i).isInitialized()) {
                    i++;
                } else {
                    this.memoizedIsInitialized = (byte) 0;
                    return false;
                }
            }
            i = 0;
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
            i = 0;
            while (i < getEnumEntryCount()) {
                if (getEnumEntry(i).isInitialized()) {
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
        if (getSupertypeIdList().size() > 0) {
            codedOutputStream.writeRawVarint32(18);
            codedOutputStream.writeRawVarint32(this.supertypeIdMemoizedSerializedSize);
        }
        int i2 = 0;
        for (i = 0; i < this.supertypeId_.size(); i++) {
            codedOutputStream.writeInt32NoTag(((Integer) this.supertypeId_.get(i)).intValue());
        }
        if ((this.bitField0_ & 2) == 2) {
            codedOutputStream.writeInt32(3, this.fqName_);
        }
        if ((this.bitField0_ & 4) == 4) {
            codedOutputStream.writeInt32(4, this.companionObjectName_);
        }
        for (i = 0; i < this.typeParameter_.size(); i++) {
            codedOutputStream.writeMessage(5, (MessageLite) this.typeParameter_.get(i));
        }
        for (i = 0; i < this.supertype_.size(); i++) {
            codedOutputStream.writeMessage(6, (MessageLite) this.supertype_.get(i));
        }
        if (getNestedClassNameList().size() > 0) {
            codedOutputStream.writeRawVarint32(58);
            codedOutputStream.writeRawVarint32(this.nestedClassNameMemoizedSerializedSize);
        }
        for (i = 0; i < this.nestedClassName_.size(); i++) {
            codedOutputStream.writeInt32NoTag(((Integer) this.nestedClassName_.get(i)).intValue());
        }
        for (i = 0; i < this.constructor_.size(); i++) {
            codedOutputStream.writeMessage(8, (MessageLite) this.constructor_.get(i));
        }
        for (i = 0; i < this.function_.size(); i++) {
            codedOutputStream.writeMessage(9, (MessageLite) this.function_.get(i));
        }
        for (i = 0; i < this.property_.size(); i++) {
            codedOutputStream.writeMessage(10, (MessageLite) this.property_.get(i));
        }
        for (i = 0; i < this.typeAlias_.size(); i++) {
            codedOutputStream.writeMessage(11, (MessageLite) this.typeAlias_.get(i));
        }
        for (i = 0; i < this.enumEntry_.size(); i++) {
            codedOutputStream.writeMessage(13, (MessageLite) this.enumEntry_.get(i));
        }
        if (getSealedSubclassFqNameList().size() > 0) {
            codedOutputStream.writeRawVarint32(130);
            codedOutputStream.writeRawVarint32(this.sealedSubclassFqNameMemoizedSerializedSize);
        }
        for (i = 0; i < this.sealedSubclassFqName_.size(); i++) {
            codedOutputStream.writeInt32NoTag(((Integer) this.sealedSubclassFqName_.get(i)).intValue());
        }
        if ((this.bitField0_ & 8) == 8) {
            codedOutputStream.writeMessage(30, this.typeTable_);
        }
        while (i2 < this.versionRequirement_.size()) {
            codedOutputStream.writeInt32(31, ((Integer) this.versionRequirement_.get(i2)).intValue());
            i2++;
        }
        if ((this.bitField0_ & 16) == 16) {
            codedOutputStream.writeMessage(32, this.versionRequirementTable_);
        }
        newExtensionWriter.writeUntil(19000, codedOutputStream);
        codedOutputStream.writeRawBytes(this.unknownFields);
    }

    public int getSerializedSize() {
        int i = this.memoizedSerializedSize;
        if (i != -1) {
            return i;
        }
        int i2;
        int i3 = 0;
        i = (this.bitField0_ & 1) == 1 ? CodedOutputStream.computeInt32Size(1, this.flags_) + 0 : 0;
        int i4 = 0;
        for (i2 = 0; i2 < this.supertypeId_.size(); i2++) {
            i4 += CodedOutputStream.computeInt32SizeNoTag(((Integer) this.supertypeId_.get(i2)).intValue());
        }
        i += i4;
        if (!getSupertypeIdList().isEmpty()) {
            i = (i + 1) + CodedOutputStream.computeInt32SizeNoTag(i4);
        }
        this.supertypeIdMemoizedSerializedSize = i4;
        if ((this.bitField0_ & 2) == 2) {
            i += CodedOutputStream.computeInt32Size(3, this.fqName_);
        }
        if ((this.bitField0_ & 4) == 4) {
            i += CodedOutputStream.computeInt32Size(4, this.companionObjectName_);
        }
        i2 = i;
        for (i = 0; i < this.typeParameter_.size(); i++) {
            i2 += CodedOutputStream.computeMessageSize(5, (MessageLite) this.typeParameter_.get(i));
        }
        for (i = 0; i < this.supertype_.size(); i++) {
            i2 += CodedOutputStream.computeMessageSize(6, (MessageLite) this.supertype_.get(i));
        }
        int i5 = 0;
        for (i = 0; i < this.nestedClassName_.size(); i++) {
            i5 += CodedOutputStream.computeInt32SizeNoTag(((Integer) this.nestedClassName_.get(i)).intValue());
        }
        i2 += i5;
        if (!getNestedClassNameList().isEmpty()) {
            i2 = (i2 + 1) + CodedOutputStream.computeInt32SizeNoTag(i5);
        }
        this.nestedClassNameMemoizedSerializedSize = i5;
        for (i = 0; i < this.constructor_.size(); i++) {
            i2 += CodedOutputStream.computeMessageSize(8, (MessageLite) this.constructor_.get(i));
        }
        for (i = 0; i < this.function_.size(); i++) {
            i2 += CodedOutputStream.computeMessageSize(9, (MessageLite) this.function_.get(i));
        }
        for (i = 0; i < this.property_.size(); i++) {
            i2 += CodedOutputStream.computeMessageSize(10, (MessageLite) this.property_.get(i));
        }
        for (i = 0; i < this.typeAlias_.size(); i++) {
            i2 += CodedOutputStream.computeMessageSize(11, (MessageLite) this.typeAlias_.get(i));
        }
        for (i = 0; i < this.enumEntry_.size(); i++) {
            i2 += CodedOutputStream.computeMessageSize(13, (MessageLite) this.enumEntry_.get(i));
        }
        i5 = 0;
        for (i = 0; i < this.sealedSubclassFqName_.size(); i++) {
            i5 += CodedOutputStream.computeInt32SizeNoTag(((Integer) this.sealedSubclassFqName_.get(i)).intValue());
        }
        i2 += i5;
        if (!getSealedSubclassFqNameList().isEmpty()) {
            i2 = (i2 + 2) + CodedOutputStream.computeInt32SizeNoTag(i5);
        }
        this.sealedSubclassFqNameMemoizedSerializedSize = i5;
        if ((this.bitField0_ & 8) == 8) {
            i2 += CodedOutputStream.computeMessageSize(30, this.typeTable_);
        }
        i = 0;
        while (i3 < this.versionRequirement_.size()) {
            i += CodedOutputStream.computeInt32SizeNoTag(((Integer) this.versionRequirement_.get(i3)).intValue());
            i3++;
        }
        i2 = (i2 + i) + (getVersionRequirementList().size() * 2);
        if ((this.bitField0_ & 16) == 16) {
            i2 += CodedOutputStream.computeMessageSize(32, this.versionRequirementTable_);
        }
        i2 = (i2 + extensionsSerializedSize()) + this.unknownFields.size();
        this.memoizedSerializedSize = i2;
        return i2;
    }

    public static ProtoBuf$Class parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ProtoBuf$Class) PARSER.parseFrom(inputStream, extensionRegistryLite);
    }

    public static Builder newBuilder() {
        return Builder.create();
    }

    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Builder newBuilder(ProtoBuf$Class protoBuf$Class) {
        return newBuilder().mergeFrom(protoBuf$Class);
    }

    public Builder toBuilder() {
        return newBuilder(this);
    }
}
