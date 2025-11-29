package com.alipay.mobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.p182a.C1807a;
import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SecurityClientMobile {
    public static synchronized String GetApdid(Context context, Map<String, String> map) {
        String a;
        synchronized (SecurityClientMobile.class) {
            HashMap hashMap = new HashMap();
            hashMap.put("utdid", C1831a.m16618a(map, "utdid", ""));
            hashMap.put("tid", C1831a.m16618a(map, "tid", ""));
            hashMap.put("userId", C1831a.m16618a(map, "userId", ""));
            APSecuritySdk.getInstance(context).initToken(0, hashMap, null);
            a = C1807a.m16730a(context);
        }
        return a;
    }
}
