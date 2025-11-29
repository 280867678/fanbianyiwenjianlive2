package com.alipay.mobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.p319a.C2530a;
import com.alipay.security.mobile.module.p325a.C2654a;
import com.lody.virtual.client.stub.ChooseTypeAndAccountActivity;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SecurityClientMobile {
    public static synchronized String GetApdid(Context context, Map<String, String> map) {
        String a;
        synchronized (SecurityClientMobile.class) {
            HashMap hashMap = new HashMap();
            hashMap.put("utdid", C2654a.m35318a(map, "utdid", ""));
            hashMap.put("tid", C2654a.m35318a(map, "tid", ""));
            hashMap.put(ChooseTypeAndAccountActivity.KEY_USER_ID, C2654a.m35318a(map, ChooseTypeAndAccountActivity.KEY_USER_ID, ""));
            APSecuritySdk.getInstance(context).initToken(0, hashMap, null);
            a = C2530a.m35822a(context);
        }
        return a;
    }
}
