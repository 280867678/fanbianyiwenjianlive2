package p006b.p021e.p024b.p025k;

import java.util.HashMap;
import p006b.p021e.p024b.C0964d;
import p006b.p021e.p024b.C0973i;
import p006b.p021e.p024b.p025k.C0979d;
import p006b.p021e.p024b.p025k.C0982e;

/* renamed from: b.e.b.k.a */
/* loaded from: classes.dex */
public class C0976a extends C0991j {

    /* renamed from: P0 */
    private int f5086P0 = 0;

    /* renamed from: Q0 */
    private boolean f5087Q0 = true;

    /* renamed from: R0 */
    private int f5088R0 = 0;

    /* renamed from: S0 */
    boolean f5089S0 = false;

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: g */
    public void mo23195g(C0964d c0964d, boolean z) {
        Object[] objArr;
        boolean z2;
        C0973i c0973i;
        C0979d c0979d;
        int i;
        int i2;
        int i3;
        C0973i c0973i2;
        int i4;
        C0979d[] c0979dArr = this.f5154S;
        c0979dArr[0] = this.f5143K;
        c0979dArr[2] = this.f5145L;
        c0979dArr[1] = this.f5147M;
        c0979dArr[3] = this.f5149N;
        int i5 = 0;
        while (true) {
            objArr = this.f5154S;
            if (i5 >= objArr.length) {
                break;
            }
            objArr[i5].f5120i = c0964d.m23466q(objArr[i5]);
            i5++;
        }
        int i6 = this.f5086P0;
        if (i6 < 0 || i6 >= 4) {
            return;
        }
        C0979d c0979d2 = objArr[i6];
        if (!this.f5089S0) {
            m23415g1();
        }
        if (this.f5089S0) {
            this.f5089S0 = false;
            int i7 = this.f5086P0;
            if (i7 == 0 || i7 == 1) {
                c0964d.m23477f(this.f5143K.f5120i, this.f5164b0);
                c0973i2 = this.f5147M.f5120i;
                i4 = this.f5164b0;
            } else if (i7 != 2 && i7 != 3) {
                return;
            } else {
                c0964d.m23477f(this.f5145L.f5120i, this.f5166c0);
                c0973i2 = this.f5149N.f5120i;
                i4 = this.f5166c0;
            }
            c0964d.m23477f(c0973i2, i4);
            return;
        }
        for (int i8 = 0; i8 < this.f5296O0; i8++) {
            C0982e c0982e = this.f5295N0[i8];
            if ((this.f5087Q0 || c0982e.mo23193h()) && ((((i2 = this.f5086P0) == 0 || i2 == 1) && c0982e.m23378B() == C0982e.EnumC0984b.MATCH_CONSTRAINT && c0982e.f5143K.f5117f != null && c0982e.f5147M.f5117f != null) || (((i3 = this.f5086P0) == 2 || i3 == 3) && c0982e.m23346R() == C0982e.EnumC0984b.MATCH_CONSTRAINT && c0982e.f5145L.f5117f != null && c0982e.f5149N.f5117f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = this.f5143K.m23390l() || this.f5147M.m23390l();
        boolean z4 = this.f5145L.m23390l() || this.f5149N.m23390l();
        boolean z5 = !z2 && (((i = this.f5086P0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))));
        int i9 = 5;
        if (!z5) {
            i9 = 4;
        }
        for (int i10 = 0; i10 < this.f5296O0; i10++) {
            C0982e c0982e2 = this.f5295N0[i10];
            if (this.f5087Q0 || c0982e2.mo23193h()) {
                C0973i m23466q = c0964d.m23466q(c0982e2.f5154S[this.f5086P0]);
                C0979d[] c0979dArr2 = c0982e2.f5154S;
                int i11 = this.f5086P0;
                c0979dArr2[i11].f5120i = m23466q;
                int i12 = (c0979dArr2[i11].f5117f == null || c0979dArr2[i11].f5117f.f5115d != this) ? 0 : c0979dArr2[i11].f5118g + 0;
                if (i11 == 0 || i11 == 2) {
                    c0964d.m23474i(c0979d2.f5120i, m23466q, this.f5088R0 - i12, z2);
                } else {
                    c0964d.m23476g(c0979d2.f5120i, m23466q, this.f5088R0 + i12, z2);
                }
                c0964d.m23478e(c0979d2.f5120i, m23466q, this.f5088R0 + i12, i9);
            }
        }
        int i13 = this.f5086P0;
        if (i13 == 0) {
            c0964d.m23478e(this.f5147M.f5120i, this.f5143K.f5120i, 0, 8);
            c0964d.m23478e(this.f5143K.f5120i, this.f5158W.f5147M.f5120i, 0, 4);
            c0973i = this.f5143K.f5120i;
            c0979d = this.f5158W.f5143K;
        } else if (i13 == 1) {
            c0964d.m23478e(this.f5143K.f5120i, this.f5147M.f5120i, 0, 8);
            c0964d.m23478e(this.f5143K.f5120i, this.f5158W.f5143K.f5120i, 0, 4);
            c0973i = this.f5143K.f5120i;
            c0979d = this.f5158W.f5147M;
        } else if (i13 == 2) {
            c0964d.m23478e(this.f5149N.f5120i, this.f5145L.f5120i, 0, 8);
            c0964d.m23478e(this.f5145L.f5120i, this.f5158W.f5149N.f5120i, 0, 4);
            c0973i = this.f5145L.f5120i;
            c0979d = this.f5158W.f5145L;
        } else if (i13 != 3) {
            return;
        } else {
            c0964d.m23478e(this.f5145L.f5120i, this.f5149N.f5120i, 0, 8);
            c0964d.m23478e(this.f5145L.f5120i, this.f5158W.f5145L.f5120i, 0, 4);
            c0973i = this.f5145L.f5120i;
            c0979d = this.f5158W.f5149N;
        }
        c0964d.m23478e(c0973i, c0979d.f5120i, 0, 0);
    }

    /* renamed from: g1 */
    public boolean m23415g1() {
        int i;
        C0979d.EnumC0981b enumC0981b;
        C0979d.EnumC0981b enumC0981b2;
        C0979d.EnumC0981b enumC0981b3;
        int i2;
        int i3;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = this.f5296O0;
            if (i4 >= i) {
                break;
            }
            C0982e c0982e = this.f5295N0[i4];
            if ((this.f5087Q0 || c0982e.mo23193h()) && ((((i2 = this.f5086P0) == 0 || i2 == 1) && !c0982e.mo23192h0()) || (((i3 = this.f5086P0) == 2 || i3 == 3) && !c0982e.mo23190i0()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int i5 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.f5296O0; i6++) {
            C0982e c0982e2 = this.f5295N0[i6];
            if (this.f5087Q0 || c0982e2.mo23193h()) {
                if (!z2) {
                    int i7 = this.f5086P0;
                    if (i7 == 0) {
                        enumC0981b3 = C0979d.EnumC0981b.LEFT;
                    } else if (i7 == 1) {
                        enumC0981b3 = C0979d.EnumC0981b.RIGHT;
                    } else if (i7 == 2) {
                        enumC0981b3 = C0979d.EnumC0981b.TOP;
                    } else {
                        if (i7 == 3) {
                            enumC0981b3 = C0979d.EnumC0981b.BOTTOM;
                        }
                        z2 = true;
                    }
                    i5 = c0982e2.mo23183p(enumC0981b3).m23397e();
                    z2 = true;
                }
                int i8 = this.f5086P0;
                if (i8 == 0) {
                    enumC0981b2 = C0979d.EnumC0981b.LEFT;
                } else {
                    if (i8 == 1) {
                        enumC0981b = C0979d.EnumC0981b.RIGHT;
                    } else if (i8 == 2) {
                        enumC0981b2 = C0979d.EnumC0981b.TOP;
                    } else if (i8 == 3) {
                        enumC0981b = C0979d.EnumC0981b.BOTTOM;
                    }
                    i5 = Math.max(i5, c0982e2.mo23183p(enumC0981b).m23397e());
                }
                i5 = Math.min(i5, c0982e2.mo23183p(enumC0981b2).m23397e());
            }
        }
        int i9 = i5 + this.f5088R0;
        int i10 = this.f5086P0;
        if (i10 == 0 || i10 == 1) {
            m23298t0(i9, i9);
        } else {
            m23292w0(i9, i9);
        }
        this.f5089S0 = true;
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: h */
    public boolean mo23193h() {
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: h0 */
    public boolean mo23192h0() {
        return this.f5089S0;
    }

    /* renamed from: h1 */
    public boolean m23414h1() {
        return this.f5087Q0;
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: i0 */
    public boolean mo23190i0() {
        return this.f5089S0;
    }

    /* renamed from: i1 */
    public int m23413i1() {
        return this.f5086P0;
    }

    /* renamed from: j1 */
    public int m23412j1() {
        return this.f5088R0;
    }

    /* renamed from: k1 */
    public int m23411k1() {
        int i = this.f5086P0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l1 */
    public void m23410l1() {
        for (int i = 0; i < this.f5296O0; i++) {
            C0982e c0982e = this.f5295N0[i];
            int i2 = this.f5086P0;
            if (i2 == 0 || i2 == 1) {
                c0982e.m23367G0(0, true);
            } else if (i2 == 2 || i2 == 3) {
                c0982e.m23367G0(1, true);
            }
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0991j, p006b.p021e.p024b.p025k.C0982e
    /* renamed from: m */
    public void mo23178m(C0982e c0982e, HashMap<C0982e, C0982e> hashMap) {
        super.mo23178m(c0982e, hashMap);
        C0976a c0976a = (C0976a) c0982e;
        this.f5086P0 = c0976a.f5086P0;
        this.f5087Q0 = c0976a.f5087Q0;
        this.f5088R0 = c0976a.f5088R0;
    }

    /* renamed from: m1 */
    public void m23409m1(boolean z) {
        this.f5087Q0 = z;
    }

    /* renamed from: n1 */
    public void m23408n1(int i) {
        this.f5086P0 = i;
    }

    /* renamed from: o1 */
    public void m23407o1(int i) {
        this.f5088R0 = i;
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    public String toString() {
        String str = "[Barrier] " + m23297u() + " {";
        for (int i = 0; i < this.f5296O0; i++) {
            C0982e c0982e = this.f5295N0[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + c0982e.m23297u();
        }
        return str + "}";
    }
}
