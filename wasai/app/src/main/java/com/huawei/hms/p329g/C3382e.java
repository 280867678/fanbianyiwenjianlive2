package com.huawei.hms.p329g;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: com.huawei.hms.g.e */
/* loaded from: classes.dex */
public class C3382e {
    /* renamed from: a */
    public static Map<String, List<C3376bq>> m8437a(Context context, String str) {
        if (context == null) {
            return null;
        }
        Map<String, ?> b = C3397q.m8362b(context, str);
        m8434a(b);
        return m8431b(b);
    }

    /* renamed from: a */
    public static Map<String, List<C3376bq>> m8436a(Context context, String str, String str2) {
        Map<String, List<C3376bq>> map;
        Map<String, List<C3376bq>> map2;
        if ("alltype".equals(str2) || TextUtils.isEmpty(str)) {
            C3385g.m8415b("EventManager", "read all event records");
            map = m8437a(context, "stat_v2_1");
            map2 = m8437a(context, "cached_v2_1");
        } else {
            String a = AbstractC3330ad.m8713a(str, str2);
            map = m8432b(context, "stat_v2_1", a);
            map2 = m8432b(context, "cached_v2_1", a);
        }
        return m8433a(map, map2);
    }

    /* renamed from: a */
    private static Map<String, List<C3376bq>> m8433a(Map<String, List<C3376bq>> map, Map<String, List<C3376bq>> map2) {
        if (map.size() == 0 && map2.size() == 0) {
            return new HashMap();
        }
        if (map.size() == 0) {
            return map2;
        }
        if (map2.size() == 0) {
            return map;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, List<C3376bq>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<C3376bq> value = entry.getValue();
            value.addAll(map2.get(key));
            hashMap.put(key, value);
        }
        return hashMap;
    }

    /* renamed from: a */
    private static void m8435a(String str, String str2, Map<String, List<C3376bq>> map) {
        ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(str2)) {
                JSONArray jSONArray = new JSONArray(str2);
                if (jSONArray.length() != 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        C3376bq bqVar = new C3376bq();
                        try {
                            bqVar.m8468a(jSONArray.getJSONObject(i));
                            arrayList.add(bqVar);
                        } catch (JSONException unused) {
                            C3385g.m8413c("EventManager", "JSON Exception happened when create data for report - readDataToRecord");
                        }
                    }
                    map.put(str, arrayList);
                }
            }
        } catch (JSONException unused2) {
            C3385g.m8413c("EventManager", "When events turn to JSONArray,JSON Exception has happened");
        }
    }

    /* renamed from: a */
    private static void m8434a(Map<String, ?> map) {
        Iterator<Map.Entry<String, ?>> it2 = map.entrySet().iterator();
        Set<String> a = AbstractC3330ad.m8711a(AbstractC3328ab.m8736a());
        while (it2.hasNext()) {
            if (!a.contains(it2.next().getKey())) {
                it2.remove();
            }
        }
    }

    /* renamed from: b */
    public static Map<String, List<C3376bq>> m8432b(Context context, String str, String str2) {
        String b = C3397q.m8360b(context, str, str2, "");
        HashMap hashMap = new HashMap();
        m8435a(str2, b, hashMap);
        return hashMap;
    }

    /* renamed from: b */
    private static Map<String, List<C3376bq>> m8431b(Map<String, ?> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue() instanceof String) {
                m8435a(key, (String) entry.getValue(), hashMap);
            }
        }
        return hashMap;
    }
}
