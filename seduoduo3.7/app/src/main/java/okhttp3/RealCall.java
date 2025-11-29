package okhttp3;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.internal.NamedRunnable;
import okhttp3.internal.connection.Transmitter;
import okhttp3.internal.platform.Platform;

/* loaded from: classes3.dex */
public final class RealCall implements Call {

    /* renamed from: a */
    public final OkHttpClient f41619a;

    /* renamed from: b */
    public Transmitter f41620b;

    /* renamed from: c */
    public final Request f41621c;

    /* renamed from: d */
    public final boolean f41622d;

    /* renamed from: e */
    public boolean f41623e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public final class AsyncCall extends NamedRunnable {

        /* renamed from: b */
        public final Callback f41624b;

        /* renamed from: c */
        public volatile AtomicInteger f41625c = new AtomicInteger(0);

        public AsyncCall(Callback callback) {
            super("OkHttp %s", RealCall.this.m3173b());
            this.f41624b = callback;
        }

        /* renamed from: a */
        public void m3169a(AsyncCall asyncCall) {
            this.f41625c = asyncCall.f41625c;
        }

        @Override // okhttp3.internal.NamedRunnable
        /* renamed from: b */
        public void mo2749b() {
            boolean z;
            IOException e;
            Throwable th;
            RealCall.this.f41620b.m2888i();
            try {
                try {
                    z = true;
                } finally {
                    RealCall.this.f41619a.m3204i().m3348b(this);
                }
            } catch (IOException e2) {
                e = e2;
                z = false;
            } catch (Throwable th2) {
                th = th2;
                z = false;
            }
            try {
                this.f41624b.mo227a(RealCall.this, RealCall.this.m3177a());
            } catch (IOException e3) {
                e = e3;
                if (z) {
                    Platform d = Platform.m2614d();
                    d.mo2632a(4, "Callback failure for " + RealCall.this.m3172c(), e);
                } else {
                    this.f41624b.mo228a(RealCall.this, e);
                }
            } catch (Throwable th3) {
                th = th3;
                RealCall.this.cancel();
                if (!z) {
                    IOException iOException = new IOException("canceled due to " + th);
                    iOException.addSuppressed(th);
                    this.f41624b.mo228a(RealCall.this, iOException);
                }
                throw th;
            }
        }

        /* renamed from: c */
        public AtomicInteger m3168c() {
            return this.f41625c;
        }

        /* renamed from: d */
        public RealCall m3167d() {
            return RealCall.this;
        }

        /* renamed from: e */
        public String m3166e() {
            return RealCall.this.f41621c.m3156g().m3264g();
        }

        /* renamed from: a */
        public void m3170a(ExecutorService executorService) {
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    RealCall.this.f41620b.m2903a(interruptedIOException);
                    this.f41624b.mo228a(RealCall.this, interruptedIOException);
                    RealCall.this.f41619a.m3204i().m3348b(this);
                }
            } catch (Throwable th) {
                RealCall.this.f41619a.m3204i().m3348b(this);
                throw th;
            }
        }
    }

    public RealCall(OkHttpClient okHttpClient, Request request, boolean z) {
        this.f41619a = okHttpClient;
        this.f41621c = request;
        this.f41622d = z;
    }

    @Override // okhttp3.Call
    /* renamed from: C */
    public boolean mo3178C() {
        return this.f41620b.m2891f();
    }

    /* renamed from: b */
    public String m3173b() {
        return this.f41621c.m3156g().m3258m();
    }

    /* renamed from: c */
    public String m3172c() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo3178C() ? "canceled " : "");
        sb.append(this.f41622d ? "web socket" : "call");
        sb.append(" to ");
        sb.append(m3173b());
        return sb.toString();
    }

    @Override // okhttp3.Call
    public void cancel() {
        this.f41620b.m2894c();
    }

    @Override // okhttp3.Call
    public Response execute() throws IOException {
        synchronized (this) {
            if (!this.f41623e) {
                this.f41623e = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.f41620b.m2888i();
        this.f41620b.m2904a();
        try {
            this.f41619a.m3204i().m3350a(this);
            return m3177a();
        } finally {
            this.f41619a.m3204i().m3347b(this);
        }
    }

    @Override // okhttp3.Call
    /* renamed from: y */
    public Request mo3171y() {
        return this.f41621c;
    }

    /* renamed from: a */
    public static RealCall m3175a(OkHttpClient okHttpClient, Request request, boolean z) {
        RealCall realCall = new RealCall(okHttpClient, request, z);
        realCall.f41620b = new Transmitter(okHttpClient, realCall);
        return realCall;
    }

    public RealCall clone() {
        return m3175a(this.f41619a, this.f41621c, this.f41622d);
    }

    @Override // okhttp3.Call
    /* renamed from: a */
    public void mo3176a(Callback callback) {
        synchronized (this) {
            if (!this.f41623e) {
                this.f41623e = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.f41620b.m2904a();
        this.f41619a.m3204i().m3351a(new AsyncCall(callback));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.Response m3177a() throws java.io.IOException {
        /*
            r11 = this;
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            okhttp3.OkHttpClient r0 = r11.f41619a
            java.util.List r0 = r0.m3198o()
            r1.addAll(r0)
            okhttp3.internal.http.RetryAndFollowUpInterceptor r0 = new okhttp3.internal.http.RetryAndFollowUpInterceptor
            okhttp3.OkHttpClient r2 = r11.f41619a
            r0.<init>(r2)
            r1.add(r0)
            okhttp3.internal.http.BridgeInterceptor r0 = new okhttp3.internal.http.BridgeInterceptor
            okhttp3.OkHttpClient r2 = r11.f41619a
            okhttp3.CookieJar r2 = r2.m3205h()
            r0.<init>(r2)
            r1.add(r0)
            okhttp3.internal.cache.CacheInterceptor r0 = new okhttp3.internal.cache.CacheInterceptor
            okhttp3.OkHttpClient r2 = r11.f41619a
            okhttp3.internal.cache.InternalCache r2 = r2.m3197p()
            r0.<init>(r2)
            r1.add(r0)
            okhttp3.internal.connection.ConnectInterceptor r0 = new okhttp3.internal.connection.ConnectInterceptor
            okhttp3.OkHttpClient r2 = r11.f41619a
            r0.<init>(r2)
            r1.add(r0)
            boolean r0 = r11.f41622d
            if (r0 != 0) goto L4b
            okhttp3.OkHttpClient r0 = r11.f41619a
            java.util.List r0 = r0.m3196q()
            r1.addAll(r0)
        L4b:
            okhttp3.internal.http.CallServerInterceptor r0 = new okhttp3.internal.http.CallServerInterceptor
            boolean r2 = r11.f41622d
            r0.<init>(r2)
            r1.add(r0)
            okhttp3.internal.http.RealInterceptorChain r10 = new okhttp3.internal.http.RealInterceptorChain
            okhttp3.internal.connection.Transmitter r2 = r11.f41620b
            r3 = 0
            r4 = 0
            okhttp3.Request r5 = r11.f41621c
            okhttp3.OkHttpClient r0 = r11.f41619a
            int r7 = r0.m3208e()
            okhttp3.OkHttpClient r0 = r11.f41619a
            int r8 = r0.m3189x()
            okhttp3.OkHttpClient r0 = r11.f41619a
            int r9 = r0.m3214F()
            r0 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = 0
            r1 = 0
            okhttp3.Request r2 = r11.f41621c     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            okhttp3.Response r2 = r10.mo2863a(r2)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            okhttp3.internal.connection.Transmitter r3 = r11.f41620b     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            boolean r3 = r3.m2891f()     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            if (r3 != 0) goto L8a
            okhttp3.internal.connection.Transmitter r0 = r11.f41620b
            r0.m2903a(r1)
            return r2
        L8a:
            okhttp3.internal.Util.m3071a(r2)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            throw r2     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
        L95:
            r2 = move-exception
            goto La3
        L97:
            r0 = move-exception
            r2 = 1
            okhttp3.internal.connection.Transmitter r3 = r11.f41620b     // Catch: java.lang.Throwable -> La0
            java.io.IOException r0 = r3.m2903a(r0)     // Catch: java.lang.Throwable -> La0
            throw r0     // Catch: java.lang.Throwable -> La0
        La0:
            r0 = move-exception
            r2 = r0
            r0 = 1
        La3:
            if (r0 != 0) goto Laa
            okhttp3.internal.connection.Transmitter r0 = r11.f41620b
            r0.m2903a(r1)
        Laa:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.RealCall.m3177a():okhttp3.Response");
    }
}
