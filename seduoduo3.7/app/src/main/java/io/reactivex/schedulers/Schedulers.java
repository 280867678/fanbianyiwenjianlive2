package io.reactivex.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.internal.schedulers.ComputationScheduler;
import io.reactivex.internal.schedulers.IoScheduler;
import io.reactivex.internal.schedulers.NewThreadScheduler;
import io.reactivex.internal.schedulers.SingleScheduler;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class Schedulers {
    @NonNull

    /* renamed from: a */
    public static final Scheduler f40007a = RxJavaPlugins.m4576e(new SingleTask());
    @NonNull

    /* renamed from: b */
    public static final Scheduler f40008b = RxJavaPlugins.m4581b(new ComputationTask());
    @NonNull

    /* renamed from: c */
    public static final Scheduler f40009c = RxJavaPlugins.m4578c(new IOTask());
    @NonNull

    /* renamed from: d */
    public static final Scheduler f40010d = TrampolineScheduler.m4749c();
    @NonNull

    /* renamed from: e */
    public static final Scheduler f40011e = RxJavaPlugins.m4577d(new NewThreadTask());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ComputationHolder {

        /* renamed from: a */
        public static final Scheduler f40012a = new ComputationScheduler();
    }

    /* loaded from: classes2.dex */
    static final class ComputationTask implements Callable<Scheduler> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Scheduler call() throws Exception {
            return ComputationHolder.f40012a;
        }
    }

    /* loaded from: classes2.dex */
    static final class IOTask implements Callable<Scheduler> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Scheduler call() throws Exception {
            return IoHolder.f40013a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class IoHolder {

        /* renamed from: a */
        public static final Scheduler f40013a = new IoScheduler();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class NewThreadHolder {

        /* renamed from: a */
        public static final Scheduler f40014a = new NewThreadScheduler();
    }

    /* loaded from: classes2.dex */
    static final class NewThreadTask implements Callable<Scheduler> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Scheduler call() throws Exception {
            return NewThreadHolder.f40014a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class SingleHolder {

        /* renamed from: a */
        public static final Scheduler f40015a = new SingleScheduler();
    }

    /* loaded from: classes2.dex */
    static final class SingleTask implements Callable<Scheduler> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Scheduler call() throws Exception {
            return SingleHolder.f40015a;
        }
    }

    public Schedulers() {
        throw new IllegalStateException("No instances!");
    }

    @NonNull
    /* renamed from: a */
    public static Scheduler m4530a() {
        return RxJavaPlugins.m4596a(f40008b);
    }

    @NonNull
    /* renamed from: b */
    public static Scheduler m4529b() {
        return RxJavaPlugins.m4583b(f40009c);
    }

    @NonNull
    /* renamed from: c */
    public static Scheduler m4528c() {
        return RxJavaPlugins.m4580c(f40007a);
    }
}
