package tencent.p767y;

import java.util.HashMap;
import tencent.p583s1.outline;
import tencent.p736x.ArrayRow;
import tencent.p736x.LinearSystem;
import tencent.p736x.SolverVariable;
import tencent.p767y.ConstraintWidget;

/* renamed from: tencent.y.a */
/* loaded from: classes.dex */
public class Barrier extends HelperWidget {

    /* renamed from: E0 */
    public int f25609E0 = 0;

    /* renamed from: F0 */
    public boolean f25610F0 = true;

    /* renamed from: G0 */
    public int f25611G0 = 0;

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: d */
    public void mo1129d(LinearSystem dVar) {
        Object[] objArr;
        boolean z;
        int i;
        int i2;
        int i3;
        ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.MATCH_CONSTRAINT;
        ConstraintAnchor[] cVarArr = this.f25659I;
        cVarArr[0] = this.f25649A;
        cVarArr[2] = this.f25651B;
        cVarArr[1] = this.f25653C;
        cVarArr[3] = this.f25654D;
        int i4 = 0;
        while (true) {
            objArr = this.f25659I;
            if (i4 >= objArr.length) {
                break;
            }
            objArr[i4].f25638g = dVar.m1680l(objArr[i4]);
            i4++;
        }
        int i5 = this.f25609E0;
        if (i5 >= 0 && i5 < 4) {
            ConstraintAnchor cVar = objArr[i5];
            for (int i6 = 0; i6 < this.f25796D0; i6++) {
                ConstraintWidget dVar2 = this.f25795C0[i6];
                if ((this.f25610F0 || dVar2.mo1128e()) && ((((i2 = this.f25609E0) == 0 || i2 == 1) && dVar2.m1158o() == aVar && dVar2.f25649A.f25635d != null && dVar2.f25653C.f25635d != null) || (((i3 = this.f25609E0) == 2 || i3 == 3) && dVar2.m1154s() == aVar && dVar2.f25651B.f25635d != null && dVar2.f25654D.f25635d != null))) {
                    z = true;
                    break;
                }
            }
            z = false;
            boolean z2 = this.f25649A.m1179e() || this.f25653C.m1179e();
            boolean z3 = this.f25651B.m1179e() || this.f25654D.m1179e();
            boolean z4 = !z && (((i = this.f25609E0) == 0 && z2) || ((i == 2 && z3) || ((i == 1 && z2) || (i == 3 && z3))));
            int i7 = 5;
            if (!z4) {
                i7 = 4;
            }
            for (int i8 = 0; i8 < this.f25796D0; i8++) {
                ConstraintWidget dVar3 = this.f25795C0[i8];
                if (this.f25610F0 || dVar3.mo1128e()) {
                    SolverVariable l = dVar.m1680l(dVar3.f25659I[this.f25609E0]);
                    ConstraintAnchor[] cVarArr2 = dVar3.f25659I;
                    int i9 = this.f25609E0;
                    cVarArr2[i9].f25638g = l;
                    int i10 = (cVarArr2[i9].f25635d == null || cVarArr2[i9].f25635d.f25633b != this) ? 0 : cVarArr2[i9].f25636e + 0;
                    if (i9 == 0 || i9 == 2) {
                        ArrayRow m = dVar.m1679m();
                        SolverVariable n = dVar.m1678n();
                        n.f24060d = 0;
                        m.m1697f(cVar.f25638g, l, n, this.f25611G0 - i10);
                        dVar.m1689c(m);
                    } else {
                        ArrayRow m2 = dVar.m1679m();
                        SolverVariable n2 = dVar.m1678n();
                        n2.f24060d = 0;
                        m2.m1698e(cVar.f25638g, l, n2, this.f25611G0 + i10);
                        dVar.m1689c(m2);
                    }
                    dVar.m1688d(cVar.f25638g, l, this.f25611G0 + i10, i7);
                }
            }
            int i11 = this.f25609E0;
            if (i11 == 0) {
                dVar.m1688d(this.f25653C.f25638g, this.f25649A.f25638g, 0, 8);
                dVar.m1688d(this.f25649A.f25638g, this.f25663M.f25653C.f25638g, 0, 4);
                dVar.m1688d(this.f25649A.f25638g, this.f25663M.f25649A.f25638g, 0, 0);
            } else if (i11 == 1) {
                dVar.m1688d(this.f25649A.f25638g, this.f25653C.f25638g, 0, 8);
                dVar.m1688d(this.f25649A.f25638g, this.f25663M.f25649A.f25638g, 0, 4);
                dVar.m1688d(this.f25649A.f25638g, this.f25663M.f25653C.f25638g, 0, 0);
            } else if (i11 == 2) {
                dVar.m1688d(this.f25654D.f25638g, this.f25651B.f25638g, 0, 8);
                dVar.m1688d(this.f25651B.f25638g, this.f25663M.f25654D.f25638g, 0, 4);
                dVar.m1688d(this.f25651B.f25638g, this.f25663M.f25651B.f25638g, 0, 0);
            } else if (i11 == 3) {
                dVar.m1688d(this.f25651B.f25638g, this.f25654D.f25638g, 0, 8);
                dVar.m1688d(this.f25651B.f25638g, this.f25663M.f25651B.f25638g, 0, 4);
                dVar.m1688d(this.f25651B.f25638g, this.f25663M.f25654D.f25638g, 0, 0);
            }
        }
    }

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: e */
    public boolean mo1128e() {
        return true;
    }

    @Override // tencent.p767y.HelperWidget, tencent.p767y.ConstraintWidget
    /* renamed from: i */
    public void mo1124i(ConstraintWidget dVar, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo1124i(dVar, hashMap);
        Barrier aVar = (Barrier) dVar;
        this.f25609E0 = aVar.f25609E0;
        this.f25610F0 = aVar.f25610F0;
        this.f25611G0 = aVar.f25611G0;
    }

    @Override // tencent.p767y.ConstraintWidget
    public String toString() {
        String M = outline.m3653M(outline.m3646T("[Barrier] "), this.f25688f0, " {");
        for (int i = 0; i < this.f25796D0; i++) {
            ConstraintWidget dVar = this.f25795C0[i];
            if (i > 0) {
                M = outline.m3662D(M, ", ");
            }
            StringBuilder T = outline.m3646T(M);
            T.append(dVar.f25688f0);
            M = T.toString();
        }
        return outline.m3662D(M, "}");
    }
}
