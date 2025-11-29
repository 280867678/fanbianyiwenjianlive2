package p054c.p055a.p060e;

import com.zhihu.matisse.filter.Filter;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;
import p054c.p055a.NamedRunnable;
import p054c.p055a.Util;
import p054c.p055a.p060e.Http2Reader;
import p054c.p055a.p062g.Platform;
import p462d.Buffer;
import p462d.BufferedSink;
import p462d.BufferedSource;
import p462d.ByteString;

/* renamed from: c.a.e.g */
/* loaded from: classes.dex */
public final class Http2Connection implements Closeable {

    /* renamed from: b */
    final boolean f4639b;

    /* renamed from: c */
    final AbstractC0853b f4640c;

    /* renamed from: e */
    final String f4642e;

    /* renamed from: f */
    int f4643f;

    /* renamed from: g */
    int f4644g;

    /* renamed from: h */
    boolean f4645h;

    /* renamed from: i */
    final PushObserver f4646i;

    /* renamed from: k */
    long f4648k;

    /* renamed from: o */
    final Socket f4652o;

    /* renamed from: p */
    final Http2Writer f4653p;

    /* renamed from: q */
    final C0855c f4654q;

    /* renamed from: t */
    private final ExecutorService f4656t;

    /* renamed from: u */
    private Map<Integer, Ping> f4657u;

    /* renamed from: v */
    private int f4658v;

    /* renamed from: s */
    static final /* synthetic */ boolean f4638s = !Http2Connection.class.desiredAssertionStatus();

    /* renamed from: a */
    static final ExecutorService f4637a = new ThreadPoolExecutor(0, (int) Filter.MAX, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.m21472a("OkHttp Http2Connection", true));

    /* renamed from: d */
    final Map<Integer, Http2Stream> f4641d = new LinkedHashMap();

    /* renamed from: j */
    long f4647j = 0;

    /* renamed from: l */
    Settings f4649l = new Settings();

    /* renamed from: m */
    final Settings f4650m = new Settings();

    /* renamed from: n */
    boolean f4651n = false;

    /* renamed from: r */
    final Set<Integer> f4655r = new LinkedHashSet();

    /* compiled from: Http2Connection.java */
    /* renamed from: c.a.e.g$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0853b {

        /* renamed from: f */
        public static final AbstractC0853b f4692f = new AbstractC0853b() { // from class: c.a.e.g.b.1
            @Override // p054c.p055a.p060e.Http2Connection.AbstractC0853b
            /* renamed from: a */
            public void mo21343a(Http2Stream iVar) throws IOException {
                iVar.m21313a(ErrorCode.REFUSED_STREAM);
            }
        };

        /* renamed from: a */
        public void mo21344a(Http2Connection gVar) {
        }

