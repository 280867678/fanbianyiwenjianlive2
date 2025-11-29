package cn.jiguang.p101bg;

import android.text.TextUtils;
import java.io.Serializable;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* renamed from: cn.jiguang.bg.g */
/* loaded from: classes.dex */
public class C1065g implements Serializable {

    /* renamed from: a */
    public String f5672a;

    /* renamed from: b */
    public int f5673b;

    /* renamed from: c */
    public transient InetAddress f5674c;

    public C1065g(String str, int i) {
        this.f5672a = str;
        this.f5673b = i;
    }

    public C1065g(InetAddress inetAddress, int i) {
        this.f5672a = inetAddress.getHostAddress();
        this.f5673b = i;
        this.f5674c = inetAddress;
    }

    /* renamed from: a */
    public static C1065g m20194a(String str) {
        int lastIndexOf;
        String str2;
        if (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(":")) < 0) {
            return null;
        }
        try {
            int intValue = Integer.decode(str.substring(lastIndexOf + 1)).intValue();
            if (lastIndexOf == 0) {
                str2 = "";
            } else {
                int i = str.startsWith("[") ? 1 : 0;
                if (str.charAt(lastIndexOf - 1) == ']') {
                    lastIndexOf--;
                }
                str2 = str.substring(i, lastIndexOf);
            }
            return new C1065g(str2, intValue);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m20191a(LinkedHashSet<C1065g> linkedHashSet) {
        if (linkedHashSet == null || linkedHashSet.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<C1065g> it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            sb.append(it2.next().toString());
            sb.append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    /* renamed from: a */
    public static LinkedHashSet<C1065g> m20192a(LinkedHashMap<String, Integer> linkedHashMap) {
        LinkedHashSet<C1065g> linkedHashSet = new LinkedHashSet<>();
        for (Map.Entry<String, Integer> entry : linkedHashMap.entrySet()) {
            C1065g gVar = new C1065g(entry.getKey(), entry.getValue().intValue());
            if (gVar.m20195a()) {
                linkedHashSet.add(gVar);
            }
        }
        return linkedHashSet;
    }

    /* renamed from: a */
    public static boolean m20193a(String str, int i) {
        return !TextUtils.isEmpty(str) && i > 0 && i <= 65535;
    }

    /* renamed from: b */
    public static LinkedHashSet<C1065g> m20190b(String str) {
        LinkedHashSet<C1065g> linkedHashSet = new LinkedHashSet<>();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                C1065g a = m20194a(str2);
                if (a != null && a.m20195a()) {
                    linkedHashSet.add(a);
                }
            }
        }
        return linkedHashSet;
    }

    /* renamed from: a */
    public boolean m20195a() {
        int i;
        return !TextUtils.isEmpty(this.f5672a) && (i = this.f5673b) > 0 && i <= 65535;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1065g gVar = (C1065g) obj;
        if (this.f5673b == gVar.f5673b) {
            String str = this.f5672a;
            if (str != null) {
                if (str.equals(gVar.f5672a)) {
                    return true;
                }
            } else if (gVar.f5672a == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f5672a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f5673b;
    }

    public String toString() {
        StringBuilder sb;
        String str;
        if (this.f5672a.contains(":")) {
            sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f5672a);
            str = "]:";
        } else {
            sb = new StringBuilder();
            sb.append(this.f5672a);
            str = ":";
        }
        sb.append(str);
        sb.append(this.f5673b);
        return sb.toString();
    }
}
