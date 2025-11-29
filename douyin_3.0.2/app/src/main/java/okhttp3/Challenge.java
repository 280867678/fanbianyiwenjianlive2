package okhttp3;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.internal.C6448c;

/* renamed from: okhttp3.h */
/* loaded from: classes2.dex */
public final class Challenge {

    /* renamed from: a */
    private final String f33003a;

    /* renamed from: b */
    private final Map<String, String> f33004b;

    public Challenge(String str, Map<String, String> map) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (map != null) {
            this.f33003a = str;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey() == null ? null : entry.getKey().toLowerCase(Locale.US), entry.getValue());
            }
            this.f33004b = Collections.unmodifiableMap(linkedHashMap);
        } else {
            throw new NullPointerException("authParams == null");
        }
    }

    public Challenge(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (str2 != null) {
            this.f33003a = str;
            this.f33004b = Collections.singletonMap("realm", str2);
        } else {
            throw new NullPointerException("realm == null");
        }
    }

    /* renamed from: a */
    public Challenge m1727a(Charset charset) {
        if (charset != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(this.f33004b);
            linkedHashMap.put("charset", charset.name());
            return new Challenge(this.f33003a, linkedHashMap);
        }
        throw new NullPointerException("charset == null");
    }

    /* renamed from: a */
    public String m1728a() {
        return this.f33003a;
    }

    /* renamed from: b */
    public Map<String, String> m1726b() {
        return this.f33004b;
    }

    /* renamed from: c */
    public String m1725c() {
        return this.f33004b.get("realm");
    }

    /* renamed from: d */
    public Charset m1724d() {
        String str = this.f33004b.get("charset");
        if (str != null) {
            try {
                return Charset.forName(str);
            } catch (Exception unused) {
            }
        }
        return C6448c.f33232f;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Challenge) {
            Challenge hVar = (Challenge) obj;
            if (hVar.f33003a.equals(this.f33003a) && hVar.f33004b.equals(this.f33004b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f33003a.hashCode()) * 31) + this.f33004b.hashCode();
    }

    public String toString() {
        return this.f33003a + " authParams=" + this.f33004b;
    }
}
