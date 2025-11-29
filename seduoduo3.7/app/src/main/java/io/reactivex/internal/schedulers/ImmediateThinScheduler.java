package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class ImmediateThinScheduler extends Scheduler {

    /* renamed from: b */
    public static final Scheduler f39643b = new ImmediateThinScheduler();

    /* renamed from: c */
    public static final Scheduler.Worker f39644c = new ImmediateThinWorker();

    /* renamed from: d */
    public static final Disposable f39645d = Disposables.m5639b();

    static {
        f39645d.mo124a();
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4751a(@NonNull Runnable runnable) {
        runnable.run();
        return f39645d;
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: b */
    public Scheduler.Worker mo4526b() {
        return f39644c;
    }

    /* loaded from: classes2.dex */
    static final class ImmediateThinWorker extends Scheduler.Worker {
        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4525a(@NonNull Runnable runnable) {
            runnable.run();
            return ImmediateThinScheduler.f39645d;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return false;
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4524a(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
        }

        @Override // io.reactivex.Scheduler.Worker
        @NonNull
        /* renamed from: a */
        public Disposable mo4779a(@NonNull Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
        }
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4750a(@NonNull Runnable runnable, long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }

    @Override // io.reactivex.Scheduler
    @NonNull
    /* renamed from: a */
    public Disposable mo4753a(@NonNull Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support periodic execution");
    }
}
