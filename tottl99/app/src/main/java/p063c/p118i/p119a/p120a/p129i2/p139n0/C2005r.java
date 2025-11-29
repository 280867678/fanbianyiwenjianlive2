package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2421c0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2440i;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2474z;

/* renamed from: c.i.a.a.i2.n0.r */
/* loaded from: classes.dex */
public final class C2005r implements AbstractC1999o {

    /* renamed from: a */
    private final C1976e0 f8813a;

    /* renamed from: b */
    private final boolean f8814b;

    /* renamed from: c */
    private final boolean f8815c;

    /* renamed from: g */
    private long f8819g;

    /* renamed from: i */
    private String f8821i;

    /* renamed from: j */
    private AbstractC1849b0 f8822j;

    /* renamed from: k */
    private C2007b f8823k;

    /* renamed from: l */
    private boolean f8824l;

    /* renamed from: m */
    private long f8825m;

    /* renamed from: n */
    private boolean f8826n;

    /* renamed from: h */
    private final boolean[] f8820h = new boolean[3];

    /* renamed from: d */
    private final C2014w f8816d = new C2014w(7, 128);

    /* renamed from: e */
    private final C2014w f8817e = new C2014w(8, 128);

    /* renamed from: f */
    private final C2014w f8818f = new C2014w(6, 128);

    /* renamed from: o */
    private final C2419b0 f8827o = new C2419b0();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.n0.r$b */
    /* loaded from: classes.dex */
    public static final class C2007b {

        /* renamed from: a */
        private final AbstractC1849b0 f8828a;

        /* renamed from: b */
        private final boolean f8829b;

        /* renamed from: c */
        private final boolean f8830c;

        /* renamed from: f */
        private final C2421c0 f8833f;

        /* renamed from: g */
        private byte[] f8834g;

        /* renamed from: h */
        private int f8835h;

        /* renamed from: i */
        private int f8836i;

        /* renamed from: j */
        private long f8837j;

        /* renamed from: k */
        private boolean f8838k;

        /* renamed from: l */
        private long f8839l;

        /* renamed from: o */
        private boolean f8842o;

        /* renamed from: p */
        private long f8843p;

        /* renamed from: q */
        private long f8844q;

        /* renamed from: r */
        private boolean f8845r;

        /* renamed from: d */
        private final SparseArray<C2474z.C2476b> f8831d = new SparseArray<>();

        /* renamed from: e */
        private final SparseArray<C2474z.C2475a> f8832e = new SparseArray<>();

        /* renamed from: m */
        private C2008a f8840m = new C2008a();

        /* renamed from: n */
        private C2008a f8841n = new C2008a();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c.i.a.a.i2.n0.r$b$a */
        /* loaded from: classes.dex */
        public static final class C2008a {

            /* renamed from: a */
            private boolean f8846a;

            /* renamed from: b */
            private boolean f8847b;

            /* renamed from: c */
            private C2474z.C2476b f8848c;

            /* renamed from: d */
            private int f8849d;

            /* renamed from: e */
            private int f8850e;

            /* renamed from: f */
            private int f8851f;

            /* renamed from: g */
            private int f8852g;

            /* renamed from: h */
            private boolean f8853h;

            /* renamed from: i */
            private boolean f8854i;

            /* renamed from: j */
            private boolean f8855j;

            /* renamed from: k */
            private boolean f8856k;

            /* renamed from: l */
            private int f8857l;

            /* renamed from: m */
            private int f8858m;

            /* renamed from: n */
            private int f8859n;

            /* renamed from: o */
            private int f8860o;

            /* renamed from: p */
            private int f8861p;

