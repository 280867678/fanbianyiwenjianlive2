package p006b.p021e.p024b.p025k;

import java.util.HashMap;
import p006b.p021e.p024b.C0956d;
import p006b.p021e.p024b.C0965i;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;

/* renamed from: b.e.b.k.h */
/* loaded from: classes.dex */
public class C0980h extends C0974e {

    /* renamed from: N0 */
    protected float f5302N0 = -1.0f;

    /* renamed from: O0 */
    protected int f5303O0 = -1;

    /* renamed from: P0 */
    protected int f5304P0 = -1;

    /* renamed from: Q0 */
    private C0971d f5305Q0 = this.f5160L;

    /* renamed from: R0 */
    private int f5306R0 = 0;

    /* renamed from: S0 */
    private int f5307S0 = 0;

    /* renamed from: T0 */
    private boolean f5308T0;

    /* renamed from: b.e.b.k.h$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0981a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5309a;

        static {
            int[] iArr = new int[C0971d.EnumC0973b.values().length];
            f5309a = iArr;
            try {
                iArr[C0971d.EnumC0973b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5309a[C0971d.EnumC0973b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5309a[C0971d.EnumC0973b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5309a[C0971d.EnumC0973b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5309a[C0971d.EnumC0973b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5309a[C0971d.EnumC0973b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5309a[C0971d.EnumC0973b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5309a[C0971d.EnumC0973b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5309a[C0971d.EnumC0973b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C0980h() {
        this.f5170T.clear();
        this.f5170T.add(this.f5305Q0);
        int length = this.f5169S.length;
        for (int i = 0; i < length; i++) {
            this.f5169S[i] = this.f5305Q0;
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: d1 */
    public void mo22153d1(C0956d c0956d, boolean z) {
        if (m22313L() == null) {
            return;
        }
        int m22414x = c0956d.m22414x(this.f5305Q0);
        if (this.f5306R0 == 1) {
            m22284Z0(m22414x);
            m22282a1(0);
            m22241z0(m22313L().m22244y());
            m22286Y0(0);
            return;
        }
        m22284Z0(0);
        m22282a1(m22414x);
        m22286Y0(m22313L().m22295U());
        m22241z0(0);
    }

    /* renamed from: e1 */
    public C0971d m22152e1() {
        return this.f5305Q0;
    }

