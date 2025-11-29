package com.tencent.liteav.basic.p360b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p365g.C12455b;
import com.tencent.liteav.basic.util.TXCTimeUtil;
import java.util.LinkedList;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: com.tencent.liteav.basic.b.a */
/* loaded from: classes5.dex */
public class C12399a {

    /* renamed from: q */
    private HandlerThread f42342q;

    /* renamed from: r */
    private Handler f42343r;

    /* renamed from: a */
    private AbstractC12405b f42326a = null;

    /* renamed from: b */
    private LinkedList<C12455b> f42327b = new LinkedList<>();

    /* renamed from: c */
    private LinkedList<C12455b> f42328c = new LinkedList<>();

    /* renamed from: d */
    private long f42329d = 0;

    /* renamed from: e */
    private long f42330e = 15;

    /* renamed from: f */
    private volatile boolean f42331f = false;

    /* renamed from: g */
    private volatile float f42332g = 1.0f;

    /* renamed from: h */
    private long f42333h = 0;

    /* renamed from: i */
    private long f42334i = 0;

    /* renamed from: j */
    private long f42335j = 0;

    /* renamed from: k */
    private long f42336k = 0;

    /* renamed from: l */
    private long f42337l = 0;

    /* renamed from: m */
    private long f42338m = 0;

    /* renamed from: n */
    private long f42339n = 0;

    /* renamed from: o */
    private long f42340o = 0;

    /* renamed from: p */
    private boolean f42341p = false;

    /* renamed from: s */
    private boolean f42344s = false;

    /* renamed from: t */
    private long f42345t = 20;

    /* renamed from: u */
    private long f42346u = 0;

    /* renamed from: v */
    private volatile long f42347v = 0;

    /* renamed from: w */
    private volatile long f42348w = 0;

    /* renamed from: x */
    private int f42349x = 0;

    /* renamed from: y */
    private int f42350y = 0;

    /* renamed from: z */
    private long f42351z = 0;

    /* renamed from: A */
    private long f42319A = 0;

    /* renamed from: B */
    private long f42320B = 0;

    /* renamed from: C */
    private long f42321C = 0;

    /* renamed from: D */
    private long f42322D = 0;

    /* renamed from: E */
    private long f42323E = 0;

    /* renamed from: F */
    private long f42324F = 0;

    /* renamed from: G */
    private ReadWriteLock f42325G = new ReentrantReadWriteLock();

    /* renamed from: j */
    static /* synthetic */ long m30136j(C12399a aVar) {
        long j = aVar.f42319A + 1;
        aVar.f42319A = j;
        return j;
    }

    /* renamed from: l */
    static /* synthetic */ long m30132l(C12399a aVar) {
        long j = aVar.f42323E + 1;
        aVar.f42323E = j;
        return j;
    }

    public C12399a() {
        this.f42342q = null;
        this.f42343r = null;
        this.f42342q = new HandlerThread("VideoJitterBufferHandler");
        this.f42342q.start();
        this.f42325G.writeLock().lock();
        this.f42343r = new Handler(this.f42342q.getLooper());
        this.f42325G.writeLock().unlock();
    }

