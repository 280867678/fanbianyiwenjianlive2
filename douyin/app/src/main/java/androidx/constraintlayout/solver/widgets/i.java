package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.e;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* compiled from: Optimizer.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static final int f503a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f504b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f505c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f506d = 4;
    public static final int e = 8;
    public static final int f = 16;
    public static final int g = 32;
    public static final int h = 64;
    public static final int i = 128;
    public static final int j = 256;
    public static final int k = 512;
    public static final int l = 1024;
    public static final int m = 257;
    static boolean[] n = new boolean[3];
    static final int o = 0;
    static final int p = 1;
    static final int q = 2;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(d dVar, e eVar, ConstraintWidget constraintWidget) {
        constraintWidget.n = -1;
        constraintWidget.o = -1;
        if (dVar.U[0] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.U[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i2 = constraintWidget.J.g;
            int P = dVar.P() - constraintWidget.L.g;
            ConstraintAnchor constraintAnchor = constraintWidget.J;
            constraintAnchor.i = eVar.a(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.L;
            constraintAnchor2.i = eVar.a(constraintAnchor2);
            eVar.a(constraintWidget.J.i, i2);
            eVar.a(constraintWidget.L.i, P);
            constraintWidget.n = 2;
            constraintWidget.d(i2, P);
        }
        if (dVar.U[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.U[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i3 = constraintWidget.K.g;
            int o2 = dVar.o() - constraintWidget.M.g;
            ConstraintAnchor constraintAnchor3 = constraintWidget.K;
            constraintAnchor3.i = eVar.a(constraintAnchor3);
            ConstraintAnchor constraintAnchor4 = constraintWidget.M;
            constraintAnchor4.i = eVar.a(constraintAnchor4);
            eVar.a(constraintWidget.K.i, i3);
            eVar.a(constraintWidget.M.i, o2);
            if (constraintWidget.g0 > 0 || constraintWidget.O() == 8) {
                ConstraintAnchor constraintAnchor5 = constraintWidget.N;
                constraintAnchor5.i = eVar.a(constraintAnchor5);
                eVar.a(constraintWidget.N.i, constraintWidget.g0 + i3);
            }
            constraintWidget.o = 2;
            constraintWidget.j(i3, o2);
        }
    }

    public static final boolean a(int i2, int i3) {
        return (i2 & i3) == i3;
    }
}
