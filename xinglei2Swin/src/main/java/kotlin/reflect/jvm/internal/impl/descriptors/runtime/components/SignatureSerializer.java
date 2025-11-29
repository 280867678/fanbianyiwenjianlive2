package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import com.alipay.sdk.packet.e;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import org.jetbrains.annotations.NotNull;

final class SignatureSerializer {
    public static final SignatureSerializer INSTANCE = new SignatureSerializer();

    private SignatureSerializer() {
    }

    @NotNull
    public final String methodDesc(@NotNull Method method) {
        Intrinsics.checkNotNullParameter(method, e.q);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        for (Class desc : method.getParameterTypes()) {
            stringBuilder.append(ReflectClassUtilKt.getDesc(desc));
        }
        stringBuilder.append(")");
        stringBuilder.append(ReflectClassUtilKt.getDesc(method.getReturnType()));
        method = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(method, "sb.toString()");
        return method;
    }

    @NotNull
    public final String constructorDesc(@NotNull Constructor<?> constructor) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("(");
        for (Class desc : constructor.getParameterTypes()) {
            stringBuilder.append(ReflectClassUtilKt.getDesc(desc));
        }
        stringBuilder.append(")V");
        constructor = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(constructor, "sb.toString()");
        return constructor;
    }

    @NotNull
    public final String fieldDesc(@NotNull Field field) {
        Intrinsics.checkNotNullParameter(field, "field");
        return ReflectClassUtilKt.getDesc(field.getType());
    }
}
