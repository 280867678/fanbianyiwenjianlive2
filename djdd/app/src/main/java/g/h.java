package g;

import g.k0.c;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;

/* compiled from: Challenge.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f11861a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f11862b;

    public h(String str, Map<String, String> map) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (map != null) {
            this.f11861a = str;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey() == null ? null : entry.getKey().toLowerCase(Locale.US), entry.getValue());
            }
            this.f11862b = Collections.unmodifiableMap(linkedHashMap);
        } else {
            throw new NullPointerException("authParams == null");
        }
    }

    public h a(Charset charset) {
        if (charset != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(this.f11862b);
            linkedHashMap.put("charset", charset.name());
            return new h(this.f11861a, linkedHashMap);
        }
        throw new NullPointerException("charset == null");
    }

    public Charset b() {
        String str = this.f11862b.get("charset");
        if (str != null) {
            try {
                return Charset.forName(str);
            } catch (Exception unused) {
            }
        }
        return c.ISO_8859_1;
    }

    public String c() {
        return this.f11862b.get("realm");
    }

    public String d() {
        return this.f11861a;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (hVar.f11861a.equals(this.f11861a) && hVar.f11862b.equals(this.f11862b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f11861a.hashCode()) * 31) + this.f11862b.hashCode();
    }

    public String toString() {
        return this.f11861a + " authParams=" + this.f11862b;
    }

    public Map<String, String> a() {
        return this.f11862b;
    }

    public h(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (str2 != null) {
            this.f11861a = str;
            this.f11862b = Collections.singletonMap("realm", str2);
        } else {
            throw new NullPointerException("realm == null");
        }
    }
}
