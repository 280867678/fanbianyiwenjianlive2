package com.alipay.apmobilesecuritysdk.p043d;

import android.content.Context;
import com.alipay.security.mobile.module.p046a.p047a.C1029b;
import com.j256.ormlite.stmt.query.SimpleComparison;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.alipay.apmobilesecuritysdk.d.e */
public final class C0916e {

    /* renamed from: a */
    private static Map<String, String> f860a;

    /* renamed from: b */
    private static final String[] f861b = {"AD1", "AD2", "AD3", "AD8", "AD9", "AD10", "AD11", "AD12", "AD14", "AD15", "AD16", "AD18", "AD20", "AD21", "AD23", "AD24", "AD26", "AD27", "AD28", "AD29", "AD30", "AD31", "AD34", "AA1", "AA2", "AA3", "AA4", "AC4", "AC10", "AE1", "AE2", "AE3", "AE4", "AE5", "AE6", "AE7", "AE8", "AE9", "AE10", "AE11", "AE12", "AE13", "AE14", "AE15"};

    /* renamed from: a */
    private static String m962a(Map<String, String> map) {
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
            sb.append(SimpleComparison.EQUAL_TO_OPERATION);
            sb.append(str2);
            stringBuffer.append(sb.toString());
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m963a(Context context, Map<String, String> map) {
        Map<String, String> map2;
        synchronized (C0916e.class) {
            if (f860a == null) {
                m966c(context, map);
            }
            f860a.putAll(C0915d.m960a());
            map2 = f860a;
        }
        return map2;
    }

    /* renamed from: a */
    public static synchronized void m964a() {
        synchronized (C0916e.class) {
            f860a = null;
        }
    }

    /* renamed from: b */
    public static synchronized String m965b(Context context, Map<String, String> map) {
        String a;
        synchronized (C0916e.class) {
            m963a(context, map);
            TreeMap treeMap = new TreeMap();
            String[] strArr = f861b;
            for (String str : strArr) {
                if (f860a.containsKey(str)) {
                    treeMap.put(str, f860a.get(str));
                }
            }
            a = C1029b.m1476a(m962a(treeMap));
        }
        return a;
    }

    /* renamed from: c */
    private static synchronized void m966c(Context context, Map<String, String> map) {
        synchronized (C0916e.class) {
            TreeMap treeMap = new TreeMap();
            f860a = treeMap;
            treeMap.putAll(C0913b.m958a(context, map));
            f860a.putAll(C0915d.m961a(context));
            f860a.putAll(C0914c.m959a(context));
            f860a.putAll(C0912a.m957a(context, map));
        }
    }
}
