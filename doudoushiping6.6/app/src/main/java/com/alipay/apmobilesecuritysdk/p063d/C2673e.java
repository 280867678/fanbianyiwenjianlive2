package com.alipay.apmobilesecuritysdk.p063d;

import android.content.Context;
import com.alipay.p066b.p067a.p068a.p069a.p070a.C2690b;
import com.alipay.sdk.p086g.C2773a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.alipay.apmobilesecuritysdk.d.e */
/* loaded from: classes2.dex */
public final class C2673e {

    /* renamed from: a */
    private static Map<String, String> f5240a;

    /* renamed from: b */
    private static final String[] f5241b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD21", "AD23", "AD24", "AD26", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    /* renamed from: a */
    private static String m67082a(Map<String, String> map) {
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
                str3 = C2773a.f5664b;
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
    public static synchronized Map<String, String> m67083a(Context context, Map<String, String> map) {
        Map<String, String> map2;
        synchronized (C2673e.class) {
            if (f5240a == null) {
                m67080c(context, map);
            }
            f5240a.putAll(C2672d.m67086a());
            map2 = f5240a;
        }
        return map2;
    }

    /* renamed from: a */
    public static synchronized void m67084a() {
        synchronized (C2673e.class) {
            f5240a = null;
        }
    }

    /* renamed from: b */
    public static synchronized String m67081b(Context context, Map<String, String> map) {
        String[] strArr;
        String a;
        synchronized (C2673e.class) {
            m67083a(context, map);
            TreeMap treeMap = new TreeMap();
            for (String str : f5241b) {
                if (f5240a.containsKey(str)) {
                    treeMap.put(str, f5240a.get(str));
                }
            }
            a = C2690b.m66992a(m67082a(treeMap));
        }
        return a;
    }

    /* renamed from: c */
    private static synchronized void m67080c(Context context, Map<String, String> map) {
        synchronized (C2673e.class) {
            TreeMap treeMap = new TreeMap();
            f5240a = treeMap;
            treeMap.putAll(C2670b.m67088a(context, map));
            f5240a.putAll(C2672d.m67085a(context));
            f5240a.putAll(C2671c.m67087a(context));
            f5240a.putAll(C2669a.m67089a(context, map));
        }
    }
}
