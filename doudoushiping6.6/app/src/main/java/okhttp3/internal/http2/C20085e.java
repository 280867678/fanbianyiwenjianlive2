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
import okhttp3.internal.AbstractRunnableC20010b;
import okhttp3.internal.C20026c;
import okhttp3.internal.http2.C20100f;
import okhttp3.internal.p532g.C20075f;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.ByteString;
import okio.C20173c;
import okio.C20188o;

/* renamed from: okhttp3.internal.http2.e */
/* loaded from: classes3.dex */
public final class C20085e implements Closeable {

    /* renamed from: a */
    static final int f61950a = 16777216;

    /* renamed from: s */
    static final /* synthetic */ boolean f61951s = !C20085e.class.desiredAssertionStatus();

    /* renamed from: t */
    private static final ExecutorService f61952t = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C20026c.m8326a("OkHttp Http2Connection", true));

    /* renamed from: b */
    final boolean f61953b;

    /* renamed from: c */
    final AbstractC20093b f61954c;

    /* renamed from: e */
    final String f61956e;

    /* renamed from: f */
    int f61957f;

    /* renamed from: g */
    int f61958g;

    /* renamed from: h */
    boolean f61959h;

    /* renamed from: i */
    final AbstractC20110j f61960i;

    /* renamed from: k */
    long f61962k;

    /* renamed from: o */
    final Socket f61966o;

    /* renamed from: p */
    final C20107h f61967p;

    /* renamed from: q */
    final C20096d f61968q;

    /* renamed from: u */
    private final ScheduledExecutorService f61970u;

    /* renamed from: v */
    private final ExecutorService f61971v;

    /* renamed from: w */
    private boolean f61972w;

    /* renamed from: d */
    final Map<Integer, C20103g> f61955d = new LinkedHashMap();

    /* renamed from: j */
    long f61961j = 0;

    /* renamed from: l */
    C20112k f61963l = new C20112k();

    /* renamed from: m */
    final C20112k f61964m = new C20112k();

    /* renamed from: n */
    boolean f61965n = false;

    /* renamed from: r */
    final Set<Integer> f61969r = new LinkedHashSet();

    /* renamed from: okhttp3.internal.http2.e$b */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC20093b {

        /* renamed from: f */
        public static final AbstractC20093b f62002f = new AbstractC20093b() { // from class: okhttp3.internal.http2.e.b.1
            @Override // okhttp3.internal.http2.C20085e.AbstractC20093b
            /* renamed from: a */
            public void mo8045a(C20103g gVar) throws IOException {
                gVar.m8011a(ErrorCode.REFUSED_STREAM);
            }
        };

        /* renamed from: a */
        public void mo8046a(C20085e eVar) {
        }

        /* renamed from: a */
        public abstract void mo8045a(C20103g gVar) throws IOException;
    }

    /* renamed from: c */
    boolean m8062c(int i) {
        return i != 0 && (i & 1) == 0;
    }

    C20085e(C20092a aVar) {
        this.f61960i = aVar.f61999f;
        this.f61953b = aVar.f62000g;
        this.f61954c = aVar.f61998e;
        this.f61958g = aVar.f62000g ? 1 : 2;
        if (aVar.f62000g) {
            this.f61958g += 2;
        }
        if (aVar.f62000g) {
            this.f61963l.m7955a(7, 16777216);
        }
        this.f61956e = aVar.f61995b;
        this.f61970u = new ScheduledThreadPoolExecutor(1, C20026c.m8326a(C20026c.m8325a("OkHttp %s Writer", this.f61956e), false));
        if (aVar.f62001h != 0) {
            this.f61970u.scheduleAtFixedRate(new C20095c(false, 0, 0), aVar.f62001h, aVar.f62001h, TimeUnit.MILLISECONDS);
        }
        this.f61971v = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C20026c.m8326a(C20026c.m8325a("OkHttp %s Push Observer", this.f61956e), true));
        this.f61964m.m7955a(7, 65535);
        this.f61964m.m7955a(5, 16384);
        this.f61962k = this.f61964m.m7948d();
        this.f61966o = aVar.f61994a;
        this.f61967p = new C20107h(aVar.f61997d, this.f61953b);
        this.f61968q = new C20096d(new C20100f(aVar.f61996c, this.f61953b));
    }

    /* renamed from: a */
    public Protocol m8087a() {
        return Protocol.HTTP_2;
    }

    /* renamed from: b */
    public synchronized int m8068b() {
        return this.f61955d.size();
    }

    /* renamed from: a */
    synchronized C20103g m8086a(int i) {
        return this.f61955d.get(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized C20103g m8067b(int i) {
        C20103g remove;
        remove = this.f61955d.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    /* renamed from: c */
    public synchronized int m8063c() {
        return this.f61964m.m7949c(Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m8078a(long j) {
        this.f61961j += j;
        if (this.f61961j >= this.f61963l.m7948d() / 2) {
            m8085a(0, this.f61961j);
            this.f61961j = 0L;
        }
    }

    /* renamed from: a */
    public C20103g m8083a(int i, List<C20077a> list, boolean z) throws IOException {
        if (!this.f61953b) {
            return m8061c(i, list, z);
        }
        throw new IllegalStateException("Client cannot push requests.");
    }

    /* renamed from: a */
    public C20103g m8077a(List<C20077a> list, boolean z) throws IOException {
        return m8061c(0, list, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[Catch: all -> 0x0075, TryCatch #1 {, blocks: (B:4:0x0006, B:24:0x004f, B:25:0x0055, B:27:0x0059, B:28:0x005e, B:32:0x0067, B:33:0x006e, B:5:0x0007, B:7:0x000e, B:8:0x0013, B:10:0x0017, B:12:0x002b, B:14:0x0033, B:19:0x003d, B:21:0x0043, B:22:0x004c, B:34:0x006f, B:35:0x0074), top: B:39:0x0006 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private okhttp3.internal.http2.C20103g m8061c(int r11, java.util.List<okhttp3.internal.http2.C20077a> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            okhttp3.internal.http2.h r7 = r10.f61967p
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L78
            int r0 = r10.f61958g     // Catch: java.lang.Throwable -> L75
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L13
            okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: java.lang.Throwable -> L75
            r10.m8075a(r0)     // Catch: java.lang.Throwable -> L75
        L13:
            boolean r0 = r10.f61959h     // Catch: java.lang.Throwable -> L75
            if (r0 != 0) goto L6f
            int r8 = r10.f61958g     // Catch: java.lang.Throwable -> L75
            int r0 = r10.f61958g     // Catch: java.lang.Throwable -> L75
            int r0 = r0 + 2
            r10.f61958g = r0     // Catch: java.lang.Throwable -> L75
            okhttp3.internal.http2.g r9 = new okhttp3.internal.http2.g     // Catch: java.lang.Throwable -> L75
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L75
            if (r13 == 0) goto L3c
            long r0 = r10.f61962k     // Catch: java.lang.Throwable -> L75
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L3c
            long r0 = r9.f62027b     // Catch: java.lang.Throwable -> L75
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L3a
            goto L3c
        L3a:
            r13 = 0
            goto L3d
        L3c:
            r13 = 1
        L3d:
            boolean r0 = r9.m8007b()     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L4c
            java.util.Map<java.lang.Integer, okhttp3.internal.http2.g> r0 = r10.f61955d     // Catch: java.lang.Throwable -> L75
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L75
            r0.put(r1, r9)     // Catch: java.lang.Throwable -> L75
        L4c:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L75
            if (r11 != 0) goto L55
            okhttp3.internal.http2.h r0 = r10.f61967p     // Catch: java.lang.Throwable -> L78
            r0.m7975a(r6, r8, r11, r12)     // Catch: java.lang.Throwable -> L78
            goto L5e
        L55:
            boolean r0 = r10.f61953b     // Catch: java.lang.Throwable -> L78
            if (r0 != 0) goto L67
            okhttp3.internal.http2.h r0 = r10.f61967p     // Catch: java.lang.Throwable -> L78
            r0.m7983a(r11, r8, r12)     // Catch: java.lang.Throwable -> L78
        L5e:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L78
            if (r13 == 0) goto L66
            okhttp3.internal.http2.h r11 = r10.f61967p
            r11.m7972b()
        L66:
            return r9
        L67:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L78
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L78
            throw r11     // Catch: java.lang.Throwable -> L78
        L6f:
            okhttp3.internal.http2.ConnectionShutdownException r11 = new okhttp3.internal.http2.ConnectionShutdownException     // Catch: java.lang.Throwable -> L75
            r11.<init>()     // Catch: java.lang.Throwable -> L75
            throw r11     // Catch: java.lang.Throwable -> L75
        L75:
            r11 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L75
            throw r11     // Catch: java.lang.Throwable -> L78
        L78:
            r11 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L78
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.C20085e.m8061c(int, java.util.List, boolean):okhttp3.internal.http2.g");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m8080a(int i, boolean z, List<C20077a> list) throws IOException {
        this.f61967p.m7974a(z, i, list);
    }

    /* renamed from: a */
    public void m8079a(int i, boolean z, C20173c cVar, long j) throws IOException {
        int min;
        long j2;
        if (j == 0) {
            this.f61967p.m7973a(z, i, cVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (this.f61962k <= 0) {
                    try {
                        if (this.f61955d.containsKey(Integer.valueOf(i))) {
                            wait();
                        } else {
                            throw new IOException("stream closed");
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                min = Math.min((int) Math.min(j, this.f61962k), this.f61967p.m7968c());
                j2 = min;
                this.f61962k -= j2;
            }
            j -= j2;
            this.f61967p.m7973a(z && j == 0, i, cVar, min);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m8082a(final int i, final ErrorCode errorCode) {
        try {
            this.f61970u.execute(new AbstractRunnableC20010b("OkHttp %s stream %d", new Object[]{this.f61956e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.1
                @Override // okhttp3.internal.AbstractRunnableC20010b
                /* renamed from: d */
                public void mo8043d() {
                    try {
                        C20085e.this.m8065b(i, errorCode);
                    } catch (IOException unused) {
                        C20085e.this.m8053j();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m8065b(int i, ErrorCode errorCode) throws IOException {
        this.f61967p.m7980a(i, errorCode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m8085a(final int i, final long j) {
        try {
            this.f61970u.execute(new AbstractRunnableC20010b("OkHttp Window Update %s stream %d", new Object[]{this.f61956e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.2
                @Override // okhttp3.internal.AbstractRunnableC20010b
                /* renamed from: d */
                public void mo8043d() {
                    try {
                        C20085e.this.f61967p.m7982a(i, j);
                    } catch (IOException unused) {
                        C20085e.this.m8053j();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* renamed from: okhttp3.internal.http2.e$c */
    /* loaded from: classes.dex */
    final class C20095c extends AbstractRunnableC20010b {

        /* renamed from: a */
        final boolean f62003a;

        /* renamed from: b */
        final int f62004b;

        /* renamed from: d */
        final int f62005d;

        C20095c(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", C20085e.this.f61956e, Integer.valueOf(i), Integer.valueOf(i2));
            this.f62003a = z;
            this.f62004b = i;
            this.f62005d = i2;
        }

        @Override // okhttp3.internal.AbstractRunnableC20010b
        /* renamed from: d */
        public void mo8043d() {
            C20085e.this.m8069a(this.f62003a, this.f62004b, this.f62005d);
        }
    }

    /* renamed from: a */
    void m8069a(boolean z, int i, int i2) {
        boolean z2;
        if (!z) {
            synchronized (this) {
                z2 = this.f61972w;
                this.f61972w = true;
            }
            if (z2) {
                m8053j();
                return;
            }
        }
        try {
            this.f61967p.m7976a(z, i, i2);
        } catch (IOException unused) {
            m8053j();
        }
    }

    /* renamed from: d */
    void m8059d() throws InterruptedException {
        m8069a(false, 1330343787, -257978967);
        m8058e();
    }

    /* renamed from: e */
    synchronized void m8058e() throws InterruptedException {
        while (this.f61972w) {
            wait();
        }
    }

    /* renamed from: f */
    public void m8057f() throws IOException {
        this.f61967p.m7972b();
    }

    /* renamed from: a */
    public void m8075a(ErrorCode errorCode) throws IOException {
        synchronized (this.f61967p) {
            synchronized (this) {
                if (!this.f61959h) {
                    this.f61959h = true;
                    this.f61967p.m7979a(this.f61957f, errorCode, C20026c.f61674a);
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m8074a(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    /* renamed from: a */
    void m8074a(ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        IOException e;
        if (f61951s || !Thread.holdsLock(this)) {
            C20103g[] gVarArr = null;
            try {
                m8075a(errorCode);
                e = null;
            } catch (IOException e2) {
                e = e2;
            }
            synchronized (this) {
                if (!this.f61955d.isEmpty()) {
                    gVarArr = (C20103g[]) this.f61955d.values().toArray(new C20103g[this.f61955d.size()]);
                    this.f61955d.clear();
                }
            }
            if (gVarArr != null) {
                for (C20103g gVar : gVarArr) {
                    try {
                        gVar.m8011a(errorCode2);
                    } catch (IOException e3) {
                        e = e3;
                        if (e != null) {
                        }
                    }
                }
            }
            try {
                this.f61967p.close();
            } catch (IOException e4) {
                e = e4;
                if (e == null) {
                }
            }
            try {
                this.f61966o.close();
            } catch (IOException e5) {
                e = e5;
            }
            this.f61970u.shutdown();
            this.f61971v.shutdown();
            if (e != null) {
                throw e;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m8053j() {
        try {
            m8074a(ErrorCode.PROTOCOL_ERROR, ErrorCode.PROTOCOL_ERROR);
        } catch (IOException unused) {
        }
    }

    /* renamed from: g */
    public void m8056g() throws IOException {
        m8070a(true);
    }

    /* renamed from: a */
    void m8070a(boolean z) throws IOException {
        if (z) {
            this.f61967p.m7986a();
            this.f61967p.m7970b(this.f61963l);
            int d = this.f61963l.m7948d();
            if (d != 65535) {
                this.f61967p.m7982a(0, d - 65535);
            }
        }
        new Thread(this.f61968q).start();
    }

    /* renamed from: a */
    public void m8071a(C20112k kVar) throws IOException {
        synchronized (this.f61967p) {
            synchronized (this) {
                if (!this.f61959h) {
                    this.f61963l.m7954a(kVar);
                } else {
                    throw new ConnectionShutdownException();
                }
            }
            this.f61967p.m7970b(kVar);
        }
    }

    /* renamed from: h */
    public synchronized boolean m8055h() {
        return this.f61959h;
    }

    /* renamed from: okhttp3.internal.http2.e$a */
    /* loaded from: classes3.dex */
    public static class C20092a {

        /* renamed from: a */
        Socket f61994a;

        /* renamed from: b */
        String f61995b;

        /* renamed from: c */
        AbstractC20178e f61996c;

        /* renamed from: d */
        AbstractC20177d f61997d;

        /* renamed from: e */
        AbstractC20093b f61998e = AbstractC20093b.f62002f;

        /* renamed from: f */
        AbstractC20110j f61999f = AbstractC20110j.f62066a;

        /* renamed from: g */
        boolean f62000g;

        /* renamed from: h */
        int f62001h;

        public C20092a(boolean z) {
            this.f62000g = z;
        }

        /* renamed from: a */
        public C20092a m8050a(Socket socket) throws IOException {
            return m8049a(socket, ((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), C20188o.m7401a(C20188o.m7399b(socket)), C20188o.m7402a(C20188o.m7404a(socket)));
        }

        /* renamed from: a */
        public C20092a m8049a(Socket socket, String str, AbstractC20178e eVar, AbstractC20177d dVar) {
            this.f61994a = socket;
            this.f61995b = str;
            this.f61996c = eVar;
            this.f61997d = dVar;
            return this;
        }

        /* renamed from: a */
        public C20092a m8048a(AbstractC20093b bVar) {
            this.f61998e = bVar;
            return this;
        }

        /* renamed from: a */
        public C20092a m8047a(AbstractC20110j jVar) {
            this.f61999f = jVar;
            return this;
        }

        /* renamed from: a */
        public C20092a m8051a(int i) {
            this.f62001h = i;
            return this;
        }

        /* renamed from: a */
        public C20085e m8052a() {
            return new C20085e(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: okhttp3.internal.http2.e$d */
    /* loaded from: classes.dex */
    public class C20096d extends AbstractRunnableC20010b implements C20100f.AbstractC20102b {

        /* renamed from: a */
        final C20100f f62007a;

        @Override // okhttp3.internal.http2.C20100f.AbstractC20102b
        /* renamed from: a */
        public void mo8026a() {
        }

        @Override // okhttp3.internal.http2.C20100f.AbstractC20102b
        /* renamed from: a */
        public void mo8025a(int i, int i2, int i3, boolean z) {
        }

        @Override // okhttp3.internal.http2.C20100f.AbstractC20102b
        /* renamed from: a */
        public void mo8022a(int i, String str, ByteString byteString, String str2, int i2, long j) {
        }

        C20096d(C20100f fVar) {
            super("OkHttp %s", C20085e.this.f61956e);
            this.f62007a = fVar;
        }

        @Override // okhttp3.internal.AbstractRunnableC20010b
        /* renamed from: d */
        protected void mo8043d() {
            C20085e eVar;
            ErrorCode errorCode = ErrorCode.INTERNAL_ERROR;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            try {
                try {
                    try {
                        this.f62007a.m8040a(this);
                        while (this.f62007a.m8036a(false, (C20100f.AbstractC20102b) this)) {
                        }
                        errorCode = ErrorCode.NO_ERROR;
                        errorCode2 = ErrorCode.CANCEL;
                        eVar = C20085e.this;
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    errorCode = ErrorCode.PROTOCOL_ERROR;
                    errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    eVar = C20085e.this;
                }
                eVar.m8074a(errorCode, errorCode2);
                C20026c.m8336a(this.f62007a);
            } catch (Throwable th) {
                try {
                    C20085e.this.m8074a(errorCode, errorCode2);
                } catch (IOException unused3) {
                }
                C20026c.m8336a(this.f62007a);
                throw th;
            }
        }

        @Override // okhttp3.internal.http2.C20100f.AbstractC20102b
        /* renamed from: a */
        public void mo8017a(boolean z, int i, AbstractC20178e eVar, int i2) throws IOException {
            if (C20085e.this.m8062c(i)) {
                C20085e.this.m8081a(i, eVar, i2, z);
                return;
            }
            C20103g a = C20085e.this.m8086a(i);
            if (a == null) {
                C20085e.this.m8082a(i, ErrorCode.PROTOCOL_ERROR);
                long j = i2;
                C20085e.this.m8078a(j);
                eVar.mo7338i(j);
                return;
            }
            a.m8008a(eVar, i2);
            if (z) {
                a.m7994k();
            }
        }

        @Override // okhttp3.internal.http2.C20100f.AbstractC20102b
        /* renamed from: a */
        public void mo8018a(boolean z, int i, int i2, List<C20077a> list) {
            if (C20085e.this.m8062c(i)) {
                C20085e.this.m8066b(i, list, z);
                return;
            }
            synchronized (C20085e.this) {
                C20103g a = C20085e.this.m8086a(i);
                if (a != null) {
                    a.m8013a(list);
                    if (z) {
                        a.m7994k();
                    }
                } else if (!C20085e.this.f61959h) {
                    if (i > C20085e.this.f61957f) {
                        if (i % 2 != C20085e.this.f61958g % 2) {
                            final C20103g gVar = new C20103g(i, C20085e.this, false, z, C20026c.m8308b(list));
                            C20085e.this.f61957f = i;
                            C20085e.this.f61955d.put(Integer.valueOf(i), gVar);
                            C20085e.f61952t.execute(new AbstractRunnableC20010b("OkHttp %s stream %d", new Object[]{C20085e.this.f61956e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.d.1
                                @Override // okhttp3.internal.AbstractRunnableC20010b
                                /* renamed from: d */
                                public void mo8043d() {
                                    try {
                                        C20085e.this.f61954c.mo8045a(gVar);
                                    } catch (IOException e) {
                                        C20075f c = C20075f.m8134c();
                                        c.mo8150a(4, "Http2Connection.Listener failure for " + C20085e.this.f61956e, e);
                                        try {
                                            gVar.m8011a(ErrorCode.PROTOCOL_ERROR);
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

        @Override // okhttp3.internal.http2.C20100f.AbstractC20102b
        /* renamed from: a */
        public void mo8021a(int i, ErrorCode errorCode) {
            if (C20085e.this.m8062c(i)) {
                C20085e.this.m8060c(i, errorCode);
                return;
            }
            C20103g b = C20085e.this.m8067b(i);
            if (b != null) {
                b.m8003c(errorCode);
            }
        }

        @Override // okhttp3.internal.http2.C20100f.AbstractC20102b
        /* renamed from: a */
        public void mo8016a(boolean z, C20112k kVar) {
            C20103g[] gVarArr;
            long j;
            int i;
            synchronized (C20085e.this) {
                int d = C20085e.this.f61964m.m7948d();
                if (z) {
                    C20085e.this.f61964m.m7957a();
                }
                C20085e.this.f61964m.m7954a(kVar);
                m8044a(kVar);
                int d2 = C20085e.this.f61964m.m7948d();
                gVarArr = null;
                if (d2 == -1 || d2 == d) {
                    j = 0;
                } else {
                    j = d2 - d;
                    if (!C20085e.this.f61965n) {
                        C20085e.this.f61965n = true;
                    }
                    if (!C20085e.this.f61955d.isEmpty()) {
                        gVarArr = (C20103g[]) C20085e.this.f61955d.values().toArray(new C20103g[C20085e.this.f61955d.size()]);
                    }
                }
                C20085e.f61952t.execute(new AbstractRunnableC20010b("OkHttp %s settings", C20085e.this.f61956e) { // from class: okhttp3.internal.http2.e.d.2
                    @Override // okhttp3.internal.AbstractRunnableC20010b
                    /* renamed from: d */
                    public void mo8043d() {
                        C20085e.this.f61954c.mo8046a(C20085e.this);
                    }
                });
            }
            if (!(gVarArr == null || j == 0)) {
                for (C20103g gVar : gVarArr) {
                    synchronized (gVar) {
                        gVar.m8014a(j);
                    }
                }
            }
        }

        /* renamed from: a */
        private void m8044a(final C20112k kVar) {
            try {
                C20085e.this.f61970u.execute(new AbstractRunnableC20010b("OkHttp %s ACK Settings", new Object[]{C20085e.this.f61956e}) { // from class: okhttp3.internal.http2.e.d.3
                    @Override // okhttp3.internal.AbstractRunnableC20010b
                    /* renamed from: d */
                    public void mo8043d() {
                        try {
                            C20085e.this.f61967p.m7978a(kVar);
                        } catch (IOException unused) {
                            C20085e.this.m8053j();
                        }
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.http2.C20100f.AbstractC20102b
        /* renamed from: a */
        public void mo8019a(boolean z, int i, int i2) {
            if (z) {
                synchronized (C20085e.this) {
                    C20085e.this.f61972w = false;
                    C20085e.this.notifyAll();
                }
                return;
            }
            try {
                C20085e.this.f61970u.execute(new C20095c(true, i, i2));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.http2.C20100f.AbstractC20102b
        /* renamed from: a */
        public void mo8020a(int i, ErrorCode errorCode, ByteString byteString) {
            C20103g[] gVarArr;
            byteString.size();
            synchronized (C20085e.this) {
                gVarArr = (C20103g[]) C20085e.this.f61955d.values().toArray(new C20103g[C20085e.this.f61955d.size()]);
                C20085e.this.f61959h = true;
            }
            for (C20103g gVar : gVarArr) {
                if (gVar.m8015a() > i && gVar.m8004c()) {
                    gVar.m8003c(ErrorCode.REFUSED_STREAM);
                    C20085e.this.m8067b(gVar.m8015a());
                }
            }
        }

        @Override // okhttp3.internal.http2.C20100f.AbstractC20102b
        /* renamed from: a */
        public void mo8023a(int i, long j) {
            if (i == 0) {
                synchronized (C20085e.this) {
                    C20085e.this.f61962k += j;
                    C20085e.this.notifyAll();
                }
                return;
            }
            C20103g a = C20085e.this.m8086a(i);
            if (a != null) {
                synchronized (a) {
                    a.m8014a(j);
                }
            }
        }

        @Override // okhttp3.internal.http2.C20100f.AbstractC20102b
        /* renamed from: a */
        public void mo8024a(int i, int i2, List<C20077a> list) {
            C20085e.this.m8084a(i2, list);
        }
    }

    /* renamed from: a */
    void m8084a(final int i, final List<C20077a> list) {
        synchronized (this) {
            if (this.f61969r.contains(Integer.valueOf(i))) {
                m8082a(i, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.f61969r.add(Integer.valueOf(i));
            try {
                m8076a(new AbstractRunnableC20010b("OkHttp %s Push Request[%s]", new Object[]{this.f61956e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.3
                    @Override // okhttp3.internal.AbstractRunnableC20010b
                    /* renamed from: d */
                    public void mo8043d() {
                        if (C20085e.this.f61960i.mo7961a(i, list)) {
                            try {
                                C20085e.this.f61967p.m7980a(i, ErrorCode.CANCEL);
                                synchronized (C20085e.this) {
                                    C20085e.this.f61969r.remove(Integer.valueOf(i));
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
    void m8066b(final int i, final List<C20077a> list, final boolean z) {
        try {
            m8076a(new AbstractRunnableC20010b("OkHttp %s Push Headers[%s]", new Object[]{this.f61956e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.4
                @Override // okhttp3.internal.AbstractRunnableC20010b
                /* renamed from: d */
                public void mo8043d() {
                    boolean a = C20085e.this.f61960i.mo7960a(i, list, z);
                    if (a) {
                        try {
                            C20085e.this.f61967p.m7980a(i, ErrorCode.CANCEL);
                        } catch (IOException unused) {
                            return;
                        }
                    }
                    if (a || z) {
                        synchronized (C20085e.this) {
                            C20085e.this.f61969r.remove(Integer.valueOf(i));
                        }
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* renamed from: a */
    void m8081a(final int i, AbstractC20178e eVar, final int i2, final boolean z) throws IOException {
        final C20173c cVar = new C20173c();
        long j = i2;
        eVar.mo7362a(j);
        eVar.mo345b(cVar, j);
        if (cVar.m7488a() == j) {
            m8076a(new AbstractRunnableC20010b("OkHttp %s Push Data[%s]", new Object[]{this.f61956e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.5
                @Override // okhttp3.internal.AbstractRunnableC20010b
                /* renamed from: d */
                public void mo8043d() {
                    try {
                        boolean a = C20085e.this.f61960i.mo7958a(i, cVar, i2, z);
                        if (a) {
                            C20085e.this.f61967p.m7980a(i, ErrorCode.CANCEL);
                        }
                        if (a || z) {
                            synchronized (C20085e.this) {
                                C20085e.this.f61969r.remove(Integer.valueOf(i));
                            }
                        }
                    } catch (IOException unused) {
                    }
                }
            });
            return;
        }
        throw new IOException(cVar.m7488a() + " != " + i2);
    }

    /* renamed from: c */
    void m8060c(final int i, final ErrorCode errorCode) {
        m8076a(new AbstractRunnableC20010b("OkHttp %s Push Reset[%s]", new Object[]{this.f61956e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.e.6
            @Override // okhttp3.internal.AbstractRunnableC20010b
            /* renamed from: d */
            public void mo8043d() {
                C20085e.this.f61960i.mo7959a(i, errorCode);
                synchronized (C20085e.this) {
                    C20085e.this.f61969r.remove(Integer.valueOf(i));
                }
            }
        });
    }

    /* renamed from: a */
    private synchronized void m8076a(AbstractRunnableC20010b bVar) {
        if (!m8055h()) {
            this.f61971v.execute(bVar);
        }
    }
}
