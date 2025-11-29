package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringBuilderJVMKt;
import org.jetbrains.annotations.NotNull;

final class UtilsKt$debugInfo$1$1 extends Lambda implements Function1<String, StringBuilder> {
    final /* synthetic */ StringBuilder $this_buildString;

    UtilsKt$debugInfo$1$1(StringBuilder stringBuilder) {
        this.$this_buildString = stringBuilder;
        super(1);
    }

    @NotNull
    public final StringBuilder invoke(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "$this$unaryPlus");
        StringBuilder stringBuilder = this.$this_buildString;
        stringBuilder.append(str);
        Intrinsics.checkNotNullExpressionValue(stringBuilder, "append(value)");
        return StringsKt__StringBuilderJVMKt.appendln(stringBuilder);
    }
}
