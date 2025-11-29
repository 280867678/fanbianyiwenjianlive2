package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2439c0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2458i;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2492z;

/* renamed from: c.i.a.a.i2.n0.r */
/* loaded from: classes.dex */
public final class C2023r implements AbstractC2017o {

    /* renamed from: a */
    private final C1994e0 f8819a;

    /* renamed from: b */
    private final boolean f8820b;

    /* renamed from: c */
    private final boolean f8821c;

    /* renamed from: g */
    private long f8825g;

    /* renamed from: i */
    private String f8827i;

    /* renamed from: j */
    private AbstractC1867b0 f8828j;

    /* renamed from: k */
    private C2025b f8829k;

    /* renamed from: l */
    private boolean f8830l;

    /* renamed from: m */
    private long f8831m;

    /* renamed from: n */
    private boolean f8832n;

    /* renamed from: h */
    private final boolean[] f8826h = new boolean[3];

    /* renamed from: d */
    private final C2032w f8822d = new C2032w(7, 128);

    /* renamed from: e */
    private final C2032w f8823e = new C2032w(8, 128);

    /* renamed from: f */
    private final C2032w f8824f = new C2032w(6, 128);

    /* renamed from: o */
    private final C2437b0 f8833o = new C2437b0();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.n0.r$b */
    /* loaded from: classes.dex */
    public static final class C2025b {

        /* renamed from: a */
        private final AbstractC1867b0 f8834a;

        /* renamed from: b */
        private final boolean f8835b;

        /* renamed from: c */
        private final boolean f8836c;

        /* renamed from: f */
        private final C2439c0 f8839f;

        /* renamed from: g */
        private byte[] f8840g;

        /* renamed from: h */
        private int f8841h;

        /* renamed from: i */
        private int f8842i;

        /* renamed from: j */
        private long f8843j;

        /* renamed from: k */
        private boolean f8844k;

        /* renamed from: l */
        private long f8845l;

        /* renamed from: o */
        private boolean f8848o;

        /* renamed from: p */
        private long f8849p;

        /* renamed from: q */
        private long f8850q;

        /* renamed from: r */
        private boolean f8851r;

        /* renamed from: d */
        private final SparseArray<C2492z.C2494b> f8837d = new SparseArray<>();

        /* renamed from: e */
        private final SparseArray<C2492z.C2493a> f8838e = new SparseArray<>();

        /* renamed from: m */
        private C2026a f8846m = new C2026a();

        /* renamed from: n */
        private C2026a f8847n = new C2026a();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c.i.a.a.i2.n0.r$b$a */
        /* loaded from: classes.dex */
        public static final class C2026a {

            /* renamed from: a */
            private boolean f8852a;

            /* renamed from: b */
            private boolean f8853b;

            /* renamed from: c */
            private C2492z.C2494b f8854c;

            /* renamed from: d */
            private int f8855d;

            /* renamed from: e */
            private int f8856e;

            /* renamed from: f */
            private int f8857f;

            /* renamed from: g */
            private int f8858g;

            /* renamed from: h */
            private boolean f8859h;

            /* renamed from: i */
            private boolean f8860i;

            /* renamed from: j */
            private boolean f8861j;

            /* renamed from: k */
            private boolean f8862k;

            /* renamed from: l */
            private int f8863l;

            /* renamed from: m */
            private int f8864m;

            /* renamed from: n */
            private int f8865n;

            /* renamed from: o */
            private int f8866o;

            /* renamed from: p */
            private int f8867p;

            private C2026a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: c */
            public boolean m19004c(C2026a c2026a) {
                int i;
                int i2;
                int i3;
                boolean z;
                if (!this.f8852a) {
                    return false;
                }
                if (!c2026a.f8852a) {
                    return true;
                }
                C2492z.C2494b c2494b = (C2492z.C2494b) C2445f.m17557h(this.f8854c);
                C2492z.C2494b c2494b2 = (C2492z.C2494b) C2445f.m17557h(c2026a.f8854c);
                return (this.f8857f == c2026a.f8857f && this.f8858g == c2026a.f8858g && this.f8859h == c2026a.f8859h && (!this.f8860i || !c2026a.f8860i || this.f8861j == c2026a.f8861j) && (((i = this.f8855d) == (i2 = c2026a.f8855d) || (i != 0 && i2 != 0)) && (((i3 = c2494b.f10533k) != 0 || c2494b2.f10533k != 0 || (this.f8864m == c2026a.f8864m && this.f8865n == c2026a.f8865n)) && ((i3 != 1 || c2494b2.f10533k != 1 || (this.f8866o == c2026a.f8866o && this.f8867p == c2026a.f8867p)) && (z = this.f8862k) == c2026a.f8862k && (!z || this.f8863l == c2026a.f8863l))))) ? false : true;
            }

