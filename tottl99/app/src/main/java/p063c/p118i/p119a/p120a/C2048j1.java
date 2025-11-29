package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.j1 */
/* loaded from: classes.dex */
public final class C2048j1 {

    /* renamed from: a */
    public static final C2048j1 f9030a = new C2048j1(1.0f);

    /* renamed from: b */
    public final float f9031b;

    /* renamed from: c */
    public final float f9032c;

    /* renamed from: d */
    private final int f9033d;

    public C2048j1(float f) {
        this(f, 1.0f);
    }

    public C2048j1(float f, float f2) {
        boolean z = true;
        C2427f.m11762a(f > 0.0f);
        C2427f.m11762a(f2 <= 0.0f ? false : z);
        this.f9031b = f;
        this.f9032c = f2;
        this.f9033d = Math.round(f * 1000.0f);
    }

    /* renamed from: a */
    public long mo7858a(long j) {
        return j * this.f9033d;
    }

    /* renamed from: b */
    public C2048j1 mo7859b(float f) {
        return new C2048j1(f, this.f9032c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2048j1.class != obj.getClass()) {
            return false;
        }
        C2048j1 c2048j1 = (C2048j1) obj;
        return this.f9031b == c2048j1.f9031b && this.f9032c == c2048j1.f9032c;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f9031b)) * 31) + Float.floatToRawIntBits(this.f9032c);
    }

    public String toString() {
        return C2458p0.m11898C("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f9031b), Float.valueOf(this.f9032c));
    }
}
