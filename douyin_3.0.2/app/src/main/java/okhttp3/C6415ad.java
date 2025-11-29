package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.C6512u;
import okhttp3.internal.p322c.HttpHeaders;
import okhttp3.internal.p322c.StatusLine;
import okio.BufferedSource;
import okio.C6525c;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: Response.java */
/* renamed from: okhttp3.ad */
/* loaded from: classes2.dex */
public final class C6415ad implements Closeable {

    /* renamed from: a */
    final C6410ab f32892a;

    /* renamed from: b */
    final Protocol f32893b;

    /* renamed from: c */
    final int f32894c;

    /* renamed from: d */
    final String f32895d;
    @Nullable

    /* renamed from: e */
    final Handshake f32896e;

    /* renamed from: f */
    final C6512u f32897f;
    @Nullable

    /* renamed from: g */
    final ResponseBody f32898g;
    @Nullable

    /* renamed from: h */
    final C6415ad f32899h;
    @Nullable

    /* renamed from: i */
    final C6415ad f32900i;
    @Nullable

    /* renamed from: j */
    final C6415ad f32901j;

    /* renamed from: k */
    final long f32902k;

    /* renamed from: l */
    final long f32903l;
    @Nullable

    /* renamed from: m */
    private volatile CacheControl f32904m;

    C6415ad(C6416a aVar) {
        this.f32892a = aVar.f32905a;
        this.f32893b = aVar.f32906b;
        this.f32894c = aVar.f32907c;
        this.f32895d = aVar.f32908d;
        this.f32896e = aVar.f32909e;
        this.f32897f = aVar.f32910f.m1050a();
        this.f32898g = aVar.f32911g;
        this.f32899h = aVar.f32912h;
        this.f32900i = aVar.f32913i;
        this.f32901j = aVar.f32914j;
        this.f32902k = aVar.f32915k;
        this.f32903l = aVar.f32916l;
    }

    /* renamed from: a */
    public C6410ab m1857a() {
        return this.f32892a;
    }

    /* renamed from: b */
    public Protocol m1853b() {
        return this.f32893b;
    }

    /* renamed from: c */
    public int m1851c() {
        return this.f32894c;
    }

    /* renamed from: d */
    public boolean m1850d() {
        int i = this.f32894c;
        return i >= 200 && i < 300;
    }

    /* renamed from: e */
    public String m1849e() {
        return this.f32895d;
    }

    @Nullable
    /* renamed from: f */
    public Handshake m1848f() {
        return this.f32896e;
    }

    /* renamed from: a */
    public List<String> m1855a(String str) {
        return this.f32897f.m1054c(str);
    }

    @Nullable
    /* renamed from: b */
    public String m1852b(String str) {
        return m1854a(str, null);
    }

    @Nullable
    /* renamed from: a */
    public String m1854a(String str, @Nullable String str2) {
        String a = this.f32897f.m1063a(str);
        return a != null ? a : str2;
    }

    /* renamed from: g */
    public C6512u m1847g() {
        return this.f32897f;
    }

    /* renamed from: a */
    public ResponseBody m1856a(long j) throws IOException {
        BufferedSource c = this.f32898g.mo1569c();
        c.mo658b(j);
        C6525c E = c.mo653c().clone();
        if (E.m777b() > j) {
            C6525c cVar = new C6525c();
            cVar.mo615a_(E, j);
            E.m753y();
            E = cVar;
        }
        return ResponseBody.m1818a(this.f32898g.mo1571a(), E.m777b(), E);
    }

    @Nullable
    /* renamed from: h */
    public ResponseBody m1846h() {
        return this.f32898g;
    }

    /* renamed from: i */
    public C6416a m1845i() {
        return new C6416a(this);
    }

