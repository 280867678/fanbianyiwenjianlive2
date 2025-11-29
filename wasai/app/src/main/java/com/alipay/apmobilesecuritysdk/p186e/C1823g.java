package com.alipay.apmobilesecuritysdk.p186e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.p188b.p189a.p190a.p191a.p192a.C1834c;
import com.alipay.p188b.p189a.p190a.p194c.C1844e;

/* renamed from: com.alipay.apmobilesecuritysdk.e.g */
/* loaded from: classes.dex */
public final class C1823g {
    /* renamed from: a */
    public static synchronized String m16669a(Context context, String str) {
        synchronized (C1823g.class) {
            String a = C1844e.m16525a(context, "openapi_file_pri", "openApi" + str, "");
            if (C1831a.m16621a(a)) {
                return "";
            }
            String b = C1834c.m16602b(C1834c.m16608a(), a);
            return C1831a.m16621a(b) ? "" : b;
        }
    }

    /* renamed from: a */
    public static synchronized void m16671a() {
        synchronized (C1823g.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m16670a(Context context) {
        synchronized (C1823g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (edit != null) {
                edit.clear();
                edit.commit();
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m16668a(Context context, String str, String str2) {
        synchronized (C1823g.class) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
                if (edit != null) {
                    edit.putString("openApi" + str, C1834c.m16606a(C1834c.m16608a(), str2));
                    edit.commit();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
