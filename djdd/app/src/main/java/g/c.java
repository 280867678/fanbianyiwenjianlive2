package g;

import f.d.h.a;
import g.c0;
import g.e0;
import g.k0.f.d;
import g.k0.f.f;
import g.k0.i.k;
import g.u;
import h.h;
import h.i;
import h.p;
import h.x;
import h.y;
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

/* compiled from: Cache.java */
/* loaded from: classes.dex */
public final class c implements Closeable, Flushable {

    /* renamed from: h  reason: collision with root package name */
    private static final int f11741h = 201105;

    /* renamed from: i  reason: collision with root package name */
    private static final int f11742i = 0;

    /* renamed from: j  reason: collision with root package name */
    private static final int f11743j = 1;

    /* renamed from: k  reason: collision with root package name */
    private static final int f11744k = 2;

    /* renamed from: a  reason: collision with root package name */
    final f f11745a;

    /* renamed from: b  reason: collision with root package name */
    final g.k0.f.d f11746b;

    /* renamed from: c  reason: collision with root package name */
    int f11747c;

    /* renamed from: d  reason: collision with root package name */
    int f11748d;

    /* renamed from: e  reason: collision with root package name */
    private int f11749e;

    /* renamed from: f  reason: collision with root package name */
    private int f11750f;

    /* renamed from: g  reason: collision with root package name */
    private int f11751g;

    /* compiled from: Cache.java */
    /* loaded from: classes.dex */
    class a implements f {
        a() {
        }

        @Override // g.k0.f.f
        public g.k0.f.b a(e0 e0Var) throws IOException {
            return c.this.a(e0Var);
        }

        @Override // g.k0.f.f
        public e0 b(c0 c0Var) throws IOException {
            return c.this.a(c0Var);
        }

        @Override // g.k0.f.f
        public void a(c0 c0Var) throws IOException {
            c.this.b(c0Var);
        }

        @Override // g.k0.f.f
        public void a(e0 e0Var, e0 e0Var2) {
            c.this.a(e0Var, e0Var2);
        }

        @Override // g.k0.f.f
        public void a() {
            c.this.H();
        }

        @Override // g.k0.f.f
        public void a(g.k0.f.c cVar) {
            c.this.a(cVar);
        }
    }

    /* compiled from: Cache.java */
    /* loaded from: classes.dex */
    class b implements Iterator<String> {

        /* renamed from: a  reason: collision with root package name */
        final Iterator<d.f> f11753a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        String f11754b;

        /* renamed from: c  reason: collision with root package name */
        boolean f11755c;

        b() throws IOException {
            this.f11753a = c.this.f11746b.G();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f11754b != null) {
                return true;
            }
            this.f11755c = false;
            while (this.f11753a.hasNext()) {
                d.f next = this.f11753a.next();
                try {
                    this.f11754b = p.a(next.e(0)).k();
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
            if (this.f11755c) {
                this.f11753a.remove();
                return;
            }
            throw new IllegalStateException("remove() before next()");
        }

        @Override // java.util.Iterator
        public String next() {
            if (hasNext()) {
                String str = this.f11754b;
                this.f11754b = null;
                this.f11755c = true;
                return str;
            }
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cache.java */
    /* renamed from: g.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0331c implements g.k0.f.b {

        /* renamed from: a  reason: collision with root package name */
        private final d.C0333d f11757a;

        /* renamed from: b  reason: collision with root package name */
        private x f11758b;

        /* renamed from: c  reason: collision with root package name */
        private x f11759c;

        /* renamed from: d  reason: collision with root package name */
        boolean f11760d;

        /* compiled from: Cache.java */
        /* renamed from: g.c$c$a */
        /* loaded from: classes.dex */
        class a extends h {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ c f11762b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ d.C0333d f11763c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(x xVar, c cVar, d.C0333d dVar) {
                super(xVar);
                this.f11762b = cVar;
                this.f11763c = dVar;
            }

            @Override // h.h, h.x, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                synchronized (c.this) {
                    if (!C0331c.this.f11760d) {
                        C0331c.this.f11760d = true;
                        c.this.f11747c++;
                        super.close();
                        this.f11763c.c();
                    }
                }
            }
        }

