package com.huawei.updatesdk.p353a.p354a.p359c;

import java.util.List;

/* renamed from: com.huawei.updatesdk.a.a.c.e */
/* loaded from: classes.dex */
public class C3501e {
    /* renamed from: a */
    private static String m7705a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static String m7704a(List<String> list, String str) {
        String str2 = null;
        return m7703a(list, str, str2, str2);
    }

    /* renamed from: a */
    public static String m7703a(List<String> list, String str, String str2, String str3) {
        return (list == null || list.isEmpty()) ? "" : m7701a((String[]) list.toArray(new String[0]), str, str2, str3);
    }

    /* renamed from: a */
    public static String m7702a(String[] strArr, String str) {
        String str2 = null;
        return m7701a(strArr, str, str2, str2);
    }

    /* renamed from: a */
    public static String m7701a(String[] strArr, String str, String str2, String str3) {
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        String a = m7705a(str);
        String a2 = m7705a(str2);
        String a3 = m7705a(str3);
        StringBuilder sb = new StringBuilder();
        sb.append(a2);
        sb.append(strArr[0]);
        sb.append(a3);
        for (int i = 1; i < strArr.length; i++) {
            sb.append(a);
            sb.append(a2);
            sb.append(strArr[i]);
            sb.append(a3);
        }
        return sb.toString();
    }
}
