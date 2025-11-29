package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* loaded from: classes.dex */
public class Optimizer {

    /* renamed from: a */
    public static boolean[] f2494a = new boolean[3];

    /* renamed from: a */
    public static void m40648a(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ConstraintWidget constraintWidget) {
        constraintWidget.f2380k = -1;
        constraintWidget.f2382l = -1;
        if (constraintWidgetContainer.f2350P[0] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.f2350P[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i = constraintWidget.f2337E.f2314e;
            int A = constraintWidgetContainer.m40821A() - constraintWidget.f2341G.f2314e;
            ConstraintAnchor constraintAnchor = constraintWidget.f2337E;
            constraintAnchor.f2316g = linearSystem.m40906a(constraintAnchor);
            ConstraintAnchor constraintAnchor2 = constraintWidget.f2341G;
            constraintAnchor2.f2316g = linearSystem.m40906a(constraintAnchor2);
            linearSystem.m40912a(constraintWidget.f2337E.f2316g, i);
            linearSystem.m40912a(constraintWidget.f2341G.f2316g, A);
            constraintWidget.f2380k = 2;
            constraintWidget.m40811a(i, A);
        }
        if (constraintWidgetContainer.f2350P[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && constraintWidget.f2350P[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            int i2 = constraintWidget.f2339F.f2314e;
            int k = constraintWidgetContainer.m40768k() - constraintWidget.f2342H.f2314e;
            ConstraintAnchor constraintAnchor3 = constraintWidget.f2339F;
            constraintAnchor3.f2316g = linearSystem.m40906a(constraintAnchor3);
            ConstraintAnchor constraintAnchor4 = constraintWidget.f2342H;
            constraintAnchor4.f2316g = linearSystem.m40906a(constraintAnchor4);
            linearSystem.m40912a(constraintWidget.f2339F.f2316g, i2);
            linearSystem.m40912a(constraintWidget.f2342H.f2316g, k);
            if (constraintWidget.f2363ba > 0 || constraintWidget.m40744z() == 8) {
                ConstraintAnchor constraintAnchor5 = constraintWidget.f2343I;
                constraintAnchor5.f2316g = linearSystem.m40906a(constraintAnchor5);
                linearSystem.m40912a(constraintWidget.f2343I.f2316g, constraintWidget.f2363ba + i2);
            }
            constraintWidget.f2382l = 2;
            constraintWidget.m40784c(i2, k);
        }
    }

    /* renamed from: a */
    public static final boolean m40649a(int i, int i2) {
        return (i & i2) == i2;
    }
}
