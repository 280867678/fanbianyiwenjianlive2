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
import javax.annotation.Nullable;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20154u;
import okhttp3.internal.C20026c;
import okhttp3.internal.p527b.AbstractC20013b;
import okhttp3.internal.p527b.AbstractC20025f;
import okhttp3.internal.p527b.C20014c;
import okhttp3.internal.p527b.C20016d;
import okhttp3.internal.p529d.C20048e;
import okhttp3.internal.p529d.C20049f;
import okhttp3.internal.p529d.C20054k;
import okhttp3.internal.p531f.AbstractC20064a;
import okhttp3.internal.p532g.C20075f;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.AbstractC20180g;
import okio.AbstractC20181h;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import okio.ByteString;
import okio.C20173c;
import okio.C20188o;

/* renamed from: okhttp3.c */
/* loaded from: classes3.dex */
public final class C19989c implements Closeable, Flushable {

    /* renamed from: e */
    private static final int f61396e = 201105;

    /* renamed from: f */
    private static final int f61397f = 0;

    /* renamed from: g */
    private static final int f61398g = 1;

    /* renamed from: h */
    private static final int f61399h = 2;

    /* renamed from: a */
    final AbstractC20025f f61400a;

    /* renamed from: b */
    final C20016d f61401b;

    /* renamed from: c */
    int f61402c;

    /* renamed from: d */
    int f61403d;

    /* renamed from: i */
    private int f61404i;

    /* renamed from: j */
    private int f61405j;

    /* renamed from: k */
    private int f61406k;

    public C19989c(File file, long j) {
        this(file, j, AbstractC20064a.f61836a);
    }

    C19989c(File file, long j, AbstractC20064a aVar) {
        this.f61400a = new AbstractC20025f() { // from class: okhttp3.c.1
            @Override // okhttp3.internal.p527b.AbstractC20025f
            /* renamed from: a */
            public C19977ad mo8344a(C19971ab abVar) throws IOException {
                return C19989c.this.m8482a(abVar);
            }

            @Override // okhttp3.internal.p527b.AbstractC20025f
            /* renamed from: a */
            public AbstractC20013b mo8343a(C19977ad adVar) throws IOException {
                return C19989c.this.m8481a(adVar);
            }

            @Override // okhttp3.internal.p527b.AbstractC20025f
            /* renamed from: b */
            public void mo8340b(C19971ab abVar) throws IOException {
                C19989c.this.m8474b(abVar);
            }

            @Override // okhttp3.internal.p527b.AbstractC20025f
            /* renamed from: a */
            public void mo8342a(C19977ad adVar, C19977ad adVar2) {
                C19989c.this.m8480a(adVar, adVar2);
            }

            @Override // okhttp3.internal.p527b.AbstractC20025f
            /* renamed from: a */
            public void mo8345a() {
                C19989c.this.m8465k();
            }

            @Override // okhttp3.internal.p527b.AbstractC20025f
            /* renamed from: a */
            public void mo8341a(C20014c cVar) {
                C19989c.this.m8479a(cVar);
            }
        };
        this.f61401b = C20016d.m8381a(aVar, file, f61396e, 2, j);
    }

    /* renamed from: a */
    public static String m8477a(C20156v vVar) {
        return ByteString.encodeUtf8(vVar.toString()).md5().hex();
    }

