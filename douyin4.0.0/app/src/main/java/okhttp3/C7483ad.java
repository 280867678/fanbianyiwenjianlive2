package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.C7580u;
import okhttp3.internal.p349c.HttpHeaders;
import okhttp3.internal.p349c.StatusLine;
import okio.BufferedSource;
import okio.C7593c;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: Response.java */
/* renamed from: okhttp3.ad */
/* loaded from: classes2.dex */
public final class C7483ad implements Closeable {

    /* renamed from: a */
    final C7478ab f36410a;

    /* renamed from: b */
    final Protocol f36411b;

    /* renamed from: c */
    final int f36412c;

    /* renamed from: d */
    final String f36413d;
    @Nullable

    /* renamed from: e */
    final Handshake f36414e;

    /* renamed from: f */
    final C7580u f36415f;
    @Nullable

    /* renamed from: g */
    final ResponseBody f36416g;
    @Nullable

    /* renamed from: h */
    final C7483ad f36417h;
    @Nullable

    /* renamed from: i */
    final C7483ad f36418i;
    @Nullable

    /* renamed from: j */
    final C7483ad f36419j;

    /* renamed from: k */
    final long f36420k;

    /* renamed from: l */
    final long f36421l;
    @Nullable

    /* renamed from: m */
    private volatile CacheControl f36422m;

    C7483ad(C7484a aVar) {
        this.f36410a = aVar.f36423a;
        this.f36411b = aVar.f36424b;
        this.f36412c = aVar.f36425c;
        this.f36413d = aVar.f36426d;
        this.f36414e = aVar.f36427e;
        this.f36415f = aVar.f36428f.m1050a();
        this.f36416g = aVar.f36429g;
        this.f36417h = aVar.f36430h;
        this.f36418i = aVar.f36431i;
        this.f36419j = aVar.f36432j;
        this.f36420k = aVar.f36433k;
        this.f36421l = aVar.f36434l;
    }

    /* renamed from: a */
    public C7478ab m1857a() {
        return this.f36410a;
    }

    /* renamed from: b */
    public Protocol m1853b() {
        return this.f36411b;
    }

    /* renamed from: c */
    public int m1851c() {
        return this.f36412c;
    }

    /* renamed from: d */
    public boolean m1850d() {
        int i = this.f36412c;
        return i >= 200 && i < 300;
    }

    /* renamed from: e */
    public String m1849e() {
        return this.f36413d;
    }

    @Nullable
    /* renamed from: f */
    public Handshake m1848f() {
        return this.f36414e;
    }

    /* renamed from: a */
    public List<String> m1855a(String str) {
        return this.f36415f.m1054c(str);
    }

    @Nullable
    /* renamed from: b */
    public String m1852b(String str) {
        return m1854a(str, null);
    }

    @Nullable
    /* renamed from: a */
    public String m1854a(String str, @Nullable String str2) {
        String a = this.f36415f.m1063a(str);
        return a != null ? a : str2;
    }

    /* renamed from: g */
    public C7580u m1847g() {
        return this.f36415f;
    }

    /* renamed from: a */
    public ResponseBody m1856a(long j) throws IOException {
        BufferedSource c = this.f36416g.mo1569c();
        c.mo658b(j);
        C7593c E = c.mo653c().clone();
        if (E.m777b() > j) {
            C7593c cVar = new C7593c();
            cVar.mo615a_(E, j);
            E.m753y();
            E = cVar;
        }
        return ResponseBody.m1818a(this.f36416g.mo1571a(), E.m777b(), E);
    }

    @Nullable
    /* renamed from: h */
    public ResponseBody m1846h() {
        return this.f36416g;
    }

    /* renamed from: i */
    public C7484a m1845i() {
        return new C7484a(this);
    }

    /* renamed from: j */
    public boolean m1844j() {
        switch (this.f36412c) {
            case IjkMediaCodecInfo.f37905e /* 300 */:
            case 301:
            case 302:
            case 303:
            case StatusLine.f36797a /* 307 */:
            case StatusLine.f36798b /* 308 */:
                return true;
            case 304:
            case 305:
            case 306:
            default:
                return false;
        }
    }

    @Nullable
    /* renamed from: k */
    public C7483ad m1843k() {
        return this.f36417h;
    }

    @Nullable
    /* renamed from: l */
    public C7483ad m1842l() {
        return this.f36418i;
    }

    @Nullable
    /* renamed from: m */
    public C7483ad m1841m() {
        return this.f36419j;
    }

    /* renamed from: n */
    public List<Challenge> m1840n() {
        String str;
        int i = this.f36412c;
        if (i == 401) {
            str = "WWW-Authenticate";
        } else if (i != 407) {
            return Collections.emptyList();
        } else {
            str = "Proxy-Authenticate";
        }
        return HttpHeaders.m1593a(m1847g(), str);
    }

    /* renamed from: o */
    public CacheControl m1839o() {
        CacheControl dVar = this.f36422m;
        if (dVar != null) {
            return dVar;
        }
        CacheControl a = CacheControl.m1768a(this.f36415f);
        this.f36422m = a;
        return a;
    }

