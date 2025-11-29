package kotlin.text;

import kotlin.Tuples;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Strings.kt */
/* loaded from: classes.dex */
public final class StringsKt__StringsKt$rangesDelimitedBy$2 extends Lambda implements Function2<CharSequence, Integer, Tuples<? extends Integer, ? extends Integer>> {

    /* renamed from: b */
    public final /* synthetic */ char[] f40951b;

    /* renamed from: c */
    public final /* synthetic */ boolean f40952c;

    @Nullable
    /* renamed from: a */
    public final Tuples<Integer, Integer> m3667a(@NotNull CharSequence receiver, int i) {
        Intrinsics.m3923c(receiver, "$receiver");
        int a = StringsKt__StringsKt.m3690a(receiver, this.f40951b, i, this.f40952c);
        if (a < 0) {
            return null;
        }
        return TuplesKt.m4405a(Integer.valueOf(a), 1);
    }

    @Override // kotlin.jvm.functions.Function2
    /* renamed from: b */
    public /* bridge */ /* synthetic */ Tuples<? extends Integer, ? extends Integer> mo3665b(CharSequence charSequence, Integer num) {
        return m3667a(charSequence, num.intValue());
    }
}
