package org.seamless.xhtml;

import com.alipay.sdk.util.C2794j;
import com.tencent.bugly.Bugly;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: org.seamless.xhtml.g */
/* loaded from: classes.dex */
public class C21501g {

    /* renamed from: a */
    private String f66650a;

    /* renamed from: b */
    private String[] f66651b;

    public C21501g(String str, String[] strArr) {
        this.f66650a = str;
        this.f66651b = strArr;
    }

    /* renamed from: a */
    public static C21501g[] m1176a(String str) {
        if (str == null || str.length() == 0) {
            return new C21501g[0];
        }
        ArrayList arrayList = new ArrayList();
        try {
            for (String str2 : str.split(C2794j.f5764b)) {
                String trim = str2.trim();
                if (trim.contains(C16737c.f52579I)) {
                    String[] split = trim.split(C16737c.f52579I);
                    if (split.length == 2) {
                        String trim2 = split[0].trim();
                        String[] split2 = split[1].split(C16737c.f52602r);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str3 : split2) {
                            String trim3 = str3.trim();
                            if (trim3.length() > 0) {
                                arrayList2.add(trim3);
                            }
                        }
                        arrayList.add(new C21501g(trim2, (String[]) arrayList2.toArray(new String[arrayList2.size()])));
                    }
                }
            }
            return (C21501g[]) arrayList.toArray(new C21501g[arrayList.size()]);
        } catch (Exception e) {
            throw new IllegalArgumentException("Can't parse options string: " + str, e);
        }
    }

    /* renamed from: a */
    public String m1177a() {
        return this.f66650a;
    }

    /* renamed from: b */
    public String[] m1175b() {
        return this.f66651b;
    }

    /* renamed from: c */
    public boolean m1174c() {
        return m1175b().length == 1 && m1175b()[0].toLowerCase().equals("true");
    }

    /* renamed from: d */
    public boolean m1173d() {
        return m1175b().length == 1 && m1175b()[0].toLowerCase().equals(Bugly.SDK_IS_DEV);
    }

    /* renamed from: e */
    public String m1172e() {
        return m1175b()[0];
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m1177a());
        sb.append(": ");
        Iterator it2 = Arrays.asList(m1175b()).iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C21501g gVar = (C21501g) obj;
        return this.f66650a.equals(gVar.f66650a) && Arrays.equals(this.f66651b, gVar.f66651b);
    }

    public int hashCode() {
        return (this.f66650a.hashCode() * 31) + Arrays.hashCode(this.f66651b);
    }
}
