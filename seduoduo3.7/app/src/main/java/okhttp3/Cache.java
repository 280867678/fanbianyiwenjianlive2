package okhttp3;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.cache.InternalCache;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.p392io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* loaded from: classes3.dex */
public final class Cache implements Closeable, Flushable {

    /* renamed from: a */
    public final InternalCache f41272a;

    /* renamed from: b */
    public final DiskLruCache f41273b;

    /* renamed from: c */
    public int f41274c;

    /* renamed from: d */
    public int f41275d;

    /* renamed from: e */
    public int f41276e;

    /* renamed from: f */
    public int f41277f;

    /* renamed from: g */
    public int f41278g;

    /* renamed from: okhttp3.Cache$2 */
    /* loaded from: classes3.dex */
    public class C52282 implements Iterator<String> {

        /* renamed from: a */
        public final Iterator<DiskLruCache.Snapshot> f41279a;

        /* renamed from: b */
        public String f41280b;

        /* renamed from: c */
        public boolean f41281c;

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f41280b != null) {
                return true;
            }
            this.f41281c = false;
            while (this.f41279a.hasNext()) {
                try {
                    DiskLruCache.Snapshot next = this.f41279a.next();
                    this.f41280b = Okio.m2498a(next.m2994a(0)).mo2464p();
                    if (next != null) {
                        next.close();
                    }
                    return true;
                } catch (IOException unused) {
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f41281c) {
                this.f41279a.remove();
                return;
            }
            throw new IllegalStateException("remove() before next()");
        }

