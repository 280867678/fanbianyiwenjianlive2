package p063c.p120j.p121a.p122a.p131i2.p141n0;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2463c0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2482i;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2516z;

/* renamed from: c.j.a.a.i2.n0.r */
/* loaded from: classes.dex */
public final class C2047r implements AbstractC2041o {

    /* renamed from: a */
    private final C2018e0 f8847a;

    /* renamed from: b */
    private final boolean f8848b;

    /* renamed from: c */
    private final boolean f8849c;

    /* renamed from: g */
    private long f8853g;

    /* renamed from: i */
    private String f8855i;

    /* renamed from: j */
    private AbstractC1891b0 f8856j;

    /* renamed from: k */
    private C2049b f8857k;

    /* renamed from: l */
    private boolean f8858l;

    /* renamed from: m */
    private long f8859m;

    /* renamed from: n */
    private boolean f8860n;

    /* renamed from: h */
    private final boolean[] f8854h = new boolean[3];

    /* renamed from: d */
    private final C2056w f8850d = new C2056w(7, 128);

    /* renamed from: e */
    private final C2056w f8851e = new C2056w(8, 128);

    /* renamed from: f */
    private final C2056w f8852f = new C2056w(6, 128);

    /* renamed from: o */
    private final C2461b0 f8861o = new C2461b0();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.n0.r$b */
    /* loaded from: classes.dex */
    public static final class C2049b {

        /* renamed from: a */
        private final AbstractC1891b0 f8862a;

        /* renamed from: b */
        private final boolean f8863b;

        /* renamed from: c */
        private final boolean f8864c;

        /* renamed from: f */
        private final C2463c0 f8867f;

        /* renamed from: g */
        private byte[] f8868g;

        /* renamed from: h */
        private int f8869h;

        /* renamed from: i */
        private int f8870i;

        /* renamed from: j */
        private long f8871j;

        /* renamed from: k */
        private boolean f8872k;

        /* renamed from: l */
        private long f8873l;

        /* renamed from: o */
        private boolean f8876o;

        /* renamed from: p */
        private long f8877p;

        /* renamed from: q */
        private long f8878q;

        /* renamed from: r */
        private boolean f8879r;

        /* renamed from: d */
        private final SparseArray<C2516z.C2518b> f8865d = new SparseArray<>();

        /* renamed from: e */
        private final SparseArray<C2516z.C2517a> f8866e = new SparseArray<>();

        /* renamed from: m */
        private C2050a f8874m = new C2050a();

        /* renamed from: n */
        private C2050a f8875n = new C2050a();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c.j.a.a.i2.n0.r$b$a */
        /* loaded from: classes.dex */
        public static final class C2050a {

            /* renamed from: a */
            private boolean f8880a;

            /* renamed from: b */
            private boolean f8881b;

            /* renamed from: c */
            private C2516z.C2518b f8882c;

            /* renamed from: d */
            private int f8883d;

            /* renamed from: e */
            private int f8884e;

            /* renamed from: f */
            private int f8885f;

            /* renamed from: g */
            private int f8886g;

            /* renamed from: h */
            private boolean f8887h;

            /* renamed from: i */
            private boolean f8888i;

            /* renamed from: j */
            private boolean f8889j;

            /* renamed from: k */
            private boolean f8890k;

            /* renamed from: l */
            private int f8891l;

            /* renamed from: m */
            private int f8892m;

            /* renamed from: n */
            private int f8893n;

            /* renamed from: o */
            private int f8894o;

            /* renamed from: p */
            private int f8895p;

            private C2050a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: c */
            public boolean m20011c(C2050a c2050a) {
                int i;
                int i2;
                int i3;
                boolean z;
                if (!this.f8880a) {
                    return false;
                }
                if (!c2050a.f8880a) {
                    return true;
                }
                C2516z.C2518b c2518b = (C2516z.C2518b) C2469f.m18564h(this.f8882c);
                C2516z.C2518b c2518b2 = (C2516z.C2518b) C2469f.m18564h(c2050a.f8882c);
                return (this.f8885f == c2050a.f8885f && this.f8886g == c2050a.f8886g && this.f8887h == c2050a.f8887h && (!this.f8888i || !c2050a.f8888i || this.f8889j == c2050a.f8889j) && (((i = this.f8883d) == (i2 = c2050a.f8883d) || (i != 0 && i2 != 0)) && (((i3 = c2518b.f10561k) != 0 || c2518b2.f10561k != 0 || (this.f8892m == c2050a.f8892m && this.f8893n == c2050a.f8893n)) && ((i3 != 1 || c2518b2.f10561k != 1 || (this.f8894o == c2050a.f8894o && this.f8895p == c2050a.f8895p)) && (z = this.f8890k) == c2050a.f8890k && (!z || this.f8891l == c2050a.f8891l))))) ? false : true;
            }

