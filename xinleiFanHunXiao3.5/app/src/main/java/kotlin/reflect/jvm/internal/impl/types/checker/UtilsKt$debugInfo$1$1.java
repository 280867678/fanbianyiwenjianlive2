package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringBuilderJVMKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes12.dex */
final class UtilsKt$debugInfo$1$1 extends Lambda implements Function1<String, StringBuilder> {
    final /* synthetic */ StringBuilder $this_buildString;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$debugInfo$1$1(StringBuilder sb) {
        super(1);
        this.$this_buildString = sb;
    }

    @NotNull
    public final StringBuilder invoke(@NotNull String unaryPlus) {
        StringBuilder appendln;
        Intrinsics.checkNotNullParameter(unaryPlus, "$this$unaryPlus");
        StringBuilder sb = this.$this_buildString;
        sb.append(unaryPlus);
        Intrinsics.checkNotNullExpressionValue(sb, "append(value)");
        appendln = StringsKt__StringBuilderJVMKt.appendln(sb);
        return appendln;
    }
}
