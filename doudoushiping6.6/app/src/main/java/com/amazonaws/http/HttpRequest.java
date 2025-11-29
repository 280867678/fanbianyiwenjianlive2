package com.amazonaws.http;

import com.amazonaws.util.StringUtils;
import java.io.InputStream;
import java.net.URI;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes2.dex */
public class HttpRequest {

    /* renamed from: a */
    private final String f6286a;

    /* renamed from: b */
    private URI f6287b;

    /* renamed from: c */
    private final Map<String, String> f6288c;

    /* renamed from: d */
    private final InputStream f6289d;

    /* renamed from: e */
    private boolean f6290e;

    public HttpRequest(String str, URI uri) {
        this(str, uri, null, null);
    }

    public HttpRequest(String str, URI uri, Map<String, String> map, InputStream inputStream) {
        Map<String, String> map2;
        this.f6286a = StringUtils.m61887e(str);
        this.f6287b = uri;
        if (map == null) {
            map2 = Collections.EMPTY_MAP;
        } else {
            map2 = Collections.unmodifiableMap(map);
        }
        this.f6288c = map2;
        this.f6289d = inputStream;
    }

    /* renamed from: a */
    public String m65974a() {
        return this.f6286a;
    }

    /* renamed from: b */
    public URI m65971b() {
        return this.f6287b;
    }

    /* renamed from: a */
    void m65973a(URI uri) {
        this.f6287b = uri;
    }

    /* renamed from: c */
    public Map<String, String> m65970c() {
        return this.f6288c;
    }

    /* renamed from: d */
    public InputStream m65969d() {
        return this.f6289d;
    }

    /* renamed from: e */
    public long m65968e() {
        String str;
        Map<String, String> map = this.f6288c;
        if (map == null || (str = map.get("Content-Length")) == null || str.isEmpty()) {
            return 0L;
        }
        return Long.valueOf(str).longValue();
    }

    /* renamed from: f */
    public boolean m65967f() {
        return this.f6290e;
    }

    /* renamed from: a */
    public void m65972a(boolean z) {
        this.f6290e = z;
    }
}
