package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.ForwardingListenableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class MoreExecutors {

    /* renamed from: com.google.common.util.concurrent.MoreExecutors$1 */
    /* loaded from: classes2.dex */
    public final class RunnableC39191 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ BlockingQueue f26607a;

        /* renamed from: b */
        public final /* synthetic */ ListenableFuture f26608b;

        @Override // java.lang.Runnable
        public void run() {
            this.f26607a.add(this.f26608b);
        }
    }

    /* renamed from: com.google.common.util.concurrent.MoreExecutors$3 */
    /* loaded from: classes2.dex */
    public final class C39213 extends WrappingExecutorService {

        /* renamed from: b */
        public final /* synthetic */ Supplier f26611b;

        @Override // com.google.common.util.concurrent.WrappingExecutorService
        /* renamed from: a */
        public <T> Callable<T> mo16700a(Callable<T> callable) {
            return Callables.m16840a(callable, this.f26611b);
        }

        @Override // com.google.common.util.concurrent.WrappingExecutorService
        /* renamed from: a */
        public Runnable mo16702a(Runnable runnable) {
            return Callables.m16842a(runnable, this.f26611b);
        }
    }

    /* renamed from: com.google.common.util.concurrent.MoreExecutors$4 */
    /* loaded from: classes2.dex */
    public final class C39224 extends WrappingScheduledExecutorService {

        /* renamed from: c */
        public final /* synthetic */ Supplier f26612c;

        @Override // com.google.common.util.concurrent.WrappingExecutorService
        /* renamed from: a */
        public <T> Callable<T> mo16700a(Callable<T> callable) {
            return Callables.m16840a(callable, this.f26612c);
        }

        @Override // com.google.common.util.concurrent.WrappingExecutorService
        /* renamed from: a */
        public Runnable mo16702a(Runnable runnable) {
            return Callables.m16842a(runnable, this.f26612c);
        }
    }

    /* renamed from: com.google.common.util.concurrent.MoreExecutors$5 */
    /* loaded from: classes2.dex */
    static class ExecutorC39235 implements Executor {

        /* renamed from: a */
        public boolean f26613a = true;

        /* renamed from: b */
        public final /* synthetic */ Executor f26614b;

        /* renamed from: c */
        public final /* synthetic */ AbstractFuture f26615c;

        public ExecutorC39235(Executor executor, AbstractFuture abstractFuture) {
            this.f26614b = executor;
            this.f26615c = abstractFuture;
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            try {
                this.f26614b.execute(new Runnable() { // from class: com.google.common.util.concurrent.MoreExecutors.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ExecutorC39235.this.f26613a = false;
                        runnable.run();
                    }
                });
            } catch (RejectedExecutionException e) {
                if (this.f26613a) {
                    this.f26615c.mo16734a((Throwable) e);
                }
            }
        }
    }

    @VisibleForTesting
    @GwtIncompatible
    /* loaded from: classes2.dex */
    static class Application {

        /* renamed from: com.google.common.util.concurrent.MoreExecutors$Application$1 */
        /* loaded from: classes2.dex */
        public class RunnableC39251 implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ ExecutorService f26617a;

            /* renamed from: b */
            public final /* synthetic */ long f26618b;

            /* renamed from: c */
            public final /* synthetic */ TimeUnit f26619c;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f26617a.shutdown();
                    this.f26617a.awaitTermination(this.f26618b, this.f26619c);
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    private static final class DirectExecutorService extends AbstractListeningExecutorService {

        /* renamed from: a */
        public final Object f26620a = new Object();

        /* renamed from: b */
        public int f26621b = 0;

        /* renamed from: c */
        public boolean f26622c = false;

        /* renamed from: a */
        public final void m16771a() {
            synchronized (this.f26620a) {
                int i = this.f26621b - 1;
                this.f26621b = i;
                if (i == 0) {
                    this.f26620a.notifyAll();
                }
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
            long nanos = timeUnit.toNanos(j);
            synchronized (this.f26620a) {
                while (true) {
                    if (this.f26622c && this.f26621b == 0) {
                        return true;
                    }
                    if (nanos <= 0) {
                        return false;
                    }
                    long nanoTime = System.nanoTime();
                    TimeUnit.NANOSECONDS.timedWait(this.f26620a, nanos);
                    nanos -= System.nanoTime() - nanoTime;
                }
            }
        }

        /* renamed from: b */
        public final void m16770b() {
            synchronized (this.f26620a) {
                if (!this.f26622c) {
                    this.f26621b++;
                } else {
                    throw new RejectedExecutionException("Executor already shutdown");
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            m16770b();
            try {
                runnable.run();
            } finally {
                m16771a();
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            boolean z;
            synchronized (this.f26620a) {
                z = this.f26622c;
            }
            return z;
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            boolean z;
            synchronized (this.f26620a) {
                z = this.f26622c && this.f26621b == 0;
            }
            return z;
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
            synchronized (this.f26620a) {
                this.f26622c = true;
                if (this.f26621b == 0) {
                    this.f26620a.notifyAll();
                }
            }
        }

        @Override // java.util.concurrent.ExecutorService
        public List<Runnable> shutdownNow() {
            shutdown();
            return Collections.emptyList();
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    private static class ListeningDecorator extends AbstractListeningExecutorService {

        /* renamed from: a */
        public final ExecutorService f26623a;

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.f26623a.awaitTermination(j, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f26623a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f26623a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f26623a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f26623a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            return this.f26623a.shutdownNow();
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    private static final class ScheduledListeningDecorator extends ListeningDecorator implements ListeningScheduledExecutorService {

        /* renamed from: b */
        public final ScheduledExecutorService f26624b;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes2.dex */
        public static final class ListenableScheduledTask<V> extends ForwardingListenableFuture.SimpleForwardingListenableFuture<V> implements ListenableScheduledFuture<V> {

            /* renamed from: b */
            public final ScheduledFuture<?> f26625b;

            public ListenableScheduledTask(ListenableFuture<V> listenableFuture, ScheduledFuture<?> scheduledFuture) {
                super(listenableFuture);
                this.f26625b = scheduledFuture;
            }

            /* renamed from: a */
            public int compareTo(Delayed delayed) {
                return this.f26625b.compareTo(delayed);
            }

            @Override // com.google.common.util.concurrent.ForwardingFuture, java.util.concurrent.Future
            public boolean cancel(boolean z) {
                boolean cancel = super.cancel(z);
                if (cancel) {
                    this.f26625b.cancel(z);
                }
                return cancel;
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f26625b.getDelay(timeUnit);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @GwtIncompatible
        /* loaded from: classes2.dex */
        public static final class NeverSuccessfulListenableFutureTask extends AbstractFuture.TrustedFuture<Void> implements Runnable {

            /* renamed from: h */
            public final Runnable f26626h;

            public NeverSuccessfulListenableFutureTask(Runnable runnable) {
                Preconditions.m19035a(runnable);
                this.f26626h = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f26626h.run();
                } catch (Throwable th) {
                    mo16734a(th);
                    Throwables.m18953a(th);
                    throw null;
                }
            }
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ListenableScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            NeverSuccessfulListenableFutureTask neverSuccessfulListenableFutureTask = new NeverSuccessfulListenableFutureTask(runnable);
            return new ListenableScheduledTask(neverSuccessfulListenableFutureTask, this.f26624b.scheduleAtFixedRate(neverSuccessfulListenableFutureTask, j, j2, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ListenableScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            NeverSuccessfulListenableFutureTask neverSuccessfulListenableFutureTask = new NeverSuccessfulListenableFutureTask(runnable);
            return new ListenableScheduledTask(neverSuccessfulListenableFutureTask, this.f26624b.scheduleWithFixedDelay(neverSuccessfulListenableFutureTask, j, j2, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ListenableScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            TrustedListenableFutureTask a = TrustedListenableFutureTask.m16713a(runnable, (Object) null);
            return new ListenableScheduledTask(a, this.f26624b.schedule(a, j, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public <V> ListenableScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
            TrustedListenableFutureTask a = TrustedListenableFutureTask.m16712a((Callable) callable);
            return new ListenableScheduledTask(a, this.f26624b.schedule(a, j, timeUnit));
        }
    }

    /* renamed from: a */
    public static Executor m16777a() {
        return DirectExecutor.INSTANCE;
    }

    @GwtIncompatible
    /* renamed from: b */
    public static boolean m16773b() {
        if (System.getProperty("com.google.appengine.runtime.environment") == null) {
            return false;
        }
        try {
            return Class.forName("com.google.apphosting.api.ApiProxy").getMethod("getCurrentEnvironment", new Class[0]).invoke(null, new Object[0]) != null;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    @Beta
    @GwtIncompatible
    /* renamed from: c */
    public static ThreadFactory m16772c() {
        Throwable e;
        if (!m16773b()) {
            return Executors.defaultThreadFactory();
        }
        try {
            return (ThreadFactory) Class.forName("com.google.appengine.api.ThreadManager").getMethod("currentRequestThreadFactory", new Class[0]).invoke(null, new Object[0]);
        } catch (ClassNotFoundException e2) {
            e = e2;
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", e);
        } catch (IllegalAccessException e3) {
            e = e3;
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", e);
        } catch (NoSuchMethodException e4) {
            e = e4;
            throw new RuntimeException("Couldn't invoke ThreadManager.currentRequestThreadFactory", e);
        } catch (InvocationTargetException e5) {
            Throwables.m18953a(e5.getCause());
            throw null;
        }
    }

    @GwtIncompatible
    /* renamed from: a */
    public static Thread m16776a(String str, Runnable runnable) {
        Preconditions.m19035a(str);
        Preconditions.m19035a(runnable);
        Thread newThread = m16772c().newThread(runnable);
        try {
            newThread.setName(str);
        } catch (SecurityException unused) {
        }
        return newThread;
    }

    @GwtIncompatible
    /* renamed from: a */
    public static Executor m16775a(final Executor executor, final Supplier<String> supplier) {
        Preconditions.m19035a(executor);
        Preconditions.m19035a(supplier);
        return m16773b() ? executor : new Executor() { // from class: com.google.common.util.concurrent.MoreExecutors.2
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                executor.execute(Callables.m16842a(runnable, supplier));
            }
        };
    }

    /* renamed from: a */
    public static Executor m16774a(Executor executor, AbstractFuture<?> abstractFuture) {
        Preconditions.m19035a(executor);
        Preconditions.m19035a(abstractFuture);
        return executor == m16777a() ? executor : new ExecutorC39235(executor, abstractFuture);
    }
}