    /* renamed from: a */
    public void m30168a(final AbstractC12405b bVar) {
        this.f42325G.readLock().lock();
        Handler handler = this.f42343r;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.basic.b.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C12399a.this.f42326a = bVar;
                }
            });
        }
        this.f42325G.readLock().unlock();
    }

    /* renamed from: a */
    public void m30176a() {
        this.f42325G.readLock().lock();
        Handler handler = this.f42343r;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.basic.b.a.2
                @Override // java.lang.Runnable
                public void run() {
                    C12399a.this.f42344s = true;
                    C12399a.this.f42320B = TXCTimeUtil.getTimeTick();
                }
            });
        }
        this.f42325G.readLock().unlock();
        m30131m();
    }

    /* renamed from: b */
    public void m30165b() {
        this.f42325G.writeLock().lock();
        Handler handler = this.f42343r;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.tencent.liteav.basic.b.a.3
                @Override // java.lang.Runnable
                public void run() {
                    C12399a.this.f42344s = false;
                    C12399a.this.m30133l();
                    try {
                        Looper.myLooper().quit();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        }
        this.f42343r = null;
        this.f42325G.writeLock().unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m30133l() {
        this.f42327b.clear();
        this.f42329d = 0L;
        this.f42328c.clear();
        this.f42330e = 15L;
        this.f42333h = 0L;
        this.f42334i = 0L;
        this.f42335j = 0L;
        this.f42347v = 0L;
        this.f42348w = 0L;
        this.f42350y = 0;
        this.f42349x = 0;
        this.f42331f = false;
        this.f42332g = 1.0f;
        this.f42336k = 0L;
        this.f42340o = 0L;
        this.f42337l = 0L;
        this.f42338m = 0L;
        this.f42321C = 0L;
        this.f42322D = 0L;
        this.f42323E = 0L;
        this.f42324F = 0L;
        this.f42341p = false;
    }

    /* renamed from: a */
    public void m30166a(boolean z) {
        this.f42341p = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m30131m() {
        this.f42325G.readLock().lock();
        Handler handler = this.f42343r;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.tencent.liteav.basic.b.a.4
                @Override // java.lang.Runnable
                public void run() {
                    while (C12399a.this.f42327b != null && !C12399a.this.f42327b.isEmpty() && !C12399a.this.f42341p) {
                        C12399a.this.m30160c();
                        C12455b n = C12399a.this.m30129n();
                        if (n == null) {
                            break;
                        } else if (!(n == null || C12399a.this.f42326a == null)) {
                            C12399a.this.f42326a.mo28405b(n);
                        }
                    }
                    while (!C12399a.this.f42328c.isEmpty() && C12399a.this.f42326a != null) {
                        C12455b bVar = (C12455b) C12399a.this.f42328c.getFirst();
                        long t = C12399a.this.f42326a.mo28381t();
                        if (0 == t) {
                            t = C12399a.this.f42347v;
                        }
                        if (bVar.pts > t) {
                            break;
                        }
                        C12399a.this.f42326a.mo28400c(bVar);
                        C12399a.this.f42328c.removeFirst();
                    }
                    long timeTick = TXCTimeUtil.getTimeTick();
                    if (timeTick > C12399a.this.f42320B + 200) {
                        C12399a.this.f42351z += C12399a.this.m30156d();
                        C12399a.m30136j(C12399a.this);
                        long e = C12399a.this.m30152e();
                        C12399a.this.f42322D += e;
                        C12399a.m30132l(C12399a.this);
                        if (C12399a.this.f42323E > 0) {
                            C12399a aVar = C12399a.this;
                            aVar.f42324F = aVar.f42322D / C12399a.this.f42323E;
                        }
                        if (e > C12399a.this.f42321C) {
                            C12399a.this.f42321C = e;
                        }
                        C12399a.this.f42320B = timeTick;
                    }
                    if (C12399a.this.f42344s) {
                        C12399a.this.m30131m();
                    }
                }
            }, this.f42345t);
        }
        this.f42325G.readLock().unlock();
    }

    /* renamed from: a */
    public void m30167a(final C12455b bVar) {
        if (bVar != null) {
            if (bVar.pts > this.f42348w || bVar.pts + 500 < this.f42348w) {
                this.f42348w = bVar.pts;
            }
            if (this.f42347v > this.f42348w) {
                this.f42347v = this.f42348w;
            }
            if (bVar.nalType == 0) {
                this.f42349x = this.f42350y;
                this.f42350y = 1;
            } else if (bVar.nalType == 2 || bVar.nalType == 1) {
                this.f42350y++;
            }
            this.f42325G.readLock().lock();
            Handler handler = this.f42343r;
            if (handler != null) {
                handler.post(new Runnable() { // from class: com.tencent.liteav.basic.b.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        C12399a aVar;
                        if (bVar.nalType == 6) {
                            C12399a.this.f42328c.add(bVar);
                            return;
                        }
                        C12399a.this.f42327b.add(bVar);
                        C12399a.this.f42329d = aVar.f42327b.size();
                        if (C12399a.this.f42326a != null) {
                            C12399a.this.f42329d += C12399a.this.f42326a.mo28380u();
                        }
                        C12399a.this.m30151e(bVar.dts);
                    }
                });
            }
            this.f42325G.readLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public C12455b m30129n() {
        long j;
        LinkedList<C12455b> linkedList = this.f42327b;
        if (linkedList != null && !linkedList.isEmpty()) {
            if (this.f42347v > this.f42348w) {
                this.f42347v = this.f42348w;
            }
            long timeTick = TXCTimeUtil.getTimeTick();
            boolean z = true;
            if (this.f42336k != 0) {
                C12455b first = this.f42327b.getFirst();
                if (first.dts > this.f42336k) {
                    j = m30164b(first.dts - this.f42336k);
                } else {
                    long b = m30164b(0L);
                    TXCLog.m29913w("TXCVideoJitterBuffer", "videojitter pull nal with invalid ts, current dts [" + first.dts + "] < last dts[ " + this.f42336k + "]!!! decInterval is " + b);
                    j = b;
                }
                long j2 = this.f42340o;
                long j3 = this.f42346u;
                if (j + j2 <= timeTick + j3) {
                    this.f42346u = (j3 + timeTick) - (j2 + j);
                    if (this.f42346u > j) {
                        this.f42346u = j;
                    }
                } else {
                    z = false;
                }
            }
            if (z) {
                C12455b o = m30127o();
                m30147f(o.dts);
                this.f42340o = timeTick;
                return o;
            }
        }
        return null;
    }

    /* renamed from: b */
    private long m30164b(long j) {
        float f;
        long j2 = 500;
        if (j > 500) {
            j = 500;
        }
        if (j <= 0) {
            long j3 = this.f42330e;
            if (j3 > 0) {
                return 1000 / j3;
            }
            return 0L;
        }
        AbstractC12405b bVar = this.f42326a;
        if ((bVar != null ? bVar.mo28381t() : 0L) > 0) {
            j2 = 50;
        } else if (this.f42331f) {
            j2 = 200;
        }
        long a = m30173a(j, j2);
        if (this.f42331f) {
            f = m30155d(a);
        } else {
            f = m30159c(a);
        }
        return ((float) j) / f;
    }

    /* renamed from: a */
    private long m30173a(long j, long j2) {
        long j3 = this.f42330e;
        if (j3 > 0) {
            long j4 = 1000 / j3;
            if (j < j4) {
                j = j4;
            }
        }
        return j > j2 ? j : j2;
    }

    /* renamed from: c */
    private float m30159c(long j) {
        AbstractC12405b bVar;
        AbstractC12405b bVar2 = this.f42326a;
        if ((bVar2 != null ? bVar2.mo28380u() : 0) > 24) {
            TXCLog.m29916e("TXCVideoJitterBuffer", "videojitter pull nal with speed : 0.1");
            return 0.1f;
        }
        AbstractC12405b bVar3 = this.f42326a;
        long j2 = 0;
        long t = bVar3 != null ? bVar3.mo28381t() : 0L;
        if (t <= 0) {
            long j3 = this.f42348w > this.f42347v ? this.f42348w - this.f42347v : 0L;
            long j4 = this.f42332g * 1000.0f;
            if (this.f42326a != null) {
                j2 = this.f42339n * bVar.mo28380u();
            }
            if (j2 <= j4) {
                j2 = j4;
            }
            float f = j3 > j + j2 ? 1.1f : 1.0f;
            if (j3 <= j2) {
                return 1.0f;
            }
            return f;
        } else if (t >= this.f42347v + j) {
            return t >= (this.f42347v + j) + 200 ? 2.2f : 1.2f;
        } else {
            long j5 = t + j;
            if (this.f42347v >= j5) {
                return this.f42347v >= j5 + 200 ? 0.5f : 0.9f;
            }
            return 1.0f;
        }
    }

    /* renamed from: d */
    private float m30155d(long j) {
        AbstractC12405b bVar;
        AbstractC12405b bVar2;
        AbstractC12405b bVar3 = this.f42326a;
        if ((bVar3 != null ? bVar3.mo28380u() : 0) > 24) {
            TXCLog.m29916e("TXCVideoJitterBuffer", "videojitter pull nal with speed : 0.1");
            return 0.1f;
        }
        AbstractC12405b bVar4 = this.f42326a;
        long j2 = 0;
        long t = bVar4 != null ? bVar4.mo28381t() : 0L;
        if (t <= 0 || (bVar2 = this.f42326a) == null || 0 == bVar2.mo28382s()) {
            long j3 = this.f42348w > this.f42347v ? this.f42348w - this.f42347v : 0L;
            long j4 = this.f42332g * 1000.0f;
            if (this.f42326a != null) {
                j2 = this.f42339n * bVar.mo28380u();
            }
            if (j2 <= j4) {
                j2 = j4;
            }
            float f = j3 > j + j2 ? 1.2f : 1.0f;
            if (j3 <= j2) {
                return 1.0f;
            }
            return f;
        } else if (t >= this.f42347v + j) {
            return t >= (this.f42347v + j) + 200 ? 2.2f : 1.5f;
        } else {
            long j5 = t + j;
            if (this.f42347v < j5 || this.f42347v >= 400 + j5) {
                return 1.0f;
            }
            return this.f42347v >= j5 + 200 ? 0.5f : 0.7f;
        }
    }

    /* renamed from: c */
    void m30160c() {
        if (this.f42327b.size() != 0) {
            this.f42327b.getFirst();
            this.f42327b.getLast();
            AbstractC12405b bVar = this.f42326a;
            int i = 0;
            int u = bVar != null ? bVar.mo28380u() : 0;
            if (!this.f42327b.isEmpty() && u >= 24) {
                int i2 = 0;
                for (int i3 = 0; i3 < this.f42327b.size(); i3++) {
                    if (this.f42327b.get(i3).nalType == 0) {
                        i2 = i3;
                    }
                }
                while (!this.f42327b.isEmpty() && i < i2) {
                    this.f42336k = this.f42327b.getFirst().dts;
                    while (!this.f42328c.isEmpty()) {
                        C12455b first = this.f42328c.getFirst();
                        if (first.pts > this.f42327b.getFirst().dts) {
                            break;
                        }
                        this.f42326a.mo28400c(first);
                        this.f42328c.removeFirst();
                    }
                    this.f42327b.removeFirst();
                    i++;
                }
                if (i > 0) {
                    TXCLog.m29913w("TXCVideoJitterBuffer", "videojitter cache too maney ， so drop " + i + " frames");
                }
            }
        }
    }

    /* renamed from: o */
    private C12455b m30127o() {
        AbstractC12405b bVar;
        if (this.f42327b.isEmpty()) {
            return null;
        }
        C12455b first = this.f42327b.getFirst();
        this.f42327b.removeFirst();
        this.f42329d = this.f42327b.size();
        if (this.f42326a == null) {
            return first;
        }
        this.f42329d += bVar.mo28380u();
        return first;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m30151e(long j) {
        long j2 = this.f42335j;
        if (j2 != 0) {
            long j3 = this.f42334i;
            if (j3 >= 5) {
                this.f42330e = this.f42333h / j3;
                long j4 = this.f42330e;
                if (j4 > 200) {
                    this.f42330e = 200L;
                } else if (j4 < 1) {
                    this.f42330e = 1L;
                }
                if (this.f42330e >= 30 && this.f42345t != 5) {
                    this.f42345t = 5L;
                }
                this.f42333h = 0L;
                this.f42334i = 0L;
            } else {
                long j5 = j - j2;
                if (j5 > 0) {
                    this.f42333h += 1000 / j5;
                    this.f42334i = j3 + 1;
                }
            }
        }
        this.f42335j = j;
    }

    /* renamed from: f */
    private void m30147f(long j) {
        long j2;
        long j3 = this.f42336k;
        if (j3 != 0) {
            if (j > j3) {
                j2 = j - j3;
                if (j2 > 500) {
                    j2 = 500;
                }
            } else {
                long j4 = this.f42330e;
                j2 = j4 > 0 ? 1000 / j4 : 0L;
            }
            this.f42337l += j2;
            this.f42338m++;
            long j5 = this.f42338m;
            if (j5 >= 5) {
                this.f42339n = this.f42337l / j5;
                long j6 = this.f42339n;
                if (j6 > 500) {
                    this.f42339n = 500L;
                } else if (j6 < 5) {
                    this.f42339n = 5L;
                }
                this.f42337l = 0L;
                this.f42338m = 0L;
            }
        }
        this.f42336k = j;
    }

    /* renamed from: b */
    public void m30161b(boolean z) {
        this.f42331f = z;
    }

    /* renamed from: a */
    public void m30175a(float f) {
        this.f42332g = f;
    }

    /* renamed from: a */
    public void m30174a(long j) {
        this.f42347v = j;
        if (this.f42347v > this.f42348w) {
            this.f42347v = this.f42348w;
        }
    }

    /* renamed from: d */
    public long m30156d() {
        return this.f42348w - this.f42347v;
    }

    /* renamed from: e */
    public long m30152e() {
        return this.f42329d;
    }

    /* renamed from: f */
    public long m30148f() {
        return this.f42347v;
    }

    /* renamed from: g */
    public long m30144g() {
        return this.f42348w;
    }

    /* renamed from: h */
    public int m30141h() {
        return this.f42349x;
    }

    /* renamed from: i */
    public long m30139i() {
        return this.f42321C;
    }

    /* renamed from: j */
    public long m30137j() {
        return this.f42324F;
    }

    /* renamed from: k */
    public long m30135k() {
        long j = this.f42319A;
        long j2 = j != 0 ? this.f42351z / j : 0L;
        this.f42319A = 0L;
        this.f42351z = 0L;
        return j2;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        try {
            m30165b();
        } catch (Exception unused) {
        }
    }
}
