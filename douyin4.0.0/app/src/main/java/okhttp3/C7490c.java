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
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.C7580u;
import okhttp3.internal.C7516c;
import okhttp3.internal.p347a.C7507d;
import okhttp3.internal.p347a.CacheRequest;
import okhttp3.internal.p347a.CacheStrategy;
import okhttp3.internal.p347a.InternalCache;
import okhttp3.internal.p349c.HttpHeaders;
import okhttp3.internal.p349c.HttpMethod;
import okhttp3.internal.p349c.StatusLine;
import okhttp3.internal.p351e.FileSystem;
import okhttp3.internal.p352f.Platform;
import okio.AbstractC7607x;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.C7593c;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;

/* compiled from: Cache.java */
/* renamed from: okhttp3.c */
/* loaded from: classes2.dex */
public final class C7490c implements Closeable, Flushable {

    /* renamed from: e */
    private static final int f36447e = 201105;

    /* renamed from: f */
    private static final int f36448f = 0;

    /* renamed from: g */
    private static final int f36449g = 1;

    /* renamed from: h */
    private static final int f36450h = 2;

    /* renamed from: a */
    final InternalCache f36451a;

    /* renamed from: b */
    final C7507d f36452b;

    /* renamed from: c */
    int f36453c;

    /* renamed from: d */
    int f36454d;

    /* renamed from: i */
    private int f36455i;

    /* renamed from: j */
    private int f36456j;

    /* renamed from: k */
    private int f36457k;

    public C7490c(File file, long j) {
        this(file, j, FileSystem.f36887a);
    }

    C7490c(File file, long j, FileSystem aVar) {
        this.f36451a = new InternalCache() { // from class: okhttp3.c.1
            @Override // okhttp3.internal.p347a.InternalCache
            /* renamed from: a */
            public C7483ad mo1659a(C7478ab abVar) throws IOException {
                return C7490c.this.m1797a(abVar);
            }

            @Override // okhttp3.internal.p347a.InternalCache
            /* renamed from: a */
            public CacheRequest mo1658a(C7483ad adVar) throws IOException {
                return C7490c.this.m1796a(adVar);
            }

            @Override // okhttp3.internal.p347a.InternalCache
            /* renamed from: b */
            public void mo1655b(C7478ab abVar) throws IOException {
                C7490c.this.m1789b(abVar);
            }

            @Override // okhttp3.internal.p347a.InternalCache
            /* renamed from: a */
            public void mo1657a(C7483ad adVar, C7483ad adVar2) {
                C7490c.this.m1795a(adVar, adVar2);
            }

            @Override // okhttp3.internal.p347a.InternalCache
            /* renamed from: a */
            public void mo1660a() {
                C7490c.this.m1780k();
            }

            @Override // okhttp3.internal.p347a.InternalCache
            /* renamed from: a */
            public void mo1656a(CacheStrategy cVar) {
                C7490c.this.m1794a(cVar);
            }
        };
        this.f36452b = C7507d.m1696a(aVar, file, f36447e, 2, j);
    }

    /* renamed from: a */
    public static String m1792a(HttpUrl vVar) {
        return ByteString.encodeUtf8(vVar.toString()).md5().hex();
    }

