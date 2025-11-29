package com.amap.api.p213a.p214a;

import android.content.Context;

/* renamed from: com.amap.api.a.a.el */
/* loaded from: classes.dex */
public class StatisticsUtil {
    /* renamed from: a */
    public static void m15453a(Context context, boolean z) {
        try {
            String a = m15452a(z);
            StatisticsEntity jlVar = new StatisticsEntity(context, "3dmap", "6.5.0", "O001");
            jlVar.m14348a(a);
            StatisticsManager.m14343a(jlVar, context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private static String m15452a(boolean z) {
        try {
            return "{\"Quest\":" + z + "}";
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
