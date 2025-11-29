package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class RawTypeImpl$render$1 extends Lambda implements Function2<String, String, Boolean> {
    public static final RawTypeImpl$render$1 INSTANCE = new RawTypeImpl$render$1();

    RawTypeImpl$render$1() {
        super(2);
    }

    public final boolean invoke(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "first");
        Intrinsics.checkNotNullParameter(str2, "second");
        if (Intrinsics.areEqual((Object) str, StringsKt__StringsKt.removePrefix(str2, (CharSequence) "out ")) == null) {
            if (Intrinsics.areEqual((Object) str2, (Object) "*") == null) {
                return null;
            }
        }
        return true;
    }
}