            private C2008a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: c */
            public boolean m9701c(C2008a c2008a) {
                int i;
                int i2;
                int i3;
                boolean z;
                if (!this.f8846a) {
                    return false;
                }
                if (!c2008a.f8846a) {
                    return true;
                }
                C2474z.C2476b c2476b = (C2474z.C2476b) C2427f.m11769h(this.f8848c);
                C2474z.C2476b c2476b2 = (C2474z.C2476b) C2427f.m11769h(c2008a.f8848c);
                return (this.f8851f == c2008a.f8851f && this.f8852g == c2008a.f8852g && this.f8853h == c2008a.f8853h && (!this.f8854i || !c2008a.f8854i || this.f8855j == c2008a.f8855j) && (((i = this.f8849d) == (i2 = c2008a.f8849d) || (i != 0 && i2 != 0)) && (((i3 = c2476b.f10527k) != 0 || c2476b2.f10527k != 0 || (this.f8858m == c2008a.f8858m && this.f8859n == c2008a.f8859n)) && ((i3 != 1 || c2476b2.f10527k != 1 || (this.f8860o == c2008a.f8860o && this.f8861p == c2008a.f8861p)) && (z = this.f8856k) == c2008a.f8856k && (!z || this.f8857l == c2008a.f8857l))))) ? false : true;
            }

            /* renamed from: b */
            public void mo7812b() {
                this.f8847b = false;
                this.f8846a = false;
            }

            /* renamed from: d */
            public boolean mo7813d() {
                int i;
                return this.f8847b && ((i = this.f8850e) == 7 || i == 2);
            }

            /* renamed from: e */
            public void mo7814e(C2474z.C2476b c2476b, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4, int i5, int i6, int i7, int i8, int i9) {
                this.f8848c = c2476b;
                this.f8849d = i;
                this.f8850e = i2;
                this.f8851f = i3;
                this.f8852g = i4;
                this.f8853h = z;
                this.f8854i = z2;
                this.f8855j = z3;
                this.f8856k = z4;
                this.f8857l = i5;
                this.f8858m = i6;
                this.f8859n = i7;
                this.f8860o = i8;
                this.f8861p = i9;
                this.f8846a = true;
                this.f8847b = true;
            }

            /* renamed from: f */
            public void mo7815f(int i) {
                this.f8850e = i;
                this.f8847b = true;
            }
        }

        public C2007b(AbstractC1849b0 abstractC1849b0, boolean z, boolean z2) {
            this.f8828a = abstractC1849b0;
            this.f8829b = z;
            this.f8830c = z2;
            byte[] bArr = new byte[128];
            this.f8834g = bArr;
            this.f8833f = new C2421c0(bArr, 0, 0);
            mo7810g();
        }

