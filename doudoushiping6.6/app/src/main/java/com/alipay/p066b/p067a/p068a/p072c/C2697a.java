package com.alipay.p066b.p067a.p068a.p072c;

import android.content.Context;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.p066b.p067a.p068a.p069a.p070a.C2691c;
import java.util.HashMap;

/* renamed from: com.alipay.b.a.a.c.a */
/* loaded from: classes2.dex */
public class C2697a {
    /* renamed from: a */
    public static String m66920a(Context context, String str, String str2) {
        String a;
        synchronized (C2697a.class) {
            String str3 = null;
            if (context != null) {
                if (!C2688a.m67004a(str) && !C2688a.m67004a(str2)) {
                    try {
                        a = C2701e.m66914a(context, str, str2, "");
                    } catch (Throwable unused) {
                    }
                    if (C2688a.m67004a(a)) {
                        return null;
                    }
                    str3 = C2691c.m66986b(C2691c.m66991a(), a);
                    return str3;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static void m66919a(Context context, String str, String str2, String str3) {
        synchronized (C2697a.class) {
            if (!C2688a.m67004a(str) && !C2688a.m67004a(str2) && context != null) {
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
