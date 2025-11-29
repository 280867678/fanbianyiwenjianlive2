package com;

import arm.cm;
import arm.fm;
import arm.rl;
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

/* compiled from: ۢۢۖۢۢۖۖۢۢۖۢۢۢۖۢۖۢۖۢۖۖۖۖۢۖۢۢۢۖۖ */
/* renamed from: com.qU */
/* loaded from: classes6.dex */
public final class C11388qU implements Closeable {

    /* renamed from: t */
    public static final ExecutorService f38970t = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C8600oh.m42073a("OkHttp Http2Connection", true));

    /* renamed from: a */
    public final boolean f38971a;

    /* renamed from: b */
    public final AbstractC2413ag f38972b;

    /* renamed from: d */
    public final String f38974d;

    /* renamed from: e */
    public int f38975e;

    /* renamed from: f */
    public int f38976f;

    /* renamed from: g */
    public boolean f38977g;

    /* renamed from: h */
    public final ExecutorService f38978h;

    /* renamed from: i */
    public Map<Integer, fm> f38979i;

    /* renamed from: j */
    public final AbstractC5157fo f38980j;

    /* renamed from: l */
    public long f38982l;

    /* renamed from: p */
    public final Socket f38986p;

    /* renamed from: q */
    public final C4492df f38987q;

    /* renamed from: r */
    public final C11387qT f38988r;

    /* renamed from: c */
    public final Map<Integer, cm> f38973c = new LinkedHashMap();

    /* renamed from: k */
    public long f38981k = 0;

    /* renamed from: m */
    public C5198gc f38983m = new C5198gc();

    /* renamed from: n */
    public final C5198gc f38984n = new C5198gc();

    /* renamed from: o */
    public boolean f38985o = false;

    /* renamed from: s */
    public final Set<Integer> f38989s = new LinkedHashSet();

    public C11388qU(C11383qP qPVar) {
        this.f38980j = qPVar.f38963f;
        boolean z = qPVar.f38964g;
        this.f38971a = z;
        this.f38972b = qPVar.f38962e;
        int i = z ? 1 : 2;
        this.f38976f = i;
        if (qPVar.f38964g) {
            this.f38976f = i + 2;
        }
        boolean z2 = qPVar.f38964g;
        if (qPVar.f38964g) {
            this.f38983m.m52360a(7, 16777216);
        }
        this.f38974d = qPVar.f38959b;
        this.f38978h = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC8599og(C8600oh.m42072a("OkHttp %s Push Observer", this.f38974d), true));
        this.f38984n.m52360a(7, 65535);
        this.f38984n.m52360a(5, 16384);
        this.f38982l = this.f38984n.m52361a();
        this.f38986p = qPVar.f38958a;
        this.f38987q = new C4492df(qPVar.f38961d, this.f38971a);
        this.f38988r = new C11387qT(this, new C3491bf(qPVar.f38960c, this.f38971a));
    }

    /* renamed from: a */
    public synchronized C3994co m33702a(int i) {
        return this.f38973c.get(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[Catch: all -> 0x0069, TryCatch #1 {, blocks: (B:4:0x0006, B:21:0x0043, B:22:0x0049, B:24:0x004d, B:25:0x0052, B:29:0x005b, B:30:0x0062, B:5:0x0007, B:7:0x000b, B:9:0x001f, B:11:0x0027, B:16:0x0031, B:18:0x0037, B:19:0x0040, B:31:0x0063, B:32:0x0068), top: B:36:0x0006 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final arm.cm m33698a(int r11, java.util.List<arm.rl> r12, boolean r13) {
        /*
            r10 = this;
            r6 = r13 ^ 1
            r4 = 0
            com.df r7 = r10.f38987q
            monitor-enter(r7)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L6c
            boolean r0 = r10.f38977g     // Catch: java.lang.Throwable -> L69
            if (r0 != 0) goto L63
            int r8 = r10.f38976f     // Catch: java.lang.Throwable -> L69
            int r0 = r10.f38976f     // Catch: java.lang.Throwable -> L69
            int r0 = r0 + 2
            r10.f38976f = r0     // Catch: java.lang.Throwable -> L69
            com.co r9 = new com.co     // Catch: java.lang.Throwable -> L69
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L69
            if (r13 == 0) goto L30
            long r0 = r10.f38982l     // Catch: java.lang.Throwable -> L69
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L30
            long r0 = r9.f11683b     // Catch: java.lang.Throwable -> L69
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L2e
            goto L30
        L2e:
            r13 = 0
            goto L31
        L30:
            r13 = 1
        L31:
            boolean r0 = r9.m57162e()     // Catch: java.lang.Throwable -> L69
            if (r0 == 0) goto L40
            java.util.Map<java.lang.Integer, arm.cm> r0 = r10.f38973c     // Catch: java.lang.Throwable -> L69
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L69
            r0.put(r1, r9)     // Catch: java.lang.Throwable -> L69
        L40:
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L69
            if (r11 != 0) goto L49
            com.df r11 = r10.f38987q     // Catch: java.lang.Throwable -> L6c
            r11.m55545b(r6, r8, r12)     // Catch: java.lang.Throwable -> L6c
            goto L52
        L49:
            boolean r0 = r10.f38971a     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L5b
            com.df r0 = r10.f38987q     // Catch: java.lang.Throwable -> L6c
            r0.m55555a(r11, r8, r12)     // Catch: java.lang.Throwable -> L6c
        L52:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L6c
            if (r13 == 0) goto L5a
            com.df r11 = r10.f38987q
            r11.flush()
        L5a:
            return r9
        L5b:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L6c
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L6c
            throw r11     // Catch: java.lang.Throwable -> L6c
        L63:
            com.lU r11 = new com.lU     // Catch: java.lang.Throwable -> L69
            r11.<init>()     // Catch: java.lang.Throwable -> L69
            throw r11     // Catch: java.lang.Throwable -> L69
        L69:
            r11 = move-exception
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L69
            throw r11     // Catch: java.lang.Throwable -> L6c
        L6c:
            r11 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L6c
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C11388qU.m33698a(int, java.util.List, boolean):com.co");
    }

    /* renamed from: a */
    public void m33701a(int i, long j) {
        f38970t.execute(new C11381qN(this, "OkHttp Window Update %s stream %d", new Object[]{this.f38974d, Integer.valueOf(i)}, i, j));
    }

    /* renamed from: a */
    public void m33700a(int i, EnumC8090mG mGVar) {
        f38970t.execute(new C11380qM(this, "OkHttp %s stream %d", new Object[]{this.f38974d, Integer.valueOf(i)}, i, mGVar));
    }

    /* renamed from: a */
    public void m33699a(int i, List<rl> list) {
        synchronized (this) {
            if (this.f38989s.contains(Integer.valueOf(i))) {
                m33700a(i, EnumC8090mG.PROTOCOL_ERROR);
                return;
            }
            this.f38989s.add(Integer.valueOf(i));
            this.f38978h.execute(new C11382qO(this, "OkHttp %s Push Request[%s]", new Object[]{this.f38974d, Integer.valueOf(i)}, i, list));
        }
    }

    /* renamed from: a */
    public void m33696a(EnumC8090mG mGVar) {
        synchronized (this.f38987q) {
            synchronized (this) {
                if (!this.f38977g) {
                    this.f38977g = true;
                    this.f38987q.m55552a(this.f38975e, mGVar, C8600oh.f27719a);
                }
            }
        }
    }

    /* renamed from: a */
    public void m33695a(EnumC8090mG mGVar, EnumC8090mG mGVar2) {
        IOException e;
        C3994co[] coVarArr;
        C4549eC[] eCVarArr = null;
        try {
            m33696a(mGVar);
            e = null;
        } catch (IOException e2) {
            e = e2;
        }
        synchronized (this) {
            if (!this.f38973c.isEmpty()) {
                coVarArr = (C3994co[]) this.f38973c.values().toArray(new C3994co[this.f38973c.size()]);
                this.f38973c.clear();
            } else {
                coVarArr = null;
            }
            if (this.f38979i != null) {
                eCVarArr = (C4549eC[]) this.f38979i.values().toArray(new C4549eC[this.f38979i.size()]);
                this.f38979i = null;
            }
        }
        if (coVarArr != null) {
            for (C3994co coVar : coVarArr) {
                try {
                    coVar.m57169a(mGVar2);
                } catch (IOException e3) {
                    e = e3;
                    if (e != null) {
                    }
                }
            }
        }
        if (eCVarArr != null) {
            for (C4549eC eCVar : eCVarArr) {
                if (eCVar.f13251c == -1) {
                    long j = eCVar.f13250b;
                    if (j != -1) {
                        eCVar.f13251c = j - 1;
                        eCVar.f13249a.countDown();
                    }
                }
                throw new IllegalStateException();
            }
        }
        try {
            this.f38987q.close();
        } catch (IOException e4) {
            e = e4;
            if (e == null) {
            }
        }
        try {
            this.f38986p.close();
        } catch (IOException e5) {
            e = e5;
        }
        if (e != null) {
            throw e;
        }
    }

    /* renamed from: b */
    public boolean m33693b(int i) {
        return i != 0 && (i & 1) == 0;
    }

    /* renamed from: c */
    public synchronized C4549eC m33692c(int i) {
        return this.f38979i != null ? (C4549eC) this.f38979i.remove(Integer.valueOf(i)) : null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m33695a(EnumC8090mG.NO_ERROR, EnumC8090mG.CANCEL);
    }

    /* renamed from: d */
    public synchronized C3994co m33691d(int i) {
        C3994co remove;
        remove = this.f38973c.remove(Integer.valueOf(i));
        notifyAll();
        return remove;
    }

    public void flush() {
        this.f38987q.flush();
    }

    /* renamed from: j */
    public synchronized boolean m33690j() {
        return this.f38977g;
    }

    /* renamed from: k */
    public synchronized int m33689k() {
        int i;
        C5198gc gcVar = this.f38984n;
        i = Integer.MAX_VALUE;
        if ((gcVar.f15456a & 16) != 0) {
            i = gcVar.f15457b[4];
        }
        return i;
    }

    /* renamed from: a */
    public void m33697a(int i, boolean z, C13445tf tfVar, long j) {
        int min;
        long j2;
        if (j == 0) {
            this.f38987q.m55549a(z, i, tfVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (this.f38982l <= 0) {
                    try {
                        if (this.f38973c.containsKey(Integer.valueOf(i))) {
                            wait();
                        } else {
                            throw new IOException("stream closed");
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                min = Math.min((int) Math.min(j, this.f38982l), this.f38987q.f13124d);
                j2 = min;
                this.f38982l -= j2;
            }
            j -= j2;
            this.f38987q.m55549a(z && j == 0, i, tfVar, min);
        }
    }

    /* renamed from: a */
    public void m33694a(boolean z, int i, int i2, C4549eC eCVar) {
        synchronized (this.f38987q) {
            if (eCVar != null) {
                if (eCVar.f13250b == -1) {
                    eCVar.f13250b = System.nanoTime();
                } else {
                    throw new IllegalStateException();
                }
            }
            this.f38987q.m55550a(z, i, i2);
        }
    }
}
