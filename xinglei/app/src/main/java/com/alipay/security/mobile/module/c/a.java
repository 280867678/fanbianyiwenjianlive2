package com.alipay.security.mobile.module.c;

import android.content.Context;
import com.alipay.security.mobile.module.a.a.c;
import java.util.HashMap;

/* loaded from: classes.dex */
public class a {
    public static String a(Context context, String str, String str2) {
        String a;
        synchronized (a.class) {
            String str3 = null;
            if (context != null) {
                if (!com.alipay.security.mobile.module.a.a.a(str) && !com.alipay.security.mobile.module.a.a.a(str2)) {
                    try {
                        a = e.a(context, str, str2, "");
                    } catch (Throwable unused) {
                    }
                    if (com.alipay.security.mobile.module.a.a.a(a)) {
                        return null;
                    }
                    str3 = c.b(c.a(), a);
                    return str3;
                }
            }
            return null;
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        synchronized (a.class) {
            if (!com.alipay.security.mobile.module.a.a.a(str) && !com.alipay.security.mobile.module.a.a.a(str2) && context != null) {
                try {
                    String a = c.a(c.a(), str3);
                    HashMap hashMap = new HashMap();
                    hashMap.put(str2, a);
                    e.a(context, str, hashMap);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
