package com.alipay.apmobilesecuritysdk.p091d;

import android.content.Context;
import com.alipay.p094b.p095a.p096a.p097a.p098a.C1393b;
import com.alipay.sdk.p114g.C1473a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.alipay.apmobilesecuritysdk.d.e */
/* loaded from: classes.dex */
public final class C1376e {

    /* renamed from: a */
    private static Map<String, String> f9468a;

    /* renamed from: b */
    private static final String[] f9469b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD21", "AD23", "AD24", "AD26", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    /* renamed from: a */
    private static String m29192a(Map<String, String> map) {
        StringBuffer stringBuffer = new StringBuffer();
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        int i = 0;
        while (i < arrayList.size()) {
            String str = (String) arrayList.get(i);
            String str2 = map.get(str);
            if (str2 == null) {
                str2 = "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(i == 0 ? "" : C1473a.f9908b);
            sb.append(str);
            sb.append("=");
            sb.append(str2);
            stringBuffer.append(sb.toString());
            i++;
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m29193a(Context context, Map<String, String> map) {
        Map<String, String> map2;
        synchronized (C1376e.class) {
            if (f9468a == null) {
                m29190c(context, map);
            }
            f9468a.putAll(C1375d.m29196a());
            map2 = f9468a;
        }
        return map2;
    }

    /* renamed from: a */
    public static synchronized void m29194a() {
        synchronized (C1376e.class) {
            f9468a = null;
        }
    }

    /* renamed from: b */
    public static synchronized String m29191b(Context context, Map<String, String> map) {
        String[] strArr;
        String a;
        synchronized (C1376e.class) {
            m29193a(context, map);
            TreeMap treeMap = new TreeMap();
            for (String str : f9469b) {
                if (f9468a.containsKey(str)) {
                    treeMap.put(str, f9468a.get(str));
                }
            }
            a = C1393b.m29102a(m29192a(treeMap));
        }
        return a;
    }

    /* renamed from: c */
    private static synchronized void m29190c(Context context, Map<String, String> map) {
        synchronized (C1376e.class) {
            TreeMap treeMap = new TreeMap();
            f9468a = treeMap;
            treeMap.putAll(C1373b.m29198a(context, map));
            f9468a.putAll(C1375d.m29195a(context));
            f9468a.putAll(C1374c.m29197a(context));
            f9468a.putAll(C1372a.m29199a(context, map));
        }
    }
}
