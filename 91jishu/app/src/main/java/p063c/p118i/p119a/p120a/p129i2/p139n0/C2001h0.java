package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.taobao.sophix.PatchStatus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.n0.h0 */
/* loaded from: classes.dex */
public final class C2001h0 implements AbstractC1917j {

    /* renamed from: a */
    public static final AbstractC2038o f8663a = C1993e.f8627b;

    /* renamed from: b */
    private final int f8664b;

    /* renamed from: c */
    private final int f8665c;

    /* renamed from: d */
    private final List<C2467m0> f8666d;

    /* renamed from: e */
    private final C2437b0 f8667e;

    /* renamed from: f */
    private final SparseIntArray f8668f;

    /* renamed from: g */
    private final AbstractC2005i0.AbstractC2008c f8669g;

    /* renamed from: h */
    private final SparseArray<AbstractC2005i0> f8670h;

    /* renamed from: i */
    private final SparseBooleanArray f8671i;

    /* renamed from: j */
    private final SparseBooleanArray f8672j;

    /* renamed from: k */
    private final C1999g0 f8673k;

    /* renamed from: l */
    private C1996f0 f8674l;

    /* renamed from: m */
    private AbstractC1962l f8675m;

    /* renamed from: n */
    private int f8676n;

    /* renamed from: o */
    private boolean f8677o;

    /* renamed from: p */
    private boolean f8678p;

    /* renamed from: q */
    private boolean f8679q;

    /* renamed from: r */
    private AbstractC2005i0 f8680r;

    /* renamed from: s */
    private int f8681s;

    /* renamed from: t */
    private int f8682t;

    /* renamed from: c.i.a.a.i2.n0.h0$a */
    /* loaded from: classes.dex */
    public class C2002a implements AbstractC1990c0 {

        /* renamed from: a */
        private final C2435a0 f8683a = new C2435a0(new byte[4]);

