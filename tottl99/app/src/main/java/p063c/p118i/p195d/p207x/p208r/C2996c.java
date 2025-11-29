package p063c.p118i.p195d.p207x.p208r;

import p063c.p118i.p195d.C2929q;

/* renamed from: c.i.d.x.r.c */
/* loaded from: classes.dex */
public final class C2996c {

    /* renamed from: a */
    private final int f12659a;

    /* renamed from: b */
    private final int[] f12660b;

    /* renamed from: c */
    private final C2929q[] f12661c;

    public C2996c(int i, int[] iArr, int i2, int i3, int i4) {
        this.f12659a = i;
        this.f12660b = iArr;
        float f = i4;
        this.f12661c = new C2929q[]{new C2929q(i2, f), new C2929q(i3, f)};
    }

    /* renamed from: a */
    public C2929q[] mo10300a() {
        return this.f12661c;
    }

    /* renamed from: b */
    public int[] mo10301b() {
        return this.f12660b;
    }

    /* renamed from: c */
    public int mo10302c() {
        return this.f12659a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2996c) && this.f12659a == ((C2996c) obj).f12659a;
    }

    public int hashCode() {
        return this.f12659a;
    }
}
