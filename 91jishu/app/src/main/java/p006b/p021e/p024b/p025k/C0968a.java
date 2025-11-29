package p006b.p021e.p024b.p025k;

import java.util.HashMap;
import p006b.p021e.p024b.C0956d;
import p006b.p021e.p024b.C0965i;
import p006b.p021e.p024b.p025k.C0971d;
import p006b.p021e.p024b.p025k.C0974e;

/* renamed from: b.e.b.k.a */
/* loaded from: classes.dex */
public class C0968a extends C0983j {

    /* renamed from: P0 */
    private int f5101P0 = 0;

    /* renamed from: Q0 */
    private boolean f5102Q0 = true;

    /* renamed from: R0 */
    private int f5103R0 = 0;

    /* renamed from: S0 */
    boolean f5104S0 = false;

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: g */
    public void mo22150g(C0956d c0956d, boolean z) {
        Object[] objArr;
        boolean z2;
        C0965i c0965i;
        C0971d c0971d;
        int i;
        int i2;
        int i3;
        C0965i c0965i2;
        int i4;
        C0971d[] c0971dArr = this.f5169S;
        c0971dArr[0] = this.f5158K;
        c0971dArr[2] = this.f5160L;
        c0971dArr[1] = this.f5162M;
        c0971dArr[3] = this.f5164N;
        int i5 = 0;
        while (true) {
            objArr = this.f5169S;
            if (i5 >= objArr.length) {
                break;
            }
            objArr[i5].f5135i = c0956d.m22421q(objArr[i5]);
            i5++;
        }
        int i6 = this.f5101P0;
        if (i6 < 0 || i6 >= 4) {
            return;
        }
        C0971d c0971d2 = objArr[i6];
        if (!this.f5104S0) {
            m22370g1();
        }
        if (this.f5104S0) {
            this.f5104S0 = false;
            int i7 = this.f5101P0;
            if (i7 == 0 || i7 == 1) {
                c0956d.m22432f(this.f5158K.f5135i, this.f5179b0);
                c0965i2 = this.f5162M.f5135i;
                i4 = this.f5179b0;
            } else if (i7 != 2 && i7 != 3) {
                return;
            } else {
                c0956d.m22432f(this.f5160L.f5135i, this.f5181c0);
                c0965i2 = this.f5164N.f5135i;
                i4 = this.f5181c0;
            }
            c0956d.m22432f(c0965i2, i4);
            return;
        }
        for (int i8 = 0; i8 < this.f5311O0; i8++) {
            C0974e c0974e = this.f5310N0[i8];
            if ((this.f5102Q0 || c0974e.mo22148h()) && ((((i2 = this.f5101P0) == 0 || i2 == 1) && c0974e.m22333B() == C0974e.EnumC0976b.MATCH_CONSTRAINT && c0974e.f5158K.f5132f != null && c0974e.f5162M.f5132f != null) || (((i3 = this.f5101P0) == 2 || i3 == 3) && c0974e.m22301R() == C0974e.EnumC0976b.MATCH_CONSTRAINT && c0974e.f5160L.f5132f != null && c0974e.f5164N.f5132f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = this.f5158K.m22345l() || this.f5162M.m22345l();
        boolean z4 = this.f5160L.m22345l() || this.f5164N.m22345l();
        boolean z5 = !z2 && (((i = this.f5101P0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))));
        int i9 = 5;
        if (!z5) {
            i9 = 4;
        }
        for (int i10 = 0; i10 < this.f5311O0; i10++) {
            C0974e c0974e2 = this.f5310N0[i10];
            if (this.f5102Q0 || c0974e2.mo22148h()) {
                C0965i m22421q = c0956d.m22421q(c0974e2.f5169S[this.f5101P0]);
                C0971d[] c0971dArr2 = c0974e2.f5169S;
                int i11 = this.f5101P0;
                c0971dArr2[i11].f5135i = m22421q;
                int i12 = (c0971dArr2[i11].f5132f == null || c0971dArr2[i11].f5132f.f5130d != this) ? 0 : c0971dArr2[i11].f5133g + 0;
                if (i11 == 0 || i11 == 2) {
                    c0956d.m22429i(c0971d2.f5135i, m22421q, this.f5103R0 - i12, z2);
                } else {
                    c0956d.m22431g(c0971d2.f5135i, m22421q, this.f5103R0 + i12, z2);
                }
                c0956d.m22433e(c0971d2.f5135i, m22421q, this.f5103R0 + i12, i9);
            }
        }
        int i13 = this.f5101P0;
        if (i13 == 0) {
            c0956d.m22433e(this.f5162M.f5135i, this.f5158K.f5135i, 0, 8);
            c0956d.m22433e(this.f5158K.f5135i, this.f5173W.f5162M.f5135i, 0, 4);
            c0965i = this.f5158K.f5135i;
            c0971d = this.f5173W.f5158K;
        } else if (i13 == 1) {
            c0956d.m22433e(this.f5158K.f5135i, this.f5162M.f5135i, 0, 8);
            c0956d.m22433e(this.f5158K.f5135i, this.f5173W.f5158K.f5135i, 0, 4);
            c0965i = this.f5158K.f5135i;
            c0971d = this.f5173W.f5162M;
        } else if (i13 == 2) {
            c0956d.m22433e(this.f5164N.f5135i, this.f5160L.f5135i, 0, 8);
            c0956d.m22433e(this.f5160L.f5135i, this.f5173W.f5164N.f5135i, 0, 4);
            c0965i = this.f5160L.f5135i;
            c0971d = this.f5173W.f5160L;
        } else if (i13 != 3) {
            return;
        } else {
            c0956d.m22433e(this.f5160L.f5135i, this.f5164N.f5135i, 0, 8);
            c0956d.m22433e(this.f5160L.f5135i, this.f5173W.f5160L.f5135i, 0, 4);
            c0965i = this.f5160L.f5135i;
            c0971d = this.f5173W.f5164N;
        }
        c0956d.m22433e(c0965i, c0971d.f5135i, 0, 0);
    }

    /* renamed from: g1 */
    public boolean m22370g1() {
        int i;
        C0971d.EnumC0973b enumC0973b;
        C0971d.EnumC0973b enumC0973b2;
        C0971d.EnumC0973b enumC0973b3;
        int i2;
        int i3;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = this.f5311O0;
            if (i4 >= i) {
                break;
            }
            C0974e c0974e = this.f5310N0[i4];
            if ((this.f5102Q0 || c0974e.mo22148h()) && ((((i2 = this.f5101P0) == 0 || i2 == 1) && !c0974e.mo22147h0()) || (((i3 = this.f5101P0) == 2 || i3 == 3) && !c0974e.mo22145i0()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int i5 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.f5311O0; i6++) {
            C0974e c0974e2 = this.f5310N0[i6];
            if (this.f5102Q0 || c0974e2.mo22148h()) {
                if (!z2) {
                    int i7 = this.f5101P0;
                    if (i7 == 0) {
                        enumC0973b3 = C0971d.EnumC0973b.LEFT;
                    } else if (i7 == 1) {
                        enumC0973b3 = C0971d.EnumC0973b.RIGHT;
                    } else if (i7 == 2) {
                        enumC0973b3 = C0971d.EnumC0973b.TOP;
                    } else {
                        if (i7 == 3) {
                            enumC0973b3 = C0971d.EnumC0973b.BOTTOM;
                        }
                        z2 = true;
                    }
                    i5 = c0974e2.mo22138p(enumC0973b3).m22352e();
                    z2 = true;
                }
                int i8 = this.f5101P0;
                if (i8 == 0) {
                    enumC0973b2 = C0971d.EnumC0973b.LEFT;
                } else {
                    if (i8 == 1) {
                        enumC0973b = C0971d.EnumC0973b.RIGHT;
                    } else if (i8 == 2) {
                        enumC0973b2 = C0971d.EnumC0973b.TOP;
                    } else if (i8 == 3) {
                        enumC0973b = C0971d.EnumC0973b.BOTTOM;
                    }
                    i5 = Math.max(i5, c0974e2.mo22138p(enumC0973b).m22352e());
                }
                i5 = Math.min(i5, c0974e2.mo22138p(enumC0973b2).m22352e());
            }
        }
        int i9 = i5 + this.f5103R0;
        int i10 = this.f5101P0;
        if (i10 == 0 || i10 == 1) {
            m22253t0(i9, i9);
        } else {
            m22247w0(i9, i9);
        }
        this.f5104S0 = true;
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: h */
    public boolean mo22148h() {
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: h0 */
    public boolean mo22147h0() {
        return this.f5104S0;
    }

    /* renamed from: h1 */
    public boolean m22369h1() {
        return this.f5102Q0;
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: i0 */
    public boolean mo22145i0() {
        return this.f5104S0;
    }

    /* renamed from: i1 */
    public int m22368i1() {
        return this.f5101P0;
    }

    /* renamed from: j1 */
    public int m22367j1() {
        return this.f5103R0;
    }

    /* renamed from: k1 */
    public int m22366k1() {
        int i = this.f5101P0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l1 */
    public void m22365l1() {
        for (int i = 0; i < this.f5311O0; i++) {
            C0974e c0974e = this.f5310N0[i];
            int i2 = this.f5101P0;
            if (i2 == 0 || i2 == 1) {
                c0974e.m22322G0(0, true);
            } else if (i2 == 2 || i2 == 3) {
                c0974e.m22322G0(1, true);
            }
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0983j, p006b.p021e.p024b.p025k.C0974e
    /* renamed from: m */
    public void mo22133m(C0974e c0974e, HashMap<C0974e, C0974e> hashMap) {
        super.mo22133m(c0974e, hashMap);
        C0968a c0968a = (C0968a) c0974e;
        this.f5101P0 = c0968a.f5101P0;
        this.f5102Q0 = c0968a.f5102Q0;
        this.f5103R0 = c0968a.f5103R0;
    }

    /* renamed from: m1 */
    public void m22364m1(boolean z) {
        this.f5102Q0 = z;
    }

    /* renamed from: n1 */
    public void m22363n1(int i) {
        this.f5101P0 = i;
    }

    /* renamed from: o1 */
    public void m22362o1(int i) {
        this.f5103R0 = i;
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    public String toString() {
        String str = "[Barrier] " + m22252u() + " {";
        for (int i = 0; i < this.f5311O0; i++) {
            C0974e c0974e = this.f5310N0[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + c0974e.m22252u();
        }
        return str + "}";
    }
}
