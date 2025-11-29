package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public final class RenderingUtilsKt {
    @NotNull
    public static final String render(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "$this$render");
        String str = "asString()";
        if (shouldBeEscaped(name)) {
            StringBuilder stringBuilder = new StringBuilder();
            name = name.asString();
            Intrinsics.checkNotNullExpressionValue(name, str);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(String.valueOf('`'));
            stringBuilder2.append(name);
            stringBuilder.append(stringBuilder2.toString());
            stringBuilder.append('`');
            return stringBuilder.toString();
        }
        name = name.asString();
        Intrinsics.checkNotNullExpressionValue(name, str);
        return name;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final boolean shouldBeEscaped(kotlin.reflect.jvm.internal.impl.name.Name r5) {
        /*
        r0 = r5.isSpecial();
        r1 = 0;
        if (r0 == 0) goto L_0x0008;
    L_0x0007:
        return r1;
    L_0x0008:
        r5 = r5.asString();
        r0 = "asString()";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0);
        r0 = kotlin.reflect.jvm.internal.impl.renderer.KeywordStringsGenerated.KEYWORDS;
        r0 = r0.contains(r5);
        r2 = 1;
        if (r0 != 0) goto L_0x003c;
    L_0x001a:
        r0 = 0;
    L_0x001b:
        r3 = r5.length();
        if (r0 >= r3) goto L_0x0039;
    L_0x0021:
        r3 = r5.charAt(r0);
        r4 = java.lang.Character.isLetterOrDigit(r3);
        if (r4 != 0) goto L_0x0031;
    L_0x002b:
        r4 = 95;
        if (r3 == r4) goto L_0x0031;
    L_0x002f:
        r3 = 1;
        goto L_0x0032;
    L_0x0031:
        r3 = 0;
    L_0x0032:
        if (r3 == 0) goto L_0x0036;
    L_0x0034:
        r5 = 1;
        goto L_0x003a;
    L_0x0036:
        r0 = r0 + 1;
        goto L_0x001b;
    L_0x0039:
        r5 = 0;
    L_0x003a:
        if (r5 == 0) goto L_0x003d;
    L_0x003c:
        r1 = 1;
    L_0x003d:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.renderer.RenderingUtilsKt.shouldBeEscaped(kotlin.reflect.jvm.internal.impl.name.Name):boolean");
    }

    @NotNull
    public static final String render(@NotNull FqNameUnsafe fqNameUnsafe) {
        Intrinsics.checkNotNullParameter(fqNameUnsafe, "$this$render");
        fqNameUnsafe = fqNameUnsafe.pathSegments();
        Intrinsics.checkNotNullExpressionValue(fqNameUnsafe, "pathSegments()");
        return renderFqName(fqNameUnsafe);
    }

    @NotNull
    public static final String renderFqName(@NotNull List<Name> list) {
        Intrinsics.checkNotNullParameter(list, "pathSegments");
        StringBuilder stringBuilder = new StringBuilder();
        for (Name name : list) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(".");
            }
            stringBuilder.append(render(name));
        }
        list = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(list, "StringBuilder().apply(builderAction).toString()");
        return list;
    }
}
