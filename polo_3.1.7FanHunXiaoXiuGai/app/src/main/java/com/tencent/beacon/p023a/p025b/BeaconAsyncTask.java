package com.tencent.beacon.p023a.p025b;

import android.os.Handler;
import android.os.HandlerThread;
import android.support.annotation.NonNull;
import android.util.SparseArray;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.beacon.p023a.p028e.StrictMode;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.tencent.beacon.a.b.f */
/* loaded from: classes2.dex */
public class BeaconAsyncTask extends AbsAsyncTask {

    /* renamed from: b */
    public static final int f9815b = Runtime.getRuntime().availableProcessors();

    /* renamed from: c */
    public static final int f9816c = Math.max(2, Math.min(f9815b - 1, 3));

    /* renamed from: d */
    public static final AtomicInteger f9817d = new AtomicInteger(0);

    /* renamed from: e */
    public final ScheduledExecutorService f9818e;

    /* renamed from: f */
    public final SparseArray<C3267b> f9819f;

    /* renamed from: g */
    public final SparseArray<Handler> f9820g;

    /* renamed from: h */
    public boolean f9821h;

    /* renamed from: i */
    public final BeaconThreadFactory f9822i;

    /* compiled from: BeaconAsyncTask.java */
    /* renamed from: com.tencent.beacon.a.b.f$a */
    /* loaded from: classes2.dex */
    public class RunnableC3266a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ Runnable f9823b;

        public RunnableC3266a(BeaconAsyncTask fVar, Runnable runnable) {
            this.f9823b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f9823b.run();
            } catch (Throwable th) {
                if (BeaconAsyncTask.f9817d.addAndGet(1) < 100) {
                    AttaReport.m13056b().m13059a("599", "[task] run occur error!", th);
                }
                StrictMode.m12890a(th.getMessage());
                ELog.m12908a(th);
            }
        }
    }

    /* compiled from: BeaconAsyncTask.java */
    /* renamed from: com.tencent.beacon.a.b.f$b */
    /* loaded from: classes2.dex */
    public static final class C3267b {

        /* renamed from: a */
        public Future<?> f9824a;

        /* renamed from: b */
        public final Runnable f9825b;

        /* renamed from: c */
        public final long f9826c;

        /* renamed from: d */
        public final long f9827d;

        /* renamed from: e */
        public final TimeUnit f9828e;

        public C3267b(Future<?> future, Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            this.f9824a = future;
            this.f9825b = runnable;
            this.f9826c = j;
            this.f9827d = j2;
            this.f9828e = timeUnit;
        }

        /* renamed from: a */
        public boolean m13038a(boolean z) {
            return this.f9824a.cancel(z);
        }

        /* renamed from: a */
        public boolean m13041a() {
            return this.f9824a.isCancelled();
        }
    }

    public BeaconAsyncTask() {
        this(null);
    }

    /* renamed from: d */
    private boolean m13042d() {
        if (!this.f9821h) {
            return false;
        }
        ELog.m12904b("[task] was closed , should all stopped!", new Object[0]);
        return true;
    }

    @Override // com.tencent.beacon.p023a.p025b.AbsAsyncTask
    /* renamed from: a */
    public synchronized void mo13048a(@NonNull Runnable runnable) {
        if (!m13042d()) {
            this.f9818e.execute(m13044b(runnable));
        }
    }

    @Override // com.tencent.beacon.p023a.p025b.AbsAsyncTask
    /* renamed from: b */
    public synchronized void mo13046b() {
        ELog.m12909a("[task] Resumed all schedule task", new Object[0]);
        if (!m13042d()) {
            for (int i = 0; i < this.f9819f.size(); i++) {
                mo13045b(this.f9819f.keyAt(i));
            }
            ELog.m12909a("[task] Resumed all schedule task", new Object[0]);
        }
    }

    public BeaconAsyncTask(ScheduledExecutorService scheduledExecutorService) {
        this.f9821h = false;
        this.f9822i = new BeaconThreadFactory();
        this.f9818e = scheduledExecutorService == null ? Executors.newScheduledThreadPool(f9816c, this.f9822i) : scheduledExecutorService;
        this.f9819f = new SparseArray<>();
        this.f9820g = new SparseArray<>();
    }

    @Override // com.tencent.beacon.p023a.p025b.AbsAsyncTask
    /* renamed from: a */
    public synchronized void mo13051a(int i, long j, long j2, @NonNull Runnable runnable) {
        if (!m13042d()) {
            C3267b bVar = this.f9819f.get(i);
            if (bVar == null || bVar.m13041a()) {
                Runnable b = m13044b(runnable);
                if (j <= 0) {
                    j = 0;
                }
                if (j2 < 500) {
                    j2 = 500;
                }
                C3267b bVar2 = new C3267b(this.f9818e.scheduleAtFixedRate(b, j, j2, TimeUnit.MILLISECONDS), b, j, j2, TimeUnit.MILLISECONDS);
                ELog.m12909a("[task] add a new polling task! taskId: %d , periodTime: %d", Integer.valueOf(i), Long.valueOf(j2));
                this.f9819f.put(i, bVar2);
            }
        }
    }

    @Override // com.tencent.beacon.p023a.p025b.AbsAsyncTask
    /* renamed from: b */
    public synchronized void mo13045b(int i) {
        C3267b bVar = this.f9819f.get(i);
        if (bVar != null) {
            if (bVar.m13041a()) {
                bVar.f9824a = this.f9818e.scheduleAtFixedRate(bVar.f9825b, bVar.f9826c, bVar.f9827d, bVar.f9828e);
            }
        }
    }

    /* renamed from: b */
    private Runnable m13044b(Runnable runnable) {
        return new RunnableC3266a(this, runnable);
    }

    @Override // com.tencent.beacon.p023a.p025b.AbsAsyncTask
    /* renamed from: a */
    public void mo13050a(int i, boolean z) {
        C3267b bVar = this.f9819f.get(i);
        if (bVar != null && !bVar.m13041a()) {
            ELog.m12909a("[task] cancel a old pollingTaskWrapper!", new Object[0]);
            bVar.m13038a(z);
        }
    }

    @Override // com.tencent.beacon.p023a.p025b.AbsAsyncTask
    /* renamed from: a */
    public synchronized void mo13047a(boolean z) {
        if (!m13042d()) {
            for (int i = 0; i < this.f9819f.size(); i++) {
                mo13050a(this.f9819f.keyAt(i), z);
            }
            ELog.m12909a("[task] All schedule tasks stop", new Object[0]);
        }
    }

    @Override // com.tencent.beacon.p023a.p025b.AbsAsyncTask
    /* renamed from: a */
    public synchronized void mo13049a(long j, @NonNull Runnable runnable) {
        if (!m13042d()) {
            Runnable b = m13044b(runnable);
            if (j <= 0) {
                j = 0;
            }
            this.f9818e.schedule(b, j, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.tencent.beacon.p023a.p025b.AbsAsyncTask
    /* renamed from: a */
    public synchronized Handler mo13052a(int i) {
        Handler handler;
        handler = this.f9820g.get(i);
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread(this.f9822i.m13034a());
            handlerThread.start();
            handler = new Handler(handlerThread.getLooper());
        }
        this.f9820g.put(i, handler);
        return handler;
    }
}
