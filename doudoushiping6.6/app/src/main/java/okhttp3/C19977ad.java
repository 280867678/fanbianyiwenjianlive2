package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.C20154u;
import okhttp3.internal.p529d.C20048e;
import okio.AbstractC20178e;
import okio.C20173c;
import org.eclipse.jetty.http.C20552k;

/* renamed from: okhttp3.ad */
/* loaded from: classes3.dex */
public final class C19977ad implements Closeable {

    /* renamed from: a */
    final C19971ab f61359a;

    /* renamed from: b */
    final Protocol f61360b;

    /* renamed from: c */
    final int f61361c;

    /* renamed from: d */
    final String f61362d;
    @Nullable

    /* renamed from: e */
    final C20153t f61363e;

    /* renamed from: f */
    final C20154u f61364f;
    @Nullable

    /* renamed from: g */
    final AbstractC19979ae f61365g;
    @Nullable

    /* renamed from: h */
    final C19977ad f61366h;
    @Nullable

    /* renamed from: i */
    final C19977ad f61367i;
    @Nullable

    /* renamed from: j */
    final C19977ad f61368j;

    /* renamed from: k */
    final long f61369k;

    /* renamed from: l */
    final long f61370l;
    @Nullable

    /* renamed from: m */
    private volatile C19997d f61371m;

    C19977ad(C19978a aVar) {
        this.f61359a = aVar.f61372a;
        this.f61360b = aVar.f61373b;
        this.f61361c = aVar.f61374c;
        this.f61362d = aVar.f61375d;
        this.f61363e = aVar.f61376e;
        this.f61364f = aVar.f61377f.m7735a();
        this.f61365g = aVar.f61378g;
        this.f61366h = aVar.f61379h;
        this.f61367i = aVar.f61380i;
        this.f61368j = aVar.f61381j;
        this.f61369k = aVar.f61382k;
        this.f61370l = aVar.f61383l;
    }

    /* renamed from: a */
    public C19971ab m8542a() {
        return this.f61359a;
    }

    /* renamed from: b */
    public Protocol m8538b() {
        return this.f61360b;
    }

    /* renamed from: c */
    public int m8536c() {
        return this.f61361c;
    }

    /* renamed from: d */
    public boolean m8535d() {
        int i = this.f61361c;
        return i >= 200 && i < 300;
    }

    /* renamed from: e */
    public String m8534e() {
        return this.f61362d;
    }

    @Nullable
    /* renamed from: f */
    public C20153t m8533f() {
        return this.f61363e;
    }

    /* renamed from: a */
    public List<String> m8540a(String str) {
        return this.f61364f.m7739c(str);
    }

    @Nullable
    /* renamed from: b */
    public String m8537b(String str) {
        return m8539a(str, null);
    }

    @Nullable
    /* renamed from: a */
    public String m8539a(String str, @Nullable String str2) {
        String a = this.f61364f.m7748a(str);
        return a != null ? a : str2;
    }

    /* renamed from: g */
    public C20154u m8532g() {
        return this.f61364f;
    }

    /* renamed from: a */
    public AbstractC19979ae m8541a(long j) throws IOException {
        AbstractC20178e c = this.f61365g.mo342c();
        c.mo7350b(j);
        C20173c D = c.mo7351b().clone();
        if (D.m7488a() > j) {
            C20173c cVar = new C20173c();
            cVar.write(D, j);
            D.m7447x();
            D = cVar;
        }
        return AbstractC19979ae.m8503a(this.f61365g.mo344a(), D.m7488a(), D);
    }

    @Nullable
    /* renamed from: h */
    public AbstractC19979ae m8531h() {
        return this.f61365g;
    }

    /* renamed from: i */
    public C19978a m8530i() {
        return new C19978a(this);
    }

