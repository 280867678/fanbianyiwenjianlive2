package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.taobao.sophix.PatchStatus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.n0.h0 */
/* loaded from: classes.dex */
public final class C1983h0 implements AbstractC1899j {

    /* renamed from: a */
    public static final AbstractC2020o f8657a = C1975e.f8621b;

    /* renamed from: b */
    private final int f8658b;

    /* renamed from: c */
    private final int f8659c;

    /* renamed from: d */
    private final List<C2449m0> f8660d;

    /* renamed from: e */
    private final C2419b0 f8661e;

    /* renamed from: f */
    private final SparseIntArray f8662f;

    /* renamed from: g */
    private final AbstractC1987i0.AbstractC1990c f8663g;

    /* renamed from: h */
    private final SparseArray<AbstractC1987i0> f8664h;

    /* renamed from: i */
    private final SparseBooleanArray f8665i;

    /* renamed from: j */
    private final SparseBooleanArray f8666j;

    /* renamed from: k */
    private final C1981g0 f8667k;

    /* renamed from: l */
    private C1978f0 f8668l;

    /* renamed from: m */
    private AbstractC1944l f8669m;

    /* renamed from: n */
    private int f8670n;

    /* renamed from: o */
    private boolean f8671o;

    /* renamed from: p */
    private boolean f8672p;

    /* renamed from: q */
    private boolean f8673q;

    /* renamed from: r */
    private AbstractC1987i0 f8674r;

    /* renamed from: s */
    private int f8675s;

    /* renamed from: t */
    private int f8676t;

    /* renamed from: c.i.a.a.i2.n0.h0$a */
    /* loaded from: classes.dex */
    public class C1984a implements AbstractC1972c0 {

        /* renamed from: a */
        private final C2417a0 f8677a = new C2417a0(new byte[4]);

