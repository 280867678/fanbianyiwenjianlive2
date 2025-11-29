package org.seamless.util;

import com.alipay.sdk.util.C2794j;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: org.seamless.util.e */
/* loaded from: classes.dex */
public class C21483e {

    /* renamed from: a */
    public static final String f66358a = "*";

    /* renamed from: b */
    private String f66359b;

    /* renamed from: c */
    private String f66360c;

    /* renamed from: d */
    private Map<String, String> f66361d;

    public C21483e() {
        this("*", "*");
    }

    public C21483e(String str, String str2, Map<String, String> map) {
        this.f66359b = str == null ? "*" : str;
        this.f66360c = str2 == null ? "*" : str2;
        if (map == null) {
            this.f66361d = Collections.EMPTY_MAP;
            return;
        }
        TreeMap treeMap = new TreeMap(new Comparator<String>() { // from class: org.seamless.util.e.1
            /* renamed from: a */
            public int compare(String str3, String str4) {
                return str3.compareToIgnoreCase(str4);
            }
        });
        for (Map.Entry<String, String> entry : map.entrySet()) {
            treeMap.put(entry.getKey(), entry.getValue());
        }
        this.f66361d = Collections.unmodifiableMap(treeMap);
    }

    public C21483e(String str, String str2) {
        this(str, str2, Collections.EMPTY_MAP);
    }

    /* renamed from: a */
    public String m1290a() {
        return this.f66359b;
    }

    /* renamed from: b */
    public boolean m1285b() {
        return m1290a().equals("*");
    }

    /* renamed from: c */
    public String m1284c() {
        return this.f66360c;
    }

    /* renamed from: d */
    public boolean m1283d() {
        return m1284c().equals("*");
    }

    /* renamed from: e */
    public Map<String, String> m1282e() {
        return this.f66361d;
    }

    /* renamed from: a */
    public boolean m1286a(C21483e eVar) {
        if (eVar == null) {
            return false;
        }
        if (this.f66359b.equals("*") || eVar.f66359b.equals("*")) {
            return true;
        }
        if (!this.f66359b.equalsIgnoreCase(eVar.f66359b) || (!this.f66360c.equals("*") && !eVar.f66360c.equals("*"))) {
            return this.f66359b.equalsIgnoreCase(eVar.f66359b) && this.f66360c.equalsIgnoreCase(eVar.f66360c);
        }
        return true;
    }

    /* renamed from: a */
    public static C21483e m1289a(String str) throws IllegalArgumentException {
        String str2;
        String str3;
        if (str != null) {
            int indexOf = str.indexOf(C2794j.f5764b);
            String str4 = null;
            if (indexOf > -1) {
                str2 = str.substring(indexOf + 1).trim();
                str = str.substring(0, indexOf);
            } else {
                str2 = null;
            }
            String[] split = str.split("/");
            if (split.length < 2 && str.equals("*")) {
                str3 = "*";
                str4 = str3;
            } else if (split.length == 2) {
                str4 = split[0].trim();
                str3 = split[1].trim();
            } else if (split.length == 2) {
                str3 = null;
            } else {
                throw new IllegalArgumentException("Error parsing string: " + str);
            }
            if (str2 == null || str2.length() <= 0) {
                return new C21483e(str4, str3);
            }
            HashMap hashMap = new HashMap();
            for (int i = 0; i < str2.length(); i = m1287a(hashMap, str2, i)) {
            }
            return new C21483e(str4, str3, hashMap);
        }
        throw new IllegalArgumentException("String value is null");
    }

    /* renamed from: a */
    public static int m1287a(Map<String, String> map, String str, int i) {
        int a = m1288a(str, i);
        String trim = str.substring(i, a).trim();
        if (a < str.length() && str.charAt(a) == '=') {
            a++;
        }
        StringBuilder sb = new StringBuilder(str.length() - a);
        boolean z = false;
        boolean z2 = false;
        while (a < str.length()) {
            char charAt = str.charAt(a);
            if (charAt != '\"') {
                if (charAt != ';') {
                    if (charAt != '\\') {
                        sb.append(charAt);
                    } else if (z) {
                        sb.append(charAt);
                        z = false;
                    } else {
                        z = true;
                    }
                } else if (!z2) {
                    map.put(trim, sb.toString().trim());
                    return a + 1;
                } else {
                    sb.append(charAt);
                }
                a++;
            } else if (z) {
                sb.append(charAt);
                z = false;
                a++;
            } else {
                z2 = !z2;
                a++;
            }
        }
        map.put(trim, sb.toString().trim());
        return a;
    }

    /* renamed from: a */
    protected static int m1288a(String str, int i) {
        int indexOf = str.indexOf(61, i);
        int indexOf2 = str.indexOf(59, i);
        if (indexOf == -1 && indexOf2 == -1) {
            return str.length();
        }
        return indexOf == -1 ? indexOf2 : (indexOf2 != -1 && indexOf >= indexOf2) ? indexOf2 : indexOf;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C21483e eVar = (C21483e) obj;
        Map<String, String> map = this.f66361d;
        if (map == null ? eVar.f66361d == null : map.equals(eVar.f66361d)) {
            return this.f66360c.equalsIgnoreCase(eVar.f66360c) && this.f66359b.equalsIgnoreCase(eVar.f66359b);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((this.f66359b.toLowerCase().hashCode() * 31) + this.f66360c.toLowerCase().hashCode()) * 31;
        Map<String, String> map = this.f66361d;
        return hashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m1281f());
        if (m1282e() != null || m1282e().size() > 0) {
            for (String str : m1282e().keySet()) {
                sb.append(C2794j.f5764b);
                sb.append(str);
                sb.append("=\"");
                sb.append(m1282e().get(str));
                sb.append("\"");
            }
        }
        return sb.toString();
    }

    /* renamed from: f */
    public String m1281f() {
        return m1290a() + "/" + m1284c();
    }
}
