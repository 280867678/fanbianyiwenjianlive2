package p063c.p118i.p195d.p207x.p208r;

/* renamed from: c.i.d.x.r.b */
/* loaded from: classes.dex */
public class C3013b {

    /* renamed from: a */
    private final int f12663a;

    /* renamed from: b */
    private final int f12664b;

    public C3013b(int i, int i2) {
        this.f12663a = i;
        this.f12664b = i2;
    }

    /* renamed from: a */
    public final int m15459a() {
        return this.f12664b;
    }

    /* renamed from: b */
    public final int m15458b() {
        return this.f12663a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3013b)) {
            return false;
        }
        C3013b c3013b = (C3013b) obj;
        return this.f12663a == c3013b.f12663a && this.f12664b == c3013b.f12664b;
    }

    public final int hashCode() {
        return this.f12663a ^ this.f12664b;
    }

    public final String toString() {
        return this.f12663a + "(" + this.f12664b + ')';
    }
}
