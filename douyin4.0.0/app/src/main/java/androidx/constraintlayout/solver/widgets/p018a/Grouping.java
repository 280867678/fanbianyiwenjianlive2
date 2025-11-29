package androidx.constraintlayout.solver.widgets.p018a;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.a.i */
/* loaded from: classes.dex */
public class Grouping {

    /* renamed from: a */
    private static final boolean f3170a = false;

    /* renamed from: b */
    private static final boolean f3171b = false;

    /* renamed from: a */
    public static boolean m40968a(ConstraintWidget.DimensionBehaviour dimensionBehaviour, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, ConstraintWidget.DimensionBehaviour dimensionBehaviour3, ConstraintWidget.DimensionBehaviour dimensionBehaviour4) {
        return (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || (dimensionBehaviour4 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && dimensionBehaviour2 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT));
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0397 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m40966a(androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer r16, androidx.constraintlayout.solver.widgets.p018a.BasicMeasure.AbstractC0397b r17) {
        /*
            Method dump skipped, instructions count: 924
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.p018a.Grouping.m40966a(androidx.constraintlayout.solver.widgets.d, androidx.constraintlayout.solver.widgets.a.b$b):boolean");
    }

    /* renamed from: a */
    private static WidgetGroup m40965a(ArrayList<WidgetGroup> arrayList, int i) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            WidgetGroup oVar = arrayList.get(i2);
            if (i == oVar.f3191c) {
                return oVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static WidgetGroup m40967a(ConstraintWidget constraintWidget, int i, ArrayList<WidgetGroup> arrayList, WidgetGroup oVar) {
        int i2;
        int M;
        if (i == 0) {
            i2 = constraintWidget.f3050aW;
        } else {
            i2 = constraintWidget.f3051aX;
        }
        int i3 = 0;
        if (i2 != -1 && (oVar == null || i2 != oVar.f3191c)) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                WidgetGroup oVar2 = arrayList.get(i4);
                if (oVar2.m40945b() == i2) {
                    if (oVar != null) {
                        oVar.m40952a(i, oVar2);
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
            if ((constraintWidget instanceof HelperWidget) && (M = ((HelperWidget) constraintWidget).m40787M(i)) != -1) {
                int i5 = 0;
                while (true) {
                    if (i5 >= arrayList.size()) {
                        break;
                    }
                    WidgetGroup oVar3 = arrayList.get(i5);
                    if (oVar3.m40945b() == M) {
                        oVar = oVar3;
                        break;
                    }
                    i5++;
                }
            }
            if (oVar == null) {
                oVar = new WidgetGroup(i);
            }
            arrayList.add(oVar);
        }
        if (oVar.m40949a(constraintWidget)) {
            if (constraintWidget instanceof Guideline) {
                Guideline fVar = (Guideline) constraintWidget;
                ConstraintAnchor c = fVar.m40795c();
                if (fVar.m40791f() == 0) {
                    i3 = 1;
                }
                c.m41177a(i3, arrayList, oVar);
            }
            if (i == 0) {
                constraintWidget.f3050aW = oVar.m40945b();
                constraintWidget.f3021T.m41177a(i, arrayList, oVar);
                constraintWidget.f3023V.m41177a(i, arrayList, oVar);
            } else {
                constraintWidget.f3051aX = oVar.m40945b();
                constraintWidget.f3022U.m41177a(i, arrayList, oVar);
                constraintWidget.f3025X.m41177a(i, arrayList, oVar);
                constraintWidget.f3024W.m41177a(i, arrayList, oVar);
            }
            constraintWidget.f3054aa.m41177a(i, arrayList, oVar);
        }
        return oVar;
    }
}
