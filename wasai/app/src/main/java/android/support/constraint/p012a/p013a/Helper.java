package android.support.constraint.p012a.p013a;

import java.util.Arrays;

/* renamed from: android.support.constraint.a.a.j */
/* loaded from: classes.dex */
public class Helper extends ConstraintWidget {

    /* renamed from: ai */
    protected ConstraintWidget[] f430ai = new ConstraintWidget[4];

    /* renamed from: aj */
    protected int f431aj = 0;

    /* renamed from: b */
    public void m25950b(ConstraintWidget fVar) {
        int i = this.f431aj + 1;
        ConstraintWidget[] fVarArr = this.f430ai;
        if (i > fVarArr.length) {
            this.f430ai = (ConstraintWidget[]) Arrays.copyOf(fVarArr, fVarArr.length * 2);
        }
        ConstraintWidget[] fVarArr2 = this.f430ai;
        int i2 = this.f431aj;
        fVarArr2[i2] = fVar;
        this.f431aj = i2 + 1;
    }

    /* renamed from: J */
    public void m25951J() {
        this.f431aj = 0;
    }
}
