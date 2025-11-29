package com.alipay.p066b.p067a.p068a.p072c;

import android.content.Context;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.p066b.p067a.p068a.p069a.p070a.C2691c;
import java.util.HashMap;

/* renamed from: com.alipay.b.a.a.c.d */
/* loaded from: classes2.dex */
public final class C2700d {
    /* renamed from: a */
    public static synchronized void m66915a(Context context, String str, String str2, String str3) {
        synchronized (C2700d.class) {
            if (!C2688a.m67004a(str)) {
                if (!C2688a.m67004a(str2) && context != null) {
                    try {
                        String a = C2691c.m66989a(C2691c.m66991a(), str3);
                        HashMap hashMap = new HashMap();
                        hashMap.put(str2, a);
                        C2701e.m66913a(context, str, hashMap);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }
}
