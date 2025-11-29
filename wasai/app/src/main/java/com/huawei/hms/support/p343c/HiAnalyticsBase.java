package com.huawei.hms.support.p343c;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.hms.support.c.d */
/* loaded from: classes.dex */
public class HiAnalyticsBase {
    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static Map<String, String> m7982a(Context context, String str) {
        HashMap hashMap = new HashMap();
        if (context == null || TextUtils.isEmpty(str)) {
            return hashMap;
        }
        String[] split = str.split("\\.");
        if (split.length < 2) {
            return hashMap;
        }
        String str2 = split[0];
        String str3 = split[1];
        hashMap.put("service", str2);
        hashMap.put("apiName", str3);
        hashMap.put("package", context.getPackageName());
        hashMap.put("baseVersion", "5.0.0.301");
        hashMap.put("callTime", String.valueOf(System.currentTimeMillis()));
        return hashMap;
    }
}
