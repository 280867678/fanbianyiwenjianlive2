package p063c.p118i.p195d.p207x.p208r;

import p063c.p118i.p195d.C2947q;

/* renamed from: c.i.d.x.r.c */
/* loaded from: classes.dex */
public final class C3014c {

    /* renamed from: a */
    private final int f12665a;

    /* renamed from: b */
    private final int[] f12666b;

    /* renamed from: c */
    private final C2947q[] f12667c;

    public C3014c(int i, int[] iArr, int i2, int i3, int i4) {
        this.f12665a = i;
        this.f12666b = iArr;
        float f = i4;
        this.f12667c = new C2947q[]{new C2947q(i2, f), new C2947q(i3, f)};
    }

    /* renamed from: a */
    public C2947q[] m15457a() {
        return this.f12667c;
    }

    /* renamed from: b */
    public int[] m15456b() {
        return this.f12666b;
    }

    /* renamed from: c */
    public int m15455c() {
        return this.f12665a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3014c) && this.f12665a == ((C3014c) obj).f12665a;
    }

    public int hashCode() {
        return this.f12665a;
    }
}
