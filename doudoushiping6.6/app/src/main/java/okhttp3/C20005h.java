package okhttp3;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.annotation.Nullable;
import okhttp3.internal.C20026c;

/* renamed from: okhttp3.h */
/* loaded from: classes3.dex */
public final class C20005h {

    /* renamed from: a */
    private final String f61470a;

    /* renamed from: b */
    private final Map<String, String> f61471b;

    public C20005h(String str, Map<String, String> map) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (map != null) {
            this.f61470a = str;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey() == null ? null : entry.getKey().toLowerCase(Locale.US), entry.getValue());
            }
            this.f61471b = Collections.unmodifiableMap(linkedHashMap);
        } else {
            throw new NullPointerException("authParams == null");
        }
    }

    public C20005h(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("scheme == null");
        } else if (str2 != null) {
            this.f61470a = str;
            this.f61471b = Collections.singletonMap("realm", str2);
        } else {
            throw new NullPointerException("realm == null");
        }
    }

    /* renamed from: a */
    public C20005h m8412a(Charset charset) {
        if (charset != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(this.f61471b);
            linkedHashMap.put("charset", charset.name());
            return new C20005h(this.f61470a, linkedHashMap);
        }
        throw new NullPointerException("charset == null");
    }

    /* renamed from: a */
    public String m8413a() {
        return this.f61470a;
    }

    /* renamed from: b */
    public Map<String, String> m8411b() {
        return this.f61471b;
    }

    /* renamed from: c */
    public String m8410c() {
        return this.f61471b.get("realm");
    }

    /* renamed from: d */
    public Charset m8409d() {
        String str = this.f61471b.get("charset");
        if (str != null) {
            try {
                return Charset.forName(str);
            } catch (Exception unused) {
            }
        }
        return C20026c.f61679f;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof C20005h) {
            C20005h hVar = (C20005h) obj;
            if (hVar.f61470a.equals(this.f61470a) && hVar.f61471b.equals(this.f61471b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((899 + this.f61470a.hashCode()) * 31) + this.f61471b.hashCode();
    }

    public String toString() {
        return this.f61470a + " authParams=" + this.f61471b;
    }
}
