package p448h;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p423f.p437x.p439c.C7234l;

/* renamed from: h.h */
/* loaded from: classes2.dex */
public final class C7306h {

    /* renamed from: a */
    private final Map<String, String> f26579a;

    /* renamed from: b */
    private final String f26580b;

    public C7306h(String str, Map<String, String> map) {
        String str2;
        C7234l.m30617e(str, "scheme");
        C7234l.m30617e(map, "authParams");
        this.f26580b = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale locale = Locale.US;
                C7234l.m30616d(locale, "US");
                str2 = key.toLowerCase(locale);
                C7234l.m30616d(str2, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                str2 = null;
            }
            linkedHashMap.put(str2, value);
        }
        Map<String, String> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C7234l.m30616d(unmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f26579a = unmodifiableMap;
    }

    /* renamed from: a */
    public final Charset mo25317a() {
        String str = this.f26579a.get("charset");
        if (str != null) {
            try {
                Charset forName = Charset.forName(str);
                C7234l.m30616d(forName, "Charset.forName(charset)");
                return forName;
            } catch (Exception unused) {
            }
        }
        Charset charset = StandardCharsets.ISO_8859_1;
        C7234l.m30616d(charset, "ISO_8859_1");
        return charset;
    }

    /* renamed from: b */
    public final String mo25318b() {
        return this.f26579a.get("realm");
    }

    /* renamed from: c */
    public final String mo25319c() {
        return this.f26580b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C7306h) {
            C7306h c7306h = (C7306h) obj;
            if (C7234l.m30613a(c7306h.f26580b, this.f26580b) && C7234l.m30613a(c7306h.f26579a, this.f26579a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f26580b.hashCode()) * 31) + this.f26579a.hashCode();
    }

    public String toString() {
        return this.f26580b + " authParams=" + this.f26579a;
    }
}
