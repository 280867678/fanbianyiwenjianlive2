package com.alipay.sdk.util;

import c.a.b.i.a;
import com.alipay.sdk.app.c;
import com.alipay.sdk.app.c.b;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public static final String f3200a = "resultStatus";

    /* renamed from: b  reason: collision with root package name */
    public static final String f3201b = "memo";

    /* renamed from: c  reason: collision with root package name */
    public static final String f3202c = "result";

    public static Map<String, String> a(a aVar, String str) {
        Map<String, String> a2 = a();
        try {
            return a(str);
        } catch (Throwable th) {
            com.alipay.sdk.app.c.a.a(aVar, b.l, b.r, th);
            return a2;
        }
    }

    private static String b(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(g.f3195d));
    }

    private static Map<String, String> a() {
        c b2 = c.b(c.CANCELED.a());
        HashMap hashMap = new HashMap();
        hashMap.put(f3200a, Integer.toString(b2.a()));
        hashMap.put(f3201b, b2.b());
        hashMap.put(f3202c, "");
        return hashMap;
    }

    public static Map<String, String> a(String str) {
        String[] split = str.split(g.f3193b);
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            String substring = str2.substring(0, str2.indexOf("={"));
            hashMap.put(substring, b(str2, substring));
        }
        return hashMap;
    }

    public static String a(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("(^|;)" + str2 + "=\\{([^}]*?)\\}").matcher(str);
            if (matcher.find()) {
                return matcher.group(2);
            }
            return "?";
        } catch (Throwable th) {
            e.a(th);
            return "?";
        }
    }
}
