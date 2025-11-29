package p067e.p068a.p072m;

import java.io.InputStream;
import java.net.URI;
import java.util.Collections;
import java.util.Map;
import p067e.p068a.p097w.StringUtils;

/* renamed from: e.a.m.d */
/* loaded from: classes.dex */
public class HttpRequest {

    /* renamed from: a */
    public final String f11829a;

    /* renamed from: b */
    public URI f11830b;

    /* renamed from: c */
    public final Map<String, String> f11831c;

    /* renamed from: d */
    public final InputStream f11832d;

    /* renamed from: e */
    public boolean f11833e;

    public HttpRequest(String str, URI uri, Map<String, String> map, InputStream inputStream) {
        Map<String, String> map2;
        this.f11829a = StringUtils.m10465b(str);
        this.f11830b = uri;
        if (map == null) {
            map2 = Collections.EMPTY_MAP;
        } else {
            map2 = Collections.unmodifiableMap(map);
        }
        this.f11831c = map2;
        this.f11832d = inputStream;
    }

    /* renamed from: a */
    public InputStream m10847a() {
        return this.f11832d;
    }

    /* renamed from: b */
    public long m10845b() {
        String str;
        Map<String, String> map = this.f11831c;
        if (map == null || (str = map.get("Content-Length")) == null || str.isEmpty()) {
            return 0L;
        }
        return Long.valueOf(str).longValue();
    }

    /* renamed from: c */
    public Map<String, String> m10844c() {
        return this.f11831c;
    }

    /* renamed from: d */
    public String m10843d() {
        return this.f11829a;
    }

    /* renamed from: e */
    public URI m10842e() {
        return this.f11830b;
    }

    /* renamed from: f */
    public boolean m10841f() {
        return this.f11833e;
    }

    /* renamed from: a */
    public void m10846a(boolean z) {
        this.f11833e = z;
    }
}