        public C1984a() {
            C1983h0.this = r2;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1972c0
        /* renamed from: a */
        public void mo7771a(C2449m0 c2449m0, AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1972c0
        /* renamed from: b */
        public void mo7772b(C2419b0 c2419b0) {
            if (c2419b0.mo8853D() == 0 && (c2419b0.mo8853D() & 128) != 0) {
                c2419b0.mo8866Q(6);
                int mo8867a = c2419b0.mo8867a() / 4;
                for (int i = 0; i < mo8867a; i++) {
                    c2419b0.mo8875i(this.f8677a, 4);
                    int mo8837h = this.f8677a.mo8837h(16);
                    this.f8677a.mo8847r(3);
                    if (mo8837h == 0) {
                        this.f8677a.mo8847r(13);
                    } else {
                        int mo8837h2 = this.f8677a.mo8837h(13);
                        if (C1983h0.this.f8664h.get(mo8837h2) == null) {
                            C1983h0.this.f8664h.put(mo8837h2, new C1974d0(new C1985b(mo8837h2)));
                            C1983h0.m9556j(C1983h0.this);
                        }
                    }
                }
                if (C1983h0.this.f8658b == 2) {
                    return;
                }
                C1983h0.this.f8664h.remove(0);
            }
        }
    }

    /* renamed from: c.i.a.a.i2.n0.h0$b */
    /* loaded from: classes.dex */
    private class C1985b implements AbstractC1972c0 {

        /* renamed from: a */
        private final C2417a0 f8679a = new C2417a0(new byte[5]);

        /* renamed from: b */
        private final SparseArray<AbstractC1987i0> f8680b = new SparseArray<>();

        /* renamed from: c */
        private final SparseIntArray f8681c = new SparseIntArray();

        /* renamed from: d */
        private final int f8682d;

        public C1985b(int i) {
            C1983h0.this = r2;
            this.f8682d = i;
        }

        /* renamed from: c */
        private AbstractC1987i0.C1989b m9578c(C2419b0 c2419b0, int i) {
            int mo8871e = c2419b0.mo8871e();
            int i2 = i + mo8871e;
            String str = null;
            ArrayList arrayList = null;
            int i3 = -1;
            while (c2419b0.mo8871e() < i2) {
                int mo8853D = c2419b0.mo8853D();
                int mo8871e2 = c2419b0.mo8871e() + c2419b0.mo8853D();
                if (mo8871e2 > i2) {
                    break;
                }
                if (mo8853D == 5) {
                    long mo8855F = c2419b0.mo8855F();
                    if (mo8855F != 1094921523) {
                        if (mo8855F != 1161904947) {
                            if (mo8855F != 1094921524) {
                                if (mo8855F == 1212503619) {
                                    i3 = 36;
                                }
                            }
                            i3 = 172;
                        }
                        i3 = PatchStatus.CODE_LOAD_LIB_UNZIP;
                    }
                    i3 = 129;
                } else {
                    if (mo8853D != 106) {
                        if (mo8853D != 122) {
                            if (mo8853D == 127) {
                                if (c2419b0.mo8853D() != 21) {
                                }
                                i3 = 172;
                            } else if (mo8853D == 123) {
                                i3 = 138;
                            } else if (mo8853D == 10) {
                                str = c2419b0.mo8850A(3).trim();
                            } else if (mo8853D == 89) {
                                arrayList = new ArrayList();
                                while (c2419b0.mo8871e() < mo8871e2) {
                                    String trim = c2419b0.mo8850A(3).trim();
                                    int mo8853D2 = c2419b0.mo8853D();
                                    byte[] bArr = new byte[4];
                                    c2419b0.mo8876j(bArr, 0, 4);
                                    arrayList.add(new AbstractC1987i0.C1988a(trim, mo8853D2, bArr));
                                }
                                i3 = 89;
                            } else if (mo8853D == 111) {
                                i3 = 257;
                            }
                        }
                        i3 = PatchStatus.CODE_LOAD_LIB_UNZIP;
                    }
                    i3 = 129;
                }
                c2419b0.mo8866Q(mo8871e2 - c2419b0.mo8871e());
            }
            c2419b0.mo8865P(i2);
            return new AbstractC1987i0.C1989b(i3, str, arrayList, Arrays.copyOfRange(c2419b0.mo8870d(), mo8871e, i2));
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1972c0
        /* renamed from: a */
        public void mo7771a(C2449m0 c2449m0, AbstractC1944l abstractC1944l, AbstractC1987i0.C1991d c1991d) {
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1972c0
        /* renamed from: b */
        public void mo7772b(C2419b0 c2419b0) {
            C2449m0 c2449m0;
            if (c2419b0.mo8853D() != 2) {
                return;
            }
            if (C1983h0.this.f8658b == 1 || C1983h0.this.f8658b == 2 || C1983h0.this.f8670n == 1) {
                c2449m0 = (C2449m0) C1983h0.this.f8660d.get(0);
            } else {
                c2449m0 = new C2449m0(((C2449m0) C1983h0.this.f8660d.get(0)).mo8957c());
                C1983h0.this.f8660d.add(c2449m0);
            }
            if ((c2419b0.mo8853D() & 128) == 0) {
                return;
            }
            c2419b0.mo8866Q(1);
            int mo8859J = c2419b0.mo8859J();
            int i = 3;
            c2419b0.mo8866Q(3);
            c2419b0.mo8875i(this.f8679a, 2);
            this.f8679a.mo8847r(3);
            int i2 = 13;
            C1983h0.this.f8676t = this.f8679a.mo8837h(13);
            c2419b0.mo8875i(this.f8679a, 2);
            int i3 = 4;
            this.f8679a.mo8847r(4);
            c2419b0.mo8866Q(this.f8679a.mo8837h(12));
            if (C1983h0.this.f8658b == 2 && C1983h0.this.f8674r == null) {
                AbstractC1987i0.C1989b c1989b = new AbstractC1987i0.C1989b(21, null, null, C2458p0.f10471f);
                C1983h0 c1983h0 = C1983h0.this;
                c1983h0.f8674r = c1983h0.f8663g.mo7787a(21, c1989b);
                C1983h0.this.f8674r.mo7773a(c2449m0, C1983h0.this.f8669m, new AbstractC1987i0.C1991d(mo8859J, 21, 8192));
            }
            this.f8680b.clear();
            this.f8681c.clear();
            int mo8867a = c2419b0.mo8867a();
            while (mo8867a > 0) {
                c2419b0.mo8875i(this.f8679a, 5);
                int mo8837h = this.f8679a.mo8837h(8);
                this.f8679a.mo8847r(i);
                int mo8837h2 = this.f8679a.mo8837h(i2);
                this.f8679a.mo8847r(i3);
                int mo8837h3 = this.f8679a.mo8837h(12);
                AbstractC1987i0.C1989b m9578c = m9578c(c2419b0, mo8837h3);
                if (mo8837h == 6 || mo8837h == 5) {
                    mo8837h = m9578c.f8700a;
                }
                mo8867a -= mo8837h3 + 5;
                int i4 = C1983h0.this.f8658b == 2 ? mo8837h : mo8837h2;
                if (!C1983h0.this.f8665i.get(i4)) {
                    AbstractC1987i0 mo7787a = (C1983h0.this.f8658b == 2 && mo8837h == 21) ? C1983h0.this.f8674r : C1983h0.this.f8663g.mo7787a(mo8837h, m9578c);
                    if (C1983h0.this.f8658b != 2 || mo8837h2 < this.f8681c.get(i4, 8192)) {
                        this.f8681c.put(i4, mo8837h2);
                        this.f8680b.put(i4, mo7787a);
                    }
                }
                i = 3;
                i3 = 4;
                i2 = 13;
            }
            int size = this.f8681c.size();
            for (int i5 = 0; i5 < size; i5++) {
                int keyAt = this.f8681c.keyAt(i5);
                int valueAt = this.f8681c.valueAt(i5);
                C1983h0.this.f8665i.put(keyAt, true);
                C1983h0.this.f8666j.put(valueAt, true);
                AbstractC1987i0 valueAt2 = this.f8680b.valueAt(i5);
                if (valueAt2 != null) {
                    if (valueAt2 != C1983h0.this.f8674r) {
                        valueAt2.mo7773a(c2449m0, C1983h0.this.f8669m, new AbstractC1987i0.C1991d(mo8859J, keyAt, 8192));
                    }
                    C1983h0.this.f8664h.put(valueAt, valueAt2);
                }
            }
            if (C1983h0.this.f8658b != 2) {
                C1983h0.this.f8664h.remove(this.f8682d);
                C1983h0 c1983h02 = C1983h0.this;
                c1983h02.f8670n = c1983h02.f8658b == 1 ? 0 : C1983h0.this.f8670n - 1;
                if (C1983h0.this.f8670n != 0) {
                    return;
                }
                C1983h0.this.f8669m.mo7665o();
            } else if (C1983h0.this.f8671o) {
                return;
            } else {
                C1983h0.this.f8669m.mo7665o();
                C1983h0.this.f8670n = 0;
            }
            C1983h0.this.f8671o = true;
        }
    }

    public C1983h0() {
        this(0);
    }

    public C1983h0(int i) {
        this(1, i, 112800);
    }

    public C1983h0(int i, int i2, int i3) {
        this(i, new C2449m0(0L), new C1996l(i2), i3);
    }

    public C1983h0(int i, C2449m0 c2449m0, AbstractC1987i0.AbstractC1990c abstractC1990c) {
        this(i, c2449m0, abstractC1990c, 112800);
    }

    public C1983h0(int i, C2449m0 c2449m0, AbstractC1987i0.AbstractC1990c abstractC1990c, int i2) {
        this.f8663g = (AbstractC1987i0.AbstractC1990c) C2427f.m11766e(abstractC1990c);
        this.f8659c = i2;
        this.f8658b = i;
        if (i == 1 || i == 2) {
            this.f8660d = Collections.singletonList(c2449m0);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f8660d = arrayList;
            arrayList.add(c2449m0);
        }
        this.f8661e = new C2419b0(new byte[9400], 0);
        this.f8665i = new SparseBooleanArray();
        this.f8666j = new SparseBooleanArray();
        this.f8664h = new SparseArray<>();
        this.f8662f = new SparseIntArray();
        this.f8667k = new C1981g0(i2);
        this.f8676t = -1;
        m9570x();
    }

    /* renamed from: j */
    static /* synthetic */ int m9556j(C1983h0 c1983h0) {
        int i = c1983h0.f8670n;
        c1983h0.f8670n = i + 1;
        return i;
    }

    /* renamed from: t */
    private boolean m9566t(AbstractC1910k abstractC1910k) {
        byte[] mo8870d = this.f8661e.mo8870d();
        if (9400 - this.f8661e.mo8871e() < 188) {
            int mo8867a = this.f8661e.mo8867a();
            if (mo8867a > 0) {
                System.arraycopy(mo8870d, this.f8661e.mo8871e(), mo8870d, 0, mo8867a);
            }
            this.f8661e.mo8863N(mo8870d, mo8867a);
        }
        while (this.f8661e.mo8867a() < 188) {
            int mo8872f = this.f8661e.mo8872f();
            int read = abstractC1910k.read(mo8870d, mo8872f, 9400 - mo8872f);
            if (read == -1) {
                return false;
            }
            this.f8661e.mo8864O(mo8872f + read);
        }
        return true;
    }

    /* renamed from: u */
    private int m9567u() {
        int mo8871e = this.f8661e.mo8871e();
        int mo8872f = this.f8661e.mo8872f();
        int m9608a = C1993j0.m9608a(this.f8661e.mo8870d(), mo8871e, mo8872f);
        this.f8661e.mo8865P(m9608a);
        int i = m9608a + 188;
        if (i > mo8872f) {
            int i2 = this.f8675s + (m9608a - mo8871e);
            this.f8675s = i2;
            if (this.f8658b == 2 && i2 > 376) {
                throw new C1834h1("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            this.f8675s = 0;
        }
        return i;
    }

    /* renamed from: v */
    public static /* synthetic */ AbstractC1899j[] m9568v() {
        return new AbstractC1899j[]{new C1983h0()};
    }

    /* renamed from: w */
    private void m9569w(long j) {
        AbstractC1944l abstractC1944l;
        AbstractC2042y c2044b;
        if (!this.f8672p) {
            this.f8672p = true;
            if (this.f8667k.mo7783b() != -9223372036854775807L) {
                C1978f0 c1978f0 = new C1978f0(this.f8667k.mo7784c(), this.f8667k.mo7783b(), j, this.f8676t, this.f8659c);
                this.f8668l = c1978f0;
                abstractC1944l = this.f8669m;
                c2044b = c1978f0.mo7607b();
            } else {
                abstractC1944l = this.f8669m;
                c2044b = new AbstractC2042y.C2044b(this.f8667k.mo7783b());
            }
            abstractC1944l.mo7664i(c2044b);
        }
    }

    /* renamed from: x */
    private void m9570x() {
        this.f8665i.clear();
        this.f8664h.clear();
        SparseArray<AbstractC1987i0> mo7788b = this.f8663g.mo7788b();
        int size = mo7788b.size();
        for (int i = 0; i < size; i++) {
            this.f8664h.put(mo7788b.keyAt(i), mo7788b.valueAt(i));
        }
        this.f8664h.put(0, new C1974d0(new C1984a()));
        this.f8674r = null;
    }

    /* renamed from: y */
    private boolean m9571y(int i) {
        return this.f8658b == 2 || this.f8671o || !this.f8666j.get(i, false);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8669m = abstractC1944l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        C1978f0 c1978f0;
        C2427f.m11767f(this.f8658b != 2);
        int size = this.f8660d.size();
        for (int i = 0; i < size; i++) {
            C2449m0 c2449m0 = this.f8660d.get(i);
            if ((c2449m0.mo8959e() == -9223372036854775807L) || (c2449m0.mo8959e() != 0 && c2449m0.mo8957c() != j2)) {
                c2449m0.mo8960g();
                c2449m0.mo8961h(j2);
            }
        }
        if (j2 != 0 && (c1978f0 = this.f8668l) != null) {
            c1978f0.mo7613h(j2);
        }
        this.f8661e.mo8861L(0);
        this.f8662f.clear();
        for (int i2 = 0; i2 < this.f8664h.size(); i2++) {
            this.f8664h.valueAt(i2).mo7775c();
        }
        this.f8675s = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        boolean z;
        byte[] mo8870d = this.f8661e.mo8870d();
        abstractC1910k.mo7653o(mo8870d, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    z = true;
                    break;
                } else if (mo8870d[(i2 * 188) + i] != 71) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            if (z) {
                abstractC1910k.mo7651l(i);
                return true;
            }
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        long mo7642b = abstractC1910k.mo7642b();
        if (this.f8671o) {
            if (((mo7642b == -1 || this.f8658b == 2) ? false : true) && !this.f8667k.mo7785d()) {
                return this.f8667k.mo7786e(abstractC1910k, c2041x, this.f8676t);
            }
            m9569w(mo7642b);
            if (this.f8673q) {
                this.f8673q = false;
                mo7637c(0L, 0L);
                if (abstractC1910k.getPosition() != 0) {
                    c2041x.f9021a = 0L;
                    return 1;
                }
            }
            C1978f0 c1978f0 = this.f8668l;
            if (c1978f0 != null && c1978f0.mo7609d()) {
                return this.f8668l.mo7608c(abstractC1910k, c2041x);
            }
        }
        if (!m9566t(abstractC1910k)) {
            return -1;
        }
        int m9567u = m9567u();
        int mo8872f = this.f8661e.mo8872f();
        if (m9567u > mo8872f) {
            return 0;
        }
        int mo8880n = this.f8661e.mo8880n();
        if ((8388608 & mo8880n) == 0) {
            int i = ((4194304 & mo8880n) != 0 ? 1 : 0) | 0;
            int i2 = (2096896 & mo8880n) >> 8;
            boolean z = (mo8880n & 32) != 0;
            AbstractC1987i0 abstractC1987i0 = (mo8880n & 16) != 0 ? this.f8664h.get(i2) : null;
            if (abstractC1987i0 != null) {
                if (this.f8658b != 2) {
                    int i3 = mo8880n & 15;
                    int i4 = this.f8662f.get(i2, i3 - 1);
                    this.f8662f.put(i2, i3);
                    if (i4 != i3) {
                        if (i3 != ((i4 + 1) & 15)) {
                            abstractC1987i0.mo7775c();
                        }
                    }
                }
                if (z) {
                    int mo8853D = this.f8661e.mo8853D();
                    i |= (this.f8661e.mo8853D() & 64) != 0 ? 2 : 0;
                    this.f8661e.mo8866Q(mo8853D - 1);
                }
                boolean z2 = this.f8671o;
                if (m9571y(i2)) {
                    this.f8661e.mo8864O(m9567u);
                    abstractC1987i0.mo7774b(this.f8661e, i);
                    this.f8661e.mo8864O(mo8872f);
                }
                if (this.f8658b != 2 && !z2 && this.f8671o && mo7642b != -1) {
                    this.f8673q = true;
                }
            }
        }
        this.f8661e.mo8865P(m9567u);
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
