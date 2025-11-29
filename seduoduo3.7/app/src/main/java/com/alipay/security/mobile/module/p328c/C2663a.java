package com.alipay.security.mobile.module.p328c;

import android.content.Context;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.alipay.security.mobile.module.p325a.p326a.C2657c;
import java.util.HashMap;

/* renamed from: com.alipay.security.mobile.module.c.a */
/* loaded from: classes.dex */
public class C2663a {
    /* renamed from: a */
    public static String m35237a(Context context, String str, String str2) {
        String a;
        synchronized (C2663a.class) {
            String str3 = null;
            if (context != null) {
                if (!C2654a.m35321a(str) && !C2654a.m35321a(str2)) {
                    try {
                        a = C2667e.m35231a(context, str, str2, "");
                    } catch (Throwable unused) {
                    }
                    if (C2654a.m35321a(a)) {
                        return null;
                    }
                    str3 = C2657c.m35303b(C2657c.m35308a(), a);
                    return str3;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static void m35236a(Context context, String str, String str2, String str3) {
        synchronized (C2663a.class) {
            if (!C2654a.m35321a(str) && !C2654a.m35321a(str2) && context != null) {
                try {
                    String a = C2657c.m35306a(C2657c.m35308a(), str3);
                    HashMap hashMap = new HashMap();
                    hashMap.put(str2, a);
                    C2667e.m35230a(context, str, hashMap);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
