package okhttp3.internal.http2;

import com.lody.virtual.helper.memory.SKWinNTUtils;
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
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.NamedRunnable;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;

/* loaded from: classes3.dex */
public final class Http2Connection implements Closeable {

    /* renamed from: a */
    public static final ExecutorService f41948a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), Util.m3062a("OkHttp Http2Connection", true));

    /* renamed from: b */
    public final boolean f41949b;

    /* renamed from: c */
    public final Listener f41950c;

    /* renamed from: e */
    public final String f41952e;

    /* renamed from: f */
    public int f41953f;

    /* renamed from: g */
    public int f41954g;

    /* renamed from: h */
    public boolean f41955h;

    /* renamed from: i */
    public final ScheduledExecutorService f41956i;

    /* renamed from: j */
    public final ExecutorService f41957j;

    /* renamed from: k */
    public final PushObserver f41958k;

    /* renamed from: t */
    public long f41967t;

    /* renamed from: w */
    public final Socket f41970w;

    /* renamed from: x */
    public final Http2Writer f41971x;

    /* renamed from: y */
    public final ReaderRunnable f41972y;

    /* renamed from: d */
    public final Map<Integer, Http2Stream> f41951d = new LinkedHashMap();

    /* renamed from: l */
    public long f41959l = 0;

    /* renamed from: m */
    public long f41960m = 0;

    /* renamed from: n */
    public long f41961n = 0;

    /* renamed from: o */
    public long f41962o = 0;

    /* renamed from: p */
    public long f41963p = 0;

    /* renamed from: q */
    public long f41964q = 0;

    /* renamed from: r */
    public long f41965r = 0;

    /* renamed from: s */
    public long f41966s = 0;

    /* renamed from: u */
    public Settings f41968u = new Settings();

    /* renamed from: v */
    public final Settings f41969v = new Settings();

    /* renamed from: z */
    public final Set<Integer> f41973z = new LinkedHashSet();

    /* loaded from: classes3.dex */
    final class IntervalPingRunnable extends NamedRunnable {
        public IntervalPingRunnable() {
            super("OkHttp %s ping", Http2Connection.this.f41952e);
        }

        @Override // okhttp3.internal.NamedRunnable
        /* renamed from: b */
        public void mo2749b() {
            boolean z;
            synchronized (Http2Connection.this) {
                if (Http2Connection.this.f41960m < Http2Connection.this.f41959l) {
                    z = true;
                } else {
                    Http2Connection.m2763d(Http2Connection.this);
                    z = false;
                }
            }
            if (z) {
                Http2Connection.this.m2783a((IOException) null);
            } else {
                Http2Connection.this.m2774a(false, 1, 0);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static abstract class Listener {

        /* renamed from: a */
        public static final Listener f41997a = new Listener() { // from class: okhttp3.internal.http2.Http2Connection.Listener.1
            @Override // okhttp3.internal.http2.Http2Connection.Listener
            /* renamed from: a */
            public void mo2751a(Http2Stream http2Stream) throws IOException {
                http2Stream.m2708a(ErrorCode.REFUSED_STREAM, (IOException) null);
            }
        };

        /* renamed from: a */
        public void mo2752a(Http2Connection http2Connection) {
        }

        /* renamed from: a */
        public abstract void mo2751a(Http2Stream http2Stream) throws IOException;
    }

    /* loaded from: classes3.dex */
    final class PingRunnable extends NamedRunnable {

        /* renamed from: b */
        public final boolean f41998b;

        /* renamed from: c */
        public final int f41999c;

        /* renamed from: d */
        public final int f42000d;

        public PingRunnable(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", Http2Connection.this.f41952e, Integer.valueOf(i), Integer.valueOf(i2));
            this.f41998b = z;
            this.f41999c = i;
            this.f42000d = i2;
        }

        @Override // okhttp3.internal.NamedRunnable
        /* renamed from: b */
        public void mo2749b() {
            Http2Connection.this.m2774a(this.f41998b, this.f41999c, this.f42000d);
        }
    }

    public Http2Connection(Builder builder) {
        this.f41958k = builder.f41994f;
        boolean z = builder.f41995g;
        this.f41949b = z;
        this.f41950c = builder.f41993e;
        this.f41954g = z ? 1 : 2;
        if (builder.f41995g) {
            this.f41954g += 2;
        }
        if (builder.f41995g) {
            this.f41968u.m2662a(7, SKWinNTUtils.MEM_RESET_UNDO);
        }
        this.f41952e = builder.f41990b;
        this.f41956i = new ScheduledThreadPoolExecutor(1, Util.m3062a(Util.m3060a("OkHttp %s Writer", this.f41952e), false));
        if (builder.f41996h != 0) {
            ScheduledExecutorService scheduledExecutorService = this.f41956i;
            IntervalPingRunnable intervalPingRunnable = new IntervalPingRunnable();
            int i = builder.f41996h;
            scheduledExecutorService.scheduleAtFixedRate(intervalPingRunnable, i, i, TimeUnit.MILLISECONDS);
        }
        this.f41957j = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), Util.m3062a(Util.m3060a("OkHttp %s Push Observer", this.f41952e), true));
        this.f41969v.m2662a(7, 65535);
        this.f41969v.m2662a(5, SKWinNTUtils.MEM_DECOMMIT);
        this.f41967t = this.f41969v.m2658c();
        this.f41970w = builder.f41989a;
        this.f41971x = new Http2Writer(builder.f41992d, this.f41949b);
        this.f41972y = new ReaderRunnable(new Http2Reader(builder.f41991c, this.f41949b));
    }

    /* renamed from: b */
    public static /* synthetic */ long m2768b(Http2Connection http2Connection) {
        long j = http2Connection.f41960m;
        http2Connection.f41960m = 1 + j;
        return j;
    }

    /* renamed from: d */
    public static /* synthetic */ long m2763d(Http2Connection http2Connection) {
        long j = http2Connection.f41959l;
        http2Connection.f41959l = 1 + j;
        return j;
    }

    /* renamed from: g */
    public static /* synthetic */ long m2758g(Http2Connection http2Connection) {
        long j = http2Connection.f41962o;
        http2Connection.f41962o = 1 + j;
        return j;
    }

    /* renamed from: h */
    public static /* synthetic */ long m2757h(Http2Connection http2Connection) {
        long j = http2Connection.f41964q;
        http2Connection.f41964q = 1 + j;
        return j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2779a(ErrorCode.NO_ERROR, ErrorCode.CANCEL, (IOException) null);
    }

    /* renamed from: e */
    public boolean m2762e(int i) {
        return i != 0 && (i & 1) == 0;
    }

    public void flush() throws IOException {
        this.f41971x.flush();
    }

    /* renamed from: b */
    public synchronized int m2773b() {
        return this.f41969v.m2659b(Integer.MAX_VALUE);
    }

    /* renamed from: c */
    public void m2766c(final int i, final ErrorCode errorCode) {
        try {
            this.f41956i.execute(new NamedRunnable("OkHttp %s stream %d", new Object[]{this.f41952e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.Http2Connection.1
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: b */
                public void mo2749b() {
                    try {
                        Http2Connection.this.m2770b(i, errorCode);
                    } catch (IOException e) {
                        Http2Connection.this.m2783a(e);
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* renamed from: d */
    public void m2764d() throws IOException {
        m2775a(true);
    }

    /* renamed from: f */
    public synchronized Http2Stream m2760f(int i) {
        Http2Stream remove;
        remove = this.f41951d.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    /* renamed from: b */
    public synchronized void m2769b(long j) {
        this.f41966s += j;
        if (this.f41966s >= this.f41968u.m2658c() / 2) {
            m2772b(0, this.f41966s);
            this.f41966s = 0L;
        }
    }

    /* renamed from: c */
    public void m2767c() {
        synchronized (this) {
            if (this.f41962o >= this.f41961n) {
                this.f41961n++;
                this.f41965r = System.nanoTime() + 1000000000;
                try {
                    this.f41956i.execute(new NamedRunnable("OkHttp %s ping", this.f41952e) { // from class: okhttp3.internal.http2.Http2Connection.3
                        @Override // okhttp3.internal.NamedRunnable
                        /* renamed from: b */
                        public void mo2749b() {
                            Http2Connection.this.m2774a(false, 2, 0);
                        }
                    });
                } catch (RejectedExecutionException unused) {
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class Builder {

        /* renamed from: a */
        public Socket f41989a;

        /* renamed from: b */
        public String f41990b;

        /* renamed from: c */
        public BufferedSource f41991c;

        /* renamed from: d */
        public BufferedSink f41992d;

        /* renamed from: e */
        public Listener f41993e = Listener.f41997a;

        /* renamed from: f */
        public PushObserver f41994f = PushObserver.f42060a;

        /* renamed from: g */
        public boolean f41995g;

        /* renamed from: h */
        public int f41996h;

        public Builder(boolean z) {
            this.f41995g = z;
        }

        /* renamed from: a */
        public Builder m2754a(Socket socket, String str, BufferedSource bufferedSource, BufferedSink bufferedSink) {
            this.f41989a = socket;
            this.f41990b = str;
            this.f41991c = bufferedSource;
            this.f41992d = bufferedSink;
            return this;
        }

        /* renamed from: a */
        public Builder m2753a(Listener listener) {
            this.f41993e = listener;
            return this;
        }

        /* renamed from: a */
        public Builder m2755a(int i) {
            this.f41996h = i;
            return this;
        }

        /* renamed from: a */
        public Http2Connection m2756a() {
            return new Http2Connection(this);
        }
    }

    /* renamed from: a */
    public synchronized Http2Stream m2791a(int i) {
        return this.f41951d.get(Integer.valueOf(i));
    }

    /* renamed from: a */
    public Http2Stream m2782a(List<Header> list, boolean z) throws IOException {
        return m2789a(0, list, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[Catch: all -> 0x0075, TryCatch #1 {, blocks: (B:4:0x0006, B:24:0x004f, B:25:0x0055, B:27:0x0059, B:28:0x005e, B:32:0x0067, B:33:0x006e, B:5:0x0007, B:7:0x000e, B:8:0x0013, B:10:0x0017, B:12:0x002b, B:14:0x0033, B:19:0x003d, B:21:0x0043, B:22:0x004c, B:34:0x006f, B:35:0x0074), top: B:39:0x0006 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final okhttp3.internal.http2.Http2Stream m2789a(int r11, java.util.List<okhttp3.internal.http2.Header> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            okhttp3.internal.http2.Http2Writer r7 = r10.f41971x
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L78
            int r0 = r10.f41954g     // Catch: java.lang.Throwable -> L75
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L13
            okhttp3.internal.http2.ErrorCode r0 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: java.lang.Throwable -> L75
            r10.m2780a(r0)     // Catch: java.lang.Throwable -> L75
        L13:
            boolean r0 = r10.f41955h     // Catch: java.lang.Throwable -> L75
            if (r0 != 0) goto L6f
            int r8 = r10.f41954g     // Catch: java.lang.Throwable -> L75
            int r0 = r10.f41954g     // Catch: java.lang.Throwable -> L75
            int r0 = r0 + 2
            r10.f41954g = r0     // Catch: java.lang.Throwable -> L75
            okhttp3.internal.http2.Http2Stream r9 = new okhttp3.internal.http2.Http2Stream     // Catch: java.lang.Throwable -> L75
            r5 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L75
            if (r13 == 0) goto L3c
            long r0 = r10.f41967t     // Catch: java.lang.Throwable -> L75
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L3c
            long r0 = r9.f42025b     // Catch: java.lang.Throwable -> L75
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L3a
            goto L3c
        L3a:
            r13 = 0
            goto L3d
        L3c:
            r13 = 1
        L3d:
            boolean r0 = r9.m2699g()     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L4c
            java.util.Map<java.lang.Integer, okhttp3.internal.http2.Http2Stream> r0 = r10.f41951d     // Catch: java.lang.Throwable -> L75
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L75
            r0.put(r1, r9)     // Catch: java.lang.Throwable -> L75
        L4c:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L75
            if (r11 != 0) goto L55
            okhttp3.internal.http2.Http2Writer r11 = r10.f41971x     // Catch: java.lang.Throwable -> L78
            r11.m2680a(r6, r8, r12)     // Catch: java.lang.Throwable -> L78
            goto L5e
        L55:
            boolean r0 = r10.f41949b     // Catch: java.lang.Throwable -> L78
            if (r0 != 0) goto L67
            okhttp3.internal.http2.Http2Writer r0 = r10.f41971x     // Catch: java.lang.Throwable -> L78
            r0.m2686a(r11, r8, r12)     // Catch: java.lang.Throwable -> L78
        L5e:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L78
            if (r13 == 0) goto L66
            okhttp3.internal.http2.Http2Writer r11 = r10.f41971x
            r11.flush()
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
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Connection.m2789a(int, java.util.List, boolean):okhttp3.internal.http2.Http2Stream");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class ReaderRunnable extends NamedRunnable implements Http2Reader.Handler {

        /* renamed from: b */
        public final Http2Reader f42001b;

        public ReaderRunnable(Http2Reader http2Reader) {
            super("OkHttp %s", Http2Connection.this.f41952e);
            this.f42001b = http2Reader;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        /* renamed from: a */
        public void mo2722a() {
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        /* renamed from: a */
        public void mo2721a(int i, int i2, int i3, boolean z) {
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        /* renamed from: a */
        public void mo2714a(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException {
            if (Http2Connection.this.m2762e(i)) {
                Http2Connection.this.m2787a(i, bufferedSource, i2, z);
                return;
            }
            Http2Stream a = Http2Connection.this.m2791a(i);
            if (a == null) {
                Http2Connection.this.m2766c(i, ErrorCode.PROTOCOL_ERROR);
                long j = i2;
                Http2Connection.this.m2769b(j);
                bufferedSource.skip(j);
                return;
            }
            a.m2707a(bufferedSource, i2);
            if (z) {
                a.m2710a(Util.f41694c, true);
            }
        }

        @Override // okhttp3.internal.NamedRunnable
        /* renamed from: b */
        public void mo2749b() {
            Throwable th;
            ErrorCode errorCode;
            ErrorCode errorCode2;
            ErrorCode errorCode3 = ErrorCode.INTERNAL_ERROR;
            IOException e = null;
            try {
                this.f42001b.m2736a(this);
                while (this.f42001b.m2732a(false, (Http2Reader.Handler) this)) {
                }
                errorCode = ErrorCode.NO_ERROR;
                try {
                    try {
                        errorCode2 = ErrorCode.CANCEL;
                    } catch (IOException e2) {
                        e = e2;
                        errorCode = ErrorCode.PROTOCOL_ERROR;
                        errorCode2 = ErrorCode.PROTOCOL_ERROR;
                        Http2Connection.this.m2779a(errorCode, errorCode2, e);
                        Util.m3071a(this.f42001b);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Http2Connection.this.m2779a(errorCode, errorCode3, e);
                    Util.m3071a(this.f42001b);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th3) {
                th = th3;
                errorCode = errorCode3;
                Http2Connection.this.m2779a(errorCode, errorCode3, e);
                Util.m3071a(this.f42001b);
                throw th;
            }
            Http2Connection.this.m2779a(errorCode, errorCode2, e);
            Util.m3071a(this.f42001b);
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        /* renamed from: a */
        public void mo2715a(boolean z, int i, int i2, List<Header> list) {
            if (Http2Connection.this.m2762e(i)) {
                Http2Connection.this.m2771b(i, list, z);
                return;
            }
            synchronized (Http2Connection.this) {
                Http2Stream a = Http2Connection.this.m2791a(i);
                if (a != null) {
                    a.m2710a(Util.m3042b(list), z);
                } else if (!Http2Connection.this.f41955h) {
                    if (i > Http2Connection.this.f41953f) {
                        if (i % 2 != Http2Connection.this.f41954g % 2) {
                            final Http2Stream http2Stream = new Http2Stream(i, Http2Connection.this, false, z, Util.m3042b(list));
                            Http2Connection.this.f41953f = i;
                            Http2Connection.this.f41951d.put(Integer.valueOf(i), http2Stream);
                            Http2Connection.f41948a.execute(new NamedRunnable("OkHttp %s stream %d", new Object[]{Http2Connection.this.f41952e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.Http2Connection.ReaderRunnable.1
                                @Override // okhttp3.internal.NamedRunnable
                                /* renamed from: b */
                                public void mo2749b() {
                                    try {
                                        Http2Connection.this.f41950c.mo2751a(http2Stream);
                                    } catch (IOException e) {
                                        Platform d = Platform.m2614d();
                                        d.mo2632a(4, "Http2Connection.Listener failure for " + Http2Connection.this.f41952e, e);
                                        try {
                                            http2Stream.m2708a(ErrorCode.PROTOCOL_ERROR, e);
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

        /* renamed from: b */
        public void m2750b(boolean z, Settings settings) {
            Http2Stream[] http2StreamArr;
            long j;
            synchronized (Http2Connection.this.f41971x) {
                synchronized (Http2Connection.this) {
                    int c = Http2Connection.this.f41969v.m2658c();
                    if (z) {
                        Http2Connection.this.f41969v.m2664a();
                    }
                    Http2Connection.this.f41969v.m2661a(settings);
                    int c2 = Http2Connection.this.f41969v.m2658c();
                    http2StreamArr = null;
                    if (c2 == -1 || c2 == c) {
                        j = 0;
                    } else {
                        j = c2 - c;
                        if (!Http2Connection.this.f41951d.isEmpty()) {
                            http2StreamArr = (Http2Stream[]) Http2Connection.this.f41951d.values().toArray(new Http2Stream[Http2Connection.this.f41951d.size()]);
                        }
                    }
                }
                try {
                    Http2Connection.this.f41971x.m2683a(Http2Connection.this.f41969v);
                } catch (IOException e) {
                    Http2Connection.this.m2783a(e);
                }
            }
            if (http2StreamArr != null) {
                for (Http2Stream http2Stream : http2StreamArr) {
                    synchronized (http2Stream) {
                        http2Stream.m2711a(j);
                    }
                }
            }
            Http2Connection.f41948a.execute(new NamedRunnable("OkHttp %s settings", Http2Connection.this.f41952e) { // from class: okhttp3.internal.http2.Http2Connection.ReaderRunnable.3
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: b */
                public void mo2749b() {
                    Http2Connection http2Connection = Http2Connection.this;
                    http2Connection.f41950c.mo2752a(http2Connection);
                }
            });
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        /* renamed from: a */
        public void mo2718a(int i, ErrorCode errorCode) {
            if (Http2Connection.this.m2762e(i)) {
                Http2Connection.this.m2788a(i, errorCode);
                return;
            }
            Http2Stream f = Http2Connection.this.m2760f(i);
            if (f != null) {
                f.m2705b(errorCode);
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        /* renamed from: a */
        public void mo2713a(final boolean z, final Settings settings) {
            try {
                Http2Connection.this.f41956i.execute(new NamedRunnable("OkHttp %s ACK Settings", new Object[]{Http2Connection.this.f41952e}) { // from class: okhttp3.internal.http2.Http2Connection.ReaderRunnable.2
                    @Override // okhttp3.internal.NamedRunnable
                    /* renamed from: b */
                    public void mo2749b() {
                        ReaderRunnable.this.m2750b(z, settings);
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        /* renamed from: a */
        public void mo2716a(boolean z, int i, int i2) {
            if (z) {
                synchronized (Http2Connection.this) {
                    try {
                        if (i == 1) {
                            Http2Connection.m2768b(Http2Connection.this);
                        } else if (i == 2) {
                            Http2Connection.m2758g(Http2Connection.this);
                        } else if (i == 3) {
                            Http2Connection.m2757h(Http2Connection.this);
                            Http2Connection.this.notifyAll();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            try {
                Http2Connection.this.f41956i.execute(new PingRunnable(true, i, i2));
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        /* renamed from: a */
        public void mo2717a(int i, ErrorCode errorCode, ByteString byteString) {
            Http2Stream[] http2StreamArr;
            byteString.mo2435h();
            synchronized (Http2Connection.this) {
                http2StreamArr = (Http2Stream[]) Http2Connection.this.f41951d.values().toArray(new Http2Stream[Http2Connection.this.f41951d.size()]);
                Http2Connection.this.f41955h = true;
            }
            for (Http2Stream http2Stream : http2StreamArr) {
                if (http2Stream.m2703c() > i && http2Stream.m2700f()) {
                    http2Stream.m2705b(ErrorCode.REFUSED_STREAM);
                    Http2Connection.this.m2760f(http2Stream.m2703c());
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        /* renamed from: a */
        public void mo2719a(int i, long j) {
            if (i == 0) {
                synchronized (Http2Connection.this) {
                    Http2Connection.this.f41967t += j;
                    Http2Connection.this.notifyAll();
                }
                return;
            }
            Http2Stream a = Http2Connection.this.m2791a(i);
            if (a != null) {
                synchronized (a) {
                    a.m2711a(j);
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        /* renamed from: a */
        public void mo2720a(int i, int i2, List<Header> list) {
            Http2Connection.this.m2790a(i2, list);
        }
    }

    /* renamed from: b */
    public void m2770b(int i, ErrorCode errorCode) throws IOException {
        this.f41971x.m2685a(i, errorCode);
    }

    /* renamed from: b */
    public void m2772b(final int i, final long j) {
        try {
            this.f41956i.execute(new NamedRunnable("OkHttp Window Update %s stream %d", new Object[]{this.f41952e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.Http2Connection.2
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: b */
                public void mo2749b() {
                    try {
                        Http2Connection.this.f41971x.m2677b(i, j);
                    } catch (IOException e) {
                        Http2Connection.this.m2783a(e);
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* renamed from: b */
    public void m2771b(final int i, final List<Header> list, final boolean z) {
        try {
            m2781a(new NamedRunnable("OkHttp %s Push Headers[%s]", new Object[]{this.f41952e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.Http2Connection.5
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: b */
                public void mo2749b() {
                    boolean a = Http2Connection.this.f41958k.mo2667a(i, list, z);
                    if (a) {
                        try {
                            Http2Connection.this.f41971x.m2685a(i, ErrorCode.CANCEL);
                        } catch (IOException unused) {
                            return;
                        }
                    }
                    if (a || z) {
                        synchronized (Http2Connection.this) {
                            Http2Connection.this.f41973z.remove(Integer.valueOf(i));
                        }
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* renamed from: a */
    public void m2786a(int i, boolean z, List<Header> list) throws IOException {
        this.f41971x.m2680a(z, i, list);
    }

    /* renamed from: a */
    public void m2785a(int i, boolean z, Buffer buffer, long j) throws IOException {
        int min;
        long j2;
        if (j == 0) {
            this.f41971x.m2679a(z, i, buffer, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (this.f41967t <= 0) {
                    try {
                        if (this.f41951d.containsKey(Integer.valueOf(i))) {
                            wait();
                        } else {
                            throw new IOException("stream closed");
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                min = Math.min((int) Math.min(j, this.f41967t), this.f41971x.m2678b());
                j2 = min;
                this.f41967t -= j2;
            }
            j -= j2;
            this.f41971x.m2679a(z && j == 0, i, buffer, min);
        }
    }

    /* renamed from: a */
    public void m2774a(boolean z, int i, int i2) {
        try {
            this.f41971x.m2681a(z, i, i2);
        } catch (IOException e) {
            m2783a(e);
        }
    }

    /* renamed from: a */
    public void m2780a(ErrorCode errorCode) throws IOException {
        synchronized (this.f41971x) {
            synchronized (this) {
                if (!this.f41955h) {
                    this.f41955h = true;
                    this.f41971x.m2684a(this.f41953f, errorCode, Util.f41692a);
                }
            }
        }
    }

    /* renamed from: a */
    public void m2779a(ErrorCode errorCode, ErrorCode errorCode2, IOException iOException) {
        try {
            m2780a(errorCode);
        } catch (IOException unused) {
        }
        Http2Stream[] http2StreamArr = null;
        synchronized (this) {
            if (!this.f41951d.isEmpty()) {
                http2StreamArr = (Http2Stream[]) this.f41951d.values().toArray(new Http2Stream[this.f41951d.size()]);
                this.f41951d.clear();
            }
        }
        if (http2StreamArr != null) {
            for (Http2Stream http2Stream : http2StreamArr) {
                try {
                    http2Stream.m2708a(errorCode2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f41971x.close();
        } catch (IOException unused3) {
        }
        try {
            this.f41970w.close();
        } catch (IOException unused4) {
        }
        this.f41956i.shutdown();
        this.f41957j.shutdown();
    }

    /* renamed from: a */
    public final void m2783a(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        m2779a(errorCode, errorCode, iOException);
    }

    /* renamed from: a */
    public void m2775a(boolean z) throws IOException {
        if (z) {
            this.f41971x.m2689a();
            this.f41971x.m2676b(this.f41968u);
            int c = this.f41968u.m2658c();
            if (c != 65535) {
                this.f41971x.m2677b(0, c - 65535);
            }
        }
        new Thread(this.f41972y).start();
    }

    /* renamed from: a */
    public synchronized boolean m2784a(long j) {
        if (this.f41955h) {
            return false;
        }
        if (this.f41962o < this.f41961n) {
            if (j >= this.f41965r) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public void m2790a(final int i, final List<Header> list) {
        synchronized (this) {
            if (this.f41973z.contains(Integer.valueOf(i))) {
                m2766c(i, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.f41973z.add(Integer.valueOf(i));
            try {
                m2781a(new NamedRunnable("OkHttp %s Push Request[%s]", new Object[]{this.f41952e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.Http2Connection.4
                    @Override // okhttp3.internal.NamedRunnable
                    /* renamed from: b */
                    public void mo2749b() {
                        if (Http2Connection.this.f41958k.mo2668a(i, list)) {
                            try {
                                Http2Connection.this.f41971x.m2685a(i, ErrorCode.CANCEL);
                                synchronized (Http2Connection.this) {
                                    Http2Connection.this.f41973z.remove(Integer.valueOf(i));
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

    /* renamed from: a */
    public void m2787a(final int i, BufferedSource bufferedSource, final int i2, final boolean z) throws IOException {
        final Buffer buffer = new Buffer();
        long j = i2;
        bufferedSource.mo2468h(j);
        bufferedSource.mo225c(buffer, j);
        if (buffer.size() == j) {
            m2781a(new NamedRunnable("OkHttp %s Push Data[%s]", new Object[]{this.f41952e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.Http2Connection.6
                @Override // okhttp3.internal.NamedRunnable
                /* renamed from: b */
                public void mo2749b() {
                    try {
                        boolean a = Http2Connection.this.f41958k.mo2665a(i, buffer, i2, z);
                        if (a) {
                            Http2Connection.this.f41971x.m2685a(i, ErrorCode.CANCEL);
                        }
                        if (a || z) {
                            synchronized (Http2Connection.this) {
                                Http2Connection.this.f41973z.remove(Integer.valueOf(i));
                            }
                        }
                    } catch (IOException unused) {
                    }
                }
            });
            return;
        }
        throw new IOException(buffer.size() + " != " + i2);
    }

    /* renamed from: a */
    public void m2788a(final int i, final ErrorCode errorCode) {
        m2781a(new NamedRunnable("OkHttp %s Push Reset[%s]", new Object[]{this.f41952e, Integer.valueOf(i)}) { // from class: okhttp3.internal.http2.Http2Connection.7
            @Override // okhttp3.internal.NamedRunnable
            /* renamed from: b */
            public void mo2749b() {
                Http2Connection.this.f41958k.mo2666a(i, errorCode);
                synchronized (Http2Connection.this) {
                    Http2Connection.this.f41973z.remove(Integer.valueOf(i));
                }
            }
        });
    }

    /* renamed from: a */
    public final synchronized void m2781a(NamedRunnable namedRunnable) {
        if (!this.f41955h) {
            this.f41957j.execute(namedRunnable);
        }
    }
}
