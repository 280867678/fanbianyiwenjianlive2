package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.p018a.BasicMeasure;

/* renamed from: androidx.constraintlayout.solver.widgets.k */
/* loaded from: classes.dex */
public class VirtualLayout extends HelperWidget {

    /* renamed from: a */
    private int f3368a = 0;

    /* renamed from: b */
    private int f3371b = 0;

    /* renamed from: c */
    private int f3378c = 0;

    /* renamed from: d */
    private int f3379d = 0;

    /* renamed from: e */
    private int f3380e = 0;

    /* renamed from: aY */
    private int f3369aY = 0;

    /* renamed from: aZ */
    private int f3370aZ = 0;

    /* renamed from: ba */
    private int f3372ba = 0;

    /* renamed from: bb */
    private boolean f3373bb = false;

    /* renamed from: bc */
    private int f3374bc = 0;

    /* renamed from: bh */
    private int f3377bh = 0;

    /* renamed from: bf */
    protected BasicMeasure.C0396a f3375bf = new BasicMeasure.C0396a();

    /* renamed from: bg */
    BasicMeasure.AbstractC0397b f3376bg = null;

    /* renamed from: b */
    public void mo40760b(int i, int i2, int i3, int i4) {
    }

    /* renamed from: N */
    public void m40774N(int i) {
        this.f3378c = i;
        this.f3368a = i;
        this.f3379d = i;
        this.f3371b = i;
        this.f3380e = i;
        this.f3369aY = i;
    }

    /* renamed from: O */
    public void m40773O(int i) {
        this.f3380e = i;
        this.f3370aZ = i;
        this.f3372ba = i;
    }

    /* renamed from: P */
    public void m40772P(int i) {
        this.f3369aY = i;
    }

    /* renamed from: Q */
    public void m40771Q(int i) {
        this.f3378c = i;
        this.f3370aZ = i;
    }

    /* renamed from: a */
    public void m40765a(boolean z) {
        if (this.f3380e <= 0 && this.f3369aY <= 0) {
            return;
        }
        if (z) {
            this.f3370aZ = this.f3369aY;
            this.f3372ba = this.f3380e;
            return;
        }
        this.f3370aZ = this.f3380e;
        this.f3372ba = this.f3369aY;
    }

    /* renamed from: R */
    public void m40770R(int i) {
        this.f3368a = i;
    }

    /* renamed from: S */
    public void m40769S(int i) {
        this.f3379d = i;
        this.f3372ba = i;
    }

    /* renamed from: T */
    public void m40768T(int i) {
        this.f3371b = i;
    }

    /* renamed from: b */
    public int m40761b() {
        return this.f3368a;
    }

    /* renamed from: c */
    public int m40759c() {
        return this.f3371b;
    }

    /* renamed from: f */
    public int m40758f() {
        return this.f3370aZ;
    }

    /* renamed from: g */
    public int m40757g() {
        return this.f3372ba;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void m40755h(boolean z) {
        this.f3373bb = z;
    }

    /* renamed from: h */
    public boolean m40756h() {
        return this.f3373bb;
    }

    @Override // androidx.constraintlayout.solver.widgets.HelperWidget, androidx.constraintlayout.solver.widgets.Helper
    /* renamed from: a */
    public void mo40766a(ConstraintWidgetContainer dVar) {
        m40754i();
    }

    /* renamed from: i */
    public void m40754i() {
        for (int i = 0; i < this.f3346be; i++) {
            ConstraintWidget constraintWidget = this.f3345bd[i];
            if (constraintWidget != null) {
                constraintWidget.m41077b(true);
            }
        }
    }

    /* renamed from: aq */
    public int m40764aq() {
        return this.f3374bc;
    }

    /* renamed from: ar */
    public int m40763ar() {
        return this.f3377bh;
    }

    /* renamed from: k */
    public void m40753k(int i, int i2) {
        this.f3374bc = i;
        this.f3377bh = i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: as */
    public boolean m40762as() {
        BasicMeasure.AbstractC0397b h = this.f3058al != null ? ((ConstraintWidgetContainer) this.f3058al).m40871h() : null;
        if (h == null) {
            return false;
        }
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= this.f3346be) {
                return true;
            }
            ConstraintWidget constraintWidget = this.f3345bd[i];
            if (constraintWidget != null && !(constraintWidget instanceof Guideline)) {
                ConstraintWidget.DimensionBehaviour y = constraintWidget.m41024y(0);
                ConstraintWidget.DimensionBehaviour y2 = constraintWidget.m41024y(1);
                if (y != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.f3008G == 1 || y2 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.f3009H == 1) {
                    z = false;
                }
                if (!z) {
                    if (y == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        y = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    if (y2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        y2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    }
                    BasicMeasure.C0396a aVar = this.f3375bf;
                    aVar.f3123d = y;
                    aVar.f3124e = y2;
                    aVar.f3125f = constraintWidget.m41142I();
                    this.f3375bf.f3126g = constraintWidget.m41139L();
                    h.mo40663a(constraintWidget, this.f3375bf);
                    constraintWidget.m41041p(this.f3375bf.f3127h);
                    constraintWidget.m41039q(this.f3375bf.f3128i);
                    constraintWidget.m41031u(this.f3375bf.f3129j);
                }
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m40767a(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i2) {
        while (this.f3376bg == null && m41150A() != null) {
            this.f3376bg = ((ConstraintWidgetContainer) m41150A()).m40871h();
        }
        BasicMeasure.C0396a aVar = this.f3375bf;
        aVar.f3123d = dimensionBehaviour;
        aVar.f3124e = dimensionBehaviour2;
        aVar.f3125f = i;
        aVar.f3126g = i2;
        this.f3376bg.mo40663a(constraintWidget, aVar);
        constraintWidget.m41041p(this.f3375bf.f3127h);
        constraintWidget.m41039q(this.f3375bf.f3128i);
        constraintWidget.m41072c(this.f3375bf.f3130k);
        constraintWidget.m41031u(this.f3375bf.f3129j);
    }
}
