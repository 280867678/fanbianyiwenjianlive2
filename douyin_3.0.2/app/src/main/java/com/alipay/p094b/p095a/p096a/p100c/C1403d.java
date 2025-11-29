package com.alipay.p094b.p095a.p096a.p100c;

import android.content.Context;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.p094b.p095a.p096a.p097a.p098a.C1394c;
import java.util.HashMap;

/* renamed from: com.alipay.b.a.a.c.d */
/* loaded from: classes.dex */
public final class C1403d {
    /* renamed from: a */
    public static synchronized void m29025a(Context context, String str, String str2, String str3) {
        synchronized (C1403d.class) {
            if (!C1391a.m29114a(str)) {
                if (!C1391a.m29114a(str2) && context != null) {
                    try {
                        String a = C1394c.m29099a(C1394c.m29101a(), str3);
                        HashMap hashMap = new HashMap();
                        hashMap.put(str2, a);
                        C1404e.m29023a(context, str, hashMap);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }
}