    /* renamed from: j */
    public boolean m1844j() {
        switch (this.f32894c) {
            case IjkMediaCodecInfo.f34387e /* 300 */:
            case 301:
            case 302:
            case 303:
            case StatusLine.f33279a /* 307 */:
            case StatusLine.f33280b /* 308 */:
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
    public C6415ad m1843k() {
        return this.f32899h;
    }

    @Nullable
    /* renamed from: l */
    public C6415ad m1842l() {
        return this.f32900i;
    }

    @Nullable
    /* renamed from: m */
    public C6415ad m1841m() {
        return this.f32901j;
    }

    /* renamed from: n */
    public List<Challenge> m1840n() {
        String str;
        int i = this.f32894c;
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
        CacheControl dVar = this.f32904m;
        if (dVar != null) {
            return dVar;
        }
        CacheControl a = CacheControl.m1768a(this.f32897f);
        this.f32904m = a;
        return a;
    }

    /* renamed from: p */
    public long m1838p() {
        return this.f32902k;
    }

    /* renamed from: q */
    public long m1837q() {
        return this.f32903l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ResponseBody aeVar = this.f32898g;
        if (aeVar != null) {
            aeVar.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    public String toString() {
        return "Response{protocol=" + this.f32893b + ", code=" + this.f32894c + ", message=" + this.f32895d + ", url=" + this.f32892a.m1892a() + '}';
    }

    /* compiled from: Response.java */
    /* renamed from: okhttp3.ad$a */
    /* loaded from: classes2.dex */
    public static class C6416a {
        @Nullable

        /* renamed from: a */
        C6410ab f32905a;
        @Nullable

        /* renamed from: b */
        Protocol f32906b;

        /* renamed from: c */
        int f32907c;

        /* renamed from: d */
        String f32908d;
        @Nullable

        /* renamed from: e */
        Handshake f32909e;

        /* renamed from: f */
        C6512u.C6513a f32910f;
        @Nullable

        /* renamed from: g */
        ResponseBody f32911g;
        @Nullable

        /* renamed from: h */
        C6415ad f32912h;
        @Nullable

        /* renamed from: i */
        C6415ad f32913i;
        @Nullable

        /* renamed from: j */
        C6415ad f32914j;

        /* renamed from: k */
        long f32915k;

        /* renamed from: l */
        long f32916l;

        public C6416a() {
            this.f32907c = -1;
            this.f32910f = new C6512u.C6513a();
        }

        C6416a(C6415ad adVar) {
            this.f32907c = -1;
            this.f32905a = adVar.f32892a;
            this.f32906b = adVar.f32893b;
            this.f32907c = adVar.f32894c;
            this.f32908d = adVar.f32895d;
            this.f32909e = adVar.f32896e;
            this.f32910f = adVar.f32897f.m1053d();
            this.f32911g = adVar.f32898g;
            this.f32912h = adVar.f32899h;
            this.f32913i = adVar.f32900i;
            this.f32914j = adVar.f32901j;
            this.f32915k = adVar.f32902k;
            this.f32916l = adVar.f32903l;
        }

        /* renamed from: a */
        public C6416a m1829a(C6410ab abVar) {
            this.f32905a = abVar;
            return this;
        }

        /* renamed from: a */
        public C6416a m1830a(Protocol protocol) {
            this.f32906b = protocol;
            return this;
        }

        /* renamed from: a */
        public C6416a m1835a(int i) {
            this.f32907c = i;
            return this;
        }

        /* renamed from: a */
        public C6416a m1833a(String str) {
            this.f32908d = str;
            return this;
        }

        /* renamed from: a */
        public C6416a m1826a(@Nullable Handshake tVar) {
            this.f32909e = tVar;
            return this;
        }

        /* renamed from: a */
        public C6416a m1832a(String str, String str2) {
            this.f32910f.m1039d(str, str2);
            return this;
        }

        /* renamed from: b */
        public C6416a m1822b(String str, String str2) {
            this.f32910f.m1048a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C6416a m1823b(String str) {
            this.f32910f.m1042c(str);
            return this;
        }

        /* renamed from: a */
        public C6416a m1825a(C6512u uVar) {
            this.f32910f = uVar.m1053d();
            return this;
        }

        /* renamed from: a */
        public C6416a m1827a(@Nullable ResponseBody aeVar) {
            this.f32911g = aeVar;
            return this;
        }

        /* renamed from: a */
        public C6416a m1828a(@Nullable C6415ad adVar) {
            if (adVar != null) {
                m1831a("networkResponse", adVar);
            }
            this.f32912h = adVar;
            return this;
        }

        /* renamed from: b */
        public C6416a m1821b(@Nullable C6415ad adVar) {
            if (adVar != null) {
                m1831a("cacheResponse", adVar);
            }
            this.f32913i = adVar;
            return this;
        }

        /* renamed from: a */
        private void m1831a(String str, C6415ad adVar) {
            if (adVar.f32898g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            } else if (adVar.f32899h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            } else if (adVar.f32900i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            } else if (adVar.f32901j != null) {
                throw new IllegalArgumentException(str + ".priorResponse != null");
            }
        }

        /* renamed from: c */
        public C6416a m1820c(@Nullable C6415ad adVar) {
            if (adVar != null) {
                m1819d(adVar);
            }
            this.f32914j = adVar;
            return this;
        }

        /* renamed from: d */
        private void m1819d(C6415ad adVar) {
            if (adVar.f32898g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        /* renamed from: a */
        public C6416a m1834a(long j) {
            this.f32915k = j;
            return this;
        }

        /* renamed from: b */
        public C6416a m1824b(long j) {
            this.f32916l = j;
            return this;
        }

        /* renamed from: a */
        public C6415ad m1836a() {
            if (this.f32905a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f32906b == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.f32907c < 0) {
                throw new IllegalStateException("code < 0: " + this.f32907c);
            } else if (this.f32908d != null) {
                return new C6415ad(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }
    }
}
