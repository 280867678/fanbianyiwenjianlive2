package p063c.p118i.p119a.p120a.p125f2;

/* renamed from: c.i.a.a.f2.a */
/* loaded from: classes.dex */
public final class C1760a {

    /* renamed from: a */
    public static final C1760a f7764a = new C1760a(0, 0, 0);

    /* renamed from: b */
    public final int f7765b;

    /* renamed from: c */
    public final int f7766c;

    /* renamed from: d */
    public final int f7767d;

    public C1760a(int i, int i2, int i3) {
        this.f7765b = i;
        this.f7766c = i2;
        this.f7767d = i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1760a)) {
            return false;
        }
        C1760a c1760a = (C1760a) obj;
        return this.f7765b == c1760a.f7765b && this.f7766c == c1760a.f7766c && this.f7767d == c1760a.f7767d;
    }

    public int hashCode() {
        return ((((527 + this.f7765b) * 31) + this.f7766c) * 31) + this.f7767d;
    }
}
