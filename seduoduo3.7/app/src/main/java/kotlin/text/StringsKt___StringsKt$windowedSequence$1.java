package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Strings.kt */
/* loaded from: classes.dex */
public final class StringsKt___StringsKt$windowedSequence$1 extends Lambda implements Function1<CharSequence, String> {

    /* renamed from: b */
    public static final StringsKt___StringsKt$windowedSequence$1 f40957b = new StringsKt___StringsKt$windowedSequence$1();

    public StringsKt___StringsKt$windowedSequence$1() {
        super(1);
    }

    @NotNull
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public final String mo238a(@NotNull CharSequence it) {
        Intrinsics.m3923c(it, "it");
        return it.toString();
    }
}
