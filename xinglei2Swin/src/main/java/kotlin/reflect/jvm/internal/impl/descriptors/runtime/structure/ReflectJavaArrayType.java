package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType.Factory;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import org.jetbrains.annotations.NotNull;

public final class ReflectJavaArrayType extends ReflectJavaType implements JavaArrayType {
    @NotNull
    private final ReflectJavaType componentType;
    @NotNull
    private final Type reflectType;

    public ReflectJavaArrayType(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "reflectType");
        this.reflectType = type;
        type = getReflectType();
        Factory factory;
        if (type instanceof GenericArrayType) {
            factory = ReflectJavaType.Factory;
            type = ((GenericArrayType) type).getGenericComponentType();
            Intrinsics.checkNotNullExpressionValue(type, "genericComponentType");
            type = factory.create(type);
        } else {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    factory = ReflectJavaType.Factory;
                    type = cls.getComponentType();
                    Intrinsics.checkNotNullExpressionValue(type, "getComponentType()");
                    type = factory.create(type);
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Not an array type (");
            stringBuilder.append(getReflectType().getClass());
            stringBuilder.append("): ");
            stringBuilder.append(getReflectType());
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.componentType = type;
    }

    @NotNull
    protected Type getReflectType() {
        return this.reflectType;
    }

    @NotNull
    public ReflectJavaType getComponentType() {
        return this.componentType;
    }
}
