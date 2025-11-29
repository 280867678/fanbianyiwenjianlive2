package cn.jiguang.p101bg;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p110bp.ThreadFactoryC1145c;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.jiguang.bg.p */
/* loaded from: classes.dex */
public class C1075p {

    /* renamed from: a */
    private final int f5728a;

    /* renamed from: b */
    private final ThreadPoolExecutor f5729b;

    /* renamed from: c */
    private final Handler f5730c;

    /* renamed from: e */
    private final AbstractC1056a<Object> f5732e;

    /* renamed from: g */
    private Object f5734g;

    /* renamed from: d */
    private final AtomicBoolean f5731d = new AtomicBoolean(true);

    /* renamed from: f */
    private volatile long f5733f = 0;

    /* renamed from: h */
    private CountDownLatch f5735h = new CountDownLatch(1);

    /* renamed from: cn.jiguang.bg.p$a */
    /* loaded from: classes.dex */
    static class HandlerC1078a extends Handler {

        /* renamed from: a */
        private final ExecutorService f5737a;

        HandlerC1078a(ExecutorService executorService) {
            super(C1075p.m20131d());
            this.f5737a = executorService;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                if (!this.f5737a.isShutdown()) {
                    this.f5737a.submit((Callable) message.obj);
                } else {
                    C1037c.m20337g("Step", "executor is shutdown");
                }
            } catch (Throwable th) {
                C1037c.m20335i("Step", "handleMessage e:" + th);
            }
        }
    }

    public C1075p(int i, int i2, AbstractC1056a<Object> aVar, String str) {
        this.f5728a = i2;
        this.f5732e = aVar;
        this.f5729b = new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1145c(str)) { // from class: cn.jiguang.bg.p.1
            /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
                if (r1.f5736a.f5730c.hasMessages(233) == false) goto L_0x0022;
             */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
            @Override // java.util.concurrent.ThreadPoolExecutor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            protected void afterExecute(java.lang.Runnable r2, java.lang.Throwable r3) {
                /*
                    r1 = this;
                    r2 = 1
                    int r3 = r1.getActiveCount()     // Catch: Throwable -> 0x0022
                    if (r3 > r2) goto L_0x0020
                    java.util.concurrent.BlockingQueue r3 = r1.getQueue()     // Catch: Throwable -> 0x0022
                    boolean r3 = r3.isEmpty()     // Catch: Throwable -> 0x0022
                    if (r3 == 0) goto L_0x0020
                    cn.jiguang.bg.p r3 = cn.jiguang.p101bg.C1075p.this     // Catch: Throwable -> 0x0022
                    android.os.Handler r3 = cn.jiguang.p101bg.C1075p.m20140a(r3)     // Catch: Throwable -> 0x0022
                    r0 = 233(0xe9, float:3.27E-43)
                    boolean r3 = r3.hasMessages(r0)     // Catch: Throwable -> 0x0022
                    if (r3 != 0) goto L_0x0020
                    goto L_0x0022
                L_0x0020:
                    r3 = 0
                    goto L_0x0023
                L_0x0022:
                    r3 = 1
                L_0x0023:
                    if (r3 == 0) goto L_0x0037
                    cn.jiguang.bg.p r3 = cn.jiguang.p101bg.C1075p.this     // Catch: Throwable -> 0x0037
                    java.util.concurrent.atomic.AtomicBoolean r3 = cn.jiguang.p101bg.C1075p.m20134b(r3)     // Catch: Throwable -> 0x0037
                    r3.set(r2)     // Catch: Throwable -> 0x0037
                    cn.jiguang.bg.p r2 = cn.jiguang.p101bg.C1075p.this     // Catch: Throwable -> 0x0037
                    java.util.concurrent.CountDownLatch r2 = cn.jiguang.p101bg.C1075p.m20132c(r2)     // Catch: Throwable -> 0x0037
                    r2.countDown()     // Catch: Throwable -> 0x0037
                L_0x0037:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.p101bg.C1075p.C10761.afterExecute(java.lang.Runnable, java.lang.Throwable):void");
            }
        };
        this.f5730c = new HandlerC1078a(this.f5729b);
    }

    /* renamed from: b */
    private synchronized long m20135b(long j) {
        long j2 = this.f5733f + j;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (j2 < uptimeMillis) {
            this.f5733f = uptimeMillis;
            return -1L;
        }
        this.f5733f = j2;
        return j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static Looper m20131d() {
        HandlerThread handlerThread = new HandlerThread("jg_step_thread") { // from class: cn.jiguang.bg.p.2
            @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    super.run();
                } catch (Throwable unused) {
                }
            }
        };
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        return looper == null ? Looper.getMainLooper() : looper;
    }

    /* renamed from: a */
    public synchronized Object m20141a(long j) {
        if (m20142a()) {
            return this.f5734g;
        } else if (this.f5731d.get()) {
            return null;
        } else {
            try {
                if (j != -1) {
                    this.f5735h.await(j, TimeUnit.MILLISECONDS);
                } else {
                    this.f5735h.await();
                }
            } catch (InterruptedException unused) {
            }
            if (this.f5735h.getCount() == 0) {
                this.f5735h = new CountDownLatch(1);
            }
            return this.f5734g;
        }
    }

    /* renamed from: a */
    public void m20139a(Object obj) {
        if (!m20142a() && obj != null) {
            this.f5734g = obj;
            this.f5735h.countDown();
            AbstractC1056a<Object> aVar = this.f5732e;
            if (aVar != null) {
                aVar.m20227a(obj);
            }
            m20137a(true);
            C1037c.m20344c("Step", "done!");
        }
    }

    /* renamed from: a */
    public void m20138a(Callable<?> callable) {
        try {
            long b = m20135b(this.f5728a);
            if (b < 0) {
                this.f5729b.submit(callable);
            } else {
                Message obtain = Message.obtain();
                obtain.what = 233;
                obtain.obj = callable;
                this.f5730c.sendMessageAtTime(obtain, b);
            }
            this.f5731d.set(false);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m20137a(boolean z) {
        this.f5730c.removeMessages(233);
        if (!this.f5729b.isShutdown()) {
            if (z) {
                this.f5729b.shutdownNow();
            } else {
                this.f5729b.shutdown();
            }
        }
        try {
            this.f5730c.getLooper().quit();
        } catch (Throwable unused) {
        }
        C1037c.m20344c("Step", "StepParallelScheduler stop !");
    }

    /* renamed from: a */
    public boolean m20142a() {
        return this.f5734g != null;
    }

    /* renamed from: b */
    public void m20136b() {
        try {
            if (this.f5729b != null) {
                this.f5729b.getQueue().clear();
                this.f5730c.removeMessages(233);
            }
        } catch (Throwable th) {
            Log.w("Step", "clean executor e:" + th);
        }
    }
}