    /* renamed from: p */
    public long m1838p() {
        return this.f36420k;
    }

    /* renamed from: q */
    public long m1837q() {
        return this.f36421l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ResponseBody aeVar = this.f36416g;
        if (aeVar != null) {
            aeVar.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    public String toString() {
        return "Response{protocol=" + this.f36411b + ", code=" + this.f36412c + ", message=" + this.f36413d + ", url=" + this.f36410a.m1892a() + '}';
    }

    /* compiled from: Response.java */
    /* renamed from: okhttp3.ad$a */
    /* loaded from: classes2.dex */
    public static class C7484a {
        @Nullable

        /* renamed from: a */
        C7478ab f36423a;
        @Nullable

        /* renamed from: b */
        Protocol f36424b;

        /* renamed from: c */
        int f36425c;

        /* renamed from: d */
        String f36426d;
        @Nullable

        /* renamed from: e */
        Handshake f36427e;

        /* renamed from: f */
        C7580u.C7581a f36428f;
        @Nullable

        /* renamed from: g */
        ResponseBody f36429g;
        @Nullable

        /* renamed from: h */
        C7483ad f36430h;
        @Nullable

        /* renamed from: i */
        C7483ad f36431i;
        @Nullable

        /* renamed from: j */
        C7483ad f36432j;

        /* renamed from: k */
        long f36433k;

        /* renamed from: l */
        long f36434l;

        public C7484a() {
            this.f36425c = -1;
            this.f36428f = new C7580u.C7581a();
        }

        C7484a(C7483ad adVar) {
            this.f36425c = -1;
            this.f36423a = adVar.f36410a;
            this.f36424b = adVar.f36411b;
            this.f36425c = adVar.f36412c;
            this.f36426d = adVar.f36413d;
            this.f36427e = adVar.f36414e;
            this.f36428f = adVar.f36415f.m1053d();
            this.f36429g = adVar.f36416g;
            this.f36430h = adVar.f36417h;
            this.f36431i = adVar.f36418i;
            this.f36432j = adVar.f36419j;
            this.f36433k = adVar.f36420k;
            this.f36434l = adVar.f36421l;
        }

        /* renamed from: a */
        public C7484a m1829a(C7478ab abVar) {
            this.f36423a = abVar;
            return this;
        }

        /* renamed from: a */
        public C7484a m1830a(Protocol protocol) {
            this.f36424b = protocol;
            return this;
        }

        /* renamed from: a */
        public C7484a m1835a(int i) {
            this.f36425c = i;
            return this;
        }

        /* renamed from: a */
        public C7484a m1833a(String str) {
            this.f36426d = str;
            return this;
        }

        /* renamed from: a */
        public C7484a m1826a(@Nullable Handshake tVar) {
            this.f36427e = tVar;
            return this;
        }

        /* renamed from: a */
        public C7484a m1832a(String str, String str2) {
            this.f36428f.m1039d(str, str2);
            return this;
        }

        /* renamed from: b */
        public C7484a m1822b(String str, String str2) {
            this.f36428f.m1048a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C7484a m1823b(String str) {
            this.f36428f.m1042c(str);
            return this;
        }

        /* renamed from: a */
        public C7484a m1825a(C7580u uVar) {
            this.f36428f = uVar.m1053d();
            return this;
        }

        /* renamed from: a */
        public C7484a m1827a(@Nullable ResponseBody aeVar) {
            this.f36429g = aeVar;
            return this;
        }

        /* renamed from: a */
        public C7484a m1828a(@Nullable C7483ad adVar) {
            if (adVar != null) {
                m1831a("networkResponse", adVar);
            }
            this.f36430h = adVar;
            return this;
        }

        /* renamed from: b */
        public C7484a m1821b(@Nullable C7483ad adVar) {
            if (adVar != null) {
                m1831a("cacheResponse", adVar);
            }
            this.f36431i = adVar;
            return this;
        }

        /* renamed from: a */
        private void m1831a(String str, C7483ad adVar) {
            if (adVar.f36416g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            } else if (adVar.f36417h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            } else if (adVar.f36418i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            } else if (adVar.f36419j != null) {
                throw new IllegalArgumentException(str + ".priorResponse != null");
            }
        }

        /* renamed from: c */
        public C7484a m1820c(@Nullable C7483ad adVar) {
            if (adVar != null) {
                m1819d(adVar);
            }
            this.f36432j = adVar;
            return this;
        }

        /* renamed from: d */
        private void m1819d(C7483ad adVar) {
            if (adVar.f36416g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        /* renamed from: a */
        public C7484a m1834a(long j) {
            this.f36433k = j;
            return this;
        }

        /* renamed from: b */
        public C7484a m1824b(long j) {
            this.f36434l = j;
            return this;
        }

        /* renamed from: a */
        public C7483ad m1836a() {
            if (this.f36423a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f36424b == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.f36425c < 0) {
                throw new IllegalStateException("code < 0: " + this.f36425c);
            } else if (this.f36426d != null) {
                return new C7483ad(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }
    }
}
