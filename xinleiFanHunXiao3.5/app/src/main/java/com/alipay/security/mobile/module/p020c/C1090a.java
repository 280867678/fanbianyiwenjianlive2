package com.alipay.security.mobile.module.p020c;

import android.content.Context;
import com.alipay.security.mobile.module.p017a.C1081a;
import com.alipay.security.mobile.module.p017a.p018a.C1084c;
import java.util.HashMap;

/* renamed from: com.alipay.security.mobile.module.c.a */
/* loaded from: classes.dex */
public class C1090a {
    /* renamed from: a */
    public static String m1807a(Context context, String str, String str2) {
        String a;
        synchronized (C1090a.class) {
            String str3 = null;
            if (context != null) {
                if (!C1081a.m1891a(str) && !C1081a.m1891a(str2)) {
                    try {
                        a = C1094e.m1801a(context, str, str2, "");
                    } catch (Throwable unused) {
                    }
                    if (C1081a.m1891a(a)) {
                        return null;
                    }
                    str3 = C1084c.m1873b(C1084c.m1878a(), a);
                    return str3;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static void m1806a(Context context, String str, String str2, String str3) {
        synchronized (C1090a.class) {
            if (!C1081a.m1891a(str) && !C1081a.m1891a(str2) && context != null) {
                try {
                    String a = C1084c.m1876a(C1084c.m1878a(), str3);
                    HashMap hashMap = new HashMap();
                    hashMap.put(str2, a);
                    C1094e.m1800a(context, str, hashMap);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
