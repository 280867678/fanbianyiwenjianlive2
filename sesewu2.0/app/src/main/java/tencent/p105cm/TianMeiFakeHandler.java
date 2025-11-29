package tencent.p105cm;

import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p127dc.C1538k0;
import tencent.p703vs.C5964j;

/* renamed from: tencent.cm.a */
/* loaded from: classes.dex */
public final class TianMeiFakeHandler {

    /* renamed from: a */
    public static final TianMeiFakeHandler f6988a = new TianMeiFakeHandler();

    /* renamed from: a */
    public final Map<String, String> m9342a(Map<String, String> map) {
        C5964j.m2153e(map, "originalRequestFields");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String c = TianMeiFake_StringTools.m9337c(16);
            String valueOf = String.valueOf(System.currentTimeMillis());
            String str = C1538k0.f7626a;
            C5964j.m2154d(str, "TOKEN");
            boolean z = false;
            String str2 = str.length() == 0 ? "" : C1538k0.f7626a;
            String str3 = C1538k0.f7627b;
            C5964j.m2154d(str3, "USER_ID");
            if (str3.length() == 0) {
                z = true;
            }
            String str4 = z ? "0" : C1538k0.f7627b;
            String lowerCase = TianMeiFake_StringTools.m9339a(str2 + valueOf + 1 + str4 + c.substring(8) + "JauE^Xl@6upwx1Ov4SCPLOW=8w4J0naI").toLowerCase();
            C5964j.m2154d(str4, "uid");
            linkedHashMap.put("uid", str4);
            C5964j.m2154d(c, "noise");
            linkedHashMap.put("noise", c);
            C5964j.m2154d(lowerCase, "sign");
            linkedHashMap.put("sign", lowerCase);
            linkedHashMap.put("time", valueOf);
            C5964j.m2154d(str2, "token");
            linkedHashMap.put("token", str2);
            linkedHashMap.put("secret", "1");
        } catch (Exception unused) {
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }

    /* renamed from: c */
    public final Map<String, String> m9340c() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            String str = C1538k0.f7629d;
            C5964j.m2154d(str, "UA");
            linkedHashMap.put("User-Agent", str);
            String str2 = C1538k0.f7630e;
            C5964j.m2154d(str2, "REFER");
            linkedHashMap.put("Referer", str2);
            String c = TianMeiFake_StringTools.m9337c(16);
            String valueOf = String.valueOf(System.currentTimeMillis());
            String str3 = C1538k0.f7626a;
            C5964j.m2154d(str3, "TOKEN");
            boolean z = true;
            String str4 = str3.length() == 0 ? "" : C1538k0.f7626a;
            String str5 = C1538k0.f7627b;
            C5964j.m2154d(str5, "USER_ID");
            if (str5.length() != 0) {
                z = false;
            }
            String str6 = z ? "0" : C1538k0.f7627b;
            String lowerCase = TianMeiFake_StringTools.m9339a(str4 + valueOf + "0" + str6 + c.substring(8) + "JauE^Xl@6upwx1Ov4SCPLOW=8w4J0naI").toLowerCase();
            C5964j.m2154d(str6, "uid");
            linkedHashMap.put("uid", str6);
            C5964j.m2154d(c, "noise");
            linkedHashMap.put("noise", c);
            C5964j.m2154d(lowerCase, "sign");
            linkedHashMap.put("sign", lowerCase);
            linkedHashMap.put("time", valueOf);
            C5964j.m2154d(str4, "token");
            linkedHashMap.put("token", str4);
            linkedHashMap.put("vip", "0");
        } catch (Exception unused) {
        }
        return linkedHashMap;
    }
}
