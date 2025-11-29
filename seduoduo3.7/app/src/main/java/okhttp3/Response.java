package okhttp3;

import java.io.Closeable;
import okhttp3.Headers;
import okhttp3.internal.connection.Exchange;

/* loaded from: classes3.dex */
public final class Response implements Closeable {

    /* renamed from: a */
    public final Request f41645a;

    /* renamed from: b */
    public final Protocol f41646b;

    /* renamed from: c */
    public final int f41647c;

    /* renamed from: d */
    public final String f41648d;

    /* renamed from: e */
    public final Handshake f41649e;

    /* renamed from: f */
    public final Headers f41650f;

    /* renamed from: g */
    public final ResponseBody f41651g;

    /* renamed from: h */
    public final Response f41652h;

    /* renamed from: i */
    public final Response f41653i;

    /* renamed from: j */
    public final Response f41654j;

    /* renamed from: k */
    public final long f41655k;

    /* renamed from: l */
    public final long f41656l;

    /* renamed from: m */
    public final Exchange f41657m;

    /* renamed from: n */
    public volatile CacheControl f41658n;

    /* loaded from: classes3.dex */
    public static class Builder {

        /* renamed from: a */
        public Request f41659a;

        /* renamed from: b */
        public Protocol f41660b;

        /* renamed from: c */
        public int f41661c;

        /* renamed from: d */
        public String f41662d;

        /* renamed from: e */
        public Handshake f41663e;

        /* renamed from: f */
        public Headers.Builder f41664f;

        /* renamed from: g */
        public ResponseBody f41665g;

        /* renamed from: h */
        public Response f41666h;

        /* renamed from: i */
        public Response f41667i;

        /* renamed from: j */
        public Response f41668j;

        /* renamed from: k */
        public long f41669k;

        /* renamed from: l */
        public long f41670l;

        /* renamed from: m */
        public Exchange f41671m;

        public Builder() {
            this.f41661c = -1;
            this.f41664f = new Headers.Builder();
        }

        /* renamed from: a */
        public Builder m3113a(Request request) {
            this.f41659a = request;
            return this;
        }

        /* renamed from: b */
        public Builder m3108b(String str, String str2) {
            this.f41664f.m3288d(str, str2);
            return this;
        }

        /* renamed from: c */
        public Builder m3106c(Response response) {
            if (response != null) {
                m3117a("networkResponse", response);
            }
            this.f41666h = response;
            return this;
        }

        /* renamed from: d */
        public Builder m3105d(Response response) {
            if (response != null) {
                m3107b(response);
            }
            this.f41668j = response;
            return this;
        }

        /* renamed from: a */
        public Builder m3114a(Protocol protocol) {
            this.f41660b = protocol;
            return this;
        }