        /* renamed from: d */
        private void m9692d(int i) {
            boolean z = this.f8845r;
            this.f8828a.mo7625d(this.f8844q, z ? 1 : 0, (int) (this.f8837j - this.f8843p), i, null);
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
        public void mo7805a(byte[] bArr, int i, int i2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int mo8898g;
            if (!this.f8838k) {
                return;
            }
            int i8 = i2 - i;
            byte[] bArr2 = this.f8834g;
            int length = bArr2.length;
            int i9 = this.f8835h;
            if (length < i9 + i8) {
                this.f8834g = Arrays.copyOf(bArr2, (i9 + i8) * 2);
            }
            System.arraycopy(bArr, i, this.f8834g, this.f8835h, i8);
            int i10 = this.f8835h + i8;
            this.f8835h = i10;
            this.f8833f.mo8900i(this.f8834g, 0, i10);
            if (!this.f8833f.mo8894b(8)) {
                return;
            }
            this.f8833f.mo8901k();
            int mo8897e = this.f8833f.mo8897e(2);
            this.f8833f.mo8902l(5);
            if (!this.f8833f.mo8895c()) {
                return;
            }
            this.f8833f.mo8899h();
            if (!this.f8833f.mo8895c()) {
                return;
            }
            int mo8899h = this.f8833f.mo8899h();
            if (!this.f8830c) {
                this.f8838k = false;
                this.f8841n.mo7815f(mo8899h);
            } else if (!this.f8833f.mo8895c()) {
            } else {
                int mo8899h2 = this.f8833f.mo8899h();
                if (this.f8832e.indexOfKey(mo8899h2) < 0) {
                    this.f8838k = false;
                    return;
                }
                C2474z.C2475a c2475a = this.f8832e.get(mo8899h2);
                C2474z.C2476b c2476b = this.f8831d.get(c2475a.f10515b);
                if (c2476b.f10524h) {
                    if (!this.f8833f.mo8894b(2)) {
                        return;
                    }
                    this.f8833f.mo8902l(2);
                }
                if (!this.f8833f.mo8894b(c2476b.f10526j)) {
                    return;
                }
                int mo8897e2 = this.f8833f.mo8897e(c2476b.f10526j);
                if (c2476b.f10525i) {
                    z = false;
                } else if (!this.f8833f.mo8894b(1)) {
                    return;
                } else {
                    boolean mo8896d = this.f8833f.mo8896d();
                    if (mo8896d) {
                        if (!this.f8833f.mo8894b(1)) {
                            return;
                        }
                        z = mo8896d;
                        z3 = this.f8833f.mo8896d();
                        z2 = true;
                        z4 = this.f8836i != 5;
                        if (z4) {
                            i3 = 0;
                        } else if (!this.f8833f.mo8895c()) {
                            return;
                        } else {
                            i3 = this.f8833f.mo8899h();
                        }
                        i4 = c2476b.f10527k;
                        if (i4 != 0) {
                            if (!this.f8833f.mo8894b(c2476b.f10528l)) {
                                return;
                            }
                            int mo8897e3 = this.f8833f.mo8897e(c2476b.f10528l);
                            if (c2475a.f10516c && !z) {
                                if (!this.f8833f.mo8895c()) {
                                    return;
                                }
                                i7 = this.f8833f.mo8898g();
                                i5 = mo8897e3;
                                i6 = 0;
                                mo8898g = 0;
                                this.f8841n.mo7814e(c2476b, mo8897e, mo8899h, mo8897e2, mo8899h2, z, z2, z3, z4, i3, i5, i7, i6, mo8898g);
                                this.f8838k = false;
                            }
                            i5 = mo8897e3;
                        } else if (i4 == 1 && !c2476b.f10529m) {
                            if (!this.f8833f.mo8895c()) {
                                return;
                            }
                            int mo8898g2 = this.f8833f.mo8898g();
                            if (!c2475a.f10516c || z) {
                                i6 = mo8898g2;
                                i5 = 0;
                                i7 = 0;
                                mo8898g = 0;
                                this.f8841n.mo7814e(c2476b, mo8897e, mo8899h, mo8897e2, mo8899h2, z, z2, z3, z4, i3, i5, i7, i6, mo8898g);
                                this.f8838k = false;
                            } else if (!this.f8833f.mo8895c()) {
                                return;
                            } else {
                                mo8898g = this.f8833f.mo8898g();
                                i6 = mo8898g2;
                                i5 = 0;
                                i7 = 0;
                                this.f8841n.mo7814e(c2476b, mo8897e, mo8899h, mo8897e2, mo8899h2, z, z2, z3, z4, i3, i5, i7, i6, mo8898g);
                                this.f8838k = false;
                            }
                        } else {
                            i5 = 0;
                        }
                        i7 = 0;
                        i6 = 0;
                        mo8898g = 0;
                        this.f8841n.mo7814e(c2476b, mo8897e, mo8899h, mo8897e2, mo8899h2, z, z2, z3, z4, i3, i5, i7, i6, mo8898g);
                        this.f8838k = false;
                    }
                    z = mo8896d;
                }
                z2 = false;
                z3 = false;
                if (this.f8836i != 5) {
                }
                if (z4) {
                }
                i4 = c2476b.f10527k;
                if (i4 != 0) {
                }
                i7 = 0;
                i6 = 0;
                mo8898g = 0;
                this.f8841n.mo7814e(c2476b, mo8897e, mo8899h, mo8897e2, mo8899h2, z, z2, z3, z4, i3, i5, i7, i6, mo8898g);
                this.f8838k = false;
            }
        }

        /* renamed from: b */
        public boolean mo7806b(long j, int i, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.f8836i == 9 || (this.f8830c && this.f8841n.m9701c(this.f8840m))) {
                if (z && this.f8842o) {
                    m9692d(i + ((int) (j - this.f8837j)));
                }
                this.f8843p = this.f8837j;
                this.f8844q = this.f8839l;
                this.f8845r = false;
                this.f8842o = true;
            }
            if (this.f8829b) {
                z2 = this.f8841n.mo7813d();
            }
            boolean z4 = this.f8845r;
            int i2 = this.f8836i;
            if (i2 == 5 || (z2 && i2 == 1)) {
                z3 = true;
            }
            boolean z5 = z4 | z3;
            this.f8845r = z5;
            return z5;
        }

