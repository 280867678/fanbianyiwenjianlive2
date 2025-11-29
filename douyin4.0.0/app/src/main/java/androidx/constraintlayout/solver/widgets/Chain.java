package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import java.util.ArrayList;

/* renamed from: androidx.constraintlayout.solver.widgets.b */
/* loaded from: classes.dex */
public class Chain {

    /* renamed from: a */
    public static final boolean f3220a = false;

    /* renamed from: b */
    private static final boolean f3221b = false;

    /* renamed from: a */
    public static void m40916a(ConstraintWidgetContainer dVar, LinearSystem eVar, ArrayList<ConstraintWidget> arrayList, int i) {
        int i2;
        ChainHead[] cVarArr;
        int i3;
        if (i == 0) {
            i3 = dVar.f3257bd;
            cVarArr = dVar.f3260bg;
            i2 = 0;
        } else {
            i3 = dVar.f3258be;
            cVarArr = dVar.f3259bf;
            i2 = 2;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            ChainHead cVar = cVarArr[i4];
            cVar.m40906i();
            if (arrayList == null || (arrayList != null && arrayList.contains(cVar.f3222a))) {
                m40917a(dVar, eVar, i, i2, cVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0555  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void m40917a(androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer r37, androidx.constraintlayout.solver.LinearSystem r38, int r39, int r40, androidx.constraintlayout.solver.widgets.ChainHead r41) {
        /*
            Method dump skipped, instructions count: 1411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.Chain.m40917a(androidx.constraintlayout.solver.widgets.d, androidx.constraintlayout.solver.e, int, int, androidx.constraintlayout.solver.widgets.c):void");
    }
}
