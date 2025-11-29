package com.alipay.security.mobile.module.p049c;

import android.content.Context;
import com.alipay.security.mobile.module.p046a.C1027a;
import com.alipay.security.mobile.module.p046a.p047a.C1030c;
import java.util.HashMap;

/* renamed from: com.alipay.security.mobile.module.c.d */
public final class C1039d {
    /* renamed from: a */
    public static synchronized void m1553a(Context context, String str, String str2, String str3) {
        synchronized (C1039d.class) {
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
