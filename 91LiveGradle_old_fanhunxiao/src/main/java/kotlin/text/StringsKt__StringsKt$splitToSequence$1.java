package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.Ranges;

/* access modifiers changed from: package-private */
/* compiled from: Strings.kt */
public final class StringsKt__StringsKt$splitToSequence$1 extends Lambda implements Function1<Ranges, String> {
    final /* synthetic */ CharSequence $this_splitToSequence;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StringsKt__StringsKt$splitToSequence$1(CharSequence charSequence) {
        super(1);
        this.$this_splitToSequence = charSequence;
    }

    public final String invoke(Ranges intRange) {
        Intrinsics.checkParameterIsNotNull(intRange, "it");
        return StringsKt__StringsKt.substring(this.$this_splitToSequence, intRange);
    }
}
