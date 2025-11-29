package okhttp3.internal.p535j;

import com.tomatolive.library.utils.ConstantUtils;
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
import okhttp3.AbstractC19983ag;
import okhttp3.AbstractC19985ah;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20001f;
import okhttp3.AbstractC20147r;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20164z;
import okhttp3.Protocol;
import okhttp3.internal.AbstractC20008a;
import okhttp3.internal.C20026c;
import okhttp3.internal.connection.C20039f;
import okhttp3.internal.p535j.C20128c;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.ByteString;

/* renamed from: okhttp3.internal.j.a */
/* loaded from: classes3.dex */
public final class C20119a implements AbstractC19983ag, C20128c.AbstractC20129a {

    /* renamed from: b */
    static final /* synthetic */ boolean f62090b = !C20119a.class.desiredAssertionStatus();

    /* renamed from: c */
    private static final List<Protocol> f62091c = Collections.singletonList(Protocol.HTTP_1_1);

    /* renamed from: d */
    private static final long f62092d = 16777216;

    /* renamed from: e */
    private static final long f62093e = 60000;

    /* renamed from: A */
    private boolean f62094A;

    /* renamed from: a */
    final AbstractC19985ah f62095a;

    /* renamed from: f */
    private final C19971ab f62096f;

    /* renamed from: g */
    private final Random f62097g;

    /* renamed from: h */
    private final long f62098h;

    /* renamed from: i */
    private final String f62099i;

    /* renamed from: j */
    private AbstractC19999e f62100j;

    /* renamed from: k */
    private final Runnable f62101k;

    /* renamed from: l */
    private C20128c f62102l;

    /* renamed from: m */
    private C20130d f62103m;

    /* renamed from: n */
    private ScheduledExecutorService f62104n;

    /* renamed from: o */
    private AbstractC20126e f62105o;

    /* renamed from: r */
    private long f62108r;

    /* renamed from: s */
    private boolean f62109s;

    /* renamed from: t */
    private ScheduledFuture<?> f62110t;

    /* renamed from: v */
    private String f62112v;

    /* renamed from: w */
    private boolean f62113w;

    /* renamed from: x */
    private int f62114x;

    /* renamed from: y */
    private int f62115y;

    /* renamed from: z */
    private int f62116z;

    /* renamed from: p */
    private final ArrayDeque<ByteString> f62106p = new ArrayDeque<>();

    /* renamed from: q */
    private final ArrayDeque<Object> f62107q = new ArrayDeque<>();

    /* renamed from: u */
    private int f62111u = -1;

    public C20119a(C19971ab abVar, AbstractC19985ah ahVar, Random random, long j) {
        if ("GET".equals(abVar.m8569b())) {
            this.f62096f = abVar;
            this.f62095a = ahVar;
            this.f62097g = random;
            this.f62098h = j;
            byte[] bArr = new byte[16];
            random.nextBytes(bArr);
            this.f62099i = ByteString.m7513of(bArr).base64();
            this.f62101k = new Runnable() { // from class: okhttp3.internal.j.a.1
                @Override // java.lang.Runnable
                public void run() {
                    do {
                        try {
                        } catch (IOException e) {
                            C20119a.this.m7922a(e, (C19977ad) null);
                            return;
                        }
                    } while (C20119a.this.m7906j());
                }
            };
            return;
        }
        throw new IllegalArgumentException("Request must be GET: " + abVar.m8569b());
    }

    @Override // okhttp3.AbstractC19983ag
    /* renamed from: a */
    public C19971ab mo7926a() {
        return this.f62096f;
    }

    @Override // okhttp3.AbstractC19983ag
    /* renamed from: b */
    public synchronized long mo7915b() {
        return this.f62108r;
    }

    @Override // okhttp3.AbstractC19983ag
    /* renamed from: c */
    public void mo7914c() {
        this.f62100j.mo8428c();
    }

