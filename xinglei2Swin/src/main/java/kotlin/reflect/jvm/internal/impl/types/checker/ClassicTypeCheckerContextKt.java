package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Reflection;

public final class ClassicTypeCheckerContextKt {
    private static final String errorMessage(Object obj) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClassicTypeCheckerContext couldn't handle ");
        stringBuilder.append(Reflection.getOrCreateKotlinClass(obj.getClass()));
        stringBuilder.append(' ');
        stringBuilder.append(obj);
        return stringBuilder.toString();
    }
}
