package p063c.p120j.p121a.p122a.p153m2;

import android.net.Uri;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.m2.q0 */
/* loaded from: classes.dex */
public final class C2284q0 extends AbstractC2563y1 {

    /* renamed from: b */
    private static final Object f9642b = new Object();

    /* renamed from: c */
    private static final C1627a1 f9643c = new C1627a1.C1630c().m21353d("SinglePeriodTimeline").m21350g(Uri.EMPTY).m21356a();

    /* renamed from: d */
    private final long f9644d;

    /* renamed from: e */
    private final long f9645e;

    /* renamed from: f */
    private final long f9646f;

    /* renamed from: g */
    private final long f9647g;

    /* renamed from: h */
    private final long f9648h;

    /* renamed from: i */
    private final long f9649i;

    /* renamed from: j */
    private final long f9650j;

    /* renamed from: k */
    private final boolean f9651k;

    /* renamed from: l */
    private final boolean f9652l;

    /* renamed from: m */
    private final Object f9653m;

    /* renamed from: n */
    private final C1627a1 f9654n;

    /* renamed from: o */
    private final C1627a1.C1633f f9655o;

    public C2284q0(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, Object obj, C1627a1 c1627a1, C1627a1.C1633f c1633f) {
        this.f9644d = j;
        this.f9645e = j2;
        this.f9646f = j3;
        this.f9647g = j4;
        this.f9648h = j5;
        this.f9649i = j6;
        this.f9650j = j7;
        this.f9651k = z;
        this.f9652l = z2;
        this.f9653m = obj;
        this.f9654n = (C1627a1) C2469f.m18567e(c1627a1);
        this.f9655o = c1633f;
    }

    public C2284q0(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, Object obj, C1627a1 c1627a1) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, obj, c1627a1, z3 ? c1627a1.f7167c : null);
    }

    public C2284q0(long j, boolean z, boolean z2, boolean z3, Object obj, C1627a1 c1627a1) {
        this(j, j, 0L, 0L, z, z2, z3, obj, c1627a1);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: b */
    public int mo13136b(Object obj) {
        return f9642b.equals(obj) ? 0 : -1;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: g */
    public AbstractC2563y1.C2565b mo13135g(int i, AbstractC2563y1.C2565b c2565b, boolean z) {
        C2469f.m18569c(i, 0, 1);
        return c2565b.m17813o(null, z ? f9642b : null, 0, this.f9647g, -this.f9649i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: i */
    public int mo13134i() {
        return 1;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: m */
    public Object mo13133m(int i) {
        C2469f.m18569c(i, 0, 1);
        return f9642b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
        if (r1 > r5) goto L7;
     */
    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC2563y1.C2566c mo13132o(int i, AbstractC2563y1.C2566c c2566c, long j) {
        long j2;
        C2469f.m18569c(i, 0, 1);
        long j3 = this.f9650j;
        boolean z = this.f9652l;
        if (z && j != 0) {
            long j4 = this.f9648h;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            return c2566c.m17805g(AbstractC2563y1.C2566c.f10838a, this.f9654n, this.f9653m, this.f9644d, this.f9645e, this.f9646f, this.f9651k, z, this.f9655o, j2, this.f9648h, 0, 0, this.f9649i);
        }
        j2 = j3;
        return c2566c.m17805g(AbstractC2563y1.C2566c.f10838a, this.f9654n, this.f9653m, this.f9644d, this.f9645e, this.f9646f, this.f9651k, z, this.f9655o, j2, this.f9648h, 0, 0, this.f9649i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2563y1
    /* renamed from: p */
    public int mo13131p() {
        return 1;
    }
}
