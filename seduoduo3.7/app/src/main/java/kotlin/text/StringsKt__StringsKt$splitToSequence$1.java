package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: Strings.kt */
/* loaded from: classes.dex */
public final class StringsKt__StringsKt$splitToSequence$1 extends Lambda implements Function1<IntRange, String> {
    public final /* synthetic */ CharSequence $this_splitToSequence;

    @NotNull
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final String mo238a(@NotNull IntRange it) {
        Intrinsics.m3923c(it, "it");
        return StringsKt__StringsKt.m3691a(this.$this_splitToSequence, it);
    }
}
