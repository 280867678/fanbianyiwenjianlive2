package p063c.p118i.p119a.p120a.p151m2;

import android.net.Uri;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.m2.q0 */
/* loaded from: classes.dex */
public final class C2242q0 extends AbstractC2521y1 {

    /* renamed from: b */
    private static final Object f9608b = new Object();

    /* renamed from: c */
    private static final C1585a1 f9609c = new C1585a1.C1588c().mo6970d("SinglePeriodTimeline").mo6973g(Uri.EMPTY).mo6967a();

    /* renamed from: d */
    private final long f9610d;

    /* renamed from: e */
    private final long f9611e;

    /* renamed from: f */
    private final long f9612f;

    /* renamed from: g */
    private final long f9613g;

    /* renamed from: h */
    private final long f9614h;

    /* renamed from: i */
    private final long f9615i;

    /* renamed from: j */
    private final long f9616j;

    /* renamed from: k */
    private final boolean f9617k;

    /* renamed from: l */
    private final boolean f9618l;

    /* renamed from: m */
    private final Object f9619m;

    /* renamed from: n */
    private final C1585a1 f9620n;

    /* renamed from: o */
    private final C1585a1.C1591f f9621o;

    public C2242q0(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, Object obj, C1585a1 c1585a1, C1585a1.C1591f c1591f) {
        this.f9610d = j;
        this.f9611e = j2;
        this.f9612f = j3;
        this.f9613g = j4;
        this.f9614h = j5;
        this.f9615i = j6;
        this.f9616j = j7;
        this.f9617k = z;
        this.f9618l = z2;
        this.f9619m = obj;
        this.f9620n = (C1585a1) C2427f.m11766e(c1585a1);
        this.f9621o = c1591f;
    }

    public C2242q0(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, Object obj, C1585a1 c1585a1) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, obj, c1585a1, z3 ? c1585a1.f7133c : null);
    }

    public C2242q0(long j, boolean z, boolean z2, boolean z3, Object obj, C1585a1 c1585a1) {
        this(j, j, 0L, 0L, z, z2, z3, obj, c1585a1);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: b */
    public int mo7335b(Object obj) {
        return f9608b.equals(obj) ? 0 : -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: g */
    public AbstractC2521y1.C2523b mo7338g(int i, AbstractC2521y1.C2523b c2523b, boolean z) {
        C2427f.m11764c(i, 0, 1);
        return c2523b.mo9140o(null, z ? f9608b : null, 0, this.f9613g, -this.f9615i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: i */
    public int mo8451i() {
        return 1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: m */
    public Object mo7341m(int i) {
        C2427f.m11764c(i, 0, 1);
        return f9608b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
        if (r1 > r5) goto L7;
     */
    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC2521y1.C2524c mo7342o(int i, AbstractC2521y1.C2524c c2524c, long j) {
        long j2;
        C2427f.m11764c(i, 0, 1);
        long j3 = this.f9616j;
        boolean z = this.f9618l;
        if (z && j != 0) {
            long j4 = this.f9614h;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            return c2524c.mo9149g(AbstractC2521y1.C2524c.f10804a, this.f9620n, this.f9619m, this.f9610d, this.f9611e, this.f9612f, this.f9617k, z, this.f9621o, j2, this.f9614h, 0, 0, this.f9615i);
        }
        j2 = j3;
        return c2524c.mo9149g(AbstractC2521y1.C2524c.f10804a, this.f9620n, this.f9619m, this.f9610d, this.f9611e, this.f9612f, this.f9617k, z, this.f9621o, j2, this.f9614h, 0, 0, this.f9615i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2521y1
    /* renamed from: p */
    public int mo8452p() {
        return 1;
    }
}
