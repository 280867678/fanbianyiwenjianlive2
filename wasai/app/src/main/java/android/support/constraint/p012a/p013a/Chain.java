package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.LinearSystem;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.constraint.a.a.c */
/* loaded from: classes.dex */
public class Chain {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m26084a(ConstraintWidgetContainer gVar, LinearSystem eVar, int i) {
        int i2;
        ChainHead[] dVarArr;
        int i3;
        if (i == 0) {
            int i4 = gVar.f397an;
            dVarArr = gVar.f400aq;
            i2 = i4;
            i3 = 0;
        } else {
            i3 = 2;
            i2 = gVar.f398ao;
            dVarArr = gVar.f399ap;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            ChainHead dVar = dVarArr[i5];
            dVar.m26082a();
            if (!gVar.m25970u(4)) {
                m26083a(gVar, eVar, i, i3, dVar);
            } else if (!Optimizer.m25946a(gVar, eVar, i, i3, dVar)) {
                m26083a(gVar, eVar, i, i3, dVar);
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
    static void m26083a(android.support.constraint.p012a.p013a.ConstraintWidgetContainer r35, android.support.constraint.p012a.LinearSystem r36, int r37, int r38, android.support.constraint.p012a.p013a.ChainHead r39) {
        /*
            Method dump skipped, instructions count: 1357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.p012a.p013a.Chain.m26083a(android.support.constraint.a.a.g, android.support.constraint.a.e, int, int, android.support.constraint.a.a.d):void");
    }
}
