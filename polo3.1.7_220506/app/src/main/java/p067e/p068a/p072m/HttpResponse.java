package p067e.p068a.p072m;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* renamed from: e.a.m.f */
/* loaded from: classes.dex */
public class HttpResponse {

    /* renamed from: a */
    public final String f11834a;

    /* renamed from: b */
    public final int f11835b;

    /* renamed from: c */
    public final InputStream f11836c;

    /* renamed from: d */
    public final Map<String, String> f11837d;

    /* renamed from: e */
    public InputStream f11838e;

    /* compiled from: HttpResponse.java */
    /* renamed from: e.a.m.f$b */
    /* loaded from: classes.dex */
    public static class C3918b {

        /* renamed from: a */
        public String f11839a;

        /* renamed from: b */
        public int f11840b;

        /* renamed from: c */
        public InputStream f11841c;

        /* renamed from: d */
        public final Map<String, String> f11842d = new HashMap();

        /* renamed from: a */
        public C3918b m10828a(String str) {
            this.f11839a = str;
            return this;
        }

        /* renamed from: a */
        public C3918b m10830a(int i) {
            this.f11840b = i;
            return this;
        }

        /* renamed from: a */
        public C3918b m10829a(InputStream inputStream) {
            this.f11841c = inputStream;
            return this;
        }

        /* renamed from: a */
        public C3918b m10827a(String str, String str2) {
            this.f11842d.put(str, str2);
            return this;
        }

        /* renamed from: a */
        public HttpResponse m10831a() {
            return new HttpResponse(this.f11839a, this.f11840b, Collections.unmodifiableMap(this.f11842d), this.f11841c);
        }
    }

    /* renamed from: f */
    public static C3918b m10832f() {
        return new C3918b();
    }

    /* renamed from: a */
    public InputStream m10837a() throws IOException {
        if (this.f11838e == null) {
            synchronized (this) {
                if (this.f11836c == null || !"gzip".equals(this.f11837d.get("Content-Encoding"))) {
                    this.f11838e = this.f11836c;
                } else {
                    this.f11838e = new GZIPInputStream(this.f11836c);
                }
            }
        }
        return this.f11838e;
    }

    /* renamed from: b */
    public Map<String, String> m10836b() {
        return this.f11837d;
    }

    /* renamed from: c */
    public InputStream m10835c() throws IOException {
        return this.f11836c;
    }

    /* renamed from: d */
    public int m10834d() {
        return this.f11835b;
    }

    /* renamed from: e */
    public String m10833e() {
        return this.f11834a;
    }

    public HttpResponse(String str, int i, Map<String, String> map, InputStream inputStream) {
        this.f11834a = str;
        this.f11835b = i;
        this.f11837d = map;
        this.f11836c = inputStream;
    }
}
