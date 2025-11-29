package com.huawei.hms.push;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.aaid.p310d.ProxyCenter;
import com.huawei.hms.aaid.p310d.PushProxy;
import com.huawei.hms.push.p334a.p335a.PushAnalyticsCenter;
import com.huawei.hms.push.p334a.p335a.PushBaseAnalytics;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.push.j */
/* loaded from: classes.dex */
public class PushAnalyticsUtils {
    /* renamed from: a */
    public static void m8167a(Context context, String str, String str2, PushSelfShowMessage nVar) {
        PushBaseAnalytics b = PushAnalyticsCenter.m8198a().m8197b();
        if (b == null) {
            HMSLog.m7977b("PushAnalyticsUtils", "Not support report BI");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("msgId", nVar.m8151a());
        bundle.putString("sdkVer", String.valueOf(50002300));
        bundle.putString("cmd", nVar.m8131j());
        bundle.putString("pkgName", context.getPackageName());
        bundle.putString("notifyId", str2);
        bundle.putString("ueid", nVar.m8116w());
        bundle.putString("aaid", HmsInstanceId.m9328a(context).m9329a());
        bundle.putString("eventId", str);
        PushProxy b2 = ProxyCenter.m9307a().m9306b();
        if (b2 != null) {
            bundle.putInt("proxyType", b2.m9304a());
        }
        b.m8195a(context, bundle);
    }
}
