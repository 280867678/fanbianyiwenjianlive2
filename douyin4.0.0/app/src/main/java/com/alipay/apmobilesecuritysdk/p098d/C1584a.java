package com.alipay.apmobilesecuritysdk.p098d;

import android.content.Context;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.p101b.p102a.p103a.p106b.C1608a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.a */
/* loaded from: classes.dex */
public final class C1584a {
    /* renamed from: a */
    public static synchronized Map<String, String> m33043a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (C1584a.class) {
            String a = C1603a.m32955a(map, "appchannel", "");
            hashMap = new HashMap();
            hashMap.put("AA1", context.getPackageName());
            C1608a.m32938a();
            hashMap.put("AA2", C1608a.m32937a(context));
            hashMap.put("AA3", "APPSecuritySDK-ALIPAYSDK");
            hashMap.put("AA4", "3.4.0.201910161639");
            hashMap.put("AA6", a);
        }
        return hashMap;
    }
}
