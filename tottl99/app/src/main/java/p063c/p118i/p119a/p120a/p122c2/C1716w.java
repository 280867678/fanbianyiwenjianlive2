package p063c.p118i.p119a.p120a.p122c2;

/* renamed from: c.i.a.a.c2.w */
/* loaded from: classes.dex */
public final class C1716w {

    /* renamed from: a */
    public final int f7575a;

    /* renamed from: b */
    public final float f7576b;

    public C1716w(int i, float f) {
        this.f7575a = i;
        this.f7576b = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1716w.class != obj.getClass()) {
            return false;
        }
        C1716w c1716w = (C1716w) obj;
        return this.f7575a == c1716w.f7575a && Float.compare(c1716w.f7576b, this.f7576b) == 0;
    }

    public int hashCode() {
        return ((527 + this.f7575a) * 31) + Float.floatToIntBits(this.f7576b);
    }
}
