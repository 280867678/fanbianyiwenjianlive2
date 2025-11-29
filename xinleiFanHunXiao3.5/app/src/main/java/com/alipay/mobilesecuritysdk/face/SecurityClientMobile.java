package com.alipay.mobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.p011a.C0953a;
import com.alipay.sdk.cons.C1002b;
import com.alipay.security.mobile.module.p017a.C1081a;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SecurityClientMobile {
    public static synchronized String GetApdid(Context context, Map<String, String> map) {
        String a;
        synchronized (SecurityClientMobile.class) {
            HashMap hashMap = new HashMap();
            hashMap.put(C1002b.f438g, C1081a.m1888a(map, C1002b.f438g, ""));
            hashMap.put("tid", C1081a.m1888a(map, "tid", ""));
            hashMap.put("userId", C1081a.m1888a(map, "userId", ""));
            APSecuritySdk.getInstance(context).initToken(0, hashMap, null);
            a = C0953a.m2411a(context);
        }
        return a;
    }
}
