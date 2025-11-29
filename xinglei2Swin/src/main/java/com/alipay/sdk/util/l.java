package com.alipay.sdk.util;

import com.alipay.sdk.app.k;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.sys.a;
import java.util.HashMap;
import java.util.Map;

public class l {
    public static final String a = "resultStatus";
    public static final String b = "memo";
    public static final String c = "result";

    public static Map<String, String> a(a aVar, String str) {
        Map<String, String> a = a();
        try {
            a = a(str);
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, c.g, th);
        }
        return a;
    }

    private static Map<String, String> a() {
        k b = k.b(k.CANCELED.a());
        Map<String, String> hashMap = new HashMap();
        hashMap.put(a, Integer.toString(b.a()));
        hashMap.put(b, b.b());
        hashMap.put(c, "");
        return hashMap;
    }

    public static Map<String, String> a(String str) {
        str = str.split(i.b);
        Map<String, String> hashMap = new HashMap();
        for (String str2 : str) {
            String substring = str2.substring(0, str2.indexOf("={"));
            hashMap.put(substring, a(str2, substring));
        }
        return hashMap;
    }

    private static String a(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append("={");
        str2 = stringBuilder.toString();
        return str.substring(str.indexOf(str2) + str2.length(), str.lastIndexOf(i.d));
    }
}
