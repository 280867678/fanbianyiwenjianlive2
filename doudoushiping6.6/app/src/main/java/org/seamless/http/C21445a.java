package org.seamless.http;

import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.eclipse.jetty.http.C20551j;

/* renamed from: org.seamless.http.a */
/* loaded from: classes.dex */
public class C21445a {

    /* renamed from: a */
    private int f66267a = -1;

    /* renamed from: b */
    private int f66268b = -1;

    /* renamed from: c */
    private boolean f66269c = false;

    /* renamed from: d */
    private List<String> f66270d = new ArrayList();

    /* renamed from: e */
    private boolean f66271e = false;

    /* renamed from: f */
    private List<String> f66272f = new ArrayList();

    /* renamed from: g */
    private boolean f66273g = false;

    /* renamed from: h */
    private boolean f66274h = true;

    /* renamed from: i */
    private boolean f66275i = false;

    /* renamed from: j */
    private boolean f66276j = false;

    /* renamed from: k */
    private Map<String, String> f66277k = new HashMap();

    /* renamed from: a */
    public int m1505a() {
        return this.f66267a;
    }

    /* renamed from: a */
    public void m1504a(int i) {
        this.f66267a = i;
    }

    /* renamed from: b */
    public int m1498b() {
        return this.f66268b;
    }

    /* renamed from: b */
    public void m1497b(int i) {
        this.f66268b = i;
    }

    /* renamed from: c */
    public boolean m1494c() {
        return this.f66269c;
    }

    /* renamed from: a */
    public void m1499a(boolean z) {
        this.f66269c = z;
    }

    /* renamed from: d */
    public List<String> m1492d() {
        return this.f66270d;
    }

    /* renamed from: a */
    public void m1501a(List<String> list) {
        this.f66270d = list;
    }

    /* renamed from: e */
    public boolean m1490e() {
        return this.f66271e;
    }

    /* renamed from: b */
    public void m1495b(boolean z) {
        this.f66271e = z;
    }

    /* renamed from: f */
    public List<String> m1488f() {
        return this.f66272f;
    }

    /* renamed from: b */
    public void m1496b(List<String> list) {
        this.f66272f = list;
    }

    /* renamed from: g */
    public boolean m1486g() {
        return this.f66273g;
    }

    /* renamed from: c */
    public void m1493c(boolean z) {
        this.f66273g = z;
    }

    /* renamed from: h */
    public boolean m1485h() {
        return this.f66274h;
    }

    /* renamed from: d */
    public void m1491d(boolean z) {
        this.f66274h = z;
    }

    /* renamed from: i */
    public boolean m1484i() {
        return this.f66275i;
    }

    /* renamed from: e */
    public void m1489e(boolean z) {
        this.f66275i = z;
    }

    /* renamed from: j */
    public boolean m1483j() {
        return this.f66276j;
    }

    /* renamed from: f */
    public void m1487f(boolean z) {
        this.f66276j = z;
    }

    /* renamed from: k */
    public Map<String, String> m1482k() {
        return this.f66277k;
    }

    /* renamed from: a */
    public void m1500a(Map<String, String> map) {
        this.f66277k = map;
    }

