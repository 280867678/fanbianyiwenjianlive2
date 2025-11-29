package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SpecialTypesKt {
    @Nullable
    public static final AbbreviatedType getAbbreviatedType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$getAbbreviatedType");
        kotlinType = kotlinType.unwrap();
        if (!(kotlinType instanceof AbbreviatedType)) {
            kotlinType = null;
        }
        return (AbbreviatedType) kotlinType;
    }

    @Nullable
    public static final SimpleType getAbbreviation(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$getAbbreviation");
        kotlinType = getAbbreviatedType(kotlinType);
        return kotlinType != null ? kotlinType.getAbbreviation() : null;
    }

    @NotNull
    public static final SimpleType withAbbreviation(@NotNull SimpleType simpleType, @NotNull SimpleType simpleType2) {
        Intrinsics.checkNotNullParameter(simpleType, "$this$withAbbreviation");
        Intrinsics.checkNotNullParameter(simpleType2, "abbreviatedType");
        if (KotlinTypeKt.isError(simpleType)) {
            return simpleType;
        }
        return new AbbreviatedType(simpleType, simpleType2);
    }

    public static final boolean isDefinitelyNotNullType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$isDefinitelyNotNullType");
        return kotlinType.unwrap() instanceof DefinitelyNotNullType;
    }

    @NotNull
    public static final SimpleType makeSimpleTypeDefinitelyNotNullOrNotNull(@NotNull SimpleType simpleType) {
        Intrinsics.checkNotNullParameter(simpleType, "$this$makeSimpleTypeDefinitelyNotNullOrNotNull");
        SimpleType makeDefinitelyNotNull$descriptors = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$descriptors(simpleType);
        if (makeDefinitelyNotNull$descriptors == null) {
            makeDefinitelyNotNull$descriptors = makeIntersectionTypeDefinitelyNotNullOrNotNull(simpleType);
        }
        return makeDefinitelyNotNull$descriptors != null ? makeDefinitelyNotNull$descriptors : simpleType.makeNullableAsSpecified(false);
    }

    @NotNull
    public static final NewCapturedType withNotNullProjection(@NotNull NewCapturedType newCapturedType) {
        Intrinsics.checkNotNullParameter(newCapturedType, "$this$withNotNullProjection");
        return new NewCapturedType(newCapturedType.getCaptureStatus(), newCapturedType.getConstructor(), newCapturedType.getLowerType(), newCapturedType.getAnnotations(), newCapturedType.isMarkedNullable(), true);
    }

    @NotNull
    public static final UnwrappedType makeDefinitelyNotNullOrNotNull(@NotNull UnwrappedType unwrappedType) {
        Intrinsics.checkNotNullParameter(unwrappedType, "$this$makeDefinitelyNotNullOrNotNull");
        UnwrappedType makeDefinitelyNotNull$descriptors = DefinitelyNotNullType.Companion.makeDefinitelyNotNull$descriptors(unwrappedType);
        if (makeDefinitelyNotNull$descriptors == null) {
            makeDefinitelyNotNull$descriptors = makeIntersectionTypeDefinitelyNotNullOrNotNull(unwrappedType);
        }
        return makeDefinitelyNotNull$descriptors != null ? makeDefinitelyNotNull$descriptors : unwrappedType.makeNullableAsSpecified(false);
    }

    private static final SimpleType makeIntersectionTypeDefinitelyNotNullOrNotNull(KotlinType kotlinType) {
        kotlinType = kotlinType.getConstructor();
        if (!(kotlinType instanceof IntersectionTypeConstructor)) {
            kotlinType = null;
        }
        IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor) kotlinType;
        if (intersectionTypeConstructor != null) {
            kotlinType = makeDefinitelyNotNullOrNotNull(intersectionTypeConstructor);
            if (kotlinType != null) {
                return kotlinType.createType();
            }
        }
        return null;
    }

    private static final IntersectionTypeConstructor makeDefinitelyNotNullOrNotNull(IntersectionTypeConstructor intersectionTypeConstructor) {
        Iterable<Object> supertypes = intersectionTypeConstructor.getSupertypes();
        Collection arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(supertypes, 10));
        Object obj = null;
        for (Object obj2 : supertypes) {
            Object obj22;
            if (TypeUtils.isNullableType(obj22)) {
                obj = 1;
                obj22 = makeDefinitelyNotNullOrNotNull(obj22.unwrap());
            }
            arrayList.add(obj22);
        }
        KotlinType kotlinType = null;
        if (obj == null) {
            return null;
        }
        intersectionTypeConstructor = intersectionTypeConstructor.getAlternativeType();
        if (intersectionTypeConstructor != null) {
            if (TypeUtils.isNullableType(intersectionTypeConstructor)) {
                intersectionTypeConstructor = makeDefinitelyNotNullOrNotNull(intersectionTypeConstructor.unwrap());
            }
            kotlinType = intersectionTypeConstructor;
        }
        return new IntersectionTypeConstructor(arrayList).setAlternative(kotlinType);
    }
}