    @Nullable
    /* renamed from: a */
    C19977ad m8482a(C19971ab abVar) {
        try {
            C20016d.C20023c a = this.f61401b.m8385a(m8477a(abVar.m8572a()));
            if (a == null) {
                return null;
            }
            try {
                C19996c cVar = new C19996c(a.m8350a(0));
                C19977ad a2 = cVar.m8457a(a);
                if (cVar.m8459a(abVar, a2)) {
                    return a2;
                }
                C20026c.m8336a(a2.m8531h());
                return null;
            } catch (IOException unused) {
                C20026c.m8336a(a);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @Nullable
    /* renamed from: a */
    AbstractC20013b m8481a(C19977ad adVar) {
        C20016d.C20020a aVar;
        String b = adVar.m8542a().m8569b();
        if (C20049f.m8213a(adVar.m8542a().m8569b())) {
            try {
                m8474b(adVar.m8542a());
            } catch (IOException unused) {
            }
            return null;
        } else if (!b.equals("GET") || C20048e.m8221b(adVar)) {
            return null;
        } else {
            C19996c cVar = new C19996c(adVar);
            try {
                aVar = this.f61401b.m8379b(m8477a(adVar.m8542a().m8572a()));
                if (aVar == null) {
                    return null;
                }
                try {
                    cVar.m8458a(aVar);
                    return new C19992a(aVar);
                } catch (IOException unused2) {
                    m8478a(aVar);
                    return null;
                }
            } catch (IOException unused3) {
                aVar = null;
            }
        }
    }

    /* renamed from: b */
    void m8474b(C19971ab abVar) throws IOException {
        this.f61401b.m8377c(m8477a(abVar.m8572a()));
    }

    /* renamed from: a */
    void m8480a(C19977ad adVar, C19977ad adVar2) {
        C20016d.C20020a aVar;
        C19996c cVar = new C19996c(adVar2);
        try {
            aVar = ((C19994b) adVar.m8531h()).f61420a.m8348b();
            if (aVar != null) {
                try {
                    cVar.m8458a(aVar);
                    aVar.m8359b();
                } catch (IOException unused) {
                    m8478a(aVar);
                }
            }
        } catch (IOException unused2) {
            aVar = null;
        }
    }

    /* renamed from: a */
    private void m8478a(@Nullable C20016d.C20020a aVar) {
        if (aVar != null) {
            try {
                aVar.m8357c();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public void m8483a() throws IOException {
        this.f61401b.m8387a();
    }

    /* renamed from: b */
    public void m8475b() throws IOException {
        this.f61401b.m8369i();
    }

    /* renamed from: c */
    public void m8473c() throws IOException {
        this.f61401b.m8368j();
    }

    /* renamed from: d */
    public Iterator<String> m8472d() throws IOException {
        return new Iterator<String>() { // from class: okhttp3.c.2

            /* renamed from: a */
            final Iterator<C20016d.C20023c> f61408a;
            @Nullable

            /* renamed from: b */
            String f61409b;

            /* renamed from: c */
            boolean f61410c;

            {
                this.f61408a = C19989c.this.f61401b.m8367k();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.f61409b != null) {
                    return true;
                }
                this.f61410c = false;
                while (this.f61408a.hasNext()) {
                    C20016d.C20023c next = this.f61408a.next();
                    try {
                        this.f61409b = C20188o.m7401a(next.m8350a(0)).mo7326u();
                        return true;
                    } catch (IOException unused) {
                    } finally {
                        next.close();
                    }
                }
                return false;
            }

            /* renamed from: a */
            public String next() {
                if (hasNext()) {
                    String str = this.f61409b;
                    this.f61409b = null;
                    this.f61410c = true;
                    return str;
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.f61410c) {
                    this.f61408a.remove();
                    return;
                }
                throw new IllegalStateException("remove() before next()");
            }
        };
    }

    /* renamed from: e */
    public synchronized int m8471e() {
        return this.f61403d;
    }

    /* renamed from: f */
    public synchronized int m8470f() {
        return this.f61402c;
    }

    /* renamed from: g */
    public long m8469g() throws IOException {
        return this.f61401b.m8374e();
    }

    /* renamed from: h */
    public long m8468h() {
        return this.f61401b.m8376d();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f61401b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f61401b.close();
    }

    /* renamed from: i */
    public File m8467i() {
        return this.f61401b.m8378c();
    }

    /* renamed from: j */
    public boolean m8466j() {
        return this.f61401b.m8371g();
    }

    /* renamed from: a */
    synchronized void m8479a(C20014c cVar) {
        this.f61406k++;
        if (cVar.f61602a != null) {
            this.f61404i++;
        } else if (cVar.f61603b != null) {
            this.f61405j++;
        }
    }

    /* renamed from: k */
    synchronized void m8465k() {
        this.f61405j++;
    }

    /* renamed from: l */
    public synchronized int m8464l() {
        return this.f61404i;
    }

    /* renamed from: m */
    public synchronized int m8463m() {
        return this.f61405j;
    }

    /* renamed from: n */
    public synchronized int m8462n() {
        return this.f61406k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.c$a */
    /* loaded from: classes3.dex */
    public final class C19992a implements AbstractC20013b {

        /* renamed from: a */
        boolean f61412a;

        /* renamed from: c */
        private final C20016d.C20020a f61414c;

        /* renamed from: d */
        private AbstractC20203v f61415d;

        /* renamed from: e */
        private AbstractC20203v f61416e;

        C19992a(final C20016d.C20020a aVar) {
            this.f61414c = aVar;
            this.f61415d = aVar.m8358b(1);
            this.f61416e = new AbstractC20180g(this.f61415d) { // from class: okhttp3.c.a.1
                @Override // okio.AbstractC20180g, okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    synchronized (C19989c.this) {
                        if (!C19992a.this.f61412a) {
                            C19992a.this.f61412a = true;
                            C19989c.this.f61402c++;
                            super.close();
                            aVar.m8359b();
                        }
                    }
                }
            };
        }

        @Override // okhttp3.internal.p527b.AbstractC20013b
        /* renamed from: a */
        public void mo8396a() {
            synchronized (C19989c.this) {
                if (!this.f61412a) {
                    this.f61412a = true;
                    C19989c.this.f61403d++;
                    C20026c.m8336a(this.f61415d);
                    try {
                        this.f61414c.m8357c();
                    } catch (IOException unused) {
                    }
                }
            }
        }

        @Override // okhttp3.internal.p527b.AbstractC20013b
        /* renamed from: b */
        public AbstractC20203v mo8395b() {
            return this.f61416e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.c$c */
    /* loaded from: classes3.dex */
    public static final class C19996c {

        /* renamed from: a */
        private static final String f61426a = C20075f.m8134c().m8132d() + "-Sent-Millis";

        /* renamed from: b */
        private static final String f61427b = C20075f.m8134c().m8132d() + "-Received-Millis";

        /* renamed from: c */
        private final String f61428c;

        /* renamed from: d */
        private final C20154u f61429d;

        /* renamed from: e */
        private final String f61430e;

        /* renamed from: f */
        private final Protocol f61431f;

        /* renamed from: g */
        private final int f61432g;

        /* renamed from: h */
        private final String f61433h;

        /* renamed from: i */
        private final C20154u f61434i;
        @Nullable

        /* renamed from: j */
        private final C20153t f61435j;

        /* renamed from: k */
        private final long f61436k;

        /* renamed from: l */
        private final long f61437l;

        C19996c(AbstractC20204w wVar) throws IOException {
            TlsVersion tlsVersion;
            try {
                AbstractC20178e a = C20188o.m7401a(wVar);
                this.f61428c = a.mo7326u();
                this.f61430e = a.mo7326u();
                C20154u.C20155a aVar = new C20154u.C20155a();
                int a2 = C19989c.m8476a(a);
                for (int i = 0; i < a2; i++) {
                    aVar.m7734a(a.mo7326u());
                }
                this.f61429d = aVar.m7735a();
                C20054k a3 = C20054k.m8191a(a.mo7326u());
                this.f61431f = a3.f61799d;
                this.f61432g = a3.f61800e;
                this.f61433h = a3.f61801f;
                C20154u.C20155a aVar2 = new C20154u.C20155a();
                int a4 = C19989c.m8476a(a);
                for (int i2 = 0; i2 < a4; i2++) {
                    aVar2.m7734a(a.mo7326u());
                }
                String d = aVar2.m7725d(f61426a);
                String d2 = aVar2.m7725d(f61427b);
                aVar2.m7727c(f61426a);
                aVar2.m7727c(f61427b);
                long j = 0;
                this.f61436k = d != null ? Long.parseLong(d) : 0L;
                this.f61437l = d2 != null ? Long.parseLong(d2) : j;
                this.f61434i = aVar2.m7735a();
                if (m8460a()) {
                    String u = a.mo7326u();
                    if (u.length() <= 0) {
                        C20006i a5 = C20006i.m8407a(a.mo7326u());
                        List<Certificate> a6 = m8455a(a);
                        List<Certificate> a7 = m8455a(a);
                        if (!a.mo7343f()) {
                            tlsVersion = TlsVersion.forJavaName(a.mo7326u());
                        } else {
                            tlsVersion = TlsVersion.SSL_3_0;
                        }
                        this.f61435j = C20153t.m7756a(tlsVersion, a5, a6, a7);
                    } else {
                        throw new IOException("expected \"\" but was \"" + u + "\"");
                    }
                } else {
                    this.f61435j = null;
                }
            } finally {
                wVar.close();
            }
        }

        C19996c(C19977ad adVar) {
            this.f61428c = adVar.m8542a().m8572a().toString();
            this.f61429d = C20048e.m8218c(adVar);
            this.f61430e = adVar.m8542a().m8569b();
            this.f61431f = adVar.m8538b();
            this.f61432g = adVar.m8536c();
            this.f61433h = adVar.m8534e();
            this.f61434i = adVar.m8532g();
            this.f61435j = adVar.m8533f();
            this.f61436k = adVar.m8523p();
            this.f61437l = adVar.m8522q();
        }

        /* renamed from: a */
        public void m8458a(C20016d.C20020a aVar) throws IOException {
            AbstractC20177d a = C20188o.m7402a(aVar.m8358b(0));
            a.mo7384b(this.f61428c).mo7371m(10);
            a.mo7384b(this.f61430e).mo7371m(10);
            a.mo7368o(this.f61429d.m7750a()).mo7371m(10);
            int a2 = this.f61429d.m7750a();
            for (int i = 0; i < a2; i++) {
                a.mo7384b(this.f61429d.m7749a(i)).mo7384b(": ").mo7384b(this.f61429d.m7742b(i)).mo7371m(10);
            }
            a.mo7384b(new C20054k(this.f61431f, this.f61432g, this.f61433h).toString()).mo7371m(10);
            a.mo7368o(this.f61434i.m7750a() + 2).mo7371m(10);
            int a3 = this.f61434i.m7750a();
            for (int i2 = 0; i2 < a3; i2++) {
                a.mo7384b(this.f61434i.m7749a(i2)).mo7384b(": ").mo7384b(this.f61434i.m7742b(i2)).mo7371m(10);
            }
            a.mo7384b(f61426a).mo7384b(": ").mo7368o(this.f61436k).mo7371m(10);
            a.mo7384b(f61427b).mo7384b(": ").mo7368o(this.f61437l).mo7371m(10);
            if (m8460a()) {
                a.mo7371m(10);
                a.mo7384b(this.f61435j.m7755b().m8408a()).mo7371m(10);
                m8456a(a, this.f61435j.m7754c());
                m8456a(a, this.f61435j.m7752e());
                a.mo7384b(this.f61435j.m7758a().javaName()).mo7371m(10);
            }
            a.close();
        }

        /* renamed from: a */
        private boolean m8460a() {
            return this.f61428c.startsWith("https://");
        }

        /* renamed from: a */
        private List<Certificate> m8455a(AbstractC20178e eVar) throws IOException {
            int a = C19989c.m8476a(eVar);
            if (a == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(a);
                for (int i = 0; i < a; i++) {
                    String u = eVar.mo7326u();
                    C20173c cVar = new C20173c();
                    cVar.mo7376g(ByteString.decodeBase64(u));
                    arrayList.add(certificateFactory.generateCertificate(cVar.mo7341g()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: a */
        private void m8456a(AbstractC20177d dVar, List<Certificate> list) throws IOException {
            try {
                dVar.mo7368o(list.size()).mo7371m(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    dVar.mo7384b(ByteString.m7513of(list.get(i).getEncoded()).base64()).mo7371m(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: a */
        public boolean m8459a(C19971ab abVar, C19977ad adVar) {
            return this.f61428c.equals(abVar.m8572a().toString()) && this.f61430e.equals(abVar.m8569b()) && C20048e.m8229a(adVar, this.f61429d, abVar);
        }

        /* renamed from: a */
        public C19977ad m8457a(C20016d.C20023c cVar) {
            String a = this.f61434i.m7748a("Content-Type");
            String a2 = this.f61434i.m7748a("Content-Length");
            return new C19977ad.C19978a().m8514a(new C19971ab.C19972a().m8558a(this.f61428c).m8556a(this.f61430e, (AbstractC19973ac) null).m8552a(this.f61429d).m8544d()).m8515a(this.f61431f).m8520a(this.f61432g).m8518a(this.f61433h).m8510a(this.f61434i).m8512a(new C19994b(cVar, a, a2)).m8511a(this.f61435j).m8519a(this.f61436k).m8509b(this.f61437l).m8521a();
        }
    }

    /* renamed from: a */
    static int m8476a(AbstractC20178e eVar) throws IOException {
        try {
            long p = eVar.mo7331p();
            String u = eVar.mo7326u();
            if (p >= 0 && p <= 2147483647L && u.isEmpty()) {
                return (int) p;
            }
            throw new IOException("expected an int but was \"" + p + u + "\"");
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.c$b */
    /* loaded from: classes3.dex */
    public static class C19994b extends AbstractC19979ae {

        /* renamed from: a */
        final C20016d.C20023c f61420a;

        /* renamed from: b */
        private final AbstractC20178e f61421b;
        @Nullable

        /* renamed from: c */
        private final String f61422c;
        @Nullable

        /* renamed from: d */
        private final String f61423d;

        C19994b(final C20016d.C20023c cVar, String str, String str2) {
            this.f61420a = cVar;
            this.f61422c = str;
            this.f61423d = str2;
            this.f61421b = C20188o.m7401a(new AbstractC20181h(cVar.m8350a(1)) { // from class: okhttp3.c.b.1
                @Override // okio.AbstractC20181h, okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    cVar.close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.AbstractC19979ae
        /* renamed from: a */
        public C20160x mo344a() {
            String str = this.f61422c;
            if (str != null) {
                return C20160x.m7622b(str);
            }
            return null;
        }

        @Override // okhttp3.AbstractC19979ae
        /* renamed from: b */
        public long mo343b() {
            try {
                if (this.f61423d != null) {
                    return Long.parseLong(this.f61423d);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // okhttp3.AbstractC19979ae
        /* renamed from: c */
        public AbstractC20178e mo342c() {
            return this.f61421b;
        }
    }
}
