package com.amap.api.p215b.p216a;

import android.content.Context;
import com.amap.api.p215b.p219d.C2384a;

/* compiled from: StatisticsUtil.java */
/* renamed from: com.amap.api.b.a.c */
/* loaded from: classes.dex */
public class C2308c {

    /* renamed from: a */
    static C2300bu f11207a;

    /* renamed from: a */
    public static void m13347a(Context context, String str, long j, boolean z) {
        try {
            String a = m13345a(str, j, z);
            if (a != null && a.length() >= 1) {
                if (f11207a == null) {
                    f11207a = new C2300bu(context, "sea", "6.5.0", "O002");
                }
                f11207a.m13362a(a);
                C2301bv.m13357a(f11207a, context);
            }
        } catch (Throwable th) {
            C2325co.m13318a(th, "StatisticsUtil", "recordResponseAction");
        }
    }

    /* renamed from: a */
    private static String m13345a(String str, long j, boolean z) {
        try {
            return "{\"RequestPath\":\"" + str + "\",\"ResponseTime\":" + j + ",\"Success\":" + z + "}";
        } catch (Throwable th) {
            C2325co.m13318a(th, "StatisticsUtil", "generateNetWorkResponseStatisticsEntity");
            return null;
        }
    }

    /* renamed from: a */
    public static void m13344a(String str, String str2, C2384a aVar) {
        if (str != null && aVar != null) {
            String b = aVar.m13043b();
            String a = m13346a(aVar);
            if (a != null && a.length() >= 1) {
                C2226ae.m13670a(C2324cn.m13322a(true), str, b, str2, a);
            }
        }
    }

    /* renamed from: a */
    private static String m13346a(C2384a aVar) {
        if (aVar == null) {
            return null;
        }
        if (aVar.m13045a() == 0) {
            int d = aVar.m13041d();
            if (d == 0) {
                return "4";
            }
            int pow = (int) Math.pow(10.0d, Math.floor(Math.log10(d)));
            int i = (d % pow) + (pow * 4);
            return i + "";
        }
        return aVar.m13041d() + "";
    }
}
