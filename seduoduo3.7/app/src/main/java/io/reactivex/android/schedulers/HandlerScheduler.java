package io.reactivex.android.schedulers;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class HandlerScheduler extends Scheduler {

    /* renamed from: b */
    public final Handler f35540b;

    /* renamed from: c */
    public final boolean f35541c;

    /* loaded from: classes2.dex */
    private static final class ScheduledRunnable implements Runnable, Disposable {

        /* renamed from: a */
        public final Handler f35545a;

        /* renamed from: b */
        public final Runnable f35546b;

        /* renamed from: c */
        public volatile boolean f35547c;

        public ScheduledRunnable(Handler handler, Runnable runnable) {
            this.f35545a = handler;
            this.f35546b = runnable;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35545a.removeCallbacks(this);
            this.f35547c = true;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35547c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f35546b.run();
            } catch (Throwable th) {
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    public HandlerScheduler(Handler handler, boolean z) {
        this.f35540b = handler;
        this.f35541c = z;
    }

    @Override // io.reactivex.Scheduler
    /* renamed from: a */
    public Disposable mo4750a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        } else if (timeUnit != null) {
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(this.f35540b, RxJavaPlugins.m4587a(runnable));
            this.f35540b.postDelayed(scheduledRunnable, timeUnit.toMillis(j));
            return scheduledRunnable;
        } else {
            throw new NullPointerException("unit == null");
        }
    }

    @Override // io.reactivex.Scheduler
    /* renamed from: b */
    public Scheduler.Worker mo4526b() {
        return new HandlerWorker(this.f35540b, this.f35541c);
    }

    /* loaded from: classes2.dex */
    private static final class HandlerWorker extends Scheduler.Worker {

        /* renamed from: a */
        public final Handler f35542a;

        /* renamed from: b */
        public final boolean f35543b;

        /* renamed from: c */
        public volatile boolean f35544c;

        public HandlerWorker(Handler handler, boolean z) {
            this.f35542a = handler;
            this.f35543b = z;
        }

        @Override // io.reactivex.Scheduler.Worker
        @SuppressLint({"NewApi"})
        /* renamed from: a */
        public Disposable mo4524a(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            } else if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            } else if (this.f35544c) {
                return Disposables.m5642a();
            } else {
                ScheduledRunnable scheduledRunnable = new ScheduledRunnable(this.f35542a, RxJavaPlugins.m4587a(runnable));
                Message obtain = Message.obtain(this.f35542a, scheduledRunnable);
                obtain.obj = this;
                if (this.f35543b) {
                    obtain.setAsynchronous(true);
                }
                this.f35542a.sendMessageDelayed(obtain, timeUnit.toMillis(j));
                if (!this.f35544c) {
                    return scheduledRunnable;
                }
                this.f35542a.removeCallbacks(scheduledRunnable);
                return Disposables.m5642a();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35544c;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f35544c = true;
            this.f35542a.removeCallbacksAndMessages(this);
        }
    }
}
