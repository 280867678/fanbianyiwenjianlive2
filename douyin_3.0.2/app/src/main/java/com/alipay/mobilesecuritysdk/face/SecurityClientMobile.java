package com.alipay.mobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.p088a.C1367a;
import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.sdk.p106a.C1423b;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SecurityClientMobile {
    public static synchronized String GetApdid(Context context, Map<String, String> map) {
        String a;
        synchronized (SecurityClientMobile.class) {
            HashMap hashMap = new HashMap();
            hashMap.put(C1423b.f9594g, C1391a.m29111a(map, C1423b.f9594g, ""));
            hashMap.put("tid", C1391a.m29111a(map, "tid", ""));
            hashMap.put("userId", C1391a.m29111a(map, "userId", ""));
            APSecuritySdk.getInstance(context).initToken(0, hashMap, null);
            a = C1367a.m29215a(context);
        }
        return a;
    }
}
