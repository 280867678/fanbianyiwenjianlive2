package okhttp3.internal.p328i;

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
import okhttp3.AbstractC6431e;
import okhttp3.AbstractC6433f;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.C6448c;
import okhttp3.internal.Internal;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p328i.WebSocketReader;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

/* renamed from: okhttp3.internal.i.a */
/* loaded from: classes2.dex */
public final class RealWebSocket implements WebSocket, WebSocketReader.AbstractC6501a {

    /* renamed from: b */
    static final /* synthetic */ boolean f33623b = !RealWebSocket.class.desiredAssertionStatus();

    /* renamed from: c */
    private static final List<Protocol> f33624c = Collections.singletonList(Protocol.HTTP_1_1);

    /* renamed from: d */
    private static final long f33625d = 16777216;

    /* renamed from: e */
    private static final long f33626e = 60000;

    /* renamed from: A */
    private boolean f33627A;

    /* renamed from: a */
    final WebSocketListener f33628a;

    /* renamed from: f */
    private final C6410ab f33629f;

    /* renamed from: g */
    private final Random f33630g;

    /* renamed from: h */
    private final long f33631h;

    /* renamed from: i */
    private final String f33632i;

    /* renamed from: j */
    private AbstractC6431e f33633j;

    /* renamed from: k */
    private final Runnable f33634k;

    /* renamed from: l */
    private WebSocketReader f33635l;

    /* renamed from: m */
    private WebSocketWriter f33636m;

    /* renamed from: n */
    private ScheduledExecutorService f33637n;

    /* renamed from: o */
    private AbstractC6500e f33638o;

    /* renamed from: r */
    private long f33641r;

    /* renamed from: s */
    private boolean f33642s;

    /* renamed from: t */
    private ScheduledFuture<?> f33643t;

    /* renamed from: v */
    private String f33645v;

    /* renamed from: w */
    private boolean f33646w;

    /* renamed from: x */
    private int f33647x;

    /* renamed from: y */
    private int f33648y;

    /* renamed from: z */
    private int f33649z;

    /* renamed from: p */
    private final ArrayDeque<ByteString> f33639p = new ArrayDeque<>();

    /* renamed from: q */
    private final ArrayDeque<Object> f33640q = new ArrayDeque<>();

    /* renamed from: u */
    private int f33644u = -1;

    public RealWebSocket(C6410ab abVar, WebSocketListener ahVar, Random random, long j) {
        if ("GET".equals(abVar.m1889b())) {
            this.f33629f = abVar;
            this.f33628a = ahVar;
            this.f33630g = random;
            this.f33631h = j;
            byte[] bArr = new byte[16];
            random.nextBytes(bArr);
            this.f33632i = ByteString.m824of(bArr).base64();
            this.f33634k = new Runnable() { // from class: okhttp3.internal.i.a.1
                @Override // java.lang.Runnable
                public void run() {
                    do {
                        try {
                        } catch (IOException e) {
                            RealWebSocket.this.m1234a(e, (C6415ad) null);
                            return;
                        }
                    } while (RealWebSocket.this.m1218j());
                }
            };
            return;
        }
        throw new IllegalArgumentException("Request must be GET: " + abVar.m1889b());
    }

    @Override // okhttp3.WebSocket
    /* renamed from: a */
    public C6410ab mo1238a() {
        return this.f33629f;
    }

    @Override // okhttp3.WebSocket
    /* renamed from: b */
    public synchronized long mo1227b() {
        return this.f33641r;
    }

    @Override // okhttp3.WebSocket
    /* renamed from: c */
    public void mo1226c() {
        this.f33633j.mo1743c();
    }

