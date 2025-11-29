package p006b.p021e.p024b.p025k;

import java.util.HashMap;
import p006b.p021e.p024b.C0964d;
import p006b.p021e.p024b.C0973i;
import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;

/* renamed from: b.e.b.k.h */
/* loaded from: classes.dex */
public class C0988h extends C0982e {

    /* renamed from: N0 */
    protected float f5287N0 = -1.0f;

    /* renamed from: O0 */
    protected int f5288O0 = -1;

    /* renamed from: P0 */
    protected int f5289P0 = -1;

    /* renamed from: Q0 */
    private C0979d f5290Q0 = this.f5145L;

    /* renamed from: R0 */
    private int f5291R0 = 0;

    /* renamed from: S0 */
    private int f5292S0 = 0;

    /* renamed from: T0 */
    private boolean f5293T0;

    /* renamed from: b.e.b.k.h$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0989a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5294a;

        static {
            int[] iArr = new int[C0979d.EnumC0981b.values().length];
            f5294a = iArr;
            try {
                iArr[C0979d.EnumC0981b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5294a[C0979d.EnumC0981b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5294a[C0979d.EnumC0981b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5294a[C0979d.EnumC0981b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5294a[C0979d.EnumC0981b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5294a[C0979d.EnumC0981b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5294a[C0979d.EnumC0981b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5294a[C0979d.EnumC0981b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5294a[C0979d.EnumC0981b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C0988h() {
        this.f5155T.clear();
        this.f5155T.add(this.f5290Q0);
        int length = this.f5154S.length;
        for (int i = 0; i < length; i++) {
            this.f5154S[i] = this.f5290Q0;
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: d1 */
    public void mo23198d1(C0964d c0964d, boolean z) {
        if (m23358L() == null) {
            return;
        }
        int m23459x = c0964d.m23459x(this.f5290Q0);
        if (this.f5291R0 == 1) {
            m23329Z0(m23459x);
            m23327a1(0);
            m23286z0(m23358L().m23289y());
            m23331Y0(0);
            return;
        }
        m23329Z0(0);
        m23327a1(m23459x);
        m23331Y0(m23358L().m23340U());
        m23286z0(0);
    }

    /* renamed from: e1 */
    public C0979d m23197e1() {
        return this.f5290Q0;
    }

