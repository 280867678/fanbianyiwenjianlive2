package com.alipay.apmobilesecuritysdk.p015e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.security.mobile.module.p017a.C1081a;
import com.alipay.security.mobile.module.p017a.p018a.C1084c;
import com.alipay.security.mobile.module.p020c.C1094e;

/* renamed from: com.alipay.apmobilesecuritysdk.e.g */
/* loaded from: classes.dex */
public final class C0969g {
    /* renamed from: a */
    public static synchronized String m2485a(Context context, String str) {
        synchronized (C0969g.class) {
            String a = C1094e.m1928a(context, "openapi_file_pri", "openApi" + str, "");
            if (C1081a.m2018a(a)) {
                return "";
            }
            String b = C1084c.m2000b(C1084c.m2005a(), a);
            return C1081a.m2018a(b) ? "" : b;
        }
    }

    /* renamed from: a */
    public static synchronized void m2487a() {
        synchronized (C0969g.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m2486a(Context context) {
        synchronized (C0969g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (edit != null) {
                edit.clear();
                edit.commit();
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m2484a(Context context, String str, String str2) {
        synchronized (C0969g.class) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
                if (edit != null) {
                    edit.putString("openApi" + str, C1084c.m2003a(C1084c.m2005a(), str2));
                    edit.commit();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