    @Nullable
    /* renamed from: a */
    C7483ad m1797a(C7478ab abVar) {
        try {
            C7507d.C7514c a = this.f36452b.m1700a(m1792a(abVar.m1892a()));
            if (a == null) {
                return null;
            }
            try {
                C7497c cVar = new C7497c(a.m1665a(0));
                C7483ad a2 = cVar.m1772a(a);
                if (cVar.m1774a(abVar, a2)) {
                    return a2;
                }
                C7516c.m1641a(a2.m1846h());
                return null;
            } catch (IOException unused) {
                C7516c.m1641a(a);
                return null;
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    CacheRequest m1796a(C7483ad adVar) {
        C7507d.C7511a aVar;
        String b = adVar.m1857a().m1889b();
        if (HttpMethod.m1580a(adVar.m1857a().m1889b())) {
            try {
                m1789b(adVar.m1857a());
            } catch (IOException unused) {
            }
            return null;
        } else if (!b.equals("GET") || HttpHeaders.m1588b(adVar)) {
            return null;
        } else {
            C7497c cVar = new C7497c(adVar);
            try {
                aVar = this.f36452b.m1694b(m1792a(adVar.m1857a().m1892a()));
                if (aVar == null) {
                    return null;
                }
                try {
                    cVar.m1773a(aVar);
                    return new C7493a(aVar);
                } catch (IOException unused2) {
                    m1793a(aVar);
                    return null;
                }
            } catch (IOException unused3) {
                aVar = null;
            }
        }
    }

    /* renamed from: b */
    void m1789b(C7478ab abVar) throws IOException {
        this.f36452b.m1692c(m1792a(abVar.m1892a()));
    }

    /* renamed from: a */
    void m1795a(C7483ad adVar, C7483ad adVar2) {
        C7507d.C7511a aVar;
        C7497c cVar = new C7497c(adVar2);
        try {
            aVar = ((C7495b) adVar.m1846h()).f36471a.m1663b();
            if (aVar != null) {
                try {
                    cVar.m1773a(aVar);
                    aVar.m1674b();
                } catch (IOException unused) {
                    m1793a(aVar);
                }
            }
        } catch (IOException unused2) {
            aVar = null;
        }
    }

    /* renamed from: a */
    private void m1793a(@Nullable C7507d.C7511a aVar) {
        if (aVar != null) {
            try {
                aVar.m1672c();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public void m1798a() throws IOException {
        this.f36452b.m1702a();
    }

    /* renamed from: b */
    public void m1790b() throws IOException {
        this.f36452b.m1684i();
    }

    /* renamed from: c */
    public void m1788c() throws IOException {
        this.f36452b.m1683j();
    }

    /* renamed from: d */
    public Iterator<String> m1787d() throws IOException {
        return new Iterator<String>() { // from class: okhttp3.c.2

            /* renamed from: a */
            final Iterator<C7507d.C7514c> f36459a;
            @Nullable

            /* renamed from: b */
            String f36460b;

            /* renamed from: c */
            boolean f36461c;

            {
                this.f36459a = C7490c.this.f36452b.m1682k();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.f36460b != null) {
                    return true;
                }
                this.f36461c = false;
                while (this.f36459a.hasNext()) {
                    C7507d.C7514c next = this.f36459a.next();
                    try {
                        this.f36460b = Okio.m707a(next.m1665a(0)).mo632v();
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
                    String str = this.f36460b;
                    this.f36460b = null;
                    this.f36461c = true;
                    return str;
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.f36461c) {
                    this.f36459a.remove();
                    return;
                }
                throw new IllegalStateException("remove() before next()");
            }
        };
    }

    /* renamed from: e */
    public synchronized int m1786e() {
        return this.f36454d;
    }

    /* renamed from: f */
    public synchronized int m1785f() {
        return this.f36453c;
    }

    /* renamed from: g */
    public long m1784g() throws IOException {
        return this.f36452b.m1689e();
    }

    /* renamed from: h */
    public long m1783h() {
        return this.f36452b.m1691d();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f36452b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f36452b.close();
    }

    /* renamed from: i */
    public File m1782i() {
        return this.f36452b.m1693c();
    }

    /* renamed from: j */
    public boolean m1781j() {
        return this.f36452b.m1686g();
    }

    /* renamed from: a */
    synchronized void m1794a(CacheStrategy cVar) {
        this.f36457k++;
        if (cVar.f36652a != null) {
            this.f36455i++;
        } else if (cVar.f36653b != null) {
            this.f36456j++;
        }
    }

    /* renamed from: k */
    synchronized void m1780k() {
        this.f36456j++;
    }

    /* renamed from: l */
    public synchronized int m1779l() {
        return this.f36455i;
    }

    /* renamed from: m */
    public synchronized int m1778m() {
        return this.f36456j;
    }

    /* renamed from: n */
    public synchronized int m1777n() {
        return this.f36457k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cache.java */
    /* renamed from: okhttp3.c$a */
    /* loaded from: classes2.dex */
    public final class C7493a implements CacheRequest {

        /* renamed from: a */
        boolean f36463a;

        /* renamed from: c */
        private final C7507d.C7511a f36465c;

        /* renamed from: d */
        private Sink f36466d;

        /* renamed from: e */
        private Sink f36467e;

        C7493a(final C7507d.C7511a aVar) {
            this.f36465c = aVar;
            this.f36466d = aVar.m1673b(1);
            this.f36467e = new ForwardingSink(this.f36466d) { // from class: okhttp3.c.a.1
                @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    synchronized (C7490c.this) {
                        if (!C7493a.this.f36463a) {
                            C7493a.this.f36463a = true;
                            C7490c.this.f36453c++;
                            super.close();
                            aVar.m1674b();
                        }
                    }
                }
            };
        }

        @Override // okhttp3.internal.p347a.CacheRequest
        /* renamed from: a */
        public void mo1711a() {
            synchronized (C7490c.this) {
                if (!this.f36463a) {
                    this.f36463a = true;
                    C7490c.this.f36454d++;
                    C7516c.m1641a(this.f36466d);
                    try {
                        this.f36465c.m1672c();
                    } catch (IOException unused) {
                    }
                }
            }
        }

        @Override // okhttp3.internal.p347a.CacheRequest
        /* renamed from: b */
        public Sink mo1710b() {
            return this.f36467e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cache.java */
    /* renamed from: okhttp3.c$c */
    /* loaded from: classes2.dex */
    public static final class C7497c {

        /* renamed from: a */
        private static final String f36477a = Platform.m1446c().m1444d() + "-Sent-Millis";

        /* renamed from: b */
        private static final String f36478b = Platform.m1446c().m1444d() + "-Received-Millis";

        /* renamed from: c */
        private final String f36479c;

        /* renamed from: d */
        private final C7580u f36480d;

        /* renamed from: e */
        private final String f36481e;

        /* renamed from: f */
        private final Protocol f36482f;

        /* renamed from: g */
        private final int f36483g;

        /* renamed from: h */
        private final String f36484h;

        /* renamed from: i */
        private final C7580u f36485i;
        @Nullable

        /* renamed from: j */
        private final Handshake f36486j;

        /* renamed from: k */
        private final long f36487k;

        /* renamed from: l */
        private final long f36488l;

        C7497c(AbstractC7607x xVar) throws IOException {
            TlsVersion tlsVersion;
            try {
                BufferedSource a = Okio.m707a(xVar);
                this.f36479c = a.mo632v();
                this.f36481e = a.mo632v();
                C7580u.C7581a aVar = new C7580u.C7581a();
                int a2 = C7490c.m1791a(a);
                for (int i = 0; i < a2; i++) {
                    aVar.m1049a(a.mo632v());
                }
                this.f36480d = aVar.m1050a();
                StatusLine a3 = StatusLine.m1555a(a.mo632v());
                this.f36482f = a3.f36800d;
                this.f36483g = a3.f36801e;
                this.f36484h = a3.f36802f;
                C7580u.C7581a aVar2 = new C7580u.C7581a();
                int a4 = C7490c.m1791a(a);
                for (int i2 = 0; i2 < a4; i2++) {
                    aVar2.m1049a(a.mo632v());
                }
                String d = aVar2.m1040d(f36477a);
                String d2 = aVar2.m1040d(f36478b);
                aVar2.m1042c(f36477a);
                aVar2.m1042c(f36478b);
                long j = 0;
                this.f36487k = d != null ? Long.parseLong(d) : 0L;
                this.f36488l = d2 != null ? Long.parseLong(d2) : j;
                this.f36485i = aVar2.m1050a();
                if (m1775a()) {
                    String v = a.mo632v();
                    if (v.length() <= 0) {
                        CipherSuite a5 = CipherSuite.m1722a(a.mo632v());
                        List<Certificate> a6 = m1770a(a);
                        List<Certificate> a7 = m1770a(a);
                        if (!a.mo648g()) {
                            tlsVersion = TlsVersion.forJavaName(a.mo632v());
                        } else {
                            tlsVersion = TlsVersion.SSL_3_0;
                        }
                        this.f36486j = Handshake.m1071a(tlsVersion, a5, a6, a7);
                    } else {
                        throw new IOException("expected \"\" but was \"" + v + "\"");
                    }
                } else {
                    this.f36486j = null;
                }
            } finally {
                xVar.close();
            }
        }

        C7497c(C7483ad adVar) {
            this.f36479c = adVar.m1857a().m1892a().toString();
            this.f36480d = HttpHeaders.m1585c(adVar);
            this.f36481e = adVar.m1857a().m1889b();
            this.f36482f = adVar.m1853b();
            this.f36483g = adVar.m1851c();
            this.f36484h = adVar.m1849e();
            this.f36485i = adVar.m1847g();
            this.f36486j = adVar.m1848f();
            this.f36487k = adVar.m1838p();
            this.f36488l = adVar.m1837q();
        }

        /* renamed from: a */
        public void m1773a(C7507d.C7511a aVar) throws IOException {
            BufferedSink a = Okio.m708a(aVar.m1673b(0));
            a.mo690b(this.f36479c).mo677m(10);
            a.mo690b(this.f36481e).mo677m(10);
            a.mo674o(this.f36480d.m1065a()).mo677m(10);
            int a2 = this.f36480d.m1065a();
            for (int i = 0; i < a2; i++) {
                a.mo690b(this.f36480d.m1064a(i)).mo690b(": ").mo690b(this.f36480d.m1057b(i)).mo677m(10);
            }
            a.mo690b(new StatusLine(this.f36482f, this.f36483g, this.f36484h).toString()).mo677m(10);
            a.mo674o(this.f36485i.m1065a() + 2).mo677m(10);
            int a3 = this.f36485i.m1065a();
            for (int i2 = 0; i2 < a3; i2++) {
                a.mo690b(this.f36485i.m1064a(i2)).mo690b(": ").mo690b(this.f36485i.m1057b(i2)).mo677m(10);
            }
            a.mo690b(f36477a).mo690b(": ").mo674o(this.f36487k).mo677m(10);
            a.mo690b(f36478b).mo690b(": ").mo674o(this.f36488l).mo677m(10);
            if (m1775a()) {
                a.mo677m(10);
                a.mo690b(this.f36486j.m1070b().m1723a()).mo677m(10);
                m1771a(a, this.f36486j.m1069c());
                m1771a(a, this.f36486j.m1067e());
                a.mo690b(this.f36486j.m1073a().javaName()).mo677m(10);
            }
            a.close();
        }

        /* renamed from: a */
        private boolean m1775a() {
            return this.f36479c.startsWith("https://");
        }

        /* renamed from: a */
        private List<Certificate> m1770a(BufferedSource eVar) throws IOException {
            int a = C7490c.m1791a(eVar);
            if (a == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory instance = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(a);
                for (int i = 0; i < a; i++) {
                    String v = eVar.mo632v();
                    C7593c cVar = new C7593c();
                    cVar.mo682g(ByteString.decodeBase64(v));
                    arrayList.add(instance.generateCertificate(cVar.mo647h()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: a */
        private void m1771a(BufferedSink dVar, List<Certificate> list) throws IOException {
            try {
                dVar.mo674o(list.size()).mo677m(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    dVar.mo690b(ByteString.m824of(list.get(i).getEncoded()).base64()).mo677m(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: a */
        public boolean m1774a(C7478ab abVar, C7483ad adVar) {
            return this.f36479c.equals(abVar.m1892a().toString()) && this.f36481e.equals(abVar.m1889b()) && HttpHeaders.m1596a(adVar, this.f36480d, abVar);
        }

        /* renamed from: a */
        public C7483ad m1772a(C7507d.C7514c cVar) {
            String a = this.f36485i.m1063a(com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONTENT_TYPE);
            String a2 = this.f36485i.m1063a(com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONTENT_LENGTH);
            return new C7483ad.C7484a().m1829a(new C7478ab.C7479a().m1878a(this.f36479c).m1876a(this.f36481e, (RequestBody) null).m1872a(this.f36480d).m1864d()).m1830a(this.f36482f).m1835a(this.f36483g).m1833a(this.f36484h).m1825a(this.f36485i).m1827a(new C7495b(cVar, a, a2)).m1826a(this.f36486j).m1834a(this.f36487k).m1824b(this.f36488l).m1836a();
        }
    }

    /* renamed from: a */
    static int m1791a(BufferedSource eVar) throws IOException {
        try {
            long q = eVar.mo637q();
            String v = eVar.mo632v();
            if (q >= 0 && q <= 2147483647L && v.isEmpty()) {
                return (int) q;
            }
            throw new IOException("expected an int but was \"" + q + v + "\"");
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cache.java */
    /* renamed from: okhttp3.c$b */
    /* loaded from: classes2.dex */
    public static class C7495b extends ResponseBody {

        /* renamed from: a */
        final C7507d.C7514c f36471a;

        /* renamed from: b */
        private final BufferedSource f36472b;
        @Nullable

        /* renamed from: c */
        private final String f36473c;
        @Nullable

        /* renamed from: d */
        private final String f36474d;

        C7495b(final C7507d.C7514c cVar, String str, String str2) {
            this.f36471a = cVar;
            this.f36473c = str;
            this.f36474d = str2;
            this.f36472b = Okio.m707a(new ForwardingSource(cVar.m1665a(1)) { // from class: okhttp3.c.b.1
                @Override // okio.ForwardingSource, okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    cVar.close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: a */
        public MediaType mo1571a() {
            String str = this.f36473c;
            if (str != null) {
                return MediaType.m937b(str);
            }
            return null;
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: b */
        public long mo1570b() {
            try {
                if (this.f36474d != null) {
                    return Long.parseLong(this.f36474d);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: c */
        public BufferedSource mo1569c() {
            return this.f36472b;
        }
    }
}