        /* renamed from: a */
        public abstract void mo21343a(Http2Stream iVar) throws IOException;
    }

    /* renamed from: d */
    boolean m21348d(int i) {
        return i != 0 && (i & 1) == 0;
    }

    Http2Connection(C0852a aVar) {
        this.f4646i = aVar.f4690f;
        this.f4639b = aVar.f4691g;
        this.f4640c = aVar.f4689e;
        int i = 2;
        this.f4644g = aVar.f4691g ? 1 : 2;
        if (aVar.f4691g) {
            this.f4644g += 2;
        }
        this.f4658v = aVar.f4691g ? 1 : i;
        if (aVar.f4691g) {
            this.f4649l.m21259a(7, NTLMConstants.FLAG_UNIDENTIFIED_7);
        }
        this.f4642e = aVar.f4686b;
        this.f4656t = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.m21472a(Util.m21471a("OkHttp %s Push Observer", this.f4642e), true));
        this.f4650m.m21259a(7, 65535);
        this.f4650m.m21259a(5, 16384);
        this.f4648k = this.f4650m.m21253d();
        this.f4652o = aVar.f4685a;
        this.f4653p = new Http2Writer(aVar.f4688d, this.f4639b);
        this.f4654q = new C0855c(new Http2Reader(aVar.f4687c, this.f4639b));
    }

    /* renamed from: a */
    synchronized Http2Stream m21370a(int i) {
        return this.f4641d.get(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized Http2Stream m21356b(int i) {
        Http2Stream remove;
        remove = this.f4641d.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    /* renamed from: a */
    public synchronized int m21371a() {
        return this.f4650m.m21254c(Filter.MAX);
    }

    /* renamed from: a */
    public Http2Stream m21360a(List<Header> list, boolean z) throws IOException {
        return m21354b(0, list, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: all -> 0x0069, TryCatch #1 {, blocks: (B:4:0x0006, B:21:0x0043, B:22:0x0049, B:24:0x004d, B:25:0x0052, B:29:0x005b, B:30:0x0062, B:5:0x0007, B:7:0x000b, B:9:0x001f, B:11:0x0027, B:16:0x0031, B:18:0x0037, B:19:0x0040, B:31:0x0063, B:32:0x0068), top: B:36:0x0006 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private p054c.p055a.p060e.Http2Stream m21354b(int r11, java.util.List<p054c.p055a.p060e.Header> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            c.a.e.j r7 = r10.f4653p
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: all -> 0x006c
            boolean r0 = r10.f4645h     // Catch: all -> 0x0069
            if (r0 != 0) goto L_0x0063
            int r8 = r10.f4644g     // Catch: all -> 0x0069
            int r0 = r10.f4644g     // Catch: all -> 0x0069
            int r0 = r0 + 2
            r10.f4644g = r0     // Catch: all -> 0x0069
            c.a.e.i r9 = new c.a.e.i     // Catch: all -> 0x0069
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: all -> 0x0069
            if (r13 == 0) goto L_0x0030
            long r0 = r10.f4648k     // Catch: all -> 0x0069
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L_0x0030
            long r0 = r9.f4713b     // Catch: all -> 0x0069
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L_0x002e
            goto L_0x0030
        L_0x002e:
            r13 = 0
            goto L_0x0031
        L_0x0030:
            r13 = 1
        L_0x0031:
            boolean r0 = r9.m21310b()     // Catch: all -> 0x0069
            if (r0 == 0) goto L_0x0040
            java.util.Map<java.lang.Integer, c.a.e.i> r0 = r10.f4641d     // Catch: all -> 0x0069
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: all -> 0x0069
            r0.put(r1, r9)     // Catch: all -> 0x0069
        L_0x0040:
            monitor-exit(r10)     // Catch: all -> 0x0069
            if (r11 != 0) goto L_0x0049
            c.a.e.j r0 = r10.f4653p     // Catch: all -> 0x006c
            r0.m21281a(r6, r8, r11, r12)     // Catch: all -> 0x006c
            goto L_0x0052
        L_0x0049:
            boolean r0 = r10.f4639b     // Catch: all -> 0x006c
            if (r0 != 0) goto L_0x005b
            c.a.e.j r0 = r10.f4653p     // Catch: all -> 0x006c
            r0.m21288a(r11, r8, r12)     // Catch: all -> 0x006c
        L_0x0052:
            monitor-exit(r7)     // Catch: all -> 0x006c
            if (r13 == 0) goto L_0x005a
            c.a.e.j r11 = r10.f4653p
            r11.m21278b()
        L_0x005a:
            return r9
        L_0x005b:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: all -> 0x006c
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch: all -> 0x006c
            throw r11     // Catch: all -> 0x006c
        L_0x0063:
            c.a.e.a r11 = new c.a.e.a     // Catch: all -> 0x0069
            r11.<init>()     // Catch: all -> 0x0069
            throw r11     // Catch: all -> 0x0069
        L_0x0069:
            r11 = move-exception
            monitor-exit(r10)     // Catch: all -> 0x0069
            throw r11     // Catch: all -> 0x006c
        L_0x006c:
            r11 = move-exception
            monitor-exit(r7)     // Catch: all -> 0x006c
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p054c.p055a.p060e.Http2Connection.m21354b(int, java.util.List, boolean):c.a.e.i");
    }

    /* renamed from: a */
    public void m21364a(int i, boolean z, Buffer cVar, long j) throws IOException {
        int min;
        long j2;
        if (j == 0) {
            this.f4653p.m21280a(z, i, cVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (this.f4648k <= 0) {
                    try {
                        if (this.f4641d.containsKey(Integer.valueOf(i))) {
                            wait();
                        } else {
                            throw new IOException("stream closed");
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                min = Math.min((int) Math.min(j, this.f4648k), this.f4653p.m21275c());
                j2 = min;
                this.f4648k -= j2;
            }
            j -= j2;
            this.f4653p.m21280a(z && j == 0, i, cVar, min);
        }
    }

    /* renamed from: a */
    void m21363a(long j) {
        this.f4648k += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21368a(final int i, final ErrorCode bVar) {
        f4637a.execute(new NamedRunnable("OkHttp %s stream %d", new Object[]{this.f4642e, Integer.valueOf(i)}) { // from class: c.a.e.g.1
            @Override // p054c.p055a.NamedRunnable
            /* renamed from: c */
            public void mo20894c() {
                try {
                    Http2Connection.this.m21355b(i, bVar);
                } catch (IOException unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m21355b(int i, ErrorCode bVar) throws IOException {
        this.f4653p.m21286a(i, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21369a(final int i, final long j) {
        f4637a.execute(new NamedRunnable("OkHttp Window Update %s stream %d", new Object[]{this.f4642e, Integer.valueOf(i)}) { // from class: c.a.e.g.2
            @Override // p054c.p055a.NamedRunnable
            /* renamed from: c */
            public void mo20894c() {
                try {
                    Http2Connection.this.f4653p.m21287a(i, j);
                } catch (IOException unused) {
                }
            }
        });
    }

    /* renamed from: a */
    void m21358a(final boolean z, final int i, final int i2, final Ping lVar) {
        f4637a.execute(new NamedRunnable("OkHttp %s ping %08x%08x", new Object[]{this.f4642e, Integer.valueOf(i), Integer.valueOf(i2)}) { // from class: c.a.e.g.3
            @Override // p054c.p055a.NamedRunnable
            /* renamed from: c */
            public void mo20894c() {
                try {
                    Http2Connection.this.m21353b(z, i, i2, lVar);
                } catch (IOException unused) {
                }
            }
        });
    }

    /* renamed from: b */
    void m21353b(boolean z, int i, int i2, Ping lVar) throws IOException {
        synchronized (this.f4653p) {
            if (lVar != null) {
                lVar.m21268a();
            }
            this.f4653p.m21282a(z, i, i2);
        }
    }

    /* renamed from: c */
    synchronized Ping m21351c(int i) {
        return this.f4657u != null ? this.f4657u.remove(Integer.valueOf(i)) : null;
    }

    /* renamed from: b */
    public void m21357b() throws IOException {
        this.f4653p.m21278b();
    }

    /* renamed from: a */
    public void m21362a(ErrorCode bVar) throws IOException {
        synchronized (this.f4653p) {
            synchronized (this) {
                if (!this.f4645h) {
                    this.f4645h = true;
                    this.f4653p.m21285a(this.f4643f, bVar, Util.f4516a);
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m21361a(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    /* renamed from: a */
    void m21361a(ErrorCode bVar, ErrorCode bVar2) throws IOException {
        IOException e;
        Http2Stream[] iVarArr;
        if (f4638s || !Thread.holdsLock(this)) {
            Ping[] lVarArr = null;
            try {
                m21362a(bVar);
                e = null;
            } catch (IOException e2) {
                e = e2;
            }
            synchronized (this) {
                if (!this.f4641d.isEmpty()) {
                    iVarArr = (Http2Stream[]) this.f4641d.values().toArray(new Http2Stream[this.f4641d.size()]);
                    this.f4641d.clear();
                } else {
                    iVarArr = null;
                }
                if (this.f4657u != null) {
                    lVarArr = (Ping[]) this.f4657u.values().toArray(new Ping[this.f4657u.size()]);
                    this.f4657u = null;
                }
            }
            if (iVarArr != null) {
                IOException e3 = e;
                for (Http2Stream iVar : iVarArr) {
                    try {
                        iVar.m21313a(bVar2);
                    } catch (IOException e4) {
                        e3 = e4;
                        if (e3 != null) {
                        }
                    }
                }
                e = e3;
            }
            if (lVarArr != null) {
                for (Ping lVar : lVarArr) {
                    lVar.m21266c();
                }
            }
            try {
                this.f4653p.close();
            } catch (IOException e5) {
                e = e5;
                if (e == null) {
                }
            }
            try {
                this.f4652o.close();
            } catch (IOException e6) {
                e = e6;
            }
            if (e != null) {
                throw e;
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: c */
    public void m21352c() throws IOException {
        m21359a(true);
    }

    /* renamed from: a */
    void m21359a(boolean z) throws IOException {
        if (z) {
            this.f4653p.m21291a();
            this.f4653p.m21276b(this.f4649l);
            int d = this.f4649l.m21253d();
            if (d != 65535) {
                this.f4653p.m21287a(0, d - 65535);
            }
        }
        new Thread(this.f4654q).start();
    }

    /* renamed from: d */
    public synchronized boolean m21349d() {
        return this.f4645h;
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: c.a.e.g$a */
    /* loaded from: classes.dex */
    public static class C0852a {

        /* renamed from: a */
        Socket f4685a;

        /* renamed from: b */
        String f4686b;

        /* renamed from: c */
        BufferedSource f4687c;

        /* renamed from: d */
        BufferedSink f4688d;

        /* renamed from: e */
        AbstractC0853b f4689e = AbstractC0853b.f4692f;

        /* renamed from: f */
        PushObserver f4690f = PushObserver.f4754a;

        /* renamed from: g */
        boolean f4691g;

        public C0852a(boolean z) {
            this.f4691g = z;
        }

        /* renamed from: a */
        public C0852a m21345a(Socket socket, String str, BufferedSource eVar, BufferedSink dVar) {
            this.f4685a = socket;
            this.f4686b = str;
            this.f4687c = eVar;
            this.f4688d = dVar;
            return this;
        }

        /* renamed from: a */
        public C0852a m21346a(AbstractC0853b bVar) {
            this.f4689e = bVar;
            return this;
        }

        /* renamed from: a */
        public Http2Connection m21347a() throws IOException {
            return new Http2Connection(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Connection.java */
    /* renamed from: c.a.e.g$c */
    /* loaded from: classes.dex */
    public class C0855c extends NamedRunnable implements Http2Reader.AbstractC0860b {

        /* renamed from: a */
        final Http2Reader f4693a;

        @Override // p054c.p055a.p060e.Http2Reader.AbstractC0860b
        /* renamed from: a */
        public void mo21325a() {
        }

        @Override // p054c.p055a.p060e.Http2Reader.AbstractC0860b
        /* renamed from: a */
        public void mo21324a(int i, int i2, int i3, boolean z) {
        }

        C0855c(Http2Reader hVar) {
            super("OkHttp %s", Http2Connection.this.f4642e);
            this.f4693a = hVar;
        }

        @Override // p054c.p055a.NamedRunnable
        /* renamed from: c */
        protected void mo20894c() {
            Http2Connection gVar;
            ErrorCode bVar = ErrorCode.INTERNAL_ERROR;
            ErrorCode bVar2 = ErrorCode.INTERNAL_ERROR;
            try {
                try {
                    try {
                        this.f4693a.m21339a(this);
                        while (this.f4693a.m21335a(false, (Http2Reader.AbstractC0860b) this)) {
                        }
                        bVar = ErrorCode.NO_ERROR;
                        bVar2 = ErrorCode.CANCEL;
                        gVar = Http2Connection.this;
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    bVar = ErrorCode.PROTOCOL_ERROR;
                    bVar2 = ErrorCode.PROTOCOL_ERROR;
                    gVar = Http2Connection.this;
                }
                gVar.m21361a(bVar, bVar2);
                Util.m21479a(this.f4693a);
            } catch (Throwable th) {
                try {
                    Http2Connection.this.m21361a(bVar, bVar2);
                } catch (IOException unused3) {
                }
                Util.m21479a(this.f4693a);
                throw th;
            }
        }

        @Override // p054c.p055a.p060e.Http2Reader.AbstractC0860b
        /* renamed from: a */
        public void mo21317a(boolean z, int i, BufferedSource eVar, int i2) throws IOException {
            if (Http2Connection.this.m21348d(i)) {
                Http2Connection.this.m21367a(i, eVar, i2, z);
                return;
            }
            Http2Stream a = Http2Connection.this.m21370a(i);
            if (a == null) {
                Http2Connection.this.m21368a(i, ErrorCode.PROTOCOL_ERROR);
                eVar.mo213i(i2);
                return;
            }
            a.m21312a(eVar, i2);
            if (z) {
                a.m21300i();
            }
        }

        @Override // p054c.p055a.p060e.Http2Reader.AbstractC0860b
        /* renamed from: a */
        public void mo21318a(boolean z, int i, int i2, List<Header> list) {
            if (Http2Connection.this.m21348d(i)) {
                Http2Connection.this.m21365a(i, list, z);
                return;
            }
            synchronized (Http2Connection.this) {
                if (!Http2Connection.this.f4645h) {
                    Http2Stream a = Http2Connection.this.m21370a(i);
                    if (a != null) {
                        a.m21311a(list);
                        if (z) {
                            a.m21300i();
                        }
                    } else if (i > Http2Connection.this.f4643f) {
                        if (i % 2 != Http2Connection.this.f4644g % 2) {
                            final Http2Stream iVar = new Http2Stream(i, Http2Connection.this, false, z, list);
                            Http2Connection.this.f4643f = i;
                            Http2Connection.this.f4641d.put(Integer.valueOf(i), iVar);
                            Http2Connection.f4637a.execute(new NamedRunnable("OkHttp %s stream %d", new Object[]{Http2Connection.this.f4642e, Integer.valueOf(i)}) { // from class: c.a.e.g.c.1
                                @Override // p054c.p055a.NamedRunnable
                                /* renamed from: c */
                                public void mo20894c() {
                                    try {
                                        Http2Connection.this.f4640c.mo21343a(iVar);
                                    } catch (IOException e) {
                                        Platform b = Platform.m21225b();
                                        b.mo21233a(4, "Http2Connection.Listener failure for " + Http2Connection.this.f4642e, e);
                                        try {
                                            iVar.m21313a(ErrorCode.PROTOCOL_ERROR);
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

        @Override // p054c.p055a.p060e.Http2Reader.AbstractC0860b
        /* renamed from: a */
        public void mo21321a(int i, ErrorCode bVar) {
            if (Http2Connection.this.m21348d(i)) {
                Http2Connection.this.m21350c(i, bVar);
                return;
            }
            Http2Stream b = Http2Connection.this.m21356b(i);
            if (b != null) {
                b.m21307c(bVar);
            }
        }

        @Override // p054c.p055a.p060e.Http2Reader.AbstractC0860b
        /* renamed from: a */
        public void mo21316a(boolean z, Settings nVar) {
            Http2Stream[] iVarArr;
            long j;
            int i;
            synchronized (Http2Connection.this) {
                int d = Http2Connection.this.f4650m.m21253d();
                if (z) {
                    Http2Connection.this.f4650m.m21261a();
                }
                Http2Connection.this.f4650m.m21258a(nVar);
                m21342a(nVar);
                int d2 = Http2Connection.this.f4650m.m21253d();
                iVarArr = null;
                if (d2 == -1 || d2 == d) {
                    j = 0;
                } else {
                    j = d2 - d;
                    if (!Http2Connection.this.f4651n) {
                        Http2Connection.this.m21363a(j);
                        Http2Connection.this.f4651n = true;
                    }
                    if (!Http2Connection.this.f4641d.isEmpty()) {
                        iVarArr = (Http2Stream[]) Http2Connection.this.f4641d.values().toArray(new Http2Stream[Http2Connection.this.f4641d.size()]);
                    }
                }
                Http2Connection.f4637a.execute(new NamedRunnable("OkHttp %s settings", Http2Connection.this.f4642e) { // from class: c.a.e.g.c.2
                    @Override // p054c.p055a.NamedRunnable
                    /* renamed from: c */
                    public void mo20894c() {
                        Http2Connection.this.f4640c.mo21344a(Http2Connection.this);
                    }
                });
            }
            if (!(iVarArr == null || j == 0)) {
                for (Http2Stream iVar : iVarArr) {
                    synchronized (iVar) {
                        iVar.m21314a(j);
                    }
                }
            }
        }

        /* renamed from: a */
        private void m21342a(final Settings nVar) {
            Http2Connection.f4637a.execute(new NamedRunnable("OkHttp %s ACK Settings", new Object[]{Http2Connection.this.f4642e}) { // from class: c.a.e.g.c.3
                @Override // p054c.p055a.NamedRunnable
                /* renamed from: c */
                public void mo20894c() {
                    try {
                        Http2Connection.this.f4653p.m21284a(nVar);
                    } catch (IOException unused) {
                    }
                }
            });
        }

        @Override // p054c.p055a.p060e.Http2Reader.AbstractC0860b
        /* renamed from: a */
        public void mo21319a(boolean z, int i, int i2) {
            if (z) {
                Ping c = Http2Connection.this.m21351c(i);
                if (c != null) {
                    c.m21267b();
                    return;
                }
                return;
            }
            Http2Connection.this.m21358a(true, i, i2, (Ping) null);
        }

        @Override // p054c.p055a.p060e.Http2Reader.AbstractC0860b
        /* renamed from: a */
        public void mo21320a(int i, ErrorCode bVar, ByteString fVar) {
            Http2Stream[] iVarArr;
            fVar.mo187g();
            synchronized (Http2Connection.this) {
                iVarArr = (Http2Stream[]) Http2Connection.this.f4641d.values().toArray(new Http2Stream[Http2Connection.this.f4641d.size()]);
                Http2Connection.this.f4645h = true;
            }
            for (Http2Stream iVar : iVarArr) {
                if (iVar.m21315a() > i && iVar.m21308c()) {
                    iVar.m21307c(ErrorCode.REFUSED_STREAM);
                    Http2Connection.this.m21356b(iVar.m21315a());
                }
            }
        }

        @Override // p054c.p055a.p060e.Http2Reader.AbstractC0860b
        /* renamed from: a */
        public void mo21322a(int i, long j) {
            if (i == 0) {
                synchronized (Http2Connection.this) {
                    Http2Connection.this.f4648k += j;
                    Http2Connection.this.notifyAll();
                }
                return;
            }
            Http2Stream a = Http2Connection.this.m21370a(i);
            if (a != null) {
                synchronized (a) {
                    a.m21314a(j);
                }
            }
        }

        @Override // p054c.p055a.p060e.Http2Reader.AbstractC0860b
        /* renamed from: a */
        public void mo21323a(int i, int i2, List<Header> list) {
            Http2Connection.this.m21366a(i2, list);
        }
    }

    /* renamed from: a */
    void m21366a(final int i, final List<Header> list) {
        synchronized (this) {
            if (this.f4655r.contains(Integer.valueOf(i))) {
                m21368a(i, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.f4655r.add(Integer.valueOf(i));
            this.f4656t.execute(new NamedRunnable("OkHttp %s Push Request[%s]", new Object[]{this.f4642e, Integer.valueOf(i)}) { // from class: c.a.e.g.4
                @Override // p054c.p055a.NamedRunnable
                /* renamed from: c */
                public void mo20894c() {
                    if (Http2Connection.this.f4646i.mo21263a(i, list)) {
                        try {
                            Http2Connection.this.f4653p.m21286a(i, ErrorCode.CANCEL);
                            synchronized (Http2Connection.this) {
                                Http2Connection.this.f4655r.remove(Integer.valueOf(i));
                            }
                        } catch (IOException unused) {
                        }
                    }
                }
            });
        }
    }

    /* renamed from: a */
    void m21365a(final int i, final List<Header> list, final boolean z) {
        this.f4656t.execute(new NamedRunnable("OkHttp %s Push Headers[%s]", new Object[]{this.f4642e, Integer.valueOf(i)}) { // from class: c.a.e.g.5
            @Override // p054c.p055a.NamedRunnable
            /* renamed from: c */
            public void mo20894c() {
                boolean a = Http2Connection.this.f4646i.mo21262a(i, list, z);
                if (a) {
                    try {
                        Http2Connection.this.f4653p.m21286a(i, ErrorCode.CANCEL);
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (a || z) {
                    synchronized (Http2Connection.this) {
                        Http2Connection.this.f4655r.remove(Integer.valueOf(i));
                    }
                }
            }
        });
    }

    /* renamed from: a */
    void m21367a(final int i, BufferedSource eVar, final int i2, final boolean z) throws IOException {
        final Buffer cVar = new Buffer();
        long j = i2;
        eVar.mo230a(j);
        eVar.mo184a(cVar, j);
        if (cVar.m312a() == j) {
            this.f4656t.execute(new NamedRunnable("OkHttp %s Push Data[%s]", new Object[]{this.f4642e, Integer.valueOf(i)}) { // from class: c.a.e.g.6
                @Override // p054c.p055a.NamedRunnable
                /* renamed from: c */
                public void mo20894c() {
                    try {
                        boolean a = Http2Connection.this.f4646i.mo21264a(i, cVar, i2, z);
                        if (a) {
                            Http2Connection.this.f4653p.m21286a(i, ErrorCode.CANCEL);
                        }
                        if (a || z) {
                            synchronized (Http2Connection.this) {
                                Http2Connection.this.f4655r.remove(Integer.valueOf(i));
                            }
                        }
                    } catch (IOException unused) {
                    }
                }
            });
            return;
        }
        throw new IOException(cVar.m312a() + " != " + i2);
    }

    /* renamed from: c */
    void m21350c(final int i, final ErrorCode bVar) {
        this.f4656t.execute(new NamedRunnable("OkHttp %s Push Reset[%s]", new Object[]{this.f4642e, Integer.valueOf(i)}) { // from class: c.a.e.g.7
            @Override // p054c.p055a.NamedRunnable
            /* renamed from: c */
            public void mo20894c() {
                Http2Connection.this.f4646i.mo21265a(i, bVar);
                synchronized (Http2Connection.this) {
                    Http2Connection.this.f4655r.remove(Integer.valueOf(i));
                }
            }
        });
    }
}
