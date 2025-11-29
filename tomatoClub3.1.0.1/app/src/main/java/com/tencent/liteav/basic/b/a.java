package com.tencent.liteav.basic.b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import java.util.LinkedList;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: TXCVideoJitterBuffer.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: q  reason: collision with root package name */
    private HandlerThread f206q;
    private Handler r;
    private com.tencent.liteav.basic.b.b a = null;
    private LinkedList<com.tencent.liteav.basic.g.b> b = new LinkedList<>();
    private LinkedList<com.tencent.liteav.basic.g.b> c = new LinkedList<>();
    private long d = 0;
    private long e = 15;
    private volatile boolean f = false;
    private volatile float g = 1.0f;
    private long h = 0;
    private long i = 0;
    private long j = 0;
    private long k = 0;
    private long l = 0;
    private long m = 0;
    private long n = 0;
    private long o = 0;
    private boolean p = false;
    private boolean s = false;
    private long t = 20;
    private long u = 0;
    private volatile long v = 0;
    private volatile long w = 0;
    private int x = 0;
    private int y = 0;
    private long z = 0;
    private long A = 0;
    private long B = 0;
    private long C = 0;
    private long D = 0;
    private long E = 0;
    private long F = 0;
    private ReadWriteLock G = new ReentrantReadWriteLock();

    /* compiled from: TXCVideoJitterBuffer.java */
    /* renamed from: com.tencent.liteav.basic.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class RunnableC0112a implements Runnable {
        final /* synthetic */ com.tencent.liteav.basic.b.b a;

        RunnableC0112a(com.tencent.liteav.basic.b.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a = this.a;
        }
    }

    /* compiled from: TXCVideoJitterBuffer.java */
    /* loaded from: classes2.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.s = true;
            a.this.B = TXCTimeUtil.getTimeTick();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCVideoJitterBuffer.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.s = false;
            a.this.l();
            try {
                Looper.myLooper().quit();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TXCVideoJitterBuffer.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (a.this.b != null && !a.this.b.isEmpty() && !a.this.p) {
                a.this.c();
                com.tencent.liteav.basic.g.b n = a.this.n();
                if (n == null) {
                    break;
                } else if (!(n == null || a.this.a == null)) {
                    a.this.a.b(n);
                }
            }
            while (!a.this.c.isEmpty() && a.this.a != null) {
                com.tencent.liteav.basic.g.b bVar = (com.tencent.liteav.basic.g.b) a.this.c.getFirst();
                long t = a.this.a.t();
                if (0 == t) {
                    t = a.this.v;
                }
                if (bVar.pts > t) {
                    break;
                }
                a.this.a.c(bVar);
                a.this.c.removeFirst();
            }
            long timeTick = TXCTimeUtil.getTimeTick();
            if (timeTick > a.this.B + 200) {
                a.this.z += a.this.d();
                a.j(a.this);
                long e = a.this.e();
                a.this.D += e;
                a.l(a.this);
                if (a.this.E > 0) {
                    a aVar = a.this;
                    aVar.F = aVar.D / a.this.E;
                }
                if (e > a.this.C) {
                    a.this.C = e;
                }
                a.this.B = timeTick;
            }
            if (a.this.s) {
                a.this.m();
            }
        }
    }

    /* compiled from: TXCVideoJitterBuffer.java */
    /* loaded from: classes2.dex */
    class e implements Runnable {
        final /* synthetic */ com.tencent.liteav.basic.g.b a;

        e(com.tencent.liteav.basic.g.b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar;
            if (this.a.nalType == 6) {
                a.this.c.add(this.a);
                return;
            }
            a.this.b.add(this.a);
            a.this.d = aVar.b.size();
            if (a.this.a != null) {
                a.this.d += a.this.a.u();
            }
            a.this.e(this.a.dts);
        }
    }

    public a() {
        this.f206q = null;
        this.r = null;
        this.f206q = new HandlerThread("VideoJitterBufferHandler");
        this.f206q.start();
        this.G.writeLock().lock();
        this.r = new Handler(this.f206q.getLooper());
        this.G.writeLock().unlock();
    }

    static /* synthetic */ long j(a aVar) {
        long j = aVar.A + 1;
        aVar.A = j;
        return j;
    }

    static /* synthetic */ long l(a aVar) {
        long j = aVar.E + 1;
        aVar.E = j;
        return j;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        try {
            b();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        this.b.clear();
        this.d = 0L;
        this.c.clear();
        this.e = 15L;
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        this.v = 0L;
        this.w = 0L;
        this.y = 0;
        this.x = 0;
        this.f = false;
        this.g = 1.0f;
        this.k = 0L;
        this.o = 0L;
        this.l = 0L;
        this.m = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.p = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.G.readLock().lock();
        Handler handler = this.r;
        if (handler != null) {
            handler.postDelayed(new d(), this.t);
        }
        this.G.readLock().unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.tencent.liteav.basic.g.b n() {
        long j;
        LinkedList<com.tencent.liteav.basic.g.b> linkedList = this.b;
        if (linkedList != null && !linkedList.isEmpty()) {
            if (this.v > this.w) {
                this.v = this.w;
            }
            long timeTick = TXCTimeUtil.getTimeTick();
            boolean z = true;
            if (this.k != 0) {
                com.tencent.liteav.basic.g.b first = this.b.getFirst();
                long j2 = first.dts;
                long j3 = this.k;
                if (j2 > j3) {
                    j = b(j2 - j3);
                } else {
                    long b2 = b(0L);
                    TXCLog.w("TXCVideoJitterBuffer", "videojitter pull nal with invalid ts, current dts [" + first.dts + "] < last dts[ " + this.k + "]!!! decInterval is " + b2);
                    j = b2;
                }
                long j4 = this.o;
                long j5 = this.u;
                if (j + j4 <= timeTick + j5) {
                    this.u = (j5 + timeTick) - (j4 + j);
                    if (this.u > j) {
                        this.u = j;
                    }
                } else {
                    z = false;
                }
            }
            if (z) {
                com.tencent.liteav.basic.g.b o = o();
                f(o.dts);
                this.o = timeTick;
                return o;
            }
        }
        return null;
    }

    private com.tencent.liteav.basic.g.b o() {
        com.tencent.liteav.basic.b.b bVar;
        if (this.b.isEmpty()) {
            return null;
        }
        com.tencent.liteav.basic.g.b first = this.b.getFirst();
        this.b.removeFirst();
        this.d = this.b.size();
        if (this.a == null) {
            return first;
        }
        this.d += bVar.u();
        return first;
    }

    public int h() {
        return this.x;
    }

    public long i() {
        return this.C;
    }

    public long j() {
        return this.F;
    }

    public long k() {
        long j = this.A;
        long j2 = j != 0 ? this.z / j : 0L;
        this.A = 0L;
        this.z = 0L;
        return j2;
    }

    private float c(long j) {
        com.tencent.liteav.basic.b.b bVar;
        com.tencent.liteav.basic.b.b bVar2 = this.a;
        if ((bVar2 != null ? bVar2.u() : 0) > 24) {
            TXCLog.e("TXCVideoJitterBuffer", "videojitter pull nal with speed : 0.1");
            return 0.1f;
        }
        com.tencent.liteav.basic.b.b bVar3 = this.a;
        long j2 = 0;
        long t = bVar3 != null ? bVar3.t() : 0L;
        if (t <= 0) {
            long j3 = this.w > this.v ? this.w - this.v : 0L;
            long j4 = this.g * 1000.0f;
            if (this.a != null) {
                j2 = this.n * bVar.u();
            }
            if (j2 <= j4) {
                j2 = j4;
            }
            float f = j3 > j + j2 ? 1.1f : 1.0f;
            if (j3 <= j2) {
                return 1.0f;
            }
            return f;
        } else if (t >= this.v + j) {
            return t >= (this.v + j) + 200 ? 2.2f : 1.2f;
        } else {
            long j5 = t + j;
            if (this.v >= j5) {
                return this.v >= j5 + 200 ? 0.5f : 0.9f;
            }
            return 1.0f;
        }
    }

    private float d(long j) {
        com.tencent.liteav.basic.b.b bVar;
        com.tencent.liteav.basic.b.b bVar2;
        com.tencent.liteav.basic.b.b bVar3 = this.a;
        if ((bVar3 != null ? bVar3.u() : 0) > 24) {
            TXCLog.e("TXCVideoJitterBuffer", "videojitter pull nal with speed : 0.1");
            return 0.1f;
        }
        com.tencent.liteav.basic.b.b bVar4 = this.a;
        long j2 = 0;
        long t = bVar4 != null ? bVar4.t() : 0L;
        if (t <= 0 || (bVar2 = this.a) == null || 0 == bVar2.s()) {
            long j3 = this.w > this.v ? this.w - this.v : 0L;
            long j4 = this.g * 1000.0f;
            if (this.a != null) {
                j2 = this.n * bVar.u();
            }
            if (j2 <= j4) {
                j2 = j4;
            }
            float f = j3 > j + j2 ? 1.2f : 1.0f;
            if (j3 <= j2) {
                return 1.0f;
            }
            return f;
        } else if (t >= this.v + j) {
            return t >= (this.v + j) + 200 ? 2.2f : 1.5f;
        } else {
            long j5 = t + j;
            if (this.v < j5 || this.v >= 400 + j5) {
                return 1.0f;
            }
            return this.v >= j5 + 200 ? 0.5f : 0.7f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(long j) {
        long j2 = this.j;
        if (j2 != 0) {
            long j3 = this.i;
            if (j3 >= 5) {
                this.e = this.h / j3;
                long j4 = this.e;
                if (j4 > 200) {
                    this.e = 200L;
                } else if (j4 < 1) {
                    this.e = 1L;
                }
                if (this.e >= 30 && this.t != 5) {
                    this.t = 5L;
                }
                this.h = 0L;
                this.i = 0L;
            } else {
                long j5 = j - j2;
                if (j5 > 0) {
                    this.h += 1000 / j5;
                    this.i = j3 + 1;
                }
            }
        }
        this.j = j;
    }

    private void f(long j) {
        long j2;
        long j3 = this.k;
        if (j3 != 0) {
            if (j > j3) {
                j2 = j - j3;
                if (j2 > 500) {
                    j2 = 500;
                }
            } else {
                long j4 = this.e;
                j2 = j4 > 0 ? 1000 / j4 : 0L;
            }
            this.l += j2;
            this.m++;
            long j5 = this.m;
            if (j5 >= 5) {
                this.n = this.l / j5;
                long j6 = this.n;
                if (j6 > 500) {
                    this.n = 500L;
                } else if (j6 < 5) {
                    this.n = 5L;
                }
                this.l = 0L;
                this.m = 0L;
            }
        }
        this.k = j;
    }

    public void b() {
        this.G.writeLock().lock();
        Handler handler = this.r;
        if (handler != null) {
            handler.post(new c());
        }
        this.r = null;
        this.G.writeLock().unlock();
    }

    public long g() {
        return this.w;
    }

    public void a(com.tencent.liteav.basic.b.b bVar) {
        this.G.readLock().lock();
        Handler handler = this.r;
        if (handler != null) {
            handler.post(new RunnableC0112a(bVar));
        }
        this.G.readLock().unlock();
    }

    private long b(long j) {
        float f;
        long j2 = 500;
        if (j > 500) {
            j = 500;
        }
        if (j <= 0) {
            long j3 = this.e;
            if (j3 > 0) {
                return 1000 / j3;
            }
            return 0L;
        }
        com.tencent.liteav.basic.b.b bVar = this.a;
        if ((bVar != null ? bVar.t() : 0L) > 0) {
            j2 = 50;
        } else if (this.f) {
            j2 = 200;
        }
        long a = a(j, j2);
        if (this.f) {
            f = d(a);
        } else {
            f = c(a);
        }
        return ((float) j) / f;
    }

    public void a() {
        this.G.readLock().lock();
        Handler handler = this.r;
        if (handler != null) {
            handler.post(new b());
        }
        this.G.readLock().unlock();
        m();
    }

    void c() {
        if (this.b.size() != 0) {
            this.b.getFirst();
            this.b.getLast();
            com.tencent.liteav.basic.b.b bVar = this.a;
            int i = 0;
            int u = bVar != null ? bVar.u() : 0;
            if (!this.b.isEmpty() && u >= 24) {
                int i2 = 0;
                for (int i3 = 0; i3 < this.b.size(); i3++) {
                    if (this.b.get(i3).nalType == 0) {
                        i2 = i3;
                    }
                }
                while (!this.b.isEmpty() && i < i2) {
                    this.k = this.b.getFirst().dts;
                    while (!this.c.isEmpty()) {
                        com.tencent.liteav.basic.g.b first = this.c.getFirst();
                        if (first.pts > this.b.getFirst().dts) {
                            break;
                        }
                        this.a.c(first);
                        this.c.removeFirst();
                    }
                    this.b.removeFirst();
                    i++;
                }
                if (i > 0) {
                    TXCLog.w("TXCVideoJitterBuffer", "videojitter cache too maney ， so drop " + i + " frames");
                }
            }
        }
    }

    public void a(boolean z) {
        this.p = z;
    }

    public void a(com.tencent.liteav.basic.g.b bVar) {
        if (bVar != null) {
            if (bVar.pts > this.w || bVar.pts + 500 < this.w) {
                this.w = bVar.pts;
            }
            if (this.v > this.w) {
                this.v = this.w;
            }
            int i = bVar.nalType;
            if (i == 0) {
                this.x = this.y;
                this.y = 1;
            } else if (i == 2 || i == 1) {
                this.y++;
            }
            this.G.readLock().lock();
            Handler handler = this.r;
            if (handler != null) {
                handler.post(new e(bVar));
            }
            this.G.readLock().unlock();
        }
    }

    public long d() {
        return this.w - this.v;
    }

    public void b(boolean z) {
        this.f = z;
    }

    public long e() {
        return this.d;
    }

    public long f() {
        return this.v;
    }

    private long a(long j, long j2) {
        long j3 = this.e;
        if (j3 > 0) {
            long j4 = 1000 / j3;
            if (j < j4) {
                j = j4;
            }
        }
        return j > j2 ? j : j2;
    }

    public void a(float f) {
        this.g = f;
    }

    public void a(long j) {
        this.v = j;
        if (this.v > this.w) {
            this.v = this.w;
        }
    }
}
