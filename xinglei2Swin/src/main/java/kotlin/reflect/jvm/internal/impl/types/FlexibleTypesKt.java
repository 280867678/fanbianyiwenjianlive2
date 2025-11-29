package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class FlexibleTypesKt {
    public static final boolean isFlexible(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$isFlexible");
        return kotlinType.unwrap() instanceof FlexibleType;
    }

    @NotNull
    public static final FlexibleType asFlexibleType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$asFlexibleType");
        kotlinType = kotlinType.unwrap();
        if (kotlinType != null) {
            return (FlexibleType) kotlinType;
        }
        throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
    }

    @NotNull
    public static final SimpleType lowerIfFlexible(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$lowerIfFlexible");
        kotlinType = kotlinType.unwrap();
        if (kotlinType instanceof FlexibleType) {
            return ((FlexibleType) kotlinType).getLowerBound();
        }
        if (kotlinType instanceof SimpleType) {
            return (SimpleType) kotlinType;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final SimpleType upperIfFlexible(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$upperIfFlexible");
        kotlinType = kotlinType.unwrap();
        if (kotlinType instanceof FlexibleType) {
            return ((FlexibleType) kotlinType).getUpperBound();
        }
        if (kotlinType instanceof SimpleType) {
            return (SimpleType) kotlinType;
        }
        throw new NoWhenBranchMatchedException();
    }
}
