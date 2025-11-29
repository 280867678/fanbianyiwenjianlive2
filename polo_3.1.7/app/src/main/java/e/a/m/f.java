package e.a.m;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* compiled from: HttpResponse.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public final String f7614a;

    /* renamed from: b  reason: collision with root package name */
    public final int f7615b;

    /* renamed from: c  reason: collision with root package name */
    public final InputStream f7616c;

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, String> f7617d;

    /* renamed from: e  reason: collision with root package name */
    public InputStream f7618e;

    /* compiled from: HttpResponse.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public String f7619a;

        /* renamed from: b  reason: collision with root package name */
        public int f7620b;

        /* renamed from: c  reason: collision with root package name */
        public InputStream f7621c;

        /* renamed from: d  reason: collision with root package name */
        public final Map<String, String> f7622d = new HashMap();

        public b a(String str) {
            this.f7619a = str;
            return this;
        }

        public b a(int i2) {
            this.f7620b = i2;
            return this;
        }

        public b a(InputStream inputStream) {
            this.f7621c = inputStream;
            return this;
        }

        public b a(String str, String str2) {
            this.f7622d.put(str, str2);
            return this;
        }

        public f a() {
            return new f(this.f7619a, this.f7620b, Collections.unmodifiableMap(this.f7622d), this.f7621c);
        }
    }

    public static b f() {
        return new b();
    }

    public InputStream a() throws IOException {
        if (this.f7618e == null) {
            synchronized (this) {
                if (this.f7616c == null || !"gzip".equals(this.f7617d.get("Content-Encoding"))) {
                    this.f7618e = this.f7616c;
                } else {
                    this.f7618e = new GZIPInputStream(this.f7616c);
                }
            }
        }
        return this.f7618e;
    }

    public Map<String, String> b() {
        return this.f7617d;
    }

    public InputStream c() throws IOException {
        return this.f7616c;
    }

    public int d() {
        return this.f7615b;
    }

    public String e() {
        return this.f7614a;
    }

    public f(String str, int i2, Map<String, String> map, InputStream inputStream) {
        this.f7614a = str;
        this.f7615b = i2;
        this.f7617d = map;
        this.f7616c = inputStream;
    }
}
