package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerValueTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

public final class NewKotlinTypeCheckerImpl implements NewKotlinTypeChecker {
    @NotNull
    private final KotlinTypeRefiner kotlinTypeRefiner;
    @NotNull
    private final OverridingUtil overridingUtil;

    public NewKotlinTypeCheckerImpl(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.kotlinTypeRefiner = kotlinTypeRefiner;
        kotlinTypeRefiner = OverridingUtil.createWithTypeRefiner(getKotlinTypeRefiner());
        Intrinsics.checkNotNullExpressionValue(kotlinTypeRefiner, "OverridingUtil.createWit…efiner(kotlinTypeRefiner)");
        this.overridingUtil = kotlinTypeRefiner;
    }

    @NotNull
    public KotlinTypeRefiner getKotlinTypeRefiner() {
        return this.kotlinTypeRefiner;
    }

    @NotNull
    public OverridingUtil getOverridingUtil() {
        return this.overridingUtil;
    }

    public boolean isSubtypeOf(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2) {
        Intrinsics.checkNotNullParameter(kotlinType, "subtype");
        Intrinsics.checkNotNullParameter(kotlinType2, "supertype");
        return isSubtypeOf(new ClassicTypeCheckerContext(true, false, false, getKotlinTypeRefiner(), 6, null), kotlinType.unwrap(), kotlinType2.unwrap());
    }

    public boolean equalTypes(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2) {
        Intrinsics.checkNotNullParameter(kotlinType, "a");
        Intrinsics.checkNotNullParameter(kotlinType2, "b");
        return equalTypes(new ClassicTypeCheckerContext(false, false, false, getKotlinTypeRefiner(), 6, null), kotlinType.unwrap(), kotlinType2.unwrap());
    }

    public final boolean equalTypes(@NotNull ClassicTypeCheckerContext classicTypeCheckerContext, @NotNull UnwrappedType unwrappedType, @NotNull UnwrappedType unwrappedType2) {
        Intrinsics.checkNotNullParameter(classicTypeCheckerContext, "$this$equalTypes");
        Intrinsics.checkNotNullParameter(unwrappedType, "a");
        Intrinsics.checkNotNullParameter(unwrappedType2, "b");
        return AbstractTypeChecker.INSTANCE.equalTypes(classicTypeCheckerContext, unwrappedType, unwrappedType2);
    }

    public final boolean isSubtypeOf(@NotNull ClassicTypeCheckerContext classicTypeCheckerContext, @NotNull UnwrappedType unwrappedType, @NotNull UnwrappedType unwrappedType2) {
        Intrinsics.checkNotNullParameter(classicTypeCheckerContext, "$this$isSubtypeOf");
        Intrinsics.checkNotNullParameter(unwrappedType, "subType");
        Intrinsics.checkNotNullParameter(unwrappedType2, "superType");
        return AbstractTypeChecker.isSubtypeOf$default(AbstractTypeChecker.INSTANCE, classicTypeCheckerContext, unwrappedType, unwrappedType2, false, 8, null);
    }