    /* renamed from: f1 */
    public int m22151f1() {
        return this.f5306R0;
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: g */
    public void mo22150g(C0956d c0956d, boolean z) {
        C0977f c0977f = (C0977f) m22313L();
        if (c0977f == null) {
            return;
        }
        C0971d mo22138p = c0977f.mo22138p(C0971d.EnumC0973b.LEFT);
        C0971d mo22138p2 = c0977f.mo22138p(C0971d.EnumC0973b.RIGHT);
        C0974e c0974e = this.f5173W;
        boolean z2 = true;
        boolean z3 = c0974e != null && c0974e.f5172V[0] == C0974e.EnumC0976b.WRAP_CONTENT;
        if (this.f5306R0 == 0) {
            mo22138p = c0977f.mo22138p(C0971d.EnumC0973b.TOP);
            mo22138p2 = c0977f.mo22138p(C0971d.EnumC0973b.BOTTOM);
            C0974e c0974e2 = this.f5173W;
            if (c0974e2 == null || c0974e2.f5172V[1] != C0974e.EnumC0976b.WRAP_CONTENT) {
                z2 = false;
            }
            z3 = z2;
        }
        if (this.f5308T0 && this.f5305Q0.m22343n()) {
            C0965i m22421q = c0956d.m22421q(this.f5305Q0);
            c0956d.m22432f(m22421q, this.f5305Q0.m22352e());
            if (this.f5303O0 != -1) {
                if (z3) {
                    c0956d.m22430h(c0956d.m22421q(mo22138p2), m22421q, 0, 5);
                }
            } else if (this.f5304P0 != -1 && z3) {
                C0965i m22421q2 = c0956d.m22421q(mo22138p2);
                c0956d.m22430h(m22421q, c0956d.m22421q(mo22138p), 0, 5);
                c0956d.m22430h(m22421q2, m22421q, 0, 5);
            }
            this.f5308T0 = false;
        } else if (this.f5303O0 != -1) {
            C0965i m22421q3 = c0956d.m22421q(this.f5305Q0);
            c0956d.m22433e(m22421q3, c0956d.m22421q(mo22138p), this.f5303O0, 8);
            if (!z3) {
                return;
            }
            c0956d.m22430h(c0956d.m22421q(mo22138p2), m22421q3, 0, 5);
        } else if (this.f5304P0 == -1) {
            if (this.f5302N0 == -1.0f) {
                return;
            }
            c0956d.m22434d(C0956d.m22419s(c0956d, c0956d.m22421q(this.f5305Q0), c0956d.m22421q(mo22138p2), this.f5302N0));
        } else {
            C0965i m22421q4 = c0956d.m22421q(this.f5305Q0);
            C0965i m22421q5 = c0956d.m22421q(mo22138p2);
            c0956d.m22433e(m22421q4, m22421q5, -this.f5304P0, 8);
            if (!z3) {
                return;
            }
            c0956d.m22430h(m22421q4, c0956d.m22421q(mo22138p), 0, 5);
            c0956d.m22430h(m22421q5, m22421q4, 0, 5);
        }
    }

    /* renamed from: g1 */
    public int m22149g1() {
        return this.f5303O0;
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: h */
    public boolean mo22148h() {
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: h0 */
    public boolean mo22147h0() {
        return this.f5308T0;
    }

    /* renamed from: h1 */
    public int m22146h1() {
        return this.f5304P0;
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: i0 */
    public boolean mo22145i0() {
        return this.f5308T0;
    }

    /* renamed from: i1 */
    public float m22144i1() {
        return this.f5302N0;
    }

    /* renamed from: j1 */
    public void m22143j1(int i) {
        this.f5305Q0.m22337t(i);
        this.f5308T0 = true;
    }

    /* renamed from: k1 */
    public void m22142k1(int i) {
        if (i > -1) {
            this.f5302N0 = -1.0f;
            this.f5303O0 = i;
            this.f5304P0 = -1;
        }
    }

    /* renamed from: l1 */
    public void m22141l1(int i) {
        if (i > -1) {
            this.f5302N0 = -1.0f;
            this.f5303O0 = -1;
            this.f5304P0 = i;
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: m */
    public void mo22133m(C0974e c0974e, HashMap<C0974e, C0974e> hashMap) {
        super.mo22133m(c0974e, hashMap);
        C0980h c0980h = (C0980h) c0974e;
        this.f5302N0 = c0980h.f5302N0;
        this.f5303O0 = c0980h.f5303O0;
        this.f5304P0 = c0980h.f5304P0;
        m22139n1(c0980h.f5306R0);
    }

    /* renamed from: m1 */
    public void m22140m1(float f) {
        if (f > -1.0f) {
            this.f5302N0 = f;
            this.f5303O0 = -1;
            this.f5304P0 = -1;
        }
    }

    /* renamed from: n1 */
    public void m22139n1(int i) {
        if (this.f5306R0 == i) {
            return;
        }
        this.f5306R0 = i;
        this.f5170T.clear();
        this.f5305Q0 = this.f5306R0 == 1 ? this.f5158K : this.f5160L;
        this.f5170T.add(this.f5305Q0);
        int length = this.f5169S.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f5169S[i2] = this.f5305Q0;
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: p */
    public C0971d mo22138p(C0971d.EnumC0973b enumC0973b) {
        switch (C0981a.f5309a[enumC0973b.ordinal()]) {
            case 1:
            case 2:
                if (this.f5306R0 == 1) {
                    return this.f5305Q0;
                }
                break;
            case 3:
            case 4:
                if (this.f5306R0 == 0) {
                    return this.f5305Q0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(enumC0973b.name());
    }
}
