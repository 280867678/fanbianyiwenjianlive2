package com.alipay.apmobilesecuritysdk.p091d;

import android.content.Context;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.p094b.p095a.p096a.p099b.C1396a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.a */
/* loaded from: classes.dex */
public final class C1372a {
    /* renamed from: a */
    public static synchronized Map<String, String> m29199a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C1372a.class) {
            String a = C1391a.m29111a(map, "appchannel", "");
            hashMap = new HashMap();
            hashMap.put("AA1", context.getPackageName());
            C1396a.m29094a();
            hashMap.put("AA2", C1396a.m29093a(context));
            hashMap.put("AA3", "APPSecuritySDK-ALIPAYSDK");
            hashMap.put("AA4", "3.4.0.201910161639");
            hashMap.put("AA6", a);
        }
        return hashMap;
    }
}
