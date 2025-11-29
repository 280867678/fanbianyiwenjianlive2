package tencent.p581s;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import tencent.p583s1.outline;

/* renamed from: tencent.s.a */
/* loaded from: classes.dex */
public final class C5249a {
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02c4, code lost:
        if (r3[r16].f25635d.f25633b == r9) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0144, code lost:
        if (r4[r2].f25635d.f25633b == r5) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0494 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0500 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0614 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0726 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0762 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x077f A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m3674a(tencent.p767y.ConstraintWidgetContainer r38, tencent.p736x.LinearSystem r39, int r40) {
        /*
            Method dump skipped, instructions count: 1934
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p581s.C5249a.m3674a(tencent.y.e, tencent.x.d, int):void");
    }

    /* renamed from: b */
    public static String m3673b() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        StringBuilder T = outline.m3646T(".(");
        T.append(stackTraceElement.getFileName());
        T.append(":");
        T.append(stackTraceElement.getLineNumber());
        T.append(")");
        return T.toString();
    }

    /* renamed from: c */
    public static String m3672c(Context context, int i) {
        if (i == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i);
        } catch (Exception unused) {
            return outline.m3595w("?", i);
        }
    }

    /* renamed from: d */
    public static String m3671d(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    /* renamed from: e */
    public static String m3670e(MotionLayout motionLayout, int i) {
        return i == -1 ? "UNDEFINED" : motionLayout.getContext().getResources().getResourceEntryName(i);
    }
}
