package p114io.reactivex.schedulers;

import java.util.concurrent.Callable;
import p114io.reactivex.Scheduler;
import p114io.reactivex.internal.schedulers.ComputationScheduler;
import p114io.reactivex.internal.schedulers.IoScheduler;
import p114io.reactivex.internal.schedulers.NewThreadScheduler;
import p114io.reactivex.internal.schedulers.SingleScheduler;
import p114io.reactivex.internal.schedulers.TrampolineScheduler;
import p114io.reactivex.plugins.RxJavaPlugins;

/* renamed from: io.reactivex.schedulers.Schedulers */
public final class Schedulers {
    static final Scheduler COMPUTATION = RxJavaPlugins.initComputationScheduler(new ComputationTask());

    /* renamed from: IO */
    static final Scheduler f3034IO = RxJavaPlugins.initIoScheduler(new IOTask());
    static final Scheduler NEW_THREAD = RxJavaPlugins.initNewThreadScheduler(new NewThreadTask());
    static final Scheduler TRAMPOLINE = TrampolineScheduler.instance();

    /* access modifiers changed from: package-private */
    /* renamed from: io.reactivex.schedulers.Schedulers$ComputationHolder */
    public static final class ComputationHolder {
        static final Scheduler DEFAULT = new ComputationScheduler();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: io.reactivex.schedulers.Schedulers$IoHolder */
    public static final class IoHolder {
        static final Scheduler DEFAULT = new IoScheduler();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: io.reactivex.schedulers.Schedulers$NewThreadHolder */
    public static final class NewThreadHolder {
        static final Scheduler DEFAULT = new NewThreadScheduler();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: io.reactivex.schedulers.Schedulers$SingleHolder */
    public static final class SingleHolder {
        static final Scheduler DEFAULT = new SingleScheduler();
    }

    static {
        RxJavaPlugins.initSingleScheduler(new SingleTask());
    }

    public static Scheduler computation() {
        return RxJavaPlugins.onComputationScheduler(COMPUTATION);
    }

    /* renamed from: io */
    public static Scheduler m3306io() {
        return RxJavaPlugins.onIoScheduler(f3034IO);
    }

    public static Scheduler trampoline() {
        return TRAMPOLINE;
    }

    public static Scheduler newThread() {
        return RxJavaPlugins.onNewThreadScheduler(NEW_THREAD);
    }

    /* renamed from: io.reactivex.schedulers.Schedulers$IOTask */
    static final class IOTask implements Callable<Scheduler> {
        IOTask() {
        }

        @Override // java.util.concurrent.Callable
        public Scheduler call() throws Exception {
            return IoHolder.DEFAULT;
        }
    }

    /* renamed from: io.reactivex.schedulers.Schedulers$NewThreadTask */
    static final class NewThreadTask implements Callable<Scheduler> {
        NewThreadTask() {
        }

        @Override // java.util.concurrent.Callable
        public Scheduler call() throws Exception {
            return NewThreadHolder.DEFAULT;
        }
    }

    /* renamed from: io.reactivex.schedulers.Schedulers$SingleTask */
    static final class SingleTask implements Callable<Scheduler> {
        SingleTask() {
        }

        @Override // java.util.concurrent.Callable
        public Scheduler call() throws Exception {
            return SingleHolder.DEFAULT;
        }
    }

    /* renamed from: io.reactivex.schedulers.Schedulers$ComputationTask */
    static final class ComputationTask implements Callable<Scheduler> {
        ComputationTask() {
        }

        @Override // java.util.concurrent.Callable
        public Scheduler call() throws Exception {
            return ComputationHolder.DEFAULT;
        }
    }
}
