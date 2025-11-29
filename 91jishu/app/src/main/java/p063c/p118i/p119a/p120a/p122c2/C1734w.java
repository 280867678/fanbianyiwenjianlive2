package p063c.p118i.p119a.p120a.p122c2;

/* renamed from: c.i.a.a.c2.w */
/* loaded from: classes.dex */
public final class C1734w {

    /* renamed from: a */
    public final int f7581a;

    /* renamed from: b */
    public final float f7582b;

    public C1734w(int i, float f) {
        this.f7581a = i;
        this.f7582b = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1734w.class != obj.getClass()) {
            return false;
        }
        C1734w c1734w = (C1734w) obj;
        return this.f7581a == c1734w.f7581a && Float.compare(c1734w.f7582b, this.f7582b) == 0;
    }

    public int hashCode() {
        return ((527 + this.f7581a) * 31) + Float.floatToIntBits(this.f7582b);
    }
}
