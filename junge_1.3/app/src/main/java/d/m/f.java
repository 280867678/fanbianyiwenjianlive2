package d.m;

import d.b;
import d.j.a.c;
import d.j.b.d;
import d.j.b.e;

/* loaded from: classes.dex */
public final class f extends e implements c<CharSequence, Integer, b<? extends Integer, ? extends Integer>> {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ char[] f2943b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f2944c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(char[] cArr, boolean z) {
        super(2);
        this.f2943b = cArr;
        this.f2944c = z;
    }

    @Override // d.j.a.c
    public b<? extends Integer, ? extends Integer> a(CharSequence charSequence, Integer num) {
        CharSequence charSequence2 = charSequence;
        int intValue = num.intValue();
        d.d(charSequence2, "$receiver");
        int k = e.k(charSequence2, this.f2943b, intValue, this.f2944c);
        if (k < 0) {
            return null;
        }
        return new b<>(Integer.valueOf(k), 1);
    }
}
