package com.alipay.mobilesecuritysdk.face;

import android.content.Context;
import c.a.b.c.b;
import com.alipay.apmobilesecuritysdk.a.a;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SecurityClientMobile {
    public static synchronized String GetApdid(Context context, Map<String, String> map) {
        String a2;
        synchronized (SecurityClientMobile.class) {
            HashMap hashMap = new HashMap();
            hashMap.put(b.g, c.a.c.a.a.a.b.a(map, b.g, ""));
            hashMap.put("tid", c.a.c.a.a.a.b.a(map, "tid", ""));
            hashMap.put("userId", c.a.c.a.a.a.b.a(map, "userId", ""));
            APSecuritySdk.getInstance(context).initToken(0, hashMap, null);
            a2 = a.a(context);
        }
        return a2;
    }
}
