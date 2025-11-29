package p006b.p021e.p024b.p025k;

import java.util.HashMap;
import p006b.p021e.p024b.C0938d;
import p006b.p021e.p024b.C0947i;
import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;

/* renamed from: b.e.b.k.h */
/* loaded from: classes.dex */
public class C0962h extends C0956e {

    /* renamed from: N0 */
    protected float f5296N0 = -1.0f;

    /* renamed from: O0 */
    protected int f5297O0 = -1;

    /* renamed from: P0 */
    protected int f5298P0 = -1;

    /* renamed from: Q0 */
    private C0953d f5299Q0 = this.f5154L;

    /* renamed from: R0 */
    private int f5300R0 = 0;

    /* renamed from: S0 */
    private int f5301S0 = 0;

    /* renamed from: T0 */
    private boolean f5302T0;

    /* renamed from: b.e.b.k.h$a */
    /* loaded from: classes.dex */
    static /* synthetic */ class C0963a {

        /* renamed from: a */
        static final /* synthetic */ int[] f5303a;

        static {
            int[] iArr = new int[C0953d.EnumC0955b.values().length];
            f5303a = iArr;
            try {
                iArr[C0953d.EnumC0955b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5303a[C0953d.EnumC0955b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5303a[C0953d.EnumC0955b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5303a[C0953d.EnumC0955b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5303a[C0953d.EnumC0955b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5303a[C0953d.EnumC0955b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5303a[C0953d.EnumC0955b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5303a[C0953d.EnumC0955b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5303a[C0953d.EnumC0955b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public C0962h() {
        this.f5164T.clear();
        this.f5164T.add(this.f5299Q0);
        int length = this.f5163S.length;
        for (int i = 0; i < length; i++) {
            this.f5163S[i] = this.f5299Q0;
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: d1 */
    public void mo5633d1(C0938d c0938d, boolean z) {
        if (mo5597L() == null) {
            return;
        }
        int mo5514x = c0938d.mo5514x(this.f5299Q0);
        if (this.f5300R0 == 1) {
            mo5626Z0(mo5514x);
            mo5628a1(0);
            mo5671z0(mo5597L().mo5668y());
            mo5624Y0(0);
            return;
        }
        mo5626Z0(0);
        mo5628a1(mo5514x);
        mo5624Y0(mo5597L().mo5615U());
        mo5671z0(0);
    }

    /* renamed from: e1 */
    public C0953d mo5726e1() {
        return this.f5299Q0;
    }

    /* renamed from: f1 */
    public int mo5727f1() {
        return this.f5300R0;
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: g */
    public void mo5537g(C0938d c0938d, boolean z) {
        C0959f c0959f = (C0959f) mo5597L();
        if (c0959f == null) {
            return;
        }
        C0953d mo5650p = c0959f.mo5650p(C0953d.EnumC0955b.LEFT);
        C0953d mo5650p2 = c0959f.mo5650p(C0953d.EnumC0955b.RIGHT);
        C0956e c0956e = this.f5167W;
        boolean z2 = true;
        boolean z3 = c0956e != null && c0956e.f5166V[0] == C0956e.EnumC0958b.WRAP_CONTENT;
        if (this.f5300R0 == 0) {
            mo5650p = c0959f.mo5650p(C0953d.EnumC0955b.TOP);
            mo5650p2 = c0959f.mo5650p(C0953d.EnumC0955b.BOTTOM);
            C0956e c0956e2 = this.f5167W;
            if (c0956e2 == null || c0956e2.f5166V[1] != C0956e.EnumC0958b.WRAP_CONTENT) {
                z2 = false;
            }
            z3 = z2;
        }
        if (this.f5302T0 && this.f5299Q0.mo5566n()) {
            C0947i mo5510q = c0938d.mo5510q(this.f5299Q0);
            c0938d.mo5501f(mo5510q, this.f5299Q0.mo5557e());
            if (this.f5297O0 != -1) {
                if (z3) {
                    c0938d.mo5503h(c0938d.mo5510q(mo5650p2), mo5510q, 0, 5);
                }
            } else if (this.f5298P0 != -1 && z3) {
                C0947i mo5510q2 = c0938d.mo5510q(mo5650p2);
                c0938d.mo5503h(mo5510q, c0938d.mo5510q(mo5650p), 0, 5);
                c0938d.mo5503h(mo5510q2, mo5510q, 0, 5);
            }
            this.f5302T0 = false;
        } else if (this.f5297O0 != -1) {
            C0947i mo5510q3 = c0938d.mo5510q(this.f5299Q0);
            c0938d.mo5500e(mo5510q3, c0938d.mo5510q(mo5650p), this.f5297O0, 8);
            if (!z3) {
                return;
            }
            c0938d.mo5503h(c0938d.mo5510q(mo5650p2), mo5510q3, 0, 5);
        } else if (this.f5298P0 == -1) {
            if (this.f5296N0 == -1.0f) {
                return;
            }
            c0938d.mo5499d(C0938d.m5290s(c0938d, c0938d.mo5510q(this.f5299Q0), c0938d.mo5510q(mo5650p2), this.f5296N0));
        } else {
            C0947i mo5510q4 = c0938d.mo5510q(this.f5299Q0);
            C0947i mo5510q5 = c0938d.mo5510q(mo5650p2);
            c0938d.mo5500e(mo5510q4, mo5510q5, -this.f5298P0, 8);
            if (!z3) {
                return;
            }
            c0938d.mo5503h(mo5510q4, c0938d.mo5510q(mo5650p), 0, 5);
            c0938d.mo5503h(mo5510q5, mo5510q4, 0, 5);
        }
    }

    /* renamed from: g1 */
    public int mo5728g1() {
        return this.f5297O0;
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: h */
    public boolean mo5539h() {
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: h0 */
    public boolean mo5540h0() {
        return this.f5302T0;
    }

    /* renamed from: h1 */
    public int mo5729h1() {
        return this.f5298P0;
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: i0 */
    public boolean mo5542i0() {
        return this.f5302T0;
    }

    /* renamed from: i1 */
    public float mo5730i1() {
        return this.f5296N0;
    }

    /* renamed from: j1 */
    public void mo5731j1(int i) {
        this.f5299Q0.mo5572t(i);
        this.f5302T0 = true;
    }

    /* renamed from: k1 */
    public void mo5732k1(int i) {
        if (i > -1) {
            this.f5296N0 = -1.0f;
            this.f5297O0 = i;
            this.f5298P0 = -1;
        }
    }

    /* renamed from: l1 */
    public void mo5733l1(int i) {
        if (i > -1) {
            this.f5296N0 = -1.0f;
            this.f5297O0 = -1;
            this.f5298P0 = i;
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: m */
    public void mo5547m(C0956e c0956e, HashMap<C0956e, C0956e> hashMap) {
        super.mo5547m(c0956e, hashMap);
        C0962h c0962h = (C0962h) c0956e;
        this.f5296N0 = c0962h.f5296N0;
        this.f5297O0 = c0962h.f5297O0;
        this.f5298P0 = c0962h.f5298P0;
        mo5735n1(c0962h.f5300R0);
    }

    /* renamed from: m1 */
    public void mo5734m1(float f) {
        if (f > -1.0f) {
            this.f5296N0 = f;
            this.f5297O0 = -1;
            this.f5298P0 = -1;
        }
    }

    /* renamed from: n1 */
    public void mo5735n1(int i) {
        if (this.f5300R0 == i) {
            return;
        }
        this.f5300R0 = i;
        this.f5164T.clear();
        this.f5299Q0 = this.f5300R0 == 1 ? this.f5152K : this.f5154L;
        this.f5164T.add(this.f5299Q0);
        int length = this.f5163S.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f5163S[i2] = this.f5299Q0;
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: p */
    public C0953d mo5650p(C0953d.EnumC0955b enumC0955b) {
        switch (C0963a.f5303a[enumC0955b.ordinal()]) {
            case 1:
            case 2:
                if (this.f5300R0 == 1) {
                    return this.f5299Q0;
                }
                break;
            case 3:
            case 4:
                if (this.f5300R0 == 0) {
                    return this.f5299Q0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(enumC0955b.name());
    }
}
