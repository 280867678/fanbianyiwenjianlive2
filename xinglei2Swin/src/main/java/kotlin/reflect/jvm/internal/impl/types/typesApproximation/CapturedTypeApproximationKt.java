package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CapturedTypeApproximationKt {

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[Variance.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = new int[Variance.values().length];

        static {
            $EnumSwitchMapping$0[Variance.INVARIANT.ordinal()] = 1;
            $EnumSwitchMapping$0[Variance.IN_VARIANCE.ordinal()] = 2;
            $EnumSwitchMapping$0[Variance.OUT_VARIANCE.ordinal()] = 3;
            $EnumSwitchMapping$1[Variance.IN_VARIANCE.ordinal()] = 1;
            $EnumSwitchMapping$1[Variance.OUT_VARIANCE.ordinal()] = 2;
        }
    }

    private static final TypeProjection toTypeProjection(TypeArgument typeArgument) {
        boolean isConsistent = typeArgument.isConsistent();
        if (_Assertions.ENABLED) {
            if (!isConsistent) {
                DescriptorRenderer withOptions = DescriptorRenderer.Companion.withOptions(CapturedTypeApproximationKt$toTypeProjection$1$descriptorRenderer$1.INSTANCE);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Only consistent enhanced type projection can be converted to type projection, but ");
                stringBuilder.append('[');
                stringBuilder.append(withOptions.render(typeArgument.getTypeParameter()));
                stringBuilder.append(": <");
                stringBuilder.append(withOptions.renderType(typeArgument.getInProjection()));
                stringBuilder.append(", ");
                stringBuilder.append(withOptions.renderType(typeArgument.getOutProjection()));
                stringBuilder.append(">]");
                stringBuilder.append(" was found");
                throw new AssertionError(stringBuilder.toString());
            }
        }
        CapturedTypeApproximationKt$toTypeProjection$2 capturedTypeApproximationKt$toTypeProjection$2 = new CapturedTypeApproximationKt$toTypeProjection$2(typeArgument);
        if (Intrinsics.areEqual(typeArgument.getInProjection(), typeArgument.getOutProjection())) {
            return new TypeProjectionImpl(typeArgument.getInProjection());
        }
        if (KotlinBuiltIns.isNothing(typeArgument.getInProjection()) && typeArgument.getTypeParameter().getVariance() != Variance.IN_VARIANCE) {
            return new TypeProjectionImpl(capturedTypeApproximationKt$toTypeProjection$2.invoke(Variance.OUT_VARIANCE), typeArgument.getOutProjection());
        }
        if (KotlinBuiltIns.isNullableAny(typeArgument.getOutProjection())) {
            return new TypeProjectionImpl(capturedTypeApproximationKt$toTypeProjection$2.invoke(Variance.IN_VARIANCE), typeArgument.getInProjection());
        }
        return new TypeProjectionImpl(capturedTypeApproximationKt$toTypeProjection$2.invoke(Variance.OUT_VARIANCE), typeArgument.getOutProjection());
    }

    private static final TypeArgument toTypeArgument(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        int i = WhenMappings.$EnumSwitchMapping$0[TypeSubstitutor.combine(typeParameterDescriptor.getVariance(), typeProjection).ordinal()];
        String str = "type";
        KotlinType type;
        if (i == 1) {
            type = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(type, str);
            typeProjection = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(typeProjection, str);
            return new TypeArgument(typeParameterDescriptor, type, typeProjection);
        } else if (i == 2) {
            typeProjection = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(typeProjection, str);
            type = DescriptorUtilsKt.getBuiltIns(typeParameterDescriptor).getNullableAnyType();
            Intrinsics.checkNotNullExpressionValue(type, "typeParameter.builtIns.nullableAnyType");
            return new TypeArgument(typeParameterDescriptor, typeProjection, type);
        } else if (i == 3) {
            type = DescriptorUtilsKt.getBuiltIns(typeParameterDescriptor).getNothingType();
            Intrinsics.checkNotNullExpressionValue(type, "typeParameter.builtIns.nothingType");
            typeProjection = typeProjection.getType();
            Intrinsics.checkNotNullExpressionValue(typeProjection, str);
            return new TypeArgument(typeParameterDescriptor, type, typeProjection);
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Nullable
    public static final TypeProjection approximateCapturedTypesIfNecessary(@Nullable TypeProjection typeProjection, boolean z) {
        if (typeProjection == null) {
            return null;
        }
        if (typeProjection.isStarProjection()) {
            return typeProjection;
        }
        KotlinType type = typeProjection.getType();
        Intrinsics.checkNotNullExpressionValue(type, "typeProjection.type");
        if (!TypeUtils.contains(type, CapturedTypeApproximationKt$approximateCapturedTypesIfNecessary$1.INSTANCE)) {
            return typeProjection;
        }
        Variance projectionKind = typeProjection.getProjectionKind();
        Intrinsics.checkNotNullExpressionValue(projectionKind, "typeProjection.projectionKind");
        if (projectionKind == Variance.OUT_VARIANCE) {
            return new TypeProjectionImpl(projectionKind, (KotlinType) approximateCapturedTypes(type).getUpper());
        }
        if (z) {
            return new TypeProjectionImpl(projectionKind, (KotlinType) approximateCapturedTypes(type).getLower());
        }
        return substituteCapturedTypesWithProjections(typeProjection);
    }

    private static final TypeProjection substituteCapturedTypesWithProjections(TypeProjection typeProjection) {
        TypeSubstitutor create = TypeSubstitutor.create(new CapturedTypeApproximationKt$substituteCapturedTypesWithProjections$typeSubstitutor$1());
        Intrinsics.checkNotNullExpressionValue(create, "TypeSubstitutor.create(o…ojection\n        }\n    })");
        return create.substituteWithoutApproximation(typeProjection);
    }

    @NotNull
    public static final ApproximationBounds<KotlinType> approximateCapturedTypes(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "type");
        if (FlexibleTypesKt.isFlexible(kotlinType)) {
            ApproximationBounds approximateCapturedTypes = approximateCapturedTypes(FlexibleTypesKt.lowerIfFlexible(kotlinType));
            ApproximationBounds approximateCapturedTypes2 = approximateCapturedTypes(FlexibleTypesKt.upperIfFlexible(kotlinType));
            return new ApproximationBounds(TypeWithEnhancementKt.inheritEnhancement(KotlinTypeFactory.flexibleType(FlexibleTypesKt.lowerIfFlexible((KotlinType) approximateCapturedTypes.getLower()), FlexibleTypesKt.upperIfFlexible((KotlinType) approximateCapturedTypes2.getLower())), kotlinType), TypeWithEnhancementKt.inheritEnhancement(KotlinTypeFactory.flexibleType(FlexibleTypesKt.lowerIfFlexible((KotlinType) approximateCapturedTypes.getUpper()), FlexibleTypesKt.upperIfFlexible((KotlinType) approximateCapturedTypes2.getUpper())), kotlinType));
        }
        TypeConstructor constructor = kotlinType.getConstructor();
        String str = "type.builtIns.nothingType";
        if (!CapturedTypeConstructorKt.isCaptured(kotlinType)) {
            if (!kotlinType.getArguments().isEmpty()) {
                if (kotlinType.getArguments().size() == constructor.getParameters().size()) {
                    TypeArgument typeArgument;
                    Object nothingType;
                    Object<TypeArgument> arrayList = new ArrayList();
                    List arrayList2 = new ArrayList();
                    Iterable arguments = kotlinType.getArguments();
                    Iterable parameters = constructor.getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters, "typeConstructor.parameters");
                    for (Pair pair : CollectionsKt___CollectionsKt.zip(arguments, parameters)) {
                        TypeProjection typeProjection = (TypeProjection) pair.component1();
                        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) pair.component2();
                        Intrinsics.checkNotNullExpressionValue(typeParameterDescriptor, "typeParameter");
                        TypeArgument toTypeArgument = toTypeArgument(typeProjection, typeParameterDescriptor);
                        if (typeProjection.isStarProjection()) {
                            arrayList.add(toTypeArgument);
                            arrayList2.add(toTypeArgument);
                        } else {
                            ApproximationBounds approximateProjection = approximateProjection(toTypeArgument);
                            typeArgument = (TypeArgument) approximateProjection.component1();
                            toTypeArgument = (TypeArgument) approximateProjection.component2();
                            arrayList.add(typeArgument);
                            arrayList2.add(toTypeArgument);
                        }
                    }
                    Object obj = null;
                    if (!arrayList.isEmpty()) {
                        for (TypeArgument typeArgument2 : arrayList) {
                            if ((typeArgument2.isConsistent() ^ 1) != 0) {
                                obj = 1;
                                break;
                            }
                        }
                    }
                    if (obj != null) {
                        nothingType = TypeUtilsKt.getBuiltIns(kotlinType).getNothingType();
                        Intrinsics.checkNotNullExpressionValue(nothingType, str);
                    } else {
                        nothingType = replaceTypeArguments(kotlinType, arrayList);
                    }
                    return new ApproximationBounds(nothingType, replaceTypeArguments(kotlinType, arrayList2));
                }
            }
            return new ApproximationBounds(kotlinType, kotlinType);
        } else if (constructor != null) {
            ApproximationBounds<KotlinType> approximationBounds;
            TypeProjection projection = ((CapturedTypeConstructor) constructor).getProjection();
            CapturedTypeApproximationKt$approximateCapturedTypes$1 capturedTypeApproximationKt$approximateCapturedTypes$1 = new CapturedTypeApproximationKt$approximateCapturedTypes$1(kotlinType);
            KotlinType type = projection.getType();
            Intrinsics.checkNotNullExpressionValue(type, "typeProjection.type");
            type = capturedTypeApproximationKt$approximateCapturedTypes$1.invoke(type);
            int i = WhenMappings.$EnumSwitchMapping$1[projection.getProjectionKind().ordinal()];
            if (i == 1) {
                kotlinType = TypeUtilsKt.getBuiltIns(kotlinType).getNullableAnyType();
                Intrinsics.checkNotNullExpressionValue(kotlinType, "type.builtIns.nullableAnyType");
                approximationBounds = new ApproximationBounds(type, kotlinType);
            } else if (i == 2) {
                kotlinType = TypeUtilsKt.getBuiltIns(kotlinType).getNothingType();
                Intrinsics.checkNotNullExpressionValue(kotlinType, str);
                approximationBounds = new ApproximationBounds(capturedTypeApproximationKt$approximateCapturedTypes$1.invoke(kotlinType), type);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Only nontrivial projections should have been captured, not: ");
                stringBuilder.append(projection);
                throw new AssertionError(stringBuilder.toString());
            }
            return approximationBounds;
        } else {
            throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
        }
    }

    private static final KotlinType replaceTypeArguments(KotlinType kotlinType, List<TypeArgument> list) {
        Object obj = kotlinType.getArguments().size() == list.size() ? 1 : null;
        if (_Assertions.ENABLED) {
            if (obj == null) {
                kotlinType = new StringBuilder();
                kotlinType.append("Incorrect type arguments ");
                kotlinType.append(list);
                throw new AssertionError(kotlinType.toString());
            }
        }
        List arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (TypeArgument toTypeProjection : list) {
            arrayList.add(toTypeProjection(toTypeProjection));
        }
        return TypeSubstitutionKt.replace$default(kotlinType, arrayList, null, 2, null);
    }

    private static final ApproximationBounds<TypeArgument> approximateProjection(TypeArgument typeArgument) {
        ApproximationBounds approximateCapturedTypes = approximateCapturedTypes(typeArgument.getInProjection());
        KotlinType kotlinType = (KotlinType) approximateCapturedTypes.component1();
        KotlinType kotlinType2 = (KotlinType) approximateCapturedTypes.component2();
        ApproximationBounds approximateCapturedTypes2 = approximateCapturedTypes(typeArgument.getOutProjection());
        return new ApproximationBounds(new TypeArgument(typeArgument.getTypeParameter(), kotlinType2, (KotlinType) approximateCapturedTypes2.component1()), new TypeArgument(typeArgument.getTypeParameter(), kotlinType, (KotlinType) approximateCapturedTypes2.component2()));
    }
}
