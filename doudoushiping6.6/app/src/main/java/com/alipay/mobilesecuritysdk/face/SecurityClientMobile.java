package com.alipay.mobilesecuritysdk.face;

import android.content.Context;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.p060a.C2664a;
import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.sdk.p078a.C2720b;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class SecurityClientMobile {
    public static synchronized String GetApdid(Context context, Map<String, String> map) {
        String a;
        synchronized (SecurityClientMobile.class) {
            HashMap hashMap = new HashMap();
            hashMap.put(C2720b.f5366g, C2688a.m67001a(map, C2720b.f5366g, ""));
            hashMap.put("tid", C2688a.m67001a(map, "tid", ""));
            hashMap.put(TopicDb.COLUMN_NAME_USERID, C2688a.m67001a(map, TopicDb.COLUMN_NAME_USERID, ""));
            APSecuritySdk.getInstance(context).initToken(0, hashMap, null);
            a = C2664a.m67105a(context);
        }
        return a;
    }
}