    /* renamed from: j */
    public boolean m8529j() {
        int i = this.f61361c;
        if (i == 307 || i == 308) {
            return true;
        }
        switch (i) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    @Nullable
    /* renamed from: k */
    public C19977ad m8528k() {
        return this.f61366h;
    }

    @Nullable
    /* renamed from: l */
    public C19977ad m8527l() {
        return this.f61367i;
    }

    @Nullable
    /* renamed from: m */
    public C19977ad m8526m() {
        return this.f61368j;
    }

    /* renamed from: n */
    public List<C20005h> m8525n() {
        String str;
        int i = this.f61361c;
        if (i == 401) {
            str = C20552k.f63509ae;
        } else if (i != 407) {
            return Collections.emptyList();
        } else {
            str = C20552k.f63477Z;
        }
        return C20048e.m8226a(m8532g(), str);
    }

    /* renamed from: o */
    public C19997d m8524o() {
        C19997d dVar = this.f61371m;
        if (dVar != null) {
            return dVar;
        }
        C19997d a = C19997d.m8453a(this.f61364f);
        this.f61371m = a;
        return a;
    }

    /* renamed from: p */
    public long m8523p() {
        return this.f61369k;
    }

    /* renamed from: q */
    public long m8522q() {
        return this.f61370l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC19979ae aeVar = this.f61365g;
        if (aeVar != null) {
            aeVar.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    public String toString() {
        return "Response{protocol=" + this.f61360b + ", code=" + this.f61361c + ", message=" + this.f61362d + ", url=" + this.f61359a.m8572a() + '}';
    }

    /* renamed from: okhttp3.ad$a */
    /* loaded from: classes3.dex */
    public static class C19978a {
        @Nullable

        /* renamed from: a */
        C19971ab f61372a;
        @Nullable

        /* renamed from: b */
        Protocol f61373b;

        /* renamed from: c */
        int f61374c;

        /* renamed from: d */
        String f61375d;
        @Nullable

        /* renamed from: e */
        C20153t f61376e;

        /* renamed from: f */
        C20154u.C20155a f61377f;
        @Nullable

        /* renamed from: g */
        AbstractC19979ae f61378g;
        @Nullable

        /* renamed from: h */
        C19977ad f61379h;
        @Nullable

        /* renamed from: i */
        C19977ad f61380i;
        @Nullable

        /* renamed from: j */
        C19977ad f61381j;

        /* renamed from: k */
        long f61382k;

        /* renamed from: l */
        long f61383l;

        public C19978a() {
            this.f61374c = -1;
            this.f61377f = new C20154u.C20155a();
        }

        C19978a(C19977ad adVar) {
            this.f61374c = -1;
            this.f61372a = adVar.f61359a;
            this.f61373b = adVar.f61360b;
            this.f61374c = adVar.f61361c;
            this.f61375d = adVar.f61362d;
            this.f61376e = adVar.f61363e;
            this.f61377f = adVar.f61364f.m7738d();
            this.f61378g = adVar.f61365g;
            this.f61379h = adVar.f61366h;
            this.f61380i = adVar.f61367i;
            this.f61381j = adVar.f61368j;
            this.f61382k = adVar.f61369k;
            this.f61383l = adVar.f61370l;
        }

        /* renamed from: a */
        public C19978a m8514a(C19971ab abVar) {
            this.f61372a = abVar;
            return this;
        }

        /* renamed from: a */
        public C19978a m8515a(Protocol protocol) {
            this.f61373b = protocol;
            return this;
        }

        /* renamed from: a */
        public C19978a m8520a(int i) {
            this.f61374c = i;
            return this;
        }

        /* renamed from: a */
        public C19978a m8518a(String str) {
            this.f61375d = str;
            return this;
        }

        /* renamed from: a */
        public C19978a m8511a(@Nullable C20153t tVar) {
            this.f61376e = tVar;
            return this;
        }

        /* renamed from: a */
        public C19978a m8517a(String str, String str2) {
            this.f61377f.m7724d(str, str2);
            return this;
        }

        /* renamed from: b */
        public C19978a m8507b(String str, String str2) {
            this.f61377f.m7733a(str, str2);
            return this;
        }

        /* renamed from: b */
        public C19978a m8508b(String str) {
            this.f61377f.m7727c(str);
            return this;
        }

        /* renamed from: a */
        public C19978a m8510a(C20154u uVar) {
            this.f61377f = uVar.m7738d();
            return this;
        }

        /* renamed from: a */
        public C19978a m8512a(@Nullable AbstractC19979ae aeVar) {
            this.f61378g = aeVar;
            return this;
        }

        /* renamed from: a */
        public C19978a m8513a(@Nullable C19977ad adVar) {
            if (adVar != null) {
                m8516a("networkResponse", adVar);
            }
            this.f61379h = adVar;
            return this;
        }

        /* renamed from: b */
        public C19978a m8506b(@Nullable C19977ad adVar) {
            if (adVar != null) {
                m8516a("cacheResponse", adVar);
            }
            this.f61380i = adVar;
            return this;
        }

        /* renamed from: a */
        private void m8516a(String str, C19977ad adVar) {
            if (adVar.f61365g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            } else if (adVar.f61366h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            } else if (adVar.f61367i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            } else if (adVar.f61368j != null) {
                throw new IllegalArgumentException(str + ".priorResponse != null");
            }
        }

        /* renamed from: c */
        public C19978a m8505c(@Nullable C19977ad adVar) {
            if (adVar != null) {
                m8504d(adVar);
            }
            this.f61381j = adVar;
            return this;
        }

        /* renamed from: d */
        private void m8504d(C19977ad adVar) {
            if (adVar.f61365g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        /* renamed from: a */
        public C19978a m8519a(long j) {
            this.f61382k = j;
            return this;
        }

        /* renamed from: b */
        public C19978a m8509b(long j) {
            this.f61383l = j;
            return this;
        }

        /* renamed from: a */
        public C19977ad m8521a() {
            if (this.f61372a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f61373b == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.f61374c < 0) {
                throw new IllegalStateException("code < 0: " + this.f61374c);
            } else if (this.f61375d != null) {
                return new C19977ad(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }
    }
}
