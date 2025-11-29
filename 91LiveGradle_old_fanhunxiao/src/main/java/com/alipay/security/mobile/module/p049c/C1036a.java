package com.alipay.security.mobile.module.p049c;

import android.content.Context;
import com.alipay.security.mobile.module.p046a.C1027a;
import com.alipay.security.mobile.module.p046a.p047a.C1030c;
import java.util.HashMap;

/* renamed from: com.alipay.security.mobile.module.c.a */
public class C1036a {
    /* renamed from: a */
    public static String m1548a(Context context, String str, String str2) {
        synchronized (C1036a.class) {
            String str3 = null;
            if (context != null) {
                if (!C1027a.m1466a(str) && !C1027a.m1466a(str2)) {
                    try {
                        String a = C1040e.m1554a(context, str, str2, "");
                        if (C1027a.m1466a(a)) {
                            return null;
                        }
                        str3 = C1030c.m1481b(C1030c.m1477a(), a);
                        return str3;
                    } catch (Throwable unused) {
                    }
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static void m1549a(Context context, String str, String str2, String str3) {
        synchronized (C1036a.class) {
            if (!C1027a.m1466a(str) && !C1027a.m1466a(str2) && context != null) {
                try {
                    String a = C1030c.m1478a(C1030c.m1477a(), str3);
                    HashMap hashMap = new HashMap();
                    hashMap.put(str2, a);
                    C1040e.m1555a(context, str, hashMap);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
