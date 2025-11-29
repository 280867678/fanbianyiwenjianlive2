package okhttp3;

import com.lzy.okgo.model.HttpHeaders;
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
import javax.annotation.Nullable;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.i0.e.d;
import okhttp3.i0.e.f;
import okhttp3.i0.g.k;
import okhttp3.u;
import okio.ByteString;
import okio.g;
import okio.h;
import okio.o;
import okio.w;
import okio.x;

/* compiled from: Cache.java */
/* loaded from: classes2.dex */
public final class c implements Closeable, Flushable {
    private static final int v0 = 201105;
    private static final int w0 = 0;
    private static final int x0 = 1;
    private static final int y0 = 2;
    final f o0;
    final okhttp3.i0.e.d p0;
    int q0;
    int r0;
    private int s0;
    private int t0;
    private int u0;

    /* compiled from: Cache.java */
    /* loaded from: classes2.dex */
    class a implements f {
        a() {
        }

        @Override // okhttp3.i0.e.f
        public okhttp3.i0.e.b a(d0 d0Var) throws IOException {
            return c.this.a(d0Var);
        }

        @Override // okhttp3.i0.e.f
        public d0 b(b0 b0Var) throws IOException {
            return c.this.a(b0Var);
        }

        @Override // okhttp3.i0.e.f
        public void a(b0 b0Var) throws IOException {
            c.this.b(b0Var);
        }

        @Override // okhttp3.i0.e.f
        public void a(d0 d0Var, d0 d0Var2) {
            c.this.a(d0Var, d0Var2);
        }

        @Override // okhttp3.i0.e.f
        public void a() {
            c.this.Z();
        }

        @Override // okhttp3.i0.e.f
        public void a(okhttp3.i0.e.c cVar) {
            c.this.a(cVar);
        }
    }

    /* compiled from: Cache.java */
    /* loaded from: classes2.dex */
    class b implements Iterator<String> {
        final Iterator<d.f> o0;
        @Nullable
        String p0;
        boolean q0;

        b() throws IOException {
            this.o0 = c.this.p0.Y();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.p0 != null) {
                return true;
            }
            this.q0 = false;
            while (this.o0.hasNext()) {
                d.f next = this.o0.next();
                try {
                    this.p0 = o.a(next.i(0)).m();
                    return true;
                } catch (IOException unused) {
                } finally {
                    next.close();
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.q0) {
                this.o0.remove();
                return;
            }
            throw new IllegalStateException("remove() before next()");
        }

        @Override // java.util.Iterator
        public String next() {
            if (hasNext()) {
                String str = this.p0;
                this.p0 = null;
                this.q0 = true;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cache.java */
    /* renamed from: okhttp3.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public final class C0386c implements okhttp3.i0.e.b {

        /* renamed from: a  reason: collision with root package name */
        private final d.C0388d f10302a;

        /* renamed from: b  reason: collision with root package name */
        private w f10303b;

        /* renamed from: c  reason: collision with root package name */
        private w f10304c;

        /* renamed from: d  reason: collision with root package name */
        boolean f10305d;

        /* compiled from: Cache.java */
        /* renamed from: okhttp3.c$c$a */
        /* loaded from: classes2.dex */
        class a extends g {
            final /* synthetic */ c p0;
            final /* synthetic */ d.C0388d q0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(w wVar, c cVar, d.C0388d dVar) {
                super(wVar);
                this.p0 = cVar;
                this.q0 = dVar;
            }

            @Override // okio.g, okio.w, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                synchronized (c.this) {
                    if (!C0386c.this.f10305d) {
                        C0386c.this.f10305d = true;
                        c.this.q0++;
                        super.close();
                        this.q0.c();
                    }
                }
            }
        }

        C0386c(d.C0388d dVar) {
            this.f10302a = dVar;
            this.f10303b = dVar.a(1);
            this.f10304c = new a(this.f10303b, c.this, dVar);
        }

        @Override // okhttp3.i0.e.b
        public void a() {
            synchronized (c.this) {
                if (!this.f10305d) {
                    this.f10305d = true;
                    c.this.r0++;
                    okhttp3.i0.c.a(this.f10303b);
                    try {
                        this.f10302a.a();
                    } catch (IOException unused) {
                    }
                }
            }
        }

