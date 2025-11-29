package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.b.ab */
/* loaded from: classes.dex */
public final class GeoFenceNetManager {

    /* renamed from: a */
    C2539ao f12401a;

    public GeoFenceNetManager(Context context) {
        this.f12401a = null;
        try {
            C2644dj.m11783a().m11782a(context);
        } catch (Throwable unused) {
        }
        this.f12401a = C2539ao.m12470a();
    }

    /* renamed from: a */
    private String m12573a(Context context, String str, Map<String, String> map) {
        byte[] bArr;
        try {
            HashMap hashMap = new HashMap(16);
            HttpRequest cgVar = new HttpRequest();
            hashMap.clear();
            hashMap.put(HttpConstants.Header.CONTENT_TYPE, HttpConstants.ContentType.X_WWW_FORM_URLENCODED);
            hashMap.put(HttpConstants.Header.CONNECTION, "Keep-Alive");
            hashMap.put(HttpConstants.Header.USER_AGENT, "AMAP_Location_SDK_Android 4.3.0");
            String a = C2638df.m11838a();
            String a2 = C2638df.m11837a(context, a, C2653do.m11717b(map));
            map.put("ts", a);
            map.put("scode", a2);
            cgVar.m12178b(map);
            cgVar.m12179a(hashMap);
            cgVar.m12180a(str);
            cgVar.m12444a(C2648dl.m11762a(context));
            cgVar.m12445a(C2607cm.f12958f);
            cgVar.m12443b(C2607cm.f12958f);
            if (C2613cu.m11953j(context)) {
                cgVar.m12180a(str.replace("http:", "https:"));
                C2539ao aoVar = this.f12401a;
                bArr = C2539ao.m12469a(cgVar);
            } else {
                C2539ao aoVar2 = this.f12401a;
                bArr = C2539ao.m12467b(cgVar);
            }
            return new String(bArr, "utf-8");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static Map<String, String> m12572b(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        HashMap hashMap = new HashMap(16);
        hashMap.put("key", C2627dd.m11852f(context));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("keywords", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("types", str2);
        }
        if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
            hashMap.put("location", str6 + "," + str5);
        }
        if (!TextUtils.isEmpty(str3)) {
            hashMap.put("city", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            hashMap.put("offset", str4);
        }
        if (!TextUtils.isEmpty(str7)) {
            hashMap.put("radius", str7);
        }
        return hashMap;
    }

    /* renamed from: a */
    public final String m12576a(Context context, String str, String str2) {
        Map<String, String> b = m12572b(context, str2, null, null, null, null, null, null);
        b.put("extensions", "all");
        return m12573a(context, str, b);
    }

    /* renamed from: a */
    public final String m12575a(Context context, String str, String str2, String str3, String str4, String str5) {
        Map<String, String> b = m12572b(context, str2, str3, str4, str5, null, null, null);
        b.put("children", "1");
        b.put("page", "1");
        b.put("extensions", "base");
        return m12573a(context, str, b);
    }

    /* renamed from: a */
    public final String m12574a(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Map<String, String> b = m12572b(context, str2, str3, null, str4, str5, str6, str7);
        b.put("children", "1");
        b.put("page", "1");
        b.put("extensions", "base");
        return m12573a(context, str, b);
    }
}