            /* renamed from: b */
            public void m19005b() {
                this.f8853b = false;
                this.f8852a = false;
            }

            /* renamed from: d */
            public boolean m19003d() {
                int i;
                return this.f8853b && ((i = this.f8856e) == 7 || i == 2);
            }

            /* renamed from: e */
            public void m19002e(C2492z.C2494b c2494b, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f8854c = c2494b;
                this.f8855d = i;
                this.f8856e = i2;
                this.f8857f = i3;
                this.f8858g = i4;
                this.f8859h = z;
                this.f8860i = z2;
                this.f8861j = z3;
                this.f8862k = z4;
                this.f8863l = i5;
                this.f8864m = i6;
                this.f8865n = i7;
                this.f8866o = i8;
                this.f8867p = i9;
                this.f8852a = true;
                this.f8853b = true;
            }

            /* renamed from: f */
            public void m19001f(int i) {
                this.f8856e = i;
                this.f8853b = true;
            }
        }

        public C2025b(AbstractC1867b0 abstractC1867b0, boolean z, boolean z2) {
            this.f8834a = abstractC1867b0;
            this.f8835b = z;
            this.f8836c = z2;
            byte[] bArr = new byte[128];
            this.f8840g = bArr;
            this.f8839f = new C2439c0(bArr, 0, 0);
            m19008g();
        }

        /* renamed from: d */
        private void m19011d(int i) {
            boolean z = this.f8851r;
            this.f8834a.mo11875d(this.f8850q, z ? 1 : 0, (int) (this.f8843j - this.f8849p), i, null);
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
        public void m19014a(byte[] bArr, int i, int i2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int m17575g;
            if (!this.f8844k) {
                return;
            }
            int i8 = i2 - i;
            byte[] bArr2 = this.f8840g;
            int length = bArr2.length;
            int i9 = this.f8841h;
            if (length < i9 + i8) {
                this.f8840g = Arrays.copyOf(bArr2, (i9 + i8) * 2);
            }
            System.arraycopy(bArr, i, this.f8840g, this.f8841h, i8);
            int i10 = this.f8841h + i8;
            this.f8841h = i10;
            this.f8839f.m17573i(this.f8840g, 0, i10);
            if (!this.f8839f.m17580b(8)) {
                return;
            }
            this.f8839f.m17571k();
            int m17577e = this.f8839f.m17577e(2);
            this.f8839f.m17570l(5);
            if (!this.f8839f.m17579c()) {
                return;
            }
            this.f8839f.m17574h();
            if (!this.f8839f.m17579c()) {
                return;
            }
            int m17574h = this.f8839f.m17574h();
            if (!this.f8836c) {
                this.f8844k = false;
                this.f8847n.m19001f(m17574h);
            } else if (!this.f8839f.m17579c()) {
            } else {
                int m17574h2 = this.f8839f.m17574h();
                if (this.f8838e.indexOfKey(m17574h2) < 0) {
                    this.f8844k = false;
                    return;
                }
                C2492z.C2493a c2493a = this.f8838e.get(m17574h2);
                C2492z.C2494b c2494b = this.f8837d.get(c2493a.f10521b);
                if (c2494b.f10530h) {
                    if (!this.f8839f.m17580b(2)) {
                        return;
                    }
                    this.f8839f.m17570l(2);
                }
                if (!this.f8839f.m17580b(c2494b.f10532j)) {
                    return;
                }
                int m17577e2 = this.f8839f.m17577e(c2494b.f10532j);
                if (c2494b.f10531i) {
                    z = false;
                } else if (!this.f8839f.m17580b(1)) {
                    return;
                } else {
                    boolean m17578d = this.f8839f.m17578d();
                    if (m17578d) {
                        if (!this.f8839f.m17580b(1)) {
                            return;
                        }
                        z = m17578d;
                        z3 = this.f8839f.m17578d();
                        z2 = true;
                        z4 = this.f8842i != 5;
                        if (z4) {
                            i3 = 0;
                        } else if (!this.f8839f.m17579c()) {
                            return;
                        } else {
                            i3 = this.f8839f.m17574h();
                        }
                        i4 = c2494b.f10533k;
                        if (i4 != 0) {
                            if (!this.f8839f.m17580b(c2494b.f10534l)) {
                                return;
                            }
                            int m17577e3 = this.f8839f.m17577e(c2494b.f10534l);
                            if (c2493a.f10522c && !z) {
                                if (!this.f8839f.m17579c()) {
                                    return;
                                }
                                i7 = this.f8839f.m17575g();
                                i5 = m17577e3;
                                i6 = 0;
                                m17575g = 0;
                                this.f8847n.m19002e(c2494b, m17577e, m17574h, m17577e2, m17574h2, z, z2, z3, z4, i3, i5, i7, i6, m17575g);
                                this.f8844k = false;
                            }
                            i5 = m17577e3;
                        } else if (i4 == 1 && !c2494b.f10535m) {
                            if (!this.f8839f.m17579c()) {
                                return;
                            }
                            int m17575g2 = this.f8839f.m17575g();
                            if (!c2493a.f10522c || z) {
                                i6 = m17575g2;
                                i5 = 0;
                                i7 = 0;
                                m17575g = 0;
                                this.f8847n.m19002e(c2494b, m17577e, m17574h, m17577e2, m17574h2, z, z2, z3, z4, i3, i5, i7, i6, m17575g);
                                this.f8844k = false;
                            } else if (!this.f8839f.m17579c()) {
                                return;
                            } else {
                                m17575g = this.f8839f.m17575g();
                                i6 = m17575g2;
                                i5 = 0;
                                i7 = 0;
                                this.f8847n.m19002e(c2494b, m17577e, m17574h, m17577e2, m17574h2, z, z2, z3, z4, i3, i5, i7, i6, m17575g);
                                this.f8844k = false;
                            }
                        } else {
                            i5 = 0;
                        }
                        i7 = 0;
                        i6 = 0;
                        m17575g = 0;
                        this.f8847n.m19002e(c2494b, m17577e, m17574h, m17577e2, m17574h2, z, z2, z3, z4, i3, i5, i7, i6, m17575g);
                        this.f8844k = false;
                    }
                    z = m17578d;
                }
                z2 = false;
                z3 = false;
                if (this.f8842i != 5) {
                }
                if (z4) {
                }
                i4 = c2494b.f10533k;
                if (i4 != 0) {
                }
                i7 = 0;
                i6 = 0;
                m17575g = 0;
                this.f8847n.m19002e(c2494b, m17577e, m17574h, m17577e2, m17574h2, z, z2, z3, z4, i3, i5, i7, i6, m17575g);
                this.f8844k = false;
            }
        }

        /* renamed from: b */
        public boolean m19013b(long j, int i, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.f8842i == 9 || (this.f8836c && this.f8847n.m19004c(this.f8846m))) {
                if (z && this.f8848o) {
                    m19011d(i + ((int) (j - this.f8843j)));
                }
                this.f8849p = this.f8843j;
                this.f8850q = this.f8845l;
                this.f8851r = false;
                this.f8848o = true;
            }
            if (this.f8835b) {
                z2 = this.f8847n.m19003d();
            }
            boolean z4 = this.f8851r;
            int i2 = this.f8842i;
            if (i2 == 5 || (z2 && i2 == 1)) {
                z3 = true;
            }
            boolean z5 = z4 | z3;
            this.f8851r = z5;
            return z5;
        }

