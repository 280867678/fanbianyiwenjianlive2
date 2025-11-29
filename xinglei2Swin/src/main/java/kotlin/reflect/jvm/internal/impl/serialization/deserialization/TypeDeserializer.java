package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type$Argument;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type.Argument.Projection;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionForAbsentTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TypeDeserializer {
    private final DeserializationContext c;
    private final Function1<Integer, ClassifierDescriptor> classifierDescriptors;
    private final String containerPresentableName;
    private final String debugName;
    private boolean experimentalSuspendFunctionTypeEncountered;
    private final TypeDeserializer parent;
    private final Function1<Integer, ClassifierDescriptor> typeAliasDescriptors;
    private final Map<Integer, TypeParameterDescriptor> typeParameterDescriptors;

    public TypeDeserializer(@NotNull DeserializationContext deserializationContext, @Nullable TypeDeserializer typeDeserializer, @NotNull List<ProtoBuf$TypeParameter> list, @NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(deserializationContext, "c");
        Intrinsics.checkNotNullParameter(list, "typeParameterProtos");
        Intrinsics.checkNotNullParameter(str, "debugName");
        Intrinsics.checkNotNullParameter(str2, "containerPresentableName");
        this.c = deserializationContext;
        this.parent = typeDeserializer;
        this.debugName = str;
        this.containerPresentableName = str2;
        this.experimentalSuspendFunctionTypeEncountered = z;
        this.classifierDescriptors = this.c.getStorageManager().createMemoizedFunctionWithNullableValues(new TypeDeserializer$classifierDescriptors$1(this));
        this.typeAliasDescriptors = this.c.getStorageManager().createMemoizedFunctionWithNullableValues(new TypeDeserializer$typeAliasDescriptors$1(this));
        if (list.isEmpty() != null) {
            deserializationContext = MapsKt__MapsKt.emptyMap();
        } else {
            deserializationContext = new LinkedHashMap();
            typeDeserializer = null;
            for (ProtoBuf$TypeParameter protoBuf$TypeParameter : list) {
                deserializationContext.put(Integer.valueOf(protoBuf$TypeParameter.getId()), new DeserializedTypeParameterDescriptor(this.c, protoBuf$TypeParameter, typeDeserializer));
                typeDeserializer++;
            }
        }
        this.typeParameterDescriptors = deserializationContext;
    }

    public /* synthetic */ TypeDeserializer(DeserializationContext deserializationContext, TypeDeserializer typeDeserializer, List list, String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(deserializationContext, typeDeserializer, list, str, str2, (i & 32) != 0 ? false : z);
    }

    public final boolean getExperimentalSuspendFunctionTypeEncountered() {
        return this.experimentalSuspendFunctionTypeEncountered;
    }

    @NotNull
    public final List<TypeParameterDescriptor> getOwnTypeParameters() {
        return CollectionsKt___CollectionsKt.toList(this.typeParameterDescriptors.values());
    }

    @NotNull
    public final KotlinType type(@NotNull ProtoBuf$Type protoBuf$Type) {
        Intrinsics.checkNotNullParameter(protoBuf$Type, "proto");
        if (!protoBuf$Type.hasFlexibleTypeCapabilitiesId()) {
            return simpleType(protoBuf$Type, true);
        }
        String string = this.c.getNameResolver().getString(protoBuf$Type.getFlexibleTypeCapabilitiesId());
        SimpleType simpleType$default = simpleType$default(this, protoBuf$Type, false, 2, null);
        ProtoBuf$Type flexibleUpperBound = ProtoTypeTableUtilKt.flexibleUpperBound(protoBuf$Type, this.c.getTypeTable());
        Intrinsics.checkNotNull(flexibleUpperBound);
        return this.c.getComponents().getFlexibleTypeDeserializer().create(protoBuf$Type, string, simpleType$default, simpleType$default(this, flexibleUpperBound, false, 2, null));
    }

    public static /* synthetic */ SimpleType simpleType$default(TypeDeserializer typeDeserializer, ProtoBuf$Type protoBuf$Type, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return typeDeserializer.simpleType(protoBuf$Type, z);
    }

    @NotNull
    public final SimpleType simpleType(@NotNull ProtoBuf$Type protoBuf$Type, boolean z) {
        Intrinsics.checkNotNullParameter(protoBuf$Type, "proto");
        SimpleType computeLocalClassifierReplacementType = protoBuf$Type.hasClassName() ? computeLocalClassifierReplacementType(protoBuf$Type.getClassName()) : protoBuf$Type.hasTypeAliasName() ? computeLocalClassifierReplacementType(protoBuf$Type.getTypeAliasName()) : null;
        if (computeLocalClassifierReplacementType != null) {
            return computeLocalClassifierReplacementType;
        }
        TypeConstructor typeConstructor = typeConstructor(protoBuf$Type);
        if (ErrorUtils.isError(typeConstructor.getDeclarationDescriptor())) {
            protoBuf$Type = ErrorUtils.createErrorTypeWithCustomConstructor(typeConstructor.toString(), typeConstructor);
            Intrinsics.checkNotNullExpressionValue(protoBuf$Type, "ErrorUtils.createErrorTy….toString(), constructor)");
            return protoBuf$Type;
        }
        Iterable deserializedAnnotations = new DeserializedAnnotations(this.c.getStorageManager(), new TypeDeserializer$simpleType$annotations$1(this, protoBuf$Type));
        Iterable invoke = new TypeDeserializer$simpleType$1(this).invoke(protoBuf$Type);
        Iterable arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(invoke, 10));
        int i = 0;
        for (Object next : invoke) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ProtoBuf$Type$Argument protoBuf$Type$Argument = (ProtoBuf$Type$Argument) next;
            List parameters = typeConstructor.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "constructor.parameters");
            arrayList.add(typeArgument((TypeParameterDescriptor) CollectionsKt___CollectionsKt.getOrNull(parameters, i), protoBuf$Type$Argument));
            i = i2;
        }
        List toList = CollectionsKt___CollectionsKt.toList(arrayList);
        ClassifierDescriptor declarationDescriptor = typeConstructor.getDeclarationDescriptor();
        if (z && (declarationDescriptor instanceof TypeAliasDescriptor)) {
            boolean z2;
            z = KotlinTypeFactory.INSTANCE;
            z = KotlinTypeFactory.computeExpandedType((TypeAliasDescriptor) declarationDescriptor, toList);
            if (!KotlinTypeKt.isNullable(z)) {
                if (!protoBuf$Type.getNullable()) {
                    z2 = false;
                    z = z.makeNullableAsSpecified(z2).replaceAnnotations(Annotations.Companion.create(CollectionsKt___CollectionsKt.plus(deserializedAnnotations, z.getAnnotations())));
                }
            }
            z2 = true;
            z = z.makeNullableAsSpecified(z2).replaceAnnotations(Annotations.Companion.create(CollectionsKt___CollectionsKt.plus(deserializedAnnotations, z.getAnnotations())));
        } else {
            z = Flags.SUSPEND_TYPE.get(protoBuf$Type.getFlags());
            Intrinsics.checkNotNullExpressionValue(z, "Flags.SUSPEND_TYPE.get(proto.flags)");
            if (z.booleanValue()) {
                z = createSuspendFunctionType(deserializedAnnotations, typeConstructor, toList, protoBuf$Type.getNullable());
            } else {
                z = KotlinTypeFactory.simpleType$default(deserializedAnnotations, typeConstructor, toList, protoBuf$Type.getNullable(), null, 16, null);
            }
        }
        ProtoBuf$Type abbreviatedType = ProtoTypeTableUtilKt.abbreviatedType(protoBuf$Type, this.c.getTypeTable());
        if (abbreviatedType != null) {
            computeLocalClassifierReplacementType = SpecialTypesKt.withAbbreviation(z, simpleType(abbreviatedType, false));
            if (computeLocalClassifierReplacementType != null) {
                z = computeLocalClassifierReplacementType;
            }
        }
        if (!protoBuf$Type.hasClassName()) {
            return z;
        }
        return this.c.getComponents().getPlatformDependentTypeTransformer().transformPlatformType(NameResolverUtilKt.getClassId(this.c.getNameResolver(), protoBuf$Type.getClassName()), z);
    }

    private final TypeConstructor typeConstructor(ProtoBuf$Type protoBuf$Type) {
        TypeDeserializer$typeConstructor$1 typeDeserializer$typeConstructor$1 = new TypeDeserializer$typeConstructor$1(this, protoBuf$Type);
        ClassifierDescriptor classifierDescriptor;
        if (protoBuf$Type.hasClassName()) {
            classifierDescriptor = (ClassifierDescriptor) this.classifierDescriptors.invoke(Integer.valueOf(protoBuf$Type.getClassName()));
            if (classifierDescriptor == null) {
                classifierDescriptor = typeDeserializer$typeConstructor$1.invoke(protoBuf$Type.getClassName());
            }
            protoBuf$Type = classifierDescriptor.getTypeConstructor();
            Intrinsics.checkNotNullExpressionValue(protoBuf$Type, "(classifierDescriptors(p…assName)).typeConstructor");
            return protoBuf$Type;
        } else if (protoBuf$Type.hasTypeParameter()) {
            TypeConstructor typeParameterTypeConstructor = typeParameterTypeConstructor(protoBuf$Type.getTypeParameter());
            if (typeParameterTypeConstructor != null) {
                return typeParameterTypeConstructor;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown type parameter ");
            stringBuilder.append(protoBuf$Type.getTypeParameter());
            stringBuilder.append(". Please try recompiling module containing \"");
            stringBuilder.append(this.containerPresentableName);
            stringBuilder.append(Typography.quote);
            protoBuf$Type = ErrorUtils.createErrorTypeConstructor(stringBuilder.toString());
            Intrinsics.checkNotNullExpressionValue(protoBuf$Type, "ErrorUtils.createErrorTy…\\\"\"\n                    )");
            return protoBuf$Type;
        } else if (protoBuf$Type.hasTypeParameterName()) {
            DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
            Object string = this.c.getNameResolver().getString(protoBuf$Type.getTypeParameterName());
            for (Object next : getOwnTypeParameters()) {
                if (Intrinsics.areEqual(((TypeParameterDescriptor) next).getName().asString(), string)) {
                    break;
                }
            }
            Object next2 = null;
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) next2;
            if (typeParameterDescriptor != null) {
                TypeConstructor typeConstructor = typeParameterDescriptor.getTypeConstructor();
                if (typeConstructor != null) {
                    protoBuf$Type = typeConstructor;
                    Intrinsics.checkNotNullExpressionValue(protoBuf$Type, "parameter?.typeConstruct…ter $name in $container\")");
                    return protoBuf$Type;
                }
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Deserialized type parameter ");
            stringBuilder2.append(string);
            stringBuilder2.append(" in ");
            stringBuilder2.append(containingDeclaration);
            protoBuf$Type = ErrorUtils.createErrorTypeConstructor(stringBuilder2.toString());
            Intrinsics.checkNotNullExpressionValue(protoBuf$Type, "parameter?.typeConstruct…ter $name in $container\")");
            return protoBuf$Type;
        } else if (protoBuf$Type.hasTypeAliasName()) {
            classifierDescriptor = (ClassifierDescriptor) this.typeAliasDescriptors.invoke(Integer.valueOf(protoBuf$Type.getTypeAliasName()));
            if (classifierDescriptor == null) {
                classifierDescriptor = typeDeserializer$typeConstructor$1.invoke(protoBuf$Type.getTypeAliasName());
            }
            protoBuf$Type = classifierDescriptor.getTypeConstructor();
            Intrinsics.checkNotNullExpressionValue(protoBuf$Type, "(typeAliasDescriptors(pr…iasName)).typeConstructor");
            return protoBuf$Type;
        } else {
            protoBuf$Type = ErrorUtils.createErrorTypeConstructor("Unknown type");
            Intrinsics.checkNotNullExpressionValue(protoBuf$Type, "ErrorUtils.createErrorTy…nstructor(\"Unknown type\")");
            return protoBuf$Type;
        }
    }

    private final SimpleType createSuspendFunctionType(Annotations annotations, TypeConstructor typeConstructor, List<? extends TypeProjection> list, boolean z) {
        int size = typeConstructor.getParameters().size() - list.size();
        SimpleType simpleType = null;
        if (size == 0) {
            simpleType = createSuspendFunctionTypeForBasicCase(annotations, typeConstructor, list, z);
        } else if (size == 1) {
            size = list.size() - 1;
            if (size >= 0) {
                ClassifierDescriptor suspendFunction = typeConstructor.getBuiltIns().getSuspendFunction(size);
                Intrinsics.checkNotNullExpressionValue(suspendFunction, "functionTypeConstructor.…getSuspendFunction(arity)");
                TypeConstructor typeConstructor2 = suspendFunction.getTypeConstructor();
                Intrinsics.checkNotNullExpressionValue(typeConstructor2, "functionTypeConstructor.…on(arity).typeConstructor");
                simpleType = KotlinTypeFactory.simpleType$default(annotations, typeConstructor2, list, z, null, 16, null);
            }
        }
        if (simpleType != null) {
            return simpleType;
        }
        annotations = new StringBuilder();
        annotations.append("Bad suspend function in metadata with constructor: ");
        annotations.append(typeConstructor);
        simpleType = ErrorUtils.createErrorTypeWithArguments(annotations.toString(), list);
        Intrinsics.checkNotNullExpressionValue(simpleType, "ErrorUtils.createErrorTy…      arguments\n        )");
        return simpleType;
    }

    private final SimpleType createSuspendFunctionTypeForBasicCase(Annotations annotations, TypeConstructor typeConstructor, List<? extends TypeProjection> list, boolean z) {
        annotations = KotlinTypeFactory.simpleType$default(annotations, typeConstructor, list, z, null, 16, null);
        if (FunctionTypesKt.isFunctionType(annotations) == null) {
            return null;
        }
        return transformRuntimeFunctionTypeToSuspendFunction(annotations);
    }

    private final SimpleType transformRuntimeFunctionTypeToSuspendFunction(KotlinType kotlinType) {
        boolean releaseCoroutines = this.c.getComponents().getConfiguration().getReleaseCoroutines();
        TypeProjection typeProjection = (TypeProjection) CollectionsKt___CollectionsKt.lastOrNull(FunctionTypesKt.getValueParameterTypesFromFunctionType(kotlinType));
        Object obj = null;
        if (typeProjection != null) {
            KotlinType type = typeProjection.getType();
            if (type != null) {
                Intrinsics.checkNotNullExpressionValue(type, "funType.getValueParamete…ll()?.type ?: return null");
                DeclarationDescriptor declarationDescriptor = type.getConstructor().getDeclarationDescriptor();
                FqName fqNameSafe = declarationDescriptor != null ? DescriptorUtilsKt.getFqNameSafe(declarationDescriptor) : null;
                boolean z = true;
                if (type.getArguments().size() == 1) {
                    if (SuspendFunctionTypesKt.isContinuation(fqNameSafe, true) || SuspendFunctionTypesKt.isContinuation(fqNameSafe, false)) {
                        type = ((TypeProjection) CollectionsKt___CollectionsKt.single(type.getArguments())).getType();
                        Intrinsics.checkNotNullExpressionValue(type, "continuationArgumentType.arguments.single().type");
                        DeclarationDescriptor containingDeclaration = this.c.getContainingDeclaration();
                        if (!(containingDeclaration instanceof CallableDescriptor)) {
                            containingDeclaration = null;
                        }
                        CallableDescriptor callableDescriptor = (CallableDescriptor) containingDeclaration;
                        if (callableDescriptor != null) {
                            obj = DescriptorUtilsKt.fqNameOrNull(callableDescriptor);
                        }
                        if (Intrinsics.areEqual(obj, SuspendFunctionTypeUtilKt.KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME)) {
                            return createSimpleSuspendFunctionType(kotlinType, type);
                        }
                        if (!this.experimentalSuspendFunctionTypeEncountered) {
                            if (!releaseCoroutines || !SuspendFunctionTypesKt.isContinuation(fqNameSafe, releaseCoroutines ^ true)) {
                                z = false;
                            }
                        }
                        this.experimentalSuspendFunctionTypeEncountered = z;
                        return createSimpleSuspendFunctionType(kotlinType, type);
                    }
                }
                return (SimpleType) kotlinType;
            }
        }
        return null;
    }

    private final SimpleType createSimpleSuspendFunctionType(KotlinType kotlinType, KotlinType kotlinType2) {
        KotlinBuiltIns builtIns = TypeUtilsKt.getBuiltIns(kotlinType);
        Annotations annotations = kotlinType.getAnnotations();
        KotlinType receiverTypeFromFunctionType = FunctionTypesKt.getReceiverTypeFromFunctionType(kotlinType);
        Iterable<TypeProjection> dropLast = CollectionsKt___CollectionsKt.dropLast(FunctionTypesKt.getValueParameterTypesFromFunctionType(kotlinType), 1);
        Collection arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dropLast, 10));
        for (TypeProjection type : dropLast) {
            arrayList.add(type.getType());
        }
        return FunctionTypesKt.createFunctionType(builtIns, annotations, receiverTypeFromFunctionType, arrayList, null, kotlinType2, true).makeNullableAsSpecified(kotlinType.isMarkedNullable());
    }

    private final TypeConstructor typeParameterTypeConstructor(int i) {
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) this.typeParameterDescriptors.get(Integer.valueOf(i));
        if (typeParameterDescriptor != null) {
            TypeConstructor typeConstructor = typeParameterDescriptor.getTypeConstructor();
            if (typeConstructor != null) {
                return typeConstructor;
            }
        }
        TypeDeserializer typeDeserializer = this.parent;
        return typeDeserializer != null ? typeDeserializer.typeParameterTypeConstructor(i) : null;
    }

    private final ClassifierDescriptor computeClassifierDescriptor(int i) {
        i = NameResolverUtilKt.getClassId(this.c.getNameResolver(), i);
        if (i.isLocal()) {
            return this.c.getComponents().deserializeClass(i);
        }
        return FindClassInModuleKt.findClassifierAcrossModuleDependencies(this.c.getComponents().getModuleDescriptor(), i);
    }

    private final SimpleType computeLocalClassifierReplacementType(int i) {
        return NameResolverUtilKt.getClassId(this.c.getNameResolver(), i).isLocal() != 0 ? this.c.getComponents().getLocalClassifierTypeSettings().getReplacementTypeForLocalClassifiers() : 0;
    }

    private final ClassifierDescriptor computeTypeAliasDescriptor(int i) {
        i = NameResolverUtilKt.getClassId(this.c.getNameResolver(), i);
        if (i.isLocal()) {
            return 0;
        }
        return FindClassInModuleKt.findTypeAliasAcrossModuleDependencies(this.c.getComponents().getModuleDescriptor(), i);
    }

    private final TypeProjection typeArgument(TypeParameterDescriptor typeParameterDescriptor, ProtoBuf$Type$Argument protoBuf$Type$Argument) {
        if (protoBuf$Type$Argument.getProjection() == Projection.STAR) {
            if (typeParameterDescriptor == null) {
                typeParameterDescriptor = new StarProjectionForAbsentTypeParameter(this.c.getComponents().getModuleDescriptor().getBuiltIns());
            } else {
                typeParameterDescriptor = new StarProjectionImpl(typeParameterDescriptor);
            }
            return typeParameterDescriptor;
        }
        typeParameterDescriptor = ProtoEnumFlags.INSTANCE;
        Projection projection = protoBuf$Type$Argument.getProjection();
        Intrinsics.checkNotNullExpressionValue(projection, "typeArgumentProto.projection");
        typeParameterDescriptor = typeParameterDescriptor.variance(projection);
        protoBuf$Type$Argument = ProtoTypeTableUtilKt.type(protoBuf$Type$Argument, this.c.getTypeTable());
        if (protoBuf$Type$Argument != null) {
            return new TypeProjectionImpl(typeParameterDescriptor, type(protoBuf$Type$Argument));
        }
        return new TypeProjectionImpl(ErrorUtils.createErrorType("No type recorded"));
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.debugName);
        if (this.parent == null) {
            str = "";
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(". Child of ");
            stringBuilder2.append(this.parent.debugName);
            str = stringBuilder2.toString();
        }
        stringBuilder.append(str);
        return stringBuilder.toString();
    }
}
