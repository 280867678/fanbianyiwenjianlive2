package com.alipay.security.mobile.module.p020c;

import android.content.Context;
import com.alipay.security.mobile.module.p017a.C1081a;
import com.alipay.security.mobile.module.p017a.p018a.C1084c;
import java.util.HashMap;

/* renamed from: com.alipay.security.mobile.module.c.d */
/* loaded from: classes.dex */
public final class C1093d {
    /* renamed from: a */
    public static synchronized void m1802a(Context context, String str, String str2, String str3) {
        synchronized (C1093d.class) {
            if (!C1081a.m1891a(str)) {
                if (!C1081a.m1891a(str2) && context != null) {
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
}
