package com.alipay.p101b.p102a.p103a.p107c;

import android.content.Context;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.p101b.p102a.p103a.p104a.p105a.C1606c;
import java.util.HashMap;

/* renamed from: com.alipay.b.a.a.c.a */
/* loaded from: classes.dex */
public class C1612a {
    /* renamed from: a */
    public static String m32874a(Context context, String str, String str2) {
        String a;
        synchronized (C1612a.class) {
            String str3 = null;
            if (context != null) {
                if (!C1603a.m32958a(str) && !C1603a.m32958a(str2)) {
                    try {
                        a = C1616e.m32868a(context, str, str2, "");
                    } catch (Throwable unused) {
                    }
                    if (C1603a.m32958a(a)) {
                        return null;
                    }
                    str3 = C1606c.m32940b(C1606c.m32945a(), a);
                    return str3;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static void m32873a(Context context, String str, String str2, String str3) {
        synchronized (C1612a.class) {
            if (!C1603a.m32958a(str) && !C1603a.m32958a(str2) && context != null) {
                try {
                    String a = C1606c.m32943a(C1606c.m32945a(), str3);
                    HashMap hashMap = new HashMap();
                    hashMap.put(str2, a);
                    C1616e.m32867a(context, str, hashMap);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
