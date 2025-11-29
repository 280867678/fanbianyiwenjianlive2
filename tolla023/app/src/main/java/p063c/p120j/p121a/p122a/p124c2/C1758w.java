package p063c.p120j.p121a.p122a.p124c2;

/* renamed from: c.j.a.a.c2.w */
/* loaded from: classes.dex */
public final class C1758w {

    /* renamed from: a */
    public final int f7609a;

    /* renamed from: b */
    public final float f7610b;

    public C1758w(int i, float f) {
        this.f7609a = i;
        this.f7610b = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1758w.class != obj.getClass()) {
            return false;
        }
        C1758w c1758w = (C1758w) obj;
        return this.f7609a == c1758w.f7609a && Float.compare(c1758w.f7610b, this.f7610b) == 0;
    }

    public int hashCode() {
        return ((527 + this.f7609a) * 31) + Float.floatToIntBits(this.f7610b);
    }
}
