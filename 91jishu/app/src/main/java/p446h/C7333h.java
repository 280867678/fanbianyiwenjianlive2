package p446h;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p421f.p435x.p437c.C7261l;

/* renamed from: h.h */
/* loaded from: classes2.dex */
public final class C7333h {

    /* renamed from: a */
    private final Map<String, String> f29428a;

    /* renamed from: b */
    private final String f29429b;

    public C7333h(String str, Map<String, String> map) {
        String str2;
        C7261l.m1863e(str, "scheme");
        C7261l.m1863e(map, "authParams");
        this.f29429b = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale locale = Locale.US;
                C7261l.m1864d(locale, "US");
                str2 = key.toLowerCase(locale);
                C7261l.m1864d(str2, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                str2 = null;
            }
            linkedHashMap.put(str2, value);
        }
        Map<String, String> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C7261l.m1864d(unmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f29428a = unmodifiableMap;
    }

    /* renamed from: a */
    public final Charset m1555a() {
        String str = this.f29428a.get("charset");
        if (str != null) {
            try {
                Charset forName = Charset.forName(str);
                C7261l.m1864d(forName, "Charset.forName(charset)");
                return forName;
            } catch (Exception unused) {
            }
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        C7261l.m1864d(charset, "ISO_8859_1");
        return charset;
    }

    /* renamed from: b */
    public final String m1554b() {
        return this.f29428a.get("realm");
    }

    /* renamed from: c */
    public final String m1553c() {
        return this.f29429b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7333h) {
            C7333h c7333h = (C7333h) obj;
            if (C7261l.m1867a(c7333h.f29429b, this.f29429b) && C7261l.m1867a(c7333h.f29428a, this.f29428a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f29429b.hashCode()) * 31) + this.f29428a.hashCode();
    }

    public String toString() {
        return this.f29429b + " authParams=" + this.f29428a;
    }
}
