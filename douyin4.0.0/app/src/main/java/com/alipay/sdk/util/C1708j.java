package com.alipay.sdk.util;

import com.alipay.sdk.app.EnumC1656c;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p121g.C1685a;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.alipay.sdk.util.j */
/* loaded from: classes.dex */
public class C1708j {

    /* renamed from: a */
    public static final String f11546a = "resultStatus";

    /* renamed from: b */
    public static final String f11547b = "memo";

    /* renamed from: c */
    public static final String f11548c = "result";

    /* renamed from: a */
    public static Map<String, String> m32499a(C1685a aVar, String str) {
        Map<String, String> a = m32500a();
        try {
            return m32498a(str);
        } catch (Throwable th) {
            C1648a.m32785a(aVar, C1654b.f11265b, C1654b.f11271h, th);
            return a;
        }
    }

    /* renamed from: a */
    private static Map<String, String> m32500a() {
        EnumC1656c b = EnumC1656c.m32735b(EnumC1656c.CANCELED.m32739a());
        HashMap hashMap = new HashMap();
        hashMap.put(f11546a, Integer.toString(b.m32739a()));
        hashMap.put(f11547b, b.m32736b());
        hashMap.put(f11548c, "");
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m32498a(String str) {
        String[] split = str.split(C1705g.f11536b);
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            String substring = str2.substring(0, str2.indexOf("={"));
            hashMap.put(substring, m32496b(str2, substring));
        }
        return hashMap;
    }

    /* renamed from: b */
    private static String m32496b(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C1705g.f11538d));
    }

    /* renamed from: a */
    public static String m32497a(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("(^|;)" + str2 + "=\\{([^}]*?)\\}").matcher(str);
            if (matcher.find()) {
                return matcher.group(2);
            }
            return "?";
        } catch (Throwable th) {
            C1699e.m32533a(th);
            return "?";
        }
    }
}
