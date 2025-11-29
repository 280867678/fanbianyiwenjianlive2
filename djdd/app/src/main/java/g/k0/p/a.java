package g.k0.p;

import g.a0;
import g.c0;
import g.e0;
import g.i0;
import g.j0;
import g.k0.p.c;
import g.r;
import g.z;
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

/* compiled from: RealWebSocket.java */
/* loaded from: classes.dex */
public final class a implements i0, c.a {
    static final /* synthetic */ boolean A = false;
    private static final List<a0> x = Collections.singletonList(a0.HTTP_1_1);
    private static final long y = 16777216;
    private static final long z = 60000;

    /* renamed from: a  reason: collision with root package name */
    private final c0 f12277a;

    /* renamed from: b  reason: collision with root package name */
    final j0 f12278b;

    /* renamed from: c  reason: collision with root package name */
    private final Random f12279c;

    /* renamed from: d  reason: collision with root package name */
    private final long f12280d;

    /* renamed from: e  reason: collision with root package name */
    private final String f12281e;

    /* renamed from: f  reason: collision with root package name */
    private g.e f12282f;

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f12283g;

    /* renamed from: h  reason: collision with root package name */
    private g.k0.p.c f12284h;

    /* renamed from: i  reason: collision with root package name */
    private g.k0.p.d f12285i;

    /* renamed from: j  reason: collision with root package name */
    private ScheduledExecutorService f12286j;

    /* renamed from: k  reason: collision with root package name */
    private g f12287k;
    private long n;
    private boolean o;
    private ScheduledFuture<?> p;
    private String r;
    private boolean s;
    private int t;
    private int u;
    private int v;
    private boolean w;
    private final ArrayDeque<h.f> l = new ArrayDeque<>();
    private final ArrayDeque<Object> m = new ArrayDeque<>();
    private int q = -1;

    /* compiled from: RealWebSocket.java */
    /* renamed from: g.k0.p.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0338a implements Runnable {
        RunnableC0338a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            do {
                try {
                } catch (IOException e2) {
                    a.this.a(e2, (e0) null);
                    return;
                }
            } while (a.this.h());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: classes.dex */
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
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        final int f12292a;

        /* renamed from: b  reason: collision with root package name */
        final h.f f12293b;

        /* renamed from: c  reason: collision with root package name */
        final long f12294c;

        d(int i2, h.f fVar, long j2) {
            this.f12292a = i2;
            this.f12293b = fVar;
            this.f12294c = j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        final int f12295a;

        /* renamed from: b  reason: collision with root package name */
        final h.f f12296b;

        e(int i2, h.f fVar) {
            this.f12295a = i2;
            this.f12296b = fVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: classes.dex */
    public final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.i();
        }
    }

    /* compiled from: RealWebSocket.java */
    /* loaded from: classes.dex */
    public static abstract class g implements Closeable {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f12298a;

        /* renamed from: b  reason: collision with root package name */
        public final h.e f12299b;

        /* renamed from: c  reason: collision with root package name */
        public final h.d f12300c;

        public g(boolean z, h.e eVar, h.d dVar) {
            this.f12298a = z;
            this.f12299b = eVar;
            this.f12300c = dVar;
        }
    }

    public a(c0 c0Var, j0 j0Var, Random random, long j2) {
        if ("GET".equals(c0Var.e())) {
            this.f12277a = c0Var;
            this.f12278b = j0Var;
            this.f12279c = random;
            this.f12280d = j2;
            byte[] bArr = new byte[16];
            random.nextBytes(bArr);
            this.f12281e = h.f.e(bArr).b();
            this.f12283g = new RunnableC0338a();
            return;
        }
        throw new IllegalArgumentException("Request must be GET: " + c0Var.e());
    }