            /* renamed from: b */
            public void m20012b() {
                this.f8881b = false;
                this.f8880a = false;
            }

            /* renamed from: d */
            public boolean m20010d() {
                int i;
                return this.f8881b && ((i = this.f8884e) == 7 || i == 2);
            }

            /* renamed from: e */
            public void m20009e(C2516z.C2518b c2518b, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f8882c = c2518b;
                this.f8883d = i;
                this.f8884e = i2;
                this.f8885f = i3;
                this.f8886g = i4;
                this.f8887h = z;
                this.f8888i = z2;
                this.f8889j = z3;
                this.f8890k = z4;
                this.f8891l = i5;
                this.f8892m = i6;
                this.f8893n = i7;
                this.f8894o = i8;
                this.f8895p = i9;
                this.f8880a = true;
                this.f8881b = true;
            }

            /* renamed from: f */
            public void m20008f(int i) {
                this.f8884e = i;
                this.f8881b = true;
            }
        }

        public C2049b(AbstractC1891b0 abstractC1891b0, boolean z, boolean z2) {
            this.f8862a = abstractC1891b0;
            this.f8863b = z;
            this.f8864c = z2;
            byte[] bArr = new byte[128];
            this.f8868g = bArr;
            this.f8867f = new C2463c0(bArr, 0, 0);
            m20015g();
        }

