package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.j1 */
/* loaded from: classes.dex */
public final class C2066j1 {

    /* renamed from: a */
    public static final C2066j1 f9036a = new C2066j1(1.0f);

    /* renamed from: b */
    public final float f9037b;

    /* renamed from: c */
    public final float f9038c;

    /* renamed from: d */
    private final int f9039d;

    public C2066j1(float f) {
        this(f, 1.0f);
    }

    public C2066j1(float f, float f2) {
        boolean z = true;
        C2445f.m17564a(f > 0.0f);
        C2445f.m17564a(f2 <= 0.0f ? false : z);
        this.f9037b = f;
        this.f9038c = f2;
        this.f9039d = Math.round(f * 1000.0f);
    }

    /* renamed from: a */
    public long m18880a(long j) {
        return j * this.f9039d;
    }

    /* renamed from: b */
    public C2066j1 m18879b(float f) {
        return new C2066j1(f, this.f9038c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2066j1.class != obj.getClass()) {
            return false;
        }
        C2066j1 c2066j1 = (C2066j1) obj;
        return this.f9037b == c2066j1.f9037b && this.f9038c == c2066j1.f9038c;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f9037b)) * 31) + Float.floatToRawIntBits(this.f9038c);
    }

    public String toString() {
        return C2476p0.m17451C("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f9037b), Float.valueOf(this.f9038c));
    }
}
