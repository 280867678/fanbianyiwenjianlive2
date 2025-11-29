package com.alipay.apmobilesecuritysdk.p044e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.security.mobile.module.p046a.C1027a;
import com.alipay.security.mobile.module.p046a.p047a.C1030c;
import com.alipay.security.mobile.module.p049c.C1040e;

/* renamed from: com.alipay.apmobilesecuritysdk.e.g */
public final class C0923g {
    /* renamed from: a */
    public static synchronized String m992a(Context context, String str) {
        synchronized (C0923g.class) {
            String a = C1040e.m1554a(context, "openapi_file_pri", "openApi" + str, "");
            if (C1027a.m1466a(a)) {
                return "";
            }
            String b = C1030c.m1481b(C1030c.m1477a(), a);
            return C1027a.m1466a(b) ? "" : b;
        }
    }

    /* renamed from: a */
    public static synchronized void m993a() {
        synchronized (C0923g.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m994a(Context context) {
        synchronized (C0923g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (edit != null) {
                edit.clear();
                edit.commit();
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m995a(Context context, String str, String str2) {
        synchronized (C0923g.class) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
                if (edit != null) {
                    edit.putString("openApi" + str, C1030c.m1478a(C1030c.m1477a(), str2));
                    edit.commit();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
