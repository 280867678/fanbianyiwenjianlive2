package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.v1 */
/* loaded from: classes.dex */
public final class C2506v1 {

    /* renamed from: a */
    public static final C2506v1 f10707a;

    /* renamed from: b */
    public static final C2506v1 f10708b = new C2506v1(Long.MAX_VALUE, Long.MAX_VALUE);

    /* renamed from: c */
    public static final C2506v1 f10709c = new C2506v1(Long.MAX_VALUE, 0);

    /* renamed from: d */
    public static final C2506v1 f10710d = new C2506v1(0, Long.MAX_VALUE);

    /* renamed from: e */
    public static final C2506v1 f10711e;

    /* renamed from: f */
    public final long f10712f;

    /* renamed from: g */
    public final long f10713g;

    static {
        C2506v1 c2506v1 = new C2506v1(0L, 0L);
        f10707a = c2506v1;
        f10711e = c2506v1;
    }

    public C2506v1(long j, long j2) {
        boolean z = true;
        C2427f.m11762a(j >= 0);
        C2427f.m11762a(j2 < 0 ? false : z);
        this.f10712f = j;
        this.f10713g = j2;
    }

    /* renamed from: a */
    public long mo9082a(long j, long j2, long j3) {
        long j4 = this.f10712f;
        if (j4 == 0 && this.f10713g == 0) {
            return j;
        }
        long m11927Q0 = C2458p0.m11927Q0(j, j4, Long.MIN_VALUE);
        long m11946a = C2458p0.m11946a(j, this.f10713g, Long.MAX_VALUE);
        boolean z = true;
        boolean z2 = m11927Q0 <= j2 && j2 <= m11946a;
        if (m11927Q0 > j3 || j3 > m11946a) {
            z = false;
        }
        return (!z2 || !z) ? z2 ? j2 : z ? j3 : m11927Q0 : Math.abs(j2 - j) <= Math.abs(j3 - j) ? j2 : j3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2506v1.class != obj.getClass()) {
            return false;
        }
        C2506v1 c2506v1 = (C2506v1) obj;
        return this.f10712f == c2506v1.f10712f && this.f10713g == c2506v1.f10713g;
    }

    public int hashCode() {
        return (((int) this.f10712f) * 31) + ((int) this.f10713g);
    }
}