    private void j() {
        ScheduledExecutorService scheduledExecutorService = this.f12286j;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.f12283g);
        }
    }

    @Override // g.i0
    public c0 W() {
        return this.f12277a;
    }

    @Override // g.i0
    public synchronized long a() {
        return this.n;
    }

    public void b() throws IOException {
        while (this.q == -1) {
            this.f12284h.a();
        }
    }

    boolean c() throws IOException {
        try {
            this.f12284h.a();
            return this.q == -1;
        } catch (Exception e2) {
            a(e2, (e0) null);
            return false;
        }
    }

    @Override // g.i0
    public void cancel() {
        this.f12282f.cancel();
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
        this.f12286j.shutdown();
        this.f12286j.awaitTermination(10L, TimeUnit.SECONDS);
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
            g.k0.p.d r0 = r11.f12285i     // Catch: all -> 0x00aa
            java.util.ArrayDeque<h.f> r2 = r11.l     // Catch: all -> 0x00aa
            java.lang.Object r2 = r2.poll()     // Catch: all -> 0x00aa
            h.f r2 = (h.f) r2     // Catch: all -> 0x00aa
            r3 = -1
            r4 = 0
            if (r2 != 0) goto L_0x004c
            java.util.ArrayDeque<java.lang.Object> r5 = r11.m     // Catch: all -> 0x00aa
            java.lang.Object r5 = r5.poll()     // Catch: all -> 0x00aa
            boolean r6 = r5 instanceof g.k0.p.a.d     // Catch: all -> 0x00aa
            if (r6 == 0) goto L_0x0046
            int r1 = r11.q     // Catch: all -> 0x00aa
            java.lang.String r6 = r11.r     // Catch: all -> 0x00aa
            if (r1 == r3) goto L_0x0031
            g.k0.p.a$g r3 = r11.f12287k     // Catch: all -> 0x00aa
            r11.f12287k = r4     // Catch: all -> 0x00aa
            java.util.concurrent.ScheduledExecutorService r4 = r11.f12286j     // Catch: all -> 0x00aa
            r4.shutdown()     // Catch: all -> 0x00aa
            r4 = r3
            goto L_0x004f
        L_0x0031:
            java.util.concurrent.ScheduledExecutorService r3 = r11.f12286j     // Catch: all -> 0x00aa
            g.k0.p.a$c r7 = new g.k0.p.a$c     // Catch: all -> 0x00aa
            r7.<init>()     // Catch: all -> 0x00aa
            r8 = r5
            g.k0.p.a$d r8 = (g.k0.p.a.d) r8     // Catch: all -> 0x00aa
            long r8 = r8.f12294c     // Catch: all -> 0x00aa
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
            boolean r2 = r5 instanceof g.k0.p.a.e     // Catch: all -> 0x00a5
            if (r2 == 0) goto L_0x0086
            r1 = r5
            g.k0.p.a$e r1 = (g.k0.p.a.e) r1     // Catch: all -> 0x00a5
            h.f r1 = r1.f12296b     // Catch: all -> 0x00a5
            g.k0.p.a$e r5 = (g.k0.p.a.e) r5     // Catch: all -> 0x00a5
            int r2 = r5.f12295a     // Catch: all -> 0x00a5
            int r3 = r1.j()     // Catch: all -> 0x00a5
            long r5 = (long) r3     // Catch: all -> 0x00a5
            h.x r0 = r0.a(r2, r5)     // Catch: all -> 0x00a5
            h.d r0 = h.p.a(r0)     // Catch: all -> 0x00a5
            r0.a(r1)     // Catch: all -> 0x00a5
            r0.close()     // Catch: all -> 0x00a5
            monitor-enter(r11)     // Catch: all -> 0x00a5
            long r2 = r11.n     // Catch: all -> 0x0083
            int r0 = r1.j()     // Catch: all -> 0x0083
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
            boolean r2 = r5 instanceof g.k0.p.a.d     // Catch: all -> 0x00a5
            if (r2 == 0) goto L_0x009f
            g.k0.p.a$d r5 = (g.k0.p.a.d) r5     // Catch: all -> 0x00a5
            int r2 = r5.f12292a     // Catch: all -> 0x00a5
            h.f r3 = r5.f12293b     // Catch: all -> 0x00a5
            r0.a(r2, r3)     // Catch: all -> 0x00a5
            if (r4 == 0) goto L_0x009a
            g.j0 r0 = r11.f12278b     // Catch: all -> 0x00a5
            r0.a(r11, r1, r6)     // Catch: all -> 0x00a5
        L_0x009a:
            r0 = 1
            g.k0.c.a(r4)
            return r0
        L_0x009f:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: all -> 0x00a5
            r0.<init>()     // Catch: all -> 0x00a5
            throw r0     // Catch: all -> 0x00a5
        L_0x00a5:
            r0 = move-exception
            g.k0.c.a(r4)
            throw r0
        L_0x00aa:
            r0 = move-exception
            monitor-exit(r11)     // Catch: all -> 0x00aa
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g.k0.p.a.h():boolean");
    }

    void i() {
        synchronized (this) {
            if (!this.s) {
                g.k0.p.d dVar = this.f12285i;
                int i2 = this.w ? this.t : -1;
                this.t++;
                this.w = true;
                if (i2 != -1) {
                    a(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f12280d + "ms (after " + (i2 - 1) + " successful ping/pongs)"), (e0) null);
                    return;
                }
                try {
                    dVar.a(h.f.EMPTY);
                } catch (IOException e2) {
                    a(e2, (e0) null);
                }
            }
        }
    }

    public void a(z zVar) {
        z a2 = zVar.r().a(r.NONE).b(x).a();
        c0 a3 = this.f12277a.f().b("Upgrade", "websocket").b("Connection", "Upgrade").b("Sec-WebSocket-Key", this.f12281e).b("Sec-WebSocket-Version", "13").a();
        this.f12282f = g.k0.a.instance.a(a2, a3);
        this.f12282f.U().b();
        this.f12282f.a(new b(a3));
    }

    @Override // g.k0.p.c.a
    public synchronized void d(h.f fVar) {
        this.v++;
        this.w = false;
    }

    synchronized boolean e(h.f fVar) {
        if (!this.s && (!this.o || !this.m.isEmpty())) {
            this.l.add(fVar);
            j();
            return true;
        }
        return false;
    }

    @Override // g.k0.p.c.a
    public void b(String str) throws IOException {
        this.f12278b.a(this, str);
    }

    @Override // g.k0.p.c.a
    public void b(h.f fVar) throws IOException {
        this.f12278b.a(this, fVar);
    }

    @Override // g.k0.p.c.a
    public synchronized void c(h.f fVar) {
        if (!this.s && (!this.o || !this.m.isEmpty())) {
            this.l.add(fVar);
            j();
            this.u++;
        }
    }

    @Override // g.k0.p.c.a
    public void b(int i2, String str) {
        g gVar;
        if (i2 != -1) {
            synchronized (this) {
                if (this.q == -1) {
                    this.q = i2;
                    this.r = str;
                    if (!this.o || !this.m.isEmpty()) {
                        gVar = null;
                    } else {
                        gVar = this.f12287k;
                        this.f12287k = null;
                        if (this.p != null) {
                            this.p.cancel(false);
                        }
                        this.f12286j.shutdown();
                    }
                } else {
                    throw new IllegalStateException("already closed");
                }
            }
            try {
                this.f12278b.b(this, i2, str);
                if (gVar != null) {
                    this.f12278b.a(this, i2, str);
                }
            } finally {
                g.k0.c.a(gVar);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* loaded from: classes.dex */
    public class b implements g.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c0 f12289a;

        b(c0 c0Var) {
            this.f12289a = c0Var;
        }

        @Override // g.f
        public void a(g.e eVar, e0 e0Var) {
            try {
                a.this.a(e0Var);
                g.k0.h.g a2 = g.k0.a.instance.a(eVar);
                a2.e();
                g a3 = a2.c().a(a2);
                try {
                    a.this.f12278b.a(a.this, e0Var);
                    a.this.a("OkHttp WebSocket " + this.f12289a.h().r(), a3);
                    a2.c().d().setSoTimeout(0);
                    a.this.b();
                } catch (Exception e2) {
                    a.this.a(e2, (e0) null);
                }
            } catch (ProtocolException e3) {
                a.this.a(e3, e0Var);
                g.k0.c.a(e0Var);
            }
        }

        @Override // g.f
        public void a(g.e eVar, IOException iOException) {
            a.this.a(iOException, (e0) null);
        }
    }

    void a(e0 e0Var) throws ProtocolException {
        if (e0Var.D() == 101) {
            String e2 = e0Var.e("Connection");
            if ("Upgrade".equalsIgnoreCase(e2)) {
                String e3 = e0Var.e("Upgrade");
                if ("websocket".equalsIgnoreCase(e3)) {
                    String e4 = e0Var.e("Sec-WebSocket-Accept");
                    String b2 = h.f.d(this.f12281e + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").g().b();
                    if (!b2.equals(e4)) {
                        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + b2 + "' but was '" + e4 + "'");
                    }
                    return;
                }
                throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + e3 + "'");
            }
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + e2 + "'");
        }
        throw new ProtocolException("Expected HTTP 101 response but was '" + e0Var.D() + " " + e0Var.I() + "'");
    }

    public void a(String str, g gVar) throws IOException {
        synchronized (this) {
            this.f12287k = gVar;
            this.f12285i = new g.k0.p.d(gVar.f12298a, gVar.f12300c, this.f12279c);
            this.f12286j = new ScheduledThreadPoolExecutor(1, g.k0.c.a(str, false));
            if (this.f12280d != 0) {
                this.f12286j.scheduleAtFixedRate(new f(), this.f12280d, this.f12280d, TimeUnit.MILLISECONDS);
            }
            if (!this.m.isEmpty()) {
                j();
            }
        }
        this.f12284h = new g.k0.p.c(gVar.f12298a, gVar.f12299b, this);
    }

    void a(int i2, TimeUnit timeUnit) throws InterruptedException {
        this.f12286j.awaitTermination(i2, timeUnit);
    }

    @Override // g.i0
    public boolean a(String str) {
        if (str != null) {
            return a(h.f.d(str), 1);
        }
        throw new NullPointerException("text == null");
    }

    @Override // g.i0
    public boolean a(h.f fVar) {
        if (fVar != null) {
            return a(fVar, 2);
        }
        throw new NullPointerException("bytes == null");
    }

    private synchronized boolean a(h.f fVar, int i2) {
        if (!this.s && !this.o) {
            if (this.n + fVar.j() > y) {
                a(com.duoduo.util.g.REPORT_POLITICS_ID, (String) null);
                return false;
            }
            this.n += fVar.j();
            this.m.add(new e(i2, fVar));
            j();
            return true;
        }
        return false;
    }

    @Override // g.i0
    public boolean a(int i2, String str) {
        return a(i2, str, 60000L);
    }

    synchronized boolean a(int i2, String str, long j2) {
        g.k0.p.b.b(i2);
        h.f fVar = null;
        if (str != null) {
            fVar = h.f.d(str);
            if (fVar.j() > 123) {
                throw new IllegalArgumentException("reason.size() > 123: " + str);
            }
        }
        if (!this.s && !this.o) {
            this.o = true;
            this.m.add(new d(i2, fVar, j2));
            j();
            return true;
        }
        return false;
    }

    public void a(Exception exc, @Nullable e0 e0Var) {
        synchronized (this) {
            if (!this.s) {
                this.s = true;
                g gVar = this.f12287k;
                this.f12287k = null;
                if (this.p != null) {
                    this.p.cancel(false);
                }
                if (this.f12286j != null) {
                    this.f12286j.shutdown();
                }
                try {
                    this.f12278b.a(this, exc, e0Var);
                } finally {
                    g.k0.c.a(gVar);
                }
            }
        }
    }
}
