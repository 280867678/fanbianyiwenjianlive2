package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ReflectJavaType implements JavaType {
    public static final Factory Factory = new Factory();

    public static final class Factory {
        private Factory() {
        }

        @NotNull
        public final ReflectJavaType create(@NotNull Type type) {
            Intrinsics.checkNotNullParameter(type, "type");
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new ReflectJavaPrimitiveType(cls);
                }
            }
            if (!(type instanceof GenericArrayType)) {
                if (!z || !((Class) type).isArray()) {
                    if (type instanceof WildcardType) {
                        return new ReflectJavaWildcardType((WildcardType) type);
                    }
                    return new ReflectJavaClassifierType(type);
                }
            }
            return new ReflectJavaArrayType(type);
        }
    }

    @NotNull
    protected abstract Type getReflectType();

    public boolean equals(@Nullable Object obj) {
        return (!(obj instanceof ReflectJavaType) || Intrinsics.areEqual(getReflectType(), ((ReflectJavaType) obj).getReflectType()) == null) ? null : true;
    }

    public int hashCode() {
        return getReflectType().hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getClass().getName());
        stringBuilder.append(": ");
        stringBuilder.append(getReflectType());
        return stringBuilder.toString();
    }
}
