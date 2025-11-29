package com.alipay.mobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.p040a.C0907a;
import com.alipay.security.mobile.module.p046a.C1027a;
import java.util.HashMap;
import java.util.Map;

public class SecurityClientMobile {
    public static synchronized String GetApdid(Context context, Map<String, String> map) {
        String a;
        synchronized (SecurityClientMobile.class) {
            HashMap hashMap = new HashMap();
            hashMap.put("utdid", C1027a.m1465a(map, "utdid", ""));
            hashMap.put("tid", C1027a.m1465a(map, "tid", ""));
            hashMap.put("userId", C1027a.m1465a(map, "userId", ""));
            APSecuritySdk.getInstance(context).initToken(0, hashMap, null);
            a = C0907a.m940a(context);
        }
        return a;
    }
}
