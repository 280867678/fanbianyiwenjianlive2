package com.alipay.sdk.p210j;

import com.alipay.sdk.app.EnumC1881k;
import com.alipay.sdk.app.p200a.C1869a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.sdk.j.i */
/* loaded from: classes.dex */
public final class C1928i {
    /* renamed from: b */
    private static Map<String, String> m16367b(String str) {
        String[] split = str.split(";");
        HashMap hashMap = new HashMap();
        for (String str2 : split) {
            String substring = str2.substring(0, str2.indexOf("={"));
            String str3 = substring + "={";
            hashMap.put(substring, str2.substring(str2.indexOf(str3) + str3.length(), str2.lastIndexOf("}")));
        }
        return hashMap;
    }

    /* renamed from: a */
    public static Map<String, String> m16368a(String str) {
        EnumC1881k a = EnumC1881k.m16472a(EnumC1881k.CANCELED.f8228h);
        HashMap hashMap = new HashMap();
        hashMap.put("resultStatus", Integer.toString(a.f8228h));
        hashMap.put("memo", a.f8229i);
        hashMap.put("result", "");
        try {
            return m16367b(str);
        } catch (Throwable th) {
            C1869a.m16486a("biz", "FormatResultEx", th);
            return hashMap;
        }
    }
}
