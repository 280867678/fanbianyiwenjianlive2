package com.alipay.mobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.p095a.C1579a;
import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.sdk.p113a.C1635b;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SecurityClientMobile {
    public static synchronized String GetApdid(Context context, Map<String, String> map) {
        String a;
        synchronized (SecurityClientMobile.class) {
            HashMap hashMap = new HashMap();
            hashMap.put(C1635b.f11124g, C1603a.m32955a(map, C1635b.f11124g, ""));
            hashMap.put("tid", C1603a.m32955a(map, "tid", ""));
            hashMap.put("userId", C1603a.m32955a(map, "userId", ""));
            APSecuritySdk.getInstance(context).initToken(0, hashMap, null);
            a = C1579a.m33059a(context);
        }
        return a;
    }
}
