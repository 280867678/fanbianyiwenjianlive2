package com.alipay.apmobilesecuritysdk.p098d;

import android.content.Context;
import com.alipay.p101b.p102a.p103a.p104a.p105a.C1605b;
import com.alipay.sdk.p121g.C1685a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.alipay.apmobilesecuritysdk.d.e */
/* loaded from: classes.dex */
public final class C1588e {

    /* renamed from: a */
    private static Map<String, String> f10998a;

    /* renamed from: b */
    private static final String[] f10999b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD21", "AD23", "AD24", "AD26", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    /* renamed from: a */
    private static String m33036a(Map<String, String> map) {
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
            sb.append(i == 0 ? "" : C1685a.f11438b);
            sb.append(str);
            sb.append("=");
            sb.append(str2);
            stringBuffer.append(sb.toString());
            i++;
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m33037a(Context context, Map<String, String> map) {
        Map<String, String> map2;
        synchronized (C1588e.class) {
            if (f10998a == null) {
                m33034c(context, map);
            }
            f10998a.putAll(C1587d.m33040a());
            map2 = f10998a;
        }
        return map2;
    }

    /* renamed from: a */
    public static synchronized void m33038a() {
        synchronized (C1588e.class) {
            f10998a = null;
        }
    }

    /* renamed from: b */
    public static synchronized String m33035b(Context context, Map<String, String> map) {
        String[] strArr;
        String a;
        synchronized (C1588e.class) {
            m33037a(context, map);
            TreeMap treeMap = new TreeMap();
            for (String str : f10999b) {
                if (f10998a.containsKey(str)) {
                    treeMap.put(str, f10998a.get(str));
                }
            }
            a = C1605b.m32946a(m33036a(treeMap));
        }
        return a;
    }

    /* renamed from: c */
    private static synchronized void m33034c(Context context, Map<String, String> map) {
        synchronized (C1588e.class) {
            TreeMap treeMap = new TreeMap();
            f10998a = treeMap;
            treeMap.putAll(C1585b.m33042a(context, map));
            f10998a.putAll(C1587d.m33039a(context));
            f10998a.putAll(C1586c.m33041a(context));
            f10998a.putAll(C1584a.m33043a(context, map));
        }
    }
}
