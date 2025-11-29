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
import okhttp3.internal.C7516c;
import okhttp3.internal.NamedRunnable;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.p352f.Platform;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.C7593c;
import okio.Okio;

/* renamed from: okhttp3.internal.http2.e */
/* loaded from: classes2.dex */
public final class Http2Connection implements Closeable {

    /* renamed from: a */
    static final int f37014a = 16777216;

    /* renamed from: s */
    static final /* synthetic */ boolean f37015s = !Http2Connection.class.desiredAssertionStatus();

    /* renamed from: t */
    private static final ExecutorService f37016t = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C7516c.m1631a("OkHttp Http2Connection", true));

    /* renamed from: b */
    final boolean f37017b;

    /* renamed from: c */
    final AbstractC7548b f37018c;

    /* renamed from: e */
    final String f37020e;

    /* renamed from: f */
    int f37021f;

    /* renamed from: g */
    int f37022g;

    /* renamed from: h */
    boolean f37023h;

    /* renamed from: i */
    final PushObserver f37024i;

    /* renamed from: k */
    long f37026k;

    /* renamed from: o */
    final Socket f37030o;

    /* renamed from: p */
    final Http2Writer f37031p;

    /* renamed from: q */
    final C7551d f37032q;

    /* renamed from: u */
    private final ScheduledExecutorService f37034u;

    /* renamed from: v */
    private final ExecutorService f37035v;

    /* renamed from: w */
    private boolean f37036w;

    /* renamed from: d */
    final Map<Integer, Http2Stream> f37019d = new LinkedHashMap();

    /* renamed from: j */
    long f37025j = 0;

    /* renamed from: l */
    Settings f37027l = new Settings();

    /* renamed from: m */
    final Settings f37028m = new Settings();

    /* renamed from: n */
    boolean f37029n = false;

    /* renamed from: r */
    final Set<Integer> f37033r = new LinkedHashSet();

    /* compiled from: Http2Connection.java */
    /* renamed from: okhttp3.internal.http2.e$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7548b {

        /* renamed from: f */
        public static final AbstractC7548b f37066f = new AbstractC7548b() { // from class: okhttp3.internal.http2.e.b.1
            @Override // okhttp3.internal.http2.Http2Connection.AbstractC7548b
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

    Http2Connection(C7547a aVar) {
        this.f37024i = aVar.f37063f;
        this.f37017b = aVar.f37064g;
        this.f37018c = aVar.f37062e;
        this.f37022g = aVar.f37064g ? 1 : 2;
        if (aVar.f37064g) {
            this.f37022g += 2;
        }
        if (aVar.f37064g) {
            this.f37027l.m1248a(7, 16777216);
        }
        this.f37020e = aVar.f37059b;
        this.f37034u = new ScheduledThreadPoolExecutor(1, C7516c.m1631a(C7516c.m1630a("OkHttp %s Writer", this.f37020e), false));
        if (aVar.f37065h != 0) {
            this.f37034u.scheduleAtFixedRate(new C7550c(false, 0, 0), aVar.f37065h, aVar.f37065h, TimeUnit.MILLISECONDS);
        }
        this.f37035v = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C7516c.m1631a(C7516c.m1630a("OkHttp %s Push Observer", this.f37020e), true));
        this.f37028m.m1248a(7, 65535);
        this.f37028m.m1248a(5, 16384);
        this.f37026k = this.f37028m.m1241d();
        this.f37030o = aVar.f37058a;
        this.f37031p = new Http2Writer(aVar.f37061d, this.f37017b);
        this.f37032q = new C7551d(new Http2Reader(aVar.f37060c, this.f37017b));
    }

    /* renamed from: a */
    public Protocol m1380a() {
        return Protocol.HTTP_2;
    }

    /* renamed from: b */
    public synchronized int m1361b() {
        return this.f37019d.size();
    }

    /* renamed from: a */
    synchronized Http2Stream m1379a(int i) {
        return this.f37019d.get(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized Http2Stream m1360b(int i) {
        Http2Stream remove;
        remove = this.f37019d.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    /* renamed from: c */
    public synchronized int m1356c() {
        return this.f37028m.m1242c(Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m1371a(long j) {
        this.f37025j += j;
        if (this.f37025j >= this.f37027l.m1241d() / 2) {
            m1378a(0, this.f37025j);
            this.f37025j = 0L;
        }
    }

    /* renamed from: a */
    public Http2Stream m1376a(int i, List<Header> list, boolean z) throws IOException {
        if (!this.f37017b) {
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
            okhttp3.internal.http2.h r7 = r10.f37031p
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: all -> 0x0078
            int r0 = r10.f37022g     // Catch: all -> 0x0075
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L_0x0013
            okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: all -> 0x0075
            r10.m1368a(r0)     // Catch: all -> 0x0075
        L_0x0013:
            boolean r0 = r10.f37023h     // Catch: all -> 0x0075
            if (r0 != 0) goto L_0x006f
            int r8 = r10.f37022g     // Catch: all -> 0x0075
            int r0 = r10.f37022g     // Catch: all -> 0x0075
            int r0 = r0 + 2
            r10.f37022g = r0     // Catch: all -> 0x0075
            okhttp3.internal.http2.g r9 = new okhttp3.internal.http2.g     // Catch: all -> 0x0075
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: all -> 0x0075
            if (r13 == 0) goto L_0x003c
            long r0 = r10.f37026k     // Catch: all -> 0x0075
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L_0x003c
            long r0 = r9.f37091b     // Catch: all -> 0x0075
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
            java.util.Map<java.lang.Integer, okhttp3.internal.http2.g> r0 = r10.f37019d     // Catch: all -> 0x0075
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: all -> 0x0075
            r0.put(r1, r9)     // Catch: all -> 0x0075
        L_0x004c:
            monitor-exit(r10)     // Catch: all -> 0x0075
            if (r11 != 0) goto L_0x0055
            okhttp3.internal.http2.h r0 = r10.f37031p     // Catch: all -> 0x0078
            r0.m1268a(r6, r8, r11, r12)     // Catch: all -> 0x0078
            goto L_0x005e
        L_0x0055:
            boolean r0 = r10.f37017b     // Catch: all -> 0x0078
            if (r0 != 0) goto L_0x0067
            okhttp3.internal.http2.h r0 = r10.f37031p     // Catch: all -> 0x0078
            r0.m1276a(r11, r8, r12)     // Catch: all -> 0x0078
        L_0x005e:
            monitor-exit(r7)     // Catch: all -> 0x0078
            if (r13 == 0) goto L_0x0066
            okhttp3.internal.http2.h r11 = r10.f37031p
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
        this.f37031p.m1267a(z, i, list);
    }

    /* renamed from: a */
    public void m1372a(int i, boolean z, C7593c cVar, long j) throws IOException {
        int min;
        long j2;
        if (j == 0) {
            this.f37031p.m1266a(z, i, cVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (this.f37026k <= 0) {
                    try {
                        if (this.f37019d.containsKey(Integer.valueOf(i))) {
                            wait();
                        } else {
                            throw new IOException("stream closed");
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                min = Math.min((int) Math.min(j, this.f37026k), this.f37031p.m1261c());
                j2 = min;
                this.f37026k -= j2;
            }
            j -= j2;
            this.f37031p.m1266a(z && j == 0, i, cVar, min);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1375a(final int i, final ErrorCode errorCode) {
        try {
            this.f37034u.execute(new NamedRunnable("OkHttp %s stream %d", new Object[]{this.f37020e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.1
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
        this.f37031p.m1273a(i, errorCode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1378a(final int i, final long j) {
        try {
            this.f37034u.execute(new NamedRunnable("OkHttp Window Update %s stream %d", new Object[]{this.f37020e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.2
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: d */
                public void mo1336d() {
                    try {
                        Http2Connection.this.f37031p.m1275a(i, j);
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
    final class C7550c extends NamedRunnable {

        /* renamed from: a */
        final boolean f37067a;

        /* renamed from: b */
        final int f37068b;

        /* renamed from: d */
        final int f37069d;

        C7550c(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", Http2Connection.this.f37020e, Integer.valueOf(i), Integer.valueOf(i2));
            this.f37067a = z;
            this.f37068b = i;
            this.f37069d = i2;
        }

        @Override // okhttp3.internal.NamedRunnable
        /* renamed from: d */
        public void mo1336d() {
            Http2Connection.this.m1362a(this.f37067a, this.f37068b, this.f37069d);
        }
    }

    /* renamed from: a */
    void m1362a(boolean z, int i, int i2) {
        boolean z2;
        if (!z) {
            synchronized (this) {
                z2 = this.f37036w;
                this.f37036w = true;
            }
            if (z2) {
                m1346j();
                return;
            }
        }
        try {
            this.f37031p.m1269a(z, i, i2);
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
        while (this.f37036w) {
            wait();
        }
    }

    /* renamed from: f */
    public void m1350f() throws IOException {
        this.f37031p.m1265b();
    }

    /* renamed from: a */
    public void m1368a(ErrorCode errorCode) throws IOException {
        synchronized (this.f37031p) {
            synchronized (this) {
                if (!this.f37023h) {
                    this.f37023h = true;
                    this.f37031p.m1272a(this.f37021f, errorCode, C7516c.f36745a);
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
        if (f37015s || !Thread.holdsLock(this)) {
            Http2Stream[] gVarArr = null;
            try {
                m1368a(errorCode);
                e = null;
            } catch (IOException e2) {
                e = e2;
            }
            synchronized (this) {
                if (!this.f37019d.isEmpty()) {
                    gVarArr = (Http2Stream[]) this.f37019d.values().toArray(new Http2Stream[this.f37019d.size()]);
                    this.f37019d.clear();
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
                this.f37031p.close();
            } catch (IOException e4) {
                e = e4;
                if (e == null) {
                }
            }
            try {
                this.f37030o.close();
            } catch (IOException e5) {
                e = e5;
            }
            this.f37034u.shutdown();
            this.f37035v.shutdown();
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
            this.f37031p.m1279a();
            this.f37031p.m1263b(this.f37027l);
            int d = this.f37027l.m1241d();
            if (d != 65535) {
                this.f37031p.m1275a(0, d - 65535);
            }
        }
        new Thread(this.f37032q).start();
    }

    /* renamed from: a */
    public void m1364a(Settings kVar) throws IOException {
        synchronized (this.f37031p) {
            synchronized (this) {
                if (!this.f37023h) {
                    this.f37027l.m1247a(kVar);
                } else {
                    throw new ConnectionShutdownException();
                }
            }
            this.f37031p.m1263b(kVar);
        }
    }

    /* renamed from: h */
    public synchronized boolean m1348h() {
        return this.f37023h;
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: okhttp3.internal.http2.e$a */
    /* loaded from: classes2.dex */
    public static class C7547a {

        /* renamed from: a */
        Socket f37058a;

        /* renamed from: b */
        String f37059b;

        /* renamed from: c */
        BufferedSource f37060c;

        /* renamed from: d */
        BufferedSink f37061d;

        /* renamed from: e */
        AbstractC7548b f37062e = AbstractC7548b.f37066f;

        /* renamed from: f */
        PushObserver f37063f = PushObserver.f37130a;

        /* renamed from: g */
        boolean f37064g;

        /* renamed from: h */
        int f37065h;

        public C7547a(boolean z) {
            this.f37064g = z;
        }

        /* renamed from: a */
        public C7547a m1343a(Socket socket) throws IOException {
            return m1342a(socket, ((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), Okio.m707a(Okio.m705b(socket)), Okio.m708a(Okio.m710a(socket)));
        }

        /* renamed from: a */
        public C7547a m1342a(Socket socket, String str, BufferedSource eVar, BufferedSink dVar) {
            this.f37058a = socket;
            this.f37059b = str;
            this.f37060c = eVar;
            this.f37061d = dVar;
            return this;
        }

        /* renamed from: a */
        public C7547a m1341a(AbstractC7548b bVar) {
            this.f37062e = bVar;
            return this;
        }

        /* renamed from: a */
        public C7547a m1340a(PushObserver jVar) {
            this.f37063f = jVar;
            return this;
        }

        /* renamed from: a */
        public C7547a m1344a(int i) {
            this.f37065h = i;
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
    public class C7551d extends NamedRunnable implements Http2Reader.AbstractC7556b {

        /* renamed from: a */
        final Http2Reader f37071a;

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC7556b
        /* renamed from: a */
        public void mo1319a() {
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC7556b
        /* renamed from: a */
        public void mo1318a(int i, int i2, int i3, boolean z) {
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC7556b
        /* renamed from: a */
        public void mo1315a(int i, String str, ByteString byteString, String str2, int i2, long j) {
        }

        C7551d(Http2Reader fVar) {
            super("OkHttp %s", Http2Connection.this.f37020e);
            this.f37071a = fVar;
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
                        this.f37071a.m1333a(this);
                        while (this.f37071a.m1329a(false, (Http2Reader.AbstractC7556b) this)) {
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
                C7516c.m1641a(this.f37071a);
            } catch (Throwable th) {
                try {
                    Http2Connection.this.m1367a(errorCode, errorCode2);
                } catch (IOException unused3) {
                }
                C7516c.m1641a(this.f37071a);
                throw th;
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC7556b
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

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC7556b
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
                } else if (!Http2Connection.this.f37023h) {
                    if (i > Http2Connection.this.f37021f) {
                        if (i % 2 != Http2Connection.this.f37022g % 2) {
                            final Http2Stream gVar = new Http2Stream(i, Http2Connection.this, false, z, C7516c.m1613b(list));
                            Http2Connection.this.f37021f = i;
                            Http2Connection.this.f37019d.put(Integer.valueOf(i), gVar);
                            Http2Connection.f37016t.execute(new NamedRunnable("OkHttp %s stream %d", new Object[]{Http2Connection.this.f37020e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.d.1
                                @Override // okhttp3.internal.NamedRunnable
                                /* renamed from: d */
                                public void mo1336d() {
                                    try {
                                        Http2Connection.this.f37018c.mo1338a(gVar);
                                    } catch (IOException e) {
                                        Platform c = Platform.m1446c();
                                        c.mo1462a(4, "Http2Connection.Listener failure for " + Http2Connection.this.f37020e, e);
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

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC7556b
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

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC7556b
        /* renamed from: a */
        public void mo1309a(boolean z, Settings kVar) {
            Http2Stream[] gVarArr;
            long j;
            int i;
            synchronized (Http2Connection.this) {
                int d = Http2Connection.this.f37028m.m1241d();
                if (z) {
                    Http2Connection.this.f37028m.m1250a();
                }
                Http2Connection.this.f37028m.m1247a(kVar);
                m1337a(kVar);
                int d2 = Http2Connection.this.f37028m.m1241d();
                gVarArr = null;
                if (d2 == -1 || d2 == d) {
                    j = 0;
                } else {
                    j = d2 - d;
                    if (!Http2Connection.this.f37029n) {
                        Http2Connection.this.f37029n = true;
                    }
                    if (!Http2Connection.this.f37019d.isEmpty()) {
                        gVarArr = (Http2Stream[]) Http2Connection.this.f37019d.values().toArray(new Http2Stream[Http2Connection.this.f37019d.size()]);
                    }
                }
                Http2Connection.f37016t.execute(new NamedRunnable("OkHttp %s settings", Http2Connection.this.f37020e) { // from class: okhttp3.internal.http2.e.d.2
                    @Override // okhttp3.internal.NamedRunnable
                    /* renamed from: d */
                    public void mo1336d() {
                        Http2Connection.this.f37018c.mo1339a(Http2Connection.this);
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
                Http2Connection.this.f37034u.execute(new NamedRunnable("OkHttp %s ACK Settings", new Object[]{Http2Connection.this.f37020e}) { // from class: okhttp3.internal.http2.e.d.3
                    @Override // okhttp3.internal.NamedRunnable
                    /* renamed from: d */
                    public void mo1336d() {
                        try {
                            Http2Connection.this.f37031p.m1271a(kVar);
                        } catch (IOException unused) {
                            Http2Connection.this.m1346j();
                        }
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC7556b
        /* renamed from: a */
        public void mo1312a(boolean z, int i, int i2) {
            if (z) {
                synchronized (Http2Connection.this) {
                    Http2Connection.this.f37036w = false;
                    Http2Connection.this.notifyAll();
                }
                return;
            }
            try {
                Http2Connection.this.f37034u.execute(new C7550c(true, i, i2));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC7556b
        /* renamed from: a */
        public void mo1313a(int i, ErrorCode errorCode, ByteString byteString) {
            Http2Stream[] gVarArr;
            byteString.size();
            synchronized (Http2Connection.this) {
                gVarArr = (Http2Stream[]) Http2Connection.this.f37019d.values().toArray(new Http2Stream[Http2Connection.this.f37019d.size()]);
                Http2Connection.this.f37023h = true;
            }
            for (Http2Stream gVar : gVarArr) {
                if (gVar.m1308a() > i && gVar.m1297c()) {
                    gVar.m1296c(ErrorCode.REFUSED_STREAM);
                    Http2Connection.this.m1360b(gVar.m1308a());
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC7556b
        /* renamed from: a */
        public void mo1316a(int i, long j) {
            if (i == 0) {
                synchronized (Http2Connection.this) {
                    Http2Connection.this.f37026k += j;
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

        @Override // okhttp3.internal.http2.Http2Reader.AbstractC7556b
        /* renamed from: a */
        public void mo1317a(int i, int i2, List<Header> list) {
            Http2Connection.this.m1377a(i2, list);
        }
    }

    /* renamed from: a */
    void m1377a(final int i, final List<Header> list) {
        synchronized (this) {
            if (this.f37033r.contains(Integer.valueOf(i))) {
                m1375a(i, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.f37033r.add(Integer.valueOf(i));
            try {
                m1369a(new NamedRunnable("OkHttp %s Push Request[%s]", new Object[]{this.f37020e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.3
                    @Override // okhttp3.internal.NamedRunnable
                    /* renamed from: d */
                    public void mo1336d() {
                        if (Http2Connection.this.f37024i.mo1254a(i, list)) {
                            try {
                                Http2Connection.this.f37031p.m1273a(i, ErrorCode.CANCEL);
                                synchronized (Http2Connection.this) {
                                    Http2Connection.this.f37033r.remove(Integer.valueOf(i));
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
            m1369a(new NamedRunnable("OkHttp %s Push Headers[%s]", new Object[]{this.f37020e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.4
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: d */
                public void mo1336d() {
                    boolean a = Http2Connection.this.f37024i.mo1253a(i, list, z);
                    if (a) {
                        try {
                            Http2Connection.this.f37031p.m1273a(i, ErrorCode.CANCEL);
                        } catch (IOException unused) {
                            return;
                        }
                    }
                    if (a || z) {
                        synchronized (Http2Connection.this) {
                            Http2Connection.this.f37033r.remove(Integer.valueOf(i));
                        }
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* renamed from: a */
    void m1374a(final int i, BufferedSource eVar, final int i2, final boolean z) throws IOException {
        final C7593c cVar = new C7593c();
        long j = i2;
        eVar.mo668a(j);
        eVar.mo613a(cVar, j);
        if (cVar.m777b() == j) {
            m1369a(new NamedRunnable("OkHttp %s Push Data[%s]", new Object[]{this.f37020e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.5
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: d */
                public void mo1336d() {
                    try {
                        boolean a = Http2Connection.this.f37024i.mo1251a(i, cVar, i2, z);
                        if (a) {
                            Http2Connection.this.f37031p.m1273a(i, ErrorCode.CANCEL);
                        }
                        if (a || z) {
                            synchronized (Http2Connection.this) {
                                Http2Connection.this.f37033r.remove(Integer.valueOf(i));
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
        m1369a(new NamedRunnable("OkHttp %s Push Reset[%s]", new Object[]{this.f37020e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.6
            @Override // okhttp3.internal.NamedRunnable
            /* renamed from: d */
            public void mo1336d() {
                Http2Connection.this.f37024i.mo1252a(i, errorCode);
                synchronized (Http2Connection.this) {
                    Http2Connection.this.f37033r.remove(Integer.valueOf(i));
                }
            }
        });
    }

    /* renamed from: a */
    private synchronized void m1369a(NamedRunnable bVar) {
        if (!m1348h()) {
            this.f37035v.execute(bVar);
        }
    }
}
