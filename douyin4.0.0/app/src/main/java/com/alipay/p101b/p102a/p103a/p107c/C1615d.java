package com.alipay.p101b.p102a.p103a.p107c;

import android.content.Context;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.p101b.p102a.p103a.p104a.p105a.C1606c;
import java.util.HashMap;

/* renamed from: com.alipay.b.a.a.c.d */
/* loaded from: classes.dex */
public final class C1615d {
    /* renamed from: a */
    public static synchronized void m32869a(Context context, String str, String str2, String str3) {
        synchronized (C1615d.class) {
            if (!C1603a.m32958a(str)) {
                if (!C1603a.m32958a(str2) && context != null) {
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
}