    /* renamed from: f1 */
    public int m23196f1() {
        return this.f5291R0;
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: g */
    public void mo23195g(C0964d c0964d, boolean z) {
        C0985f c0985f = (C0985f) m23358L();
        if (c0985f == null) {
            return;
        }
        C0979d mo23183p = c0985f.mo23183p(C0979d.EnumC0981b.LEFT);
        C0979d mo23183p2 = c0985f.mo23183p(C0979d.EnumC0981b.RIGHT);
        C0982e c0982e = this.f5158W;
        boolean z2 = true;
        boolean z3 = c0982e != null && c0982e.f5157V[0] == C0982e.EnumC0984b.WRAP_CONTENT;
        if (this.f5291R0 == 0) {
            mo23183p = c0985f.mo23183p(C0979d.EnumC0981b.TOP);
            mo23183p2 = c0985f.mo23183p(C0979d.EnumC0981b.BOTTOM);
            C0982e c0982e2 = this.f5158W;
            if (c0982e2 == null || c0982e2.f5157V[1] != C0982e.EnumC0984b.WRAP_CONTENT) {
                z2 = false;
            }
            z3 = z2;
        }
        if (this.f5293T0 && this.f5290Q0.m23388n()) {
            C0973i m23466q = c0964d.m23466q(this.f5290Q0);
            c0964d.m23477f(m23466q, this.f5290Q0.m23397e());
            if (this.f5288O0 != -1) {
                if (z3) {
                    c0964d.m23475h(c0964d.m23466q(mo23183p2), m23466q, 0, 5);
                }
            } else if (this.f5289P0 != -1 && z3) {
                C0973i m23466q2 = c0964d.m23466q(mo23183p2);
                c0964d.m23475h(m23466q, c0964d.m23466q(mo23183p), 0, 5);
                c0964d.m23475h(m23466q2, m23466q, 0, 5);
            }
            this.f5293T0 = false;
        } else if (this.f5288O0 != -1) {
            C0973i m23466q3 = c0964d.m23466q(this.f5290Q0);
            c0964d.m23478e(m23466q3, c0964d.m23466q(mo23183p), this.f5288O0, 8);
            if (!z3) {
                return;
            }
            c0964d.m23475h(c0964d.m23466q(mo23183p2), m23466q3, 0, 5);
        } else if (this.f5289P0 == -1) {
            if (this.f5287N0 == -1.0f) {
                return;
            }
            c0964d.m23479d(C0964d.m23464s(c0964d, c0964d.m23466q(this.f5290Q0), c0964d.m23466q(mo23183p2), this.f5287N0));
        } else {
            C0973i m23466q4 = c0964d.m23466q(this.f5290Q0);
            C0973i m23466q5 = c0964d.m23466q(mo23183p2);
            c0964d.m23478e(m23466q4, m23466q5, -this.f5289P0, 8);
            if (!z3) {
                return;
            }
            c0964d.m23475h(m23466q4, c0964d.m23466q(mo23183p), 0, 5);
            c0964d.m23475h(m23466q5, m23466q4, 0, 5);
        }
    }

    /* renamed from: g1 */
    public int m23194g1() {
        return this.f5288O0;
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: h */
    public boolean mo23193h() {
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: h0 */
    public boolean mo23192h0() {
        return this.f5293T0;
    }

    /* renamed from: h1 */
    public int m23191h1() {
        return this.f5289P0;
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: i0 */
    public boolean mo23190i0() {
        return this.f5293T0;
    }

    /* renamed from: i1 */
    public float m23189i1() {
        return this.f5287N0;
    }

    /* renamed from: j1 */
    public void m23188j1(int i) {
        this.f5290Q0.m23382t(i);
        this.f5293T0 = true;
    }

    /* renamed from: k1 */
    public void m23187k1(int i) {
        if (i > -1) {
            this.f5287N0 = -1.0f;
            this.f5288O0 = i;
            this.f5289P0 = -1;
        }
    }

    /* renamed from: l1 */
    public void m23186l1(int i) {
        if (i > -1) {
            this.f5287N0 = -1.0f;
            this.f5288O0 = -1;
            this.f5289P0 = i;
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: m */
    public void mo23178m(C0982e c0982e, HashMap<C0982e, C0982e> hashMap) {
        super.mo23178m(c0982e, hashMap);
        C0988h c0988h = (C0988h) c0982e;
        this.f5287N0 = c0988h.f5287N0;
        this.f5288O0 = c0988h.f5288O0;
        this.f5289P0 = c0988h.f5289P0;
        m23184n1(c0988h.f5291R0);
    }

    /* renamed from: m1 */
    public void m23185m1(float f) {
        if (f > -1.0f) {
            this.f5287N0 = f;
            this.f5288O0 = -1;
            this.f5289P0 = -1;
        }
    }

    /* renamed from: n1 */
    public void m23184n1(int i) {
        if (this.f5291R0 == i) {
            return;
        }
        this.f5291R0 = i;
        this.f5155T.clear();
        this.f5290Q0 = this.f5291R0 == 1 ? this.f5143K : this.f5145L;
        this.f5155T.add(this.f5290Q0);
        int length = this.f5154S.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f5154S[i2] = this.f5290Q0;
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: p */
    public C0979d mo23183p(C0979d.EnumC0981b enumC0981b) {
        switch (C0989a.f5294a[enumC0981b.ordinal()]) {
            case 1:
            case 2:
                if (this.f5291R0 == 1) {
                    return this.f5290Q0;
                }
                break;
            case 3:
            case 4:
                if (this.f5291R0 == 0) {
                    return this.f5290Q0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(enumC0981b.name());
    }
}
