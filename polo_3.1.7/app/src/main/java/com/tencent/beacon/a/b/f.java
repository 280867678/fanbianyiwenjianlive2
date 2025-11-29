package com.tencent.beacon.a.b;

import android.os.Handler;
import android.os.HandlerThread;
import android.support.annotation.NonNull;
import android.util.SparseArray;
import com.tencent.beacon.a.e.c;
import com.tencent.beacon.a.e.e;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: BeaconAsyncTask.java */
/* loaded from: classes2.dex */
public class f extends com.tencent.beacon.a.b.a {

    /* renamed from: b  reason: collision with root package name */
    public static final int f5914b = Runtime.getRuntime().availableProcessors();

    /* renamed from: c  reason: collision with root package name */
    public static final int f5915c = Math.max(2, Math.min(f5914b - 1, 3));

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicInteger f5916d = new AtomicInteger(0);

    /* renamed from: e  reason: collision with root package name */
    public final ScheduledExecutorService f5917e;

    /* renamed from: f  reason: collision with root package name */
    public final SparseArray<b> f5918f;

    /* renamed from: g  reason: collision with root package name */
    public final SparseArray<Handler> f5919g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f5920h;

    /* renamed from: i  reason: collision with root package name */
    public final g f5921i;

    /* compiled from: BeaconAsyncTask.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Runnable f5922b;

        public a(f fVar, Runnable runnable) {
            this.f5922b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5922b.run();
            } catch (Throwable th) {
                if (f.f5916d.addAndGet(1) < 100) {
                    d.b().a("599", "[task] run occur error!", th);
                }
                e.a(th.getMessage());
                c.a(th);
            }
        }
    }

    /* compiled from: BeaconAsyncTask.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public Future<?> f5923a;

        /* renamed from: b  reason: collision with root package name */
        public final Runnable f5924b;

        /* renamed from: c  reason: collision with root package name */
        public final long f5925c;

        /* renamed from: d  reason: collision with root package name */
        public final long f5926d;

        /* renamed from: e  reason: collision with root package name */
        public final TimeUnit f5927e;

        public b(Future<?> future, Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            this.f5923a = future;
            this.f5924b = runnable;
            this.f5925c = j;
            this.f5926d = j2;
            this.f5927e = timeUnit;
        }

        public boolean a(boolean z) {
            return this.f5923a.cancel(z);
        }

        public boolean a() {
            return this.f5923a.isCancelled();
        }
    }

    public f() {
        this(null);
    }

    private boolean d() {
        if (!this.f5920h) {
            return false;
        }
        c.b("[task] was closed , should all stopped!", new Object[0]);
        return true;
    }

    @Override // com.tencent.beacon.a.b.a
    public synchronized void a(@NonNull Runnable runnable) {
        if (!d()) {
            this.f5917e.execute(b(runnable));
        }
    }

    @Override // com.tencent.beacon.a.b.a
    public synchronized void b() {
        c.a("[task] Resumed all schedule task", new Object[0]);
        if (!d()) {
            for (int i2 = 0; i2 < this.f5918f.size(); i2++) {
                b(this.f5918f.keyAt(i2));
            }
            c.a("[task] Resumed all schedule task", new Object[0]);
        }
    }

    public f(ScheduledExecutorService scheduledExecutorService) {
        this.f5920h = false;
        this.f5921i = new g();
        this.f5917e = scheduledExecutorService == null ? Executors.newScheduledThreadPool(f5915c, this.f5921i) : scheduledExecutorService;
        this.f5918f = new SparseArray<>();
        this.f5919g = new SparseArray<>();
    }

    @Override // com.tencent.beacon.a.b.a
    public synchronized void a(int i2, long j, long j2, @NonNull Runnable runnable) {
        if (!d()) {
            b bVar = this.f5918f.get(i2);
            if (bVar == null || bVar.a()) {
                Runnable b2 = b(runnable);
                if (j <= 0) {
                    j = 0;
                }
                if (j2 < 500) {
                    j2 = 500;
                }
                b bVar2 = new b(this.f5917e.scheduleAtFixedRate(b2, j, j2, TimeUnit.MILLISECONDS), b2, j, j2, TimeUnit.MILLISECONDS);
                c.a("[task] add a new polling task! taskId: %d , periodTime: %d", Integer.valueOf(i2), Long.valueOf(j2));
                this.f5918f.put(i2, bVar2);
            }
        }
    }

    @Override // com.tencent.beacon.a.b.a
    public synchronized void b(int i2) {
        b bVar = this.f5918f.get(i2);
        if (bVar != null) {
            if (bVar.a()) {
                bVar.f5923a = this.f5917e.scheduleAtFixedRate(bVar.f5924b, bVar.f5925c, bVar.f5926d, bVar.f5927e);
            }
        }
    }

    private Runnable b(Runnable runnable) {
        return new a(this, runnable);
    }

    @Override // com.tencent.beacon.a.b.a
    public void a(int i2, boolean z) {
        b bVar = this.f5918f.get(i2);
        if (bVar != null && !bVar.a()) {
            c.a("[task] cancel a old pollingTaskWrapper!", new Object[0]);
            bVar.a(z);
        }
    }

    @Override // com.tencent.beacon.a.b.a
    public synchronized void a(boolean z) {
        if (!d()) {
            for (int i2 = 0; i2 < this.f5918f.size(); i2++) {
                a(this.f5918f.keyAt(i2), z);
            }
            c.a("[task] All schedule tasks stop", new Object[0]);
        }
    }

    @Override // com.tencent.beacon.a.b.a
    public synchronized void a(long j, @NonNull Runnable runnable) {
        if (!d()) {
            Runnable b2 = b(runnable);
            if (j <= 0) {
                j = 0;
            }
            this.f5917e.schedule(b2, j, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.tencent.beacon.a.b.a
    public synchronized Handler a(int i2) {
        Handler handler;
        handler = this.f5919g.get(i2);
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread(this.f5921i.a());
            handlerThread.start();
            handler = new Handler(handlerThread.getLooper());
        }
        this.f5919g.put(i2, handler);
        return handler;
    }
}