        /* renamed from: c */
        public boolean mo7807c() {
            return this.f8830c;
        }

        /* renamed from: e */
        public void mo7808e(C2474z.C2475a c2475a) {
            this.f8832e.append(c2475a.f10514a, c2475a);
        }

        /* renamed from: f */
        public void mo7809f(C2474z.C2476b c2476b) {
            this.f8831d.append(c2476b.f10520d, c2476b);
        }

        /* renamed from: g */
        public void mo7810g() {
            this.f8838k = false;
            this.f8842o = false;
            this.f8841n.mo7812b();
        }

        /* renamed from: h */
        public void mo7811h(long j, int i, long j2) {
            this.f8836i = i;
            this.f8839l = j2;
            this.f8837j = j;
            if (!this.f8829b || i != 1) {
                if (!this.f8830c) {
                    return;
                }
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            }
            C2008a c2008a = this.f8840m;
            this.f8840m = this.f8841n;
            this.f8841n = c2008a;
            c2008a.mo7812b();
            this.f8835h = 0;
            this.f8838k = true;
        }
    }

    public C2005r(C1976e0 c1976e0, boolean z, boolean z2) {
        this.f8813a = c1976e0;
        this.f8814b = z;
        this.f8815c = z2;
    }

    @EnsuresNonNull({"output", "sampleReader"})
    /* renamed from: a */
    private void m9683a() {
        C2427f.m11769h(this.f8822j);
        C2458p0.m11962i(this.f8823k);
    }

