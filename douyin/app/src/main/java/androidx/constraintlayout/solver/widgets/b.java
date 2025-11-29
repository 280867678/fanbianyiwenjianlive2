package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.e;
import java.util.ArrayList;

/* compiled from: Chain.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f492a = false;

    /* renamed from: b  reason: collision with root package name */
    public static final boolean f493b = false;

    public static void a(d dVar, e eVar, ArrayList<ConstraintWidget> arrayList, int i) {
        int i2;
        c[] cVarArr;
        int i3;
        if (i == 0) {
            i3 = dVar.z1;
            cVarArr = dVar.C1;
            i2 = 0;
        } else {
            i3 = dVar.A1;
            cVarArr = dVar.B1;
            i2 = 2;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            c cVar = cVarArr[i4];
            cVar.a();
            if (arrayList == null || (arrayList != null && arrayList.contains(cVar.f494a))) {
                a(dVar, eVar, i, i2, cVar);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
        if (r2.B0 == 2) goto L_0x004a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
        if (r2.C0 == 2) goto L_0x004a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004a, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
        r5 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0265 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ba A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x051a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x03a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:329:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void a(androidx.constraintlayout.solver.widgets.d r37, androidx.constraintlayout.solver.e r38, int r39, int r40, androidx.constraintlayout.solver.widgets.c r41) {
        /*
            Method dump skipped, instructions count: 1342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.b.a(androidx.constraintlayout.solver.widgets.d, androidx.constraintlayout.solver.e, int, int, androidx.constraintlayout.solver.widgets.c):void");
    }
}
