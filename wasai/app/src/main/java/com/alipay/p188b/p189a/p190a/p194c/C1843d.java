package com.alipay.p188b.p189a.p190a.p194c;

import android.content.Context;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.p188b.p189a.p190a.p191a.p192a.C1834c;
import java.util.HashMap;

/* renamed from: com.alipay.b.a.a.c.d */
/* loaded from: classes.dex */
public final class C1843d {
    /* renamed from: a */
    public static synchronized void m16526a(Context context, String str, String str2, String str3) {
        synchronized (C1843d.class) {
            if (!C1831a.m16621a(str)) {
                if (!C1831a.m16621a(str2) && context != null) {
                    try {
                        String a = C1834c.m16606a(C1834c.m16608a(), str3);
                        HashMap hashMap = new HashMap();
                        hashMap.put(str2, a);
                        C1844e.m16524a(context, str, hashMap);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }
}
