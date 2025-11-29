package okhttp3.i0.m;

import com.lzy.okgo.model.HttpHeaders;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.Protocol;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.g0;
import okhttp3.h0;
import okhttp3.i0.m.c;
import okhttp3.r;
import okhttp3.z;
import okio.ByteString;

/* compiled from: RealWebSocket.java */
/* loaded from: classes2.dex */
public final class a implements g0, c.a {
    static final /* synthetic */ boolean A = false;
    private static final List<Protocol> x = Collections.singletonList(Protocol.HTTP_1_1);
    private static final long y = 16777216;
    private static final long z = 60000;

    /* renamed from: a  reason: collision with root package name */
    private final b0 f10421a;

    /* renamed from: b  reason: collision with root package name */
    final h0 f10422b;

    /* renamed from: c  reason: collision with root package name */
    private final Random f10423c;

    /* renamed from: d  reason: collision with root package name */
    private final long f10424d;
    private final String e;
    private okhttp3.e f;
    private final Runnable g;
    private okhttp3.i0.m.c h;
    private okhttp3.i0.m.d i;
    private ScheduledExecutorService j;
    private g k;
    private long n;
    private boolean o;
    private ScheduledFuture<?> p;
    private String r;
    private boolean s;
    private int t;
    private int u;
    private int v;
    private boolean w;
    private final ArrayDeque<ByteString> l = new ArrayDeque<>();
    private final ArrayDeque<Object> m = new ArrayDeque<>();
    private int q = -1;

    /* compiled from: RealWebSocket.java */
    /* renamed from: okhttp3.i0.m.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0392a implements Runnable {
        RunnableC0392a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            do {
                try {
                } catch (IOException e) {
                    a.this.a(e, (d0) null);
                    return;
                }
            } while (a.this.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: classes2.dex */
    public final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        final int f10425a;

        /* renamed from: b  reason: collision with root package name */
        final ByteString f10426b;

        /* renamed from: c  reason: collision with root package name */
        final long f10427c;

        d(int i, ByteString byteString, long j) {
            this.f10425a = i;
            this.f10426b = byteString;
            this.f10427c = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: classes2.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        final int f10428a;

        /* renamed from: b  reason: collision with root package name */
        final ByteString f10429b;

        e(int i, ByteString byteString) {
            this.f10428a = i;
            this.f10429b = byteString;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: classes2.dex */
    public final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.i();
        }
    }

    /* compiled from: RealWebSocket.java */
    /* loaded from: classes2.dex */
    public static abstract class g implements Closeable {
        public final boolean o0;
        public final okio.e p0;
        public final okio.d q0;

        public g(boolean z, okio.e eVar, okio.d dVar) {
            this.o0 = z;
            this.p0 = eVar;
            this.q0 = dVar;
        }
    }

    public a(b0 b0Var, h0 h0Var, Random random, long j) {
        if ("GET".equals(b0Var.e())) {
            this.f10421a = b0Var;
            this.f10422b = h0Var;
            this.f10423c = random;
            this.f10424d = j;
            byte[] bArr = new byte[16];
            random.nextBytes(bArr);
            this.e = ByteString.of(bArr).base64();
            this.g = new RunnableC0392a();
            return;
        }
        throw new IllegalArgumentException("Request must be GET: " + b0Var.e());
    }

