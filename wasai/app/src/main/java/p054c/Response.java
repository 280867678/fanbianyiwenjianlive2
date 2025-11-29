package p054c;

import java.io.Closeable;
import javax.annotation.Nullable;
import p054c.Headers;

/* renamed from: c.ac */
/* loaded from: classes.dex */
public final class Response implements Closeable {

    /* renamed from: a */
    final Request f4824a;

    /* renamed from: b */
    final Protocol f4825b;

    /* renamed from: c */
    final int f4826c;

    /* renamed from: d */
    final String f4827d;
    @Nullable

    /* renamed from: e */
    final Handshake f4828e;

    /* renamed from: f */
    final Headers f4829f;
    @Nullable

    /* renamed from: g */
    final ResponseBody f4830g;
    @Nullable

    /* renamed from: h */
    final Response f4831h;
    @Nullable

    /* renamed from: i */
    final Response f4832i;
    @Nullable

    /* renamed from: j */
    final Response f4833j;

    /* renamed from: k */
    final long f4834k;

    /* renamed from: l */
    final long f4835l;

    /* renamed from: m */
    private volatile CacheControl f4836m;

    Response(C0876a aVar) {
        this.f4824a = aVar.f4837a;
        this.f4825b = aVar.f4838b;
        this.f4826c = aVar.f4839c;
        this.f4827d = aVar.f4840d;
        this.f4828e = aVar.f4841e;
        this.f4829f = aVar.f4842f.m21039a();
        this.f4830g = aVar.f4843g;
        this.f4831h = aVar.f4844h;
        this.f4832i = aVar.f4845i;
        this.f4833j = aVar.f4846j;
        this.f4834k = aVar.f4847k;
        this.f4835l = aVar.f4848l;
    }

    /* renamed from: a */
    public Request m21175a() {
        return this.f4824a;
    }

    /* renamed from: b */
    public int m21172b() {
        return this.f4826c;
    }

    /* renamed from: c */
    public boolean m21171c() {
        int i = this.f4826c;
        return i >= 200 && i < 300;
    }

    /* renamed from: d */
    public String m21170d() {
        return this.f4827d;
    }

    /* renamed from: e */
    public Handshake m21169e() {
        return this.f4828e;
    }

    @Nullable
    /* renamed from: a */
    public String m21174a(String str) {
        return m21173a(str, null);
    }

    @Nullable
    /* renamed from: a */
    public String m21173a(String str, @Nullable String str2) {
        String a = this.f4829f.m21046a(str);
        return a != null ? a : str2;
    }

    /* renamed from: f */
    public Headers m21168f() {
        return this.f4829f;
    }

    @Nullable
    /* renamed from: g */
    public ResponseBody m21167g() {
        return this.f4830g;
    }

    /* renamed from: h */
    public C0876a m21166h() {
        return new C0876a(this);
    }

    /* renamed from: i */
    public CacheControl m21165i() {
        CacheControl dVar = this.f4836m;
        if (dVar != null) {
            return dVar;
        }
        CacheControl a = CacheControl.m21129a(this.f4829f);
        this.f4836m = a;
        return a;
    }

    /* renamed from: j */
    public long m21164j() {
        return this.f4834k;
    }

    /* renamed from: k */
    public long m21163k() {
        return this.f4835l;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4830g.close();
    }

    public String toString() {
        return "Response{protocol=" + this.f4825b + ", code=" + this.f4826c + ", message=" + this.f4827d + ", url=" + this.f4824a.m21196a() + '}';
    }

    /* compiled from: Response.java */
    /* renamed from: c.ac$a */
    /* loaded from: classes.dex */
    public static class C0876a {

        /* renamed from: a */
        Request f4837a;

        /* renamed from: b */
        Protocol f4838b;

        /* renamed from: c */
        int f4839c;

        /* renamed from: d */
        String f4840d;
        @Nullable

        /* renamed from: e */
        Handshake f4841e;

        /* renamed from: f */
        Headers.C0892a f4842f;

        /* renamed from: g */
        ResponseBody f4843g;

        /* renamed from: h */
        Response f4844h;

        /* renamed from: i */
        Response f4845i;

        /* renamed from: j */
        Response f4846j;

        /* renamed from: k */
        long f4847k;

        /* renamed from: l */
        long f4848l;

        public C0876a() {
            this.f4839c = -1;
            this.f4842f = new Headers.C0892a();
        }

        C0876a(Response acVar) {
            this.f4839c = -1;
            this.f4837a = acVar.f4824a;
            this.f4838b = acVar.f4825b;
            this.f4839c = acVar.f4826c;
            this.f4840d = acVar.f4827d;
            this.f4841e = acVar.f4828e;
            this.f4842f = acVar.f4829f.m21043b();
            this.f4843g = acVar.f4830g;
            this.f4844h = acVar.f4831h;
            this.f4845i = acVar.f4832i;
            this.f4846j = acVar.f4833j;
            this.f4847k = acVar.f4834k;
            this.f4848l = acVar.f4835l;
        }

        /* renamed from: a */
        public C0876a m21159a(Request aaVar) {
            this.f4837a = aaVar;
            return this;
        }

        /* renamed from: a */
        public C0876a m21154a(Protocol yVar) {
            this.f4838b = yVar;
            return this;
        }

        /* renamed from: a */
        public C0876a m21161a(int i) {
            this.f4839c = i;
            return this;
        }

        /* renamed from: a */
        public C0876a m21153a(String str) {
            this.f4840d = str;
            return this;
        }

        /* renamed from: a */
        public C0876a m21156a(@Nullable Handshake rVar) {
            this.f4841e = rVar;
            return this;
        }

        /* renamed from: a */
        public C0876a m21151a(String str, String str2) {
            this.f4842f.m21037a(str, str2);
            return this;
        }

        /* renamed from: a */
        public C0876a m21155a(Headers sVar) {
            this.f4842f = sVar.m21043b();
            return this;
        }

        /* renamed from: a */
        public C0876a m21157a(@Nullable ResponseBody adVar) {
            this.f4843g = adVar;
            return this;
        }

        /* renamed from: a */
        public C0876a m21158a(@Nullable Response acVar) {
            if (acVar != null) {
                m21152a("networkResponse", acVar);
            }
            this.f4844h = acVar;
            return this;
        }

        /* renamed from: b */
        public C0876a m21149b(@Nullable Response acVar) {
            if (acVar != null) {
                m21152a("cacheResponse", acVar);
            }
            this.f4845i = acVar;
            return this;
        }

        /* renamed from: a */
        private void m21152a(String str, Response acVar) {
            if (acVar.f4830g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            } else if (acVar.f4831h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            } else if (acVar.f4832i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            } else if (acVar.f4833j != null) {
                throw new IllegalArgumentException(str + ".priorResponse != null");
            }
        }

        /* renamed from: c */
        public C0876a m21148c(@Nullable Response acVar) {
            if (acVar != null) {
                m21147d(acVar);
            }
            this.f4846j = acVar;
            return this;
        }

        /* renamed from: d */
        private void m21147d(Response acVar) {
            if (acVar.f4830g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        /* renamed from: a */
        public C0876a m21160a(long j) {
            this.f4847k = j;
            return this;
        }

        /* renamed from: b */
        public C0876a m21150b(long j) {
            this.f4848l = j;
            return this;
        }

        /* renamed from: a */
        public Response m21162a() {
            if (this.f4837a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f4838b == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.f4839c < 0) {
                throw new IllegalStateException("code < 0: " + this.f4839c);
            } else if (this.f4840d != null) {
                return new Response(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }
    }
}
