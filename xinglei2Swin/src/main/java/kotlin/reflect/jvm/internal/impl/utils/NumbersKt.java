package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class NumbersKt {
    @NotNull
    public static final NumberWithRadix extractRadix(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        String str2 = "(this as java.lang.String).substring(startIndex)";
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "0x", false, 2, null)) {
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "0X", false, 2, null)) {
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "0b", false, 2, null)) {
                    if (!StringsKt__StringsJVMKt.startsWith$default(str, "0B", false, 2, null)) {
                        return new NumberWithRadix(str, 10);
                    }
                }
                str = str.substring(2);
                Intrinsics.checkNotNullExpressionValue(str, str2);
                return new NumberWithRadix(str, 2);
            }
        }
        str = str.substring(2);
        Intrinsics.checkNotNullExpressionValue(str, str2);
        return new NumberWithRadix(str, 16);
    }
}
