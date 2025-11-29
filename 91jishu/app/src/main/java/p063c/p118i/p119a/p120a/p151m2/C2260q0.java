package p063c.p118i.p119a.p120a.p151m2;

import android.net.Uri;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.m2.q0 */
/* loaded from: classes.dex */
public final class C2260q0 extends AbstractC2539y1 {

    /* renamed from: b */
    private static final Object f9614b = new Object();

    /* renamed from: c */
    private static final C1603a1 f9615c = new C1603a1.C1606c().m20346d("SinglePeriodTimeline").m20343g(Uri.EMPTY).m20349a();

    /* renamed from: d */
    private final long f9616d;

    /* renamed from: e */
    private final long f9617e;

    /* renamed from: f */
    private final long f9618f;

    /* renamed from: g */
    private final long f9619g;

    /* renamed from: h */
    private final long f9620h;

    /* renamed from: i */
    private final long f9621i;

    /* renamed from: j */
    private final long f9622j;

    /* renamed from: k */
    private final boolean f9623k;

    /* renamed from: l */
    private final boolean f9624l;

    /* renamed from: m */
    private final Object f9625m;

    /* renamed from: n */
    private final C1603a1 f9626n;

    /* renamed from: o */
    private final C1603a1.C1609f f9627o;

    public C2260q0(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, Object obj, C1603a1 c1603a1, C1603a1.C1609f c1609f) {
        this.f9616d = j;
        this.f9617e = j2;
        this.f9618f = j3;
        this.f9619g = j4;
        this.f9620h = j5;
        this.f9621i = j6;
        this.f9622j = j7;
        this.f9623k = z;
        this.f9624l = z2;
        this.f9625m = obj;
        this.f9626n = (C1603a1) C2445f.m17560e(c1603a1);
        this.f9627o = c1609f;
    }

    public C2260q0(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, Object obj, C1603a1 c1603a1) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, obj, c1603a1, z3 ? c1603a1.f7139c : null);
    }

    public C2260q0(long j, boolean z, boolean z2, boolean z3, Object obj, C1603a1 c1603a1) {
        this(j, j, 0L, 0L, z, z2, z3, obj, c1603a1);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: b */
    public int mo12226b(Object obj) {
        return f9614b.equals(obj) ? 0 : -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: g */
    public AbstractC2539y1.C2541b mo12225g(int i, AbstractC2539y1.C2541b c2541b, boolean z) {
        C2445f.m17562c(i, 0, 1);
        return c2541b.m16806o(null, z ? f9614b : null, 0, this.f9619g, -this.f9621i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: i */
    public int mo12224i() {
        return 1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: m */
    public Object mo12223m(int i) {
        C2445f.m17562c(i, 0, 1);
        return f9614b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
        if (r1 > r5) goto L7;
     */
    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC2539y1.C2542c mo12222o(int i, AbstractC2539y1.C2542c c2542c, long j) {
        long j2;
        C2445f.m17562c(i, 0, 1);
        long j3 = this.f9622j;
        boolean z = this.f9624l;
        if (z && j != 0) {
            long j4 = this.f9620h;
            if (j4 != -9223372036854775807L) {
                j3 += j;
            }
            j2 = -9223372036854775807L;
            return c2542c.m16798g(AbstractC2539y1.C2542c.f10810a, this.f9626n, this.f9625m, this.f9616d, this.f9617e, this.f9618f, this.f9623k, z, this.f9627o, j2, this.f9620h, 0, 0, this.f9621i);
        }
        j2 = j3;
        return c2542c.m16798g(AbstractC2539y1.C2542c.f10810a, this.f9626n, this.f9625m, this.f9616d, this.f9617e, this.f9618f, this.f9623k, z, this.f9627o, j2, this.f9620h, 0, 0, this.f9621i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2539y1
    /* renamed from: p */
    public int mo12221p() {
        return 1;
    }
}
