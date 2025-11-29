package tencent.p332jt;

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
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import tencent.p332jt.C2805v;
import tencent.p363kt.C3002e;
import tencent.p363kt.ThreadFactoryC3001b;
import tencent.p394lt.C3199e;
import tencent.p394lt.CacheRequest;
import tencent.p394lt.InternalCache;
import tencent.p456nt.HttpHeaders;
import tencent.p456nt.StatusLine;
import tencent.p549qt.FileSystem;
import tencent.p580rt.C5248f;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.BufferedSink;
import tencent.p704vt.BufferedSource;
import tencent.p704vt.ByteString;
import tencent.p704vt.C5969f;
import tencent.p704vt.ForwardingSink;
import tencent.p704vt.ForwardingSource;
import tencent.p704vt.Okio;
import tencent.p704vt.RealBufferedSink;
import tencent.p704vt.RealBufferedSource;
import tencent.p704vt.Sink;

/* compiled from: Cache.java */
/* renamed from: tencent.jt.g */
/* loaded from: classes.dex */
public final class C2782g implements Closeable, Flushable {

    /* renamed from: a */
    public final InternalCache f12127a = new C2783a();

    /* renamed from: b */
    public final C3199e f12128b;

    /* renamed from: c */
    public int f12129c;

    /* renamed from: d */
    public int f12130d;

    /* renamed from: e */
    public int f12131e;

    /* renamed from: f */
    public int f12132f;

    /* renamed from: g */
    public int f12133g;

    /* compiled from: Cache.java */
    /* renamed from: tencent.jt.g$a */
    /* loaded from: classes.dex */
    public class C2783a implements InternalCache {
        public C2783a() {
        }
    }

    /* compiled from: Cache.java */
    /* renamed from: tencent.jt.g$b */
    /* loaded from: classes.dex */
    public final class C2784b implements CacheRequest {

        /* renamed from: a */
        public final C3199e.C3202c f12134a;

        /* renamed from: b */
        public Sink f12135b;

        /* renamed from: c */
        public Sink f12136c;

        /* renamed from: d */
        public boolean f12137d;

        /* compiled from: Cache.java */
        /* renamed from: tencent.jt.g$b$a */
        /* loaded from: classes.dex */
        public class C2785a extends ForwardingSink {

            /* renamed from: b */
            public final /* synthetic */ C3199e.C3202c f12138b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2785a(Sink xVar, C2782g gVar, C3199e.C3202c cVar) {
                super(xVar);
                this.f12138b = cVar;
            }

