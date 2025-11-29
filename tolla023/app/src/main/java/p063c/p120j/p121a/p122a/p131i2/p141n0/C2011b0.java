package p063c.p120j.p121a.p122a.p131i2.p141n0;

import android.util.SparseArray;
import com.arialyy.aria.core.loader.IRecordHandler;
import com.p385uc.crashsdk.export.LogType;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2491m0;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.i2.n0.b0 */
/* loaded from: classes.dex */
public final class C2011b0 implements AbstractC1941j {

    /* renamed from: a */
    public static final AbstractC2062o f8627a = C2015d.f8648b;

    /* renamed from: b */
    private final C2491m0 f8628b;

    /* renamed from: c */
    private final SparseArray<C2012a> f8629c;

    /* renamed from: d */
    private final C2461b0 f8630d;

    /* renamed from: e */
    private final C2009a0 f8631e;

    /* renamed from: f */
    private boolean f8632f;

    /* renamed from: g */
    private boolean f8633g;

    /* renamed from: h */
    private boolean f8634h;

    /* renamed from: i */
    private long f8635i;

    /* renamed from: j */
    private C2059z f8636j;

    /* renamed from: k */
    private AbstractC1986l f8637k;

    /* renamed from: l */
    private boolean f8638l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.n0.b0$a */
    /* loaded from: classes.dex */
    public static final class C2012a {

        /* renamed from: a */
        private final AbstractC2041o f8639a;

        /* renamed from: b */
        private final C2491m0 f8640b;

        /* renamed from: c */
        private final C2459a0 f8641c = new C2459a0(new byte[64]);

        /* renamed from: d */
        private boolean f8642d;

        /* renamed from: e */
        private boolean f8643e;

        /* renamed from: f */
        private boolean f8644f;

        /* renamed from: g */
        private int f8645g;

        /* renamed from: h */
        private long f8646h;

        public C2012a(AbstractC2041o abstractC2041o, C2491m0 c2491m0) {
            this.f8639a = abstractC2041o;
            this.f8640b = c2491m0;
        }

        /* renamed from: b */
        private void m20125b() {
            this.f8641c.m18633r(8);
            this.f8642d = this.f8641c.m18644g();
            this.f8643e = this.f8641c.m18644g();
            this.f8641c.m18633r(6);
            this.f8645g = this.f8641c.m18643h(8);
        }

        /* renamed from: c */
        private void m20124c() {
            this.f8646h = 0L;
            if (this.f8642d) {
                this.f8641c.m18633r(4);
                this.f8641c.m18633r(1);
                this.f8641c.m18633r(1);
                long m18643h = (this.f8641c.m18643h(3) << 30) | (this.f8641c.m18643h(15) << 15) | this.f8641c.m18643h(15);
                this.f8641c.m18633r(1);
                if (!this.f8644f && this.f8643e) {
                    this.f8641c.m18633r(4);
                    this.f8641c.m18633r(1);
                    this.f8641c.m18633r(1);
                    this.f8641c.m18633r(1);
                    this.f8640b.m18494b((this.f8641c.m18643h(3) << 30) | (this.f8641c.m18643h(15) << 15) | this.f8641c.m18643h(15));
                    this.f8644f = true;
                }
                this.f8646h = this.f8640b.m18494b(m18643h);
            }
        }

        /* renamed from: a */
        public void m20126a(C2461b0 c2461b0) {
            c2461b0.m18605j(this.f8641c.f10425a, 0, 3);
            this.f8641c.m18635p(0);
            m20125b();
            c2461b0.m18605j(this.f8641c.f10425a, 0, this.f8645g);
            this.f8641c.m18635p(0);
            m20124c();
            this.f8639a.mo19980f(this.f8646h, 4);
            this.f8639a.mo19984b(c2461b0);
            this.f8639a.mo19982d();
        }

        /* renamed from: d */
        public void m20123d() {
            this.f8644f = false;
            this.f8639a.mo19983c();
        }
    }

    public C2011b0() {
        this(new C2491m0(0L));
    }

    public C2011b0(C2491m0 c2491m0) {
        this.f8628b = c2491m0;
        this.f8630d = new C2461b0(4096);
        this.f8629c = new SparseArray<>();
        this.f8631e = new C2009a0();
    }

    /* renamed from: a */
    public static /* synthetic */ AbstractC1941j[] m20128a() {
        return new AbstractC1941j[]{new C2011b0()};
    }