        /* renamed from: c */
        public boolean m19012c() {
            return this.f8836c;
        }

        /* renamed from: e */
        public void m19010e(C2492z.C2493a c2493a) {
            this.f8838e.append(c2493a.f10520a, c2493a);
        }

        /* renamed from: f */
        public void m19009f(C2492z.C2494b c2494b) {
            this.f8837d.append(c2494b.f10526d, c2494b);
        }

        /* renamed from: g */
        public void m19008g() {
            this.f8844k = false;
            this.f8848o = false;
            this.f8847n.m19005b();
        }

        /* renamed from: h */
        public void m19007h(long j, int i, long j2) {
            this.f8842i = i;
            this.f8845l = j2;
            this.f8843j = j;
            if (!this.f8835b || i != 1) {
                if (!this.f8836c) {
                    return;
                }
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            }
            C2026a c2026a = this.f8846m;
            this.f8846m = this.f8847n;
            this.f8847n = c2026a;
            c2026a.m19005b();
            this.f8841h = 0;
            this.f8844k = true;
        }
    }

    public C2023r(C1994e0 c1994e0, boolean z, boolean z2) {
        this.f8819a = c1994e0;
        this.f8820b = z;
        this.f8821c = z2;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    /* renamed from: a */
    private void m19018a() {
        C2445f.m17557h(this.f8828j);
        C2476p0.m17387i(this.f8829k);
    }

    @RequiresNonNull({"output", "sampleReader"})
    /* renamed from: g */
    private void m19017g(long j, int i, int i2, long j2) {
        C2032w c2032w;
        if (!this.f8830l || this.f8829k.m19012c()) {
            this.f8822d.m18969b(i2);
            this.f8823e.m18969b(i2);
            if (!this.f8830l) {
                if (this.f8822d.m18968c() && this.f8823e.m18968c()) {
                    ArrayList arrayList = new ArrayList();
                    C2032w c2032w2 = this.f8822d;
                    arrayList.add(Arrays.copyOf(c2032w2.f8937d, c2032w2.f8938e));
                    C2032w c2032w3 = this.f8823e;
                    arrayList.add(Arrays.copyOf(c2032w3.f8937d, c2032w3.f8938e));
                    C2032w c2032w4 = this.f8822d;
                    C2492z.C2494b m17254i = C2492z.m17254i(c2032w4.f8937d, 3, c2032w4.f8938e);
                    C2032w c2032w5 = this.f8823e;
                    C2492z.C2493a m17255h = C2492z.m17255h(c2032w5.f8937d, 3, c2032w5.f8938e);
                    this.f8828j.mo11880e(new C2521v0.C2523b().m17024S(this.f8827i).m17007e0("video/avc").m17034I(C2458i.m17526a(m17254i.f10523a, m17254i.f10524b, m17254i.f10525c)).m16997j0(m17254i.f10527e).m17026Q(m17254i.f10528f).m17015a0(m17254i.f10529g).m17023T(arrayList).m17038E());
                    this.f8830l = true;
                    this.f8829k.m19009f(m17254i);
                    this.f8829k.m19010e(m17255h);
                    this.f8822d.m18967d();
                    c2032w = this.f8823e;
                }
            } else if (this.f8822d.m18968c()) {
                C2032w c2032w6 = this.f8822d;
                this.f8829k.m19009f(C2492z.m17254i(c2032w6.f8937d, 3, c2032w6.f8938e));
                c2032w = this.f8822d;
            } else if (this.f8823e.m18968c()) {
                C2032w c2032w7 = this.f8823e;
                this.f8829k.m19010e(C2492z.m17255h(c2032w7.f8937d, 3, c2032w7.f8938e));
                c2032w = this.f8823e;
            }
            c2032w.m18967d();
        }
        if (this.f8824f.m18969b(i2)) {
            C2032w c2032w8 = this.f8824f;
            this.f8833o.m17611N(this.f8824f.f8937d, C2492z.m17252k(c2032w8.f8937d, c2032w8.f8938e));
            this.f8833o.m17609P(4);
            this.f8819a.m19115a(j2, this.f8833o);
        }
        if (this.f8829k.m19013b(j, i, this.f8830l, this.f8832n)) {
            this.f8832n = false;
        }
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: h */
    private void m19016h(byte[] bArr, int i, int i2) {
        if (!this.f8830l || this.f8829k.m19012c()) {
            this.f8822d.m18970a(bArr, i, i2);
            this.f8823e.m18970a(bArr, i, i2);
        }
        this.f8824f.m18970a(bArr, i, i2);
        this.f8829k.m19014a(bArr, i, i2);
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: i */
    private void m19015i(long j, int i, long j2) {
        if (!this.f8830l || this.f8829k.m19012c()) {
            this.f8822d.m18966e(i);
            this.f8823e.m18966e(i);
        }
        this.f8824f.m18966e(i);
        this.f8829k.m19007h(j, i, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: b */
    public void mo18977b(C2437b0 c2437b0) {
        m19018a();
        int m17603e = c2437b0.m17603e();
        int m17602f = c2437b0.m17602f();
        byte[] m17604d = c2437b0.m17604d();
        this.f8825g += c2437b0.m17607a();
        this.f8828j.mo11881c(c2437b0, c2437b0.m17607a());
        while (true) {
            int m17260c = C2492z.m17260c(m17604d, m17603e, m17602f, this.f8826h);
            if (m17260c == m17602f) {
                m19016h(m17604d, m17603e, m17602f);
                return;
            }
            int m17257f = C2492z.m17257f(m17604d, m17260c);
            int i = m17260c - m17603e;
            if (i > 0) {
                m19016h(m17604d, m17603e, m17260c);
            }
            int i2 = m17602f - m17260c;
            long j = this.f8825g - i2;
            m19017g(j, i2, i < 0 ? -i : 0, this.f8831m);
            m19015i(j, m17257f, this.f8831m);
            m17603e = m17260c + 3;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: c */
    public void mo18976c() {
        this.f8825g = 0L;
        this.f8832n = false;
        C2492z.m17262a(this.f8826h);
        this.f8822d.m18967d();
        this.f8823e.m18967d();
        this.f8824f.m18967d();
        C2025b c2025b = this.f8829k;
        if (c2025b != null) {
            c2025b.m19008g();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: d */
    public void mo18975d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: e */
    public void mo18974e(AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        c2009d.m19073a();
        this.f8827i = c2009d.m19072b();
        AbstractC1867b0 mo11906f = abstractC1962l.mo11906f(c2009d.m19071c(), 2);
        this.f8828j = mo11906f;
        this.f8829k = new C2025b(mo11906f, this.f8820b, this.f8821c);
        this.f8819a.m19114b(abstractC1962l, c2009d);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2017o
    /* renamed from: f */
    public void mo18973f(long j, int i) {
        this.f8831m = j;
        this.f8832n |= (i & 2) != 0;
    }
}
