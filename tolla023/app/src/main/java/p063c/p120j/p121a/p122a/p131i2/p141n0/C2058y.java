package p063c.p120j.p121a.p122a.p131i2.p141n0;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.i2.n0.y */
/* loaded from: classes.dex */
public final class C2058y implements AbstractC2029i0 {

    /* renamed from: a */
    private final AbstractC2041o f8970a;

    /* renamed from: b */
    private final C2459a0 f8971b = new C2459a0(new byte[10]);

    /* renamed from: c */
    private int f8972c = 0;

    /* renamed from: d */
    private int f8973d;

    /* renamed from: e */
    private C2491m0 f8974e;

    /* renamed from: f */
    private boolean f8975f;

    /* renamed from: g */
    private boolean f8976g;

    /* renamed from: h */
    private boolean f8977h;

    /* renamed from: i */
    private int f8978i;

    /* renamed from: j */
    private int f8979j;

    /* renamed from: k */
    private boolean f8980k;

    /* renamed from: l */
    private long f8981l;

    public C2058y(AbstractC2041o abstractC2041o) {
        this.f8970a = abstractC2041o;
    }

    /* renamed from: d */
    private boolean m19966d(C2461b0 c2461b0, byte[] bArr, int i) {
        int min = Math.min(c2461b0.m18614a(), i - this.f8973d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            c2461b0.m18615Q(min);
        } else {
            c2461b0.m18605j(bArr, this.f8973d, min);
        }
        int i2 = this.f8973d + min;
        this.f8973d = i2;
        return i2 == i;
    }

    /* renamed from: e */
    private boolean m19965e() {
        this.f8971b.m18635p(0);
        int m18643h = this.f8971b.m18643h(24);
        if (m18643h != 1) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Unexpected start code prefix: ");
            sb.append(m18643h);
            C2509u.m18303h("PesReader", sb.toString());
            this.f8979j = -1;
            return false;
        }
        this.f8971b.m18633r(8);
        int m18643h2 = this.f8971b.m18643h(16);
        this.f8971b.m18633r(5);
        this.f8980k = this.f8971b.m18644g();
        this.f8971b.m18633r(2);
        this.f8975f = this.f8971b.m18644g();
        this.f8976g = this.f8971b.m18644g();
        this.f8971b.m18633r(6);
        int m18643h3 = this.f8971b.m18643h(8);
        this.f8978i = m18643h3;
        if (m18643h2 != 0) {
            int i = ((m18643h2 + 6) - 9) - m18643h3;
            this.f8979j = i;
            if (i < 0) {
                StringBuilder sb2 = new StringBuilder(47);
                sb2.append("Found negative packet payload size: ");
                sb2.append(i);
                C2509u.m18303h("PesReader", sb2.toString());
            }
            return true;
        }
        this.f8979j = -1;
        return true;
    }

    @RequiresNonNull({"timestampAdjuster"})
    /* renamed from: f */
    private void m19964f() {
        this.f8971b.m18635p(0);
        this.f8981l = -9223372036854775807L;
        if (this.f8975f) {
            this.f8971b.m18633r(4);
            this.f8971b.m18633r(1);
            this.f8971b.m18633r(1);
            long m18643h = (this.f8971b.m18643h(3) << 30) | (this.f8971b.m18643h(15) << 15) | this.f8971b.m18643h(15);
            this.f8971b.m18633r(1);
            if (!this.f8977h && this.f8976g) {
                this.f8971b.m18633r(4);
                this.f8971b.m18633r(1);
                this.f8971b.m18633r(1);
                this.f8971b.m18633r(1);
                this.f8974e.m18494b((this.f8971b.m18643h(3) << 30) | (this.f8971b.m18643h(15) << 15) | this.f8971b.m18643h(15));
                this.f8977h = true;
            }
            this.f8981l = this.f8974e.m18494b(m18643h);
        }
    }

    /* renamed from: g */
    private void m19963g(int i) {
        this.f8972c = i;
        this.f8973d = 0;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0
    /* renamed from: a */
    public void mo19969a(C2491m0 c2491m0, AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        this.f8974e = c2491m0;
        this.f8970a.mo19981e(abstractC1986l, c2033d);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x007a -> B:12:0x007c). Please submit an issue!!! */
    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo19968b(C2461b0 c2461b0, int i) {
        C2469f.m18564h(this.f8974e);
        if ((i & 1) != 0) {
            int i2 = this.f8972c;
            if (i2 != 0 && i2 != 1) {
                if (i2 == 2) {
                    C2509u.m18303h("PesReader", "Unexpected start indicator reading extended header");
                } else if (i2 != 3) {
                    throw new IllegalStateException();
                } else {
                    int i3 = this.f8979j;
                    if (i3 != -1) {
                        StringBuilder sb = new StringBuilder(59);
                        sb.append("Unexpected start indicator: expected ");
                        sb.append(i3);
                        sb.append(" more bytes");
                        C2509u.m18303h("PesReader", sb.toString());
                    }
                    this.f8970a.mo19982d();
                }
            }
            m19963g(1);
        }
        while (c2461b0.m18614a() > 0) {
            int i4 = this.f8972c;
            if (i4 != 0) {
                int i5 = 0;
                if (i4 != 1) {
                    if (i4 == 2) {
                        if (m19966d(c2461b0, this.f8971b.f10425a, Math.min(10, this.f8978i)) && m19966d(c2461b0, null, this.f8978i)) {
                            m19964f();
                            if (this.f8980k) {
                                i5 = 4;
                            }
                            i |= i5;
                            this.f8970a.mo19980f(this.f8981l, i);
                            m19963g(3);
                        }
                    } else if (i4 != 3) {
                        throw new IllegalStateException();
                    } else {
                        int m18614a = c2461b0.m18614a();
                        int i6 = this.f8979j;
                        if (i6 != -1) {
                            i5 = m18614a - i6;
                        }
                        if (i5 > 0) {
                            m18614a -= i5;
                            c2461b0.m18617O(c2461b0.m18610e() + m18614a);
                        }
                        this.f8970a.mo19984b(c2461b0);
                        int i7 = this.f8979j;
                        if (i7 != -1) {
                            int i8 = i7 - m18614a;
                            this.f8979j = i8;
                            if (i8 == 0) {
                                this.f8970a.mo19982d();
                                m19963g(1);
                                while (c2461b0.m18614a() > 0) {
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                } else if (m19966d(c2461b0, this.f8971b.f10425a, 9)) {
                    if (m19965e()) {
                        i5 = 2;
                    }
                    m19963g(i5);
                }
            } else {
                c2461b0.m18615Q(c2461b0.m18614a());
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0
    /* renamed from: c */
    public final void mo19967c() {
        this.f8972c = 0;
        this.f8973d = 0;
        this.f8977h = false;
        this.f8970a.mo19983c();
    }
}
