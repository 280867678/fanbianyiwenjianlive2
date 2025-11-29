package tencent.p767y;

import androidx.constraintlayout.widget.ConstraintLayout;
import tencent.p767y.ConstraintWidget;
import tencent.p798z.BasicMeasure;

/* renamed from: tencent.y.k */
/* loaded from: classes.dex */
public class VirtualLayout extends HelperWidget {

    /* renamed from: E0 */
    public int f25798E0 = 0;

    /* renamed from: F0 */
    public int f25799F0 = 0;

    /* renamed from: G0 */
    public int f25800G0 = 0;

    /* renamed from: H0 */
    public int f25801H0 = 0;

    /* renamed from: I0 */
    public int f25802I0 = 0;

    /* renamed from: J0 */
    public int f25803J0 = 0;

    /* renamed from: K0 */
    public boolean f25804K0 = false;

    /* renamed from: L0 */
    public int f25805L0 = 0;

    /* renamed from: M0 */
    public int f25806M0 = 0;

    /* renamed from: N0 */
    public BasicMeasure.C7114a f25807N0 = new BasicMeasure.C7114a();

    /* renamed from: O0 */
    public BasicMeasure.AbstractC7115b f25808O0 = null;

    /* renamed from: L */
    public void mo1122L(int i, int i2, int i3, int i4) {
    }

    /* renamed from: M */
    public void m1121M(ConstraintWidget dVar, ConstraintWidget.EnumC6848a aVar, int i, ConstraintWidget.EnumC6848a aVar2, int i2) {
        BasicMeasure.AbstractC7115b bVar;
        ConstraintWidget dVar2;
        while (true) {
            bVar = this.f25808O0;
            if (bVar != null || (dVar2 = this.f25663M) == null) {
                break;
            }
            this.f25808O0 = ((ConstraintWidgetContainer) dVar2).f25736F0;
        }
        BasicMeasure.C7114a aVar3 = this.f25807N0;
        aVar3.f26769a = aVar;
        aVar3.f26770b = aVar2;
        aVar3.f26771c = i;
        aVar3.f26772d = i2;
        ((ConstraintLayout.C0104b) bVar).m12366a(dVar, aVar3);
        dVar.m1166I(this.f25807N0.f26773e);
        dVar.m1171D(this.f25807N0.f26774f);
        BasicMeasure.C7114a aVar4 = this.f25807N0;
        dVar.f25725y = aVar4.f26776h;
        dVar.m1172C(aVar4.f26775g);
    }

    @Override // tencent.p767y.HelperWidget, tencent.p767y.Helper
    /* renamed from: b */
    public void mo1120b(ConstraintWidgetContainer eVar) {
        for (int i = 0; i < this.f25796D0; i++) {
            ConstraintWidget dVar = this.f25795C0[i];
        }
    }
}