    @NotNull
    public final SimpleType transformToNewType(@NotNull SimpleType simpleType) {
        SimpleType simpleType2 = simpleType;
        Intrinsics.checkNotNullParameter(simpleType2, "type");
        TypeConstructor constructor = simpleType.getConstructor();
        Object obj = 1;
        boolean z = false;
        KotlinType kotlinType = null;
        KotlinType makeNullableAsSpecified;
        if (constructor instanceof CapturedTypeConstructorImpl) {
            CapturedTypeConstructorImpl capturedTypeConstructorImpl = (CapturedTypeConstructorImpl) constructor;
            TypeProjection projection = capturedTypeConstructorImpl.getProjection();
            if (projection.getProjectionKind() != Variance.IN_VARIANCE) {
                obj = null;
            }
            if (obj == null) {
                projection = null;
            }
            if (projection != null) {
                KotlinType type = projection.getType();
                if (type != null) {
                    kotlinType = type.unwrap();
                }
            }
            KotlinType kotlinType2 = kotlinType;
            if (capturedTypeConstructorImpl.getNewTypeConstructor() == null) {
                TypeProjection projection2 = capturedTypeConstructorImpl.getProjection();
                Iterable<KotlinType> supertypes = capturedTypeConstructorImpl.getSupertypes();
                Object arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(supertypes, 10));
                for (KotlinType makeNullableAsSpecified2 : supertypes) {
                    arrayList.add(makeNullableAsSpecified2.unwrap());
                }
                capturedTypeConstructorImpl.setNewTypeConstructor(new NewCapturedTypeConstructor(projection2, arrayList, null, 4, null));
            }
            CaptureStatus captureStatus = CaptureStatus.FOR_SUBTYPING;
            NewCapturedTypeConstructor newTypeConstructor = capturedTypeConstructorImpl.getNewTypeConstructor();
            Intrinsics.checkNotNull(newTypeConstructor);
            return new NewCapturedType(captureStatus, newTypeConstructor, kotlinType2, simpleType.getAnnotations(), simpleType.isMarkedNullable(), false, 32, null);
        } else if (constructor instanceof IntegerValueTypeConstructor) {
            Iterable<KotlinType> supertypes2 = ((IntegerValueTypeConstructor) constructor).getSupertypes();
            r2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(supertypes2, 10));
            for (KotlinType makeNullableAsSpecified22 : supertypes2) {
                makeNullableAsSpecified22 = TypeUtils.makeNullableAsSpecified(makeNullableAsSpecified22, simpleType.isMarkedNullable());
                Intrinsics.checkNotNullExpressionValue(makeNullableAsSpecified22, "TypeUtils.makeNullableAs…t, type.isMarkedNullable)");
                r2.add(makeNullableAsSpecified22);
            }
            return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(simpleType.getAnnotations(), new IntersectionTypeConstructor(r2), CollectionsKt__CollectionsKt.emptyList(), false, simpleType.getMemberScope());
        } else {
            if ((constructor instanceof IntersectionTypeConstructor) && simpleType.isMarkedNullable()) {
                IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) constructor;
                Iterable<KotlinType> supertypes3 = intersectionTypeConstructor.getSupertypes();
                r2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(supertypes3, 10));
                for (KotlinType makeNullable : supertypes3) {
                    r2.add(TypeUtilsKt.makeNullable(makeNullable));
                    z = true;
                }
                if (z) {
                    KotlinType alternativeType = intersectionTypeConstructor.getAlternativeType();
                    if (alternativeType != null) {
                        kotlinType = TypeUtilsKt.makeNullable(alternativeType);
                    }
                    kotlinType = new IntersectionTypeConstructor(r2).setAlternative(kotlinType);
                }
                if (kotlinType != null) {
                    intersectionTypeConstructor = kotlinType;
                }
                simpleType2 = intersectionTypeConstructor.createType();
            }
            return simpleType2;
        }
    }

    @NotNull
    public UnwrappedType transformToNewType(@NotNull UnwrappedType unwrappedType) {
        UnwrappedType transformToNewType;
        Intrinsics.checkNotNullParameter(unwrappedType, "type");
        if (unwrappedType instanceof SimpleType) {
            transformToNewType = transformToNewType((SimpleType) unwrappedType);
        } else if (unwrappedType instanceof FlexibleType) {
            FlexibleType flexibleType = (FlexibleType) unwrappedType;
            SimpleType transformToNewType2 = transformToNewType(flexibleType.getLowerBound());
            SimpleType transformToNewType3 = transformToNewType(flexibleType.getUpperBound());
            if (transformToNewType2 == flexibleType.getLowerBound()) {
                if (transformToNewType3 == flexibleType.getUpperBound()) {
                    transformToNewType = unwrappedType;
                }
            }
            transformToNewType = KotlinTypeFactory.flexibleType(transformToNewType2, transformToNewType3);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return TypeWithEnhancementKt.inheritEnhancement(transformToNewType, unwrappedType);
    }
}