    /* renamed from: a */
    public static C21445a m1503a(String str) throws IllegalArgumentException {
        String str2;
        if (str == null) {
            return null;
        }
        C21445a aVar = new C21445a();
        for (String str3 : str.split(C16737c.f52602r)) {
            String[] split = str3.trim().split("=");
            String trim = split[0].trim();
            if (split.length > 1) {
                str2 = split[1].trim();
                if (str2.startsWith("\"")) {
                    str2 = str2.substring(1);
                }
                if (str2.endsWith("\"")) {
                    str2 = str2.substring(0, str2.length() - 1);
                }
            } else {
                str2 = null;
            }
            String lowerCase = trim.toLowerCase();
            if (C20551j.f63435j.equals(lowerCase)) {
                aVar.m1499a(true);
                if (str2 != null && !"".equals(str2)) {
                    aVar.m1492d().add(str2);
                }
            } else if ("private".equals(lowerCase)) {
                aVar.m1495b(true);
                if (str2 != null && !"".equals(str2)) {
                    aVar.m1488f().add(str2);
                }
            } else if ("no-store".equals(lowerCase)) {
                aVar.m1493c(true);
            } else if ("max-age".equals(lowerCase)) {
                if (str2 != null) {
                    aVar.m1504a(Integer.valueOf(str2).intValue());
                } else {
                    throw new IllegalArgumentException("CacheControl max-age header does not have a value: " + str2);
                }
            } else if ("s-maxage".equals(lowerCase)) {
                if (str2 != null) {
                    aVar.m1497b(Integer.valueOf(str2).intValue());
                } else {
                    throw new IllegalArgumentException("CacheControl s-maxage header does not have a value: " + str2);
                }
            } else if ("no-transform".equals(lowerCase)) {
                aVar.m1491d(true);
            } else if ("must-revalidate".equals(lowerCase)) {
                aVar.m1489e(true);
            } else if ("proxy-revalidate".equals(lowerCase)) {
                aVar.m1487f(true);
            } else if (!"public".equals(lowerCase)) {
                if (str2 == null) {
                    str2 = "";
                }
                aVar.m1482k().put(trim, str2);
            }
        }
        return aVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!m1490e()) {
            sb.append("public");
        }
        if (m1484i()) {
            m1502a("must-revalidate", sb);
        }
        if (m1485h()) {
            m1502a("no-transform", sb);
        }
        if (m1486g()) {
            m1502a("no-store", sb);
        }
        if (m1483j()) {
            m1502a("proxy-revalidate", sb);
        }
        if (m1498b() > -1) {
            StringBuilder a = m1502a("s-maxage", sb);
            a.append("=");
            a.append(m1498b());
        }
        if (m1505a() > -1) {
            StringBuilder a2 = m1502a("max-age", sb);
            a2.append("=");
            a2.append(m1505a());
        }
        if (m1494c()) {
            if (m1492d().size() < 1) {
                m1502a(C20551j.f63435j, sb);
            } else {
                for (String str : m1492d()) {
                    StringBuilder a3 = m1502a(C20551j.f63435j, sb);
                    a3.append("=\"");
                    a3.append(str);
                    a3.append("\"");
                }
            }
        }
        if (m1490e()) {
            if (m1488f().size() < 1) {
                m1502a("private", sb);
            } else {
                for (String str2 : m1488f()) {
                    StringBuilder a4 = m1502a("private", sb);
                    a4.append("=\"");
                    a4.append(str2);
                    a4.append("\"");
                }
            }
        }
        for (String str3 : m1482k().keySet()) {
            String str4 = m1482k().get(str3);
            m1502a(str3, sb);
            if (str4 != null && !"".equals(str4)) {
                sb.append("=\"");
                sb.append(str4);
                sb.append("\"");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    private StringBuilder m1502a(String str, StringBuilder sb) {
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(str);
        return sb;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C21445a aVar = (C21445a) obj;
        return this.f66267a == aVar.f66267a && this.f66275i == aVar.f66275i && this.f66269c == aVar.f66269c && this.f66273g == aVar.f66273g && this.f66274h == aVar.f66274h && this.f66271e == aVar.f66271e && this.f66276j == aVar.f66276j && this.f66268b == aVar.f66268b && this.f66277k.equals(aVar.f66277k) && this.f66270d.equals(aVar.f66270d) && this.f66272f.equals(aVar.f66272f);
    }

    public int hashCode() {
        return (((((((((((((((((((this.f66267a * 31) + this.f66268b) * 31) + (this.f66269c ? 1 : 0)) * 31) + this.f66270d.hashCode()) * 31) + (this.f66271e ? 1 : 0)) * 31) + this.f66272f.hashCode()) * 31) + (this.f66273g ? 1 : 0)) * 31) + (this.f66274h ? 1 : 0)) * 31) + (this.f66275i ? 1 : 0)) * 31) + (this.f66276j ? 1 : 0)) * 31) + this.f66277k.hashCode();
    }
}
