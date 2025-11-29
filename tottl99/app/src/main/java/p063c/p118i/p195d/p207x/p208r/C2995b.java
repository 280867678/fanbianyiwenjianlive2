package p063c.p118i.p195d.p207x.p208r;

/* renamed from: c.i.d.x.r.b */
/* loaded from: classes.dex */
public class C2995b {

    /* renamed from: a */
    private final int f12657a;

    /* renamed from: b */
    private final int f12658b;

    public C2995b(int i, int i2) {
        this.f12657a = i;
        this.f12658b = i2;
    }

    /* renamed from: a */
    public final int mo10295a() {
        return this.f12658b;
    }

    /* renamed from: b */
    public final int mo10296b() {
        return this.f12657a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2995b)) {
            return false;
        }
        C2995b c2995b = (C2995b) obj;
        return this.f12657a == c2995b.f12657a && this.f12658b == c2995b.f12658b;
    }

    public final int hashCode() {
        return this.f12657a ^ this.f12658b;
    }

    public final String toString() {
        return this.f12657a + "(" + this.f12658b + ')';
    }
}
