package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.internal.http2.f;
import okio.ByteString;
import okio.o;

/* compiled from: Http2Connection.java */
/* loaded from: classes2.dex */
public final class e implements Closeable {
    static final int I0 = 16777216;
    private static final ExecutorService J0 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), okhttp3.i0.c.a("OkHttp Http2Connection", true));
    static final /* synthetic */ boolean K0 = false;
    long A0;
    final Socket E0;
    final okhttp3.internal.http2.h F0;
    final j G0;
    final boolean o0;
    final h p0;
    final String r0;
    int s0;
    int t0;
    boolean u0;
    private final ScheduledExecutorService v0;
    private final ExecutorService w0;
    final okhttp3.internal.http2.j x0;
    private boolean y0;
    final Map<Integer, okhttp3.internal.http2.g> q0 = new LinkedHashMap();
    long z0 = 0;
    k B0 = new k();
    final k C0 = new k();
    boolean D0 = false;
    final Set<Integer> H0 = new LinkedHashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes2.dex */
    public class a extends okhttp3.i0.b {
        final /* synthetic */ int p0;
        final /* synthetic */ ErrorCode q0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Object[] objArr, int i, ErrorCode errorCode) {
            super(str, objArr);
            this.p0 = i;
            this.q0 = errorCode;
        }

        @Override // okhttp3.i0.b
        public void b() {
            try {
                e.this.b(this.p0, this.q0);
            } catch (IOException unused) {
                e.this.Y();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes2.dex */
    public class b extends okhttp3.i0.b {
        final /* synthetic */ int p0;
        final /* synthetic */ long q0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Object[] objArr, int i, long j) {
            super(str, objArr);
            this.p0 = i;
            this.q0 = j;
        }

        @Override // okhttp3.i0.b
        public void b() {
            try {
                e.this.F0.b(this.p0, this.q0);
            } catch (IOException unused) {
                e.this.Y();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes2.dex */
    public class c extends okhttp3.i0.b {
        final /* synthetic */ int p0;
        final /* synthetic */ List q0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Object[] objArr, int i, List list) {
            super(str, objArr);
            this.p0 = i;
            this.q0 = list;
        }

        @Override // okhttp3.i0.b
        public void b() {
            if (e.this.x0.a(this.p0, this.q0)) {
                try {
                    e.this.F0.a(this.p0, ErrorCode.CANCEL);
                    synchronized (e.this) {
                        e.this.H0.remove(Integer.valueOf(this.p0));
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes2.dex */
    public class d extends okhttp3.i0.b {
        final /* synthetic */ int p0;
        final /* synthetic */ List q0;
        final /* synthetic */ boolean r0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Object[] objArr, int i, List list, boolean z) {
            super(str, objArr);
            this.p0 = i;
            this.q0 = list;
            this.r0 = z;
        }

        @Override // okhttp3.i0.b
        public void b() {
            boolean a2 = e.this.x0.a(this.p0, this.q0, this.r0);
            if (a2) {
                try {
                    e.this.F0.a(this.p0, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (a2 || this.r0) {
                synchronized (e.this) {
                    e.this.H0.remove(Integer.valueOf(this.p0));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* renamed from: okhttp3.internal.http2.e$e  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0395e extends okhttp3.i0.b {
        final /* synthetic */ int p0;
        final /* synthetic */ okio.c q0;
        final /* synthetic */ int r0;
        final /* synthetic */ boolean s0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0395e(String str, Object[] objArr, int i, okio.c cVar, int i2, boolean z) {
            super(str, objArr);
            this.p0 = i;
            this.q0 = cVar;
            this.r0 = i2;
            this.s0 = z;
        }

        @Override // okhttp3.i0.b
        public void b() {
            try {
                boolean a2 = e.this.x0.a(this.p0, this.q0, this.r0, this.s0);
                if (a2) {
                    e.this.F0.a(this.p0, ErrorCode.CANCEL);
                }
                if (a2 || this.s0) {
                    synchronized (e.this) {
                        e.this.H0.remove(Integer.valueOf(this.p0));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes2.dex */
    public class f extends okhttp3.i0.b {
        final /* synthetic */ int p0;
        final /* synthetic */ ErrorCode q0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Object[] objArr, int i, ErrorCode errorCode) {
            super(str, objArr);
            this.p0 = i;
            this.q0 = errorCode;
        }

        @Override // okhttp3.i0.b
        public void b() {
            e.this.x0.a(this.p0, this.q0);
            synchronized (e.this) {
                e.this.H0.remove(Integer.valueOf(this.p0));
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: classes2.dex */
    public static abstract class h {

        /* renamed from: a  reason: collision with root package name */
        public static final h f10489a = new a();

        /* compiled from: Http2Connection.java */
        /* loaded from: classes2.dex */
        class a extends h {
            a() {
            }

            @Override // okhttp3.internal.http2.e.h
            public void a(okhttp3.internal.http2.g gVar) throws IOException {
                gVar.a(ErrorCode.REFUSED_STREAM);
            }
        }

        public void a(e eVar) {
        }

        public abstract void a(okhttp3.internal.http2.g gVar) throws IOException;
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: classes2.dex */
    final class i extends okhttp3.i0.b {
        final boolean p0;
        final int q0;
        final int r0;

        i(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", e.this.r0, Integer.valueOf(i), Integer.valueOf(i2));
            this.p0 = z;
            this.q0 = i;
            this.r0 = i2;
        }

        @Override // okhttp3.i0.b
        public void b() {
            e.this.a(this.p0, this.q0, this.r0);
        }
    }

    e(g gVar) {
        this.x0 = gVar.f;
        boolean z = gVar.g;
        this.o0 = z;
        this.p0 = gVar.e;
        this.t0 = z ? 1 : 2;
        if (gVar.g) {
            this.t0 += 2;
        }
        if (gVar.g) {
            this.B0.a(7, 16777216);
        }
        this.r0 = gVar.f10486b;
        this.v0 = new ScheduledThreadPoolExecutor(1, okhttp3.i0.c.a(okhttp3.i0.c.a("OkHttp %s Writer", this.r0), false));
        if (gVar.h != 0) {
            ScheduledExecutorService scheduledExecutorService = this.v0;
            i iVar = new i(false, 0, 0);
            int i2 = gVar.h;
            scheduledExecutorService.scheduleAtFixedRate(iVar, i2, i2, TimeUnit.MILLISECONDS);
        }
        this.w0 = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), okhttp3.i0.c.a(okhttp3.i0.c.a("OkHttp %s Push Observer", this.r0), true));
        this.C0.a(7, 65535);
        this.C0.a(5, 16384);
        this.A0 = this.C0.c();
        this.E0 = gVar.f10485a;
        this.F0 = new okhttp3.internal.http2.h(gVar.f10488d, this.o0);
        this.G0 = new j(new okhttp3.internal.http2.f(gVar.f10487c, this.o0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y() {
        try {
            a(ErrorCode.PROTOCOL_ERROR, ErrorCode.PROTOCOL_ERROR);
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[Catch: all -> 0x0075, TryCatch #1 {, blocks: (B:4:0x0006, B:24:0x004f, B:25:0x0055, B:27:0x0059, B:28:0x005e, B:32:0x0067, B:33:0x006e, B:5:0x0007, B:7:0x000e, B:8:0x0013, B:10:0x0017, B:12:0x002b, B:14:0x0033, B:19:0x003d, B:21:0x0043, B:22:0x004c, B:34:0x006f, B:35:0x0074), top: B:39:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private okhttp3.internal.http2.g c(int r11, java.util.List<okhttp3.internal.http2.a> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            okhttp3.internal.http2.h r7 = r10.F0
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: all -> 0x0078
            int r0 = r10.t0     // Catch: all -> 0x0075
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L_0x0013
            okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: all -> 0x0075
            r10.a(r0)     // Catch: all -> 0x0075
        L_0x0013:
            boolean r0 = r10.u0     // Catch: all -> 0x0075
            if (r0 != 0) goto L_0x006f
            int r8 = r10.t0     // Catch: all -> 0x0075
            int r0 = r10.t0     // Catch: all -> 0x0075
            int r0 = r0 + 2
            r10.t0 = r0     // Catch: all -> 0x0075
            okhttp3.internal.http2.g r9 = new okhttp3.internal.http2.g     // Catch: all -> 0x0075
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: all -> 0x0075
            if (r13 == 0) goto L_0x003c
            long r0 = r10.A0     // Catch: all -> 0x0075
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L_0x003c
            long r0 = r9.f10491b     // Catch: all -> 0x0075
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r13 = 0
            goto L_0x003d
        L_0x003c:
            r13 = 1
        L_0x003d:
            boolean r0 = r9.i()     // Catch: all -> 0x0075
            if (r0 == 0) goto L_0x004c
            java.util.Map<java.lang.Integer, okhttp3.internal.http2.g> r0 = r10.q0     // Catch: all -> 0x0075
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: all -> 0x0075
            r0.put(r1, r9)     // Catch: all -> 0x0075
        L_0x004c:
            monitor-exit(r10)     // Catch: all -> 0x0075
            if (r11 != 0) goto L_0x0055
            okhttp3.internal.http2.h r0 = r10.F0     // Catch: all -> 0x0078
            r0.a(r6, r8, r11, r12)     // Catch: all -> 0x0078
            goto L_0x005e
        L_0x0055:
            boolean r0 = r10.o0     // Catch: all -> 0x0078
            if (r0 != 0) goto L_0x0067
            okhttp3.internal.http2.h r0 = r10.F0     // Catch: all -> 0x0078
            r0.a(r11, r8, r12)     // Catch: all -> 0x0078
        L_0x005e:
            monitor-exit(r7)     // Catch: all -> 0x0078
            if (r13 == 0) goto L_0x0066
            okhttp3.internal.http2.h r11 = r10.F0
            r11.flush()
        L_0x0066:
            return r9
        L_0x0067:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: all -> 0x0078
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch: all -> 0x0078
            throw r11     // Catch: all -> 0x0078
        L_0x006f:
            okhttp3.internal.http2.ConnectionShutdownException r11 = new okhttp3.internal.http2.ConnectionShutdownException     // Catch: all -> 0x0075
            r11.<init>()     // Catch: all -> 0x0075
            throw r11     // Catch: all -> 0x0075
        L_0x0075:
            r11 = move-exception
            monitor-exit(r10)     // Catch: all -> 0x0075
            throw r11     // Catch: all -> 0x0078
        L_0x0078:
            r11 = move-exception
            monitor-exit(r7)     // Catch: all -> 0x0078
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.e.c(int, java.util.List, boolean):okhttp3.internal.http2.g");
    }

    synchronized void Q() throws InterruptedException {
        while (this.y0) {
            wait();
        }
    }

    public Protocol R() {
        return Protocol.HTTP_2;
    }

    public synchronized boolean S() {
        return this.u0;
    }

    public synchronized int T() {
        return this.C0.b(Integer.MAX_VALUE);
    }

    public synchronized int U() {
        return this.q0.size();
    }

    public void V() throws IOException {
        c(true);
    }

    void W() throws InterruptedException {
        a(false, 1330343787, -257978967);
        Q();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    public void flush() throws IOException {
        this.F0.flush();
    }

    synchronized okhttp3.internal.http2.g h(int i2) {
        return this.q0.get(Integer.valueOf(i2));
    }

    boolean i(int i2) {
        return i2 != 0 && (i2 & 1) == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized okhttp3.internal.http2.g j(int i2) {
        okhttp3.internal.http2.g remove;
        remove = this.q0.remove(Integer.valueOf(i2));
        notifyAll();
        return remove;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void m(long j2) {
        this.z0 += j2;
        if (this.z0 >= this.B0.c() / 2) {
            b(0, this.z0);
            this.z0 = 0L;
        }
    }

    public okhttp3.internal.http2.g b(int i2, List<okhttp3.internal.http2.a> list, boolean z) throws IOException {
        if (!this.o0) {
            return c(i2, list, z);
        }
        throw new IllegalStateException("Client cannot push requests.");
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: classes2.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        Socket f10485a;

        /* renamed from: b  reason: collision with root package name */
        String f10486b;

        /* renamed from: c  reason: collision with root package name */
        okio.e f10487c;

        /* renamed from: d  reason: collision with root package name */
        okio.d f10488d;
        h e = h.f10489a;
        okhttp3.internal.http2.j f = okhttp3.internal.http2.j.f10501a;
        boolean g;
        int h;

        public g(boolean z) {
            this.g = z;
        }

        public g a(Socket socket) throws IOException {
            return a(socket, ((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), o.a(o.b(socket)), o.a(o.a(socket)));
        }

        public g a(Socket socket, String str, okio.e eVar, okio.d dVar) {
            this.f10485a = socket;
            this.f10486b = str;
            this.f10487c = eVar;
            this.f10488d = dVar;
            return this;
        }

        public g a(h hVar) {
            this.e = hVar;
            return this;
        }

        public g a(okhttp3.internal.http2.j jVar) {
            this.f = jVar;
            return this;
        }

        public g a(int i) {
            this.h = i;
            return this;
        }

        public e a() {
            return new e(this);
        }
    }

    public okhttp3.internal.http2.g a(List<okhttp3.internal.http2.a> list, boolean z) throws IOException {
        return c(0, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2, boolean z, List<okhttp3.internal.http2.a> list) throws IOException {
        this.F0.b(z, i2, list);
    }

    public void a(int i2, boolean z, okio.c cVar, long j2) throws IOException {
        int min;
        long j3;
        if (j2 == 0) {
            this.F0.a(z, i2, cVar, 0);
            return;
        }
        while (j2 > 0) {
            synchronized (this) {
                while (this.A0 <= 0) {
                    try {
                        if (this.q0.containsKey(Integer.valueOf(i2))) {
                            wait();
                        } else {
                            throw new IOException("stream closed");
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                min = Math.min((int) Math.min(j2, this.A0), this.F0.R());
                j3 = min;
                this.A0 -= j3;
            }
            j2 -= j3;
            this.F0.a(z && j2 == 0, i2, cVar, min);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i2, ErrorCode errorCode) throws IOException {
        this.F0.a(i2, errorCode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i2, long j2) {
        try {
            this.v0.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.r0, Integer.valueOf(i2)}, i2, j2));
        } catch (RejectedExecutionException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes2.dex */
    public class j extends okhttp3.i0.b implements f.b {
        final okhttp3.internal.http2.f p0;

        /* compiled from: Http2Connection.java */
        /* loaded from: classes2.dex */
        class a extends okhttp3.i0.b {
            final /* synthetic */ okhttp3.internal.http2.g p0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, Object[] objArr, okhttp3.internal.http2.g gVar) {
                super(str, objArr);
                this.p0 = gVar;
            }

            @Override // okhttp3.i0.b
            public void b() {
                try {
                    e.this.p0.a(this.p0);
                } catch (IOException e) {
                    okhttp3.i0.j.f d2 = okhttp3.i0.j.f.d();
                    d2.a(4, "Http2Connection.Listener failure for " + e.this.r0, e);
                    try {
                        this.p0.a(ErrorCode.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        /* compiled from: Http2Connection.java */
        /* loaded from: classes2.dex */
        class b extends okhttp3.i0.b {
            b(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // okhttp3.i0.b
            public void b() {
                e eVar = e.this;
                eVar.p0.a(eVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Http2Connection.java */
        /* loaded from: classes2.dex */
        public class c extends okhttp3.i0.b {
            final /* synthetic */ k p0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(String str, Object[] objArr, k kVar) {
                super(str, objArr);
                this.p0 = kVar;
            }

            @Override // okhttp3.i0.b
            public void b() {
                try {
                    e.this.F0.a(this.p0);
                } catch (IOException unused) {
                    e.this.Y();
                }
            }
        }

        j(okhttp3.internal.http2.f fVar) {
            super("OkHttp %s", e.this.r0);
            this.p0 = fVar;
        }

        @Override // okhttp3.internal.http2.f.b
        public void a() {
        }

        @Override // okhttp3.internal.http2.f.b
        public void a(int i, int i2, int i3, boolean z) {
        }

        @Override // okhttp3.internal.http2.f.b
        public void a(int i, String str, ByteString byteString, String str2, int i2, long j) {
        }

        @Override // okhttp3.internal.http2.f.b
        public void a(boolean z, int i, okio.e eVar, int i2) throws IOException {
            if (e.this.i(i)) {
                e.this.a(i, eVar, i2, z);
                return;
            }
            okhttp3.internal.http2.g h = e.this.h(i);
            if (h == null) {
                e.this.c(i, ErrorCode.PROTOCOL_ERROR);
                long j = i2;
                e.this.m(j);
                eVar.skip(j);
                return;
            }
            h.a(eVar, i2);
            if (z) {
                h.k();
            }
        }

        @Override // okhttp3.i0.b
        protected void b() {
            Throwable th;
            ErrorCode errorCode;
            e eVar;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            try {
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                try {
                    this.p0.a(this);
                    while (this.p0.a(false, (f.b) this)) {
                    }
                    errorCode = ErrorCode.NO_ERROR;
                } catch (IOException unused) {
                }
                try {
                    errorCode2 = ErrorCode.CANCEL;
                    eVar = e.this;
                } catch (IOException unused2) {
                    errorCode = ErrorCode.PROTOCOL_ERROR;
                    errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    eVar = e.this;
                    eVar.a(errorCode, errorCode2);
                    okhttp3.i0.c.a(this.p0);
                }
            } catch (IOException unused3) {
            } catch (Throwable th3) {
                th = th3;
                errorCode = errorCode2;
                try {
                    e.this.a(errorCode, errorCode2);
                } catch (IOException unused4) {
                }
                okhttp3.i0.c.a(this.p0);
                throw th;
            }
            eVar.a(errorCode, errorCode2);
            okhttp3.i0.c.a(this.p0);
        }

        @Override // okhttp3.internal.http2.f.b
        public void a(boolean z, int i, int i2, List<okhttp3.internal.http2.a> list) {
            if (e.this.i(i)) {
                e.this.a(i, list, z);
                return;
            }
            synchronized (e.this) {
                okhttp3.internal.http2.g h = e.this.h(i);
                if (h != null) {
                    h.a(list);
                    if (z) {
                        h.k();
                    }
                } else if (!e.this.u0) {
                    if (i > e.this.s0) {
                        if (i % 2 != e.this.t0 % 2) {
                            okhttp3.internal.http2.g gVar = new okhttp3.internal.http2.g(i, e.this, false, z, okhttp3.i0.c.b(list));
                            e.this.s0 = i;
                            e.this.q0.put(Integer.valueOf(i), gVar);
                            e.J0.execute(new a("OkHttp %s stream %d", new Object[]{e.this.r0, Integer.valueOf(i)}, gVar));
                        }
                    }
                }
            }
        }

        @Override // okhttp3.internal.http2.f.b
        public void a(int i, ErrorCode errorCode) {
            if (e.this.i(i)) {
                e.this.a(i, errorCode);
                return;
            }
            okhttp3.internal.http2.g j = e.this.j(i);
            if (j != null) {
                j.c(errorCode);
            }
        }

        @Override // okhttp3.internal.http2.f.b
        public void a(boolean z, k kVar) {
            okhttp3.internal.http2.g[] gVarArr;
            long j;
            int i;
            synchronized (e.this) {
                int c2 = e.this.C0.c();
                if (z) {
                    e.this.C0.a();
                }
                e.this.C0.a(kVar);
                a(kVar);
                int c3 = e.this.C0.c();
                gVarArr = null;
                if (c3 == -1 || c3 == c2) {
                    j = 0;
                } else {
                    j = c3 - c2;
                    if (!e.this.D0) {
                        e.this.D0 = true;
                    }
                    if (!e.this.q0.isEmpty()) {
                        gVarArr = (okhttp3.internal.http2.g[]) e.this.q0.values().toArray(new okhttp3.internal.http2.g[e.this.q0.size()]);
                    }
                }
                e.J0.execute(new b("OkHttp %s settings", e.this.r0));
            }
            if (!(gVarArr == null || j == 0)) {
                for (okhttp3.internal.http2.g gVar : gVarArr) {
                    synchronized (gVar) {
                        gVar.a(j);
                    }
                }
            }
        }

        private void a(k kVar) {
            try {
                e.this.v0.execute(new c("OkHttp %s ACK Settings", new Object[]{e.this.r0}, kVar));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.http2.f.b
        public void a(boolean z, int i, int i2) {
            if (z) {
                synchronized (e.this) {
                    e.this.y0 = false;
                    e.this.notifyAll();
                }
                return;
            }
            try {
                e.this.v0.execute(new i(true, i, i2));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.http2.f.b
        public void a(int i, ErrorCode errorCode, ByteString byteString) {
            okhttp3.internal.http2.g[] gVarArr;
            byteString.size();
            synchronized (e.this) {
                gVarArr = (okhttp3.internal.http2.g[]) e.this.q0.values().toArray(new okhttp3.internal.http2.g[e.this.q0.size()]);
                e.this.u0 = true;
            }
            for (okhttp3.internal.http2.g gVar : gVarArr) {
                if (gVar.e() > i && gVar.h()) {
                    gVar.c(ErrorCode.REFUSED_STREAM);
                    e.this.j(gVar.e());
                }
            }
        }

        @Override // okhttp3.internal.http2.f.b
        public void a(int i, long j) {
            if (i == 0) {
                synchronized (e.this) {
                    e.this.A0 += j;
                    e.this.notifyAll();
                }
                return;
            }
            okhttp3.internal.http2.g h = e.this.h(i);
            if (h != null) {
                synchronized (h) {
                    h.a(j);
                }
            }
        }

        @Override // okhttp3.internal.http2.f.b
        public void a(int i, int i2, List<okhttp3.internal.http2.a> list) {
            e.this.a(i2, list);
        }
    }

    void a(boolean z, int i2, int i3) {
        boolean z2;
        if (!z) {
            synchronized (this) {
                z2 = this.y0;
                this.y0 = true;
            }
            if (z2) {
                Y();
                return;
            }
        }
        try {
            this.F0.a(z, i2, i3);
        } catch (IOException unused) {
            Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int i2, ErrorCode errorCode) {
        try {
            this.v0.execute(new a("OkHttp %s stream %d", new Object[]{this.r0, Integer.valueOf(i2)}, i2, errorCode));
        } catch (RejectedExecutionException unused) {
        }
    }

    void c(boolean z) throws IOException {
        if (z) {
            this.F0.Q();
            this.F0.b(this.B0);
            int c2 = this.B0.c();
            if (c2 != 65535) {
                this.F0.b(0, c2 - 65535);
            }
        }
        new Thread(this.G0).start();
    }

    public void a(ErrorCode errorCode) throws IOException {
        synchronized (this.F0) {
            synchronized (this) {
                if (!this.u0) {
                    this.u0 = true;
                    this.F0.a(this.s0, errorCode, okhttp3.i0.c.f10348a);
                }
            }
        }
    }

    void a(ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        IOException e;
        okhttp3.internal.http2.g[] gVarArr = null;
        try {
            a(errorCode);
            e = null;
        } catch (IOException e2) {
            e = e2;
        }
        synchronized (this) {
            if (!this.q0.isEmpty()) {
                gVarArr = (okhttp3.internal.http2.g[]) this.q0.values().toArray(new okhttp3.internal.http2.g[this.q0.size()]);
                this.q0.clear();
            }
        }
        if (gVarArr != null) {
            for (okhttp3.internal.http2.g gVar : gVarArr) {
                try {
                    gVar.a(errorCode2);
                } catch (IOException e3) {
                    e = e3;
                    if (e != null) {
                    }
                }
            }
        }
        try {
            this.F0.close();
        } catch (IOException e4) {
            e = e4;
            if (e == null) {
            }
        }
        try {
            this.E0.close();
        } catch (IOException e5) {
            e = e5;
        }
        this.v0.shutdown();
        this.w0.shutdown();
        if (e != null) {
            throw e;
        }
    }

    public void a(k kVar) throws IOException {
        synchronized (this.F0) {
            synchronized (this) {
                if (!this.u0) {
                    this.B0.a(kVar);
                } else {
                    throw new ConnectionShutdownException();
                }
            }
            this.F0.b(kVar);
        }
    }

    void a(int i2, List<okhttp3.internal.http2.a> list) {
        synchronized (this) {
            if (this.H0.contains(Integer.valueOf(i2))) {
                c(i2, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.H0.add(Integer.valueOf(i2));
            try {
                a(new c("OkHttp %s Push Request[%s]", new Object[]{this.r0, Integer.valueOf(i2)}, i2, list));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    void a(int i2, List<okhttp3.internal.http2.a> list, boolean z) {
        try {
            a(new d("OkHttp %s Push Headers[%s]", new Object[]{this.r0, Integer.valueOf(i2)}, i2, list, z));
        } catch (RejectedExecutionException unused) {
        }
    }

    void a(int i2, okio.e eVar, int i3, boolean z) throws IOException {
        okio.c cVar = new okio.c();
        long j2 = i3;
        eVar.i(j2);
        eVar.c(cVar, j2);
        if (cVar.H() == j2) {
            a(new C0395e("OkHttp %s Push Data[%s]", new Object[]{this.r0, Integer.valueOf(i2)}, i2, cVar, i3, z));
            return;
        }
        throw new IOException(cVar.H() + " != " + i3);
    }

    void a(int i2, ErrorCode errorCode) {
        a(new f("OkHttp %s Push Reset[%s]", new Object[]{this.r0, Integer.valueOf(i2)}, i2, errorCode));
    }

    private synchronized void a(okhttp3.i0.b bVar) {
        if (!S()) {
            this.w0.execute(bVar);
        }
    }
}