    /* renamed from: a */
    public void m1230a(OkHttpClient zVar) {
        OkHttpClient c = zVar.m911B().m847a(EventListener.f33777a).m861a(f33624c).m837c();
        final C6410ab d = this.f33629f.m1884f().m1877a("Upgrade", "websocket").m1877a(HttpHeaders.HEAD_KEY_CONNECTION, "Upgrade").m1877a("Sec-WebSocket-Key", this.f33632i).m1877a("Sec-WebSocket-Version", "13").m1864d();
        this.f33633j = Internal.f33127a.mo868a(c, d);
        this.f33633j.mo1740f().au_();
        this.f33633j.mo1745a(new AbstractC6433f() { // from class: okhttp3.internal.i.a.2
            @Override // okhttp3.AbstractC6433f
            /* renamed from: a */
            public void mo1214a(AbstractC6431e eVar, C6415ad adVar) {
                try {
                    RealWebSocket.this.m1231a(adVar);
                    StreamAllocation a = Internal.f33127a.mo878a(eVar);
                    a.m1507e();
                    AbstractC6500e a2 = a.m1509c().m1542a(a);
                    try {
                        RealWebSocket.this.f33628a.m1802a(RealWebSocket.this, adVar);
                        RealWebSocket.this.m1232a("OkHttp WebSocket " + d.m1892a().m995u(), a2);
                        a.m1509c().mo1184b().setSoTimeout(0);
                        RealWebSocket.this.m1225d();
                    } catch (Exception e) {
                        RealWebSocket.this.m1234a(e, (C6415ad) null);
                    }
                } catch (ProtocolException e2) {
                    RealWebSocket.this.m1234a(e2, adVar);
                    C6448c.m1641a(adVar);
                }
            }

            @Override // okhttp3.AbstractC6433f
            /* renamed from: a */
            public void mo1215a(AbstractC6431e eVar, IOException iOException) {
                RealWebSocket.this.m1234a(iOException, (C6415ad) null);
            }
        });
    }

