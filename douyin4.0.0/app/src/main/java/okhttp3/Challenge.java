package okhttp3;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.internal.C7516c;

/* renamed from: okhttp3.h */
/* loaded from: classes2.dex */
public final class Challenge {

    /* renamed from: a */
    private final String f36521a;

    /* renamed from: b */
    private final Map<String, String> f36522b;

    public Challenge(String str, Map<String, String> map) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (map != null) {
            this.f36521a = str;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey() == null ? null : entry.getKey().toLowerCase(Locale.US), entry.getValue());
            }
            this.f36522b = Collections.unmodifiableMap(linkedHashMap);
        } else {
            throw new NullPointerException("authParams == null");
        }
    }

    public Challenge(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (str2 != null) {
            this.f36521a = str;
            this.f36522b = Collections.singletonMap("realm", str2);
        } else {
            throw new NullPointerException("realm == null");
        }
    }

    /* renamed from: a */
    public Challenge m1727a(Charset charset) {
        if (charset != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(this.f36522b);
            linkedHashMap.put("charset", charset.name());
            return new Challenge(this.f36521a, linkedHashMap);
        }
        throw new NullPointerException("charset == null");
    }

    /* renamed from: a */
    public String m1728a() {
        return this.f36521a;
    }

    /* renamed from: b */
    public Map<String, String> m1726b() {
        return this.f36522b;
    }

    /* renamed from: c */
    public String m1725c() {
        return this.f36522b.get("realm");
    }

    /* renamed from: d */
    public Charset m1724d() {
        String str = this.f36522b.get("charset");
        if (str != null) {
            try {
                return Charset.forName(str);
            } catch (Exception unused) {
            }
        }
        return C7516c.f36750f;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Challenge) {
            Challenge hVar = (Challenge) obj;
            if (hVar.f36521a.equals(this.f36521a) && hVar.f36522b.equals(this.f36522b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f36521a.hashCode()) * 31) + this.f36522b.hashCode();
    }

    public String toString() {
        return this.f36521a + " authParams=" + this.f36522b;
    }
}
