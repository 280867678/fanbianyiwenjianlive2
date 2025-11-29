package com.alipay.p094b.p095a.p096a.p100c;

import android.content.Context;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.p094b.p095a.p096a.p097a.p098a.C1394c;
import java.util.HashMap;

/* renamed from: com.alipay.b.a.a.c.a */
/* loaded from: classes.dex */
public class C1400a {
    /* renamed from: a */
    public static String m29030a(Context context, String str, String str2) {
        String a;
        synchronized (C1400a.class) {
            String str3 = null;
            if (context != null) {
                if (!C1391a.m29114a(str) && !C1391a.m29114a(str2)) {
                    try {
                        a = C1404e.m29024a(context, str, str2, "");
                    } catch (Throwable unused) {
                    }
                    if (C1391a.m29114a(a)) {
                        return null;
                    }
                    str3 = C1394c.m29096b(C1394c.m29101a(), a);
                    return str3;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static void m29029a(Context context, String str, String str2, String str3) {
        synchronized (C1400a.class) {
            if (!C1391a.m29114a(str) && !C1391a.m29114a(str2) && context != null) {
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
