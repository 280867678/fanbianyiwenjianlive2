package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.v1 */
/* loaded from: classes.dex */
public final class C2524v1 {

    /* renamed from: a */
    public static final C2524v1 f10713a;

    /* renamed from: b */
    public static final C2524v1 f10714b = new C2524v1(Long.MAX_VALUE, Long.MAX_VALUE);

    /* renamed from: c */
    public static final C2524v1 f10715c = new C2524v1(Long.MAX_VALUE, 0);

    /* renamed from: d */
    public static final C2524v1 f10716d = new C2524v1(0, Long.MAX_VALUE);

    /* renamed from: e */
    public static final C2524v1 f10717e;

    /* renamed from: f */
    public final long f10718f;

    /* renamed from: g */
    public final long f10719g;

    static {
        C2524v1 c2524v1 = new C2524v1(0L, 0L);
        f10713a = c2524v1;
        f10717e = c2524v1;
    }

    public C2524v1(long j, long j2) {
        boolean z = true;
        C2445f.m17564a(j >= 0);
        C2445f.m17564a(j2 < 0 ? false : z);
        this.f10718f = j;
        this.f10719g = j2;
    }

    /* renamed from: a */
    public long m16980a(long j, long j2, long j3) {
        long j4 = this.f10718f;
        if (j4 == 0 && this.f10719g == 0) {
            return j;
        }
        long m17422Q0 = C2476p0.m17422Q0(j, j4, Long.MIN_VALUE);
        long m17403a = C2476p0.m17403a(j, this.f10719g, Long.MAX_VALUE);
        boolean z = true;
        boolean z2 = m17422Q0 <= j2 && j2 <= m17403a;
        if (m17422Q0 > j3 || j3 > m17403a) {
            z = false;
        }
        return (!z2 || !z) ? z2 ? j2 : z ? j3 : m17422Q0 : Math.abs(j2 - j) <= Math.abs(j3 - j) ? j2 : j3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2524v1.class != obj.getClass()) {
            return false;
        }
        C2524v1 c2524v1 = (C2524v1) obj;
        return this.f10718f == c2524v1.f10718f && this.f10719g == c2524v1.f10719g;
    }

    public int hashCode() {
        return (((int) this.f10718f) * 31) + ((int) this.f10719g);
    }
}
