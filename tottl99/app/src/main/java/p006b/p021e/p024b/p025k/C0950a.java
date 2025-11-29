package p006b.p021e.p024b.p025k;

import java.util.HashMap;
import p006b.p021e.p024b.C0938d;
import p006b.p021e.p024b.C0947i;
import p006b.p021e.p024b.p025k.C0953d;
import p006b.p021e.p024b.p025k.C0956e;

/* renamed from: b.e.b.k.a */
/* loaded from: classes.dex */
public class C0950a extends C0965j {

    /* renamed from: P0 */
    private int f5095P0 = 0;

    /* renamed from: Q0 */
    private boolean f5096Q0 = true;

    /* renamed from: R0 */
    private int f5097R0 = 0;

    /* renamed from: S0 */
    boolean f5098S0 = false;

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: g */
    public void mo5537g(C0938d c0938d, boolean z) {
        Object[] objArr;
        boolean z2;
        C0947i c0947i;
        C0953d c0953d;
        int i;
        int i2;
        int i3;
        C0947i c0947i2;
        int i4;
        C0953d[] c0953dArr = this.f5163S;
        c0953dArr[0] = this.f5152K;
        c0953dArr[2] = this.f5154L;
        c0953dArr[1] = this.f5156M;
        c0953dArr[3] = this.f5158N;
        int i5 = 0;
        while (true) {
            objArr = this.f5163S;
            if (i5 >= objArr.length) {
                break;
            }
            objArr[i5].f5129i = c0938d.mo5510q(objArr[i5]);
            i5++;
        }
        int i6 = this.f5095P0;
        if (i6 < 0 || i6 >= 4) {
            return;
        }
        C0953d c0953d2 = objArr[i6];
        if (!this.f5098S0) {
            mo5538g1();
        }
        if (this.f5098S0) {
            this.f5098S0 = false;
            int i7 = this.f5095P0;
            if (i7 == 0 || i7 == 1) {
                c0938d.mo5501f(this.f5152K.f5129i, this.f5173b0);
                c0947i2 = this.f5156M.f5129i;
                i4 = this.f5173b0;
            } else if (i7 != 2 && i7 != 3) {
                return;
            } else {
                c0938d.mo5501f(this.f5154L.f5129i, this.f5175c0);
                c0947i2 = this.f5158N.f5129i;
                i4 = this.f5175c0;
            }
            c0938d.mo5501f(c0947i2, i4);
            return;
        }
        for (int i8 = 0; i8 < this.f5305O0; i8++) {
            C0956e c0956e = this.f5304N0[i8];
            if ((this.f5096Q0 || c0956e.mo5539h()) && ((((i2 = this.f5095P0) == 0 || i2 == 1) && c0956e.mo5577B() == C0956e.EnumC0958b.MATCH_CONSTRAINT && c0956e.f5152K.f5126f != null && c0956e.f5156M.f5126f != null) || (((i3 = this.f5095P0) == 2 || i3 == 3) && c0956e.mo5609R() == C0956e.EnumC0958b.MATCH_CONSTRAINT && c0956e.f5154L.f5126f != null && c0956e.f5158N.f5126f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = this.f5152K.mo5564l() || this.f5156M.mo5564l();
        boolean z4 = this.f5154L.mo5564l() || this.f5158N.mo5564l();
        boolean z5 = !z2 && (((i = this.f5095P0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))));
        int i9 = 5;
        if (!z5) {
            i9 = 4;
        }
        for (int i10 = 0; i10 < this.f5305O0; i10++) {
            C0956e c0956e2 = this.f5304N0[i10];
            if (this.f5096Q0 || c0956e2.mo5539h()) {
                C0947i mo5510q = c0938d.mo5510q(c0956e2.f5163S[this.f5095P0]);
                C0953d[] c0953dArr2 = c0956e2.f5163S;
                int i11 = this.f5095P0;
                c0953dArr2[i11].f5129i = mo5510q;
                int i12 = (c0953dArr2[i11].f5126f == null || c0953dArr2[i11].f5126f.f5124d != this) ? 0 : c0953dArr2[i11].f5127g + 0;
                if (i11 == 0 || i11 == 2) {
                    c0938d.mo5504i(c0953d2.f5129i, mo5510q, this.f5097R0 - i12, z2);
                } else {
                    c0938d.mo5502g(c0953d2.f5129i, mo5510q, this.f5097R0 + i12, z2);
                }
                c0938d.mo5500e(c0953d2.f5129i, mo5510q, this.f5097R0 + i12, i9);
            }
        }
        int i13 = this.f5095P0;
        if (i13 == 0) {
            c0938d.mo5500e(this.f5156M.f5129i, this.f5152K.f5129i, 0, 8);
            c0938d.mo5500e(this.f5152K.f5129i, this.f5167W.f5156M.f5129i, 0, 4);
            c0947i = this.f5152K.f5129i;
            c0953d = this.f5167W.f5152K;
        } else if (i13 == 1) {
            c0938d.mo5500e(this.f5152K.f5129i, this.f5156M.f5129i, 0, 8);
            c0938d.mo5500e(this.f5152K.f5129i, this.f5167W.f5152K.f5129i, 0, 4);
            c0947i = this.f5152K.f5129i;
            c0953d = this.f5167W.f5156M;
        } else if (i13 == 2) {
            c0938d.mo5500e(this.f5158N.f5129i, this.f5154L.f5129i, 0, 8);
            c0938d.mo5500e(this.f5154L.f5129i, this.f5167W.f5158N.f5129i, 0, 4);
            c0947i = this.f5154L.f5129i;
            c0953d = this.f5167W.f5154L;
        } else if (i13 != 3) {
            return;
        } else {
            c0938d.mo5500e(this.f5154L.f5129i, this.f5158N.f5129i, 0, 8);
            c0938d.mo5500e(this.f5154L.f5129i, this.f5167W.f5154L.f5129i, 0, 4);
            c0947i = this.f5154L.f5129i;
            c0953d = this.f5167W.f5158N;
        }
        c0938d.mo5500e(c0947i, c0953d.f5129i, 0, 0);
    }

    /* renamed from: g1 */
    public boolean mo5538g1() {
        int i;
        C0953d.EnumC0955b enumC0955b;
        C0953d.EnumC0955b enumC0955b2;
        C0953d.EnumC0955b enumC0955b3;
        int i2;
        int i3;
        int i4 = 0;
        boolean z = true;
        while (true) {
            i = this.f5305O0;
            if (i4 >= i) {
                break;
            }
            C0956e c0956e = this.f5304N0[i4];
            if ((this.f5096Q0 || c0956e.mo5539h()) && ((((i2 = this.f5095P0) == 0 || i2 == 1) && !c0956e.mo5540h0()) || (((i3 = this.f5095P0) == 2 || i3 == 3) && !c0956e.mo5542i0()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int i5 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.f5305O0; i6++) {
            C0956e c0956e2 = this.f5304N0[i6];
            if (this.f5096Q0 || c0956e2.mo5539h()) {
                if (!z2) {
                    int i7 = this.f5095P0;
                    if (i7 == 0) {
                        enumC0955b3 = C0953d.EnumC0955b.LEFT;
                    } else if (i7 == 1) {
                        enumC0955b3 = C0953d.EnumC0955b.RIGHT;
                    } else if (i7 == 2) {
                        enumC0955b3 = C0953d.EnumC0955b.TOP;
                    } else {
                        if (i7 == 3) {
                            enumC0955b3 = C0953d.EnumC0955b.BOTTOM;
                        }
                        z2 = true;
                    }
                    i5 = c0956e2.mo5650p(enumC0955b3).mo5557e();
                    z2 = true;
                }
                int i8 = this.f5095P0;
                if (i8 == 0) {
                    enumC0955b2 = C0953d.EnumC0955b.LEFT;
                } else {
                    if (i8 == 1) {
                        enumC0955b = C0953d.EnumC0955b.RIGHT;
                    } else if (i8 == 2) {
                        enumC0955b2 = C0953d.EnumC0955b.TOP;
                    } else if (i8 == 3) {
                        enumC0955b = C0953d.EnumC0955b.BOTTOM;
                    }
                    i5 = Math.max(i5, c0956e2.mo5650p(enumC0955b).mo5557e());
                }
                i5 = Math.min(i5, c0956e2.mo5650p(enumC0955b2).mo5557e());
            }
        }
        int i9 = i5 + this.f5097R0;
        int i10 = this.f5095P0;
        if (i10 == 0 || i10 == 1) {
            mo5659t0(i9, i9);
        } else {
            mo5665w0(i9, i9);
        }
        this.f5098S0 = true;
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: h */
    public boolean mo5539h() {
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: h0 */
    public boolean mo5540h0() {
        return this.f5098S0;
    }

    /* renamed from: h1 */
    public boolean mo5541h1() {
        return this.f5096Q0;
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: i0 */
    public boolean mo5542i0() {
        return this.f5098S0;
    }

    /* renamed from: i1 */
    public int mo5543i1() {
        return this.f5095P0;
    }

    /* renamed from: j1 */
    public int mo5544j1() {
        return this.f5097R0;
    }

    /* renamed from: k1 */
    public int mo5545k1() {
        int i = this.f5095P0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l1 */
    public void mo5546l1() {
        for (int i = 0; i < this.f5305O0; i++) {
            C0956e c0956e = this.f5304N0[i];
            int i2 = this.f5095P0;
            if (i2 == 0 || i2 == 1) {
                c0956e.mo5588G0(0, true);
            } else if (i2 == 2 || i2 == 3) {
                c0956e.mo5588G0(1, true);
            }
        }
    }

    @Override // p006b.p021e.p024b.p025k.C0965j, p006b.p021e.p024b.p025k.C0956e
    /* renamed from: m */
    public void mo5547m(C0956e c0956e, HashMap<C0956e, C0956e> hashMap) {
        super.mo5547m(c0956e, hashMap);
        C0950a c0950a = (C0950a) c0956e;
        this.f5095P0 = c0950a.f5095P0;
        this.f5096Q0 = c0950a.f5096Q0;
        this.f5097R0 = c0950a.f5097R0;
    }

    /* renamed from: m1 */
    public void mo5548m1(boolean z) {
        this.f5096Q0 = z;
    }

    /* renamed from: n1 */
    public void mo5549n1(int i) {
        this.f5095P0 = i;
    }

    /* renamed from: o1 */
    public void mo5550o1(int i) {
        this.f5097R0 = i;
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    public String toString() {
        String str = "[Barrier] " + mo5660u() + " {";
        for (int i = 0; i < this.f5305O0; i++) {
            C0956e c0956e = this.f5304N0[i];
            if (i > 0) {
                str = str + ", ";
            }
            str = str + c0956e.mo5660u();
        }
        return str + "}";
    }
}