    /* renamed from: a */
    public void m7918a(C20164z zVar) {
        C20164z c = zVar.m7599B().m7535a(AbstractC20147r.f62249a).m7549a(f62091c).m7525c();
        final C19971ab d = this.f62096f.m8564f().m8557a("Upgrade", "websocket").m8557a("Connection", "Upgrade").m8557a("Sec-WebSocket-Key", this.f62099i).m8557a("Sec-WebSocket-Version", "13").m8544d();
        this.f62100j = AbstractC20008a.f61594a.mo7556a(c, d);
        this.f62100j.mo8425f().mo7312F_();
        this.f62100j.mo8430a(new AbstractC20001f() { // from class: okhttp3.internal.j.a.2
            @Override // okhttp3.AbstractC20001f
            public void onResponse(AbstractC19999e eVar, C19977ad adVar) {
                try {
                    C20119a.this.m7919a(adVar);
                    C20039f a = AbstractC20008a.f61594a.mo7566a(eVar);
                    a.m8245e();
                    AbstractC20126e a2 = a.m8247c().m8280a(a);
                    try {
                        C20119a.this.f62095a.mo8487a(C20119a.this, adVar);
                        C20119a.this.m7920a("OkHttp WebSocket " + d.m8572a().m7680u(), a2);
                        a.m8247c().mo7874b().setSoTimeout(0);
                        C20119a.this.m7913d();
                    } catch (Exception e) {
                        C20119a.this.m7922a(e, (C19977ad) null);
                    }
                } catch (ProtocolException e2) {
                    C20119a.this.m7922a(e2, adVar);
                    C20026c.m8336a(adVar);
                }
            }

            @Override // okhttp3.AbstractC20001f
            public void onFailure(AbstractC19999e eVar, IOException iOException) {
                C20119a.this.m7922a(iOException, (C19977ad) null);
            }
        });
    }

