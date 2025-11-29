package com.alipay.apmobilesecuritysdk.p322d;

import android.content.Context;
import com.alipay.security.mobile.module.p325a.p326a.C2656b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.alipay.apmobilesecuritysdk.d.e */
/* loaded from: classes.dex */
public final class C2539e {

    /* renamed from: a */
    public static Map<String, String> f8711a;

    /* renamed from: b */
    public static final String[] f8712b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD21", "AD23", "AD24", "AD26", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    /* renamed from: a */
    public static String m35799a(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            String str = (String) arrayList.get(i);
            String str2 = map.get(str);
            String str3 = "";
            if (str2 == null) {
                str2 = str3;
            }
            StringBuilder sb = new StringBuilder();
            if (i != 0) {
                str3 = "&";
            }
            sb.append(str3);
            sb.append(str);
            sb.append("=");
            sb.append(str2);
            stringBuffer.append(sb.toString());
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m35800a(Context context, Map<String, String> map) {
        Map<String, String> map2;
        synchronized (C2539e.class) {
            if (f8711a == null) {
                m35797c(context, map);
            }
            f8711a.putAll(C2538d.m35803a());
            map2 = f8711a;
        }
        return map2;
    }

    /* renamed from: a */
    public static synchronized void m35801a() {
        synchronized (C2539e.class) {
            f8711a = null;
        }
    }

    /* renamed from: b */
    public static synchronized String m35798b(Context context, Map<String, String> map) {
        String[] strArr;
        String a;
        synchronized (C2539e.class) {
            m35800a(context, map);
            TreeMap treeMap = new TreeMap();
            for (String str : f8712b) {
                if (f8711a.containsKey(str)) {
                    treeMap.put(str, f8711a.get(str));
                }
            }
            a = C2656b.m35309a(m35799a(treeMap));
        }
        return a;
    }

    /* renamed from: c */
    public static synchronized void m35797c(Context context, Map<String, String> map) {
        synchronized (C2539e.class) {
            TreeMap treeMap = new TreeMap();
            f8711a = treeMap;
            treeMap.putAll(C2536b.m35805a(context, map));
            f8711a.putAll(C2538d.m35802a(context));
            f8711a.putAll(C2537c.m35804a(context));
            f8711a.putAll(C2535a.m35806a(context, map));
        }
    }
}
