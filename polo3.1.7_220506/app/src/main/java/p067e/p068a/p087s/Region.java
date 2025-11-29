package p067e.p068a.p087s;

import java.util.HashMap;
import java.util.Map;

/* renamed from: e.a.s.a */
/* loaded from: classes.dex */
public final class Region {

    /* renamed from: a */
    public final String f11976a;

    /* renamed from: b */
    public final String f11977b;

    /* renamed from: c */
    public final Map<String, String> f11978c = new HashMap();

    /* renamed from: d */
    public final Map<String, Boolean> f11979d = new HashMap();

    /* renamed from: e */
    public final Map<String, Boolean> f11980e = new HashMap();

    public Region(String str, String str2) {
        this.f11976a = str;
        if (str2 == null || str2.isEmpty()) {
            this.f11977b = "amazonaws.com";
        } else {
            this.f11977b = str2;
        }
    }

    /* renamed from: c */
    public static Region m10664c(String str) {
        return RegionUtils.m10651a(str);
    }

    /* renamed from: a */
    public String m10669a() {
        return this.f11977b;
    }

    /* renamed from: b */
    public Map<String, Boolean> m10667b() {
        return this.f11979d;
    }

    /* renamed from: d */
    public String m10663d() {
        return this.f11976a;
    }

    /* renamed from: e */
    public Map<String, String> m10662e() {
        return this.f11978c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Region)) {
            return false;
        }
        return m10663d().equals(((Region) obj).m10663d());
    }

    public int hashCode() {
        return m10663d().hashCode();
    }

    public String toString() {
        return m10663d();
    }

    /* renamed from: a */
    public String m10668a(String str) {
        return this.f11978c.get(str);
    }

    /* renamed from: b */
    public boolean m10666b(String str) {
        return this.f11978c.containsKey(str);
    }

    /* renamed from: c */
    public Map<String, Boolean> m10665c() {
        return this.f11980e;
    }
}
