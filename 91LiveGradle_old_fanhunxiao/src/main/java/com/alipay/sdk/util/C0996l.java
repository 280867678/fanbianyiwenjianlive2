package com.alipay.sdk.util;

import com.alipay.sdk.app.EnumC0943k;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.sys.C0978a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.sdk.util.l */
public class C0996l {
    /* renamed from: a */
    public static Map<String, String> m1352a(C0978a aVar, String str) {
        Map<String, String> a = m1351a();
        try {
            return m1353a(str);
        } catch (Throwable th) {
            C0944a.m1108a(aVar, "biz", "FormatResultEx", th);
            return a;
        }
    }

    /* renamed from: a */
    private static Map<String, String> m1351a() {
        EnumC0943k b = EnumC0943k.m1100b(EnumC0943k.CANCELED.mo12662a());
        HashMap hashMap = new HashMap();
        hashMap.put("resultStatus", Integer.toString(b.mo12662a()));
        hashMap.put("memo", b.mo12665b());
        hashMap.put("result", "");
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m1353a(String str) {
        String[] split = str.split(";");
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            String substring = str2.substring(0, str2.indexOf("={"));
            hashMap.put(substring, m1350a(str2, substring));
        }
        return hashMap;
    }

    /* renamed from: a */
    private static String m1350a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf("}"));
    }
}
