package tencent.p518pt;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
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
import javax.annotation.Nullable;
import tencent.p363kt.C3002e;
import tencent.p363kt.NamedRunnable;
import tencent.p363kt.ThreadFactoryC3001b;
import tencent.p518pt.Http2Reader;
import tencent.p704vt.BufferedSink;
import tencent.p704vt.BufferedSource;

/* renamed from: tencent.pt.f */
/* loaded from: classes.dex */
public final class Http2Connection implements Closeable {

    /* renamed from: y */
    public static final ExecutorService f17422y;

    /* renamed from: b */
    public final AbstractC4402e f17424b;

    /* renamed from: d */
    public final String f17426d;

    /* renamed from: e */
    public int f17427e;

    /* renamed from: f */
    public int f17428f;

    /* renamed from: g */
    public boolean f17429g;

    /* renamed from: h */
    public final ScheduledExecutorService f17430h;

    /* renamed from: i */
    public final ExecutorService f17431i;

    /* renamed from: r */
    public long f17440r;

    /* renamed from: t */
    public final Settings f17442t;

    /* renamed from: u */
    public final Socket f17443u;

    /* renamed from: v */
    public final Http2Writer f17444v;

    /* renamed from: w */
    public final C4405g f17445w;

    /* renamed from: c */
    public final Map<Integer, Http2Stream> f17425c = new LinkedHashMap();

    /* renamed from: k */
    public long f17433k = 0;

    /* renamed from: l */
    public long f17434l = 0;

    /* renamed from: m */
    public long f17435m = 0;

    /* renamed from: n */
    public long f17436n = 0;

    /* renamed from: o */
    public long f17437o = 0;

    /* renamed from: p */
    public long f17438p = 0;

    /* renamed from: q */
    public long f17439q = 0;

    /* renamed from: s */
    public Settings f17441s = new Settings();

    /* renamed from: x */
    public final Set<Integer> f17446x = new LinkedHashSet();

    /* renamed from: j */
    public final PushObserver f17432j = PushObserver.f17529a;

    /* renamed from: a */
    public final boolean f17423a = true;

    /* compiled from: Http2Connection.java */
    /* renamed from: tencent.pt.f$a */
    /* loaded from: classes.dex */
    public class C4398a extends NamedRunnable {

        /* renamed from: b */
        public final /* synthetic */ int f17447b;

        /* renamed from: c */
        public final /* synthetic */ ErrorCode f17448c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4398a(String str, Object[] objArr, int i, ErrorCode bVar) {
            super(str, objArr);
            this.f17447b = i;
            this.f17448c = bVar;
        }

