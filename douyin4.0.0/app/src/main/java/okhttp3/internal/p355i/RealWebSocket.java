package okhttp3.internal.p355i;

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
import okhttp3.AbstractC7499e;
import okhttp3.AbstractC7501f;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.C7516c;
import okhttp3.internal.Internal;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p355i.WebSocketReader;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

/* renamed from: okhttp3.internal.i.a */
/* loaded from: classes2.dex */
public final class RealWebSocket implements WebSocket, WebSocketReader.AbstractC7569a {

    /* renamed from: b */
    static final /* synthetic */ boolean f37141b = !RealWebSocket.class.desiredAssertionStatus();

    /* renamed from: c */
    private static final List<Protocol> f37142c = Collections.singletonList(Protocol.HTTP_1_1);

    /* renamed from: d */
    private static final long f37143d = 16777216;

    /* renamed from: e */
    private static final long f37144e = 60000;

    /* renamed from: A */
    private boolean f37145A;

    /* renamed from: a */
    final WebSocketListener f37146a;

    /* renamed from: f */
    private final C7478ab f37147f;

    /* renamed from: g */
    private final Random f37148g;

    /* renamed from: h */
    private final long f37149h;

    /* renamed from: i */
    private final String f37150i;

    /* renamed from: j */
    private AbstractC7499e f37151j;

    /* renamed from: k */
    private final Runnable f37152k;

    /* renamed from: l */
    private WebSocketReader f37153l;

    /* renamed from: m */
    private WebSocketWriter f37154m;

    /* renamed from: n */
    private ScheduledExecutorService f37155n;

    /* renamed from: o */
    private AbstractC7568e f37156o;

    /* renamed from: r */
    private long f37159r;

    /* renamed from: s */
    private boolean f37160s;

    /* renamed from: t */
    private ScheduledFuture<?> f37161t;

    /* renamed from: v */
    private String f37163v;

    /* renamed from: w */
    private boolean f37164w;

    /* renamed from: x */
    private int f37165x;

    /* renamed from: y */
    private int f37166y;

    /* renamed from: z */
    private int f37167z;

    /* renamed from: p */
    private final ArrayDeque<ByteString> f37157p = new ArrayDeque<>();

    /* renamed from: q */
    private final ArrayDeque<Object> f37158q = new ArrayDeque<>();

    /* renamed from: u */
    private int f37162u = -1;