        @Override // okhttp3.i0.e.b
        public w b() {
            return this.f10304c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cache.java */
    /* loaded from: classes2.dex */
    public static class d extends e0 {
        final d.f p0;
        private final okio.e q0;
        @Nullable
        private final String r0;
        @Nullable
        private final String s0;

        /* compiled from: Cache.java */
        /* loaded from: classes2.dex */
        class a extends h {
            final /* synthetic */ d.f p0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(x xVar, d.f fVar) {
                super(xVar);
                this.p0 = fVar;
            }

            @Override // okio.h, okio.x, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.p0.close();
                super.close();
            }
        }

        d(d.f fVar, String str, String str2) {
            this.p0 = fVar;
            this.r0 = str;
            this.s0 = str2;
            this.q0 = o.a(new a(fVar.i(1), fVar));
        }

        @Override // okhttp3.e0
        public long T() {
            try {
                if (this.s0 != null) {
                    return Long.parseLong(this.s0);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // okhttp3.e0
        public x U() {
            String str = this.r0;
            if (str != null) {
                return x.b(str);
            }
            return null;
        }

        @Override // okhttp3.e0
        public okio.e V() {
            return this.q0;
        }
    }

    public c(File file, long j) {
        this(file, j, okhttp3.i0.i.a.f10396a);
    }

    public static String a(v vVar) {
        return ByteString.encodeUtf8(vVar.toString()).md5().hex();
    }

    public void Q() throws IOException {
        this.p0.Q();
    }

    public File R() {
        return this.p0.S();
    }

    public void S() throws IOException {
        this.p0.R();
    }

    public synchronized int T() {
        return this.t0;
    }

    public void U() throws IOException {
        this.p0.U();
    }

    public long V() {
        return this.p0.T();
    }

    public synchronized int W() {
        return this.s0;
    }

    public synchronized int X() {
        return this.u0;
    }

    public long Y() throws IOException {
        return this.p0.X();
    }

    synchronized void Z() {
        this.t0++;
    }

    public Iterator<String> a0() throws IOException {
        return new b();
    }

    void b(b0 b0Var) throws IOException {
        this.p0.g(a(b0Var.h()));
    }

    public synchronized int b0() {
        return this.r0;
    }

    public synchronized int c0() {
        return this.q0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.p0.close();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.p0.flush();
    }

    public boolean isClosed() {
        return this.p0.isClosed();
    }

    c(File file, long j, okhttp3.i0.i.a aVar) {
        this.o0 = new a();
        this.p0 = okhttp3.i0.e.d.a(aVar, file, v0, 2, j);
    }

    @Nullable
    d0 a(b0 b0Var) {
        try {
            d.f f = this.p0.f(a(b0Var.h()));
            if (f == null) {
                return null;
            }
            try {
                e eVar = new e(f.i(0));
                d0 a2 = eVar.a(f);
                if (eVar.a(b0Var, a2)) {
                    return a2;
                }
                okhttp3.i0.c.a(a2.Q());
                return null;
            } catch (IOException unused) {
                okhttp3.i0.c.a(f);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Nullable
    okhttp3.i0.e.b a(d0 d0Var) {
        d.C0388d dVar;
        String e2 = d0Var.f0().e();
        if (okhttp3.i0.g.f.a(d0Var.f0().e())) {
            try {
                b(d0Var.f0());
            } catch (IOException unused) {
            }
            return null;
        } else if (!e2.equals("GET") || okhttp3.i0.g.e.c(d0Var)) {
            return null;
        } else {
            e eVar = new e(d0Var);
            try {
                dVar = this.p0.e(a(d0Var.f0().h()));
                if (dVar == null) {
                    return null;
                }
                try {
                    eVar.a(dVar);
                    return new C0386c(dVar);
                } catch (IOException unused2) {
                    a(dVar);
                    return null;
                }
            } catch (IOException unused3) {
                dVar = null;
            }
        }
    }

    void a(d0 d0Var, d0 d0Var2) {
        d.C0388d dVar;
        e eVar = new e(d0Var2);
        try {
            dVar = ((d) d0Var.Q()).p0.Q();
            if (dVar != null) {
                try {
                    eVar.a(dVar);
                    dVar.c();
                } catch (IOException unused) {
                    a(dVar);
                }
            }
        } catch (IOException unused2) {
            dVar = null;
        }
    }

    private void a(@Nullable d.C0388d dVar) {
        if (dVar != null) {
            try {
                dVar.a();
            } catch (IOException unused) {
            }
        }
    }

    synchronized void a(okhttp3.i0.e.c cVar) {
        this.u0++;
        if (cVar.f10353a != null) {
            this.s0++;
        } else if (cVar.f10354b != null) {
            this.t0++;
        }
    }

    static int a(okio.e eVar) throws IOException {
        try {
            long j = eVar.j();
            String m = eVar.m();
            if (j >= 0 && j <= 2147483647L && m.isEmpty()) {
                return (int) j;
            }
            throw new IOException("expected an int but was \"" + j + m + "\"");
        } catch (NumberFormatException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cache.java */
    /* loaded from: classes2.dex */
    public static final class e {
        private static final String k = okhttp3.i0.j.f.d().a() + "-Sent-Millis";
        private static final String l = okhttp3.i0.j.f.d().a() + "-Received-Millis";

        /* renamed from: a  reason: collision with root package name */
        private final String f10306a;

        /* renamed from: b  reason: collision with root package name */
        private final u f10307b;

        /* renamed from: c  reason: collision with root package name */
        private final String f10308c;

        /* renamed from: d  reason: collision with root package name */
        private final Protocol f10309d;
        private final int e;
        private final String f;
        private final u g;
        @Nullable
        private final t h;
        private final long i;
        private final long j;

        e(x xVar) throws IOException {
            TlsVersion tlsVersion;
            try {
                okio.e a2 = o.a(xVar);
                this.f10306a = a2.m();
                this.f10308c = a2.m();
                u.a aVar = new u.a();
                int a3 = c.a(a2);
                for (int i = 0; i < a3; i++) {
                    aVar.b(a2.m());
                }
                this.f10307b = aVar.a();
                k a4 = k.a(a2.m());
                this.f10309d = a4.f10390a;
                this.e = a4.f10391b;
                this.f = a4.f10392c;
                u.a aVar2 = new u.a();
                int a5 = c.a(a2);
                for (int i2 = 0; i2 < a5; i2++) {
                    aVar2.b(a2.m());
                }
                String c2 = aVar2.c(k);
                String c3 = aVar2.c(l);
                aVar2.d(k);
                aVar2.d(l);
                long j = 0;
                this.i = c2 != null ? Long.parseLong(c2) : 0L;
                this.j = c3 != null ? Long.parseLong(c3) : j;
                this.g = aVar2.a();
                if (a()) {
                    String m = a2.m();
                    if (m.length() <= 0) {
                        i a6 = i.a(a2.m());
                        List<Certificate> a7 = a(a2);
                        List<Certificate> a8 = a(a2);
                        if (!a2.h()) {
                            tlsVersion = TlsVersion.forJavaName(a2.m());
                        } else {
                            tlsVersion = TlsVersion.SSL_3_0;
                        }
                        this.h = t.a(tlsVersion, a6, a7, a8);
                    } else {
                        throw new IOException("expected \"\" but was \"" + m + "\"");
                    }
                } else {
                    this.h = null;
                }
            } finally {
                xVar.close();
            }
        }

        public void a(d.C0388d dVar) throws IOException {
            okio.d a2 = o.a(dVar.a(0));
            a2.a(this.f10306a).writeByte(10);
            a2.a(this.f10308c).writeByte(10);
            a2.c(this.f10307b.d()).writeByte(10);
            int d2 = this.f10307b.d();
            for (int i = 0; i < d2; i++) {
                a2.a(this.f10307b.a(i)).a(": ").a(this.f10307b.b(i)).writeByte(10);
            }
            a2.a(new k(this.f10309d, this.e, this.f).toString()).writeByte(10);
            a2.c(this.g.d() + 2).writeByte(10);
            int d3 = this.g.d();
            for (int i2 = 0; i2 < d3; i2++) {
                a2.a(this.g.a(i2)).a(": ").a(this.g.b(i2)).writeByte(10);
            }
            a2.a(k).a(": ").c(this.i).writeByte(10);
            a2.a(l).a(": ").c(this.j).writeByte(10);
            if (a()) {
                a2.writeByte(10);
                a2.a(this.h.a().a()).writeByte(10);
                a(a2, this.h.d());
                a(a2, this.h.b());
                a2.a(this.h.f().javaName()).writeByte(10);
            }
            a2.close();
        }

        private boolean a() {
            return this.f10306a.startsWith("https://");
        }

        e(d0 d0Var) {
            this.f10306a = d0Var.f0().h().toString();
            this.f10307b = okhttp3.i0.g.e.e(d0Var);
            this.f10308c = d0Var.f0().e();
            this.f10309d = d0Var.d0();
            this.e = d0Var.U();
            this.f = d0Var.Z();
            this.g = d0Var.W();
            this.h = d0Var.V();
            this.i = d0Var.g0();
            this.j = d0Var.e0();
        }

        private List<Certificate> a(okio.e eVar) throws IOException {
            int a2 = c.a(eVar);
            if (a2 == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory instance = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(a2);
                for (int i = 0; i < a2; i++) {
                    String m = eVar.m();
                    okio.c cVar = new okio.c();
                    cVar.a(ByteString.decodeBase64(m));
                    arrayList.add(instance.generateCertificate(cVar.s()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        private void a(okio.d dVar, List<Certificate> list) throws IOException {
            try {
                dVar.c(list.size()).writeByte(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    dVar.a(ByteString.of(list.get(i).getEncoded()).base64()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        public boolean a(b0 b0Var, d0 d0Var) {
            return this.f10306a.equals(b0Var.h().toString()) && this.f10308c.equals(b0Var.e()) && okhttp3.i0.g.e.a(d0Var, this.f10307b, b0Var);
        }

        public d0 a(d.f fVar) {
            String a2 = this.g.a(HttpHeaders.HEAD_KEY_CONTENT_TYPE);
            String a3 = this.g.a(HttpHeaders.HEAD_KEY_CONTENT_LENGTH);
            return new d0.a().a(new b0.a().b(this.f10306a).a(this.f10308c, (c0) null).a(this.f10307b).a()).a(this.f10309d).a(this.e).a(this.f).a(this.g).a(new d(fVar, a2, a3)).a(this.h).b(this.i).a(this.j).a();
        }
    }
}
