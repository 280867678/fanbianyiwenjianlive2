package e.a.m;

import e.a.w.m;
import java.io.InputStream;
import java.net.URI;
import java.util.Collections;
import java.util.Map;

/* compiled from: HttpRequest.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public final String f7609a;

    /* renamed from: b  reason: collision with root package name */
    public URI f7610b;

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f7611c;

    /* renamed from: d  reason: collision with root package name */
    public final InputStream f7612d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7613e;

    public d(String str, URI uri, Map<String, String> map, InputStream inputStream) {
        Map<String, String> map2;
        this.f7609a = m.b(str);
        this.f7610b = uri;
        if (map == null) {
            map2 = Collections.EMPTY_MAP;
        } else {
            map2 = Collections.unmodifiableMap(map);
        }
        this.f7611c = map2;
        this.f7612d = inputStream;
    }

    public InputStream a() {
        return this.f7612d;
    }

    public long b() {
        String str;
        Map<String, String> map = this.f7611c;
        if (map == null || (str = map.get("Content-Length")) == null || str.isEmpty()) {
            return 0L;
        }
        return Long.valueOf(str).longValue();
    }

    public Map<String, String> c() {
        return this.f7611c;
    }

    public String d() {
        return this.f7609a;
    }

    public URI e() {
        return this.f7610b;
    }

    public boolean f() {
        return this.f7613e;
    }

    public void a(boolean z) {
        this.f7613e = z;
    }
}
