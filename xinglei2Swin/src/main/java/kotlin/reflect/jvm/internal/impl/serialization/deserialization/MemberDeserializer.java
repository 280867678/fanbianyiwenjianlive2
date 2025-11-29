package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor.UserDataKey;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations.Companion;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FieldDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Property;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeAlias;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ValueParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Annotation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.MemberKind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.VersionRequirement.VersionKind;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement.Version;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer.Package;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor$CoroutinesCompatibilityMode;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedSimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.NonEmptyDeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

public final class MemberDeserializer {
    private final AnnotationDeserializer annotationDeserializer = new AnnotationDeserializer(this.c.getComponents().getModuleDescriptor(), this.c.getComponents().getNotFoundClasses());
    private final DeserializationContext c;

    private final int loadOldFlags(int i) {
        return (i & 63) + ((i >> 8) << 6);
    }

    public MemberDeserializer(@NotNull DeserializationContext deserializationContext) {
        Intrinsics.checkNotNullParameter(deserializationContext, "c");
        this.c = deserializationContext;
    }

    @NotNull
    public final PropertyDescriptor loadProperty(@NotNull ProtoBuf$Property protoBuf$Property) {
        ProtoBuf$Property protoBuf$Property2;
        Annotations receiverParameterAnnotations;
        PropertyDescriptorImpl propertyDescriptorImpl;
        ReceiverParameterDescriptor createExtensionReceiverParameterForCallable;
        Boolean bool;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        int getterFlags;
        boolean booleanValue;
        boolean booleanValue2;
        Annotations annotations;
        PropertyGetterDescriptorImpl createDefaultGetter;
        PropertyDescriptor propertyDescriptor;
        ProtoBuf$Property protoBuf$Property3;
        int i;
        boolean z;
        PropertySetterDescriptor propertySetterDescriptor;
        MemberDeserializer memberDeserializer = this;
        ProtoBuf$Property protoBuf$Property4 = protoBuf$Property;
        Intrinsics.checkNotNullParameter(protoBuf$Property4, "proto");
        int flags = protoBuf$Property.hasFlags() ? protoBuf$Property.getFlags() : loadOldFlags(protoBuf$Property.getOldFlags());
        DeclarationDescriptor containingDeclaration = memberDeserializer.c.getContainingDeclaration();
        Annotations annotations2 = getAnnotations(protoBuf$Property4, flags, AnnotatedCallableKind.PROPERTY);
        Modality modality = ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality) Flags.MODALITY.get(flags));
        Visibility visibility = ProtoEnumFlags.INSTANCE.visibility((ProtoBuf.Visibility) Flags.VISIBILITY.get(flags));
        Boolean bool2 = Flags.IS_VAR.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool2, "Flags.IS_VAR.get(flags)");
        boolean booleanValue3 = bool2.booleanValue();
        Name name = NameResolverUtilKt.getName(memberDeserializer.c.getNameResolver(), protoBuf$Property.getName());
        CallableMemberDescriptor$Kind memberKind = ProtoEnumFlags.INSTANCE.memberKind((MemberKind) Flags.MEMBER_KIND.get(flags));
        Boolean bool3 = Flags.IS_LATEINIT.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool3, "Flags.IS_LATEINIT.get(flags)");
        boolean booleanValue4 = bool3.booleanValue();
        Boolean bool4 = Flags.IS_CONST.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool4, "Flags.IS_CONST.get(flags)");
        boolean booleanValue5 = bool4.booleanValue();
        Boolean bool5 = Flags.IS_EXTERNAL_PROPERTY.get(flags);
        Intrinsics.checkNotNullExpressionValue(bool5, "Flags.IS_EXTERNAL_PROPERTY.get(flags)");
        boolean booleanValue6 = bool5.booleanValue();
        Boolean bool6 = Flags.IS_DELEGATED.get(flags);
        PropertyDescriptorImpl propertyDescriptorImpl2 = r1;
        Intrinsics.checkNotNullExpressionValue(bool6, "Flags.IS_DELEGATED.get(flags)");
        boolean booleanValue7 = bool6.booleanValue();
        PropertyDescriptorImpl propertyDescriptorImpl3 = propertyDescriptorImpl2;
        bool6 = Flags.IS_EXPECT_PROPERTY.get(flags);
        int i2 = flags;
        Intrinsics.checkNotNullExpressionValue(bool6, "Flags.IS_EXPECT_PROPERTY.get(flags)");
        ProtoBuf$Property protoBuf$Property5 = protoBuf$Property4;
        int i3 = i2;
        PropertyDescriptorImpl deserializedPropertyDescriptor = new DeserializedPropertyDescriptor(containingDeclaration, null, annotations2, modality, visibility, booleanValue3, name, memberKind, booleanValue4, booleanValue5, booleanValue6, booleanValue7, bool6.booleanValue(), protoBuf$Property, memberDeserializer.c.getNameResolver(), memberDeserializer.c.getTypeTable(), memberDeserializer.c.getVersionRequirementTable(), memberDeserializer.c.getContainerSource());
        DeserializationContext deserializationContext = memberDeserializer.c;
        List typeParameterList = protoBuf$Property.getTypeParameterList();
        Intrinsics.checkNotNullExpressionValue(typeParameterList, "proto.typeParameterList");
        DeserializationContext childContext$default = DeserializationContext.childContext$default(deserializationContext, propertyDescriptorImpl3, typeParameterList, null, null, null, null, 60, null);
        int i4 = i3;
        Boolean bool7 = Flags.HAS_GETTER.get(i4);
        Intrinsics.checkNotNullExpressionValue(bool7, "Flags.HAS_GETTER.get(flags)");
        boolean booleanValue8 = bool7.booleanValue();
        if (booleanValue8 && ProtoTypeTableUtilKt.hasReceiver(protoBuf$Property)) {
            protoBuf$Property2 = protoBuf$Property;
            receiverParameterAnnotations = getReceiverParameterAnnotations(protoBuf$Property2, AnnotatedCallableKind.PROPERTY_GETTER);
        } else {
            protoBuf$Property2 = protoBuf$Property;
            receiverParameterAnnotations = Annotations.Companion.getEMPTY();
        }
        KotlinType type = childContext$default.getTypeDeserializer().type(ProtoTypeTableUtilKt.returnType(protoBuf$Property2, memberDeserializer.c.getTypeTable()));
        List ownTypeParameters = childContext$default.getTypeDeserializer().getOwnTypeParameters();
        ReceiverParameterDescriptor dispatchReceiverParameter = getDispatchReceiverParameter();
        ProtoBuf$Type receiverType = ProtoTypeTableUtilKt.receiverType(protoBuf$Property2, memberDeserializer.c.getTypeTable());
        if (receiverType != null) {
            KotlinType type2 = childContext$default.getTypeDeserializer().type(receiverType);
            if (type2 != null) {
                propertyDescriptorImpl = propertyDescriptorImpl3;
                createExtensionReceiverParameterForCallable = DescriptorFactory.createExtensionReceiverParameterForCallable(propertyDescriptorImpl, type2, receiverParameterAnnotations);
                propertyDescriptorImpl.setType(type, ownTypeParameters, dispatchReceiverParameter, createExtensionReceiverParameterForCallable);
                bool = Flags.HAS_ANNOTATIONS.get(i4);
                Intrinsics.checkNotNullExpressionValue(bool, "Flags.HAS_ANNOTATIONS.get(flags)");
                i2 = Flags.getAccessorFlags(bool.booleanValue(), (ProtoBuf.Visibility) Flags.VISIBILITY.get(i4), (ProtoBuf.Modality) Flags.MODALITY.get(i4), false, false, false);
                if (booleanValue8) {
                    propertyGetterDescriptorImpl = null;
                } else {
                    getterFlags = protoBuf$Property.hasGetterFlags() ? protoBuf$Property.getGetterFlags() : i2;
                    bool = Flags.IS_NOT_DEFAULT.get(getterFlags);
                    Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_NOT_DEFAULT.get(getterFlags)");
                    booleanValue = bool.booleanValue();
                    bool6 = Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags);
                    Intrinsics.checkNotNullExpressionValue(bool6, "Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags)");
                    booleanValue3 = bool6.booleanValue();
                    bool6 = Flags.IS_INLINE_ACCESSOR.get(getterFlags);
                    Intrinsics.checkNotNullExpressionValue(bool6, "Flags.IS_INLINE_ACCESSOR.get(getterFlags)");
                    booleanValue2 = bool6.booleanValue();
                    annotations = getAnnotations(protoBuf$Property2, getterFlags, AnnotatedCallableKind.PROPERTY_GETTER);
                    if (booleanValue) {
                        createDefaultGetter = DescriptorFactory.createDefaultGetter(propertyDescriptorImpl, annotations);
                        Intrinsics.checkNotNullExpressionValue(createDefaultGetter, "DescriptorFactory.create…er(property, annotations)");
                    } else {
                        createDefaultGetter = new PropertyGetterDescriptorImpl(propertyDescriptorImpl, annotations, ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality) Flags.MODALITY.get(getterFlags)), ProtoEnumFlags.INSTANCE.visibility((ProtoBuf.Visibility) Flags.VISIBILITY.get(getterFlags)), booleanValue ^ 1, booleanValue3, booleanValue2, propertyDescriptorImpl.getKind(), null, SourceElement.NO_SOURCE);
                    }
                    createDefaultGetter.initialize(propertyDescriptorImpl.getReturnType());
                    propertyGetterDescriptorImpl = createDefaultGetter;
                }
                bool7 = Flags.HAS_SETTER.get(i4);
                Intrinsics.checkNotNullExpressionValue(bool7, "Flags.HAS_SETTER.get(flags)");
                if (bool7.booleanValue()) {
                    propertyDescriptor = propertyDescriptorImpl;
                    protoBuf$Property3 = protoBuf$Property2;
                    i = i4;
                    z = true;
                    propertySetterDescriptor = null;
                } else {
                    if (protoBuf$Property.hasSetterFlags()) {
                        i2 = protoBuf$Property.getSetterFlags();
                    }
                    getterFlags = i2;
                    bool = Flags.IS_NOT_DEFAULT.get(getterFlags);
                    Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_NOT_DEFAULT.get(setterFlags)");
                    booleanValue = bool.booleanValue();
                    bool6 = Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags);
                    Intrinsics.checkNotNullExpressionValue(bool6, "Flags.IS_EXTERNAL_ACCESSOR.get(setterFlags)");
                    booleanValue3 = bool6.booleanValue();
                    bool6 = Flags.IS_INLINE_ACCESSOR.get(getterFlags);
                    Intrinsics.checkNotNullExpressionValue(bool6, "Flags.IS_INLINE_ACCESSOR.get(setterFlags)");
                    booleanValue2 = bool6.booleanValue();
                    annotations = getAnnotations(protoBuf$Property2, getterFlags, AnnotatedCallableKind.PROPERTY_SETTER);
                    if (booleanValue) {
                        propertyDescriptor = propertyDescriptorImpl;
                        protoBuf$Property3 = protoBuf$Property2;
                        i = i4;
                        z = true;
                        propertySetterDescriptor = DescriptorFactory.createDefaultSetter(propertyDescriptor, annotations, Annotations.Companion.getEMPTY());
                        Intrinsics.checkNotNullExpressionValue(propertySetterDescriptor, "DescriptorFactory.create…ptor */\n                )");
                    } else {
                        PropertySetterDescriptorImpl propertySetterDescriptorImpl = r1;
                        PropertySetterDescriptorImpl propertySetterDescriptorImpl2 = new PropertySetterDescriptorImpl(propertyDescriptorImpl, annotations, ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality) Flags.MODALITY.get(getterFlags)), ProtoEnumFlags.INSTANCE.visibility((ProtoBuf.Visibility) Flags.VISIBILITY.get(getterFlags)), booleanValue ^ 1, booleanValue3, booleanValue2, propertyDescriptorImpl.getKind(), null, SourceElement.NO_SOURCE);
                        z = true;
                        propertyDescriptor = propertyDescriptorImpl;
                        protoBuf$Property3 = protoBuf$Property2;
                        i = i4;
                        PropertySetterDescriptorImpl propertySetterDescriptorImpl3 = propertySetterDescriptorImpl;
                        propertySetterDescriptorImpl3.initialize((ValueParameterDescriptor) CollectionsKt___CollectionsKt.single(DeserializationContext.childContext$default(childContext$default, propertySetterDescriptorImpl, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, 60, null).getMemberDeserializer().valueParameters(CollectionsKt__CollectionsJVMKt.listOf(protoBuf$Property.getSetterValueParameter()), protoBuf$Property3, AnnotatedCallableKind.PROPERTY_SETTER)));
                        propertySetterDescriptor = propertySetterDescriptorImpl3;
                    }
                }
                bool = Flags.HAS_CONSTANT.get(i);
                Intrinsics.checkNotNullExpressionValue(bool, "Flags.HAS_CONSTANT.get(flags)");
                if (bool.booleanValue()) {
                    propertyDescriptor.setCompileTimeInitializer(memberDeserializer.c.getStorageManager().createNullableLazyValue(new MemberDeserializer$loadProperty$3(memberDeserializer, protoBuf$Property3, propertyDescriptor)));
                }
                propertyDescriptor.initialize(propertyGetterDescriptorImpl, propertySetterDescriptor, new FieldDescriptorImpl(getPropertyFieldAnnotations(protoBuf$Property3, false), propertyDescriptor), new FieldDescriptorImpl(getPropertyFieldAnnotations(protoBuf$Property3, z), propertyDescriptor), checkExperimentalCoroutine(propertyDescriptor, childContext$default.getTypeDeserializer()));
                return propertyDescriptor;
            }
        }
        propertyDescriptorImpl = propertyDescriptorImpl3;
        createExtensionReceiverParameterForCallable = null;
        propertyDescriptorImpl.setType(type, ownTypeParameters, dispatchReceiverParameter, createExtensionReceiverParameterForCallable);
        bool = Flags.HAS_ANNOTATIONS.get(i4);
        Intrinsics.checkNotNullExpressionValue(bool, "Flags.HAS_ANNOTATIONS.get(flags)");
        i2 = Flags.getAccessorFlags(bool.booleanValue(), (ProtoBuf.Visibility) Flags.VISIBILITY.get(i4), (ProtoBuf.Modality) Flags.MODALITY.get(i4), false, false, false);
        if (booleanValue8) {
            propertyGetterDescriptorImpl = null;
        } else {
            if (protoBuf$Property.hasGetterFlags()) {
            }
            bool = Flags.IS_NOT_DEFAULT.get(getterFlags);
            Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_NOT_DEFAULT.get(getterFlags)");
            booleanValue = bool.booleanValue();
            bool6 = Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags);
            Intrinsics.checkNotNullExpressionValue(bool6, "Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags)");
            booleanValue3 = bool6.booleanValue();
            bool6 = Flags.IS_INLINE_ACCESSOR.get(getterFlags);
            Intrinsics.checkNotNullExpressionValue(bool6, "Flags.IS_INLINE_ACCESSOR.get(getterFlags)");
            booleanValue2 = bool6.booleanValue();
            annotations = getAnnotations(protoBuf$Property2, getterFlags, AnnotatedCallableKind.PROPERTY_GETTER);
            if (booleanValue) {
                createDefaultGetter = DescriptorFactory.createDefaultGetter(propertyDescriptorImpl, annotations);
                Intrinsics.checkNotNullExpressionValue(createDefaultGetter, "DescriptorFactory.create…er(property, annotations)");
            } else {
                createDefaultGetter = new PropertyGetterDescriptorImpl(propertyDescriptorImpl, annotations, ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality) Flags.MODALITY.get(getterFlags)), ProtoEnumFlags.INSTANCE.visibility((ProtoBuf.Visibility) Flags.VISIBILITY.get(getterFlags)), booleanValue ^ 1, booleanValue3, booleanValue2, propertyDescriptorImpl.getKind(), null, SourceElement.NO_SOURCE);
            }
            createDefaultGetter.initialize(propertyDescriptorImpl.getReturnType());
            propertyGetterDescriptorImpl = createDefaultGetter;
        }
        bool7 = Flags.HAS_SETTER.get(i4);
        Intrinsics.checkNotNullExpressionValue(bool7, "Flags.HAS_SETTER.get(flags)");
        if (bool7.booleanValue()) {
            propertyDescriptor = propertyDescriptorImpl;
            protoBuf$Property3 = protoBuf$Property2;
            i = i4;
            z = true;
            propertySetterDescriptor = null;
        } else {
            if (protoBuf$Property.hasSetterFlags()) {
                i2 = protoBuf$Property.getSetterFlags();
            }
            getterFlags = i2;
            bool = Flags.IS_NOT_DEFAULT.get(getterFlags);
            Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_NOT_DEFAULT.get(setterFlags)");
            booleanValue = bool.booleanValue();
            bool6 = Flags.IS_EXTERNAL_ACCESSOR.get(getterFlags);
            Intrinsics.checkNotNullExpressionValue(bool6, "Flags.IS_EXTERNAL_ACCESSOR.get(setterFlags)");
            booleanValue3 = bool6.booleanValue();
            bool6 = Flags.IS_INLINE_ACCESSOR.get(getterFlags);
            Intrinsics.checkNotNullExpressionValue(bool6, "Flags.IS_INLINE_ACCESSOR.get(setterFlags)");
            booleanValue2 = bool6.booleanValue();
            annotations = getAnnotations(protoBuf$Property2, getterFlags, AnnotatedCallableKind.PROPERTY_SETTER);
            if (booleanValue) {
                propertyDescriptor = propertyDescriptorImpl;
                protoBuf$Property3 = protoBuf$Property2;
                i = i4;
                z = true;
                propertySetterDescriptor = DescriptorFactory.createDefaultSetter(propertyDescriptor, annotations, Annotations.Companion.getEMPTY());
                Intrinsics.checkNotNullExpressionValue(propertySetterDescriptor, "DescriptorFactory.create…ptor */\n                )");
            } else {
                PropertySetterDescriptorImpl propertySetterDescriptorImpl4 = propertySetterDescriptorImpl2;
                PropertySetterDescriptorImpl propertySetterDescriptorImpl22 = new PropertySetterDescriptorImpl(propertyDescriptorImpl, annotations, ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality) Flags.MODALITY.get(getterFlags)), ProtoEnumFlags.INSTANCE.visibility((ProtoBuf.Visibility) Flags.VISIBILITY.get(getterFlags)), booleanValue ^ 1, booleanValue3, booleanValue2, propertyDescriptorImpl.getKind(), null, SourceElement.NO_SOURCE);
                z = true;
                propertyDescriptor = propertyDescriptorImpl;
                protoBuf$Property3 = protoBuf$Property2;
                i = i4;
                PropertySetterDescriptorImpl propertySetterDescriptorImpl32 = propertySetterDescriptorImpl4;
                propertySetterDescriptorImpl32.initialize((ValueParameterDescriptor) CollectionsKt___CollectionsKt.single(DeserializationContext.childContext$default(childContext$default, propertySetterDescriptorImpl4, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, 60, null).getMemberDeserializer().valueParameters(CollectionsKt__CollectionsJVMKt.listOf(protoBuf$Property.getSetterValueParameter()), protoBuf$Property3, AnnotatedCallableKind.PROPERTY_SETTER)));
                propertySetterDescriptor = propertySetterDescriptorImpl32;
            }
        }
        bool = Flags.HAS_CONSTANT.get(i);
        Intrinsics.checkNotNullExpressionValue(bool, "Flags.HAS_CONSTANT.get(flags)");
        if (bool.booleanValue()) {
            propertyDescriptor.setCompileTimeInitializer(memberDeserializer.c.getStorageManager().createNullableLazyValue(new MemberDeserializer$loadProperty$3(memberDeserializer, protoBuf$Property3, propertyDescriptor)));
        }
        propertyDescriptor.initialize(propertyGetterDescriptorImpl, propertySetterDescriptor, new FieldDescriptorImpl(getPropertyFieldAnnotations(protoBuf$Property3, false), propertyDescriptor), new FieldDescriptorImpl(getPropertyFieldAnnotations(protoBuf$Property3, z), propertyDescriptor), checkExperimentalCoroutine(propertyDescriptor, childContext$default.getTypeDeserializer()));
        return propertyDescriptor;
    }

    private final DeserializedMemberDescriptor$CoroutinesCompatibilityMode checkExperimentalCoroutine(DeserializedMemberDescriptor deserializedMemberDescriptor, TypeDeserializer typeDeserializer) {
        if (versionAndReleaseCoroutinesMismatch(deserializedMemberDescriptor) == null) {
            return DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE;
        }
        forceUpperBoundsComputation(typeDeserializer);
        if (typeDeserializer.getExperimentalSuspendFunctionTypeEncountered() != null) {
            deserializedMemberDescriptor = DeserializedMemberDescriptor$CoroutinesCompatibilityMode.INCOMPATIBLE;
        } else {
            deserializedMemberDescriptor = DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE;
        }
        return deserializedMemberDescriptor;
    }

    private final void forceUpperBoundsComputation(TypeDeserializer typeDeserializer) {
        for (TypeParameterDescriptor upperBounds : typeDeserializer.getOwnTypeParameters()) {
            upperBounds.getUpperBounds();
        }
    }

    private final void initializeWithCoroutinesExperimentalityStatus(DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<? extends TypeParameterDescriptor> list, List<? extends ValueParameterDescriptor> list2, KotlinType kotlinType, Modality modality, Visibility visibility, Map<? extends UserDataKey<?>, ?> map, boolean z) {
        DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor2 = deserializedSimpleFunctionDescriptor;
        ReceiverParameterDescriptor receiverParameterDescriptor3 = receiverParameterDescriptor;
        List<? extends TypeParameterDescriptor> list3 = list;
        deserializedSimpleFunctionDescriptor2.initialize(receiverParameterDescriptor3, receiverParameterDescriptor2, list3, list2, kotlinType, modality, visibility, map, computeExperimentalityModeForFunctions(deserializedSimpleFunctionDescriptor2, receiverParameterDescriptor3, list2, list3, kotlinType, z));
    }

    private final DeserializedMemberDescriptor$CoroutinesCompatibilityMode computeExperimentalityModeForFunctions(DeserializedCallableMemberDescriptor deserializedCallableMemberDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor, Collection<? extends ValueParameterDescriptor> collection, Collection<? extends TypeParameterDescriptor> collection2, KotlinType kotlinType, boolean z) {
        if (!versionAndReleaseCoroutinesMismatch(deserializedCallableMemberDescriptor)) {
            return DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE;
        }
        if (Intrinsics.areEqual(DescriptorUtilsKt.fqNameOrNull(deserializedCallableMemberDescriptor), SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME) != null) {
            return DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE;
        }
        Collection arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
        for (ValueParameterDescriptor type : collection) {
            arrayList.add(type.getType());
        }
        DeserializedCallableMemberDescriptor<KotlinType> plus = CollectionsKt___CollectionsKt.plus(arrayList, CollectionsKt__CollectionsKt.listOfNotNull(receiverParameterDescriptor != null ? receiverParameterDescriptor.getType() : null));
        if (kotlinType != null && containsSuspendFunctionType(kotlinType) == 1) {
            return DeserializedMemberDescriptor$CoroutinesCompatibilityMode.INCOMPATIBLE;
        }
        if ((collection2 instanceof Collection) == null || collection2.isEmpty() == null) {
            for (TypeParameterDescriptor upperBounds : collection2) {
                collection2 = upperBounds.getUpperBounds();
                Intrinsics.checkNotNullExpressionValue(collection2, "typeParameter.upperBounds");
                if (!((collection2 instanceof Collection) && collection2.isEmpty())) {
                    collection2 = collection2.iterator();
                    while (collection2.hasNext()) {
                        KotlinType kotlinType2 = (KotlinType) collection2.next();
                        Intrinsics.checkNotNullExpressionValue(kotlinType2, "it");
                        if (containsSuspendFunctionType(kotlinType2)) {
                            collection2 = true;
                            continue;
                            break;
                        }
                    }
                }
                collection2 = null;
                continue;
                if (collection2 != null) {
                    collection = true;
                    break;
                }
            }
        }
        collection = null;
        if (collection != null) {
            return DeserializedMemberDescriptor$CoroutinesCompatibilityMode.INCOMPATIBLE;
        }
        collection = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(plus, 10));
        for (KotlinType kotlinType3 : plus) {
            Intrinsics.checkNotNullExpressionValue(kotlinType3, "type");
            if (FunctionTypesKt.isSuspendFunctionType(kotlinType3) && kotlinType3.getArguments().size() <= 3) {
                collection2 = kotlinType3.getArguments();
                if (!((collection2 instanceof Collection) && collection2.isEmpty())) {
                    collection2 = collection2.iterator();
                    while (collection2.hasNext()) {
                        KotlinType type2 = ((TypeProjection) collection2.next()).getType();
                        Intrinsics.checkNotNullExpressionValue(type2, "it.type");
                        if (containsSuspendFunctionType(type2)) {
                            collection2 = true;
                            break;
                        }
                    }
                }
                collection2 = null;
                if (collection2 != null) {
                    collection2 = DeserializedMemberDescriptor$CoroutinesCompatibilityMode.INCOMPATIBLE;
                } else {
                    collection2 = DeserializedMemberDescriptor$CoroutinesCompatibilityMode.NEEDS_WRAPPER;
                }
            } else if (containsSuspendFunctionType(kotlinType3) != null) {
                collection2 = DeserializedMemberDescriptor$CoroutinesCompatibilityMode.INCOMPATIBLE;
            } else {
                collection2 = DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE;
            }
            collection.add(collection2);
        }
        deserializedCallableMemberDescriptor = (DeserializedMemberDescriptor$CoroutinesCompatibilityMode) CollectionsKt___CollectionsKt.max((Iterable) collection);
        if (deserializedCallableMemberDescriptor == null) {
            deserializedCallableMemberDescriptor = DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE;
        }
        if (z) {
            receiverParameterDescriptor = DeserializedMemberDescriptor$CoroutinesCompatibilityMode.NEEDS_WRAPPER;
        } else {
            receiverParameterDescriptor = DeserializedMemberDescriptor$CoroutinesCompatibilityMode.COMPATIBLE;
        }
        return (DeserializedMemberDescriptor$CoroutinesCompatibilityMode) ComparisonsKt___ComparisonsJvmKt.maxOf((Comparable) receiverParameterDescriptor, (Comparable) deserializedCallableMemberDescriptor);
    }

    private final boolean containsSuspendFunctionType(KotlinType kotlinType) {
        return TypeUtilsKt.contains(kotlinType, MemberDeserializer$containsSuspendFunctionType$1.INSTANCE);
    }

    private final boolean versionAndReleaseCoroutinesMismatch(DeserializedMemberDescriptor deserializedMemberDescriptor) {
        if (!this.c.getComponents().getConfiguration().getReleaseCoroutines()) {
            return false;
        }
        DeserializedMemberDescriptor<VersionRequirement> versionRequirements = deserializedMemberDescriptor.getVersionRequirements();
        if (!((versionRequirements instanceof Collection) && versionRequirements.isEmpty())) {
            for (VersionRequirement versionRequirement : versionRequirements) {
                Object obj;
                if (Intrinsics.areEqual(versionRequirement.getVersion(), (Object) new Version(1, 3, 0, 4, null)) && versionRequirement.getKind() == VersionKind.LANGUAGE_VERSION) {
                    obj = 1;
                    continue;
                } else {
                    obj = null;
                    continue;
                }
                if (obj != null) {
                    deserializedMemberDescriptor = null;
                    break;
                }
            }
        }
        deserializedMemberDescriptor = true;
        if (deserializedMemberDescriptor != null) {
            return true;
        }
        return false;
    }

    @NotNull
    public final SimpleFunctionDescriptor loadFunction(@NotNull ProtoBuf$Function protoBuf$Function) {
        Annotations receiverParameterAnnotations;
        VersionRequirementTable empty;
        ReceiverParameterDescriptor createExtensionReceiverParameterForCallable;
        ReceiverParameterDescriptor receiverParameterDescriptor;
        ReceiverParameterDescriptor dispatchReceiverParameter;
        List ownTypeParameters;
        MemberDeserializer memberDeserializer;
        List valueParameterList;
        List valueParameters;
        KotlinType type;
        Modality modality;
        Visibility visibility;
        Map emptyMap;
        Boolean bool;
        String str;
        CallableDescriptor callableDescriptor;
        DeserializationContext deserializationContext;
        Visibility visibility2;
        int i;
        Map map;
        ProtoBuf$Function protoBuf$Function2;
        Pair deserializeContractFromFunction;
        MemberDeserializer memberDeserializer2 = this;
        ProtoBuf$Function protoBuf$Function3 = protoBuf$Function;
        Intrinsics.checkNotNullParameter(protoBuf$Function3, "proto");
        int flags = protoBuf$Function.hasFlags() ? protoBuf$Function.getFlags() : loadOldFlags(protoBuf$Function.getOldFlags());
        Annotations annotations = getAnnotations(protoBuf$Function3, flags, AnnotatedCallableKind.FUNCTION);
        if (ProtoTypeTableUtilKt.hasReceiver(protoBuf$Function)) {
            receiverParameterAnnotations = getReceiverParameterAnnotations(protoBuf$Function3, AnnotatedCallableKind.FUNCTION);
        } else {
            receiverParameterAnnotations = Annotations.Companion.getEMPTY();
        }
        if (Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe(memberDeserializer2.c.getContainingDeclaration()).child(NameResolverUtilKt.getName(memberDeserializer2.c.getNameResolver(), protoBuf$Function.getName())), SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME)) {
            empty = VersionRequirementTable.Companion.getEMPTY();
        } else {
            empty = memberDeserializer2.c.getVersionRequirementTable();
        }
        CallableDescriptor deserializedSimpleFunctionDescriptor = new DeserializedSimpleFunctionDescriptor(memberDeserializer2.c.getContainingDeclaration(), null, annotations, NameResolverUtilKt.getName(memberDeserializer2.c.getNameResolver(), protoBuf$Function.getName()), ProtoEnumFlags.INSTANCE.memberKind((MemberKind) Flags.MEMBER_KIND.get(flags)), protoBuf$Function, memberDeserializer2.c.getNameResolver(), memberDeserializer2.c.getTypeTable(), empty, memberDeserializer2.c.getContainerSource(), null, 1024, null);
        DeserializationContext deserializationContext2 = memberDeserializer2.c;
        List typeParameterList = protoBuf$Function.getTypeParameterList();
        Intrinsics.checkNotNullExpressionValue(typeParameterList, "proto.typeParameterList");
        DeserializationContext childContext$default = DeserializationContext.childContext$default(deserializationContext2, deserializedSimpleFunctionDescriptor, typeParameterList, null, null, null, null, 60, null);
        ProtoBuf$Type receiverType = ProtoTypeTableUtilKt.receiverType(protoBuf$Function3, memberDeserializer2.c.getTypeTable());
        if (receiverType != null) {
            KotlinType type2 = childContext$default.getTypeDeserializer().type(receiverType);
            if (type2 != null) {
                createExtensionReceiverParameterForCallable = DescriptorFactory.createExtensionReceiverParameterForCallable(deserializedSimpleFunctionDescriptor, type2, receiverParameterAnnotations);
                receiverParameterDescriptor = createExtensionReceiverParameterForCallable;
                dispatchReceiverParameter = getDispatchReceiverParameter();
                ownTypeParameters = childContext$default.getTypeDeserializer().getOwnTypeParameters();
                memberDeserializer = childContext$default.getMemberDeserializer();
                valueParameterList = protoBuf$Function.getValueParameterList();
                Intrinsics.checkNotNullExpressionValue(valueParameterList, "proto.valueParameterList");
                valueParameters = memberDeserializer.valueParameters(valueParameterList, protoBuf$Function3, AnnotatedCallableKind.FUNCTION);
                type = childContext$default.getTypeDeserializer().type(ProtoTypeTableUtilKt.returnType(protoBuf$Function3, memberDeserializer2.c.getTypeTable()));
                modality = ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality) Flags.MODALITY.get(flags));
                visibility = ProtoEnumFlags.INSTANCE.visibility((ProtoBuf.Visibility) Flags.VISIBILITY.get(flags));
                emptyMap = MapsKt__MapsKt.emptyMap();
                bool = Flags.IS_SUSPEND.get(flags);
                str = "Flags.IS_SUSPEND.get(flags)";
                Intrinsics.checkNotNullExpressionValue(bool, str);
                callableDescriptor = deserializedSimpleFunctionDescriptor;
                deserializationContext = childContext$default;
                deserializedSimpleFunctionDescriptor = deserializedSimpleFunctionDescriptor;
                visibility2 = visibility;
                i = flags;
                map = emptyMap;
                protoBuf$Function2 = protoBuf$Function3;
                initializeWithCoroutinesExperimentalityStatus(callableDescriptor, receiverParameterDescriptor, dispatchReceiverParameter, ownTypeParameters, valueParameters, type, modality, visibility2, map, bool.booleanValue());
                bool = Flags.IS_OPERATOR.get(i);
                Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_OPERATOR.get(flags)");
                deserializedSimpleFunctionDescriptor.setOperator(bool.booleanValue());
                bool = Flags.IS_INFIX.get(i);
                Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_INFIX.get(flags)");
                deserializedSimpleFunctionDescriptor.setInfix(bool.booleanValue());
                bool = Flags.IS_EXTERNAL_FUNCTION.get(i);
                Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_EXTERNAL_FUNCTION.get(flags)");
                deserializedSimpleFunctionDescriptor.setExternal(bool.booleanValue());
                bool = Flags.IS_INLINE.get(i);
                Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_INLINE.get(flags)");
                deserializedSimpleFunctionDescriptor.setInline(bool.booleanValue());
                bool = Flags.IS_TAILREC.get(i);
                Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_TAILREC.get(flags)");
                deserializedSimpleFunctionDescriptor.setTailrec(bool.booleanValue());
                bool = Flags.IS_SUSPEND.get(i);
                Intrinsics.checkNotNullExpressionValue(bool, str);
                deserializedSimpleFunctionDescriptor.setSuspend(bool.booleanValue());
                bool = Flags.IS_EXPECT_FUNCTION.get(i);
                Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_EXPECT_FUNCTION.get(flags)");
                deserializedSimpleFunctionDescriptor.setExpect(bool.booleanValue());
                deserializeContractFromFunction = memberDeserializer2.c.getComponents().getContractDeserializer().deserializeContractFromFunction(protoBuf$Function2, deserializedSimpleFunctionDescriptor, memberDeserializer2.c.getTypeTable(), deserializationContext.getTypeDeserializer());
                if (deserializeContractFromFunction != null) {
                    deserializedSimpleFunctionDescriptor.putInUserDataMap((UserDataKey) deserializeContractFromFunction.getFirst(), deserializeContractFromFunction.getSecond());
                }
                return deserializedSimpleFunctionDescriptor;
            }
        }
        createExtensionReceiverParameterForCallable = null;
        receiverParameterDescriptor = createExtensionReceiverParameterForCallable;
        dispatchReceiverParameter = getDispatchReceiverParameter();
        ownTypeParameters = childContext$default.getTypeDeserializer().getOwnTypeParameters();
        memberDeserializer = childContext$default.getMemberDeserializer();
        valueParameterList = protoBuf$Function.getValueParameterList();
        Intrinsics.checkNotNullExpressionValue(valueParameterList, "proto.valueParameterList");
        valueParameters = memberDeserializer.valueParameters(valueParameterList, protoBuf$Function3, AnnotatedCallableKind.FUNCTION);
        type = childContext$default.getTypeDeserializer().type(ProtoTypeTableUtilKt.returnType(protoBuf$Function3, memberDeserializer2.c.getTypeTable()));
        modality = ProtoEnumFlags.INSTANCE.modality((ProtoBuf.Modality) Flags.MODALITY.get(flags));
        visibility = ProtoEnumFlags.INSTANCE.visibility((ProtoBuf.Visibility) Flags.VISIBILITY.get(flags));
        emptyMap = MapsKt__MapsKt.emptyMap();
        bool = Flags.IS_SUSPEND.get(flags);
        str = "Flags.IS_SUSPEND.get(flags)";
        Intrinsics.checkNotNullExpressionValue(bool, str);
        callableDescriptor = deserializedSimpleFunctionDescriptor;
        deserializationContext = childContext$default;
        deserializedSimpleFunctionDescriptor = deserializedSimpleFunctionDescriptor;
        visibility2 = visibility;
        i = flags;
        map = emptyMap;
        protoBuf$Function2 = protoBuf$Function3;
        initializeWithCoroutinesExperimentalityStatus(callableDescriptor, receiverParameterDescriptor, dispatchReceiverParameter, ownTypeParameters, valueParameters, type, modality, visibility2, map, bool.booleanValue());
        bool = Flags.IS_OPERATOR.get(i);
        Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_OPERATOR.get(flags)");
        deserializedSimpleFunctionDescriptor.setOperator(bool.booleanValue());
        bool = Flags.IS_INFIX.get(i);
        Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_INFIX.get(flags)");
        deserializedSimpleFunctionDescriptor.setInfix(bool.booleanValue());
        bool = Flags.IS_EXTERNAL_FUNCTION.get(i);
        Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_EXTERNAL_FUNCTION.get(flags)");
        deserializedSimpleFunctionDescriptor.setExternal(bool.booleanValue());
        bool = Flags.IS_INLINE.get(i);
        Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_INLINE.get(flags)");
        deserializedSimpleFunctionDescriptor.setInline(bool.booleanValue());
        bool = Flags.IS_TAILREC.get(i);
        Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_TAILREC.get(flags)");
        deserializedSimpleFunctionDescriptor.setTailrec(bool.booleanValue());
        bool = Flags.IS_SUSPEND.get(i);
        Intrinsics.checkNotNullExpressionValue(bool, str);
        deserializedSimpleFunctionDescriptor.setSuspend(bool.booleanValue());
        bool = Flags.IS_EXPECT_FUNCTION.get(i);
        Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_EXPECT_FUNCTION.get(flags)");
        deserializedSimpleFunctionDescriptor.setExpect(bool.booleanValue());
        deserializeContractFromFunction = memberDeserializer2.c.getComponents().getContractDeserializer().deserializeContractFromFunction(protoBuf$Function2, deserializedSimpleFunctionDescriptor, memberDeserializer2.c.getTypeTable(), deserializationContext.getTypeDeserializer());
        if (deserializeContractFromFunction != null) {
            deserializedSimpleFunctionDescriptor.putInUserDataMap((UserDataKey) deserializeContractFromFunction.getFirst(), deserializeContractFromFunction.getSecond());
        }
        return deserializedSimpleFunctionDescriptor;
    }

    @NotNull
    public final TypeAliasDescriptor loadTypeAlias(@NotNull ProtoBuf$TypeAlias protoBuf$TypeAlias) {
        MemberDeserializer memberDeserializer = this;
        ProtoBuf$TypeAlias protoBuf$TypeAlias2 = protoBuf$TypeAlias;
        Intrinsics.checkNotNullParameter(protoBuf$TypeAlias2, "proto");
        Companion companion = Annotations.Companion;
        Iterable<Annotation> annotationList = protoBuf$TypeAlias.getAnnotationList();
        Intrinsics.checkNotNullExpressionValue(annotationList, "proto.annotationList");
        Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(annotationList, 10));
        for (Annotation annotation : annotationList) {
            AnnotationDeserializer annotationDeserializer = memberDeserializer.annotationDeserializer;
            Intrinsics.checkNotNullExpressionValue(annotation, "it");
            arrayList.add(annotationDeserializer.deserializeAnnotation(annotation, memberDeserializer.c.getNameResolver()));
        }
        DeserializedTypeAliasDescriptor deserializedTypeAliasDescriptor = new DeserializedTypeAliasDescriptor(memberDeserializer.c.getStorageManager(), memberDeserializer.c.getContainingDeclaration(), companion.create(arrayList), NameResolverUtilKt.getName(memberDeserializer.c.getNameResolver(), protoBuf$TypeAlias.getName()), ProtoEnumFlags.INSTANCE.visibility((ProtoBuf.Visibility) Flags.VISIBILITY.get(protoBuf$TypeAlias.getFlags())), protoBuf$TypeAlias, memberDeserializer.c.getNameResolver(), memberDeserializer.c.getTypeTable(), memberDeserializer.c.getVersionRequirementTable(), memberDeserializer.c.getContainerSource());
        DeserializationContext deserializationContext = memberDeserializer.c;
        List typeParameterList = protoBuf$TypeAlias.getTypeParameterList();
        Intrinsics.checkNotNullExpressionValue(typeParameterList, "proto.typeParameterList");
        DeserializedTypeAliasDescriptor deserializedTypeAliasDescriptor2 = deserializedTypeAliasDescriptor;
        DeserializationContext childContext$default = DeserializationContext.childContext$default(deserializationContext, deserializedTypeAliasDescriptor, typeParameterList, null, null, null, null, 60, null);
        deserializedTypeAliasDescriptor2.initialize(childContext$default.getTypeDeserializer().getOwnTypeParameters(), childContext$default.getTypeDeserializer().simpleType(ProtoTypeTableUtilKt.underlyingType(protoBuf$TypeAlias2, memberDeserializer.c.getTypeTable()), false), childContext$default.getTypeDeserializer().simpleType(ProtoTypeTableUtilKt.expandedType(protoBuf$TypeAlias2, memberDeserializer.c.getTypeTable()), false), checkExperimentalCoroutine(deserializedTypeAliasDescriptor2, childContext$default.getTypeDeserializer()));
        return deserializedTypeAliasDescriptor2;
    }

    private final ReceiverParameterDescriptor getDispatchReceiverParameter() {
        DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
        if (!(containingDeclaration instanceof ClassDescriptor)) {
            containingDeclaration = null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) containingDeclaration;
        return classDescriptor != null ? classDescriptor.getThisAsReceiverParameter() : null;
    }

    @NotNull
    public final ClassConstructorDescriptor loadConstructor(@NotNull ProtoBuf$Constructor protoBuf$Constructor, boolean z) {
        ProtoBuf$Constructor protoBuf$Constructor2 = protoBuf$Constructor;
        Intrinsics.checkNotNullParameter(protoBuf$Constructor2, "proto");
        DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
        if (containingDeclaration != null) {
            DeserializedMemberDescriptor$CoroutinesCompatibilityMode deserializedMemberDescriptor$CoroutinesCompatibilityMode;
            ClassConstructorDescriptor classConstructorDescriptor;
            Collection valueParameters;
            Collection typeParameters;
            ClassDescriptor classDescriptor = (ClassDescriptor) containingDeclaration;
            FunctionDescriptorImpl deserializedClassConstructorDescriptor = new DeserializedClassConstructorDescriptor(classDescriptor, null, getAnnotations(protoBuf$Constructor2, protoBuf$Constructor.getFlags(), AnnotatedCallableKind.FUNCTION), z, CallableMemberDescriptor$Kind.DECLARATION, protoBuf$Constructor, r7.c.getNameResolver(), r7.c.getTypeTable(), r7.c.getVersionRequirementTable(), r7.c.getContainerSource(), null, 1024, null);
            MemberDeserializer memberDeserializer = DeserializationContext.childContext$default(r7.c, deserializedClassConstructorDescriptor, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, 60, null).getMemberDeserializer();
            List valueParameterList = protoBuf$Constructor.getValueParameterList();
            Intrinsics.checkNotNullExpressionValue(valueParameterList, "proto.valueParameterList");
            deserializedClassConstructorDescriptor.initialize(memberDeserializer.valueParameters(valueParameterList, protoBuf$Constructor2, AnnotatedCallableKind.FUNCTION), ProtoEnumFlags.INSTANCE.visibility((ProtoBuf.Visibility) Flags.VISIBILITY.get(protoBuf$Constructor.getFlags())));
            deserializedClassConstructorDescriptor.setReturnType(classDescriptor.getDefaultType());
            DeclarationDescriptor containingDeclaration2 = r7.c.getContainingDeclaration();
            if (!(containingDeclaration2 instanceof DeserializedClassDescriptor)) {
                containingDeclaration2 = null;
            }
            DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor) containingDeclaration2;
            Object obj = 1;
            if (deserializedClassDescriptor != null) {
                DeserializationContext c = deserializedClassDescriptor.getC();
                if (c != null) {
                    TypeDeserializer typeDeserializer = c.getTypeDeserializer();
                    if (typeDeserializer != null && typeDeserializer.getExperimentalSuspendFunctionTypeEncountered() && versionAndReleaseCoroutinesMismatch(deserializedClassConstructorDescriptor)) {
                        if (obj == null) {
                            deserializedMemberDescriptor$CoroutinesCompatibilityMode = DeserializedMemberDescriptor$CoroutinesCompatibilityMode.INCOMPATIBLE;
                            classConstructorDescriptor = deserializedClassConstructorDescriptor;
                        } else {
                            valueParameters = deserializedClassConstructorDescriptor.getValueParameters();
                            Intrinsics.checkNotNullExpressionValue(valueParameters, "descriptor.valueParameters");
                            typeParameters = deserializedClassConstructorDescriptor.getTypeParameters();
                            Intrinsics.checkNotNullExpressionValue(typeParameters, "descriptor.typeParameters");
                            classConstructorDescriptor = deserializedClassConstructorDescriptor;
                            deserializedMemberDescriptor$CoroutinesCompatibilityMode = computeExperimentalityModeForFunctions(deserializedClassConstructorDescriptor, null, valueParameters, typeParameters, deserializedClassConstructorDescriptor.getReturnType(), false);
                        }
                        classConstructorDescriptor.setCoroutinesExperimentalCompatibilityMode$deserialization(deserializedMemberDescriptor$CoroutinesCompatibilityMode);
                        return classConstructorDescriptor;
                    }
                }
            }
            obj = null;
            if (obj == null) {
                valueParameters = deserializedClassConstructorDescriptor.getValueParameters();
                Intrinsics.checkNotNullExpressionValue(valueParameters, "descriptor.valueParameters");
                typeParameters = deserializedClassConstructorDescriptor.getTypeParameters();
                Intrinsics.checkNotNullExpressionValue(typeParameters, "descriptor.typeParameters");
                classConstructorDescriptor = deserializedClassConstructorDescriptor;
                deserializedMemberDescriptor$CoroutinesCompatibilityMode = computeExperimentalityModeForFunctions(deserializedClassConstructorDescriptor, null, valueParameters, typeParameters, deserializedClassConstructorDescriptor.getReturnType(), false);
            } else {
                deserializedMemberDescriptor$CoroutinesCompatibilityMode = DeserializedMemberDescriptor$CoroutinesCompatibilityMode.INCOMPATIBLE;
                classConstructorDescriptor = deserializedClassConstructorDescriptor;
            }
            classConstructorDescriptor.setCoroutinesExperimentalCompatibilityMode$deserialization(deserializedMemberDescriptor$CoroutinesCompatibilityMode);
            return classConstructorDescriptor;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
    }

    private final Annotations getAnnotations(MessageLite messageLite, int i, AnnotatedCallableKind annotatedCallableKind) {
        if (Flags.HAS_ANNOTATIONS.get(i).booleanValue() == 0) {
            return Annotations.Companion.getEMPTY();
        }
        return new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), new MemberDeserializer$getAnnotations$1(this, messageLite, annotatedCallableKind));
    }

    private final Annotations getPropertyFieldAnnotations(ProtoBuf$Property protoBuf$Property, boolean z) {
        if (Flags.HAS_ANNOTATIONS.get(protoBuf$Property.getFlags()).booleanValue()) {
            return new NonEmptyDeserializedAnnotations(this.c.getStorageManager(), new MemberDeserializer$getPropertyFieldAnnotations$1(this, z, protoBuf$Property));
        }
        return Annotations.Companion.getEMPTY();
    }

    private final Annotations getReceiverParameterAnnotations(MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        return new DeserializedAnnotations(this.c.getStorageManager(), new MemberDeserializer$getReceiverParameterAnnotations$1(this, messageLite, annotatedCallableKind));
    }

    private final List<ValueParameterDescriptor> valueParameters(List<ProtoBuf$ValueParameter> list, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
        if (containingDeclaration != null) {
            CallableDescriptor callableDescriptor = (CallableDescriptor) containingDeclaration;
            containingDeclaration = callableDescriptor.getContainingDeclaration();
            Intrinsics.checkNotNullExpressionValue(containingDeclaration, "callableDescriptor.containingDeclaration");
            ProtoContainer asProtoContainer = asProtoContainer(containingDeclaration);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object next : list) {
                Annotations nonEmptyDeserializedAnnotations;
                Name name;
                KotlinType type;
                Boolean bool;
                boolean booleanValue;
                boolean booleanValue2;
                boolean booleanValue3;
                ProtoBuf$Type varargElementType;
                KotlinType type2;
                SourceElement sourceElement;
                ArrayList arrayList2;
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ProtoBuf$ValueParameter protoBuf$ValueParameter = (ProtoBuf$ValueParameter) next;
                int flags = protoBuf$ValueParameter.hasFlags() ? protoBuf$ValueParameter.getFlags() : 0;
                if (asProtoContainer != null) {
                    Boolean bool2 = Flags.HAS_ANNOTATIONS.get(flags);
                    Intrinsics.checkNotNullExpressionValue(bool2, "Flags.HAS_ANNOTATIONS.get(flags)");
                    if (bool2.booleanValue()) {
                        nonEmptyDeserializedAnnotations = new NonEmptyDeserializedAnnotations(r8.c.getStorageManager(), new MemberDeserializer$valueParameters$$inlined$mapIndexed$lambda$1(i, protoBuf$ValueParameter, this, asProtoContainer, messageLite, annotatedCallableKind, callableDescriptor));
                        name = NameResolverUtilKt.getName(r8.c.getNameResolver(), protoBuf$ValueParameter.getName());
                        type = r8.c.getTypeDeserializer().type(ProtoTypeTableUtilKt.type(protoBuf$ValueParameter, r8.c.getTypeTable()));
                        bool = Flags.DECLARES_DEFAULT_VALUE.get(flags);
                        Intrinsics.checkNotNullExpressionValue(bool, "Flags.DECLARES_DEFAULT_VALUE.get(flags)");
                        booleanValue = bool.booleanValue();
                        bool = Flags.IS_CROSSINLINE.get(flags);
                        Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_CROSSINLINE.get(flags)");
                        booleanValue2 = bool.booleanValue();
                        bool = Flags.IS_NOINLINE.get(flags);
                        Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_NOINLINE.get(flags)");
                        booleanValue3 = bool.booleanValue();
                        varargElementType = ProtoTypeTableUtilKt.varargElementType(protoBuf$ValueParameter, r8.c.getTypeTable());
                        type2 = varargElementType == null ? r8.c.getTypeDeserializer().type(varargElementType) : null;
                        sourceElement = SourceElement.NO_SOURCE;
                        Intrinsics.checkNotNullExpressionValue(sourceElement, "SourceElement.NO_SOURCE");
                        arrayList2 = arrayList;
                        arrayList2.add(new ValueParameterDescriptorImpl(callableDescriptor, null, i, nonEmptyDeserializedAnnotations, name, type, booleanValue, booleanValue2, booleanValue3, type2, sourceElement));
                        arrayList = arrayList2;
                        i = i2;
                    }
                }
                nonEmptyDeserializedAnnotations = Annotations.Companion.getEMPTY();
                name = NameResolverUtilKt.getName(r8.c.getNameResolver(), protoBuf$ValueParameter.getName());
                type = r8.c.getTypeDeserializer().type(ProtoTypeTableUtilKt.type(protoBuf$ValueParameter, r8.c.getTypeTable()));
                bool = Flags.DECLARES_DEFAULT_VALUE.get(flags);
                Intrinsics.checkNotNullExpressionValue(bool, "Flags.DECLARES_DEFAULT_VALUE.get(flags)");
                booleanValue = bool.booleanValue();
                bool = Flags.IS_CROSSINLINE.get(flags);
                Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_CROSSINLINE.get(flags)");
                booleanValue2 = bool.booleanValue();
                bool = Flags.IS_NOINLINE.get(flags);
                Intrinsics.checkNotNullExpressionValue(bool, "Flags.IS_NOINLINE.get(flags)");
                booleanValue3 = bool.booleanValue();
                varargElementType = ProtoTypeTableUtilKt.varargElementType(protoBuf$ValueParameter, r8.c.getTypeTable());
                if (varargElementType == null) {
                }
                type2 = varargElementType == null ? r8.c.getTypeDeserializer().type(varargElementType) : null;
                sourceElement = SourceElement.NO_SOURCE;
                Intrinsics.checkNotNullExpressionValue(sourceElement, "SourceElement.NO_SOURCE");
                arrayList2 = arrayList;
                arrayList2.add(new ValueParameterDescriptorImpl(callableDescriptor, null, i, nonEmptyDeserializedAnnotations, name, type, booleanValue, booleanValue2, booleanValue3, type2, sourceElement));
                arrayList = arrayList2;
                i = i2;
            }
            return CollectionsKt___CollectionsKt.toList(arrayList);
        }
        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
    }

    private final ProtoContainer asProtoContainer(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor instanceof PackageFragmentDescriptor) {
            return new Package(((PackageFragmentDescriptor) declarationDescriptor).getFqName(), this.c.getNameResolver(), this.c.getTypeTable(), this.c.getContainerSource());
        }
        return declarationDescriptor instanceof DeserializedClassDescriptor ? ((DeserializedClassDescriptor) declarationDescriptor).getThisAsProtoContainer$deserialization() : null;
    }
}
