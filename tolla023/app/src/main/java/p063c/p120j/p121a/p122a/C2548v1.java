package p063c.p120j.p121a.p122a;

import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.v1 */
/* loaded from: classes.dex */
public final class C2548v1 {

    /* renamed from: a */
    public static final C2548v1 f10741a;

    /* renamed from: b */
    public static final C2548v1 f10742b = new C2548v1(Long.MAX_VALUE, Long.MAX_VALUE);

    /* renamed from: c */
    public static final C2548v1 f10743c = new C2548v1(Long.MAX_VALUE, 0);

    /* renamed from: d */
    public static final C2548v1 f10744d = new C2548v1(0, Long.MAX_VALUE);

    /* renamed from: e */
    public static final C2548v1 f10745e;

    /* renamed from: f */
    public final long f10746f;

    /* renamed from: g */
    public final long f10747g;

    static {
        C2548v1 c2548v1 = new C2548v1(0L, 0L);
        f10741a = c2548v1;
        f10745e = c2548v1;
    }

    public C2548v1(long j, long j2) {
        boolean z = true;
        C2469f.m18571a(j >= 0);
        C2469f.m18571a(j2 < 0 ? false : z);
        this.f10746f = j;
        this.f10747g = j2;
    }

    /* renamed from: a */
    public long m17987a(long j, long j2, long j3) {
        long j4 = this.f10746f;
        if (j4 == 0 && this.f10747g == 0) {
            return j;
        }
        long m18429Q0 = C2500p0.m18429Q0(j, j4, Long.MIN_VALUE);
        long m18410a = C2500p0.m18410a(j, this.f10747g, Long.MAX_VALUE);
        boolean z = true;
        boolean z2 = m18429Q0 <= j2 && j2 <= m18410a;
        if (m18429Q0 > j3 || j3 > m18410a) {
            z = false;
        }
        return (!z2 || !z) ? z2 ? j2 : z ? j3 : m18429Q0 : Math.abs(j2 - j) <= Math.abs(j3 - j) ? j2 : j3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2548v1.class != obj.getClass()) {
            return false;
        }
        C2548v1 c2548v1 = (C2548v1) obj;
        return this.f10746f == c2548v1.f10746f && this.f10747g == c2548v1.f10747g;
    }

    public int hashCode() {
        return (((int) this.f10746f) * 31) + ((int) this.f10747g);
    }
}
