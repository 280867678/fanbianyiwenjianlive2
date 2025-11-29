package com.vivo.push.p424g;

import android.content.Context;

/* renamed from: com.vivo.push.g.e */
/* loaded from: classes2.dex */
public class NotifyUtil {

    /* renamed from: a */
    private static BaseNotifyDataAdapter f19219a = null;

    /* renamed from: b */
    private static BaseNotifyLayoutAdapter f19220b = null;

    /* renamed from: c */
    private static String f19221c = "com.vivo.push.util.NotifyDataAdapter";

    /* renamed from: d */
    private static String f19222d = "com.vivo.push.util.NotifyLayoutAdapter";

    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Object m5192a(java.lang.String r1, java.lang.Object r2) {
        /*
            r0 = 0
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: Exception -> 0x0006
            goto L_0x0007
        L_0x0006:
            r1 = r0
        L_0x0007:
            if (r1 == 0) goto L_0x000e
            java.lang.Object r1 = r1.newInstance()     // Catch: Exception -> 0x000e
            goto L_0x000f
        L_0x000e:
            r1 = r0
        L_0x000f:
            if (r1 != 0) goto L_0x0012
            r1 = r2
        L_0x0012:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.push.p424g.NotifyUtil.m5192a(java.lang.String, java.lang.Object):java.lang.Object");
    }

    /* renamed from: c */
    private static synchronized void m5190c(Context context) {
        synchronized (NotifyUtil.class) {
            if (f19219a == null) {
                BaseNotifyDataAdapter aVar = (BaseNotifyDataAdapter) m5192a(f19221c, new DefaultNotifyDataAdapter());
                f19219a = aVar;
                aVar.mo5164a(context);
            }
            if (f19220b == null) {
                BaseNotifyLayoutAdapter bVar = (BaseNotifyLayoutAdapter) m5192a(f19222d, new DefaultNotifyLayoutAdapter());
                f19220b = bVar;
                bVar.mo5158a(context);
            }
        }
    }

    /* renamed from: a */
    public static BaseNotifyDataAdapter m5193a(Context context) {
        m5190c(context);
        return f19219a;
    }

    /* renamed from: b */
    public static BaseNotifyLayoutAdapter m5191b(Context context) {
        m5190c(context);
        return f19220b;
    }
}
