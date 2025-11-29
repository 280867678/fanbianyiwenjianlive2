package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.Service;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class AbstractScheduledService implements Service {

    /* renamed from: a */
    public static final Logger f26432a = Logger.getLogger(AbstractScheduledService.class.getName());

    /* renamed from: b */
    public final AbstractService f26433b = new ServiceDelegate(this, null);

    /* renamed from: com.google.common.util.concurrent.AbstractScheduledService$1 */
    /* loaded from: classes2.dex */
    public class C38841 extends Service.Listener {

        /* renamed from: a */
        public final /* synthetic */ ScheduledExecutorService f26434a;

        @Override // com.google.common.util.concurrent.Service.Listener
        /* renamed from: a */
        public void mo16746a(Service.State state, Throwable th) {
            this.f26434a.shutdown();
        }

        @Override // com.google.common.util.concurrent.Service.Listener
        /* renamed from: b */
        public void mo16744b(Service.State state) {
            this.f26434a.shutdown();
        }
    }

    /* renamed from: com.google.common.util.concurrent.AbstractScheduledService$1ThreadFactoryImpl  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class C1ThreadFactoryImpl implements ThreadFactory {
        public final /* synthetic */ AbstractScheduledService this$0;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return MoreExecutors.m16776a(this.this$0.m16900e(), runnable);
        }
    }

    @Beta
    /* loaded from: classes2.dex */
    public static abstract class CustomScheduler extends Scheduler {

        /* loaded from: classes2.dex */
        private class ReschedulableCallable extends ForwardingFuture<Void> implements Callable<Void> {

            /* renamed from: a */
            public final Runnable f26435a;

            /* renamed from: b */
            public final ScheduledExecutorService f26436b;

            /* renamed from: c */
            public final AbstractService f26437c;

            /* renamed from: d */
            public final ReentrantLock f26438d = new ReentrantLock();

            /* renamed from: e */
            public Future<Void> f26439e;

            public ReschedulableCallable(AbstractService abstractService, ScheduledExecutorService scheduledExecutorService, Runnable runnable) {
                this.f26435a = runnable;
                this.f26436b = scheduledExecutorService;
                this.f26437c = abstractService;
            }

            @Override // com.google.common.util.concurrent.ForwardingFuture, java.util.concurrent.Future
            public boolean cancel(boolean z) {
                this.f26438d.lock();
                try {
                    return this.f26439e.cancel(z);
                } finally {
                    this.f26438d.unlock();
                }
            }

            @Override // com.google.common.util.concurrent.ForwardingFuture, java.util.concurrent.Future
            public boolean isCancelled() {
                this.f26438d.lock();
                try {
                    return this.f26439e.isCancelled();
                } finally {
                    this.f26438d.unlock();
                }
            }

            /* renamed from: r */
            public void m16896r() {
                try {
                    Schedule a = CustomScheduler.this.m16897a();
                    Throwable th = null;
                    this.f26438d.lock();
                    try {
                        if (this.f26439e == null || !this.f26439e.isCancelled()) {
                            this.f26439e = this.f26436b.schedule(this, a.f26440a, a.f26441b);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    this.f26438d.unlock();
                    if (th != null) {
                        this.f26437c.m16884a(th);
                    }
                } catch (Throwable th3) {
                    this.f26437c.m16884a(th3);
                }
            }

            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                this.f26435a.run();
                m16896r();
                return null;
            }

            @Override // com.google.common.util.concurrent.ForwardingFuture, com.google.common.collect.ForwardingObject
            /* renamed from: q */
            public Future<Void> mo16793q() {
                throw new UnsupportedOperationException("Only cancel and isCancelled is supported by this future");
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Beta
        /* loaded from: classes2.dex */
        public static final class Schedule {

            /* renamed from: a */
            public final long f26440a;

            /* renamed from: b */
            public final TimeUnit f26441b;
        }

        public CustomScheduler() {
            super(null);
        }

        /* renamed from: a */
        public abstract Schedule m16897a() throws Exception;

        @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
        /* renamed from: a */
        public final Future<?> mo16893a(AbstractService abstractService, ScheduledExecutorService scheduledExecutorService, Runnable runnable) {
            ReschedulableCallable reschedulableCallable = new ReschedulableCallable(abstractService, scheduledExecutorService, runnable);
            reschedulableCallable.m16896r();
            return reschedulableCallable;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class Scheduler {

        /* renamed from: com.google.common.util.concurrent.AbstractScheduledService$Scheduler$1 */
        /* loaded from: classes2.dex */
        public final class C38851 extends Scheduler {

            /* renamed from: a */
            public final /* synthetic */ long f26442a;

            /* renamed from: b */
            public final /* synthetic */ long f26443b;

            /* renamed from: c */
            public final /* synthetic */ TimeUnit f26444c;

            @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
            /* renamed from: a */
            public Future<?> mo16893a(AbstractService abstractService, ScheduledExecutorService scheduledExecutorService, Runnable runnable) {
                return scheduledExecutorService.scheduleWithFixedDelay(runnable, this.f26442a, this.f26443b, this.f26444c);
            }
        }

        /* renamed from: com.google.common.util.concurrent.AbstractScheduledService$Scheduler$2 */
        /* loaded from: classes2.dex */
        public final class C38862 extends Scheduler {

            /* renamed from: a */
            public final /* synthetic */ long f26445a;

            /* renamed from: b */
            public final /* synthetic */ long f26446b;

            /* renamed from: c */
            public final /* synthetic */ TimeUnit f26447c;

            @Override // com.google.common.util.concurrent.AbstractScheduledService.Scheduler
            /* renamed from: a */
            public Future<?> mo16893a(AbstractService abstractService, ScheduledExecutorService scheduledExecutorService, Runnable runnable) {
                return scheduledExecutorService.scheduleAtFixedRate(runnable, this.f26445a, this.f26446b, this.f26447c);
            }
        }

        public /* synthetic */ Scheduler(C38841 r1) {
            this();
        }

        /* renamed from: a */
        public abstract Future<?> mo16893a(AbstractService abstractService, ScheduledExecutorService scheduledExecutorService, Runnable runnable);

        public Scheduler() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class ServiceDelegate extends AbstractService {

        /* renamed from: p */
        public volatile Future<?> f26448p;

        /* renamed from: q */
        public volatile ScheduledExecutorService f26449q;

        /* renamed from: r */
        public final ReentrantLock f26450r;

        /* renamed from: s */
        public final Runnable f26451s;

        /* renamed from: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate$1 */
        /* loaded from: classes2.dex */
        public class C38871 implements Supplier<String> {
            public final /* synthetic */ ServiceDelegate this$1;

            @Override // com.google.common.base.Supplier
            public String get() {
                return AbstractScheduledService.this.m16900e() + " " + this.this$1.mo16759a();
            }
        }

        /* renamed from: com.google.common.util.concurrent.AbstractScheduledService$ServiceDelegate$2 */
        /* loaded from: classes2.dex */
        public class RunnableC38882 implements Runnable {
            public final /* synthetic */ ServiceDelegate this$1;

            @Override // java.lang.Runnable
            public void run() {
                this.this$1.f26450r.lock();
                try {
                    AbstractScheduledService.this.m16898g();
                    this.this$1.f26448p = AbstractScheduledService.this.m16901d().mo16893a(AbstractScheduledService.this.f26433b, this.this$1.f26449q, this.this$1.f26451s);
                    this.this$1.m16878f();
                } catch (Throwable th) {
                    try {
                        this.this$1.m16884a(th);
                        if (this.this$1.f26448p != null) {
                            this.this$1.f26448p.cancel(false);
                        }
                    } finally {
                        this.this$1.f26450r.unlock();
                    }
                }
            }
        }

        /* loaded from: classes2.dex */
        class Task implements Runnable {
            public Task() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ServiceDelegate.this.f26450r.lock();
                try {
                } catch (Throwable th) {
                    try {
                        try {
                            AbstractScheduledService.this.m16899f();
                        } catch (Exception e) {
                            AbstractScheduledService.f26432a.log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable) e);
                        }
                        ServiceDelegate.this.m16884a(th);
                        ServiceDelegate.this.f26448p.cancel(false);
                    } finally {
                        ServiceDelegate.this.f26450r.unlock();
                    }
                }
                if (!ServiceDelegate.this.f26448p.isCancelled()) {
                    AbstractScheduledService.this.m16902c();
                }
            }
        }

        public ServiceDelegate() {
            this.f26450r = new ReentrantLock();
            this.f26451s = new Task();
        }

        @Override // com.google.common.util.concurrent.AbstractService
        public String toString() {
            return AbstractScheduledService.this.toString();
        }

        @Override // com.google.common.util.concurrent.AbstractService
        /* renamed from: c */
        public final void mo16749c() {
            this.f26448p.cancel(false);
            this.f26449q.execute(new Runnable() { // from class: com.google.common.util.concurrent.AbstractScheduledService.ServiceDelegate.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ServiceDelegate.this.f26450r.lock();
                        if (ServiceDelegate.this.mo16759a() != Service.State.STOPPING) {
                            ServiceDelegate.this.f26450r.unlock();
                            return;
                        }
                        AbstractScheduledService.this.m16899f();
                        ServiceDelegate.this.f26450r.unlock();
                        ServiceDelegate.this.m16877g();
                    } catch (Throwable th) {
                        ServiceDelegate.this.m16884a(th);
                    }
                }
            });
        }

        public /* synthetic */ ServiceDelegate(AbstractScheduledService abstractScheduledService, C38841 r2) {
            this();
        }
    }

    /* renamed from: c */
    public abstract void m16902c() throws Exception;

    /* renamed from: d */
    public abstract Scheduler m16901d();

    /* renamed from: e */
    public String m16900e() {
        return AbstractScheduledService.class.getSimpleName();
    }

    /* renamed from: f */
    public void m16899f() throws Exception {
    }

    /* renamed from: g */
    public void m16898g() throws Exception {
    }

    public String toString() {
        return m16900e() + " [" + mo16759a() + "]";
    }

    @Override // com.google.common.util.concurrent.Service
    /* renamed from: a */
    public final Service.State mo16759a() {
        return this.f26433b.mo16759a();
    }
}
