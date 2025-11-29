package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʽʾ */
/* loaded from: classes6.dex */
public class C0126 {

    /* renamed from: ʻ */
    public static String f175 = "appkey";

    /* renamed from: ʼ */
    public static String f176 = "secretkey";

    /* renamed from: ʽ */
    public static String f177 = "pver";

    /* renamed from: ʾ */
    public static String f178 = "sdkver";

    /* renamed from: ʿ */
    public static String f179 = "ksid";

    /* renamed from: ˆ */
    public static String f180 = "timestamp";

    /* renamed from: ˈ */
    public static String f181 = "sign";

    /* renamed from: ʻ */
    public static String m1671(Map map) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(map.get(f175));
            sb.append(map.get(f176));
            sb.append(map.get(f180));
            return C0075.m1488(sb.toString());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʻ */
    public static Map m1672(Context context) {
        try {
            String str = WeaponHI.sKSAppkey;
            String str2 = WeaponHI.sKSSecKey;
            HashMap hashMap = new HashMap();
            hashMap.put(f175, str);
            hashMap.put(f176, str2);
            hashMap.put(f180, String.valueOf(System.currentTimeMillis() / 1000));
            hashMap.put(f181, m1671(hashMap));
            return hashMap;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʻ */
    public static void m1673(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(C0171.f403, C0081.m1519(context));
            jSONObject.put("hp", context.getPackageName());
            jSONObject.put("hv", C0204.m2205(context));
            jSONObject.put("dpver", C0145.m1703(context).m1709(C0145.f298, C0074.f34));
            jSONObject.put("platform", 1);
            jSONObject.put("pk", C0074.f36);
        } catch (Exception unused) {
        }
    }

    /* renamed from: ʼ */
    public static String m1674(Map<String, String> map) {
        String str = "";
        for (Map.Entry<String, String> entry : map.entrySet()) {
            str = str + "&" + entry.getKey() + "=" + entry.getValue();
        }
        return str.substring(1);
    }

    /* renamed from: ʼ */
    public static JSONObject m1675(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            m1673(context, jSONObject);
            jSONObject.put("sdkver", WeaponHI.sKSSdkver);
            jSONObject.put("pluginver", "5.0.0");
            jSONObject.put("device_id", C0104.m1563(context));
            jSONObject.put("iv", "v1");
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʽ */
    public static JSONObject m1676(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C0171.f403, C0081.m1519(context));
            jSONObject.put("hp", context.getPackageName());
            jSONObject.put("hv", C0204.m2205(context));
            try {
                String m1709 = C0145.m1703(context).m1709(C0145.f302, C0074.f34);
                if (TextUtils.isEmpty(m1709)) {
                    m1709 = C0074.f34;
                }
                jSONObject.put("pver", m1709);
            } catch (Exception unused) {
                jSONObject.put("pver", C0074.f34);
            }
            jSONObject.put("platform", 1);
            jSONObject.put("pk", C0074.f36);
            jSONObject.put("sdkver", WeaponHI.sKSSdkver);
            jSONObject.put("pluginver", "5.0.0");
            jSONObject.put("device_id", C0104.m1563(context));
            jSONObject.put("iv", "v1");
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: ʾ */
    public static String m1677(Context context) {
        Map m1672 = m1672(context);
        if (m1672 == null || m1672.size() <= 0) {
            return null;
        }
        String str = "";
        for (Map.Entry entry : m1672.entrySet()) {
            str = str + "&" + ((String) entry.getKey()) + "=" + ((String) entry.getValue());
        }
        return str.substring(1);
    }
}
