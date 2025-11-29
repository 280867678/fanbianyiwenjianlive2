package okhttp3;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.i0.c;

/* compiled from: Challenge.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f10341a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f10342b;

    public h(String str, Map<String, String> map) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (map != null) {
            this.f10341a = str;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey() == null ? null : entry.getKey().toLowerCase(Locale.US), entry.getValue());
            }
            this.f10342b = Collections.unmodifiableMap(linkedHashMap);
        } else {
            throw new NullPointerException("authParams == null");
        }
    }

    public h a(Charset charset) {
        if (charset != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(this.f10342b);
            linkedHashMap.put("charset", charset.name());
            return new h(this.f10341a, linkedHashMap);
        }
        throw new NullPointerException("charset == null");
    }

    public Charset b() {
        String str = this.f10342b.get("charset");
        if (str != null) {
            try {
                return Charset.forName(str);
            } catch (Exception unused) {
            }
        }
        return c.k;
    }

    public String c() {
        return this.f10342b.get("realm");
    }

    public String d() {
        return this.f10341a;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (hVar.f10341a.equals(this.f10341a) && hVar.f10342b.equals(this.f10342b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f10341a.hashCode()) * 31) + this.f10342b.hashCode();
    }

    public String toString() {
        return this.f10341a + " authParams=" + this.f10342b;
    }

    public Map<String, String> a() {
        return this.f10342b;
    }

    public h(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (str2 != null) {
            this.f10341a = str;
            this.f10342b = Collections.singletonMap("realm", str2);
        } else {
            throw new NullPointerException("realm == null");
        }
    }
}