    /* renamed from: a */
    void m7919a(C19977ad adVar) throws ProtocolException {
        if (adVar.m8536c() == 101) {
            String b = adVar.m8537b("Connection");
            if ("Upgrade".equalsIgnoreCase(b)) {
                String b2 = adVar.m8537b("Upgrade");
                if ("websocket".equalsIgnoreCase(b2)) {
                    String b3 = adVar.m8537b("Sec-WebSocket-Accept");
                    String base64 = ByteString.encodeUtf8(this.f62099i + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").sha1().base64();
                    if (!base64.equals(b3)) {
                        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + base64 + "' but was '" + b3 + "'");
                    }
                    return;
                }
                throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + b2 + "'");
            }
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + b + "'");
        }
        throw new ProtocolException("Expected HTTP 101 response but was '" + adVar.m8536c() + ConstantUtils.PLACEHOLDER_STR_ONE + adVar.m8534e() + "'");
    }

    /* renamed from: a */
    public void m7920a(String str, AbstractC20126e eVar) throws IOException {
        synchronized (this) {
            this.f62105o = eVar;
            this.f62103m = new C20130d(eVar.f62127c, eVar.f62129e, this.f62097g);
            this.f62104n = new ScheduledThreadPoolExecutor(1, C20026c.m8326a(str, false));
            if (this.f62098h != 0) {
                this.f62104n.scheduleAtFixedRate(new RunnableC20125d(), this.f62098h, this.f62098h, TimeUnit.MILLISECONDS);
            }
            if (!this.f62107q.isEmpty()) {
                m7904l();
            }
        }
        this.f62102l = new C20128c(eVar.f62127c, eVar.f62128d, this);
    }

    /* renamed from: d */
    public void m7913d() throws IOException {
        while (this.f62111u == -1) {
            this.f62102l.m7899a();
        }
    }

    /* renamed from: e */
    boolean m7912e() throws IOException {
        try {
            this.f62102l.m7899a();
            return this.f62111u == -1;
        } catch (Exception e) {
            m7922a(e, (C19977ad) null);
            return false;
        }
    }

    /* renamed from: a */
    void m7923a(int i, TimeUnit timeUnit) throws InterruptedException {
        this.f62104n.awaitTermination(i, timeUnit);
    }

    /* renamed from: f */
    void m7910f() throws InterruptedException {
        ScheduledFuture<?> scheduledFuture = this.f62110t;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f62104n.shutdown();
        this.f62104n.awaitTermination(10L, TimeUnit.SECONDS);
    }

    /* renamed from: g */
    synchronized int m7909g() {
        return this.f62114x;
    }

    /* renamed from: h */
    synchronized int m7908h() {
        return this.f62115y;
    }

    /* renamed from: i */
    synchronized int m7907i() {
        return this.f62116z;
    }

    @Override // okhttp3.internal.p535j.C20128c.AbstractC20129a
    /* renamed from: b */
    public void mo7892b(String str) throws IOException {
        this.f62095a.mo8489a(this, str);
    }

    @Override // okhttp3.internal.p535j.C20128c.AbstractC20129a
    /* renamed from: b */
    public void mo7891b(ByteString byteString) throws IOException {
        this.f62095a.mo8486a(this, byteString);
    }

    @Override // okhttp3.internal.p535j.C20128c.AbstractC20129a
    /* renamed from: c */
    public synchronized void mo7890c(ByteString byteString) {
        if (!this.f62113w && (!this.f62109s || !this.f62107q.isEmpty())) {
            this.f62106p.add(byteString);
            m7904l();
            this.f62115y++;
        }
    }

    @Override // okhttp3.internal.p535j.C20128c.AbstractC20129a
    /* renamed from: d */
    public synchronized void mo7889d(ByteString byteString) {
        this.f62116z++;
        this.f62094A = false;
    }

    @Override // okhttp3.internal.p535j.C20128c.AbstractC20129a
    /* renamed from: b */
    public void mo7893b(int i, String str) {
        AbstractC20126e eVar;
        if (i != -1) {
            synchronized (this) {
                if (this.f62111u == -1) {
                    this.f62111u = i;
                    this.f62112v = str;
                    if (!this.f62109s || !this.f62107q.isEmpty()) {
                        eVar = null;
                    } else {
                        eVar = this.f62105o;
                        this.f62105o = null;
                        if (this.f62110t != null) {
                            this.f62110t.cancel(false);
                        }
                        this.f62104n.shutdown();
                    }
                } else {
                    throw new IllegalStateException("already closed");
                }
            }
            try {
                this.f62095a.mo8490a(this, i, str);
                if (eVar != null) {
                    this.f62095a.mo8485b(this, i, str);
                }
            } finally {
                C20026c.m8336a(eVar);
            }
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // okhttp3.AbstractC19983ag
    /* renamed from: a */
    public boolean mo7921a(String str) {
        if (str != null) {
            return m7916a(ByteString.encodeUtf8(str), 1);
        }
        throw new NullPointerException("text == null");
    }

    @Override // okhttp3.AbstractC19983ag
    /* renamed from: a */
    public boolean mo7917a(ByteString byteString) {
        if (byteString != null) {
            return m7916a(byteString, 2);
        }
        throw new NullPointerException("bytes == null");
    }

    /* renamed from: a */
    private synchronized boolean m7916a(ByteString byteString, int i) {
        if (!this.f62113w && !this.f62109s) {
            if (this.f62108r + byteString.size() > f62092d) {
                mo7925a(1001, (String) null);
                return false;
            }
            this.f62108r += byteString.size();
            this.f62107q.add(new C20124c(i, byteString));
            m7904l();
            return true;
        }
        return false;
    }

    /* renamed from: e */
    synchronized boolean m7911e(ByteString byteString) {
        if (!this.f62113w && (!this.f62109s || !this.f62107q.isEmpty())) {
            this.f62106p.add(byteString);
            m7904l();
            return true;
        }
        return false;
    }

    @Override // okhttp3.AbstractC19983ag
    /* renamed from: a */
    public boolean mo7925a(int i, String str) {
        return m7924a(i, str, 60000L);
    }

    /* renamed from: a */
    synchronized boolean m7924a(int i, String str, long j) {
        C20127b.m7900b(i);
        ByteString byteString = null;
        if (str != null) {
            byteString = ByteString.encodeUtf8(str);
            if (byteString.size() > 123) {
                throw new IllegalArgumentException("reason.size() > 123: " + str);
            }
        }
        if (!this.f62113w && !this.f62109s) {
            this.f62109s = true;
            this.f62107q.add(new C20123b(i, byteString, j));
            m7904l();
            return true;
        }
        return false;
    }

    /* renamed from: l */
    private void m7904l() {
        if (f62090b || Thread.holdsLock(this)) {
            ScheduledExecutorService scheduledExecutorService = this.f62104n;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.execute(this.f62101k);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[Catch: all -> 0x00a5, TRY_ENTER, TryCatch #1 {all -> 0x00a5, blocks: (B:23:0x0052, B:24:0x0056, B:26:0x005a, B:27:0x0076, B:31:0x0086, B:33:0x008a, B:35:0x0095, B:38:0x009f, B:39:0x00a4, B:28:0x0077, B:29:0x0081), top: B:46:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[Catch: all -> 0x00a5, TryCatch #1 {all -> 0x00a5, blocks: (B:23:0x0052, B:24:0x0056, B:26:0x005a, B:27:0x0076, B:31:0x0086, B:33:0x008a, B:35:0x0095, B:38:0x009f, B:39:0x00a4, B:28:0x0077, B:29:0x0081), top: B:46:0x0050 }] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean m7906j() throws java.io.IOException {
        /*
            r11 = this;
            monitor-enter(r11)
            boolean r0 = r11.f62113w     // Catch: java.lang.Throwable -> Laa
            r1 = 0
            if (r0 == 0) goto L8
            monitor-exit(r11)     // Catch: java.lang.Throwable -> Laa
            return r1
        L8:
            okhttp3.internal.j.d r0 = r11.f62103m     // Catch: java.lang.Throwable -> Laa
            java.util.ArrayDeque<okio.ByteString> r2 = r11.f62106p     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r2 = r2.poll()     // Catch: java.lang.Throwable -> Laa
            okio.ByteString r2 = (okio.ByteString) r2     // Catch: java.lang.Throwable -> Laa
            r3 = -1
            r4 = 0
            if (r2 != 0) goto L4c
            java.util.ArrayDeque<java.lang.Object> r5 = r11.f62107q     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r5 = r5.poll()     // Catch: java.lang.Throwable -> Laa
            boolean r6 = r5 instanceof okhttp3.internal.p535j.C20119a.C20123b     // Catch: java.lang.Throwable -> Laa
            if (r6 == 0) goto L46
            int r1 = r11.f62111u     // Catch: java.lang.Throwable -> Laa
            java.lang.String r6 = r11.f62112v     // Catch: java.lang.Throwable -> Laa
            if (r1 == r3) goto L31
            okhttp3.internal.j.a$e r3 = r11.f62105o     // Catch: java.lang.Throwable -> Laa
            r11.f62105o = r4     // Catch: java.lang.Throwable -> Laa
            java.util.concurrent.ScheduledExecutorService r4 = r11.f62104n     // Catch: java.lang.Throwable -> Laa
            r4.shutdown()     // Catch: java.lang.Throwable -> Laa
            r4 = r3
            goto L4f
        L31:
            java.util.concurrent.ScheduledExecutorService r3 = r11.f62104n     // Catch: java.lang.Throwable -> Laa
            okhttp3.internal.j.a$a r7 = new okhttp3.internal.j.a$a     // Catch: java.lang.Throwable -> Laa
            r7.<init>()     // Catch: java.lang.Throwable -> Laa
            r8 = r5
            okhttp3.internal.j.a$b r8 = (okhttp3.internal.p535j.C20119a.C20123b) r8     // Catch: java.lang.Throwable -> Laa
            long r8 = r8.f62123c     // Catch: java.lang.Throwable -> Laa
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> Laa
            java.util.concurrent.ScheduledFuture r3 = r3.schedule(r7, r8, r10)     // Catch: java.lang.Throwable -> Laa
            r11.f62110t = r3     // Catch: java.lang.Throwable -> Laa
            goto L4f
        L46:
            if (r5 != 0) goto L4a
            monitor-exit(r11)     // Catch: java.lang.Throwable -> Laa
            return r1
        L4a:
            r6 = r4
            goto L4e
        L4c:
            r5 = r4
            r6 = r5
        L4e:
            r1 = -1
        L4f:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> Laa
            if (r2 == 0) goto L56
            r0.m7883b(r2)     // Catch: java.lang.Throwable -> La5
            goto L9a
        L56:
            boolean r2 = r5 instanceof okhttp3.internal.p535j.C20119a.C20124c     // Catch: java.lang.Throwable -> La5
            if (r2 == 0) goto L86
            r1 = r5
            okhttp3.internal.j.a$c r1 = (okhttp3.internal.p535j.C20119a.C20124c) r1     // Catch: java.lang.Throwable -> La5
            okio.ByteString r1 = r1.f62125b     // Catch: java.lang.Throwable -> La5
            okhttp3.internal.j.a$c r5 = (okhttp3.internal.p535j.C20119a.C20124c) r5     // Catch: java.lang.Throwable -> La5
            int r2 = r5.f62124a     // Catch: java.lang.Throwable -> La5
            int r3 = r1.size()     // Catch: java.lang.Throwable -> La5
            long r5 = (long) r3     // Catch: java.lang.Throwable -> La5
            okio.v r0 = r0.m7888a(r2, r5)     // Catch: java.lang.Throwable -> La5
            okio.d r0 = okio.C20188o.m7402a(r0)     // Catch: java.lang.Throwable -> La5
            r0.mo7376g(r1)     // Catch: java.lang.Throwable -> La5
            r0.close()     // Catch: java.lang.Throwable -> La5
            monitor-enter(r11)     // Catch: java.lang.Throwable -> La5
            long r2 = r11.f62108r     // Catch: java.lang.Throwable -> L83
            int r0 = r1.size()     // Catch: java.lang.Throwable -> L83
            long r0 = (long) r0     // Catch: java.lang.Throwable -> L83
            long r2 = r2 - r0
            r11.f62108r = r2     // Catch: java.lang.Throwable -> L83
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L83
            goto L9a
        L83:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L83
            throw r0     // Catch: java.lang.Throwable -> La5
        L86:
            boolean r2 = r5 instanceof okhttp3.internal.p535j.C20119a.C20123b     // Catch: java.lang.Throwable -> La5
            if (r2 == 0) goto L9f
            okhttp3.internal.j.a$b r5 = (okhttp3.internal.p535j.C20119a.C20123b) r5     // Catch: java.lang.Throwable -> La5
            int r2 = r5.f62121a     // Catch: java.lang.Throwable -> La5
            okio.ByteString r3 = r5.f62122b     // Catch: java.lang.Throwable -> La5
            r0.m7886a(r2, r3)     // Catch: java.lang.Throwable -> La5
            if (r4 == 0) goto L9a
            okhttp3.ah r0 = r11.f62095a     // Catch: java.lang.Throwable -> La5
            r0.mo8485b(r11, r1, r6)     // Catch: java.lang.Throwable -> La5
        L9a:
            r0 = 1
            okhttp3.internal.C20026c.m8336a(r4)
            return r0
        L9f:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> La5
            r0.<init>()     // Catch: java.lang.Throwable -> La5
            throw r0     // Catch: java.lang.Throwable -> La5
        La5:
            r0 = move-exception
            okhttp3.internal.C20026c.m8336a(r4)
            throw r0
        Laa:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> Laa
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p535j.C20119a.m7906j():boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.internal.j.a$d */
    /* loaded from: classes.dex */
    public final class RunnableC20125d implements Runnable {
        RunnableC20125d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20119a.this.m7905k();
        }
    }

    /* renamed from: k */
    void m7905k() {
        synchronized (this) {
            if (!this.f62113w) {
                C20130d dVar = this.f62103m;
                int i = this.f62094A ? this.f62114x : -1;
                this.f62114x++;
                this.f62094A = true;
                if (i != -1) {
                    m7922a(new SocketTimeoutException("sent ping but didn't receive pong within " + this.f62098h + "ms (after " + (i - 1) + " successful ping/pongs)"), (C19977ad) null);
                    return;
                }
                try {
                    dVar.m7885a(ByteString.EMPTY);
                } catch (IOException e) {
                    m7922a(e, (C19977ad) null);
                }
            }
        }
    }

    /* renamed from: a */
    public void m7922a(Exception exc, @Nullable C19977ad adVar) {
        synchronized (this) {
            if (!this.f62113w) {
                this.f62113w = true;
                AbstractC20126e eVar = this.f62105o;
                this.f62105o = null;
                if (this.f62110t != null) {
                    this.f62110t.cancel(false);
                }
                if (this.f62104n != null) {
                    this.f62104n.shutdown();
                }
                try {
                    this.f62095a.mo8488a(this, exc, adVar);
                } finally {
                    C20026c.m8336a(eVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: okhttp3.internal.j.a$c */
    /* loaded from: classes.dex */
    public static final class C20124c {

        /* renamed from: a */
        final int f62124a;

        /* renamed from: b */
        final ByteString f62125b;

        C20124c(int i, ByteString byteString) {
            this.f62124a = i;
            this.f62125b = byteString;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: okhttp3.internal.j.a$b */
    /* loaded from: classes.dex */
    public static final class C20123b {

        /* renamed from: a */
        final int f62121a;

        /* renamed from: b */
        final ByteString f62122b;

        /* renamed from: c */
        final long f62123c;

        C20123b(int i, ByteString byteString, long j) {
            this.f62121a = i;
            this.f62122b = byteString;
            this.f62123c = j;
        }
    }

    /* renamed from: okhttp3.internal.j.a$e */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC20126e implements Closeable {

        /* renamed from: c */
        public final boolean f62127c;

        /* renamed from: d */
        public final AbstractC20178e f62128d;

        /* renamed from: e */
        public final AbstractC20177d f62129e;

        public AbstractC20126e(boolean z, AbstractC20178e eVar, AbstractC20177d dVar) {
            this.f62127c = z;
            this.f62128d = eVar;
            this.f62129e = dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: okhttp3.internal.j.a$a */
    /* loaded from: classes.dex */
    public final class RunnableC20122a implements Runnable {
        RunnableC20122a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20119a.this.mo7914c();
        }
    }
}