    public RealWebSocket(C7478ab abVar, WebSocketListener ahVar, Random random, long j) {
        if ("GET".equals(abVar.m1889b())) {
            this.f37147f = abVar;
            this.f37146a = ahVar;
            this.f37148g = random;
            this.f37149h = j;
            byte[] bArr = new byte[16];
            random.nextBytes(bArr);
            this.f37150i = ByteString.m824of(bArr).base64();
            this.f37152k = new Runnable() { // from class: okhttp3.internal.i.a.1
                @Override // java.lang.Runnable
                public void run() {
                    do {
                        try {
                        } catch (IOException e) {
                            RealWebSocket.this.m1234a(e, (C7483ad) null);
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
    public C7478ab mo1238a() {
        return this.f37147f;
    }

    @Override // okhttp3.WebSocket
    /* renamed from: b */
    public synchronized long mo1227b() {
        return this.f37159r;
    }

    @Override // okhttp3.WebSocket
    /* renamed from: c */
    public void mo1226c() {
        this.f37151j.mo1743c();
    }

    /* renamed from: a */
    public void m1230a(OkHttpClient zVar) {
        OkHttpClient c = zVar.m911B().m847a(EventListener.f37295a).m861a(f37142c).m837c();
        final C7478ab d = this.f37147f.m1884f().m1877a("Upgrade", "websocket").m1877a(HttpHeaders.HEAD_KEY_CONNECTION, "Upgrade").m1877a("Sec-WebSocket-Key", this.f37150i).m1877a("Sec-WebSocket-Version", "13").m1864d();
        this.f37151j = Internal.f36645a.mo868a(c, d);
        this.f37151j.mo1740f().aw_();
        this.f37151j.mo1745a(new AbstractC7501f() { // from class: okhttp3.internal.i.a.2
            @Override // okhttp3.AbstractC7501f
            /* renamed from: a */
            public void mo1214a(AbstractC7499e eVar, C7483ad adVar) {
                try {
                    RealWebSocket.this.m1231a(adVar);
                    StreamAllocation a = Internal.f36645a.mo878a(eVar);
                    a.m1507e();
                    AbstractC7568e a2 = a.m1509c().m1542a(a);
                    try {
                        RealWebSocket.this.f37146a.m1802a(RealWebSocket.this, adVar);
                        RealWebSocket.this.m1232a("OkHttp WebSocket " + d.m1892a().m995u(), a2);
                        a.m1509c().mo1184b().setSoTimeout(0);
                        RealWebSocket.this.m1225d();
                    } catch (Exception e) {
                        RealWebSocket.this.m1234a(e, (C7483ad) null);
                    }
                } catch (ProtocolException e2) {
                    RealWebSocket.this.m1234a(e2, adVar);
                    C7516c.m1641a(adVar);
                }
            }

            @Override // okhttp3.AbstractC7501f
            /* renamed from: a */
            public void mo1215a(AbstractC7499e eVar, IOException iOException) {
                RealWebSocket.this.m1234a(iOException, (C7483ad) null);
            }
        });
    }

    /* renamed from: a */
    void m1231a(C7483ad adVar) throws ProtocolException {
        if (adVar.m1851c() == 101) {
            String b = adVar.m1852b(HttpHeaders.HEAD_KEY_CONNECTION);
            if ("Upgrade".equalsIgnoreCase(b)) {
                String b2 = adVar.m1852b("Upgrade");
                if ("websocket".equalsIgnoreCase(b2)) {
                    String b3 = adVar.m1852b("Sec-WebSocket-Accept");
                    String base64 = ByteString.encodeUtf8(this.f37150i + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").sha1().base64();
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
    public void m1232a(String str, AbstractC7568e eVar) throws IOException {
        synchronized (this) {
            this.f37156o = eVar;
            this.f37154m = new WebSocketWriter(eVar.f37178c, eVar.f37180e, this.f37148g);
            this.f37155n = new ScheduledThreadPoolExecutor(1, C7516c.m1631a(str, false));
            if (this.f37149h != 0) {
                this.f37155n.scheduleAtFixedRate(new RunnableC7567d(), this.f37149h, this.f37149h, TimeUnit.MILLISECONDS);
            }
            if (!this.f37158q.isEmpty()) {
                m1216l();
            }
        }
        this.f37153l = new WebSocketReader(eVar.f37178c, eVar.f37179d, this);
    }

    /* renamed from: d */
    public void m1225d() throws IOException {
        while (this.f37162u == -1) {
            this.f37153l.m1209a();
        }
    }

    /* renamed from: e */
    boolean m1224e() throws IOException {
        try {
            this.f37153l.m1209a();
            return this.f37162u == -1;
        } catch (Exception e) {
            m1234a(e, (C7483ad) null);
            return false;
        }
    }

    /* renamed from: a */
    void m1235a(int i, TimeUnit timeUnit) throws InterruptedException {
        this.f37155n.awaitTermination(i, timeUnit);
    }

    /* renamed from: f */
    void m1222f() throws InterruptedException {
        ScheduledFuture<?> scheduledFuture = this.f37161t;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f37155n.shutdown();
        this.f37155n.awaitTermination(10L, TimeUnit.SECONDS);
    }

    /* renamed from: g */
    synchronized int m1221g() {
        return this.f37165x;
    }

    /* renamed from: h */
    synchronized int m1220h() {
        return this.f37166y;
    }

    /* renamed from: i */
    synchronized int m1219i() {
        return this.f37167z;
    }

    @Override // okhttp3.internal.p355i.WebSocketReader.AbstractC7569a
    /* renamed from: b */
    public void mo1202b(String str) throws IOException {
        this.f37146a.m1804a(this, str);
    }

    @Override // okhttp3.internal.p355i.WebSocketReader.AbstractC7569a
    /* renamed from: b */
    public void mo1201b(ByteString byteString) throws IOException {
        this.f37146a.m1801a(this, byteString);
    }

    @Override // okhttp3.internal.p355i.WebSocketReader.AbstractC7569a
    /* renamed from: c */
    public synchronized void mo1200c(ByteString byteString) {
        if (!this.f37164w && (!this.f37160s || !this.f37158q.isEmpty())) {
            this.f37157p.add(byteString);
            m1216l();
            this.f37166y++;
        }
    }

    @Override // okhttp3.internal.p355i.WebSocketReader.AbstractC7569a
    /* renamed from: d */
    public synchronized void mo1199d(ByteString byteString) {
        this.f37167z++;
        this.f37145A = false;
    }

    @Override // okhttp3.internal.p355i.WebSocketReader.AbstractC7569a
    /* renamed from: b */
    public void mo1203b(int i, String str) {
        AbstractC7568e eVar;
        if (i != -1) {
            synchronized (this) {
                if (this.f37162u == -1) {
                    this.f37162u = i;
                    this.f37163v = str;
                    if (!this.f37160s || !this.f37158q.isEmpty()) {
                        eVar = null;
                    } else {
                        eVar = this.f37156o;
                        this.f37156o = null;
                        if (this.f37161t != null) {
                            this.f37161t.cancel(false);
                        }
                        this.f37155n.shutdown();
                    }
                } else {
                    throw new IllegalStateException("already closed");
                }
            }
            try {
                this.f37146a.m1805a(this, i, str);
                if (eVar != null) {
                    this.f37146a.m1800b(this, i, str);
                }
            } finally {
                C7516c.m1641a(eVar);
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
        if (!this.f37164w && !this.f37160s) {
            if (this.f37159r + byteString.size() > f37143d) {
                mo1237a(1001, (String) null);
                return false;
            }
            this.f37159r += byteString.size();
            this.f37158q.add(new C7566c(i, byteString));
            m1216l();
            return true;
        }
        return false;
    }

    /* renamed from: e */
    synchronized boolean m1223e(ByteString byteString) {
        if (!this.f37164w && (!this.f37160s || !this.f37158q.isEmpty())) {
            this.f37157p.add(byteString);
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
        if (!this.f37164w && !this.f37160s) {
            this.f37160s = true;
            this.f37158q.add(new C7565b(i, byteString, j));
            m1216l();
            return true;
        }
        return false;
    }

    /* renamed from: l */
    private void m1216l() {
        if (f37141b || Thread.holdsLock(this)) {
            ScheduledExecutorService scheduledExecutorService = this.f37155n;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.execute(this.f37152k);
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
            if (this.f37164w) {
                return false;
            }
            WebSocketWriter dVar = this.f37154m;
            ByteString poll = this.f37157p.poll();
            AbstractC7568e eVar = null;
            if (poll == null) {
                obj = this.f37158q.poll();
                if (obj instanceof C7565b) {
                    i = this.f37162u;
                    str = this.f37163v;
                    if (i != -1) {
                        AbstractC7568e eVar2 = this.f37156o;
                        this.f37156o = null;
                        this.f37155n.shutdown();
                        eVar = eVar2;
                    } else {
                        this.f37161t = this.f37155n.schedule(new RunnableC7564a(), ((C7565b) obj).f37174c, TimeUnit.MILLISECONDS);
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
                } else if (obj instanceof C7566c) {
                    ByteString byteString = ((C7566c) obj).f37176b;
                    BufferedSink a = Okio.m708a(dVar.m1198a(((C7566c) obj).f37175a, byteString.size()));
                    a.mo682g(byteString);
                    a.close();
                    synchronized (this) {
                        this.f37159r -= byteString.size();
                    }
                } else if (obj instanceof C7565b) {
                    C7565b bVar = (C7565b) obj;
                    dVar.m1196a(bVar.f37172a, bVar.f37173b);
                    if (eVar != null) {
                        this.f37146a.m1800b(this, i, str);
                    }
                } else {
                    throw new AssertionError();
                }
                return true;
            } finally {
                C7516c.m1641a(eVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RealWebSocket.java */
    /* renamed from: okhttp3.internal.i.a$d */
    /* loaded from: classes2.dex */
    public final class RunnableC7567d implements Runnable {
        RunnableC7567d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RealWebSocket.this.m1217k();
        }
    }

    /* renamed from: k */
    void m1217k() {
        synchronized (this) {
            if (!this.f37164w) {
                WebSocketWriter dVar = this.f37154m;
                int i = this.f37145A ? this.f37165x : -1;
                this.f37165x++;
                this.f37145A = true;
                if (i != -1) {
                    m1234a(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f37149h + "ms (after " + (i - 1) + " successful ping/pongs)"), (C7483ad) null);
                    return;
                }
                try {
                    dVar.m1195a(ByteString.EMPTY);
                } catch (IOException e) {
                    m1234a(e, (C7483ad) null);
                }
            }
        }
    }

    /* renamed from: a */
    public void m1234a(Exception exc, @Nullable C7483ad adVar) {
        synchronized (this) {
            if (!this.f37164w) {
                this.f37164w = true;
                AbstractC7568e eVar = this.f37156o;
                this.f37156o = null;
                if (this.f37161t != null) {
                    this.f37161t.cancel(false);
                }
                if (this.f37155n != null) {
                    this.f37155n.shutdown();
                }
                try {
                    this.f37146a.m1803a(this, exc, adVar);
                } finally {
                    C7516c.m1641a(eVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* renamed from: okhttp3.internal.i.a$c */
    /* loaded from: classes2.dex */
    public static final class C7566c {

        /* renamed from: a */
        final int f37175a;

        /* renamed from: b */
        final ByteString f37176b;

        C7566c(int i, ByteString byteString) {
            this.f37175a = i;
            this.f37176b = byteString;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* renamed from: okhttp3.internal.i.a$b */
    /* loaded from: classes2.dex */
    public static final class C7565b {

        /* renamed from: a */
        final int f37172a;

        /* renamed from: b */
        final ByteString f37173b;

        /* renamed from: c */
        final long f37174c;

        C7565b(int i, ByteString byteString, long j) {
            this.f37172a = i;
            this.f37173b = byteString;
            this.f37174c = j;
        }
    }

    /* compiled from: RealWebSocket.java */
    /* renamed from: okhttp3.internal.i.a$e */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC7568e implements Closeable {

        /* renamed from: c */
        public final boolean f37178c;

        /* renamed from: d */
        public final BufferedSource f37179d;

        /* renamed from: e */
        public final BufferedSink f37180e;

        public AbstractC7568e(boolean z, BufferedSource eVar, BufferedSink dVar) {
            this.f37178c = z;
            this.f37179d = eVar;
            this.f37180e = dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealWebSocket.java */
    /* renamed from: okhttp3.internal.i.a$a */
    /* loaded from: classes2.dex */
    public final class RunnableC7564a implements Runnable {
        RunnableC7564a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RealWebSocket.this.mo1226c();
        }
    }
}
