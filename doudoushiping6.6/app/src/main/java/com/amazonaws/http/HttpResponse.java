package com.amazonaws.http;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* loaded from: classes2.dex */
public class HttpResponse {

    /* renamed from: a */
    private final String f6292a;

    /* renamed from: b */
    private final int f6293b;

    /* renamed from: c */
    private final InputStream f6294c;

    /* renamed from: d */
    private final Map<String, String> f6295d;

    /* renamed from: e */
    private InputStream f6296e;

    private HttpResponse(String str, int i, Map<String, String> map, InputStream inputStream) {
        this.f6292a = str;
        this.f6293b = i;
        this.f6295d = map;
        this.f6294c = inputStream;
    }

    /* renamed from: a */
    public Map<String, String> m65963a() {
        return this.f6295d;
    }

    /* renamed from: b */
    public InputStream m65962b() throws IOException {
        if (this.f6296e == null) {
            synchronized (this) {
                if (this.f6294c == null || !"gzip".equals(this.f6295d.get("Content-Encoding"))) {
                    this.f6296e = this.f6294c;
                } else {
                    this.f6296e = new GZIPInputStream(this.f6294c);
                }
            }
        }
        return this.f6296e;
    }

    /* renamed from: c */
    public InputStream m65961c() throws IOException {
        return this.f6294c;
    }

    /* renamed from: d */
    public String m65960d() {
        return this.f6292a;
    }

    /* renamed from: e */
    public int m65959e() {
        return this.f6293b;
    }

    /* renamed from: f */
    public static Builder m65958f() {
        return new Builder();
    }

    /* loaded from: classes2.dex */
    public static class Builder {

        /* renamed from: a */
        private String f6297a;

        /* renamed from: b */
        private int f6298b;

        /* renamed from: c */
        private InputStream f6299c;

        /* renamed from: d */
        private final Map<String, String> f6300d = new HashMap();

        /* renamed from: a */
        public Builder m65954a(String str) {
            this.f6297a = str;
            return this;
        }

        /* renamed from: a */
        public Builder m65956a(int i) {
            this.f6298b = i;
            return this;
        }

        /* renamed from: a */
        public Builder m65955a(InputStream inputStream) {
            this.f6299c = inputStream;
            return this;
        }

        /* renamed from: a */
        public Builder m65953a(String str, String str2) {
            this.f6300d.put(str, str2);
            return this;
        }

        /* renamed from: a */
        public HttpResponse m65957a() {
            return new HttpResponse(this.f6297a, this.f6298b, Collections.unmodifiableMap(this.f6300d), this.f6299c);
        }
    }
}
