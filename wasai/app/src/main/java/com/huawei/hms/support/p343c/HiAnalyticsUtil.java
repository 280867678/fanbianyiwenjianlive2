package com.huawei.hms.support.p343c;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.hms.support.c.b */
/* loaded from: classes.dex */
public class HiAnalyticsUtil {

    /* renamed from: a */
    private static final Object f16270a = new Object();

    /* renamed from: b */
    private static HiAnalyticsUtil f16271b;

    /* renamed from: c */
    private static HiAnalyticsUtils f16272c;

    /* renamed from: a */
    public static HiAnalyticsUtil m7999a() {
        HiAnalyticsUtil bVar;
        synchronized (f16270a) {
            if (f16271b == null) {
                f16271b = new HiAnalyticsUtil();
                f16272c = HiAnalyticsUtils.m7992a();
            }
            bVar = f16271b;
        }
        return bVar;
    }

    /* renamed from: a */
    public void m7997a(Context context, String str, Map<String, String> map) {
        f16272c.m7989a(context, str, map);
    }

    /* renamed from: a */
    public boolean m7998a(Context context) {
        return f16272c.m7991a(context);
    }

    /* renamed from: b */
    public void m7993b(Context context, String str, Map map) {
        f16272c.m7984b(context, str, map);
    }

    /* renamed from: a */
    public static Map<String, String> m7995a(ResponseHeader lVar) {
        HashMap hashMap = new HashMap();
        if (lVar == null) {
            return hashMap;
        }
        hashMap.put("transId", lVar.mo9064d());
        hashMap.put("appid", lVar.m9058g());
        hashMap.put("service", lVar.m9062e());
        String f = lVar.m9060f();
        if (!TextUtils.isEmpty(f)) {
            String[] split = f.split("\\.");
            if (split.length >= 2) {
                hashMap.put("apiName", split[1]);
            }
        }
        hashMap.put("package", lVar.m9056h());
        hashMap.put("statusCode", String.valueOf(lVar.mo9073a()));
        hashMap.put("result", String.valueOf(lVar.mo9069b()));
        hashMap.put("errorReason", lVar.mo9066c());
        hashMap.put("callTime", String.valueOf(System.currentTimeMillis()));
        hashMap.put("baseVersion", "5.0.0.301");
        return hashMap;
    }

    /* renamed from: a */
    public Map<String, String> m7996a(RequestHeader jVar) {
        HashMap hashMap = new HashMap();
        if (jVar == null) {
            return hashMap;
        }
        hashMap.put("transId", jVar.m9076g());
        hashMap.put("appid", jVar.m9080e());
        hashMap.put("service", jVar.m9091a());
        String b = jVar.m9087b();
        if (!TextUtils.isEmpty(b)) {
            String[] split = b.split("\\.");
            if (split.length >= 2) {
                hashMap.put("apiName", split[1]);
            }
        }
        hashMap.put("package", jVar.m9078f());
        hashMap.put("callTime", String.valueOf(System.currentTimeMillis()));
        hashMap.put("baseVersion", "5.0.0.301");
        return hashMap;
    }

    /* renamed from: a */
    public static String m7994a(String str) {
        return HiAnalyticsUtils.m7988a(str);
    }
}
