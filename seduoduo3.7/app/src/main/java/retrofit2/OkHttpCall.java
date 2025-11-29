package retrofit2;

import java.io.IOException;
import java.util.Objects;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;

/* loaded from: classes3.dex */
public final class OkHttpCall<T> implements Call<T> {

    /* renamed from: a */
    public final RequestFactory f44480a;

    /* renamed from: b */
    public final Object[] f44481b;

    /* renamed from: c */
    public final Call.Factory f44482c;

    /* renamed from: d */
    public final Converter<ResponseBody, T> f44483d;

    /* renamed from: e */
    public volatile boolean f44484e;

    /* renamed from: f */
    public Call f44485f;

    /* renamed from: g */
    public Throwable f44486g;

    /* renamed from: h */
    public boolean f44487h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class ExceptionCatchingResponseBody extends ResponseBody {

        /* renamed from: b */
        public final ResponseBody f44489b;

        /* renamed from: c */
        public final BufferedSource f44490c;

        /* renamed from: d */
        public IOException f44491d;

        public ExceptionCatchingResponseBody(ResponseBody responseBody) {
            this.f44489b = responseBody;
            this.f44490c = Okio.m2498a(new ForwardingSource(responseBody.mo222g()) { // from class: retrofit2.OkHttpCall.ExceptionCatchingResponseBody.1
                @Override // okio.ForwardingSource, okio.Source
                /* renamed from: c */
                public long mo225c(Buffer buffer, long j) throws IOException {
                    try {
                        return super.mo225c(buffer, j);
                    } catch (IOException e) {
                        ExceptionCatchingResponseBody.this.f44491d = e;
                        throw e;
                    }
                }
            });
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f44489b.close();
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: e */
        public long mo224e() {
            return this.f44489b.mo224e();
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: f */
        public MediaType mo223f() {
            return this.f44489b.mo223f();
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: g */
        public BufferedSource mo222g() {
            return this.f44490c;
        }

        /* renamed from: i */
        public void m226i() throws IOException {
            IOException iOException = this.f44491d;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static final class NoContentResponseBody extends ResponseBody {

        /* renamed from: b */
        public final MediaType f44492b;

        /* renamed from: c */
        public final long f44493c;

        public NoContentResponseBody(MediaType mediaType, long j) {
            this.f44492b = mediaType;
            this.f44493c = j;
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: e */
        public long mo224e() {
            return this.f44493c;
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: f */
        public MediaType mo223f() {
            return this.f44492b;
        }

        @Override // okhttp3.ResponseBody
        /* renamed from: g */
        public BufferedSource mo222g() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    public OkHttpCall(RequestFactory requestFactory, Object[] objArr, Call.Factory factory, Converter<ResponseBody, T> converter) {
        this.f44480a = requestFactory;
        this.f44481b = objArr;
        this.f44482c = factory;
        this.f44483d = converter;
    }

    @Override // retrofit2.Call
    /* renamed from: C */
    public boolean mo235C() {
        boolean z = true;
        if (this.f44484e) {
            return true;
        }
        synchronized (this) {
            if (this.f44485f == null || !this.f44485f.mo3178C()) {
                z = false;
            }
        }
        return z;
    }

    @Override // retrofit2.Call
    /* renamed from: a */
    public void mo232a(final Callback<T> callback) {
        Call call;
        Throwable th;
        Objects.requireNonNull(callback, "callback == null");
        synchronized (this) {
            if (!this.f44487h) {
                this.f44487h = true;
                call = this.f44485f;
                th = this.f44486g;
                if (call == null && th == null) {
                    Call a = m234a();
                    this.f44485f = a;
                    call = a;
                }
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (th != null) {
            callback.mo126a(this, th);
            return;
        }
        if (this.f44484e) {
            call.cancel();
        }
        call.mo3176a(new Callback() { // from class: retrofit2.OkHttpCall.1
            @Override // okhttp3.Callback
            /* renamed from: a */
            public void mo227a(Call call2, Response response) {
                try {
                    try {
                        callback.mo125a(OkHttpCall.this, OkHttpCall.this.m233a(response));
                    } catch (Throwable th2) {
                        Utils.m146a(th2);
                        th2.printStackTrace();
                    }
                } catch (Throwable th3) {
                    Utils.m146a(th3);
                    m229a(th3);
                }
            }

            @Override // okhttp3.Callback
            /* renamed from: a */
            public void mo228a(Call call2, IOException iOException) {
                m229a(iOException);
            }

            /* renamed from: a */
            public final void m229a(Throwable th2) {
                try {
                    callback.mo126a(OkHttpCall.this, th2);
                } catch (Throwable th3) {
                    Utils.m146a(th3);
                    th3.printStackTrace();
                }
            }
        });
    }

    /* renamed from: b */
    public final Call m231b() throws IOException {
        Call call = this.f44485f;
        if (call != null) {
            return call;
        }
        Throwable th = this.f44486g;
        if (th == null) {
            try {
                Call a = m234a();
                this.f44485f = a;
                return a;
            } catch (IOException | Error | RuntimeException e) {
                Utils.m146a(e);
                this.f44486g = e;
                throw e;
            }
        } else if (th instanceof IOException) {
            throw ((IOException) th);
        } else if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        } else {
            throw ((Error) th);
        }
    }

    @Override // retrofit2.Call
    public void cancel() {
        Call call;
        this.f44484e = true;
        synchronized (this) {
            call = this.f44485f;
        }
        if (call != null) {
            call.cancel();
        }
    }

    @Override // retrofit2.Call
    public Response<T> execute() throws IOException {
        Call b;
        synchronized (this) {
            if (!this.f44487h) {
                this.f44487h = true;
                b = m231b();
            } else {
                throw new IllegalStateException("Already executed.");
            }
        }
        if (this.f44484e) {
            b.cancel();
        }
        return m233a(b.execute());
    }

    @Override // retrofit2.Call
    /* renamed from: y */
    public synchronized Request mo230y() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return m231b().mo3171y();
    }

    @Override // retrofit2.Call
    public OkHttpCall<T> clone() {
        return new OkHttpCall<>(this.f44480a, this.f44481b, this.f44482c, this.f44483d);
    }

    /* renamed from: a */
    public final Call m234a() throws IOException {
        Call a = this.f44482c.mo3211a(this.f44480a.m185a(this.f44481b));
        if (a != null) {
            return a;
        }
        throw new NullPointerException("Call.Factory returned null.");
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public Response<T> m233a(Response response) throws IOException {
        ResponseBody a = response.m3134a();
        Response a2 = response.m3124i().m3111a(new NoContentResponseBody(a.mo223f(), a.mo224e())).m3122a();
        int c = a2.m3130c();
        if (c < 200 || c >= 300) {
            try {
                Response<T> a3 = Response.m172a(Utils.m135a(a), a2);
                a.close();
                return a3;
            } catch (Throwable th) {
                a.close();
                throw th;
            }
        } else if (c == 204 || c == 205) {
            a.close();
            return Response.m173a((Object) null, a2);
        } else {
            ExceptionCatchingResponseBody exceptionCatchingResponseBody = new ExceptionCatchingResponseBody(a);
            try {
                return Response.m173a(this.f44483d.convert(exceptionCatchingResponseBody), a2);
            } catch (RuntimeException e) {
                exceptionCatchingResponseBody.m226i();
                throw e;
            }
        }
    }
}
