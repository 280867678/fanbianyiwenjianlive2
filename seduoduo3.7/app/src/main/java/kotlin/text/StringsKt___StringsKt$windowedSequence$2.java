package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: _Strings.kt */
/* loaded from: classes.dex */
public final class StringsKt___StringsKt$windowedSequence$2 extends Lambda implements Function1<Integer, R> {
    public final /* synthetic */ CharSequence $this_windowedSequence;

    /* renamed from: b */
    public final /* synthetic */ int f40958b;

    /* renamed from: c */
    public final /* synthetic */ Function1 f40959c;

    /* JADX WARN: Type inference failed for: r4v2, types: [R, java.lang.Object] */
    /* renamed from: a */
    public final R m3659a(int i) {
        int i2 = this.f40958b + i;
        if (i2 < 0 || i2 > this.$this_windowedSequence.length()) {
            i2 = this.$this_windowedSequence.length();
        }
        return this.f40959c.mo238a(this.$this_windowedSequence.subSequence(i, i2));
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo238a(Integer num) {
        return m3659a(num.intValue());
    }
}