    @RequiresNonNull({"output"})
    /* renamed from: d */
    private void m20127d(long j) {
        AbstractC1986l abstractC1986l;
        AbstractC2084y c2086b;
        if (!this.f8638l) {
            this.f8638l = true;
            if (this.f8631e.m20139c() != -9223372036854775807L) {
                C2059z c2059z = new C2059z(this.f8631e.m20138d(), this.f8631e.m20139c(), j);
                this.f8636j = c2059z;
                abstractC1986l = this.f8637k;
                c2086b = c2059z.m20589b();
            } else {
                abstractC1986l = this.f8637k;
                c2086b = new AbstractC2084y.C2086b(this.f8631e.m20139c());
            }
            abstractC1986l.mo12812i(c2086b);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8637k = abstractC1986l;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        if ((this.f8628b.m18491e() == -9223372036854775807L) || (this.f8628b.m18493c() != 0 && this.f8628b.m18493c() != j2)) {
            this.f8628b.m18489g();
            this.f8628b.m18488h(j2);
        }
        C2059z c2059z = this.f8636j;
        if (c2059z != null) {
            c2059z.m20583h(j2);
        }
        for (int i = 0; i < this.f8629c.size(); i++) {
            this.f8629c.valueAt(i).m20123d();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        byte[] bArr = new byte[14];
        abstractC1952k.mo19896o(bArr, 0, 14);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            abstractC1952k.mo19902g(bArr[13] & 7);
            abstractC1952k.mo19896o(bArr, 0, 3);
            return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f8  */
    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        int m18622J;
        C2469f.m18564h(this.f8637k);
        long mo19906b = abstractC1952k.mo19906b();
        int i = (mo19906b > (-1L) ? 1 : (mo19906b == (-1L) ? 0 : -1));
        if (!(i != 0) || this.f8631e.m20137e()) {
            m20127d(mo19906b);
            C2059z c2059z = this.f8636j;
            if (c2059z != null && c2059z.m20587d()) {
                return this.f8636j.m20588c(abstractC1952k, c2083x);
            }
            abstractC1952k.mo19899k();
            long mo19903f = i != 0 ? mo19906b - abstractC1952k.mo19903f() : -1L;
            if ((mo19903f != -1 && mo19903f < 4) || !abstractC1952k.mo19904e(this.f8630d.m18611d(), 0, 4, true)) {
                return -1;
            }
            this.f8630d.m18616P(0);
            int m18601n = this.f8630d.m18601n();
            if (m18601n == 441) {
                return -1;
            }
            if (m18601n == 442) {
                abstractC1952k.mo19896o(this.f8630d.m18611d(), 0, 10);
                this.f8630d.m18616P(9);
                m18622J = (this.f8630d.m18628D() & 7) + 14;
            } else if (m18601n != 443) {
                if (((m18601n & (-256)) >> 8) != 1) {
                    abstractC1952k.mo19898l(1);
                    return 0;
                }
                int i2 = m18601n & 255;
                C2012a c2012a = this.f8629c.get(i2);
                if (!this.f8632f) {
                    if (c2012a == null) {
                        AbstractC2041o abstractC2041o = null;
                        if (i2 == 189) {
                            abstractC2041o = new C2022g();
                        } else if ((i2 & 224) == 192) {
                            abstractC2041o = new C2055v();
                        } else {
                            if ((i2 & 240) == 224) {
                                abstractC2041o = new C2042p();
                                this.f8634h = true;
                                this.f8635i = abstractC1952k.getPosition();
                            }
                            if (abstractC2041o != null) {
                                abstractC2041o.mo19981e(this.f8637k, new AbstractC2029i0.C2033d(i2, LogType.UNEXP));
                                c2012a = new C2012a(abstractC2041o, this.f8628b);
                                this.f8629c.put(i2, c2012a);
                            }
                        }
                        this.f8633g = true;
                        this.f8635i = abstractC1952k.getPosition();
                        if (abstractC2041o != null) {
                        }
                    }
                    if (abstractC1952k.getPosition() > ((!this.f8633g || !this.f8634h) ? IRecordHandler.SUB_LEN : this.f8635i + IjkMediaMeta.AV_CH_TOP_FRONT_CENTER)) {
                        this.f8632f = true;
                        this.f8637k.mo12804o();
                    }
                }
                abstractC1952k.mo19896o(this.f8630d.m18611d(), 0, 2);
                this.f8630d.m18616P(0);
                int m18622J2 = this.f8630d.m18622J() + 6;
                if (c2012a == null) {
                    abstractC1952k.mo19898l(m18622J2);
                } else {
                    this.f8630d.m18620L(m18622J2);
                    abstractC1952k.readFully(this.f8630d.m18611d(), 0, m18622J2);
                    this.f8630d.m18616P(6);
                    c2012a.m20126a(this.f8630d);
                    C2461b0 c2461b0 = this.f8630d;
                    c2461b0.m18617O(c2461b0.m18613b());
                }
                return 0;
            } else {
                abstractC1952k.mo19896o(this.f8630d.m18611d(), 0, 2);
                this.f8630d.m18616P(0);
                m18622J = this.f8630d.m18622J() + 6;
            }
            abstractC1952k.mo19898l(m18622J);
            return 0;
        }
        return this.f8631e.m20135g(abstractC1952k, c2083x);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