        /* renamed from: d */
        private void m20018d(int i) {
            boolean z = this.f8879r;
            this.f8862a.mo12785d(this.f8878q, z ? 1 : 0, (int) (this.f8871j - this.f8877p), i, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x011e  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x014e  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0118  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m20021a(byte[] bArr, int i, int i2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int m18582g;
            if (!this.f8872k) {
                return;
            }
            int i8 = i2 - i;
            byte[] bArr2 = this.f8868g;
            int length = bArr2.length;
            int i9 = this.f8869h;
            if (length < i9 + i8) {
                this.f8868g = Arrays.copyOf(bArr2, (i9 + i8) * 2);
            }
            System.arraycopy(bArr, i, this.f8868g, this.f8869h, i8);
            int i10 = this.f8869h + i8;
            this.f8869h = i10;
            this.f8867f.m18580i(this.f8868g, 0, i10);
            if (!this.f8867f.m18587b(8)) {
                return;
            }
            this.f8867f.m18578k();
            int m18584e = this.f8867f.m18584e(2);
            this.f8867f.m18577l(5);
            if (!this.f8867f.m18586c()) {
                return;
            }
            this.f8867f.m18581h();
            if (!this.f8867f.m18586c()) {
                return;
            }
            int m18581h = this.f8867f.m18581h();
            if (!this.f8864c) {
                this.f8872k = false;
                this.f8875n.m20008f(m18581h);
            } else if (!this.f8867f.m18586c()) {
            } else {
                int m18581h2 = this.f8867f.m18581h();
                if (this.f8866e.indexOfKey(m18581h2) < 0) {
                    this.f8872k = false;
                    return;
                }
                C2516z.C2517a c2517a = this.f8866e.get(m18581h2);
                C2516z.C2518b c2518b = this.f8865d.get(c2517a.f10549b);
                if (c2518b.f10558h) {
                    if (!this.f8867f.m18587b(2)) {
                        return;
                    }
                    this.f8867f.m18577l(2);
                }
                if (!this.f8867f.m18587b(c2518b.f10560j)) {
                    return;
                }
                int m18584e2 = this.f8867f.m18584e(c2518b.f10560j);
                if (c2518b.f10559i) {
                    z = false;
                } else if (!this.f8867f.m18587b(1)) {
                    return;
                } else {
                    boolean m18585d = this.f8867f.m18585d();
                    if (m18585d) {
                        if (!this.f8867f.m18587b(1)) {
                            return;
                        }
                        z = m18585d;
                        z3 = this.f8867f.m18585d();
                        z2 = true;
                        z4 = this.f8870i != 5;
                        if (z4) {
                            i3 = 0;
                        } else if (!this.f8867f.m18586c()) {
                            return;
                        } else {
                            i3 = this.f8867f.m18581h();
                        }
                        i4 = c2518b.f10561k;
                        if (i4 != 0) {
                            if (!this.f8867f.m18587b(c2518b.f10562l)) {
                                return;
                            }
                            int m18584e3 = this.f8867f.m18584e(c2518b.f10562l);
                            if (c2517a.f10550c && !z) {
                                if (!this.f8867f.m18586c()) {
                                    return;
                                }
                                i7 = this.f8867f.m18582g();
                                i5 = m18584e3;
                                i6 = 0;
                                m18582g = 0;
                                this.f8875n.m20009e(c2518b, m18584e, m18581h, m18584e2, m18581h2, z, z2, z3, z4, i3, i5, i7, i6, m18582g);
                                this.f8872k = false;
                            }
                            i5 = m18584e3;
                        } else if (i4 == 1 && !c2518b.f10563m) {
                            if (!this.f8867f.m18586c()) {
                                return;
                            }
                            int m18582g2 = this.f8867f.m18582g();
                            if (!c2517a.f10550c || z) {
                                i6 = m18582g2;
                                i5 = 0;
                                i7 = 0;
                                m18582g = 0;
                                this.f8875n.m20009e(c2518b, m18584e, m18581h, m18584e2, m18581h2, z, z2, z3, z4, i3, i5, i7, i6, m18582g);
                                this.f8872k = false;
                            } else if (!this.f8867f.m18586c()) {
                                return;
                            } else {
                                m18582g = this.f8867f.m18582g();
                                i6 = m18582g2;
                                i5 = 0;
                                i7 = 0;
                                this.f8875n.m20009e(c2518b, m18584e, m18581h, m18584e2, m18581h2, z, z2, z3, z4, i3, i5, i7, i6, m18582g);
                                this.f8872k = false;
                            }
                        } else {
                            i5 = 0;
                        }
                        i7 = 0;
                        i6 = 0;
                        m18582g = 0;
                        this.f8875n.m20009e(c2518b, m18584e, m18581h, m18584e2, m18581h2, z, z2, z3, z4, i3, i5, i7, i6, m18582g);
                        this.f8872k = false;
                    }
                    z = m18585d;
                }
                z2 = false;
                z3 = false;
                if (this.f8870i != 5) {
                }
                if (z4) {
                }
                i4 = c2518b.f10561k;
                if (i4 != 0) {
                }
                i7 = 0;
                i6 = 0;
                m18582g = 0;
                this.f8875n.m20009e(c2518b, m18584e, m18581h, m18584e2, m18581h2, z, z2, z3, z4, i3, i5, i7, i6, m18582g);
                this.f8872k = false;
            }
        }

        /* renamed from: b */
        public boolean m20020b(long j, int i, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.f8870i == 9 || (this.f8864c && this.f8875n.m20011c(this.f8874m))) {
                if (z && this.f8876o) {
                    m20018d(i + ((int) (j - this.f8871j)));
                }
                this.f8877p = this.f8871j;
                this.f8878q = this.f8873l;
                this.f8879r = false;
                this.f8876o = true;
            }
            if (this.f8863b) {
                z2 = this.f8875n.m20010d();
            }
            boolean z4 = this.f8879r;
            int i2 = this.f8870i;
            if (i2 == 5 || (z2 && i2 == 1)) {
                z3 = true;
            }
            boolean z5 = z4 | z3;
            this.f8879r = z5;
            return z5;
        }

        /* renamed from: c */
        public boolean m20019c() {
            return this.f8864c;
        }

        /* renamed from: e */
        public void m20017e(C2516z.C2517a c2517a) {
            this.f8866e.append(c2517a.f10548a, c2517a);
        }

        /* renamed from: f */
        public void m20016f(C2516z.C2518b c2518b) {
            this.f8865d.append(c2518b.f10554d, c2518b);
        }

        /* renamed from: g */
        public void m20015g() {
            this.f8872k = false;
            this.f8876o = false;
            this.f8875n.m20012b();
        }

        /* renamed from: h */
        public void m20014h(long j, int i, long j2) {
            this.f8870i = i;
            this.f8873l = j2;
            this.f8871j = j;
            if (!this.f8863b || i != 1) {
                if (!this.f8864c) {
                    return;
                }
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            }
            C2050a c2050a = this.f8874m;
            this.f8874m = this.f8875n;
            this.f8875n = c2050a;
            c2050a.m20012b();
            this.f8869h = 0;
            this.f8872k = true;
        }
    }

