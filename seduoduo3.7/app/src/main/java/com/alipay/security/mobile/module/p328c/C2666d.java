package com.alipay.security.mobile.module.p328c;

import android.content.Context;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.alipay.security.mobile.module.p325a.p326a.C2657c;
import java.util.HashMap;

/* renamed from: com.alipay.security.mobile.module.c.d */
/* loaded from: classes.dex */
public final class C2666d {
    /* renamed from: a */
    public static synchronized void m35232a(Context context, String str, String str2, String str3) {
        synchronized (C2666d.class) {
            if (!C2654a.m35321a(str)) {
                if (!C2654a.m35321a(str2) && context != null) {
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
}
