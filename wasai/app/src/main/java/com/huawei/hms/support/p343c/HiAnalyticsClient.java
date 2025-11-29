package com.huawei.hms.support.p343c;

import android.content.Context;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.p331i.C3419n;
import java.util.Map;

/* renamed from: com.huawei.hms.support.c.a */
/* loaded from: classes.dex */
public class HiAnalyticsClient extends HiAnalyticsBase {
    /* renamed from: a */
    public static String m8003a(Context context, String str, int i) {
        return m8002a(context, str, C3419n.m8225a(context), i);
    }

    /* renamed from: a */
    public static String m8002a(Context context, String str, String str2, int i) {
        String a = TransactionIdCreater.m9043a(str2, str);
        Map<String, String> a2 = m7982a(context, str);
        a2.put("appid", str2);
        a2.put("transId", a);
        a2.put("direction", "req");
        a2.put("version", HiAnalyticsUtil.m7994a(String.valueOf(i)));
        HiAnalyticsUtil.m7999a().m7993b(context, "HMS_SDK_KIT_API_CALLED", a2);
        return a;
    }

    /* renamed from: a */
    public static void m8001a(Context context, String str, String str2, int i, int i2, int i3) {
        m8000a(context, str, str2, C3419n.m8225a(context), i, i2, i3);
    }

    /* renamed from: a */
    public static void m8000a(Context context, String str, String str2, String str3, int i, int i2, int i3) {
        Map<String, String> a = m7982a(context, str);
        a.put("appid", str3);
        a.put("transId", str2);
        a.put("direction", "rsp");
        a.put("statusCode", String.valueOf(i));
        a.put("result", String.valueOf(i2));
        a.put("version", HiAnalyticsUtil.m7994a(String.valueOf(i3)));
        HiAnalyticsUtil.m7999a().m7993b(context, "HMS_SDK_KIT_API_CALLED", a);
    }
}