    public C2047r(C2018e0 c2018e0, boolean z, boolean z2) {
        this.f8847a = c2018e0;
        this.f8848b = z;
        this.f8849c = z2;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    /* renamed from: a */
    private void m20025a() {
        C2469f.m18564h(this.f8856j);
        C2500p0.m18394i(this.f8857k);
    }

    @RequiresNonNull({"output", "sampleReader"})
    /* renamed from: g */
    private void m20024g(long j, int i, int i2, long j2) {
        C2056w c2056w;
        if (!this.f8858l || this.f8857k.m20019c()) {
            this.f8850d.m19976b(i2);
            this.f8851e.m19976b(i2);
            if (!this.f8858l) {
                if (this.f8850d.m19975c() && this.f8851e.m19975c()) {
                    ArrayList arrayList = new ArrayList();
                    C2056w c2056w2 = this.f8850d;
                    arrayList.add(Arrays.copyOf(c2056w2.f8965d, c2056w2.f8966e));
                    C2056w c2056w3 = this.f8851e;
                    arrayList.add(Arrays.copyOf(c2056w3.f8965d, c2056w3.f8966e));
                    C2056w c2056w4 = this.f8850d;
                    C2516z.C2518b m18261i = C2516z.m18261i(c2056w4.f8965d, 3, c2056w4.f8966e);
                    C2056w c2056w5 = this.f8851e;
                    C2516z.C2517a m18262h = C2516z.m18262h(c2056w5.f8965d, 3, c2056w5.f8966e);
                    this.f8856j.mo12790e(new C2545v0.C2547b().m18031S(this.f8855i).m18014e0("video/avc").m18041I(C2482i.m18533a(m18261i.f10551a, m18261i.f10552b, m18261i.f10553c)).m18004j0(m18261i.f10555e).m18033Q(m18261i.f10556f).m18022a0(m18261i.f10557g).m18030T(arrayList).m18045E());
                    this.f8858l = true;
                    this.f8857k.m20016f(m18261i);
                    this.f8857k.m20017e(m18262h);
                    this.f8850d.m19974d();
                    c2056w = this.f8851e;
                }
            } else if (this.f8850d.m19975c()) {
                C2056w c2056w6 = this.f8850d;
                this.f8857k.m20016f(C2516z.m18261i(c2056w6.f8965d, 3, c2056w6.f8966e));
                c2056w = this.f8850d;
            } else if (this.f8851e.m19975c()) {
                C2056w c2056w7 = this.f8851e;
                this.f8857k.m20017e(C2516z.m18262h(c2056w7.f8965d, 3, c2056w7.f8966e));
                c2056w = this.f8851e;
            }
            c2056w.m19974d();
        }
        if (this.f8852f.m19976b(i2)) {
            C2056w c2056w8 = this.f8852f;
            this.f8861o.m18618N(this.f8852f.f8965d, C2516z.m18259k(c2056w8.f8965d, c2056w8.f8966e));
            this.f8861o.m18616P(4);
            this.f8847a.m20122a(j2, this.f8861o);
        }
        if (this.f8857k.m20020b(j, i, this.f8858l, this.f8860n)) {
            this.f8860n = false;
        }
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: h */
    private void m20023h(byte[] bArr, int i, int i2) {
        if (!this.f8858l || this.f8857k.m20019c()) {
            this.f8850d.m19977a(bArr, i, i2);
            this.f8851e.m19977a(bArr, i, i2);
        }
        this.f8852f.m19977a(bArr, i, i2);
        this.f8857k.m20021a(bArr, i, i2);
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: i */
    private void m20022i(long j, int i, long j2) {
        if (!this.f8858l || this.f8857k.m20019c()) {
            this.f8850d.m19973e(i);
            this.f8851e.m19973e(i);
        }
        this.f8852f.m19973e(i);
        this.f8857k.m20014h(j, i, j2);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        m20025a();
        int m18610e = c2461b0.m18610e();
        int m18609f = c2461b0.m18609f();
        byte[] m18611d = c2461b0.m18611d();
        this.f8853g += c2461b0.m18614a();
        this.f8856j.mo12791c(c2461b0, c2461b0.m18614a());
        while (true) {
            int m18267c = C2516z.m18267c(m18611d, m18610e, m18609f, this.f8854h);
            if (m18267c == m18609f) {
                m20023h(m18611d, m18610e, m18609f);
                return;
            }
            int m18264f = C2516z.m18264f(m18611d, m18267c);
            int i = m18267c - m18610e;
            if (i > 0) {
                m20023h(m18611d, m18610e, m18267c);
            }
            int i2 = m18609f - m18267c;
            long j = this.f8853g - i2;
            m20024g(j, i2, i < 0 ? -i : 0, this.f8859m);
            m20022i(j, m18264f, this.f8859m);
            m18610e = m18267c + 3;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        this.f8853g = 0L;
        this.f8860n = false;
        C2516z.m18269a(this.f8854h);
        this.f8850d.m19974d();
        this.f8851e.m19974d();
        this.f8852f.m19974d();
        C2049b c2049b = this.f8857k;
        if (c2049b != null) {
            c2049b.m20015g();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        c2033d.m20080a();
        this.f8855i = c2033d.m20079b();
        AbstractC1891b0 mo12816f = abstractC1986l.mo12816f(c2033d.m20078c(), 2);
        this.f8856j = mo12816f;
        this.f8857k = new C2049b(mo12816f, this.f8848b, this.f8849c);
        this.f8847a.m20121b(abstractC1986l, c2033d);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        this.f8859m = j;
        this.f8860n |= (i & 2) != 0;
    }
}
