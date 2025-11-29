package com.alipay.p188b.p189a.p190a.p194c;

import android.content.Context;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import com.alipay.p188b.p189a.p190a.p191a.p192a.C1834c;
import java.util.HashMap;

/* renamed from: com.alipay.b.a.a.c.a */
/* loaded from: classes.dex */
public class C1840a {
    /* renamed from: a */
    public static String m16531a(Context context, String str, String str2) {
        String a;
        synchronized (C1840a.class) {
            String str3 = null;
            if (context != null) {
                if (!C1831a.m16621a(str) && !C1831a.m16621a(str2)) {
                    try {
                        a = C1844e.m16525a(context, str, str2, "");
                    } catch (Throwable unused) {
                    }
                    if (C1831a.m16621a(a)) {
                        return null;
                    }
                    str3 = C1834c.m16602b(C1834c.m16608a(), a);
                    return str3;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static void m16530a(Context context, String str, String str2, String str3) {
        synchronized (C1840a.class) {
            if (!C1831a.m16621a(str) && !C1831a.m16621a(str2) && context != null) {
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
