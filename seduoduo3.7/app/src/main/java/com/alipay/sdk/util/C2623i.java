package com.alipay.sdk.util;

import com.alipay.sdk.app.EnumC2567c;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.sys.C2605a;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.alipay.sdk.util.i */
/* loaded from: classes.dex */
public class C2623i {
    /* renamed from: a */
    public static Map<String, String> m35431a(C2605a aVar, String str) {
        Map<String, String> a = m35432a();
        try {
            return m35430a(str);
        } catch (Throwable th) {
            C2568a.m35664a(aVar, "biz", "FormatResultEx", th);
            return a;
        }
    }

    /* renamed from: b */
    public static String m35428b(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf("}"));
    }

    /* renamed from: a */
    public static Map<String, String> m35432a() {
        EnumC2567c a = EnumC2567c.m35670a(EnumC2567c.CANCELED.m35669c());
        HashMap hashMap = new HashMap();
        hashMap.put("resultStatus", Integer.toString(a.m35669c()));
        hashMap.put("memo", a.m35668d());
        hashMap.put("result", "");
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m35430a(String str) {
        String[] split = str.split(";");
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            String substring = str2.substring(0, str2.indexOf("={"));
            hashMap.put(substring, m35428b(str2, substring));
        }
        return hashMap;
    }

    /* renamed from: a */
    public static String m35429a(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("(^|;)" + str2 + "=\\{([^}]*?)\\}").matcher(str);
            if (matcher.find()) {
                return matcher.group(2);
            }
            return "?";
        } catch (Throwable th) {
            C2613c.m35466a(th);
            return "?";
        }
    }
}
