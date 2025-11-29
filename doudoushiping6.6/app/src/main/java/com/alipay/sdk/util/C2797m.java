package com.alipay.sdk.util;

import com.alipay.sdk.app.EnumC2744k;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p086g.C2773a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.sdk.util.m */
/* loaded from: classes2.dex */
public class C2797m {

    /* renamed from: a */
    public static final String f5774a = "resultStatus";

    /* renamed from: b */
    public static final String f5775b = "memo";

    /* renamed from: c */
    public static final String f5776c = "result";

    /* renamed from: a */
    public static Map<String, String> m66544a(C2773a aVar, String str) {
        Map<String, String> a = m66545a();
        try {
            return m66543a(str);
        } catch (Throwable th) {
            C2728a.m66835a(aVar, C2734c.f5493b, C2734c.f5498g, th);
            return a;
        }
    }

    /* renamed from: a */
    private static Map<String, String> m66545a() {
        EnumC2744k b = EnumC2744k.m66780b(EnumC2744k.CANCELED.m66784a());
        HashMap hashMap = new HashMap();
        hashMap.put(f5774a, Integer.toString(b.m66784a()));
        hashMap.put(f5775b, b.m66781b());
        hashMap.put("result", "");
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m66543a(String str) {
        String[] split = str.split(C2794j.f5764b);
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            String substring = str2.substring(0, str2.indexOf("={"));
            hashMap.put(substring, m66542a(str2, substring));
        }
        return hashMap;
    }

    /* renamed from: a */
    private static String m66542a(String str, String str2) {
        String str3 = str2 + "={";
        return str.substring(str.indexOf(str3) + str3.length(), str.lastIndexOf(C2794j.f5766d));
    }
}