        C0331c(d.C0333d dVar) {
            this.f11757a = dVar;
            this.f11758b = dVar.a(1);
            this.f11759c = new a(this.f11758b, c.this, dVar);
        }

        @Override // g.k0.f.b
        public void a() {
            synchronized (c.this) {
                if (!this.f11760d) {
                    this.f11760d = true;
                    c.this.f11748d++;
                    g.k0.c.a(this.f11758b);
                    try {
                        this.f11757a.a();
                    } catch (IOException unused) {
                    }
                }
            }
        }

        @Override // g.k0.f.b
        public x b() {
            return this.f11759c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cache.java */
    /* loaded from: classes.dex */
    public static class d extends f0 {

        /* renamed from: b  reason: collision with root package name */
        final d.f f11765b;

        /* renamed from: c  reason: collision with root package name */
        private final h.e f11766c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final String f11767d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final String f11768e;

        /* compiled from: Cache.java */
        /* loaded from: classes.dex */
        class a extends i {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ d.f f11769b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(y yVar, d.f fVar) {
                super(yVar);
                this.f11769b = fVar;
            }

            @Override // h.i, h.y, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.f11769b.close();
                super.close();
            }
        }

        d(d.f fVar, String str, String str2) {
            this.f11765b = fVar;
            this.f11767d = str;
            this.f11768e = str2;
            this.f11766c = p.a(new a(fVar.e(1), fVar));
        }

        @Override // g.f0
        public long C() {
            try {
                if (this.f11768e != null) {
                    return Long.parseLong(this.f11768e);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // g.f0
        public x D() {
            String str = this.f11767d;
            if (str != null) {
                return x.b(str);
            }
            return null;
        }

        @Override // g.f0
        public h.e E() {
            return this.f11766c;
        }
    }

    public c(File file, long j2) {
        this(file, j2, g.k0.l.a.SYSTEM);
    }

    public static String a(v vVar) {
        return h.f.d(vVar.toString()).f().d();
    }

    public void A() throws IOException {
        this.f11746b.z();
    }

    public synchronized int B() {
        return this.f11750f;
    }

    public void C() throws IOException {
        this.f11746b.C();
    }

    public long D() {
        return this.f11746b.B();
    }

    public synchronized int E() {
        return this.f11749e;
    }

    public synchronized int F() {
        return this.f11751g;
    }

    public long G() throws IOException {
        return this.f11746b.F();
    }

    synchronized void H() {
        this.f11750f++;
    }

    public Iterator<String> I() throws IOException {
        return new b();
    }

    public synchronized int J() {
        return this.f11748d;
    }

    public synchronized int K() {
        return this.f11747c;
    }

    void b(c0 c0Var) throws IOException {
        this.f11746b.g(a(c0Var.h()));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11746b.close();
    }

    public void delete() throws IOException {
        this.f11746b.delete();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f11746b.flush();
    }

    public boolean isClosed() {
        return this.f11746b.isClosed();
    }

    public File z() {
        return this.f11746b.A();
    }

    c(File file, long j2, g.k0.l.a aVar) {
        this.f11745a = new a();
        this.f11746b = g.k0.f.d.a(aVar, file, f11741h, 2, j2);
    }

    @Nullable
    e0 a(c0 c0Var) {
        try {
            d.f f2 = this.f11746b.f(a(c0Var.h()));
            if (f2 == null) {
                return null;
            }
            try {
                e eVar = new e(f2.e(0));
                e0 a2 = eVar.a(f2);
                if (eVar.a(c0Var, a2)) {
                    return a2;
                }
                g.k0.c.a(a2.z());
                return null;
            } catch (IOException unused) {
                g.k0.c.a(f2);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Nullable
    g.k0.f.b a(e0 e0Var) {
        d.C0333d dVar;
        String e2 = e0Var.O().e();
        if (g.k0.i.f.a(e0Var.O().e())) {
            try {
                b(e0Var.O());
            } catch (IOException unused) {
            }
            return null;
        } else if (!e2.equals("GET") || g.k0.i.e.c(e0Var)) {
            return null;
        } else {
            e eVar = new e(e0Var);
            try {
                dVar = this.f11746b.e(a(e0Var.O().h()));
                if (dVar == null) {
                    return null;
                }
                try {
                    eVar.a(dVar);
                    return new C0331c(dVar);
                } catch (IOException unused2) {
                    a(dVar);
                    return null;
                }
            } catch (IOException unused3) {
                dVar = null;
            }
        }
    }

    void a(e0 e0Var, e0 e0Var2) {
        d.C0333d dVar;
        e eVar = new e(e0Var2);
        try {
            dVar = ((d) e0Var.z()).f11765b.z();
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

    private void a(@Nullable d.C0333d dVar) {
        if (dVar != null) {
            try {
                dVar.a();
            } catch (IOException unused) {
            }
        }
    }

    synchronized void a(g.k0.f.c cVar) {
        this.f11751g++;
        if (cVar.f11897a != null) {
            this.f11749e++;
        } else if (cVar.f11898b != null) {
            this.f11750f++;
        }
    }

    static int a(h.e eVar) throws IOException {
        try {
            long h2 = eVar.h();
            String k2 = eVar.k();
            if (h2 >= 0 && h2 <= 2147483647L && k2.isEmpty()) {
                return (int) h2;
            }
            throw new IOException("expected an int but was \"" + h2 + k2 + "\"");
        } catch (NumberFormatException e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cache.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: k  reason: collision with root package name */
        private static final String f11771k = g.k0.m.f.d().a() + "-Sent-Millis";
        private static final String l = g.k0.m.f.d().a() + "-Received-Millis";

        /* renamed from: a  reason: collision with root package name */
        private final String f11772a;

        /* renamed from: b  reason: collision with root package name */
        private final u f11773b;

        /* renamed from: c  reason: collision with root package name */
        private final String f11774c;

        /* renamed from: d  reason: collision with root package name */
        private final a0 f11775d;

        /* renamed from: e  reason: collision with root package name */
        private final int f11776e;

        /* renamed from: f  reason: collision with root package name */
        private final String f11777f;

        /* renamed from: g  reason: collision with root package name */
        private final u f11778g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private final t f11779h;

        /* renamed from: i  reason: collision with root package name */
        private final long f11780i;

        /* renamed from: j  reason: collision with root package name */
        private final long f11781j;

        e(y yVar) throws IOException {
            h0 h0Var;
            try {
                h.e a2 = p.a(yVar);
                this.f11772a = a2.k();
                this.f11774c = a2.k();
                u.a aVar = new u.a();
                int a3 = c.a(a2);
                for (int i2 = 0; i2 < a3; i2++) {
                    aVar.b(a2.k());
                }
                this.f11773b = aVar.a();
                k a4 = k.a(a2.k());
                this.f11775d = a4.f12034a;
                this.f11776e = a4.f12035b;
                this.f11777f = a4.f12036c;
                u.a aVar2 = new u.a();
                int a5 = c.a(a2);
                for (int i3 = 0; i3 < a5; i3++) {
                    aVar2.b(a2.k());
                }
                String c2 = aVar2.c(f11771k);
                String c3 = aVar2.c(l);
                aVar2.d(f11771k);
                aVar2.d(l);
                long j2 = 0;
                this.f11780i = c2 != null ? Long.parseLong(c2) : 0L;
                this.f11781j = c3 != null ? Long.parseLong(c3) : j2;
                this.f11778g = aVar2.a();
                if (a()) {
                    String k2 = a2.k();
                    if (k2.length() <= 0) {
                        i a6 = i.a(a2.k());
                        List<Certificate> a7 = a(a2);
                        List<Certificate> a8 = a(a2);
                        if (!a2.f()) {
                            h0Var = h0.a(a2.k());
                        } else {
                            h0Var = h0.SSL_3_0;
                        }
                        this.f11779h = t.a(h0Var, a6, a7, a8);
                    } else {
                        throw new IOException("expected \"\" but was \"" + k2 + "\"");
                    }
                } else {
                    this.f11779h = null;
                }
            } finally {
                yVar.close();
            }
        }

        public void a(d.C0333d dVar) throws IOException {
            h.d a2 = p.a(dVar.a(0));
            a2.a(this.f11772a).writeByte(10);
            a2.a(this.f11774c).writeByte(10);
            a2.c(this.f11773b.d()).writeByte(10);
            int d2 = this.f11773b.d();
            for (int i2 = 0; i2 < d2; i2++) {
                a2.a(this.f11773b.a(i2)).a(": ").a(this.f11773b.b(i2)).writeByte(10);
            }
            a2.a(new k(this.f11775d, this.f11776e, this.f11777f).toString()).writeByte(10);
            a2.c(this.f11778g.d() + 2).writeByte(10);
            int d3 = this.f11778g.d();
            for (int i3 = 0; i3 < d3; i3++) {
                a2.a(this.f11778g.a(i3)).a(": ").a(this.f11778g.b(i3)).writeByte(10);
            }
            a2.a(f11771k).a(": ").c(this.f11780i).writeByte(10);
            a2.a(l).a(": ").c(this.f11781j).writeByte(10);
            if (a()) {
                a2.writeByte(10);
                a2.a(this.f11779h.a().a()).writeByte(10);
                a(a2, this.f11779h.d());
                a(a2, this.f11779h.b());
                a2.a(this.f11779h.f().a()).writeByte(10);
            }
            a2.close();
        }

        private boolean a() {
            return this.f11772a.startsWith("https://");
        }

        e(e0 e0Var) {
            this.f11772a = e0Var.O().h().toString();
            this.f11773b = g.k0.i.e.e(e0Var);
            this.f11774c = e0Var.O().e();
            this.f11775d = e0Var.M();
            this.f11776e = e0Var.D();
            this.f11777f = e0Var.I();
            this.f11778g = e0Var.F();
            this.f11779h = e0Var.E();
            this.f11780i = e0Var.P();
            this.f11781j = e0Var.N();
        }

        private List<Certificate> a(h.e eVar) throws IOException {
            int a2 = c.a(eVar);
            if (a2 == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory instance = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(a2);
                for (int i2 = 0; i2 < a2; i2++) {
                    String k2 = eVar.k();
                    h.c cVar = new h.c();
                    cVar.a(h.f.a(k2));
                    arrayList.add(instance.generateCertificate(cVar.q()));
                }
                return arrayList;
            } catch (CertificateException e2) {
                throw new IOException(e2.getMessage());
            }
        }

        private void a(h.d dVar, List<Certificate> list) throws IOException {
            try {
                dVar.c(list.size()).writeByte(10);
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    dVar.a(h.f.e(list.get(i2).getEncoded()).b()).writeByte(10);
                }
            } catch (CertificateEncodingException e2) {
                throw new IOException(e2.getMessage());
            }
        }

        public boolean a(c0 c0Var, e0 e0Var) {
            return this.f11772a.equals(c0Var.h().toString()) && this.f11774c.equals(c0Var.e()) && g.k0.i.e.a(e0Var, this.f11773b, c0Var);
        }

        public e0 a(d.f fVar) {
            String a2 = this.f11778g.a("Content-Type");
            String a3 = this.f11778g.a(a.b.CONTENT_LENGTH);
            return new e0.a().a(new c0.a().b(this.f11772a).a(this.f11774c, (d0) null).a(this.f11773b).a()).a(this.f11775d).a(this.f11776e).a(this.f11777f).a(this.f11778g).a(new d(fVar, a2, a3)).a(this.f11779h).b(this.f11780i).a(this.f11781j).a();
        }
    }
}
