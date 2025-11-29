package p063c.p120j.p121a.p122a;

import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.j1 */
/* loaded from: classes.dex */
public final class C2090j1 {

    /* renamed from: a */
    public static final C2090j1 f9064a = new C2090j1(1.0f);

    /* renamed from: b */
    public final float f9065b;

    /* renamed from: c */
    public final float f9066c;

    /* renamed from: d */
    private final int f9067d;

    public C2090j1(float f) {
        this(f, 1.0f);
    }

    public C2090j1(float f, float f2) {
        boolean z = true;
        C2469f.m18571a(f > 0.0f);
        C2469f.m18571a(f2 <= 0.0f ? false : z);
        this.f9065b = f;
        this.f9066c = f2;
        this.f9067d = Math.round(f * 1000.0f);
    }

    /* renamed from: a */
    public long m19887a(long j) {
        return j * this.f9067d;
    }

    /* renamed from: b */
    public C2090j1 m19886b(float f) {
        return new C2090j1(f, this.f9066c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2090j1.class != obj.getClass()) {
            return false;
        }
        C2090j1 c2090j1 = (C2090j1) obj;
        return this.f9065b == c2090j1.f9065b && this.f9066c == c2090j1.f9066c;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f9065b)) * 31) + Float.floatToRawIntBits(this.f9066c);
    }

    public String toString() {
        return C2500p0.m18458C("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f9065b), Float.valueOf(this.f9066c));
    }
}