            @Override // tencent.p704vt.ForwardingSink, tencent.p704vt.Sink, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (C2782g.this) {
                    C2784b bVar = C2784b.this;
                    if (!bVar.f12137d) {
                        bVar.f12137d = true;
                        C2782g.this.f12129c++;
                        super.close();
                        this.f12138b.m7093b();
                    }
                }
            }
        }

        public C2784b(C3199e.C3202c cVar) {
            this.f12134a = cVar;
            Sink d = cVar.m7091d(1);
            this.f12135b = d;
            this.f12136c = new C2785a(d, C2782g.this, cVar);
        }

        /* renamed from: a */
        public void m7651a() {
            synchronized (C2782g.this) {
                if (!this.f12137d) {
                    this.f12137d = true;
                    C2782g.this.f12130d++;
                    C3002e.m7303e(this.f12135b);
                    try {
                        this.f12134a.m7094a();
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    /* compiled from: Cache.java */
    /* renamed from: tencent.jt.g$c */
    /* loaded from: classes.dex */
    public static class C2786c extends AbstractC2797k0 {

        /* renamed from: b */
        public final C3199e.C3205e f12139b;

        /* renamed from: c */
        public final BufferedSource f12140c;
        @Nullable

        /* renamed from: d */
        public final String f12141d;
        @Nullable

        /* renamed from: e */
        public final String f12142e;

        /* compiled from: Cache.java */
        /* renamed from: tencent.jt.g$c$a */
        /* loaded from: classes.dex */
        public class C2787a extends ForwardingSource {

            /* renamed from: b */
            public final /* synthetic */ C3199e.C3205e f12143b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2787a(C2786c cVar, AbstractC5977y yVar, C3199e.C3205e eVar) {
                super(yVar);
                this.f12143b = eVar;
            }

            @Override // tencent.p704vt.ForwardingSource, tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.f12143b.close();
                this.f22797a.close();
            }
        }

        public C2786c(C3199e.C3205e eVar, String str, String str2) {
            this.f12139b = eVar;
            this.f12141d = str;
            this.f12142e = str2;
            C2787a aVar = new C2787a(this, eVar.f13606c[1], eVar);
            Logger logger = Okio.f22808a;
            this.f12140c = new RealBufferedSource(aVar);
        }

        @Override // tencent.p332jt.AbstractC2797k0
        /* renamed from: Q */
        public MediaType mo5351Q() {
            String str = this.f12141d;
            if (str != null) {
                return MediaType.m7568c(str);
            }
            return null;
        }

        @Override // tencent.p332jt.AbstractC2797k0
        /* renamed from: T */
        public BufferedSource mo5350T() {
            return this.f12140c;
        }

        @Override // tencent.p332jt.AbstractC2797k0
        /* renamed from: s */
        public long mo5349s() {
            try {
                String str = this.f12142e;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }
    }

    public C2782g(File file, long j) {
        FileSystem aVar = FileSystem.f18432a;
        Pattern pattern = C3199e.f13573u;
        if (j > 0) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            byte[] bArr = C3002e.f12975a;
            this.f12128b = new C3199e(aVar, file, 201105, 2, j, new ThreadPoolExecutor(0, 1, 60L, timeUnit, linkedBlockingQueue, new ThreadFactoryC3001b("OkHttp DiskLruCache", true)));
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* renamed from: b */
    public static String m7654b(HttpUrl wVar) {
        return ByteString.m2106i(wVar.f12298i).m2107h("MD5").mo2054k();
    }

    /* renamed from: q */
    public static int m7653q(BufferedSource hVar) {
        try {
            long J = hVar.mo2081J();
            String u = hVar.mo2066u();
            if (J >= 0 && J <= 2147483647L && u.isEmpty()) {
                return (int) J;
            }
            throw new IOException("expected an int but was \"" + J + u + "\"");
        } catch (NumberFormatException e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12128b.close();
    }

    @Override // java.io.Flushable
    public void flush() {
        this.f12128b.flush();
    }

    /* renamed from: s */
    public void m7652s(Request d0Var) {
        C3199e eVar = this.f12128b;
        String b = m7654b(d0Var.f12098a);
        synchronized (eVar) {
            eVar.m7107T();
            eVar.m7096q();
            eVar.m7097p0(b);
            C3199e.C3204d dVar = eVar.f13584k.get(b);
            if (dVar != null) {
                eVar.m7099n0(dVar);
                if (eVar.f13582i <= eVar.f13580g) {
                    eVar.f13589p = false;
                }
            }
        }
    }

    /* compiled from: Cache.java */
    /* renamed from: tencent.jt.g$d */
    /* loaded from: classes.dex */
    public static final class C2788d {

        /* renamed from: k */
        public static final String f12144k = "OkHttp-Sent-Millis";

        /* renamed from: l */
        public static final String f12145l = "OkHttp-Received-Millis";

        /* renamed from: a */
        public final String f12146a;

        /* renamed from: b */
        public final C2805v f12147b;

        /* renamed from: c */
        public final String f12148c;

        /* renamed from: d */
        public final Protocol f12149d;

        /* renamed from: e */
        public final int f12150e;

        /* renamed from: f */
        public final String f12151f;

        /* renamed from: g */
        public final C2805v f12152g;
        @Nullable

        /* renamed from: h */
        public final Handshake f12153h;

        /* renamed from: i */
        public final long f12154i;

        /* renamed from: j */
        public final long f12155j;

        static {
            C5248f fVar = C5248f.f20090a;
            Objects.requireNonNull(fVar);
            Objects.requireNonNull(fVar);
        }

        public C2788d(AbstractC5977y yVar) {
            TlsVersion m0Var;
            try {
                Logger logger = Okio.f22808a;
                RealBufferedSource tVar = new RealBufferedSource(yVar);
                this.f12146a = tVar.mo2066u();
                this.f12148c = tVar.mo2066u();
                C2805v.C2806a aVar = new C2805v.C2806a();
                int q = C2782g.m7653q(tVar);
                for (int i = 0; i < q; i++) {
                    aVar.m7597b(tVar.mo2066u());
                }
                this.f12147b = new C2805v(aVar);
                StatusLine a = StatusLine.m6684a(tVar.mo2066u());
                this.f12149d = a.f15049a;
                this.f12150e = a.f15050b;
                this.f12151f = a.f15051c;
                C2805v.C2806a aVar2 = new C2805v.C2806a();
                int q2 = C2782g.m7653q(tVar);
                for (int i2 = 0; i2 < q2; i2++) {
                    aVar2.m7597b(tVar.mo2066u());
                }
                String str = f12144k;
                String d = aVar2.m7595d(str);
                String str2 = f12145l;
                String d2 = aVar2.m7595d(str2);
                aVar2.m7594e(str);
                aVar2.m7594e(str2);
                long j = 0;
                this.f12154i = d != null ? Long.parseLong(d) : 0L;
                this.f12155j = d2 != null ? Long.parseLong(d2) : j;
                this.f12152g = new C2805v(aVar2);
                if (this.f12146a.startsWith("https://")) {
                    String u = tVar.mo2066u();
                    if (u.length() <= 0) {
                        CipherSuite a2 = CipherSuite.m7631a(tVar.mo2066u());
                        List<Certificate> a3 = m7650a(tVar);
                        List<Certificate> a4 = m7650a(tVar);
                        if (!tVar.mo2084A()) {
                            m0Var = TlsVersion.m7628a(tVar.mo2066u());
                        } else {
                            m0Var = TlsVersion.SSL_3_0;
                        }
                        this.f12153h = new Handshake(m0Var, a2, C3002e.m7294n(a3), C3002e.m7294n(a4));
                    } else {
                        throw new IOException("expected \"\" but was \"" + u + "\"");
                    }
                } else {
                    this.f12153h = null;
                }
            } finally {
                yVar.close();
            }
        }

        /* renamed from: a */
        public final List<Certificate> m7650a(BufferedSource hVar) {
            int q = C2782g.m7653q(hVar);
            if (q == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(q);
                for (int i = 0; i < q; i++) {
                    String u = ((RealBufferedSource) hVar).mo2066u();
                    C5969f fVar = new C5969f();
                    fVar.m2115v0(ByteString.m2110b(u));
                    arrayList.add(certificateFactory.generateCertificate(new C5969f.C5970a()));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: b */
        public final void m7649b(BufferedSink gVar, List<Certificate> list) {
            try {
                RealBufferedSink sVar = (RealBufferedSink) gVar;
                sVar.mo2087c0(list.size());
                sVar.writeByte(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    sVar.mo2088b0(ByteString.m2105l(list.get(i).getEncoded()).mo2056a()).writeByte(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: c */
        public void m7648c(C3199e.C3202c cVar) {
            Sink d = cVar.m7091d(0);
            Logger logger = Okio.f22808a;
            RealBufferedSink sVar = new RealBufferedSink(d);
            sVar.mo2088b0(this.f12146a).writeByte(10);
            sVar.mo2088b0(this.f12148c).writeByte(10);
            sVar.mo2087c0(this.f12147b.m7601g());
            sVar.writeByte(10);
            int g = this.f12147b.m7601g();
            for (int i = 0; i < g; i++) {
                sVar.mo2088b0(this.f12147b.m7604d(i)).mo2088b0(": ").mo2088b0(this.f12147b.m7600h(i)).writeByte(10);
            }
            sVar.mo2088b0(new StatusLine(this.f12149d, this.f12150e, this.f12151f).toString()).writeByte(10);
            sVar.mo2087c0(this.f12152g.m7601g() + 2);
            sVar.writeByte(10);
            int g2 = this.f12152g.m7601g();
            for (int i2 = 0; i2 < g2; i2++) {
                sVar.mo2088b0(this.f12152g.m7604d(i2)).mo2088b0(": ").mo2088b0(this.f12152g.m7600h(i2)).writeByte(10);
            }
            sVar.mo2088b0(f12144k).mo2088b0(": ").mo2087c0(this.f12154i).writeByte(10);
            sVar.mo2088b0(f12145l).mo2088b0(": ").mo2087c0(this.f12155j).writeByte(10);
            if (this.f12146a.startsWith("https://")) {
                sVar.writeByte(10);
                sVar.mo2088b0(this.f12153h.f12284b.f12226a).writeByte(10);
                m7649b(sVar, this.f12153h.f12285c);
                m7649b(sVar, this.f12153h.f12286d);
                sVar.mo2088b0(this.f12153h.f12283a.javaName).writeByte(10);
            }
            sVar.close();
        }

        public C2788d(C2793i0 i0Var) {
            C2805v vVar;
            this.f12146a = i0Var.f12171a.f12098a.f12298i;
            int i = HttpHeaders.f15034a;
            C2805v vVar2 = i0Var.f12178h.f12171a.f12100c;
            Set<String> f = HttpHeaders.m6689f(i0Var.f12176f);
            if (f.isEmpty()) {
                vVar = C3002e.f12977c;
            } else {
                C2805v.C2806a aVar = new C2805v.C2806a();
                int g = vVar2.m7601g();
                for (int i2 = 0; i2 < g; i2++) {
                    String d = vVar2.m7604d(i2);
                    if (f.contains(d)) {
                        aVar.m7598a(d, vVar2.m7600h(i2));
                    }
                }
                vVar = new C2805v(aVar);
            }
            this.f12147b = vVar;
            this.f12148c = i0Var.f12171a.f12099b;
            this.f12149d = i0Var.f12172b;
            this.f12150e = i0Var.f12173c;
            this.f12151f = i0Var.f12174d;
            this.f12152g = i0Var.f12176f;
            this.f12153h = i0Var.f12175e;
            this.f12154i = i0Var.f12181k;
            this.f12155j = i0Var.f12182l;
        }
    }
}
