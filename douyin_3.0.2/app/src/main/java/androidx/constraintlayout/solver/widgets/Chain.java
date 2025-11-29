package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.solver.widgets.c */
/* loaded from: classes.dex */
public class Chain {

    /* renamed from: a */
    private static final boolean f2153a = false;

    Chain() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m36866a(ConstraintWidgetContainer fVar, LinearSystem eVar, int i) {
        int i2;
        ChainHead[] dVarArr;
        int i3;
        if (i == 0) {
            int i4 = fVar.f2203aW;
            dVarArr = fVar.f2206aZ;
            i2 = i4;
            i3 = 0;
        } else {
            i3 = 2;
            i2 = fVar.f2204aX;
            dVarArr = fVar.f2205aY;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            ChainHead dVar = dVarArr[i5];
            dVar.m36855i();
            if (!fVar.m36832F(4)) {
                m36865a(fVar, eVar, i, i3, dVar);
            } else if (!Optimizer.m36769a(fVar, eVar, i, i3, dVar)) {
                m36865a(fVar, eVar, i, i3, dVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0167  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void m36865a(androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer r35, androidx.constraintlayout.solver.LinearSystem r36, int r37, int r38, androidx.constraintlayout.solver.widgets.ChainHead r39) {
        /*
            Method dump skipped, instructions count: 1357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.Chain.m36865a(androidx.constraintlayout.solver.widgets.f, androidx.constraintlayout.solver.e, int, int, androidx.constraintlayout.solver.widgets.d):void");
    }
}
