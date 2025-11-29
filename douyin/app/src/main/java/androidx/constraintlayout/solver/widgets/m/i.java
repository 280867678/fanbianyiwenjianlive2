package androidx.constraintlayout.solver.widgets.m;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.f;
import androidx.constraintlayout.solver.widgets.h;
import java.util.ArrayList;

/* compiled from: Grouping.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f530a = false;

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f531b = false;

    public static boolean a(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        return (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT));
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x038d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(androidx.constraintlayout.solver.widgets.d r16, androidx.constraintlayout.solver.widgets.m.b.AbstractC0010b r17) {
        /*
            Method dump skipped, instructions count: 913
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.m.i.a(androidx.constraintlayout.solver.widgets.d, androidx.constraintlayout.solver.widgets.m.b$b):boolean");
    }

    private static o a(ArrayList<o> arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            o oVar = arrayList.get(i2);
            if (i == oVar.f539b) {
                return oVar;
            }
        }
        return null;
    }

    public static o a(ConstraintWidget constraintWidget, int i, ArrayList<o> arrayList, o oVar) {
        int i2;
        int z;
        if (i == 0) {
            i2 = constraintWidget.K0;
        } else {
            i2 = constraintWidget.L0;
        }
        int i3 = 0;
        if (i2 != -1 && (oVar == null || i2 != oVar.f539b)) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                o oVar2 = arrayList.get(i4);
                if (oVar2.c() == i2) {
                    if (oVar != null) {
                        oVar.a(i, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                } else {
                    i4++;
                }
            }
        } else if (i2 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if ((constraintWidget instanceof h) && (z = ((h) constraintWidget).z(i)) != -1) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList.size()) {
                        break;
                    }
                    o oVar3 = arrayList.get(i5);
                    if (oVar3.c() == z) {
                        oVar = oVar3;
                        break;
                    }
                    i5++;
                }
            }
            if (oVar == null) {
                oVar = new o(i);
            }
            arrayList.add(oVar);
        }
        if (oVar.a(constraintWidget)) {
            if (constraintWidget instanceof f) {
                f fVar = (f) constraintWidget;
                ConstraintAnchor m0 = fVar.m0();
                if (fVar.n0() == 0) {
                    i3 = 1;
                }
                m0.a(i3, arrayList, oVar);
            }
            if (i == 0) {
                constraintWidget.K0 = oVar.c();
                constraintWidget.J.a(i, arrayList, oVar);
                constraintWidget.L.a(i, arrayList, oVar);
            } else {
                constraintWidget.L0 = oVar.c();
                constraintWidget.K.a(i, arrayList, oVar);
                constraintWidget.N.a(i, arrayList, oVar);
                constraintWidget.M.a(i, arrayList, oVar);
            }
            constraintWidget.Q.a(i, arrayList, oVar);
        }
        return oVar;
    }
}