        @Override // java.util.Iterator
        public String next() {
            if (hasNext()) {
                String str = this.f41280b;
                this.f41280b = null;
                this.f41281c = true;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public final class CacheRequestImpl implements CacheRequest {

        /* renamed from: a */
        public final DiskLruCache.Editor f41282a;

        /* renamed from: b */
        public Sink f41283b;

        /* renamed from: c */
        public Sink f41284c;

        /* renamed from: d */
        public boolean f41285d;

        public CacheRequestImpl(final DiskLruCache.Editor editor) {
            this.f41282a = editor;
            this.f41283b = editor.m3002a(1);
            this.f41284c = new ForwardingSink(this.f41283b) { // from class: okhttp3.Cache.CacheRequestImpl.1
                @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    synchronized (Cache.this) {
                        if (!CacheRequestImpl.this.f41285d) {
                            CacheRequestImpl.this.f41285d = true;
                            Cache.this.f41274c++;
                            super.close();
                            editor.m3001b();
                        }
                    }
                }
            };
        }

        @Override // okhttp3.internal.cache.CacheRequest
        /* renamed from: a */
        public Sink mo3030a() {
            return this.f41284c;
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public void abort() {
            synchronized (Cache.this) {
                if (!this.f41285d) {
                    this.f41285d = true;
                    Cache.this.f41275d++;
                    Util.m3071a(this.f41283b);
                    try {
                        this.f41282a.m3003a();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class CacheResponseBody extends ResponseBody {

        /* renamed from: b */
        public final DiskLruCache.Snapshot f41287b;

        /* renamed from: c */
        public final BufferedSource f41288c;

        /* renamed from: d */
        public final String f41289d;

        /* renamed from: e */
        public final String f41290e;

        public CacheResponseBody(final DiskLruCache.Snapshot snapshot, String str, String str2) {
            this.f41287b = snapshot;
            this.f41289d = str;
            this.f41290e = str2;
            this.f41288c = Okio.m2498a(new ForwardingSource(snapshot.m2994a(1)) { // from class: okhttp3.Cache.CacheResponseBody.1
                @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    snapshot.close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: e */
        public long mo224e() {
            try {
                if (this.f41290e != null) {
                    return Long.parseLong(this.f41290e);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: f */
        public MediaType mo223f() {
            String str = this.f41289d;
            if (str != null) {
                return MediaType.m3229b(str);
            }
            return null;
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: g */
        public BufferedSource mo222g() {
            return this.f41288c;
        }
    }

    public Cache(File file, long j) {
        this(file, j, FileSystem.f42064a);
    }

    /* renamed from: a */
    public static String m3423a(HttpUrl httpUrl) {
        return ByteString.m2521d(httpUrl.toString()).mo2438e().mo2439d();
    }

    /* renamed from: b */
    public void m3416b(Request request) throws IOException {
        this.f41273b.m3007g(m3423a(request.m3156g()));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f41273b.close();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f41273b.flush();
    }

    public Cache(File file, long j, FileSystem fileSystem) {
        this.f41272a = new InternalCache() { // from class: okhttp3.Cache.1
            @Override // okhttp3.internal.cache.InternalCache
            /* renamed from: a */
            public CacheRequest mo2989a(Response response) throws IOException {
                return Cache.this.m3421a(response);
            }

            @Override // okhttp3.internal.cache.InternalCache
            /* renamed from: b */
            public Response mo2986b(Request request) throws IOException {
                return Cache.this.m3422a(request);
            }

            @Override // okhttp3.internal.cache.InternalCache
            /* renamed from: a */
            public void mo2990a(Request request) throws IOException {
                Cache.this.m3416b(request);
            }

            @Override // okhttp3.internal.cache.InternalCache
            /* renamed from: a */
            public void mo2988a(Response response, Response response2) {
                Cache.this.m3420a(response, response2);
            }

            @Override // okhttp3.internal.cache.InternalCache
            /* renamed from: a */
            public void mo2991a() {
                Cache.this.m3424a();
            }

            @Override // okhttp3.internal.cache.InternalCache
            /* renamed from: a */
            public void mo2987a(CacheStrategy cacheStrategy) {
                Cache.this.m3419a(cacheStrategy);
            }
        };
        this.f41273b = DiskLruCache.m3016a(fileSystem, file, 201105, 2, j);
    }

    /* renamed from: a */
    public Response m3422a(Request request) {
        try {
            DiskLruCache.Snapshot e = this.f41273b.m3011e(m3423a(request.m3156g()));
            if (e == null) {
                return null;
            }
            try {
                Entry entry = new Entry(e.m2994a(0));
                Response a = entry.m3412a(e);
                if (entry.m3414a(request, a)) {
                    return a;
                }
                Util.m3071a(a.m3134a());
                return null;
            } catch (IOException unused) {
                Util.m3071a(e);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    /* renamed from: a */
    public CacheRequest m3421a(Response response) {
        DiskLruCache.Editor editor;
        String e = response.m3136U().m3158e();
        if (HttpMethod.m2869a(response.m3136U().m3158e())) {
            try {
                m3416b(response.m3136U());
            } catch (IOException unused) {
            }
            return null;
        } else if (!e.equals("GET") || HttpHeaders.m2872c(response)) {
            return null;
        } else {
            Entry entry = new Entry(response);
            try {
                editor = this.f41273b.m3021a(m3423a(response.m3136U().m3156g()));
                if (editor == null) {
                    return null;
                }
                try {
                    entry.m3413a(editor);
                    return new CacheRequestImpl(editor);
                } catch (IOException unused2) {
                    m3418a(editor);
                    return null;
                }
            } catch (IOException unused3) {
                editor = null;
            }
        }
    }

    /* renamed from: a */
    public void m3420a(Response response, Response response2) {
        DiskLruCache.Editor editor;
        Entry entry = new Entry(response2);
        try {
            editor = ((CacheResponseBody) response.m3134a()).f41287b.m2995a();
            if (editor != null) {
                try {
                    entry.m3413a(editor);
                    editor.m3001b();
                } catch (IOException unused) {
                    m3418a(editor);
                }
            }
        } catch (IOException unused2) {
            editor = null;
        }
    }

    /* renamed from: a */
    public final void m3418a(DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.m3003a();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public synchronized void m3419a(CacheStrategy cacheStrategy) {
        this.f41278g++;
        if (cacheStrategy.f41709a != null) {
            this.f41276e++;
        } else if (cacheStrategy.f41710b != null) {
            this.f41277f++;
        }
    }

    /* renamed from: a */
    public synchronized void m3424a() {
        this.f41277f++;
    }

    /* renamed from: a */
    public static int m3417a(BufferedSource bufferedSource) throws IOException {
        try {
            long t = bufferedSource.mo2460t();
            String p = bufferedSource.mo2464p();
            if (t >= 0 && t <= 2147483647L && p.isEmpty()) {
                return (int) t;
            }
            throw new IOException("expected an int but was \"" + t + p + "\"");
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class Entry {

        /* renamed from: a */
        public static final String f41292a = Platform.m2614d().m2613e() + "-Sent-Millis";

        /* renamed from: b */
        public static final String f41293b = Platform.m2614d().m2613e() + "-Received-Millis";

        /* renamed from: c */
        public final String f41294c;

        /* renamed from: d */
        public final Headers f41295d;

        /* renamed from: e */
        public final String f41296e;

        /* renamed from: f */
        public final Protocol f41297f;

        /* renamed from: g */
        public final int f41298g;

        /* renamed from: h */
        public final String f41299h;

        /* renamed from: i */
        public final Headers f41300i;

        /* renamed from: j */
        public final Handshake f41301j;

        /* renamed from: k */
        public final long f41302k;

        /* renamed from: l */
        public final long f41303l;

        public Entry(Source source) throws IOException {
            TlsVersion tlsVersion;
            try {
                BufferedSource a = Okio.m2498a(source);
                this.f41294c = a.mo2464p();
                this.f41296e = a.mo2464p();
                Headers.Builder builder = new Headers.Builder();
                int a2 = Cache.m3417a(a);
                for (int i = 0; i < a2; i++) {
                    builder.m3295a(a.mo2464p());
                }
                this.f41295d = builder.m3296a();
                StatusLine a3 = StatusLine.m2847a(a.mo2464p());
                this.f41297f = a3.f41881a;
                this.f41298g = a3.f41882b;
                this.f41299h = a3.f41883c;
                Headers.Builder builder2 = new Headers.Builder();
                int a4 = Cache.m3417a(a);
                for (int i2 = 0; i2 < a4; i2++) {
                    builder2.m3295a(a.mo2464p());
                }
                String b = builder2.m3292b(f41292a);
                String b2 = builder2.m3292b(f41293b);
                builder2.m3290c(f41292a);
                builder2.m3290c(f41293b);
                long j = 0;
                this.f41302k = b != null ? Long.parseLong(b) : 0L;
                this.f41303l = b2 != null ? Long.parseLong(b2) : j;
                this.f41300i = builder2.m3296a();
                if (m3415a()) {
                    String p = a.mo2464p();
                    if (p.length() <= 0) {
                        CipherSuite a5 = CipherSuite.m3385a(a.mo2464p());
                        List<Certificate> a6 = m3410a(a);
                        List<Certificate> a7 = m3410a(a);
                        if (!a.mo2461s()) {
                            tlsVersion = TlsVersion.m3091a(a.mo2464p());
                        } else {
                            tlsVersion = TlsVersion.SSL_3_0;
                        }
                        this.f41301j = Handshake.m3310a(tlsVersion, a5, a6, a7);
                    } else {
                        throw new IOException("expected \"\" but was \"" + p + "\"");
                    }
                } else {
                    this.f41301j = null;
                }
            } finally {
                source.close();
            }
        }

        /* renamed from: a */
        public void m3413a(DiskLruCache.Editor editor) throws IOException {
            BufferedSink a = Okio.m2499a(editor.m3002a(0));
            a.mo2482b(this.f41294c).writeByte(10);
            a.mo2482b(this.f41296e).writeByte(10);
            a.mo2481d(this.f41295d.m3300b()).writeByte(10);
            int b = this.f41295d.m3300b();
            for (int i = 0; i < b; i++) {
                a.mo2482b(this.f41295d.m3305a(i)).mo2482b(": ").mo2482b(this.f41295d.m3299b(i)).writeByte(10);
            }
            a.mo2482b(new StatusLine(this.f41297f, this.f41298g, this.f41299h).toString()).writeByte(10);
            a.mo2481d(this.f41300i.m3300b() + 2).writeByte(10);
            int b2 = this.f41300i.m3300b();
            for (int i2 = 0; i2 < b2; i2++) {
                a.mo2482b(this.f41300i.m3305a(i2)).mo2482b(": ").mo2482b(this.f41300i.m3299b(i2)).writeByte(10);
            }
            a.mo2482b(f41292a).mo2482b(": ").mo2481d(this.f41302k).writeByte(10);
            a.mo2482b(f41293b).mo2482b(": ").mo2481d(this.f41303l).writeByte(10);
            if (m3415a()) {
                a.writeByte(10);
                a.mo2482b(this.f41301j.m3313a().m3386a()).writeByte(10);
                m3411a(a, this.f41301j.m3308c());
                m3411a(a, this.f41301j.m3309b());
                a.mo2482b(this.f41301j.m3307d().m3089c()).writeByte(10);
            }
            a.close();
        }

        /* renamed from: a */
        public final boolean m3415a() {
            return this.f41294c.startsWith("https://");
        }

        public Entry(Response response) {
            this.f41294c = response.m3136U().m3156g().toString();
            this.f41295d = HttpHeaders.m2870e(response);
            this.f41296e = response.m3136U().m3158e();
            this.f41297f = response.m3138S();
            this.f41298g = response.m3130c();
            this.f41299h = response.m3126g();
            this.f41300i = response.m3128e();
            this.f41301j = response.m3129d();
            this.f41302k = response.m3135V();
            this.f41303l = response.m3137T();
        }

        /* renamed from: a */
        public final List<Certificate> m3410a(BufferedSource bufferedSource) throws IOException {
            int a = Cache.m3417a(bufferedSource);
            if (a == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(a);
                for (int i = 0; i < a; i++) {
                    String p = bufferedSource.mo2464p();
                    Buffer buffer = new Buffer();
                    buffer.mo2485a(ByteString.m2528a(p));
                    arrayList.add(certificateFactory.generateCertificate(buffer.mo2456x()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: a */
        public final void m3411a(BufferedSink bufferedSink, List<Certificate> list) throws IOException {
            try {
                bufferedSink.mo2481d(list.size()).writeByte(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    bufferedSink.mo2482b(ByteString.m2525a(list.get(i).getEncoded()).mo2440c()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: a */
        public boolean m3414a(Request request, Response response) {
            return this.f41294c.equals(request.m3156g().toString()) && this.f41296e.equals(request.m3158e()) && HttpHeaders.m2877a(response, this.f41295d, request);
        }

        /* renamed from: a */
        public Response m3412a(DiskLruCache.Snapshot snapshot) {
            String b = this.f41300i.m3298b("Content-Type");
            String b2 = this.f41300i.m3298b("Content-Length");
            return new Response.Builder().m3113a(new Request.Builder().m3147b(this.f41294c).m3151a(this.f41296e, (RequestBody) null).m3149a(this.f41295d).m3155a()).m3114a(this.f41297f).m3121a(this.f41298g).m3119a(this.f41299h).m3115a(this.f41300i).m3111a(new CacheResponseBody(snapshot, b, b2)).m3116a(this.f41301j).m3109b(this.f41302k).m3120a(this.f41303l).m3122a();
        }
    }
}
