package e.a.s;

import java.util.HashMap;
import java.util.Map;

/* compiled from: Region.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f7734a;

    /* renamed from: b  reason: collision with root package name */
    public final String f7735b;

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f7736c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, Boolean> f7737d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final Map<String, Boolean> f7738e = new HashMap();

    public a(String str, String str2) {
        this.f7734a = str;
        if (str2 == null || str2.isEmpty()) {
            this.f7735b = "amazonaws.com";
        } else {
            this.f7735b = str2;
        }
    }

    public static a c(String str) {
        return d.a(str);
    }

    public String a() {
        return this.f7735b;
    }

    public Map<String, Boolean> b() {
        return this.f7737d;
    }

    public String d() {
        return this.f7734a;
    }

    public Map<String, String> e() {
        return this.f7736c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        return d().equals(((a) obj).d());
    }

    public int hashCode() {
        return d().hashCode();
    }

    public String toString() {
        return d();
    }

    public String a(String str) {
        return this.f7736c.get(str);
    }

    public boolean b(String str) {
        return this.f7736c.containsKey(str);
    }

    public Map<String, Boolean> c() {
        return this.f7738e;
    }
}
