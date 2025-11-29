package com.alipay.apmobilesecuritysdk.p099e;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.p101b.p102a.p103a.p104a.p105a.C1606c;
import com.alipay.p101b.p102a.p103a.p107c.C1616e;

/* renamed from: com.alipay.apmobilesecuritysdk.e.g */
/* loaded from: classes.dex */
public final class C1595g {
    /* renamed from: a */
    public static synchronized String m33006a(Context context, String str) {
        synchronized (C1595g.class) {
            String a = C1616e.m32868a(context, "openapi_file_pri", "openApi" + str, "");
            if (C1603a.m32958a(a)) {
                return "";
            }
            String b = C1606c.m32940b(C1606c.m32945a(), a);
            return C1603a.m32958a(b) ? "" : b;
        }
    }

    /* renamed from: a */
    public static synchronized void m33008a() {
        synchronized (C1595g.class) {
        }
    }

    /* renamed from: a */
    public static synchronized void m33007a(Context context) {
        synchronized (C1595g.class) {
            SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
            if (edit != null) {
                edit.clear();
                edit.commit();
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m33005a(Context context, String str, String str2) {
        synchronized (C1595g.class) {
            try {
                SharedPreferences.Editor edit = context.getSharedPreferences("openapi_file_pri", 0).edit();
                if (edit != null) {
                    edit.putString("openApi" + str, C1606c.m32943a(C1606c.m32945a(), str2));
                    edit.commit();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
