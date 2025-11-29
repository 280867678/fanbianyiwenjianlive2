package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.reactivex.internal.schedulers.l */
/* loaded from: classes3.dex */
public final class C18501l extends AbstractC17743ah {

    /* renamed from: b */
    private static final C18501l f58893b = new C18501l();

    /* renamed from: e */
    public static C18501l m16607e() {
        return f58893b;
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: b */
    public AbstractC17743ah.AbstractC17746c mo16608b() {
        return new C18504c();
    }

    C18501l() {
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16610a(@AbstractC17758e Runnable runnable) {
        C17793a.m17091a(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16609a(@AbstractC17758e Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            C17793a.m17091a(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            C17793a.m17090a(e);
        }
        return EmptyDisposable.INSTANCE;
    }

    /* renamed from: io.reactivex.internal.schedulers.l$c */
    /* loaded from: classes3.dex */
    static final class C18504c extends AbstractC17743ah.AbstractC17746c implements AbstractC17789b {

        /* renamed from: c */
        volatile boolean f58903c;

        /* renamed from: a */
        final PriorityBlockingQueue<C18503b> f58901a = new PriorityBlockingQueue<>();

        /* renamed from: d */
        private final AtomicInteger f58904d = new AtomicInteger();

        /* renamed from: b */
        final AtomicInteger f58902b = new AtomicInteger();

        C18504c() {
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16605a(@AbstractC17758e Runnable runnable) {
            return m16604a(runnable, mo17005a(TimeUnit.MILLISECONDS));
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16603a(@AbstractC17758e Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit) {
            long a = mo17005a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return m16604a(new RunnableC18502a(runnable, this, a), a);
        }

        /* renamed from: a */
        AbstractC17789b m16604a(Runnable runnable, long j) {
            if (this.f58903c) {
                return EmptyDisposable.INSTANCE;
            }
            C18503b bVar = new C18503b(runnable, Long.valueOf(j), this.f58902b.incrementAndGet());
            this.f58901a.add(bVar);
            if (this.f58904d.getAndIncrement() != 0) {
                return C17790c.m17126a(new RunnableC18505a(bVar));
            }
            int i = 1;
            while (!this.f58903c) {
                C18503b poll = this.f58901a.poll();
                if (poll == null) {
                    i = this.f58904d.addAndGet(-i);
                    if (i == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!poll.f58900d) {
                    poll.f58897a.run();
                }
            }
            this.f58901a.clear();
            return EmptyDisposable.INSTANCE;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58903c = true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58903c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: io.reactivex.internal.schedulers.l$c$a */
        /* loaded from: classes3.dex */
        public final class RunnableC18505a implements Runnable {

            /* renamed from: a */
            final C18503b f58905a;

            RunnableC18505a(C18503b bVar) {
                this.f58905a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f58905a.f58900d = true;
                C18504c.this.f58901a.remove(this.f58905a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.schedulers.l$b */
    /* loaded from: classes3.dex */
    public static final class C18503b implements Comparable<C18503b> {

        /* renamed from: a */
        final Runnable f58897a;

        /* renamed from: b */
        final long f58898b;

        /* renamed from: c */
        final int f58899c;

        /* renamed from: d */
        volatile boolean f58900d;

        C18503b(Runnable runnable, Long l, int i) {
            this.f58897a = runnable;
            this.f58898b = l.longValue();
            this.f58899c = i;
        }

        /* renamed from: a */
        public int compareTo(C18503b bVar) {
            int a = C17871a.m16935a(this.f58898b, bVar.f58898b);
            return a == 0 ? C17871a.m16937a(this.f58899c, bVar.f58899c) : a;
        }
    }

    /* renamed from: io.reactivex.internal.schedulers.l$a */
    /* loaded from: classes3.dex */
    static final class RunnableC18502a implements Runnable {

        /* renamed from: a */
        private final Runnable f58894a;

        /* renamed from: b */
        private final C18504c f58895b;

        /* renamed from: c */
        private final long f58896c;

        RunnableC18502a(Runnable runnable, C18504c cVar, long j) {
            this.f58894a = runnable;
            this.f58895b = cVar;
            this.f58896c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f58895b.f58903c) {
                long a = this.f58895b.mo17005a(TimeUnit.MILLISECONDS);
                long j = this.f58896c;
                if (j > a) {
                    try {
                        Thread.sleep(j - a);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        C17793a.m17090a(e);
                        return;
                    }
                }
                if (!this.f58895b.f58903c) {
                    this.f58894a.run();
                }
            }
        }
    }
}
