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
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.C6512u;
import okhttp3.internal.C6448c;
import okhttp3.internal.p320a.C6439d;
import okhttp3.internal.p320a.CacheRequest;
import okhttp3.internal.p320a.CacheStrategy;
import okhttp3.internal.p320a.InternalCache;
import okhttp3.internal.p322c.HttpHeaders;
import okhttp3.internal.p322c.HttpMethod;
import okhttp3.internal.p322c.StatusLine;
import okhttp3.internal.p324e.FileSystem;
import okhttp3.internal.p325f.Platform;
import okio.AbstractC6539x;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.C6525c;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;

/* compiled from: Cache.java */
/* renamed from: okhttp3.c */
/* loaded from: classes2.dex */
public final class C6422c implements Closeable, Flushable {

    /* renamed from: e */
    private static final int f32929e = 201105;

    /* renamed from: f */
    private static final int f32930f = 0;

    /* renamed from: g */
    private static final int f32931g = 1;

    /* renamed from: h */
    private static final int f32932h = 2;

    /* renamed from: a */
    final InternalCache f32933a;

    /* renamed from: b */
    final C6439d f32934b;

    /* renamed from: c */
    int f32935c;

    /* renamed from: d */
    int f32936d;

    /* renamed from: i */
    private int f32937i;

    /* renamed from: j */
    private int f32938j;

    /* renamed from: k */
    private int f32939k;

    public C6422c(File file, long j) {
        this(file, j, FileSystem.f33369a);
    }

    C6422c(File file, long j, FileSystem aVar) {
        this.f32933a = new InternalCache() { // from class: okhttp3.c.1
            @Override // okhttp3.internal.p320a.InternalCache
            /* renamed from: a */
            public C6415ad mo1659a(C6410ab abVar) throws IOException {
                return C6422c.this.m1797a(abVar);
            }

            @Override // okhttp3.internal.p320a.InternalCache
            /* renamed from: a */
            public CacheRequest mo1658a(C6415ad adVar) throws IOException {
                return C6422c.this.m1796a(adVar);
            }

            @Override // okhttp3.internal.p320a.InternalCache
            /* renamed from: b */
            public void mo1655b(C6410ab abVar) throws IOException {
                C6422c.this.m1789b(abVar);
            }

            @Override // okhttp3.internal.p320a.InternalCache
            /* renamed from: a */
            public void mo1657a(C6415ad adVar, C6415ad adVar2) {
                C6422c.this.m1795a(adVar, adVar2);
            }

            @Override // okhttp3.internal.p320a.InternalCache
            /* renamed from: a */
            public void mo1660a() {
                C6422c.this.m1780k();
            }

            @Override // okhttp3.internal.p320a.InternalCache
            /* renamed from: a */
            public void mo1656a(CacheStrategy cVar) {
                C6422c.this.m1794a(cVar);
            }
        };
        this.f32934b = C6439d.m1696a(aVar, file, f32929e, 2, j);
    }

    /* renamed from: a */
    public static String m1792a(HttpUrl vVar) {
        return ByteString.encodeUtf8(vVar.toString()).md5().hex();
    }

