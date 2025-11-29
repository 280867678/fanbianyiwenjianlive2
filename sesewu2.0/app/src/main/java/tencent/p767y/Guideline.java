package tencent.p767y;

import java.util.HashMap;
import tencent.p736x.ArrayRow;
import tencent.p736x.LinearSystem;
import tencent.p736x.SolverVariable;
import tencent.p767y.ConstraintAnchor;
import tencent.p767y.ConstraintWidget;

/* renamed from: tencent.y.g */
/* loaded from: classes.dex */
public class Guideline extends ConstraintWidget {

    /* renamed from: C0 */
    public float f25790C0 = -1.0f;

    /* renamed from: D0 */
    public int f25791D0 = -1;

    /* renamed from: E0 */
    public int f25792E0 = -1;

    /* renamed from: F0 */
    public ConstraintAnchor f25793F0 = this.f25651B;

    /* renamed from: G0 */
    public int f25794G0 = 0;

    public Guideline() {
        this.f25660J.clear();
        this.f25660J.add(this.f25793F0);
        int length = this.f25659I.length;
        for (int i = 0; i < length; i++) {
            this.f25659I[i] = this.f25793F0;
        }
    }

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: K */
    public void mo1131K(LinearSystem dVar) {
        if (this.f25663M != null) {
            int o = dVar.m1677o(this.f25793F0);
            if (this.f25794G0 == 1) {
                this.f25668R = o;
                this.f25669S = 0;
                m1171D(this.f25663M.m1159n());
                m1166I(0);
                return;
            }
            this.f25668R = 0;
            this.f25669S = o;
            m1166I(this.f25663M.m1153t());
            m1171D(0);
        }
    }

    /* renamed from: L */
    public void m1130L(int i) {
        if (this.f25794G0 != i) {
            this.f25794G0 = i;
            this.f25660J.clear();
            if (this.f25794G0 == 1) {
                this.f25793F0 = this.f25649A;
            } else {
                this.f25793F0 = this.f25651B;
            }
            this.f25660J.add(this.f25793F0);
            int length = this.f25659I.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f25659I[i2] = this.f25793F0;
            }
        }
    }

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: d */
    public void mo1129d(LinearSystem dVar) {
        ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.WRAP_CONTENT;
        ConstraintWidgetContainer eVar = (ConstraintWidgetContainer) this.f25663M;
        if (eVar != null) {
            ConstraintAnchor k = eVar.mo1127k(ConstraintAnchor.EnumC6847a.LEFT);
            ConstraintAnchor k2 = eVar.mo1127k(ConstraintAnchor.EnumC6847a.RIGHT);
            ConstraintWidget dVar2 = this.f25663M;
            boolean z = true;
            boolean z2 = dVar2 != null && dVar2.f25662L[0] == aVar;
            if (this.f25794G0 == 0) {
                k = eVar.mo1127k(ConstraintAnchor.EnumC6847a.TOP);
                k2 = eVar.mo1127k(ConstraintAnchor.EnumC6847a.BOTTOM);
                ConstraintWidget dVar3 = this.f25663M;
                if (dVar3 == null || dVar3.f25662L[1] != aVar) {
                    z = false;
                }
                z2 = z;
            }
            if (this.f25791D0 != -1) {
                SolverVariable l = dVar.m1680l(this.f25793F0);
                dVar.m1688d(l, dVar.m1680l(k), this.f25791D0, 8);
                if (z2) {
                    dVar.m1686f(dVar.m1680l(k2), l, 0, 5);
                }
            } else if (this.f25792E0 != -1) {
                SolverVariable l2 = dVar.m1680l(this.f25793F0);
                SolverVariable l3 = dVar.m1680l(k2);
                dVar.m1688d(l2, l3, -this.f25792E0, 8);
                if (z2) {
                    dVar.m1686f(l2, dVar.m1680l(k), 0, 5);
                    dVar.m1686f(l3, l2, 0, 5);
                }
            } else if (this.f25790C0 != -1.0f) {
                SolverVariable l4 = dVar.m1680l(this.f25793F0);
                SolverVariable l5 = dVar.m1680l(k2);
                float f = this.f25790C0;
                ArrayRow m = dVar.m1679m();
                m.f24024d.mo1653g(l4, -1.0f);
                m.f24024d.mo1653g(l5, f);
                dVar.m1689c(m);
            }
        }
    }

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: e */
    public boolean mo1128e() {
        return true;
    }

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: i */
    public void mo1124i(ConstraintWidget dVar, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo1124i(dVar, hashMap);
        Guideline gVar = (Guideline) dVar;
        this.f25790C0 = gVar.f25790C0;
        this.f25791D0 = gVar.f25791D0;
        this.f25792E0 = gVar.f25792E0;
        m1130L(gVar.f25794G0);
    }

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: k */
    public ConstraintAnchor mo1127k(ConstraintAnchor.EnumC6847a aVar) {
        switch (aVar.ordinal()) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
            case 3:
                if (this.f25794G0 == 1) {
                    return this.f25793F0;
                }
                break;
            case 2:
            case 4:
                if (this.f25794G0 == 0) {
                    return this.f25793F0;
                }
                break;
        }
        throw new AssertionError(aVar.name());
    }
}
