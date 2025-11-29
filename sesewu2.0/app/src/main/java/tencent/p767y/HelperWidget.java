package tencent.p767y;

import java.util.Arrays;
import java.util.HashMap;

/* renamed from: tencent.y.i */
/* loaded from: classes.dex */
public class HelperWidget extends ConstraintWidget implements Helper {

    /* renamed from: C0 */
    public ConstraintWidget[] f25795C0 = new ConstraintWidget[4];

    /* renamed from: D0 */
    public int f25796D0 = 0;

    @Override // tencent.p767y.Helper
    /* renamed from: a */
    public void mo1126a(ConstraintWidget dVar) {
        if (dVar != this && dVar != null) {
            int i = this.f25796D0 + 1;
            ConstraintWidget[] dVarArr = this.f25795C0;
            if (i > dVarArr.length) {
                this.f25795C0 = (ConstraintWidget[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
            }
            ConstraintWidget[] dVarArr2 = this.f25795C0;
            int i2 = this.f25796D0;
            dVarArr2[i2] = dVar;
            this.f25796D0 = i2 + 1;
        }
    }

    @Override // tencent.p767y.Helper
    /* renamed from: b */
    public void mo1120b(ConstraintWidgetContainer eVar) {
    }

    @Override // tencent.p767y.Helper
    /* renamed from: c */
    public void mo1125c() {
        this.f25796D0 = 0;
        Arrays.fill(this.f25795C0, (Object) null);
    }

    @Override // tencent.p767y.ConstraintWidget
    /* renamed from: i */
    public void mo1124i(ConstraintWidget dVar, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        super.mo1124i(dVar, hashMap);
        HelperWidget iVar = (HelperWidget) dVar;
        this.f25796D0 = 0;
        int i = iVar.f25796D0;
        for (int i2 = 0; i2 < i; i2++) {
            mo1126a(hashMap.get(iVar.f25795C0[i2]));
        }
    }
}
