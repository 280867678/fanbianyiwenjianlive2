package com.alipay.apmobilesecuritysdk.p064e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.p066b.p067a.p068a.p069a.p070a.C2691c;
import com.alipay.p066b.p067a.p068a.p072c.C2701e;

/* renamed from: com.alipay.apmobilesecuritysdk.e.g */
/* loaded from: classes2.dex */
public final class C2680g {
    /* renamed from: a */
    public static synchronized String m67052a(Context context, String str) {
        synchronized (C2680g.class) {
            String a = C2701e.m66914a(context, "openapi_file_pri", "openApi" + str, "");
            if (C2688a.m67004a(a)) {
                return "";
            }
            String b = C2691c.m66986b(C2691c.m66991a(), a);
            return C2688a.m67004a(b) ? "" : b;
        }
    }

    /* renamed from: a */
    public static synchronized void m67054a() {
        synchronized (C2680g.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m67053a(Context context) {
        synchronized (C2680g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (edit != null) {
                edit.clear();
                edit.commit();
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m67051a(Context context, String str, String str2) {
        synchronized (C2680g.class) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
                if (edit != null) {
                    edit.putString("openApi" + str, C2691c.m66989a(C2691c.m66991a(), str2));
                    edit.commit();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
