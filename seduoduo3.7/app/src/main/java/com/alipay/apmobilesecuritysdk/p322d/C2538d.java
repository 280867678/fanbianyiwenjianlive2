package com.alipay.apmobilesecuritysdk.p322d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p321c.C2533b;
import com.alipay.security.mobile.module.p327b.C2660b;
import com.alipay.security.mobile.module.p327b.C2662d;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.d */
/* loaded from: classes.dex */
public final class C2538d {
    /* renamed from: a */
    public static synchronized Map<String, String> m35803a() {
        HashMap hashMap;
        synchronized (C2538d.class) {
            hashMap = new HashMap();
            try {
                new C2533b();
                hashMap.put("AE16", "");
            } catch (Throwable unused) {
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m35802a(Context context) {
        HashMap hashMap;
        synchronized (C2538d.class) {
            C2662d.m35254a();
            C2660b.m35299a();
            hashMap = new HashMap();
            hashMap.put("AE1", C2662d.m35251b());
            StringBuilder sb = new StringBuilder();
            sb.append(C2662d.m35250c() ? "1" : "0");
            hashMap.put("AE2", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C2662d.m35253a(context) ? "1" : "0");
            hashMap.put("AE3", sb2.toString());
            hashMap.put("AE4", C2662d.m35249d());
            hashMap.put("AE5", C2662d.m35248e());
            hashMap.put("AE6", C2662d.m35247f());
            hashMap.put("AE7", C2662d.m35246g());
            hashMap.put("AE8", C2662d.m35245h());
            hashMap.put("AE9", C2662d.m35244i());
            hashMap.put("AE10", C2662d.m35243j());
            hashMap.put("AE11", C2662d.m35242k());
            hashMap.put("AE12", C2662d.m35241l());
            hashMap.put("AE13", C2662d.m35240m());
            hashMap.put("AE14", C2662d.m35239n());
            hashMap.put("AE15", C2662d.m35238o());
            hashMap.put("AE21", C2660b.m35286g());
        }
        return hashMap;
    }
}
