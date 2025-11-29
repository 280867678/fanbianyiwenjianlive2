package kotlin.reflect.jvm.internal.impl.types;

import kotlin._Assertions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.NullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DefinitelyNotNullType$Companion {
    private DefinitelyNotNullType$Companion() {
    }

    @Nullable
    public final DefinitelyNotNullType makeDefinitelyNotNull$descriptors(@NotNull UnwrappedType unwrappedType) {
        Intrinsics.checkNotNullParameter(unwrappedType, "type");
        if (unwrappedType instanceof DefinitelyNotNullType) {
            return (DefinitelyNotNullType) unwrappedType;
        }
        if (!makesSenseToBeDefinitelyNotNull(unwrappedType)) {
            return null;
        }
        if (unwrappedType instanceof FlexibleType) {
            FlexibleType flexibleType = (FlexibleType) unwrappedType;
            boolean areEqual = Intrinsics.areEqual(flexibleType.getLowerBound().getConstructor(), flexibleType.getUpperBound().getConstructor());
            if (_Assertions.ENABLED) {
                if (!areEqual) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("DefinitelyNotNullType for flexible type (");
                    stringBuilder.append(unwrappedType);
                    stringBuilder.append(") can be created only from type variable with the same constructor for bounds");
                    throw new AssertionError(stringBuilder.toString());
                }
            }
        }
        return new DefinitelyNotNullType(FlexibleTypesKt.lowerIfFlexible(unwrappedType), null);
    }

    private final boolean makesSenseToBeDefinitelyNotNull(UnwrappedType unwrappedType) {
        return (TypeUtilsKt.canHaveUndefinedNullability(unwrappedType) && NullabilityChecker.INSTANCE.isSubtypeOfAny(unwrappedType) == null) ? true : null;
    }
}
