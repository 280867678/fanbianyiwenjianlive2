package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class NotNullSimpleType extends DelegatingSimpleTypeImpl {
    public boolean isMarkedNullable() {
        return false;
    }

    public NotNullSimpleType(@NotNull SimpleType simpleType) {
        Intrinsics.checkNotNullParameter(simpleType, "delegate");
        super(simpleType);
    }

    @NotNull
    public NotNullSimpleType replaceDelegate(@NotNull SimpleType simpleType) {
        Intrinsics.checkNotNullParameter(simpleType, "delegate");
        return new NotNullSimpleType(simpleType);
    }
}