        @Override // tencent.p363kt.NamedRunnable
        /* renamed from: a */
        public void mo4855a() {
            try {
                Http2Connection fVar = Http2Connection.this;
                fVar.f17444v.m4821W(this.f17447b, this.f17448c);
            } catch (IOException e) {
                Http2Connection fVar2 = Http2Connection.this;
                ErrorCode bVar = ErrorCode.PROTOCOL_ERROR;
                fVar2.m4864b(bVar, bVar, e);
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: tencent.pt.f$b */
    /* loaded from: classes.dex */
    public class C4399b extends NamedRunnable {

        /* renamed from: b */
        public final /* synthetic */ int f17449b;

        /* renamed from: c */
        public final /* synthetic */ long f17450c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4399b(String str, Object[] objArr, int i, long j) {
            super(str, objArr);
            this.f17449b = i;
            this.f17450c = j;
        }

        @Override // tencent.p363kt.NamedRunnable
        /* renamed from: a */
        public void mo4855a() {
            try {
                Http2Connection.this.f17444v.m4820a0(this.f17449b, this.f17450c);
            } catch (IOException e) {
                Http2Connection fVar = Http2Connection.this;
                ErrorCode bVar = ErrorCode.PROTOCOL_ERROR;
                fVar.m4864b(bVar, bVar, e);
            }
        }
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: tencent.pt.f$c */
    /* loaded from: classes.dex */
    public static class C4400c {

        /* renamed from: a */
        public Socket f17451a;

        /* renamed from: b */
        public String f17452b;

        /* renamed from: c */
        public BufferedSource f17453c;

        /* renamed from: d */
        public BufferedSink f17454d;

        /* renamed from: e */
        public AbstractC4402e f17455e = AbstractC4402e.f17457a;

        /* renamed from: f */
        public int f17456f;

        public C4400c(boolean z) {
        }
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: tencent.pt.f$d */
    /* loaded from: classes.dex */
    public final class C4401d extends NamedRunnable {
        public C4401d() {
            super("OkHttp %s ping", Http2Connection.this.f17426d);
        }

        @Override // tencent.p363kt.NamedRunnable
        /* renamed from: a */
        public void mo4855a() {
            Http2Connection fVar;
            boolean z;
            synchronized (Http2Connection.this) {
                fVar = Http2Connection.this;
                long j = fVar.f17434l;
                long j2 = fVar.f17433k;
                if (j < j2) {
                    z = true;
                } else {
                    fVar.f17433k = j2 + 1;
                    z = false;
                }
            }
            if (z) {
                ErrorCode bVar = ErrorCode.PROTOCOL_ERROR;
                fVar.m4864b(bVar, bVar, null);
                return;
            }
            fVar.m4862k0(false, 1, 0);
        }
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: tencent.pt.f$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4402e {

        /* renamed from: a */
        public static final AbstractC4402e f17457a = new C4403a();

        /* compiled from: Http2Connection.java */
        /* renamed from: tencent.pt.f$e$a */
        /* loaded from: classes.dex */
        public class C4403a extends AbstractC4402e {
            @Override // tencent.p518pt.Http2Connection.AbstractC4402e
            /* renamed from: b */
            public void mo4856b(Http2Stream qVar) {
                qVar.m4835c(ErrorCode.REFUSED_STREAM, null);
            }
        }

        /* renamed from: a */
        public void mo4857a(Http2Connection fVar) {
        }

        /* renamed from: b */
        public abstract void mo4856b(Http2Stream qVar);
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: tencent.pt.f$f */
    /* loaded from: classes.dex */
    public final class C4404f extends NamedRunnable {

        /* renamed from: b */
        public final boolean f17458b;

        /* renamed from: c */
        public final int f17459c;

        /* renamed from: d */
        public final int f17460d;

        public C4404f(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", Http2Connection.this.f17426d, Integer.valueOf(i), Integer.valueOf(i2));
            this.f17458b = z;
            this.f17459c = i;
            this.f17460d = i2;
        }

        @Override // tencent.p363kt.NamedRunnable
        /* renamed from: a */
        public void mo4855a() {
            Http2Connection.this.m4862k0(this.f17458b, this.f17459c, this.f17460d);
        }
    }

    /* compiled from: Http2Connection.java */
    /* renamed from: tencent.pt.f$g */
    /* loaded from: classes.dex */
    public class C4405g extends NamedRunnable implements Http2Reader.AbstractC4415b {

        /* renamed from: b */
        public final Http2Reader f17461b;

        public C4405g(Http2Reader pVar) {
            super("OkHttp %s", Http2Connection.this.f17426d);
            this.f17461b = pVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [tencent.pt.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable, tencent.pt.p] */
        @Override // tencent.p363kt.NamedRunnable
        /* renamed from: a */
        public void mo4855a() {
            Throwable th;
            ErrorCode bVar;
            ErrorCode bVar2 = ErrorCode.INTERNAL_ERROR;
            IOException e = null;
            try {
                try {
                    this.f17461b.m4838s(this);
                    while (this.f17461b.m4839q(false, this)) {
                    }
                    ErrorCode bVar3 = ErrorCode.NO_ERROR;
                    try {
                        Http2Connection.this.m4864b(bVar3, ErrorCode.CANCEL, null);
                        bVar = bVar3;
                    } catch (IOException e2) {
                        e = e2;
                        ErrorCode bVar4 = ErrorCode.PROTOCOL_ERROR;
                        Http2Connection fVar = Http2Connection.this;
                        fVar.m4864b(bVar4, bVar4, e);
                        bVar = fVar;
                        bVar2 = this.f17461b;
                        C3002e.m7303e(bVar2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Http2Connection.this.m4864b(bVar, bVar2, e);
                    C3002e.m7303e(this.f17461b);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th3) {
                th = th3;
                bVar = bVar2;
                Http2Connection.this.m4864b(bVar, bVar2, e);
                C3002e.m7303e(this.f17461b);
                throw th;
            }
            bVar2 = this.f17461b;
            C3002e.m7303e(bVar2);
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = C3002e.f12975a;
        f17422y = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new ThreadFactoryC3001b("OkHttp Http2Connection", true));
    }

    public Http2Connection(C4400c cVar) {
        Settings uVar = new Settings();
        this.f17442t = uVar;
        this.f17424b = cVar.f17455e;
        this.f17428f = 1;
        this.f17428f = 3;
        this.f17441s.m4814b(7, 16777216);
        String str = cVar.f17452b;
        this.f17426d = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC3001b(C3002e.m7296l("OkHttp %s Writer", str), false));
        this.f17430h = scheduledThreadPoolExecutor;
        if (cVar.f17456f != 0) {
            C4401d dVar = new C4401d();
            long j = cVar.f17456f;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(dVar, j, j, TimeUnit.MILLISECONDS);
        }
        this.f17431i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC3001b(C3002e.m7296l("OkHttp %s Push Observer", str), true));
        uVar.m4814b(7, 65535);
        uVar.m4814b(5, 16384);
        this.f17440r = uVar.m4815a();
        this.f17443u = cVar.f17451a;
        this.f17444v = new Http2Writer(cVar.f17454d, true);
        this.f17445w = new C4405g(new Http2Reader(cVar.f17453c, true));
    }

    /* renamed from: Q */
    public final synchronized void m4869Q(NamedRunnable dVar) {
        if (!this.f17429g) {
            this.f17431i.execute(dVar);
        }
    }

    /* renamed from: S */
    public boolean m4868S(int i) {
        return i != 0 && (i & 1) == 0;
    }

    /* renamed from: T */
    public synchronized Http2Stream m4867T(int i) {
        Http2Stream remove;
        remove = this.f17425c.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    /* renamed from: W */
    public void m4866W(ErrorCode bVar) {
        synchronized (this.f17444v) {
            synchronized (this) {
                if (!this.f17429g) {
                    this.f17429g = true;
                    this.f17444v.m4824Q(this.f17427e, bVar, C3002e.f12975a);
                }
            }
        }
    }

    /* renamed from: a0 */
    public synchronized void m4865a0(long j) {
        long j2 = this.f17439q + j;
        this.f17439q = j2;
        if (j2 >= this.f17441s.m4815a() / 2) {
            m4860m0(0, this.f17439q);
            this.f17439q = 0L;
        }
    }

    /* renamed from: b */
    public void m4864b(ErrorCode bVar, ErrorCode bVar2, @Nullable IOException iOException) {
        try {
            m4866W(bVar);
        } catch (IOException unused) {
        }
        Http2Stream[] qVarArr = null;
        synchronized (this) {
            if (!this.f17425c.isEmpty()) {
                qVarArr = (Http2Stream[]) this.f17425c.values().toArray(new Http2Stream[this.f17425c.size()]);
                this.f17425c.clear();
            }
        }
        if (qVarArr != null) {
            for (Http2Stream qVar : qVarArr) {
                try {
                    qVar.m4835c(bVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f17444v.close();
        } catch (IOException unused3) {
        }
        try {
            this.f17443u.close();
        } catch (IOException unused4) {
        }
        this.f17430h.shutdown();
        this.f17431i.shutdown();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m4864b(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.f17444v.f17519d);
        r6 = r2;
        r8.f17440r -= r6;
     */
    /* renamed from: d0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m4863d0(int r9, boolean r10, tencent.p704vt.C5969f r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            tencent.pt.r r12 = r8.f17444v
            r12.m4817q(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L65
            monitor-enter(r8)
        L12:
            long r4 = r8.f17440r     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L30
            java.util.Map<java.lang.Integer, tencent.pt.q> r2 = r8.f17425c     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            if (r2 == 0) goto L28
            r8.wait()     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            goto L12
        L28:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            throw r9     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
        L30:
            long r4 = java.lang.Math.min(r12, r4)     // Catch: java.lang.Throwable -> L54
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L54
            tencent.pt.r r4 = r8.f17444v     // Catch: java.lang.Throwable -> L54
            int r4 = r4.f17519d     // Catch: java.lang.Throwable -> L54
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L54
            long r4 = r8.f17440r     // Catch: java.lang.Throwable -> L54
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L54
            long r4 = r4 - r6
            r8.f17440r = r4     // Catch: java.lang.Throwable -> L54
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L54
            long r12 = r12 - r6
            tencent.pt.r r4 = r8.f17444v
            if (r10 == 0) goto L4f
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L4f
            r5 = 1
            goto L50
        L4f:
            r5 = r3
        L50:
            r4.m4817q(r5, r9, r11, r2)
            goto Ld
        L54:
            r9 = move-exception
            goto L63
        L56:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L54
            r9.interrupt()     // Catch: java.lang.Throwable -> L54
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L54
            r9.<init>()     // Catch: java.lang.Throwable -> L54
            throw r9     // Catch: java.lang.Throwable -> L54
        L63:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L54
            throw r9
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p518pt.Http2Connection.m4863d0(int, boolean, tencent.vt.f, long):void");
    }

    public void flush() {
        this.f17444v.flush();
    }

    /* renamed from: k0 */
    public void m4862k0(boolean z, int i, int i2) {
        try {
            this.f17444v.m4822T(z, i, i2);
        } catch (IOException e) {
            ErrorCode bVar = ErrorCode.PROTOCOL_ERROR;
            m4864b(bVar, bVar, e);
        }
    }

    /* renamed from: l0 */
    public void m4861l0(int i, ErrorCode bVar) {
        try {
            this.f17430h.execute(new C4398a("OkHttp %s stream %d", new Object[]{this.f17426d, Integer.valueOf(i)}, i, bVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    /* renamed from: m0 */
    public void m4860m0(int i, long j) {
        try {
            this.f17430h.execute(new C4399b("OkHttp Window Update %s stream %d", new Object[]{this.f17426d, Integer.valueOf(i)}, i, j));
        } catch (RejectedExecutionException unused) {
        }
    }

    /* renamed from: q */
    public synchronized Http2Stream m4859q(int i) {
        return this.f17425c.get(Integer.valueOf(i));
    }

    /* renamed from: s */
    public synchronized int m4858s() {
        int i;
        Settings uVar = this.f17442t;
        i = Integer.MAX_VALUE;
        if ((uVar.f17530a & 16) != 0) {
            i = uVar.f17531b[4];
        }
        return i;
    }
}
