package com.alipay.apmobilesecuritysdk.p063d;

import android.content.Context;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.p066b.p067a.p068a.p071b.C2693a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.a */
/* loaded from: classes2.dex */
public final class C2669a {
    /* renamed from: a */
    public static synchronized Map<String, String> m67089a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C2669a.class) {
            String a = C2688a.m67001a(map, "appchannel", "");
            hashMap = new HashMap();
            hashMap.put("AA1", context.getPackageName());
            C2693a.m66984a();
            hashMap.put("AA2", C2693a.m66983a(context));
            hashMap.put("AA3", "APPSecuritySDK-ALIPAYSDK");
            hashMap.put("AA4", "3.4.0.201910161639");
            hashMap.put("AA6", a);
        }
        return hashMap;
    }
}
