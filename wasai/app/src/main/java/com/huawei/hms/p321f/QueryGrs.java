package com.huawei.hms.p321f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.p300a.AbstractC3177a;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.hms.support.p344d.HMSLog;
import org.slf4j.Logger;

/* renamed from: com.huawei.hms.f.f */
/* loaded from: classes.dex */
public abstract class QueryGrs {
    /* renamed from: a */
    public static String m8996a(Context context) {
        String a = AbstractC3177a.m9483a(context).mo9478a("region");
        if (TextUtils.isEmpty(a)) {
            HMSLog.m7977b("QueryGrs", "The data storage region is empty.");
            return "";
        }
        GrsBaseInfo grsBaseInfo = new GrsBaseInfo();
        grsBaseInfo.setSerCountry(a);
        String synGetGrsUrl = new GrsClient(context, grsBaseInfo).synGetGrsUrl("com.huawei.hms.opendevicesdk", Logger.ROOT_LOGGER_NAME);
        if (TextUtils.isEmpty(synGetGrsUrl)) {
            HMSLog.m7977b("QueryGrs", "Query Grs base url is empty.");
            return "";
        }
        HMSLog.m7977b("QueryGrs", "Query Grs base url: " + synGetGrsUrl);
        return synGetGrsUrl;
    }
}
