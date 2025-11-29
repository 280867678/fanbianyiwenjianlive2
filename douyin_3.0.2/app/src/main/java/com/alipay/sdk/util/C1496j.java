package com.alipay.sdk.util;

import com.alipay.sdk.app.EnumC1444c;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p114g.C1473a;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.alipay.sdk.util.j */
/* loaded from: classes.dex */
public class C1496j {

    /* renamed from: a */
    public static final String f10016a = "resultStatus";

    /* renamed from: b */
    public static final String f10017b = "memo";

    /* renamed from: c */
    public static final String f10018c = "result";

    /* renamed from: a */
    public static Map<String, String> m28655a(C1473a aVar, String str) {
        Map<String, String> a = m28656a();
        try {
            return m28654a(str);
        } catch (Throwable th) {
            C1436a.m28941a(aVar, C1442b.f9735b, C1442b.f9741h, th);
            return a;
        }
    }

    /* renamed from: a */
    private static Map<String, String> m28656a() {
        EnumC1444c b = EnumC1444c.m28891b(EnumC1444c.CANCELED.m28895a());
        HashMap hashMap = new HashMap();
        hashMap.put(f10016a, Integer.toString(b.m28895a()));
        hashMap.put(f10017b, b.m28892b());
        hashMap.put(f10018c, "");
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m28654a(String str) {
        String[] split = str.split(C1493g.f10006b);
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            String substring = str2.substring(0, str2.indexOf("={"));
            hashMap.put(substring, m28652b(str2, substring));
        }
        return hashMap;
    }

    /* renamed from: b */
    private static String m28652b(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C1493g.f10008d));
    }

    /* renamed from: a */
    public static String m28653a(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("(^|;)" + str2 + "=\\{([^}]*?)\\}").matcher(str);
            if (matcher.find()) {
                return matcher.group(2);
            }
            return "?";
        } catch (Throwable th) {
            C1487e.m28689a(th);
            return "?";
        }
    }
}