    private void j() {
        ScheduledExecutorService scheduledExecutorService = this.j;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.g);
        }
    }

    @Override // okhttp3.g0
    public synchronized long a() {
        return this.n;
    }

    public void b() throws IOException {
        while (this.q == -1) {
            this.h.a();
        }
    }

    boolean c() throws IOException {
        try {
            this.h.a();
            return this.q == -1;
        } catch (Exception e2) {
            a(e2, (d0) null);
            return false;
        }
    }

    @Override // okhttp3.g0
    public void cancel() {
        this.f.cancel();
    }

    synchronized int d() {
        return this.u;
    }

    synchronized int e() {
        return this.v;
    }

    synchronized int f() {
        return this.t;
    }

    void g() throws InterruptedException {
        ScheduledFuture<?> scheduledFuture = this.p;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.j.shutdown();
        this.j.awaitTermination(10L, TimeUnit.SECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[Catch: all -> 0x00a5, TRY_ENTER, TryCatch #1 {all -> 0x00a5, blocks: (B:23:0x0052, B:24:0x0056, B:26:0x005a, B:27:0x0076, B:31:0x0086, B:33:0x008a, B:35:0x0095, B:38:0x009f, B:39:0x00a4, B:28:0x0077, B:29:0x0081), top: B:46:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[Catch: all -> 0x00a5, TryCatch #1 {all -> 0x00a5, blocks: (B:23:0x0052, B:24:0x0056, B:26:0x005a, B:27:0x0076, B:31:0x0086, B:33:0x008a, B:35:0x0095, B:38:0x009f, B:39:0x00a4, B:28:0x0077, B:29:0x0081), top: B:46:0x0050 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean h() throws java.io.IOException {
        /*
            r11 = this;
            monitor-enter(r11)
            boolean r0 = r11.s     // Catch: all -> 0x00aa
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r11)     // Catch: all -> 0x00aa
            return r1
        L_0x0008:
            okhttp3.i0.m.d r0 = r11.i     // Catch: all -> 0x00aa
            java.util.ArrayDeque<okio.ByteString> r2 = r11.l     // Catch: all -> 0x00aa
            java.lang.Object r2 = r2.poll()     // Catch: all -> 0x00aa
            okio.ByteString r2 = (okio.ByteString) r2     // Catch: all -> 0x00aa
            r3 = -1
            r4 = 0
            if (r2 != 0) goto L_0x004c
            java.util.ArrayDeque<java.lang.Object> r5 = r11.m     // Catch: all -> 0x00aa
            java.lang.Object r5 = r5.poll()     // Catch: all -> 0x00aa
            boolean r6 = r5 instanceof okhttp3.i0.m.a.d     // Catch: all -> 0x00aa
            if (r6 == 0) goto L_0x0046
            int r1 = r11.q     // Catch: all -> 0x00aa
            java.lang.String r6 = r11.r     // Catch: all -> 0x00aa
            if (r1 == r3) goto L_0x0031
            okhttp3.i0.m.a$g r3 = r11.k     // Catch: all -> 0x00aa
            r11.k = r4     // Catch: all -> 0x00aa
            java.util.concurrent.ScheduledExecutorService r4 = r11.j     // Catch: all -> 0x00aa
            r4.shutdown()     // Catch: all -> 0x00aa
            r4 = r3
            goto L_0x004f
        L_0x0031:
            java.util.concurrent.ScheduledExecutorService r3 = r11.j     // Catch: all -> 0x00aa
            okhttp3.i0.m.a$c r7 = new okhttp3.i0.m.a$c     // Catch: all -> 0x00aa
            r7.<init>()     // Catch: all -> 0x00aa
            r8 = r5
            okhttp3.i0.m.a$d r8 = (okhttp3.i0.m.a.d) r8     // Catch: all -> 0x00aa
            long r8 = r8.f10427c     // Catch: all -> 0x00aa
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: all -> 0x00aa
            java.util.concurrent.ScheduledFuture r3 = r3.schedule(r7, r8, r10)     // Catch: all -> 0x00aa
            r11.p = r3     // Catch: all -> 0x00aa
            goto L_0x004f
        L_0x0046:
            if (r5 != 0) goto L_0x004a
            monitor-exit(r11)     // Catch: all -> 0x00aa
            return r1
        L_0x004a:
            r6 = r4
            goto L_0x004e
        L_0x004c:
            r5 = r4
            r6 = r5
        L_0x004e:
            r1 = -1
        L_0x004f:
            monitor-exit(r11)     // Catch: all -> 0x00aa
            if (r2 == 0) goto L_0x0056
            r0.b(r2)     // Catch: all -> 0x00a5
            goto L_0x009a
        L_0x0056:
            boolean r2 = r5 instanceof okhttp3.i0.m.a.e     // Catch: all -> 0x00a5
            if (r2 == 0) goto L_0x0086
            r1 = r5
            okhttp3.i0.m.a$e r1 = (okhttp3.i0.m.a.e) r1     // Catch: all -> 0x00a5
            okio.ByteString r1 = r1.f10429b     // Catch: all -> 0x00a5
            okhttp3.i0.m.a$e r5 = (okhttp3.i0.m.a.e) r5     // Catch: all -> 0x00a5
            int r2 = r5.f10428a     // Catch: all -> 0x00a5
            int r3 = r1.size()     // Catch: all -> 0x00a5
            long r5 = (long) r3     // Catch: all -> 0x00a5
            okio.w r0 = r0.a(r2, r5)     // Catch: all -> 0x00a5
            okio.d r0 = okio.o.a(r0)     // Catch: all -> 0x00a5
            r0.a(r1)     // Catch: all -> 0x00a5
            r0.close()     // Catch: all -> 0x00a5
            monitor-enter(r11)     // Catch: all -> 0x00a5
            long r2 = r11.n     // Catch: all -> 0x0083
            int r0 = r1.size()     // Catch: all -> 0x0083
            long r0 = (long) r0     // Catch: all -> 0x0083
            long r2 = r2 - r0
            r11.n = r2     // Catch: all -> 0x0083
            monitor-exit(r11)     // Catch: all -> 0x0083
            goto L_0x009a
        L_0x0083:
            r0 = move-exception
            monitor-exit(r11)     // Catch: all -> 0x0083
            throw r0     // Catch: all -> 0x00a5
        L_0x0086:
            boolean r2 = r5 instanceof okhttp3.i0.m.a.d     // Catch: all -> 0x00a5
            if (r2 == 0) goto L_0x009f
            okhttp3.i0.m.a$d r5 = (okhttp3.i0.m.a.d) r5     // Catch: all -> 0x00a5
            int r2 = r5.f10425a     // Catch: all -> 0x00a5
            okio.ByteString r3 = r5.f10426b     // Catch: all -> 0x00a5
            r0.a(r2, r3)     // Catch: all -> 0x00a5
            if (r4 == 0) goto L_0x009a
            okhttp3.h0 r0 = r11.f10422b     // Catch: all -> 0x00a5
            r0.a(r11, r1, r6)     // Catch: all -> 0x00a5
        L_0x009a:
            r0 = 1
            okhttp3.i0.c.a(r4)
            return r0
        L_0x009f:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: all -> 0x00a5
            r0.<init>()     // Catch: all -> 0x00a5
            throw r0     // Catch: all -> 0x00a5
        L_0x00a5:
            r0 = move-exception
            okhttp3.i0.c.a(r4)
            throw r0
        L_0x00aa:
            r0 = move-exception
            monitor-exit(r11)     // Catch: all -> 0x00aa
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.i0.m.a.h():boolean");
    }

    void i() {
        synchronized (this) {
            if (!this.s) {
                okhttp3.i0.m.d dVar = this.i;
                int i = this.w ? this.t : -1;
                this.t++;
                this.w = true;
                if (i != -1) {
                    a(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f10424d + "ms (after " + (i - 1) + " successful ping/pongs)"), (d0) null);
                    return;
                }
                try {
                    dVar.a(ByteString.EMPTY);
                } catch (IOException e2) {
                    a(e2, (d0) null);
                }
            }
        }
    }

    @Override // okhttp3.g0
    public b0 x() {
        return this.f10421a;
    }

    public void a(z zVar) {
        z a2 = zVar.y().a(r.f10536a).b(x).a();
        b0 a3 = this.f10421a.f().b("Upgrade", "websocket").b(HttpHeaders.HEAD_KEY_CONNECTION, "Upgrade").b("Sec-WebSocket-Key", this.e).b("Sec-WebSocket-Version", "13").a();
        this.f = okhttp3.i0.a.f10347a.a(a2, a3);
        this.f.a().b();
        this.f.a(new b(a3));
    }

    @Override // okhttp3.i0.m.c.a
    public synchronized void d(ByteString byteString) {
        this.v++;
        this.w = false;
    }

    synchronized boolean e(ByteString byteString) {
        if (!this.s && (!this.o || !this.m.isEmpty())) {
            this.l.add(byteString);
            j();
            return true;
        }
        return false;
    }

    @Override // okhttp3.i0.m.c.a
    public void b(String str) throws IOException {
        this.f10422b.a(this, str);
    }

    @Override // okhttp3.i0.m.c.a
    public void b(ByteString byteString) throws IOException {
        this.f10422b.a(this, byteString);
    }

    @Override // okhttp3.i0.m.c.a
    public synchronized void c(ByteString byteString) {
        if (!this.s && (!this.o || !this.m.isEmpty())) {
            this.l.add(byteString);
            j();
            this.u++;
        }
    }

    @Override // okhttp3.i0.m.c.a
    public void b(int i, String str) {
        g gVar;
        if (i != -1) {
            synchronized (this) {
                if (this.q == -1) {
                    this.q = i;
                    this.r = str;
                    if (!this.o || !this.m.isEmpty()) {
                        gVar = null;
                    } else {
                        gVar = this.k;
                        this.k = null;
                        if (this.p != null) {
                            this.p.cancel(false);
                        }
                        this.j.shutdown();
                    }
                } else {
                    throw new IllegalStateException("already closed");
                }
            }
            try {
                this.f10422b.b(this, i, str);
                if (gVar != null) {
                    this.f10422b.a(this, i, str);
                }
            } finally {
                okhttp3.i0.c.a(gVar);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: classes2.dex */
    public class b implements okhttp3.f {
        final /* synthetic */ b0 o0;

        b(b0 b0Var) {
            this.o0 = b0Var;
        }

        @Override // okhttp3.f
        public void a(okhttp3.e eVar, d0 d0Var) {
            try {
                a.this.a(d0Var);
                okhttp3.internal.connection.f a2 = okhttp3.i0.a.f10347a.a(eVar);
                a2.e();
                g a3 = a2.c().a(a2);
                try {
                    a.this.f10422b.a(a.this, d0Var);
                    a.this.a("OkHttp WebSocket " + this.o0.h().r(), a3);
                    a2.c().d().setSoTimeout(0);
                    a.this.b();
                } catch (Exception e) {
                    a.this.a(e, (d0) null);
                }
            } catch (ProtocolException e2) {
                a.this.a(e2, d0Var);
                okhttp3.i0.c.a(d0Var);
            }
        }

        @Override // okhttp3.f
        public void a(okhttp3.e eVar, IOException iOException) {
            a.this.a(iOException, (d0) null);
        }
    }

    void a(d0 d0Var) throws ProtocolException {
        if (d0Var.U() == 101) {
            String e2 = d0Var.e(HttpHeaders.HEAD_KEY_CONNECTION);
            if ("Upgrade".equalsIgnoreCase(e2)) {
                String e3 = d0Var.e("Upgrade");
                if ("websocket".equalsIgnoreCase(e3)) {
                    String e4 = d0Var.e("Sec-WebSocket-Accept");
                    String base64 = ByteString.encodeUtf8(this.e + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").sha1().base64();
                    if (!base64.equals(e4)) {
                        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + base64 + "' but was '" + e4 + "'");
                    }
                    return;
                }
                throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + e3 + "'");
            }
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + e2 + "'");
        }
        throw new ProtocolException("Expected HTTP 101 response but was '" + d0Var.U() + " " + d0Var.Z() + "'");
    }

    public void a(String str, g gVar) throws IOException {
        synchronized (this) {
            this.k = gVar;
            this.i = new okhttp3.i0.m.d(gVar.o0, gVar.q0, this.f10423c);
            this.j = new ScheduledThreadPoolExecutor(1, okhttp3.i0.c.a(str, false));
            if (this.f10424d != 0) {
                this.j.scheduleAtFixedRate(new f(), this.f10424d, this.f10424d, TimeUnit.MILLISECONDS);
            }
            if (!this.m.isEmpty()) {
                j();
            }
        }
        this.h = new okhttp3.i0.m.c(gVar.o0, gVar.p0, this);
    }

    void a(int i, TimeUnit timeUnit) throws InterruptedException {
        this.j.awaitTermination(i, timeUnit);
    }

    @Override // okhttp3.g0
    public boolean a(String str) {
        if (str != null) {
            return a(ByteString.encodeUtf8(str), 1);
        }
        throw new NullPointerException("text == null");
    }

    @Override // okhttp3.g0
    public boolean a(ByteString byteString) {
        if (byteString != null) {
            return a(byteString, 2);
        }
        throw new NullPointerException("bytes == null");
    }

    private synchronized boolean a(ByteString byteString, int i) {
        if (!this.s && !this.o) {
            if (this.n + byteString.size() > y) {
                a(1001, (String) null);
                return false;
            }
            this.n += byteString.size();
            this.m.add(new e(i, byteString));
            j();
            return true;
        }
        return false;
    }

    @Override // okhttp3.g0
    public boolean a(int i, String str) {
        return a(i, str, 60000L);
    }

    synchronized boolean a(int i, String str, long j) {
        okhttp3.i0.m.b.b(i);
        ByteString byteString = null;
        if (str != null) {
            byteString = ByteString.encodeUtf8(str);
            if (byteString.size() > 123) {
                throw new IllegalArgumentException("reason.size() > 123: " + str);
            }
        }
        if (!this.s && !this.o) {
            this.o = true;
            this.m.add(new d(i, byteString, j));
            j();
            return true;
        }
        return false;
    }

    public void a(Exception exc, @Nullable d0 d0Var) {
        synchronized (this) {
            if (!this.s) {
                this.s = true;
                g gVar = this.k;
                this.k = null;
                if (this.p != null) {
                    this.p.cancel(false);
                }
                if (this.j != null) {
                    this.j.shutdown();
                }
                try {
                    this.f10422b.a(this, exc, d0Var);
                } finally {
                    okhttp3.i0.c.a(gVar);
                }
            }
        }
    }
}
