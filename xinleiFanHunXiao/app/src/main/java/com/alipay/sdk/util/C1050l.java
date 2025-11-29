package com.alipay.sdk.util;

import com.alipay.sdk.app.EnumC0993k;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.sys.C1031a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.sdk.util.l */
/* loaded from: classes.dex */
public class C1050l {

    /* renamed from: a */
    public static final String f659a = "resultStatus";

    /* renamed from: b */
    public static final String f660b = "memo";

    /* renamed from: c */
    public static final String f661c = "result";

    /* renamed from: a */
    public static Map<String, String> m2122a(C1031a aVar, String str) {
        Map<String, String> a = m2123a();
        try {
            return m2121a(str);
        } catch (Throwable th) {
            C0994a.m2373a(aVar, C1000c.f373b, C1000c.f378g, th);
            return a;
        }
    }

    /* renamed from: a */
    private static Map<String, String> m2123a() {
        EnumC0993k b = EnumC0993k.m2378b(EnumC0993k.CANCELED.m2382a());
        HashMap hashMap = new HashMap();
        hashMap.put(f659a, Integer.toString(b.m2382a()));
        hashMap.put(f660b, b.m2379b());
        hashMap.put(f661c, "");
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m2121a(String str) {
        String[] split = str.split(C1047i.f649b);
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            String substring = str2.substring(0, str2.indexOf("={"));
            hashMap.put(substring, m2120a(str2, substring));
        }
        return hashMap;
    }

    /* renamed from: a */
    private static String m2120a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C1047i.f651d));
    }
}
