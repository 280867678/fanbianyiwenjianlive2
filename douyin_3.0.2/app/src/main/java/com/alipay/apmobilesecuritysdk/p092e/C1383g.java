package com.alipay.apmobilesecuritysdk.p092e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.p094b.p095a.p096a.p097a.p098a.C1394c;
import com.alipay.p094b.p095a.p096a.p100c.C1404e;

/* renamed from: com.alipay.apmobilesecuritysdk.e.g */
/* loaded from: classes.dex */
public final class C1383g {
    /* renamed from: a */
    public static synchronized String m29162a(Context context, String str) {
        synchronized (C1383g.class) {
            String a = C1404e.m29024a(context, "openapi_file_pri", "openApi" + str, "");
            if (C1391a.m29114a(a)) {
                return "";
            }
            String b = C1394c.m29096b(C1394c.m29101a(), a);
            return C1391a.m29114a(b) ? "" : b;
        }
    }

    /* renamed from: a */
    public static synchronized void m29164a() {
        synchronized (C1383g.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m29163a(Context context) {
        synchronized (C1383g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (edit != null) {
                edit.clear();
                edit.commit();
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m29161a(Context context, String str, String str2) {
        synchronized (C1383g.class) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
                if (edit != null) {
                    edit.putString("openApi" + str, C1394c.m29099a(C1394c.m29101a(), str2));
                    edit.commit();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
