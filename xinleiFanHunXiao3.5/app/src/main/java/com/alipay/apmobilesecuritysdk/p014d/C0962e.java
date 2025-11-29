package com.alipay.apmobilesecuritysdk.p014d;

import android.content.Context;
import com.alipay.sdk.sys.C1031a;
import com.alipay.security.mobile.module.p017a.p018a.C1083b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.alipay.apmobilesecuritysdk.d.e */
/* loaded from: classes.dex */
public final class C0962e {

    /* renamed from: a */
    private static Map<String, String> f193a;

    /* renamed from: b */
    private static final String[] f194b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD21", "AD23", "AD24", "AD26", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    /* renamed from: a */
    private static String m2388a(Map<String, String> map) {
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
                str3 = C1031a.f565b;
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
    public static synchronized Map<String, String> m2389a(Context context, Map<String, String> map) {
        Map<String, String> map2;
        synchronized (C0962e.class) {
            if (f193a == null) {
                m2386c(context, map);
            }
            f193a.putAll(C0961d.m2392a());
            map2 = f193a;
        }
        return map2;
    }

    /* renamed from: a */
    public static synchronized void m2390a() {
        synchronized (C0962e.class) {
            f193a = null;
        }
    }

    /* renamed from: b */
    public static synchronized String m2387b(Context context, Map<String, String> map) {
        String[] strArr;
        String a;
        synchronized (C0962e.class) {
            m2389a(context, map);
            TreeMap treeMap = new TreeMap();
            for (String str : f194b) {
                if (f193a.containsKey(str)) {
                    treeMap.put(str, f193a.get(str));
                }
            }
            a = C1083b.m1879a(m2388a(treeMap));
        }
        return a;
    }

    /* renamed from: c */
    private static synchronized void m2386c(Context context, Map<String, String> map) {
        synchronized (C0962e.class) {
            TreeMap treeMap = new TreeMap();
            f193a = treeMap;
            treeMap.putAll(C0959b.m2394a(context, map));
            f193a.putAll(C0961d.m2391a(context));
            f193a.putAll(C0960c.m2393a(context));
            f193a.putAll(C0958a.m2395a(context, map));
        }
    }
}
