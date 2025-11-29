package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
public final class KotlinTypeKt {
    public static final boolean isNullable(@NotNull KotlinType isNullable) {
        Intrinsics.checkNotNullParameter(isNullable, "$this$isNullable");
        return TypeUtils.isNullableType(isNullable);
    }

    public static final boolean isError(@NotNull KotlinType isError) {
        Intrinsics.checkNotNullParameter(isError, "$this$isError");
        UnwrappedType unwrap = isError.unwrap();
        return (unwrap instanceof ErrorType) || ((unwrap instanceof FlexibleType) && (((FlexibleType) unwrap).getDelegate() instanceof ErrorType));
    }
}
