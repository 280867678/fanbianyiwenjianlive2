package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType.Factory;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ReflectJavaWildcardType extends ReflectJavaType implements JavaWildcardType {
    @NotNull
    private final WildcardType reflectType;

    public ReflectJavaWildcardType(@NotNull WildcardType wildcardType) {
        Intrinsics.checkNotNullParameter(wildcardType, "reflectType");
        this.reflectType = wildcardType;
    }

    @NotNull
    protected WildcardType getReflectType() {
        return this.reflectType;
    }

    @Nullable
    public ReflectJavaType getBound() {
        Object[] upperBounds = getReflectType().getUpperBounds();
        Object[] lowerBounds = getReflectType().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Wildcard types with many bounds are not yet supported: ");
            stringBuilder.append(getReflectType());
            throw new UnsupportedOperationException(stringBuilder.toString());
        } else if (lowerBounds.length == 1) {
            Factory factory = ReflectJavaType.Factory;
            Intrinsics.checkNotNullExpressionValue(lowerBounds, "lowerBounds");
            Object single = ArraysKt___ArraysKt.single(lowerBounds);
            Intrinsics.checkNotNullExpressionValue(single, "lowerBounds.single()");
            return factory.create((Type) single);
        } else if (upperBounds.length != 1) {
            return null;
        } else {
            Intrinsics.checkNotNullExpressionValue(upperBounds, "upperBounds");
            Object obj = (Type) ArraysKt___ArraysKt.single(upperBounds);
            if ((Intrinsics.areEqual(obj, (Object) Object.class) ^ 1) == 0) {
                return null;
            }
            Factory factory2 = ReflectJavaType.Factory;
            Intrinsics.checkNotNullExpressionValue(obj, "ub");
            return factory2.create(obj);
        }
    }

    public boolean isExtends() {
        Object upperBounds = getReflectType().getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "reflectType.upperBounds");
        return Intrinsics.areEqual((Type) ArraysKt___ArraysKt.firstOrNull(upperBounds), (Object) Object.class) ^ 1;
    }
}
