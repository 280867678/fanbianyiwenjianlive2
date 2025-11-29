package com.alipay.apmobilesecuritysdk.p091d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p090c.C1370b;
import com.alipay.p094b.p095a.p096a.p099b.C1397b;
import com.alipay.p094b.p095a.p096a.p099b.C1399d;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.d */
/* loaded from: classes.dex */
public final class C1375d {
    /* renamed from: a */
    public static synchronized Map<String, String> m29196a() {
        HashMap hashMap;
        synchronized (C1375d.class) {
            hashMap = new HashMap();
            try {
                new C1370b();
                hashMap.put("AE16", "");
            } catch (Throwable unused) {
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m29195a(Context context) {
        HashMap hashMap;
        synchronized (C1375d.class) {
            C1399d.m29047a();
            C1397b.m29092a();
            hashMap = new HashMap();
            hashMap.put("AE1", C1399d.m29044b());
            StringBuilder sb = new StringBuilder();
            sb.append(C1399d.m29043c() ? "1" : "0");
            hashMap.put("AE2", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C1399d.m29046a(context) ? "1" : "0");
            hashMap.put("AE3", sb2.toString());
            hashMap.put("AE4", C1399d.m29042d());
            hashMap.put("AE5", C1399d.m29041e());
            hashMap.put("AE6", C1399d.m29040f());
            hashMap.put("AE7", C1399d.m29039g());
            hashMap.put("AE8", C1399d.m29038h());
            hashMap.put("AE9", C1399d.m29037i());
            hashMap.put("AE10", C1399d.m29036j());
            hashMap.put("AE11", C1399d.m29035k());
            hashMap.put("AE12", C1399d.m29034l());
            hashMap.put("AE13", C1399d.m29033m());
            hashMap.put("AE14", C1399d.m29032n());
            hashMap.put("AE15", C1399d.m29031o());
            hashMap.put("AE21", C1397b.m29079g());
        }
        return hashMap;
    }
}
