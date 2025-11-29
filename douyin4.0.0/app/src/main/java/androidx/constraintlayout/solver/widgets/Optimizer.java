package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* renamed from: androidx.constraintlayout.solver.widgets.i */
/* loaded from: classes.dex */
public class Optimizer {

    /* renamed from: a */
    public static final int f3347a = 0;

    /* renamed from: b */
    public static final int f3348b = 1;

    /* renamed from: c */
    public static final int f3349c = 2;

    /* renamed from: d */
    public static final int f3350d = 4;

    /* renamed from: e */
    public static final int f3351e = 8;

    /* renamed from: f */
    public static final int f3352f = 16;

    /* renamed from: g */
    public static final int f3353g = 32;

    /* renamed from: h */
    public static final int f3354h = 64;

    /* renamed from: i */
    public static final int f3355i = 128;

    /* renamed from: j */
    public static final int f3356j = 256;

    /* renamed from: k */
    public static final int f3357k = 512;

    /* renamed from: l */
    public static final int f3358l = 1024;

    /* renamed from: m */
    public static final int f3359m = 257;

    /* renamed from: n */
    static boolean[] f3360n = new boolean[3];

    /* renamed from: o */
    static final int f3361o = 0;

    /* renamed from: p */
    static final int f3362p = 1;

    /* renamed from: q */
    static final int f3363q = 2;

    /* renamed from: a */
    public static final boolean m40782a(int i, int i2) {
        return (i & i2) == i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m40781a(ConstraintWidgetContainer dVar, LinearSystem eVar, ConstraintWidget constraintWidget) {
        constraintWidget.f3006E = -1;
        constraintWidget.f3007F = -1;
        if (dVar.f3057ak[0] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.f3057ak[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i = constraintWidget.f3021T.f2970d;
            int I = dVar.m41142I() - constraintWidget.f3023V.f2970d;
            constraintWidget.f3021T.f2972f = eVar.m41395a(constraintWidget.f3021T);
            constraintWidget.f3023V.f2972f = eVar.m41395a(constraintWidget.f3023V);
            eVar.m41409a(constraintWidget.f3021T.f2972f, i);
            eVar.m41409a(constraintWidget.f3023V.f2972f, I);
            constraintWidget.f3006E = 2;
            constraintWidget.m41057h(i, I);
        }
        if (dVar.f3057ak[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.f3057ak[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i2 = constraintWidget.f3022U.f2970d;
            int L = dVar.m41139L() - constraintWidget.f3024W.f2970d;
            constraintWidget.f3022U.f2972f = eVar.m41395a(constraintWidget.f3022U);
            constraintWidget.f3024W.f2972f = eVar.m41395a(constraintWidget.f3024W);
            eVar.m41409a(constraintWidget.f3022U.f2972f, i2);
            eVar.m41409a(constraintWidget.f3024W.f2972f, L);
            if (constraintWidget.f3069aw > 0 || constraintWidget.m41146E() == 8) {
                constraintWidget.f3025X.f2972f = eVar.m41395a(constraintWidget.f3025X);
                eVar.m41409a(constraintWidget.f3025X.f2972f, constraintWidget.f3069aw + i2);
            }
            constraintWidget.f3007F = 2;
            constraintWidget.m41055i(i2, L);
        }
    }
}
