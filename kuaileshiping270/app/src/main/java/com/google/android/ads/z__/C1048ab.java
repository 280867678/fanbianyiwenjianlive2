package com.google.android.ads.z__;

/* renamed from: com.google.android.ads.z__.ab */
/* loaded from: classes8.dex */
public class C1048ab {
    /* renamed from: a */
    public static String m1020a(StackTraceElement[] stackTraceElementArr) {
        boolean z = false;
        C1056c cVar = new C1056c();
        long j = 0;
        boolean z2 = false;
        for (int length = stackTraceElementArr.length - 1; length >= 0; length--) {
            j++;
            String stackTraceElement = stackTraceElementArr[length].toString();
            if (stackTraceElement != null) {
                if (stackTraceElement.startsWith("com.google.android.ads.") || stackTraceElement.startsWith("com.google.android.gms.")) {
                    break;
                } else if (stackTraceElement.startsWith("android.view.View.performClick")) {
                    z = true;
                } else if (stackTraceElement.startsWith("android.view.View$PerformClick.run")) {
                    z2 = true;
                }
            }
        }
        cVar.f1146a = Long.valueOf(j);
        cVar.f1147b = Boolean.valueOf(z);
        cVar.f1148c = Boolean.valueOf(z2);
        return cVar.toString();
    }
}