    @Nullable
    /* renamed from: a */
    C6415ad m1797a(C6410ab abVar) {
        try {
            C6439d.C6446c a = this.f32934b.m1700a(m1792a(abVar.m1892a()));
            if (a == null) {
                return null;
            }
            try {
                C6429c cVar = new C6429c(a.m1665a(0));
                C6415ad a2 = cVar.m1772a(a);
                if (cVar.m1774a(abVar, a2)) {
                    return a2;
                }
                C6448c.m1641a(a2.m1846h());
                return null;
            } catch (IOException unused) {
                C6448c.m1641a(a);
                return null;
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    CacheRequest m1796a(C6415ad adVar) {
        C6439d.C6443a aVar;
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
            C6429c cVar = new C6429c(adVar);
            try {
                aVar = this.f32934b.m1694b(m1792a(adVar.m1857a().m1892a()));
                if (aVar == null) {
                    return null;
                }
                try {
                    cVar.m1773a(aVar);
                    return new C6425a(aVar);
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
    void m1789b(C6410ab abVar) throws IOException {
        this.f32934b.m1692c(m1792a(abVar.m1892a()));
    }

    /* renamed from: a */
    void m1795a(C6415ad adVar, C6415ad adVar2) {
        C6439d.C6443a aVar;
        C6429c cVar = new C6429c(adVar2);
        try {
            aVar = ((C6427b) adVar.m1846h()).f32953a.m1663b();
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
    private void m1793a(@Nullable C6439d.C6443a aVar) {
        if (aVar != null) {
            try {
                aVar.m1672c();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public void m1798a() throws IOException {
        this.f32934b.m1702a();
    }

    /* renamed from: b */
    public void m1790b() throws IOException {
        this.f32934b.m1684i();
    }

    /* renamed from: c */
    public void m1788c() throws IOException {
        this.f32934b.m1683j();
    }

    /* renamed from: d */
    public Iterator<String> m1787d() throws IOException {
        return new Iterator<String>() { // from class: okhttp3.c.2

            /* renamed from: a */
            final Iterator<C6439d.C6446c> f32941a;
            @Nullable

            /* renamed from: b */
            String f32942b;

            /* renamed from: c */
            boolean f32943c;

            {
                this.f32941a = C6422c.this.f32934b.m1682k();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.f32942b != null) {
                    return true;
                }
                this.f32943c = false;
                while (this.f32941a.hasNext()) {
                    C6439d.C6446c next = this.f32941a.next();
                    try {
                        this.f32942b = Okio.m707a(next.m1665a(0)).mo632v();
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
                    String str = this.f32942b;
                    this.f32942b = null;
                    this.f32943c = true;
                    return str;
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.f32943c) {
                    this.f32941a.remove();
                    return;
                }
                throw new IllegalStateException("remove() before next()");
            }
        };
    }

    /* renamed from: e */
    public synchronized int m1786e() {
        return this.f32936d;
    }

    /* renamed from: f */
    public synchronized int m1785f() {
        return this.f32935c;
    }

    /* renamed from: g */
    public long m1784g() throws IOException {
        return this.f32934b.m1689e();
    }

    /* renamed from: h */
    public long m1783h() {
        return this.f32934b.m1691d();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f32934b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f32934b.close();
    }

    /* renamed from: i */
    public File m1782i() {
        return this.f32934b.m1693c();
    }

    /* renamed from: j */
    public boolean m1781j() {
        return this.f32934b.m1686g();
    }

    /* renamed from: a */
    synchronized void m1794a(CacheStrategy cVar) {
        this.f32939k++;
        if (cVar.f33134a != null) {
            this.f32937i++;
        } else if (cVar.f33135b != null) {
            this.f32938j++;
        }
    }

    /* renamed from: k */
    synchronized void m1780k() {
        this.f32938j++;
    }

    /* renamed from: l */
    public synchronized int m1779l() {
        return this.f32937i;
    }

    /* renamed from: m */
    public synchronized int m1778m() {
        return this.f32938j;
    }

    /* renamed from: n */
    public synchronized int m1777n() {
        return this.f32939k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cache.java */
    /* renamed from: okhttp3.c$a */
    /* loaded from: classes2.dex */
    public final class C6425a implements CacheRequest {

        /* renamed from: a */
        boolean f32945a;

        /* renamed from: c */
        private final C6439d.C6443a f32947c;

        /* renamed from: d */
        private Sink f32948d;

        /* renamed from: e */
        private Sink f32949e;

        C6425a(final C6439d.C6443a aVar) {
            this.f32947c = aVar;
            this.f32948d = aVar.m1673b(1);
            this.f32949e = new ForwardingSink(this.f32948d) { // from class: okhttp3.c.a.1
                @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    synchronized (C6422c.this) {
                        if (!C6425a.this.f32945a) {
                            C6425a.this.f32945a = true;
                            C6422c.this.f32935c++;
                            super.close();
                            aVar.m1674b();
                        }
                    }
                }
            };
        }

        @Override // okhttp3.internal.p320a.CacheRequest
        /* renamed from: a */
        public void mo1711a() {
            synchronized (C6422c.this) {
                if (!this.f32945a) {
                    this.f32945a = true;
                    C6422c.this.f32936d++;
                    C6448c.m1641a(this.f32948d);
                    try {
                        this.f32947c.m1672c();
                    } catch (IOException unused) {
                    }
                }
            }
        }

        @Override // okhttp3.internal.p320a.CacheRequest
        /* renamed from: b */
        public Sink mo1710b() {
            return this.f32949e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Cache.java */
    /* renamed from: okhttp3.c$c */
    /* loaded from: classes2.dex */
    public static final class C6429c {

        /* renamed from: a */
        private static final String f32959a = Platform.m1446c().m1444d() + "-Sent-Millis";

        /* renamed from: b */
        private static final String f32960b = Platform.m1446c().m1444d() + "-Received-Millis";

        /* renamed from: c */
        private final String f32961c;

        /* renamed from: d */
        private final C6512u f32962d;

        /* renamed from: e */
        private final String f32963e;

        /* renamed from: f */
        private final Protocol f32964f;

        /* renamed from: g */
        private final int f32965g;

        /* renamed from: h */
        private final String f32966h;

        /* renamed from: i */
        private final C6512u f32967i;
        @Nullable

        /* renamed from: j */
        private final Handshake f32968j;

        /* renamed from: k */
        private final long f32969k;

        /* renamed from: l */
        private final long f32970l;

        C6429c(AbstractC6539x xVar) throws IOException {
            TlsVersion tlsVersion;
            try {
                BufferedSource a = Okio.m707a(xVar);
                this.f32961c = a.mo632v();
                this.f32963e = a.mo632v();
                C6512u.C6513a aVar = new C6512u.C6513a();
                int a2 = C6422c.m1791a(a);
                for (int i = 0; i < a2; i++) {
                    aVar.m1049a(a.mo632v());
                }
                this.f32962d = aVar.m1050a();
                StatusLine a3 = StatusLine.m1555a(a.mo632v());
                this.f32964f = a3.f33282d;
                this.f32965g = a3.f33283e;
                this.f32966h = a3.f33284f;
                C6512u.C6513a aVar2 = new C6512u.C6513a();
                int a4 = C6422c.m1791a(a);
                for (int i2 = 0; i2 < a4; i2++) {
                    aVar2.m1049a(a.mo632v());
                }
                String d = aVar2.m1040d(f32959a);
                String d2 = aVar2.m1040d(f32960b);
                aVar2.m1042c(f32959a);
                aVar2.m1042c(f32960b);
                long j = 0;
                this.f32969k = d != null ? Long.parseLong(d) : 0L;
                this.f32970l = d2 != null ? Long.parseLong(d2) : j;
                this.f32967i = aVar2.m1050a();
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
                        this.f32968j = Handshake.m1071a(tlsVersion, a5, a6, a7);
                    } else {
                        throw new IOException("expected \"\" but was \"" + v + "\"");
                    }
                } else {
                    this.f32968j = null;
                }
            } finally {
                xVar.close();
            }
        }

        C6429c(C6415ad adVar) {
            this.f32961c = adVar.m1857a().m1892a().toString();
            this.f32962d = HttpHeaders.m1585c(adVar);
            this.f32963e = adVar.m1857a().m1889b();
            this.f32964f = adVar.m1853b();
            this.f32965g = adVar.m1851c();
            this.f32966h = adVar.m1849e();
            this.f32967i = adVar.m1847g();
            this.f32968j = adVar.m1848f();
            this.f32969k = adVar.m1838p();
            this.f32970l = adVar.m1837q();
        }

        /* renamed from: a */
        public void m1773a(C6439d.C6443a aVar) throws IOException {
            BufferedSink a = Okio.m708a(aVar.m1673b(0));
            a.mo690b(this.f32961c).mo677m(10);
            a.mo690b(this.f32963e).mo677m(10);
            a.mo674o(this.f32962d.m1065a()).mo677m(10);
            int a2 = this.f32962d.m1065a();
            for (int i = 0; i < a2; i++) {
                a.mo690b(this.f32962d.m1064a(i)).mo690b(": ").mo690b(this.f32962d.m1057b(i)).mo677m(10);
            }
            a.mo690b(new StatusLine(this.f32964f, this.f32965g, this.f32966h).toString()).mo677m(10);
            a.mo674o(this.f32967i.m1065a() + 2).mo677m(10);
            int a3 = this.f32967i.m1065a();
            for (int i2 = 0; i2 < a3; i2++) {
                a.mo690b(this.f32967i.m1064a(i2)).mo690b(": ").mo690b(this.f32967i.m1057b(i2)).mo677m(10);
            }
            a.mo690b(f32959a).mo690b(": ").mo674o(this.f32969k).mo677m(10);
            a.mo690b(f32960b).mo690b(": ").mo674o(this.f32970l).mo677m(10);
            if (m1775a()) {
                a.mo677m(10);
                a.mo690b(this.f32968j.m1070b().m1723a()).mo677m(10);
                m1771a(a, this.f32968j.m1069c());
                m1771a(a, this.f32968j.m1067e());
                a.mo690b(this.f32968j.m1073a().javaName()).mo677m(10);
            }
            a.close();
        }

        /* renamed from: a */
        private boolean m1775a() {
            return this.f32961c.startsWith("https://");
        }

        /* renamed from: a */
        private List<Certificate> m1770a(BufferedSource eVar) throws IOException {
            int a = C6422c.m1791a(eVar);
            if (a == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory instance = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(a);
                for (int i = 0; i < a; i++) {
                    String v = eVar.mo632v();
                    C6525c cVar = new C6525c();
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
        public boolean m1774a(C6410ab abVar, C6415ad adVar) {
            return this.f32961c.equals(abVar.m1892a().toString()) && this.f32963e.equals(abVar.m1889b()) && HttpHeaders.m1596a(adVar, this.f32962d, abVar);
        }

        /* renamed from: a */
        public C6415ad m1772a(C6439d.C6446c cVar) {
            String a = this.f32967i.m1063a(com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONTENT_TYPE);
            String a2 = this.f32967i.m1063a(com.lzy.okgo.model.HttpHeaders.HEAD_KEY_CONTENT_LENGTH);
            return new C6415ad.C6416a().m1829a(new C6410ab.C6411a().m1878a(this.f32961c).m1876a(this.f32963e, (RequestBody) null).m1872a(this.f32962d).m1864d()).m1830a(this.f32964f).m1835a(this.f32965g).m1833a(this.f32966h).m1825a(this.f32967i).m1827a(new C6427b(cVar, a, a2)).m1826a(this.f32968j).m1834a(this.f32969k).m1824b(this.f32970l).m1836a();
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
    public static class C6427b extends ResponseBody {

        /* renamed from: a */
        final C6439d.C6446c f32953a;

        /* renamed from: b */
        private final BufferedSource f32954b;
        @Nullable

        /* renamed from: c */
        private final String f32955c;
        @Nullable

        /* renamed from: d */
        private final String f32956d;

        C6427b(final C6439d.C6446c cVar, String str, String str2) {
            this.f32953a = cVar;
            this.f32955c = str;
            this.f32956d = str2;
            this.f32954b = Okio.m707a(new ForwardingSource(cVar.m1665a(1)) { // from class: okhttp3.c.b.1
                @Override // okio.ForwardingSource, okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    cVar.close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: a */
        public MediaType mo1571a() {
            String str = this.f32955c;
            if (str != null) {
                return MediaType.m937b(str);
            }
            return null;
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: b */
        public long mo1570b() {
            try {
                if (this.f32956d != null) {
                    return Long.parseLong(this.f32956d);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: c */
        public BufferedSource mo1569c() {
            return this.f32954b;
        }
    }
}