    @RequiresNonNull({"output", "sampleReader"})
    /* renamed from: g */
    private void m9684g(long j, int i, int i2, long j2) {
        C2014w c2014w;
        if (!this.f8824l || this.f8823k.mo7807c()) {
            this.f8816d.mo7821b(i2);
            this.f8817e.mo7821b(i2);
            if (!this.f8824l) {
                if (this.f8816d.mo7822c() && this.f8817e.mo7822c()) {
                    ArrayList arrayList = new ArrayList();
                    C2014w c2014w2 = this.f8816d;
                    arrayList.add(Arrays.copyOf(c2014w2.f8931d, c2014w2.f8932e));
                    C2014w c2014w3 = this.f8817e;
                    arrayList.add(Arrays.copyOf(c2014w3.f8931d, c2014w3.f8932e));
                    C2014w c2014w4 = this.f8816d;
                    C2474z.C2476b m12096i = C2474z.m12096i(c2014w4.f8931d, 3, c2014w4.f8932e);
                    C2014w c2014w5 = this.f8817e;
                    C2474z.C2475a m12095h = C2474z.m12095h(c2014w5.f8931d, 3, c2014w5.f8932e);
                    this.f8822j.mo7626e(new C2503v0.C2505b().mo9064S(this.f8821i).mo9076e0("video/avc").mo9054I(C2440i.m11810a(m12096i.f10517a, m12096i.f10518b, m12096i.f10519c)).mo9081j0(m12096i.f10521e).mo9062Q(m12096i.f10522f).mo9072a0(m12096i.f10523g).mo9065T(arrayList).mo9050E());
                    this.f8824l = true;
                    this.f8823k.mo7809f(m12096i);
                    this.f8823k.mo7808e(m12095h);
                    this.f8816d.mo7823d();
                    c2014w = this.f8817e;
                }
            } else if (this.f8816d.mo7822c()) {
                C2014w c2014w6 = this.f8816d;
                this.f8823k.mo7809f(C2474z.m12096i(c2014w6.f8931d, 3, c2014w6.f8932e));
                c2014w = this.f8816d;
            } else if (this.f8817e.mo7822c()) {
                C2014w c2014w7 = this.f8817e;
                this.f8823k.mo7808e(C2474z.m12095h(c2014w7.f8931d, 3, c2014w7.f8932e));
                c2014w = this.f8817e;
            }
            c2014w.mo7823d();
        }
        if (this.f8818f.mo7821b(i2)) {
            C2014w c2014w8 = this.f8818f;
            this.f8827o.mo8863N(this.f8818f.f8931d, C2474z.m12098k(c2014w8.f8931d, c2014w8.f8932e));
            this.f8827o.mo8865P(4);
            this.f8813a.mo7776a(j2, this.f8827o);
        }
        if (this.f8823k.mo7806b(j, i, this.f8824l, this.f8826n)) {
            this.f8826n = false;
        }
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: h */
    private void m9685h(byte[] bArr, int i, int i2) {
        if (!this.f8824l || this.f8823k.mo7807c()) {
            this.f8816d.mo7820a(bArr, i, i2);
            this.f8817e.mo7820a(bArr, i, i2);
        }
        this.f8818f.mo7820a(bArr, i, i2);
        this.f8823k.mo7805a(bArr, i, i2);
    }

    @RequiresNonNull({"sampleReader"})
    /* renamed from: i */
    private void m9686i(long j, int i, long j2) {
        if (!this.f8824l || this.f8823k.mo7807c()) {
            this.f8816d.mo7824e(i);
            this.f8817e.mo7824e(i);
        }
        this.f8818f.mo7824e(i);
        this.f8823k.mo7811h(j, i, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: b */
    public void mo7778b(C2419b0 c2419b0) {
        m9683a();
        int mo8871e = c2419b0.mo8871e();
        int mo8872f = c2419b0.mo8872f();
        byte[] mo8870d = c2419b0.mo8870d();
        this.f8819g += c2419b0.mo8867a();
        this.f8822j.mo7624c(c2419b0, c2419b0.mo8867a());
        while (true) {
            int m12090c = C2474z.m12090c(mo8870d, mo8871e, mo8872f, this.f8820h);
            if (m12090c == mo8872f) {
                m9685h(mo8870d, mo8871e, mo8872f);
                return;
            }
            int m12093f = C2474z.m12093f(mo8870d, m12090c);
            int i = m12090c - mo8871e;
            if (i > 0) {
                m9685h(mo8870d, mo8871e, m12090c);
            }
            int i2 = mo8872f - m12090c;
            long j = this.f8819g - i2;
            m9684g(j, i2, i < 0 ? -i : 0, this.f8825m);
            m9686i(j, m12093f, this.f8825m);
            mo8871e = m12090c + 3;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: c */
    public void mo7779c() {
        this.f8819g = 0L;
        this.f8826n = false;
        C2474z.m12088a(this.f8820h);
        this.f8816d.mo7823d();
        this.f8817e.mo7823d();
        this.f8818f.mo7823d();
        C2007b c2007b = this.f8823k;
        if (c2007b != null) {
            c2007b.mo7810g();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: d */
    public void mo7780d() {
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: e */
    public void mo7781e(AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        c1991d.mo7789a();
        this.f8821i = c1991d.mo7790b();
        AbstractC1849b0 mo7663f = abstractC1944l.mo7663f(c1991d.mo7791c(), 2);
        this.f8822j = mo7663f;
        this.f8823k = new C2007b(mo7663f, this.f8814b, this.f8815c);
        this.f8813a.mo7777b(abstractC1944l, c1991d);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1999o
    /* renamed from: f */
    public void mo7782f(long j, int i) {
        this.f8825m = j;
        this.f8826n |= (i & 2) != 0;
    }
}