        /* renamed from: b */
        public final void m3107b(Response response) {
            if (response.f41651g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        /* renamed from: a */
        public Builder m3121a(int i) {
            this.f41661c = i;
            return this;
        }

        public Builder(Response response) {
            this.f41661c = -1;
            this.f41659a = response.f41645a;
            this.f41660b = response.f41646b;
            this.f41661c = response.f41647c;
            this.f41662d = response.f41648d;
            this.f41663e = response.f41649e;
            this.f41664f = response.f41650f.m3306a();
            this.f41665g = response.f41651g;
            this.f41666h = response.f41652h;
            this.f41667i = response.f41653i;
            this.f41668j = response.f41654j;
            this.f41669k = response.f41655k;
            this.f41670l = response.f41656l;
            this.f41671m = response.f41657m;
        }

        /* renamed from: a */
        public Builder m3119a(String str) {
            this.f41662d = str;
            return this;
        }

        /* renamed from: b */
        public Builder m3109b(long j) {
            this.f41669k = j;
            return this;
        }

        /* renamed from: a */
        public Builder m3116a(Handshake handshake) {
            this.f41663e = handshake;
            return this;
        }

        /* renamed from: a */
        public Builder m3118a(String str, String str2) {
            this.f41664f.m3294a(str, str2);
            return this;
        }

        /* renamed from: a */
        public Builder m3115a(Headers headers) {
            this.f41664f = headers.m3306a();
            return this;
        }

        /* renamed from: a */
        public Builder m3111a(ResponseBody responseBody) {
            this.f41665g = responseBody;
            return this;
        }

        /* renamed from: a */
        public Builder m3112a(Response response) {
            if (response != null) {
                m3117a("cacheResponse", response);
            }
            this.f41667i = response;
            return this;
        }

        /* renamed from: a */
        public final void m3117a(String str, Response response) {
            if (response.f41651g != null) {
                throw new IllegalArgumentException(str + ".body != null");
            } else if (response.f41652h != null) {
                throw new IllegalArgumentException(str + ".networkResponse != null");
            } else if (response.f41653i != null) {
                throw new IllegalArgumentException(str + ".cacheResponse != null");
            } else if (response.f41654j != null) {
                throw new IllegalArgumentException(str + ".priorResponse != null");
            }
        }

        /* renamed from: a */
        public Builder m3120a(long j) {
            this.f41670l = j;
            return this;
        }

        /* renamed from: a */
        public void m3110a(Exchange exchange) {
            this.f41671m = exchange;
        }

        /* renamed from: a */
        public Response m3122a() {
            if (this.f41659a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f41660b == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.f41661c < 0) {
                throw new IllegalStateException("code < 0: " + this.f41661c);
            } else if (this.f41662d != null) {
                return new Response(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }
    }

    public Response(Builder builder) {
        this.f41645a = builder.f41659a;
        this.f41646b = builder.f41660b;
        this.f41647c = builder.f41661c;
        this.f41648d = builder.f41662d;
        this.f41649e = builder.f41663e;
        this.f41650f = builder.f41664f.m3296a();
        this.f41651g = builder.f41665g;
        this.f41652h = builder.f41666h;
        this.f41653i = builder.f41667i;
        this.f41654j = builder.f41668j;
        this.f41655k = builder.f41669k;
        this.f41656l = builder.f41670l;
        this.f41657m = builder.f41671m;
    }

    /* renamed from: S */
    public Protocol m3138S() {
        return this.f41646b;
    }

    /* renamed from: T */
    public long m3137T() {
        return this.f41656l;
    }

    /* renamed from: U */
    public Request m3136U() {
        return this.f41645a;
    }

    /* renamed from: V */
    public long m3135V() {
        return this.f41655k;
    }

    /* renamed from: a */
    public String m3133a(String str) {
        return m3132a(str, null);
    }

    /* renamed from: b */
    public CacheControl m3131b() {
        CacheControl cacheControl = this.f41658n;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl a = CacheControl.m3408a(this.f41650f);
        this.f41658n = a;
        return a;
    }

    /* renamed from: c */
    public int m3130c() {
        return this.f41647c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ResponseBody responseBody = this.f41651g;
        if (responseBody != null) {
            responseBody.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    /* renamed from: d */
    public Handshake m3129d() {
        return this.f41649e;
    }

    /* renamed from: e */
    public Headers m3128e() {
        return this.f41650f;
    }

    /* renamed from: f */
    public boolean m3127f() {
        int i = this.f41647c;
        return i >= 200 && i < 300;
    }

    /* renamed from: g */
    public String m3126g() {
        return this.f41648d;
    }

    /* renamed from: h */
    public Response m3125h() {
        return this.f41652h;
    }

    /* renamed from: i */
    public Builder m3124i() {
        return new Builder(this);
    }

    /* renamed from: j */
    public Response m3123j() {
        return this.f41654j;
    }

    public String toString() {
        return "Response{protocol=" + this.f41646b + ", code=" + this.f41647c + ", message=" + this.f41648d + ", url=" + this.f41645a.m3156g() + '}';
    }

    /* renamed from: a */
    public String m3132a(String str, String str2) {
        String b = this.f41650f.m3298b(str);
        return b != null ? b : str2;
    }

    /* renamed from: a */
    public ResponseBody m3134a() {
        return this.f41651g;
    }
}
