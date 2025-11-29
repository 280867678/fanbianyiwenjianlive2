package com.alipay.apmobilesecuritysdk.p323e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.alipay.security.mobile.module.p325a.p326a.C2657c;
import com.alipay.security.mobile.module.p328c.C2667e;

/* renamed from: com.alipay.apmobilesecuritysdk.e.g */
/* loaded from: classes.dex */
public final class C2546g {
    /* renamed from: a */
    public static synchronized String m35769a(Context context, String str) {
        synchronized (C2546g.class) {
            String a = C2667e.m35231a(context, "openapi_file_pri", "openApi" + str, "");
            if (C2654a.m35321a(a)) {
                return "";
            }
            String b = C2657c.m35303b(C2657c.m35308a(), a);
            return C2654a.m35321a(b) ? "" : b;
        }
    }

    /* renamed from: a */
    public static synchronized void m35771a() {
        synchronized (C2546g.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m35770a(Context context) {
        synchronized (C2546g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (edit != null) {
                edit.clear();
                edit.commit();
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m35768a(Context context, String str, String str2) {
        synchronized (C2546g.class) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
                if (edit != null) {
                    edit.putString("openApi" + str, C2657c.m35306a(C2657c.m35308a(), str2));
                    edit.commit();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