    /* renamed from: a */
    void m1231a(C6415ad adVar) throws ProtocolException {
        if (adVar.m1851c() == 101) {
            String b = adVar.m1852b(HttpHeaders.HEAD_KEY_CONNECTION);
            if ("Upgrade".equalsIgnoreCase(b)) {
                String b2 = adVar.m1852b("Upgrade");
                if ("websocket".equalsIgnoreCase(b2)) {
                    String b3 = adVar.m1852b("Sec-WebSocket-Accept");
                    String base64 = ByteString.encodeUtf8(this.f33632i + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").sha1().base64();
                    if (!base64.equals(b3)) {
                        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + base64 + "' but was '" + b3 + "'");
                    }
                    return;
                }
                throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + b2 + "'");
            }
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + b + "'");
        }
        throw new ProtocolException("Expected HTTP 101 response but was '" + adVar.m1851c() + " " + adVar.m1849e() + "'");
    }

    /* renamed from: a */
    public void m1232a(String str, AbstractC6500e eVar) throws IOException {
        synchronized (this) {
            this.f33638o = eVar;
            this.f33636m = new WebSocketWriter(eVar.f33660c, eVar.f33662e, this.f33630g);
            this.f33637n = new ScheduledThreadPoolExecutor(1, C6448c.m1631a(str, false));
            if (this.f33631h != 0) {
                this.f33637n.scheduleAtFixedRate(new RunnableC6499d(), this.f33631h, this.f33631h, TimeUnit.MILLISECONDS);
            }
            if (!this.f33640q.isEmpty()) {
                m1216l();
            }
        }
        this.f33635l = new WebSocketReader(eVar.f33660c, eVar.f33661d, this);
    }

    /* renamed from: d */
    public void m1225d() throws IOException {
        while (this.f33644u == -1) {
            this.f33635l.m1209a();
        }
    }

    /* renamed from: e */
    boolean m1224e() throws IOException {
        try {
            this.f33635l.m1209a();
            return this.f33644u == -1;
        } catch (Exception e) {
            m1234a(e, (C6415ad) null);
            return false;
        }
    }

    /* renamed from: a */
    void m1235a(int i, TimeUnit timeUnit) throws InterruptedException {
        this.f33637n.awaitTermination(i, timeUnit);
    }

    /* renamed from: f */
    void m1222f() throws InterruptedException {
        ScheduledFuture<?> scheduledFuture = this.f33643t;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f33637n.shutdown();
        this.f33637n.awaitTermination(10L, TimeUnit.SECONDS);
    }

    /* renamed from: g */
    synchronized int m1221g() {
        return this.f33647x;
    }

    /* renamed from: h */
    synchronized int m1220h() {
        return this.f33648y;
    }

    /* renamed from: i */
    synchronized int m1219i() {
        return this.f33649z;
    }

    @Override // okhttp3.internal.p328i.WebSocketReader.AbstractC6501a
    /* renamed from: b */
    public void mo1202b(String str) throws IOException {
        this.f33628a.m1804a(this, str);
    }

    @Override // okhttp3.internal.p328i.WebSocketReader.AbstractC6501a
    /* renamed from: b */
    public void mo1201b(ByteString byteString) throws IOException {
        this.f33628a.m1801a(this, byteString);
    }

    @Override // okhttp3.internal.p328i.WebSocketReader.AbstractC6501a
    /* renamed from: c */
    public synchronized void mo1200c(ByteString byteString) {
        if (!this.f33646w && (!this.f33642s || !this.f33640q.isEmpty())) {
            this.f33639p.add(byteString);
            m1216l();
            this.f33648y++;
        }
    }

    @Override // okhttp3.internal.p328i.WebSocketReader.AbstractC6501a
    /* renamed from: d */
    public synchronized void mo1199d(ByteString byteString) {
        this.f33649z++;
        this.f33627A = false;
    }

    @Override // okhttp3.internal.p328i.WebSocketReader.AbstractC6501a
    /* renamed from: b */
    public void mo1203b(int i, String str) {
        AbstractC6500e eVar;
        if (i != -1) {
            synchronized (this) {
                if (this.f33644u == -1) {
                    this.f33644u = i;
                    this.f33645v = str;
                    if (!this.f33642s || !this.f33640q.isEmpty()) {
                        eVar = null;
                    } else {
                        eVar = this.f33638o;
                        this.f33638o = null;
                        if (this.f33643t != null) {
                            this.f33643t.cancel(false);
                        }
                        this.f33637n.shutdown();
                    }
                } else {
                    throw new IllegalStateException("already closed");
                }
            }
            try {
                this.f33628a.m1805a(this, i, str);
                if (eVar != null) {
                    this.f33628a.m1800b(this, i, str);
                }
            } finally {
                C6448c.m1641a(eVar);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // okhttp3.WebSocket
    /* renamed from: a */
    public boolean mo1233a(String str) {
        if (str != null) {
            return m1228a(ByteString.encodeUtf8(str), 1);
        }
        throw new NullPointerException("text == null");
    }

    @Override // okhttp3.WebSocket
    /* renamed from: a */
    public boolean mo1229a(ByteString byteString) {
        if (byteString != null) {
            return m1228a(byteString, 2);
        }
        throw new NullPointerException("bytes == null");
    }

    /* renamed from: a */
    private synchronized boolean m1228a(ByteString byteString, int i) {
        if (!this.f33646w && !this.f33642s) {
            if (this.f33641r + byteString.size() > f33625d) {
                mo1237a(1001, (String) null);
                return false;
            }
            this.f33641r += byteString.size();
            this.f33640q.add(new C6498c(i, byteString));
            m1216l();
            return true;
        }
        return false;
    }

    /* renamed from: e */
    synchronized boolean m1223e(ByteString byteString) {
        if (!this.f33646w && (!this.f33642s || !this.f33640q.isEmpty())) {
            this.f33639p.add(byteString);
            m1216l();
            return true;
        }
        return false;
    }

    @Override // okhttp3.WebSocket
    /* renamed from: a */
    public boolean mo1237a(int i, String str) {
        return m1236a(i, str, 60000L);
    }

    /* renamed from: a */
    synchronized boolean m1236a(int i, String str, long j) {
        WebSocketProtocol.m1210b(i);
        ByteString byteString = null;
        if (str != null) {
            byteString = ByteString.encodeUtf8(str);
            if (byteString.size() > 123) {
                throw new IllegalArgumentException("reason.size() > 123: " + str);
            }
        }
        if (!this.f33646w && !this.f33642s) {
            this.f33642s = true;
            this.f33640q.add(new C6497b(i, byteString, j));
            m1216l();
            return true;
        }
        return false;
    }

    /* renamed from: l */
    private void m1216l() {
        if (f33623b || Thread.holdsLock(this)) {
            ScheduledExecutorService scheduledExecutorService = this.f33637n;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.execute(this.f33634k);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: j */
    boolean m1218j() throws IOException {
        String str;
        Object obj;
        int i;
        synchronized (this) {
            if (this.f33646w) {
                return false;
            }
            WebSocketWriter dVar = this.f33636m;
            ByteString poll = this.f33639p.poll();
            AbstractC6500e eVar = null;
            if (poll == null) {
                obj = this.f33640q.poll();
                if (obj instanceof C6497b) {
                    i = this.f33644u;
                    str = this.f33645v;
                    if (i != -1) {
                        AbstractC6500e eVar2 = this.f33638o;
                        this.f33638o = null;
                        this.f33637n.shutdown();
                        eVar = eVar2;
                    } else {
                        this.f33643t = this.f33637n.schedule(new RunnableC6496a(), ((C6497b) obj).f33656c, TimeUnit.MILLISECONDS);
                    }
                } else if (obj == null) {
                    return false;
                } else {
                    str = null;
                    i = -1;
                }
            } else {
                obj = null;
                str = null;
                i = -1;
            }
            try {
                if (poll != null) {
                    dVar.m1193b(poll);
                } else if (obj instanceof C6498c) {
                    ByteString byteString = ((C6498c) obj).f33658b;
                    BufferedSink a = Okio.m708a(dVar.m1198a(((C6498c) obj).f33657a, byteString.size()));
                    a.mo682g(byteString);
                    a.close();
                    synchronized (this) {
                        this.f33641r -= byteString.size();
                    }
                } else if (obj instanceof C6497b) {
                    C6497b bVar = (C6497b) obj;
                    dVar.m1196a(bVar.f33654a, bVar.f33655b);
                    if (eVar != null) {
                        this.f33628a.m1800b(this, i, str);
                    }
                } else {
                    throw new AssertionError();
                }
                return true;
            } finally {
                C6448c.m1641a(eVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RealWebSocket.java */
    /* renamed from: okhttp3.internal.i.a$d */
    /* loaded from: classes2.dex */
    public final class RunnableC6499d implements Runnable {
        RunnableC6499d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RealWebSocket.this.m1217k();
        }
    }

    /* renamed from: k */
    void m1217k() {
        synchronized (this) {
            if (!this.f33646w) {
                WebSocketWriter dVar = this.f33636m;
                int i = this.f33627A ? this.f33647x : -1;
                this.f33647x++;
                this.f33627A = true;
                if (i != -1) {
                    m1234a(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f33631h + "ms (after " + (i - 1) + " successful ping/pongs)"), (C6415ad) null);
                    return;
                }
                try {
                    dVar.m1195a(ByteString.EMPTY);
                } catch (IOException e) {
                    m1234a(e, (C6415ad) null);
                }
            }
        }
    }

    /* renamed from: a */
    public void m1234a(Exception exc, @Nullable C6415ad adVar) {
        synchronized (this) {
            if (!this.f33646w) {
                this.f33646w = true;
                AbstractC6500e eVar = this.f33638o;
                this.f33638o = null;
                if (this.f33643t != null) {
                    this.f33643t.cancel(false);
                }
                if (this.f33637n != null) {
                    this.f33637n.shutdown();
                }
                try {
                    this.f33628a.m1803a(this, exc, adVar);
                } finally {
                    C6448c.m1641a(eVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* renamed from: okhttp3.internal.i.a$c */
    /* loaded from: classes2.dex */
    public static final class C6498c {

        /* renamed from: a */
        final int f33657a;

        /* renamed from: b */
        final ByteString f33658b;

        C6498c(int i, ByteString byteString) {
            this.f33657a = i;
            this.f33658b = byteString;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* renamed from: okhttp3.internal.i.a$b */
    /* loaded from: classes2.dex */
    public static final class C6497b {

        /* renamed from: a */
        final int f33654a;

        /* renamed from: b */
        final ByteString f33655b;

        /* renamed from: c */
        final long f33656c;

        C6497b(int i, ByteString byteString, long j) {
            this.f33654a = i;
            this.f33655b = byteString;
            this.f33656c = j;
        }
    }

    /* compiled from: RealWebSocket.java */
    /* renamed from: okhttp3.internal.i.a$e */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6500e implements Closeable {

        /* renamed from: c */
        public final boolean f33660c;

        /* renamed from: d */
        public final BufferedSource f33661d;

        /* renamed from: e */
        public final BufferedSink f33662e;

        public AbstractC6500e(boolean z, BufferedSource eVar, BufferedSink dVar) {
            this.f33660c = z;
            this.f33661d = eVar;
            this.f33662e = dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* renamed from: okhttp3.internal.i.a$a */
    /* loaded from: classes2.dex */
    public final class RunnableC6496a implements Runnable {
        RunnableC6496a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RealWebSocket.this.mo1226c();
        }
    }
}
