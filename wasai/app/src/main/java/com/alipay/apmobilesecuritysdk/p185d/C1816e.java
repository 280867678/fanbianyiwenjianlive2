package com.alipay.apmobilesecuritysdk.p185d;

import android.content.Context;
import com.alipay.p188b.p189a.p190a.p191a.p192a.C1833b;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.alipay.apmobilesecuritysdk.d.e */
/* loaded from: classes.dex */
public final class C1816e {

    /* renamed from: a */
    private static Map<String, String> f8062a;

    /* renamed from: b */
    private static final String[] f8063b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD21", "AD23", "AD24", "AD26", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    /* renamed from: a */
    private static String m16707a(Map<String, String> map) {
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
            sb.append(i == 0 ? "" : ContainerUtils.FIELD_DELIMITER);
            sb.append(str);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(str2);
            stringBuffer.append(sb.toString());
            i++;
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m16708a(Context context, Map<String, String> map) {
        Map<String, String> map2;
        synchronized (C1816e.class) {
            if (f8062a == null) {
                m16705c(context, map);
            }
            f8062a.putAll(C1815d.m16711a());
            map2 = f8062a;
        }
        return map2;
    }

    /* renamed from: a */
    public static synchronized void m16709a() {
        synchronized (C1816e.class) {
            f8062a = null;
        }
    }

    /* renamed from: b */
    public static synchronized String m16706b(Context context, Map<String, String> map) {
        String[] strArr;
        String a;
        synchronized (C1816e.class) {
            m16708a(context, map);
            TreeMap treeMap = new TreeMap();
            for (String str : f8063b) {
                if (f8062a.containsKey(str)) {
                    treeMap.put(str, f8062a.get(str));
                }
            }
            a = C1833b.m16609a(m16707a(treeMap));
        }
        return a;
    }

    /* renamed from: c */
    private static synchronized void m16705c(Context context, Map<String, String> map) {
        synchronized (C1816e.class) {
            TreeMap treeMap = new TreeMap();
            f8062a = treeMap;
            treeMap.putAll(C1813b.m16713a(context, map));
            f8062a.putAll(C1815d.m16710a(context));
            f8062a.putAll(C1814c.m16712a(context));
            f8062a.putAll(C1812a.m16714a(context, map));
        }
    }
}