        public C2002a() {
            C2001h0.this = r2;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1990c0
        /* renamed from: a */
        public void mo18965a(C2467m0 c2467m0, AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1990c0
        /* renamed from: b */
        public void mo18964b(C2437b0 c2437b0) {
            if (c2437b0.m17621D() == 0 && (c2437b0.m17621D() & 128) != 0) {
                c2437b0.m17608Q(6);
                int m17607a = c2437b0.m17607a() / 4;
                for (int i = 0; i < m17607a; i++) {
                    c2437b0.m17599i(this.f8683a, 4);
                    int m17636h = this.f8683a.m17636h(16);
                    this.f8683a.m17626r(3);
                    if (m17636h == 0) {
                        this.f8683a.m17626r(13);
                    } else {
                        int m17636h2 = this.f8683a.m17636h(13);
                        if (C2001h0.this.f8670h.get(m17636h2) == null) {
                            C2001h0.this.f8670h.put(m17636h2, new C1992d0(new C2003b(m17636h2)));
                            C2001h0.m19093j(C2001h0.this);
                        }
                    }
                }
                if (C2001h0.this.f8664b == 2) {
                    return;
                }
                C2001h0.this.f8670h.remove(0);
            }
        }
    }

    /* renamed from: c.i.a.a.i2.n0.h0$b */
    /* loaded from: classes.dex */
    private class C2003b implements AbstractC1990c0 {

        /* renamed from: a */
        private final C2435a0 f8685a = new C2435a0(new byte[5]);

        /* renamed from: b */
        private final SparseArray<AbstractC2005i0> f8686b = new SparseArray<>();

        /* renamed from: c */
        private final SparseIntArray f8687c = new SparseIntArray();

        /* renamed from: d */
        private final int f8688d;

        public C2003b(int i) {
            C2001h0.this = r2;
            this.f8688d = i;
        }

        /* renamed from: c */
        private AbstractC2005i0.C2007b m19077c(C2437b0 c2437b0, int i) {
            int m17603e = c2437b0.m17603e();
            int i2 = i + m17603e;
            String str = null;
            ArrayList arrayList = null;
            int i3 = -1;
            while (c2437b0.m17603e() < i2) {
                int m17621D = c2437b0.m17621D();
                int m17603e2 = c2437b0.m17603e() + c2437b0.m17621D();
                if (m17603e2 > i2) {
                    break;
                }
                if (m17621D == 5) {
                    long m17619F = c2437b0.m17619F();
                    if (m17619F != 1094921523) {
                        if (m17619F != 1161904947) {
                            if (m17619F != 1094921524) {
                                if (m17619F == 1212503619) {
                                    i3 = 36;
                                }
                            }
                            i3 = 172;
                        }
                        i3 = PatchStatus.CODE_LOAD_LIB_UNZIP;
                    }
                    i3 = 129;
                } else {
                    if (m17621D != 106) {
                        if (m17621D != 122) {
                            if (m17621D == 127) {
                                if (c2437b0.m17621D() != 21) {
                                }
                                i3 = 172;
                            } else if (m17621D == 123) {
                                i3 = 138;
                            } else if (m17621D == 10) {
                                str = c2437b0.m17624A(3).trim();
                            } else if (m17621D == 89) {
                                arrayList = new ArrayList();
                                while (c2437b0.m17603e() < m17603e2) {
                                    String trim = c2437b0.m17624A(3).trim();
                                    int m17621D2 = c2437b0.m17621D();
                                    byte[] bArr = new byte[4];
                                    c2437b0.m17598j(bArr, 0, 4);
                                    arrayList.add(new AbstractC2005i0.C2006a(trim, m17621D2, bArr));
                                }
                                i3 = 89;
                            } else if (m17621D == 111) {
                                i3 = 257;
                            }
                        }
                        i3 = PatchStatus.CODE_LOAD_LIB_UNZIP;
                    }
                    i3 = 129;
                }
                c2437b0.m17608Q(m17603e2 - c2437b0.m17603e());
            }
            c2437b0.m17609P(i2);
            return new AbstractC2005i0.C2007b(i3, str, arrayList, Arrays.copyOfRange(c2437b0.m17604d(), m17603e, i2));
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1990c0
        /* renamed from: a */
        public void mo18965a(C2467m0 c2467m0, AbstractC1962l abstractC1962l, AbstractC2005i0.C2009d c2009d) {
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1990c0
        /* renamed from: b */
        public void mo18964b(C2437b0 c2437b0) {
            C2467m0 c2467m0;
            if (c2437b0.m17621D() != 2) {
                return;
            }
            if (C2001h0.this.f8664b == 1 || C2001h0.this.f8664b == 2 || C2001h0.this.f8676n == 1) {
                c2467m0 = (C2467m0) C2001h0.this.f8666d.get(0);
            } else {
                c2467m0 = new C2467m0(((C2467m0) C2001h0.this.f8666d.get(0)).m17486c());
                C2001h0.this.f8666d.add(c2467m0);
            }
            if ((c2437b0.m17621D() & 128) == 0) {
                return;
            }
            c2437b0.m17608Q(1);
            int m17615J = c2437b0.m17615J();
            int i = 3;
            c2437b0.m17608Q(3);
            c2437b0.m17599i(this.f8685a, 2);
            this.f8685a.m17626r(3);
            int i2 = 13;
            C2001h0.this.f8682t = this.f8685a.m17636h(13);
            c2437b0.m17599i(this.f8685a, 2);
            int i3 = 4;
            this.f8685a.m17626r(4);
            c2437b0.m17608Q(this.f8685a.m17636h(12));
            if (C2001h0.this.f8664b == 2 && C2001h0.this.f8680r == null) {
                AbstractC2005i0.C2007b c2007b = new AbstractC2005i0.C2007b(21, null, null, C2476p0.f10477f);
                C2001h0 c2001h0 = C2001h0.this;
                c2001h0.f8680r = c2001h0.f8669g.mo19040a(21, c2007b);
                C2001h0.this.f8680r.mo18962a(c2467m0, C2001h0.this.f8675m, new AbstractC2005i0.C2009d(m17615J, 21, 8192));
            }
            this.f8686b.clear();
            this.f8687c.clear();
            int m17607a = c2437b0.m17607a();
            while (m17607a > 0) {
                c2437b0.m17599i(this.f8685a, 5);
                int m17636h = this.f8685a.m17636h(8);
                this.f8685a.m17626r(i);
                int m17636h2 = this.f8685a.m17636h(i2);
                this.f8685a.m17626r(i3);
                int m17636h3 = this.f8685a.m17636h(12);
                AbstractC2005i0.C2007b m19077c = m19077c(c2437b0, m17636h3);
                if (m17636h == 6 || m17636h == 5) {
                    m17636h = m19077c.f8706a;
                }
                m17607a -= m17636h3 + 5;
                int i4 = C2001h0.this.f8664b == 2 ? m17636h : m17636h2;
                if (!C2001h0.this.f8671i.get(i4)) {
                    AbstractC2005i0 mo19040a = (C2001h0.this.f8664b == 2 && m17636h == 21) ? C2001h0.this.f8680r : C2001h0.this.f8669g.mo19040a(m17636h, m19077c);
                    if (C2001h0.this.f8664b != 2 || m17636h2 < this.f8687c.get(i4, 8192)) {
                        this.f8687c.put(i4, m17636h2);
                        this.f8686b.put(i4, mo19040a);
                    }
                }
                i = 3;
                i3 = 4;
                i2 = 13;
            }
            int size = this.f8687c.size();
            for (int i5 = 0; i5 < size; i5++) {
                int keyAt = this.f8687c.keyAt(i5);
                int valueAt = this.f8687c.valueAt(i5);
                C2001h0.this.f8671i.put(keyAt, true);
                C2001h0.this.f8672j.put(valueAt, true);
                AbstractC2005i0 valueAt2 = this.f8686b.valueAt(i5);
                if (valueAt2 != null) {
                    if (valueAt2 != C2001h0.this.f8680r) {
                        valueAt2.mo18962a(c2467m0, C2001h0.this.f8675m, new AbstractC2005i0.C2009d(m17615J, keyAt, 8192));
                    }
                    C2001h0.this.f8670h.put(valueAt, valueAt2);
                }
            }
            if (C2001h0.this.f8664b != 2) {
                C2001h0.this.f8670h.remove(this.f8688d);
                C2001h0 c2001h02 = C2001h0.this;
                c2001h02.f8676n = c2001h02.f8664b == 1 ? 0 : C2001h0.this.f8676n - 1;
                if (C2001h0.this.f8676n != 0) {
                    return;
                }
                C2001h0.this.f8675m.mo11894o();
            } else if (C2001h0.this.f8677o) {
                return;
            } else {
                C2001h0.this.f8675m.mo11894o();
                C2001h0.this.f8676n = 0;
            }
            C2001h0.this.f8677o = true;
        }
    }

    public C2001h0() {
        this(0);
    }

    public C2001h0(int i) {
        this(1, i, 112800);
    }

    public C2001h0(int i, int i2, int i3) {
        this(i, new C2467m0(0L), new C2014l(i2), i3);
    }

    public C2001h0(int i, C2467m0 c2467m0, AbstractC2005i0.AbstractC2008c abstractC2008c) {
        this(i, c2467m0, abstractC2008c, 112800);
    }

    public C2001h0(int i, C2467m0 c2467m0, AbstractC2005i0.AbstractC2008c abstractC2008c, int i2) {
        this.f8669g = (AbstractC2005i0.AbstractC2008c) C2445f.m17560e(abstractC2008c);
        this.f8665c = i2;
        this.f8664b = i;
        if (i == 1 || i == 2) {
            this.f8666d = Collections.singletonList(c2467m0);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f8666d = arrayList;
            arrayList.add(c2467m0);
        }
        this.f8667e = new C2437b0(new byte[9400], 0);
        this.f8671i = new SparseBooleanArray();
        this.f8672j = new SparseBooleanArray();
        this.f8670h = new SparseArray<>();
        this.f8668f = new SparseIntArray();
        this.f8673k = new C1999g0(i2);
        this.f8682t = -1;
        m19079x();
    }

    /* renamed from: j */
    static /* synthetic */ int m19093j(C2001h0 c2001h0) {
        int i = c2001h0.f8676n;
        c2001h0.f8676n = i + 1;
        return i;
    }

    /* renamed from: t */
    private boolean m19083t(AbstractC1928k abstractC1928k) {
        byte[] m17604d = this.f8667e.m17604d();
        if (9400 - this.f8667e.m17603e() < 188) {
            int m17607a = this.f8667e.m17607a();
            if (m17607a > 0) {
                System.arraycopy(m17604d, this.f8667e.m17603e(), m17604d, 0, m17607a);
            }
            this.f8667e.m17611N(m17604d, m17607a);
        }
        while (this.f8667e.m17607a() < 188) {
            int m17602f = this.f8667e.m17602f();
            int read = abstractC1928k.read(m17604d, m17602f, 9400 - m17602f);
            if (read == -1) {
                return false;
            }
            this.f8667e.m17610O(m17602f + read);
        }
        return true;
    }

    /* renamed from: u */
    private int m19082u() {
        int m17603e = this.f8667e.m17603e();
        int m17602f = this.f8667e.m17602f();
        int m19063a = C2011j0.m19063a(this.f8667e.m17604d(), m17603e, m17602f);
        this.f8667e.m17609P(m19063a);
        int i = m19063a + 188;
        if (i > m17602f) {
            int i2 = this.f8681s + (m19063a - m17603e);
            this.f8681s = i2;
            if (this.f8664b == 2 && i2 > 376) {
                throw new C1852h1("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            this.f8681s = 0;
        }
        return i;
    }

    /* renamed from: v */
    public static /* synthetic */ AbstractC1917j[] m19081v() {
        return new AbstractC1917j[]{new C2001h0()};
    }

    /* renamed from: w */
    private void m19080w(long j) {
        AbstractC1962l abstractC1962l;
        AbstractC2060y c2062b;
        if (!this.f8678p) {
            this.f8678p = true;
            if (this.f8673k.m19107b() != -9223372036854775807L) {
                C1996f0 c1996f0 = new C1996f0(this.f8673k.m19106c(), this.f8673k.m19107b(), j, this.f8682t, this.f8665c);
                this.f8674l = c1996f0;
                abstractC1962l = this.f8675m;
                c2062b = c1996f0.m19582b();
            } else {
                abstractC1962l = this.f8675m;
                c2062b = new AbstractC2060y.C2062b(this.f8673k.m19107b());
            }
            abstractC1962l.mo11902i(c2062b);
        }
    }

    /* renamed from: x */
    private void m19079x() {
        this.f8671i.clear();
        this.f8670h.clear();
        SparseArray<AbstractC2005i0> mo19039b = this.f8669g.mo19039b();
        int size = mo19039b.size();
        for (int i = 0; i < size; i++) {
            this.f8670h.put(mo19039b.keyAt(i), mo19039b.valueAt(i));
        }
        this.f8670h.put(0, new C1992d0(new C2002a()));
        this.f8680r = null;
    }

    /* renamed from: y */
    private boolean m19078y(int i) {
        return this.f8664b == 2 || this.f8677o || !this.f8672j.get(i, false);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8675m = abstractC1962l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        C1996f0 c1996f0;
        C2445f.m17559f(this.f8664b != 2);
        int size = this.f8666d.size();
        for (int i = 0; i < size; i++) {
            C2467m0 c2467m0 = this.f8666d.get(i);
            if ((c2467m0.m17484e() == -9223372036854775807L) || (c2467m0.m17484e() != 0 && c2467m0.m17486c() != j2)) {
                c2467m0.m17482g();
                c2467m0.m17481h(j2);
            }
        }
        if (j2 != 0 && (c1996f0 = this.f8674l) != null) {
            c1996f0.m19576h(j2);
        }
        this.f8667e.m17613L(0);
        this.f8668f.clear();
        for (int i2 = 0; i2 < this.f8670h.size(); i2++) {
            this.f8670h.valueAt(i2).mo18960c();
        }
        this.f8681s = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        boolean z;
        byte[] m17604d = this.f8667e.m17604d();
        abstractC1928k.mo18889o(m17604d, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    z = true;
                    break;
                } else if (m17604d[(i2 * 188) + i] != 71) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            if (z) {
                abstractC1928k.mo18891l(i);
                return true;
            }
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        long mo18899b = abstractC1928k.mo18899b();
        if (this.f8677o) {
            if (((mo18899b == -1 || this.f8664b == 2) ? false : true) && !this.f8673k.m19105d()) {
                return this.f8673k.m19104e(abstractC1928k, c2059x, this.f8682t);
            }
            m19080w(mo18899b);
            if (this.f8679q) {
                this.f8679q = false;
                mo11860c(0L, 0L);
                if (abstractC1928k.getPosition() != 0) {
                    c2059x.f9027a = 0L;
                    return 1;
                }
            }
            C1996f0 c1996f0 = this.f8674l;
            if (c1996f0 != null && c1996f0.m19580d()) {
                return this.f8674l.m19581c(abstractC1928k, c2059x);
            }
        }
        if (!m19083t(abstractC1928k)) {
            return -1;
        }
        int m19082u = m19082u();
        int m17602f = this.f8667e.m17602f();
        if (m19082u > m17602f) {
            return 0;
        }
        int m17594n = this.f8667e.m17594n();
        if ((8388608 & m17594n) == 0) {
            int i = ((4194304 & m17594n) != 0 ? 1 : 0) | 0;
            int i2 = (2096896 & m17594n) >> 8;
            boolean z = (m17594n & 32) != 0;
            AbstractC2005i0 abstractC2005i0 = (m17594n & 16) != 0 ? this.f8670h.get(i2) : null;
            if (abstractC2005i0 != null) {
                if (this.f8664b != 2) {
                    int i3 = m17594n & 15;
                    int i4 = this.f8668f.get(i2, i3 - 1);
                    this.f8668f.put(i2, i3);
                    if (i4 != i3) {
                        if (i3 != ((i4 + 1) & 15)) {
                            abstractC2005i0.mo18960c();
                        }
                    }
                }
                if (z) {
                    int m17621D = this.f8667e.m17621D();
                    i |= (this.f8667e.m17621D() & 64) != 0 ? 2 : 0;
                    this.f8667e.m17608Q(m17621D - 1);
                }
                boolean z2 = this.f8677o;
                if (m19078y(i2)) {
                    this.f8667e.m17610O(m19082u);
                    abstractC2005i0.mo18961b(this.f8667e, i);
                    this.f8667e.m17610O(m17602f);
                }
                if (this.f8664b != 2 && !z2 && this.f8677o && mo18899b != -1) {
                    this.f8679q = true;
                }
            }
        }
        this.f8667e.m17609P(m19082u);
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
