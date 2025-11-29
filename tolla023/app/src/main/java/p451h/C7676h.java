package p451h;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p426f.p440x.p442c.C7603l;

/* renamed from: h.h */
/* loaded from: classes2.dex */
public final class C7676h {

    /* renamed from: a */
    private final Map<String, String> f30187a;

    /* renamed from: b */
    private final String f30188b;

    public C7676h(String str, Map<String, String> map) {
        String str2;
        C7603l.m1980e(str, "scheme");
        C7603l.m1980e(map, "authParams");
        this.f30188b = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale locale = Locale.US;
                C7603l.m1981d(locale, "US");
                str2 = key.toLowerCase(locale);
                C7603l.m1981d(str2, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                str2 = null;
            }
            linkedHashMap.put(str2, value);
        }
        Map<String, String> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C7603l.m1981d(unmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f30187a = unmodifiableMap;
    }

    /* renamed from: a */
    public final Charset m1666a() {
        String str = this.f30187a.get("charset");
        if (str != null) {
            try {
                Charset forName = Charset.forName(str);
                C7603l.m1981d(forName, "Charset.forName(charset)");
                return forName;
            } catch (Exception unused) {
            }
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        C7603l.m1981d(charset, "ISO_8859_1");
        return charset;
    }

    /* renamed from: b */
    public final String m1665b() {
        return this.f30187a.get("realm");
    }

    /* renamed from: c */
    public final String m1664c() {
        return this.f30188b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7676h) {
            C7676h c7676h = (C7676h) obj;
            if (C7603l.m1984a(c7676h.f30188b, this.f30188b) && C7603l.m1984a(c7676h.f30187a, this.f30187a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f30188b.hashCode()) * 31) + this.f30187a.hashCode();
    }

    public String toString() {
        return this.f30188b + " authParams=" + this.f30187a;
    }
}
