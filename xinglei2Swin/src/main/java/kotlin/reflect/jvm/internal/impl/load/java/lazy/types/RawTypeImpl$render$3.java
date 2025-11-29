package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;

final class RawTypeImpl$render$3 extends Lambda implements Function2<String, String, String> {
    public static final RawTypeImpl$render$3 INSTANCE = new RawTypeImpl$render$3();

    RawTypeImpl$render$3() {
        super(2);
    }

    @NotNull
    public final String invoke(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "$this$replaceArgs");
        Intrinsics.checkNotNullParameter(str2, "newArgs");
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (char) Typography.less, false, 2, null)) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(StringsKt__StringsKt.substringBefore$default(str, (char) Typography.less, null, 2, null));
        stringBuilder.append(Typography.less);
        stringBuilder.append(str2);
        stringBuilder.append(Typography.greater);
        stringBuilder.append(StringsKt__StringsKt.substringAfterLast$default(str, (char) Typography.greater, null, 2, null));
        return stringBuilder.toString();
    }
}
