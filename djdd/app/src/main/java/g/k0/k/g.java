package g.k0.k;

import g.a0;
import g.k0.k.h;
import h.p;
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

/* compiled from: Http2Connection.java */
/* loaded from: classes.dex */
public final class g implements Closeable {
    static final int t = 16777216;
    private static final ExecutorService u = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), g.k0.c.a("OkHttp Http2Connection", true));
    static final /* synthetic */ boolean v = false;

    /* renamed from: a  reason: collision with root package name */
    final boolean f12123a;

    /* renamed from: b  reason: collision with root package name */
    final h f12124b;

    /* renamed from: d  reason: collision with root package name */
    final String f12126d;

    /* renamed from: e  reason: collision with root package name */
    int f12127e;

    /* renamed from: f  reason: collision with root package name */
    int f12128f;

    /* renamed from: g  reason: collision with root package name */
    boolean f12129g;

    /* renamed from: h  reason: collision with root package name */
    private final ScheduledExecutorService f12130h;

    /* renamed from: i  reason: collision with root package name */
    private final ExecutorService f12131i;

    /* renamed from: j  reason: collision with root package name */
    final l f12132j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f12133k;
    long m;
    final Socket p;
    final g.k0.k.j q;
    final j r;

    /* renamed from: c  reason: collision with root package name */
    final Map<Integer, g.k0.k.i> f12125c = new LinkedHashMap();
    long l = 0;
    m n = new m();
    final m o = new m();
    final Set<Integer> s = new LinkedHashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public class a extends g.k0.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f12134b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g.k0.k.b f12135c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Object[] objArr, int i2, g.k0.k.b bVar) {
            super(str, objArr);
            this.f12134b = i2;
            this.f12135c = bVar;
        }

        @Override // g.k0.b
        public void b() {
            try {
                g.this.b(this.f12134b, this.f12135c);
            } catch (IOException unused) {
                g.this.H();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public class b extends g.k0.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f12137b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ long f12138c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Object[] objArr, int i2, long j2) {
            super(str, objArr);
            this.f12137b = i2;
            this.f12138c = j2;
        }

        @Override // g.k0.b
        public void b() {
            try {
                g.this.q.a(this.f12137b, this.f12138c);
            } catch (IOException unused) {
                g.this.H();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public class c extends g.k0.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f12140b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f12141c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Object[] objArr, int i2, List list) {
            super(str, objArr);
            this.f12140b = i2;
            this.f12141c = list;
        }

        @Override // g.k0.b
        public void b() {
            if (g.this.f12132j.a(this.f12140b, this.f12141c)) {
                try {
                    g.this.q.a(this.f12140b, g.k0.k.b.CANCEL);
                    synchronized (g.this) {
                        g.this.s.remove(Integer.valueOf(this.f12140b));
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public class d extends g.k0.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f12143b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f12144c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f12145d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Object[] objArr, int i2, List list, boolean z) {
            super(str, objArr);
            this.f12143b = i2;
            this.f12144c = list;
            this.f12145d = z;
        }

        @Override // g.k0.b
        public void b() {
            boolean a2 = g.this.f12132j.a(this.f12143b, this.f12144c, this.f12145d);
            if (a2) {
                try {
                    g.this.q.a(this.f12143b, g.k0.k.b.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (a2 || this.f12145d) {
                synchronized (g.this) {
                    g.this.s.remove(Integer.valueOf(this.f12143b));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public class e extends g.k0.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f12147b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ h.c f12148c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f12149d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f12150e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Object[] objArr, int i2, h.c cVar, int i3, boolean z) {
            super(str, objArr);
            this.f12147b = i2;
            this.f12148c = cVar;
            this.f12149d = i3;
            this.f12150e = z;
        }

        @Override // g.k0.b
        public void b() {
            try {
                boolean a2 = g.this.f12132j.a(this.f12147b, this.f12148c, this.f12149d, this.f12150e);
                if (a2) {
                    g.this.q.a(this.f12147b, g.k0.k.b.CANCEL);
                }
                if (a2 || this.f12150e) {
                    synchronized (g.this) {
                        g.this.s.remove(Integer.valueOf(this.f12147b));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public class f extends g.k0.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f12152b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g.k0.k.b f12153c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Object[] objArr, int i2, g.k0.k.b bVar) {
            super(str, objArr);
            this.f12152b = i2;
            this.f12153c = bVar;
        }

        @Override // g.k0.b
        public void b() {
            g.this.f12132j.a(this.f12152b, this.f12153c);
            synchronized (g.this) {
                g.this.s.remove(Integer.valueOf(this.f12152b));
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public static abstract class h {
        public static final h REFUSE_INCOMING_STREAMS = new a();

        /* compiled from: Http2Connection.java */
        /* loaded from: classes.dex */
        class a extends h {
            a() {
            }

            @Override // g.k0.k.g.h
            public void a(g.k0.k.i iVar) throws IOException {
                iVar.a(g.k0.k.b.REFUSED_STREAM);
            }
        }

        public void a(g gVar) {
        }

        public abstract void a(g.k0.k.i iVar) throws IOException;
    }

    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    final class i extends g.k0.b {

        /* renamed from: b  reason: collision with root package name */
        final boolean f12163b;

        /* renamed from: c  reason: collision with root package name */
        final int f12164c;

        /* renamed from: d  reason: collision with root package name */
        final int f12165d;

        i(boolean z, int i2, int i3) {
            super("OkHttp %s ping %08x%08x", g.this.f12126d, Integer.valueOf(i2), Integer.valueOf(i3));
            this.f12163b = z;
            this.f12164c = i2;
            this.f12165d = i3;
        }

        @Override // g.k0.b
        public void b() {
            g.this.a(this.f12163b, this.f12164c, this.f12165d);
        }
    }

    g(C0335g gVar) {
        this.f12132j = gVar.f12160f;
        boolean z = gVar.f12161g;
        this.f12123a = z;
        this.f12124b = gVar.f12159e;
        this.f12128f = z ? 1 : 2;
        if (gVar.f12161g) {
            this.f12128f += 2;
        }
        if (gVar.f12161g) {
            this.n.a(7, 16777216);
        }
        this.f12126d = gVar.f12156b;
        this.f12130h = new ScheduledThreadPoolExecutor(1, g.k0.c.a(g.k0.c.a("OkHttp %s Writer", this.f12126d), false));
        if (gVar.f12162h != 0) {
            ScheduledExecutorService scheduledExecutorService = this.f12130h;
            i iVar = new i(false, 0, 0);
            int i2 = gVar.f12162h;
            scheduledExecutorService.scheduleAtFixedRate(iVar, i2, i2, TimeUnit.MILLISECONDS);
        }
        this.f12131i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), g.k0.c.a(g.k0.c.a("OkHttp %s Push Observer", this.f12126d), true));
        this.o.a(7, a.b.v.f.a.a.USER_MASK);
        this.o.a(5, 16384);
        this.m = this.o.c();
        this.p = gVar.f12155a;
        this.q = new g.k0.k.j(gVar.f12158d, this.f12123a);
        this.r = new j(new g.k0.k.h(gVar.f12157c, this.f12123a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        try {
            a(g.k0.k.b.PROTOCOL_ERROR, g.k0.k.b.PROTOCOL_ERROR);
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[Catch: all -> 0x0075, TryCatch #1 {, blocks: (B:4:0x0006, B:24:0x004f, B:25:0x0055, B:27:0x0059, B:28:0x005e, B:32:0x0067, B:33:0x006e, B:5:0x0007, B:7:0x000e, B:8:0x0013, B:10:0x0017, B:12:0x002b, B:14:0x0033, B:19:0x003d, B:21:0x0043, B:22:0x004c, B:34:0x006f, B:35:0x0074), top: B:39:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private g.k0.k.i c(int r11, java.util.List<g.k0.k.c> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            g.k0.k.j r7 = r10.q
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: all -> 0x0078
            int r0 = r10.f12128f     // Catch: all -> 0x0075
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L_0x0013
            g.k0.k.b r0 = g.k0.k.b.REFUSED_STREAM     // Catch: all -> 0x0075
            r10.a(r0)     // Catch: all -> 0x0075
        L_0x0013:
            boolean r0 = r10.f12129g     // Catch: all -> 0x0075
            if (r0 != 0) goto L_0x006f
            int r8 = r10.f12128f     // Catch: all -> 0x0075
            int r0 = r10.f12128f     // Catch: all -> 0x0075
            int r0 = r0 + 2
            r10.f12128f = r0     // Catch: all -> 0x0075
            g.k0.k.i r9 = new g.k0.k.i     // Catch: all -> 0x0075
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: all -> 0x0075
            if (r13 == 0) goto L_0x003c
            long r0 = r10.m     // Catch: all -> 0x0075
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L_0x003c
            long r0 = r9.f12187b     // Catch: all -> 0x0075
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
            java.util.Map<java.lang.Integer, g.k0.k.i> r0 = r10.f12125c     // Catch: all -> 0x0075
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: all -> 0x0075
            r0.put(r1, r9)     // Catch: all -> 0x0075
        L_0x004c:
            monitor-exit(r10)     // Catch: all -> 0x0075
            if (r11 != 0) goto L_0x0055
            g.k0.k.j r0 = r10.q     // Catch: all -> 0x0078
            r0.a(r6, r8, r11, r12)     // Catch: all -> 0x0078
            goto L_0x005e
        L_0x0055:
            boolean r0 = r10.f12123a     // Catch: all -> 0x0078
            if (r0 != 0) goto L_0x0067
            g.k0.k.j r0 = r10.q     // Catch: all -> 0x0078
            r0.a(r11, r8, r12)     // Catch: all -> 0x0078
        L_0x005e:
            monitor-exit(r7)     // Catch: all -> 0x0078
            if (r13 == 0) goto L_0x0066
            g.k0.k.j r11 = r10.q
            r11.flush()
        L_0x0066:
            return r9
        L_0x0067:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: all -> 0x0078
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch: all -> 0x0078
            throw r11     // Catch: all -> 0x0078
        L_0x006f:
            g.k0.k.a r11 = new g.k0.k.a     // Catch: all -> 0x0075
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
        throw new UnsupportedOperationException("Method not decompiled: g.k0.k.g.c(int, java.util.List, boolean):g.k0.k.i");
    }

    public a0 A() {
        return a0.HTTP_2;
    }

    public synchronized boolean B() {
        return this.f12129g;
    }

    public synchronized int C() {
        return this.o.b(Integer.MAX_VALUE);
    }

    public synchronized int D() {
        return this.f12125c.size();
    }

    public void E() throws IOException {
        a(true);
    }

    void F() throws InterruptedException {
        a(false, 1330343787, -257978967);
        z();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a(g.k0.k.b.NO_ERROR, g.k0.k.b.CANCEL);
    }

    synchronized g.k0.k.i d(int i2) {
        return this.f12125c.get(Integer.valueOf(i2));
    }

    boolean e(int i2) {
        return i2 != 0 && (i2 & 1) == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized g.k0.k.i f(int i2) {
        g.k0.k.i remove;
        remove = this.f12125c.remove(Integer.valueOf(i2));
        notifyAll();
        return remove;
    }

    public void flush() throws IOException {
        this.q.flush();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void j(long j2) {
        this.l += j2;
        if (this.l >= this.n.c() / 2) {
            a(0, this.l);
            this.l = 0L;
        }
    }

    synchronized void z() throws InterruptedException {
        while (this.f12133k) {
            wait();
        }
    }

    public g.k0.k.i b(int i2, List<g.k0.k.c> list, boolean z) throws IOException {
        if (!this.f12123a) {
            return c(i2, list, z);
        }
        throw new IllegalStateException("Client cannot push requests.");
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: g.k0.k.g$g  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0335g {

        /* renamed from: a  reason: collision with root package name */
        Socket f12155a;

        /* renamed from: b  reason: collision with root package name */
        String f12156b;

        /* renamed from: c  reason: collision with root package name */
        h.e f12157c;

        /* renamed from: d  reason: collision with root package name */
        h.d f12158d;

        /* renamed from: e  reason: collision with root package name */
        h f12159e = h.REFUSE_INCOMING_STREAMS;

        /* renamed from: f  reason: collision with root package name */
        l f12160f = l.CANCEL;

        /* renamed from: g  reason: collision with root package name */
        boolean f12161g;

        /* renamed from: h  reason: collision with root package name */
        int f12162h;

        public C0335g(boolean z) {
            this.f12161g = z;
        }

        public C0335g a(Socket socket) throws IOException {
            return a(socket, ((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), p.a(p.b(socket)), p.a(p.a(socket)));
        }

        public C0335g a(Socket socket, String str, h.e eVar, h.d dVar) {
            this.f12155a = socket;
            this.f12156b = str;
            this.f12157c = eVar;
            this.f12158d = dVar;
            return this;
        }

        public C0335g a(h hVar) {
            this.f12159e = hVar;
            return this;
        }

        public C0335g a(l lVar) {
            this.f12160f = lVar;
            return this;
        }

        public C0335g a(int i2) {
            this.f12162h = i2;
            return this;
        }

        public g a() {
            return new g(this);
        }
    }

    public g.k0.k.i a(List<g.k0.k.c> list, boolean z) throws IOException {
        return c(0, list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2, boolean z, List<g.k0.k.c> list) throws IOException {
        this.q.b(z, i2, list);
    }

    public void a(int i2, boolean z, h.c cVar, long j2) throws IOException {
        int min;
        long j3;
        if (j2 == 0) {
            this.q.a(z, i2, cVar, 0);
            return;
        }
        while (j2 > 0) {
            synchronized (this) {
                while (this.m <= 0) {
                    try {
                        if (this.f12125c.containsKey(Integer.valueOf(i2))) {
                            wait();
                        } else {
                            throw new IOException("stream closed");
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                min = Math.min((int) Math.min(j2, this.m), this.q.A());
                j3 = min;
                this.m -= j3;
            }
            j2 -= j3;
            this.q.a(z && j2 == 0, i2, cVar, min);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i2, g.k0.k.b bVar) throws IOException {
        this.q.a(i2, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* loaded from: classes.dex */
    public class j extends g.k0.b implements h.b {

        /* renamed from: b  reason: collision with root package name */
        final g.k0.k.h f12167b;

        /* compiled from: Http2Connection.java */
        /* loaded from: classes.dex */
        class a extends g.k0.b {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ g.k0.k.i f12169b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, Object[] objArr, g.k0.k.i iVar) {
                super(str, objArr);
                this.f12169b = iVar;
            }

            @Override // g.k0.b
            public void b() {
                try {
                    g.this.f12124b.a(this.f12169b);
                } catch (IOException e2) {
                    g.k0.m.f d2 = g.k0.m.f.d();
                    d2.a(4, "Http2Connection.Listener failure for " + g.this.f12126d, e2);
                    try {
                        this.f12169b.a(g.k0.k.b.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        /* compiled from: Http2Connection.java */
        /* loaded from: classes.dex */
        class b extends g.k0.b {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f12171b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ m f12172c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(String str, Object[] objArr, boolean z, m mVar) {
                super(str, objArr);
                this.f12171b = z;
                this.f12172c = mVar;
            }

            @Override // g.k0.b
            public void b() {
                j.this.b(this.f12171b, this.f12172c);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Http2Connection.java */
        /* loaded from: classes.dex */
        public class c extends g.k0.b {
            c(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // g.k0.b
            public void b() {
                g gVar = g.this;
                gVar.f12124b.a(gVar);
            }
        }

        j(g.k0.k.h hVar) {
            super("OkHttp %s", g.this.f12126d);
            this.f12167b = hVar;
        }

        @Override // g.k0.k.h.b
        public void a() {
        }

        @Override // g.k0.k.h.b
        public void a(int i2, int i3, int i4, boolean z) {
        }

        @Override // g.k0.k.h.b
        public void a(int i2, String str, h.f fVar, String str2, int i3, long j2) {
        }

        @Override // g.k0.k.h.b
        public void a(boolean z, int i2, h.e eVar, int i3) throws IOException {
            if (g.this.e(i2)) {
                g.this.a(i2, eVar, i3, z);
                return;
            }
            g.k0.k.i d2 = g.this.d(i2);
            if (d2 == null) {
                g.this.c(i2, g.k0.k.b.PROTOCOL_ERROR);
                long j2 = i3;
                g.this.j(j2);
                eVar.skip(j2);
                return;
            }
            d2.a(eVar, i3);
            if (z) {
                d2.k();
            }
        }

        @Override // g.k0.b
        protected void b() {
            Throwable th;
            g.k0.k.b bVar;
            g gVar;
            g.k0.k.b bVar2 = g.k0.k.b.INTERNAL_ERROR;
            try {
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                try {
                    this.f12167b.a(this);
                    while (this.f12167b.a(false, (h.b) this)) {
                    }
                    bVar = g.k0.k.b.NO_ERROR;
                } catch (IOException unused) {
                }
                try {
                    bVar2 = g.k0.k.b.CANCEL;
                    gVar = g.this;
                } catch (IOException unused2) {
                    bVar = g.k0.k.b.PROTOCOL_ERROR;
                    bVar2 = g.k0.k.b.PROTOCOL_ERROR;
                    gVar = g.this;
                    gVar.a(bVar, bVar2);
                    g.k0.c.a(this.f12167b);
                }
            } catch (IOException unused3) {
            } catch (Throwable th3) {
                th = th3;
                bVar = bVar2;
                try {
                    g.this.a(bVar, bVar2);
                } catch (IOException unused4) {
                }
                g.k0.c.a(this.f12167b);
                throw th;
            }
            gVar.a(bVar, bVar2);
            g.k0.c.a(this.f12167b);
        }

        @Override // g.k0.k.h.b
        public void a(boolean z, int i2, int i3, List<g.k0.k.c> list) {
            if (g.this.e(i2)) {
                g.this.a(i2, list, z);
                return;
            }
            synchronized (g.this) {
                g.k0.k.i d2 = g.this.d(i2);
                if (d2 != null) {
                    d2.a(list);
                    if (z) {
                        d2.k();
                    }
                } else if (!g.this.f12129g) {
                    if (i2 > g.this.f12127e) {
                        if (i2 % 2 != g.this.f12128f % 2) {
                            g.k0.k.i iVar = new g.k0.k.i(i2, g.this, false, z, g.k0.c.b(list));
                            g.this.f12127e = i2;
                            g.this.f12125c.put(Integer.valueOf(i2), iVar);
                            g.u.execute(new a("OkHttp %s stream %d", new Object[]{g.this.f12126d, Integer.valueOf(i2)}, iVar));
                        }
                    }
                }
            }
        }

        void b(boolean z, m mVar) {
            g.k0.k.i[] iVarArr;
            long j2;
            synchronized (g.this.q) {
                synchronized (g.this) {
                    int c2 = g.this.o.c();
                    if (z) {
                        g.this.o.a();
                    }
                    g.this.o.a(mVar);
                    int c3 = g.this.o.c();
                    iVarArr = null;
                    if (c3 == -1 || c3 == c2) {
                        j2 = 0;
                    } else {
                        j2 = c3 - c2;
                        if (!g.this.f12125c.isEmpty()) {
                            iVarArr = (g.k0.k.i[]) g.this.f12125c.values().toArray(new g.k0.k.i[g.this.f12125c.size()]);
                        }
                    }
                }
                try {
                    g.this.q.a(g.this.o);
                } catch (IOException unused) {
                    g.this.H();
                }
            }
            if (iVarArr != null) {
                for (g.k0.k.i iVar : iVarArr) {
                    synchronized (iVar) {
                        iVar.a(j2);
                    }
                }
            }
            g.u.execute(new c("OkHttp %s settings", g.this.f12126d));
        }

        @Override // g.k0.k.h.b
        public void a(int i2, g.k0.k.b bVar) {
            if (g.this.e(i2)) {
                g.this.a(i2, bVar);
                return;
            }
            g.k0.k.i f2 = g.this.f(i2);
            if (f2 != null) {
                f2.c(bVar);
            }
        }

        @Override // g.k0.k.h.b
        public void a(boolean z, m mVar) {
            try {
                g.this.f12130h.execute(new b("OkHttp %s ACK Settings", new Object[]{g.this.f12126d}, z, mVar));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // g.k0.k.h.b
        public void a(boolean z, int i2, int i3) {
            if (z) {
                synchronized (g.this) {
                    g.this.f12133k = false;
                    g.this.notifyAll();
                }
                return;
            }
            try {
                g.this.f12130h.execute(new i(true, i2, i3));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // g.k0.k.h.b
        public void a(int i2, g.k0.k.b bVar, h.f fVar) {
            g.k0.k.i[] iVarArr;
            fVar.j();
            synchronized (g.this) {
                iVarArr = (g.k0.k.i[]) g.this.f12125c.values().toArray(new g.k0.k.i[g.this.f12125c.size()]);
                g.this.f12129g = true;
            }
            for (g.k0.k.i iVar : iVarArr) {
                if (iVar.e() > i2 && iVar.h()) {
                    iVar.c(g.k0.k.b.REFUSED_STREAM);
                    g.this.f(iVar.e());
                }
            }
        }

        @Override // g.k0.k.h.b
        public void a(int i2, long j2) {
            if (i2 == 0) {
                synchronized (g.this) {
                    g.this.m += j2;
                    g.this.notifyAll();
                }
                return;
            }
            g.k0.k.i d2 = g.this.d(i2);
            if (d2 != null) {
                synchronized (d2) {
                    d2.a(j2);
                }
            }
        }

        @Override // g.k0.k.h.b
        public void a(int i2, int i3, List<g.k0.k.c> list) {
            g.this.a(i3, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2, long j2) {
        try {
            this.f12130h.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.f12126d, Integer.valueOf(i2)}, i2, j2));
        } catch (RejectedExecutionException unused) {
        }
    }

    void a(boolean z, int i2, int i3) {
        boolean z2;
        if (!z) {
            synchronized (this) {
                z2 = this.f12133k;
                this.f12133k = true;
            }
            if (z2) {
                H();
                return;
            }
        }
        try {
            this.q.a(z, i2, i3);
        } catch (IOException unused) {
            H();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int i2, g.k0.k.b bVar) {
        try {
            this.f12130h.execute(new a("OkHttp %s stream %d", new Object[]{this.f12126d, Integer.valueOf(i2)}, i2, bVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void a(g.k0.k.b bVar) throws IOException {
        synchronized (this.q) {
            synchronized (this) {
                if (!this.f12129g) {
                    this.f12129g = true;
                    this.q.a(this.f12127e, bVar, g.k0.c.EMPTY_BYTE_ARRAY);
                }
            }
        }
    }

    void a(g.k0.k.b bVar, g.k0.k.b bVar2) throws IOException {
        IOException e2;
        g.k0.k.i[] iVarArr = null;
        try {
            a(bVar);
            e2 = null;
        } catch (IOException e3) {
            e2 = e3;
        }
        synchronized (this) {
            if (!this.f12125c.isEmpty()) {
                iVarArr = (g.k0.k.i[]) this.f12125c.values().toArray(new g.k0.k.i[this.f12125c.size()]);
                this.f12125c.clear();
            }
        }
        if (iVarArr != null) {
            for (g.k0.k.i iVar : iVarArr) {
                try {
                    iVar.a(bVar2);
                } catch (IOException e4) {
                    e2 = e4;
                    if (e2 != null) {
                    }
                }
            }
        }
        try {
            this.q.close();
        } catch (IOException e5) {
            e2 = e5;
            if (e2 == null) {
            }
        }
        try {
            this.p.close();
        } catch (IOException e6) {
            e2 = e6;
        }
        this.f12130h.shutdown();
        this.f12131i.shutdown();
        if (e2 != null) {
            throw e2;
        }
    }

    void a(boolean z) throws IOException {
        if (z) {
            this.q.z();
            this.q.b(this.n);
            int c2 = this.n.c();
            if (c2 != 65535) {
                this.q.a(0, c2 - a.b.v.f.a.a.USER_MASK);
            }
        }
        new Thread(this.r).start();
    }

    public void a(m mVar) throws IOException {
        synchronized (this.q) {
            synchronized (this) {
                if (!this.f12129g) {
                    this.n.a(mVar);
                } else {
                    throw new g.k0.k.a();
                }
            }
            this.q.b(mVar);
        }
    }

    void a(int i2, List<g.k0.k.c> list) {
        synchronized (this) {
            if (this.s.contains(Integer.valueOf(i2))) {
                c(i2, g.k0.k.b.PROTOCOL_ERROR);
                return;
            }
            this.s.add(Integer.valueOf(i2));
            try {
                a(new c("OkHttp %s Push Request[%s]", new Object[]{this.f12126d, Integer.valueOf(i2)}, i2, list));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    void a(int i2, List<g.k0.k.c> list, boolean z) {
        try {
            a(new d("OkHttp %s Push Headers[%s]", new Object[]{this.f12126d, Integer.valueOf(i2)}, i2, list, z));
        } catch (RejectedExecutionException unused) {
        }
    }

    void a(int i2, h.e eVar, int i3, boolean z) throws IOException {
        h.c cVar = new h.c();
        long j2 = i3;
        eVar.i(j2);
        eVar.c(cVar, j2);
        if (cVar.A() == j2) {
            a(new e("OkHttp %s Push Data[%s]", new Object[]{this.f12126d, Integer.valueOf(i2)}, i2, cVar, i3, z));
            return;
        }
        throw new IOException(cVar.A() + " != " + i3);
    }

    void a(int i2, g.k0.k.b bVar) {
        a(new f("OkHttp %s Push Reset[%s]", new Object[]{this.f12126d, Integer.valueOf(i2)}, i2, bVar));
    }

    private synchronized void a(g.k0.b bVar) {
        if (!B()) {
            this.f12131i.execute(bVar);
        }
    }
}
