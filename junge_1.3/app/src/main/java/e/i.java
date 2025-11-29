package e;

import d.j.b.d;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, String> f3020a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3021b;

    public i(String str, Map<String, String> map) {
        String str2;
        d.d(str, "scheme");
        d.d(map, "authParams");
        this.f3021b = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale locale = Locale.US;
                d.c(locale, "US");
                str2 = key.toLowerCase(locale);
                d.c(str2, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                str2 = null;
            }
            linkedHashMap.put(str2, value);
        }
        Map<String, String> unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        d.c(unmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f3020a = unmodifiableMap;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (d.a(iVar.f3021b, this.f3021b) && d.a(iVar.f3020a, this.f3020a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f3020a.hashCode() + ((this.f3021b.hashCode() + 899) * 31);
    }

    public String toString() {
        return this.f3021b + " authParams=" + this.f3020a;
    }
}
