package com.huawei.hms.support.p343c;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.TransactionIdCreater;
import java.util.Map;

/* renamed from: com.huawei.hms.support.c.e */
/* loaded from: classes.dex */
public class HiAnalyticsInnerClient extends HiAnalyticsBase {
    /* renamed from: a */
    public static void m7980a(Context context, String str, String str2, String str3, String str4) {
        Map<String, String> a = m7982a(context, str);
        a.put("appid", str2);
        if (TextUtils.isEmpty(str3)) {
            str3 = TransactionIdCreater.m9043a(str2, str);
        }
        a.put("transId", str3);
        a.put("direction", "req");
        if (!TextUtils.isEmpty(str4)) {
            a.put("version", HiAnalyticsUtil.m7994a(str4));
        }
        HiAnalyticsUtil.m7999a().m7993b(context, "HMS_SDK_BASE_API_CALLED", a);
    }

    /* renamed from: a */
    public static void m7981a(Context context, ResponseHeader lVar, String str) {
        HiAnalyticsUtil.m7999a();
        Map<String, String> a = HiAnalyticsUtil.m7995a(lVar);
        a.put("direction", "rsp");
        if (!TextUtils.isEmpty(str)) {
            a.put("version", HiAnalyticsUtil.m7994a(str));
        }
        HiAnalyticsUtil.m7999a().m7993b(context, "HMS_SDK_BASE_API_CALLED", a);
    }
}
