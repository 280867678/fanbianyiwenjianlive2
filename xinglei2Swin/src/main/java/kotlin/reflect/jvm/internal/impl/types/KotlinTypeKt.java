package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class KotlinTypeKt {
    public static final boolean isNullable(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$isNullable");
        return TypeUtils.isNullableType(kotlinType);
    }

    public static final boolean isError(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "$this$isError");
        kotlinType = kotlinType.unwrap();
        if (!(kotlinType instanceof ErrorType)) {
            if (!(kotlinType instanceof FlexibleType) || (((FlexibleType) kotlinType).getDelegate() instanceof ErrorType) == null) {
                return null;
            }
        }
        return true;
    }
}
