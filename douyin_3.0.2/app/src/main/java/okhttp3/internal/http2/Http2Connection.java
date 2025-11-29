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
import okhttp3.internal.C6448c;
import okhttp3.internal.NamedRunnable;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.p325f.Platform;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.C6525c;
import okio.Okio;

/* renamed from: okhttp3.internal.http2.e */
/* loaded from: classes2.dex */
public final class Http2Connection implements Closeable {

    /* renamed from: a */
    static final int f33496a = 16777216;

    /* renamed from: s */
    static final /* synthetic */ boolean f33497s = !Http2Connection.class.desiredAssertionStatus();

    /* renamed from: t */
    private static final ExecutorService f33498t = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C6448c.m1631a("OkHttp Http2Connection", true));

    /* renamed from: b */
    final boolean f33499b;

    /* renamed from: c */
    final AbstractC6480b f33500c;

    /* renamed from: e */
    final String f33502e;

    /* renamed from: f */
    int f33503f;

    /* renamed from: g */
    int f33504g;

    /* renamed from: h */
    boolean f33505h;

    /* renamed from: i */
    final PushObserver f33506i;

    /* renamed from: k */
    long f33508k;

    /* renamed from: o */
    final Socket f33512o;

    /* renamed from: p */
    final Http2Writer f33513p;

    /* renamed from: q */
    final C6483d f33514q;

    /* renamed from: u */
    private final ScheduledExecutorService f33516u;

    /* renamed from: v */
    private final ExecutorService f33517v;

    /* renamed from: w */
    private boolean f33518w;

    /* renamed from: d */
    final Map<Integer, Http2Stream> f33501d = new LinkedHashMap();

    /* renamed from: j */
    long f33507j = 0;

    /* renamed from: l */
    Settings f33509l = new Settings();

    /* renamed from: m */
    final Settings f33510m = new Settings();

    /* renamed from: n */
    boolean f33511n = false;

    /* renamed from: r */
    final Set<Integer> f33515r = new LinkedHashSet();

    /* compiled from: Http2Connection.java */
    /* renamed from: okhttp3.internal.http2.e$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6480b {

        /* renamed from: f */
        public static final AbstractC6480b f33548f = new AbstractC6480b() { // from class: okhttp3.internal.http2.e.b.1
            @Override // okhttp3.internal.http2.Http2Connection.AbstractC6480b
            /* renamed from: a */
            public void mo1338a(Http2Stream gVar) throws IOException {
                gVar.m1304a(ErrorCode.REFUSED_STREAM);
            }
        };

        /* renamed from: a */
        public void mo1339a(Http2Connection eVar) {
        }

        /* renamed from: a */
        public abstract void mo1338a(Http2Stream gVar) throws IOException;
    }

    /* renamed from: c */
    boolean m1355c(int i) {
        return i != 0 && (i & 1) == 0;
    }

    Http2Connection(C6479a aVar) {
        this.f33506i = aVar.f33545f;
        this.f33499b = aVar.f33546g;
        this.f33500c = aVar.f33544e;
        this.f33504g = aVar.f33546g ? 1 : 2;
        if (aVar.f33546g) {
            this.f33504g += 2;
        }
        if (aVar.f33546g) {
            this.f33509l.m1248a(7, 16777216);
        }
        this.f33502e = aVar.f33541b;
        this.f33516u = new ScheduledThreadPoolExecutor(1, C6448c.m1631a(C6448c.m1630a("OkHttp %s Writer", this.f33502e), false));
        if (aVar.f33547h != 0) {
            this.f33516u.scheduleAtFixedRate(new C6482c(false, 0, 0), aVar.f33547h, aVar.f33547h, TimeUnit.MILLISECONDS);
        }
        this.f33517v = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C6448c.m1631a(C6448c.m1630a("OkHttp %s Push Observer", this.f33502e), true));
        this.f33510m.m1248a(7, 65535);
        this.f33510m.m1248a(5, 16384);
        this.f33508k = this.f33510m.m1241d();
        this.f33512o = aVar.f33540a;
        this.f33513p = new Http2Writer(aVar.f33543d, this.f33499b);
        this.f33514q = new C6483d(new Http2Reader(aVar.f33542c, this.f33499b));
    }

    /* renamed from: a */
    public Protocol m1380a() {
        return Protocol.HTTP_2;
    }

    /* renamed from: b */
    public synchronized int m1361b() {
        return this.f33501d.size();
    }

    /* renamed from: a */
    synchronized Http2Stream m1379a(int i) {
        return this.f33501d.get(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized Http2Stream m1360b(int i) {
        Http2Stream remove;
        remove = this.f33501d.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    /* renamed from: c */
    public synchronized int m1356c() {
        return this.f33510m.m1242c(Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m1371a(long j) {
        this.f33507j += j;
        if (this.f33507j >= this.f33509l.m1241d() / 2) {
            m1378a(0, this.f33507j);
            this.f33507j = 0L;
        }
    }

    /* renamed from: a */
    public Http2Stream m1376a(int i, List<Header> list, boolean z) throws IOException {
        if (!this.f33499b) {
            return m1354c(i, list, z);
        }
        throw new IllegalStateException("Client cannot push requests.");
    }

    /* renamed from: a */
    public Http2Stream m1370a(List<Header> list, boolean z) throws IOException {
        return m1354c(0, list, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[Catch: all -> 0x0075, TryCatch #1 {, blocks: (B:4:0x0006, B:24:0x004f, B:25:0x0055, B:27:0x0059, B:28:0x005e, B:32:0x0067, B:33:0x006e, B:5:0x0007, B:7:0x000e, B:8:0x0013, B:10:0x0017, B:12:0x002b, B:14:0x0033, B:19:0x003d, B:21:0x0043, B:22:0x004c, B:34:0x006f, B:35:0x0074), top: B:39:0x0006 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private okhttp3.internal.http2.Http2Stream m1354c(int r11, java.util.List<okhttp3.internal.http2.Header> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            okhttp3.internal.http2.h r7 = r10.f33513p
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: all -> 0x0078
            int r0 = r10.f33504g     // Catch: all -> 0x0075
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L_0x0013
            okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: all -> 0x0075
            r10.m1368a(r0)     // Catch: all -> 0x0075
        L_0x0013:
            boolean r0 = r10.f33505h     // Catch: all -> 0x0075
            if (r0 != 0) goto L_0x006f
            int r8 = r10.f33504g     // Catch: all -> 0x0075
            int r0 = r10.f33504g     // Catch: all -> 0x0075
            int r0 = r0 + 2
            r10.f33504g = r0     // Catch: all -> 0x0075
            okhttp3.internal.http2.g r9 = new okhttp3.internal.http2.g     // Catch: all -> 0x0075
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: all -> 0x0075
            if (r13 == 0) goto L_0x003c
            long r0 = r10.f33508k     // Catch: all -> 0x0075
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L_0x003c
            long r0 = r9.f33573b     // Catch: all -> 0x0075
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r13 = 0
            goto L_0x003d
        L_0x003c:
            r13 = 1
        L_0x003d:
            boolean r0 = r9.m1300b()     // Catch: all -> 0x0075
            if (r0 == 0) goto L_0x004c
            java.util.Map<java.lang.Integer, okhttp3.internal.http2.g> r0 = r10.f33501d     // Catch: all -> 0x0075
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: all -> 0x0075
            r0.put(r1, r9)     // Catch: all -> 0x0075
        L_0x004c:
            monitor-exit(r10)     // Catch: all -> 0x0075
            if (r11 != 0) goto L_0x0055
            okhttp3.internal.http2.h r0 = r10.f33513p     // Catch: all -> 0x0078
            r0.m1268a(r6, r8, r11, r12)     // Catch: all -> 0x0078
            goto L_0x005e
        L_0x0055:
            boolean r0 = r10.f33499b     // Catch: all -> 0x0078
            if (r0 != 0) goto L_0x0067
            okhttp3.internal.http2.h r0 = r10.f33513p     // Catch: all -> 0x0078
            r0.m1276a(r11, r8, r12)     // Catch: all -> 0x0078
        L_0x005e:
            monitor-exit(r7)     // Catch: all -> 0x0078
            if (r13 == 0) goto L_0x0066
            okhttp3.internal.http2.h r11 = r10.f33513p
            r11.m1265b()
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
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.m1354c(int, java.util.List, boolean):okhttp3.internal.http2.g");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1373a(int i, boolean z, List<Header> list) throws IOException {
        this.f33513p.m1267a(z, i, list);
    }

    /* renamed from: a */
    public void m1372a(int i, boolean z, C6525c cVar, long j) throws IOException {
        int min;
        long j2;
        if (j == 0) {
            this.f33513p.m1266a(z, i, cVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (this.f33508k <= 0) {
                    try {
                        if (this.f33501d.containsKey(Integer.valueOf(i))) {
                            wait();
                        } else {
                            throw new IOException("stream closed");
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                min = Math.min((int) Math.min(j, this.f33508k), this.f33513p.m1261c());
                j2 = min;
                this.f33508k -= j2;
            }
            j -= j2;
            this.f33513p.m1266a(z && j == 0, i, cVar, min);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1375a(final int i, final ErrorCode errorCode) {
        try {
            this.f33516u.execute(new NamedRunnable("OkHttp %s stream %d", new Object[]{this.f33502e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.1
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: d */
                public void mo1336d() {
                    try {
                        Http2Connection.this.m1358b(i, errorCode);
                    } catch (IOException unused) {
                        Http2Connection.this.m1346j();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1358b(int i, ErrorCode errorCode) throws IOException {
        this.f33513p.m1273a(i, errorCode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1378a(final int i, final long j) {
        try {
            this.f33516u.execute(new NamedRunnable("OkHttp Window Update %s stream %d", new Object[]{this.f33502e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.2
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: d */
                public void mo1336d() {
                    try {
                        Http2Connection.this.f33513p.m1275a(i, j);
                    } catch (IOException unused) {
                        Http2Connection.this.m1346j();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: okhttp3.internal.http2.e$c */
    /* loaded from: classes2.dex */
    final class C6482c extends NamedRunnable {

        /* renamed from: a */
        final boolean f33549a;

        /* renamed from: b */
        final int f33550b;

        /* renamed from: d */
        final int f33551d;

        C6482c(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", Http2Connection.this.f33502e, Integer.valueOf(i), Integer.valueOf(i2));
            this.f33549a = z;
            this.f33550b = i;
            this.f33551d = i2;
        }

        @Override // okhttp3.internal.NamedRunnable
        /* renamed from: d */
        public void mo1336d() {
            Http2Connection.this.m1362a(this.f33549a, this.f33550b, this.f33551d);
        }
    }

    /* renamed from: a */
    void m1362a(boolean z, int i, int i2) {
        boolean z2;
        if (!z) {
            synchronized (this) {
                z2 = this.f33518w;
                this.f33518w = true;
            }
            if (z2) {
                m1346j();
                return;
            }
        }
        try {
            this.f33513p.m1269a(z, i, i2);
        } catch (IOException unused) {
            m1346j();
        }
    }

    /* renamed from: d */
    void m1352d() throws InterruptedException {
        m1362a(false, 1330343787, -257978967);
        m1351e();
    }

    /* renamed from: e */
    synchronized void m1351e() throws InterruptedException {
        while (this.f33518w) {
            wait();
        }
    }

    /* renamed from: f */
    public void m1350f() throws IOException {
        this.f33513p.m1265b();
    }

    /* renamed from: a */
    public void m1368a(ErrorCode errorCode) throws IOException {
        synchronized (this.f33513p) {
            synchronized (this) {
                if (!this.f33505h) {
                    this.f33505h = true;
                    this.f33513p.m1272a(this.f33503f, errorCode, C6448c.f33227a);
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m1367a(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    /* renamed from: a */
    void m1367a(ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        IOException e;
        if (f33497s || !Thread.holdsLock(this)) {
            Http2Stream[] gVarArr = null;
            try {
                m1368a(errorCode);
                e = null;
            } catch (IOException e2) {
                e = e2;
            }
            synchronized (this) {
                if (!this.f33501d.isEmpty()) {
                    gVarArr = (Http2Stream[]) this.f33501d.values().toArray(new Http2Stream[this.f33501d.size()]);
                    this.f33501d.clear();
                }
            }
            if (gVarArr != null) {
                for (Http2Stream gVar : gVarArr) {
                    try {
                        gVar.m1304a(errorCode2);
                    } catch (IOException e3) {
                        e = e3;
                        if (e != null) {
                        }
                    }
                }
            }
            try {
                this.f33513p.close();
            } catch (IOException e4) {
                e = e4;
                if (e == null) {
                }
            }
            try {
                this.f33512o.close();
            } catch (IOException e5) {
                e = e5;
            }
            this.f33516u.shutdown();
            this.f33517v.shutdown();
            if (e != null) {
                throw e;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m1346j() {
        try {
            m1367a(ErrorCode.PROTOCOL_ERROR, ErrorCode.PROTOCOL_ERROR);
        } catch (IOException unused) {
        }
    }

    /* renamed from: g */
    public void m1349g() throws IOException {
        m1363a(true);
    }

    /* renamed from: a */
    void m1363a(boolean z) throws IOException {
        if (z) {
            this.f33513p.m1279a();
            this.f33513p.m1263b(this.f33509l);
            int d = this.f33509l.m1241d();
            if (d != 65535) {
                this.f33513p.m1275a(0, d - 65535);
            }
        }
        new Thread(this.f33514q).start();
    }

    /* renamed from: a */
    public void m1364a(Settings kVar) throws IOException {
        synchronized (this.f33513p) {
            synchronized (this) {
                if (!this.f33505h) {
                    this.f33509l.m1247a(kVar);
                } else {
                    throw new ConnectionShutdownException();
                }
            }
            this.f33513p.m1263b(kVar);
        }
    }

    /* renamed from: h */
    public synchronized boolean m1348h() {
        return this.f33505h;
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: okhttp3.internal.http2.e$a */
    /* loaded from: classes2.dex */
    public static class C6479a {

        /* renamed from: a */
        Socket f33540a;

        /* renamed from: b */
        String f33541b;

        /* renamed from: c */
        BufferedSource f33542c;

        /* renamed from: d */
        BufferedSink f33543d;

        /* renamed from: e */
        AbstractC6480b f33544e = AbstractC6480b.f33548f;

        /* renamed from: f */
        PushObserver f33545f = PushObserver.f33612a;

        /* renamed from: g */
        boolean f33546g;

        /* renamed from: h */
        int f33547h;

        public C6479a(boolean z) {
            this.f33546g = z;
        }

        /* renamed from: a */
        public C6479a m1343a(Socket socket) throws IOException {
            return m1342a(socket, ((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), Okio.m707a(Okio.m705b(socket)), Okio.m708a(Okio.m710a(socket)));
        }

        /* renamed from: a */
        public C6479a m1342a(Socket socket, String str, BufferedSource eVar, BufferedSink dVar) {
            this.f33540a = socket;
            this.f33541b = str;
            this.f33542c = eVar;
            this.f33543d = dVar;
            return this;
        }

        /* renamed from: a */
        public C6479a m1341a(AbstractC6480b bVar) {
            this.f33544e = bVar;
            return this;
        }

        /* renamed from: a */
        public C6479a m1340a(PushObserver jVar) {
            this.f33545f = jVar;
            return this;
        }

        /* renamed from: a */
        public C6479a m1344a(int i) {
            this.f33547h = i;
            return this;
        }

        /* renamed from: a */
        public Http2Connection m1345a() {
            return new Http2Connection(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* renamed from: okhttp3.internal.http2.e$d */
    /* loaded from: classes2.dex */
    public class C6483d extends NamedRunnable implements Http2Reader.AbstractC6488b {

        /* renamed from: a */
        final Http2Reader f33553a;

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC6488b
        /* renamed from: a */
        public void mo1319a() {
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC6488b
        /* renamed from: a */
        public void mo1318a(int i, int i2, int i3, boolean z) {
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC6488b
        /* renamed from: a */
        public void mo1315a(int i, String str, ByteString byteString, String str2, int i2, long j) {
        }

        C6483d(Http2Reader fVar) {
            super("OkHttp %s", Http2Connection.this.f33502e);
            this.f33553a = fVar;
        }

        @Override // okhttp3.internal.NamedRunnable
        /* renamed from: d */
        protected void mo1336d() {
            Http2Connection eVar;
            ErrorCode errorCode = ErrorCode.INTERNAL_ERROR;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            try {
                try {
                    try {
                        this.f33553a.m1333a(this);
                        while (this.f33553a.m1329a(false, (Http2Reader.AbstractC6488b) this)) {
                        }
                        errorCode = ErrorCode.NO_ERROR;
                        errorCode2 = ErrorCode.CANCEL;
                        eVar = Http2Connection.this;
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    errorCode = ErrorCode.PROTOCOL_ERROR;
                    errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    eVar = Http2Connection.this;
                }
                eVar.m1367a(errorCode, errorCode2);
                C6448c.m1641a(this.f33553a);
            } catch (Throwable th) {
                try {
                    Http2Connection.this.m1367a(errorCode, errorCode2);
                } catch (IOException unused3) {
                }
                C6448c.m1641a(this.f33553a);
                throw th;
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC6488b
        /* renamed from: a */
        public void mo1310a(boolean z, int i, BufferedSource eVar, int i2) throws IOException {
            if (Http2Connection.this.m1355c(i)) {
                Http2Connection.this.m1374a(i, eVar, i2, z);
                return;
            }
            Http2Stream a = Http2Connection.this.m1379a(i);
            if (a == null) {
                Http2Connection.this.m1375a(i, ErrorCode.PROTOCOL_ERROR);
                long j = i2;
                Http2Connection.this.m1371a(j);
                eVar.mo645i(j);
                return;
            }
            a.m1301a(eVar, i2);
            if (z) {
                a.m1287k();
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC6488b
        /* renamed from: a */
        public void mo1311a(boolean z, int i, int i2, List<Header> list) {
            if (Http2Connection.this.m1355c(i)) {
                Http2Connection.this.m1359b(i, list, z);
                return;
            }
            synchronized (Http2Connection.this) {
                Http2Stream a = Http2Connection.this.m1379a(i);
                if (a != null) {
                    a.m1306a(list);
                    if (z) {
                        a.m1287k();
                    }
                } else if (!Http2Connection.this.f33505h) {
                    if (i > Http2Connection.this.f33503f) {
                        if (i % 2 != Http2Connection.this.f33504g % 2) {
                            final Http2Stream gVar = new Http2Stream(i, Http2Connection.this, false, z, C6448c.m1613b(list));
                            Http2Connection.this.f33503f = i;
                            Http2Connection.this.f33501d.put(Integer.valueOf(i), gVar);
                            Http2Connection.f33498t.execute(new NamedRunnable("OkHttp %s stream %d", new Object[]{Http2Connection.this.f33502e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.d.1
                                @Override // okhttp3.internal.NamedRunnable
                                /* renamed from: d */
                                public void mo1336d() {
                                    try {
                                        Http2Connection.this.f33500c.mo1338a(gVar);
                                    } catch (IOException e) {
                                        Platform c = Platform.m1446c();
                                        c.mo1462a(4, "Http2Connection.Listener failure for " + Http2Connection.this.f33502e, e);
                                        try {
                                            gVar.m1304a(ErrorCode.PROTOCOL_ERROR);
                                        } catch (IOException unused) {
                                        }
                                    }
                                }
                            });
                        }
                    }
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC6488b
        /* renamed from: a */
        public void mo1314a(int i, ErrorCode errorCode) {
            if (Http2Connection.this.m1355c(i)) {
                Http2Connection.this.m1353c(i, errorCode);
                return;
            }
            Http2Stream b = Http2Connection.this.m1360b(i);
            if (b != null) {
                b.m1296c(errorCode);
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC6488b
        /* renamed from: a */
        public void mo1309a(boolean z, Settings kVar) {
            Http2Stream[] gVarArr;
            long j;
            int i;
            synchronized (Http2Connection.this) {
                int d = Http2Connection.this.f33510m.m1241d();
                if (z) {
                    Http2Connection.this.f33510m.m1250a();
                }
                Http2Connection.this.f33510m.m1247a(kVar);
                m1337a(kVar);
                int d2 = Http2Connection.this.f33510m.m1241d();
                gVarArr = null;
                if (d2 == -1 || d2 == d) {
                    j = 0;
                } else {
                    j = d2 - d;
                    if (!Http2Connection.this.f33511n) {
                        Http2Connection.this.f33511n = true;
                    }
                    if (!Http2Connection.this.f33501d.isEmpty()) {
                        gVarArr = (Http2Stream[]) Http2Connection.this.f33501d.values().toArray(new Http2Stream[Http2Connection.this.f33501d.size()]);
                    }
                }
                Http2Connection.f33498t.execute(new NamedRunnable("OkHttp %s settings", Http2Connection.this.f33502e) { // from class: okhttp3.internal.http2.e.d.2
                    @Override // okhttp3.internal.NamedRunnable
                    /* renamed from: d */
                    public void mo1336d() {
                        Http2Connection.this.f33500c.mo1339a(Http2Connection.this);
                    }
                });
            }
            if (!(gVarArr == null || j == 0)) {
                for (Http2Stream gVar : gVarArr) {
                    synchronized (gVar) {
                        gVar.m1307a(j);
                    }
                }
            }
        }

        /* renamed from: a */
        private void m1337a(final Settings kVar) {
            try {
                Http2Connection.this.f33516u.execute(new NamedRunnable("OkHttp %s ACK Settings", new Object[]{Http2Connection.this.f33502e}) { // from class: okhttp3.internal.http2.e.d.3
                    @Override // okhttp3.internal.NamedRunnable
                    /* renamed from: d */
                    public void mo1336d() {
                        try {
                            Http2Connection.this.f33513p.m1271a(kVar);
                        } catch (IOException unused) {
                            Http2Connection.this.m1346j();
                        }
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC6488b
        /* renamed from: a */
        public void mo1312a(boolean z, int i, int i2) {
            if (z) {
                synchronized (Http2Connection.this) {
                    Http2Connection.this.f33518w = false;
                    Http2Connection.this.notifyAll();
                }
                return;
            }
            try {
                Http2Connection.this.f33516u.execute(new C6482c(true, i, i2));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC6488b
        /* renamed from: a */
        public void mo1313a(int i, ErrorCode errorCode, ByteString byteString) {
            Http2Stream[] gVarArr;
            byteString.size();
            synchronized (Http2Connection.this) {
                gVarArr = (Http2Stream[]) Http2Connection.this.f33501d.values().toArray(new Http2Stream[Http2Connection.this.f33501d.size()]);
                Http2Connection.this.f33505h = true;
            }
            for (Http2Stream gVar : gVarArr) {
                if (gVar.m1308a() > i && gVar.m1297c()) {
                    gVar.m1296c(ErrorCode.REFUSED_STREAM);
                    Http2Connection.this.m1360b(gVar.m1308a());
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC6488b
        /* renamed from: a */
        public void mo1316a(int i, long j) {
            if (i == 0) {
                synchronized (Http2Connection.this) {
                    Http2Connection.this.f33508k += j;
                    Http2Connection.this.notifyAll();
                }
                return;
            }
            Http2Stream a = Http2Connection.this.m1379a(i);
            if (a != null) {
                synchronized (a) {
                    a.m1307a(j);
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC6488b
        /* renamed from: a */
        public void mo1317a(int i, int i2, List<Header> list) {
            Http2Connection.this.m1377a(i2, list);
        }
    }

    /* renamed from: a */
    void m1377a(final int i, final List<Header> list) {
        synchronized (this) {
            if (this.f33515r.contains(Integer.valueOf(i))) {
                m1375a(i, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.f33515r.add(Integer.valueOf(i));
            try {
                m1369a(new NamedRunnable("OkHttp %s Push Request[%s]", new Object[]{this.f33502e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.3
                    @Override // okhttp3.internal.NamedRunnable
                    /* renamed from: d */
                    public void mo1336d() {
                        if (Http2Connection.this.f33506i.mo1254a(i, list)) {
                            try {
                                Http2Connection.this.f33513p.m1273a(i, ErrorCode.CANCEL);
                                synchronized (Http2Connection.this) {
                                    Http2Connection.this.f33515r.remove(Integer.valueOf(i));
                                }
                            } catch (IOException unused) {
                            }
                        }
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    /* renamed from: b */
    void m1359b(final int i, final List<Header> list, final boolean z) {
        try {
            m1369a(new NamedRunnable("OkHttp %s Push Headers[%s]", new Object[]{this.f33502e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.4
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: d */
                public void mo1336d() {
                    boolean a = Http2Connection.this.f33506i.mo1253a(i, list, z);
                    if (a) {
                        try {
                            Http2Connection.this.f33513p.m1273a(i, ErrorCode.CANCEL);
                        } catch (IOException unused) {
                            return;
                        }
                    }
                    if (a || z) {
                        synchronized (Http2Connection.this) {
                            Http2Connection.this.f33515r.remove(Integer.valueOf(i));
                        }
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* renamed from: a */
    void m1374a(final int i, BufferedSource eVar, final int i2, final boolean z) throws IOException {
        final C6525c cVar = new C6525c();
        long j = i2;
        eVar.mo668a(j);
        eVar.mo613a(cVar, j);
        if (cVar.m777b() == j) {
            m1369a(new NamedRunnable("OkHttp %s Push Data[%s]", new Object[]{this.f33502e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.5
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: d */
                public void mo1336d() {
                    try {
                        boolean a = Http2Connection.this.f33506i.mo1251a(i, cVar, i2, z);
                        if (a) {
                            Http2Connection.this.f33513p.m1273a(i, ErrorCode.CANCEL);
                        }
                        if (a || z) {
                            synchronized (Http2Connection.this) {
                                Http2Connection.this.f33515r.remove(Integer.valueOf(i));
                            }
                        }
                    } catch (IOException unused) {
                    }
                }
            });
            return;
        }
        throw new IOException(cVar.m777b() + " != " + i2);
    }

    /* renamed from: c */
    void m1353c(final int i, final ErrorCode errorCode) {
        m1369a(new NamedRunnable("OkHttp %s Push Reset[%s]", new Object[]{this.f33502e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.6
            @Override // okhttp3.internal.NamedRunnable
            /* renamed from: d */
            public void mo1336d() {
                Http2Connection.this.f33506i.mo1252a(i, errorCode);
                synchronized (Http2Connection.this) {
                    Http2Connection.this.f33515r.remove(Integer.valueOf(i));
                }
            }
        });
    }

    /* renamed from: a */
    private synchronized void m1369a(NamedRunnable bVar) {
        if (!m1348h()) {
            this.f33517v.execute(bVar);
        }
    }
}
