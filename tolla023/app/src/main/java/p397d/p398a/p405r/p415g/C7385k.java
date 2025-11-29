package p397d.p398a.p405r.p415g;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p397d.p398a.AbstractC7257k;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p402o.C7271c;
import p397d.p398a.p405r.p406a.EnumC7292c;
import p397d.p398a.p405r.p407b.C7310b;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.r.g.k */
/* loaded from: classes2.dex */
public final class C7385k extends AbstractC7257k {

    /* renamed from: b */
    private static final C7385k f29747b = new C7385k();

    /* renamed from: d.a.r.g.k$a */
    /* loaded from: classes2.dex */
    static final class RunnableC7386a implements Runnable {

        /* renamed from: a */
        private final Runnable f29748a;

        /* renamed from: b */
        private final C7388c f29749b;

        /* renamed from: c */
        private final long f29750c;

        RunnableC7386a(Runnable runnable, C7388c c7388c, long j) {
            this.f29748a = runnable;
            this.f29749b = c7388c;
            this.f29750c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f29749b.f29758d) {
                long m2567a = this.f29749b.m2567a(TimeUnit.MILLISECONDS);
                long j = this.f29750c;
                if (j > m2567a) {
                    try {
                        Thread.sleep(j - m2567a);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        C7403a.m2403p(e);
                        return;
                    }
                }
                if (this.f29749b.f29758d) {
                    return;
                }
                this.f29748a.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.g.k$b */
    /* loaded from: classes2.dex */
    public static final class C7387b implements Comparable<C7387b> {

        /* renamed from: a */
        final Runnable f29751a;

        /* renamed from: b */
        final long f29752b;

        /* renamed from: c */
        final int f29753c;

        /* renamed from: d */
        volatile boolean f29754d;

        C7387b(Runnable runnable, Long l, int i) {
            this.f29751a = runnable;
            this.f29752b = l.longValue();
            this.f29753c = i;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C7387b c7387b) {
            int m2530b = C7310b.m2530b(this.f29752b, c7387b.f29752b);
            return m2530b == 0 ? C7310b.m2531a(this.f29753c, c7387b.f29753c) : m2530b;
        }
    }

    /* renamed from: d.a.r.g.k$c */
    /* loaded from: classes2.dex */
    static final class C7388c extends AbstractC7257k.AbstractC7259b implements AbstractC7270b {

        /* renamed from: a */
        final PriorityBlockingQueue<C7387b> f29755a = new PriorityBlockingQueue<>();

        /* renamed from: b */
        private final AtomicInteger f29756b = new AtomicInteger();

        /* renamed from: c */
        final AtomicInteger f29757c = new AtomicInteger();

        /* renamed from: d */
        volatile boolean f29758d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d.a.r.g.k$c$a */
        /* loaded from: classes2.dex */
        public final class RunnableC7389a implements Runnable {

            /* renamed from: a */
            final C7387b f29759a;

            RunnableC7389a(C7387b c7387b) {
                this.f29759a = c7387b;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f29759a.f29754d = true;
                C7388c.this.f29755a.remove(this.f29759a);
            }
        }

        C7388c() {
        }

        @Override // p397d.p398a.AbstractC7257k.AbstractC7259b
        /* renamed from: b */
        public AbstractC7270b mo2441b(Runnable runnable) {
            return m2439d(runnable, m2567a(TimeUnit.MILLISECONDS));
        }

        @Override // p397d.p398a.AbstractC7257k.AbstractC7259b
        /* renamed from: c */
        public AbstractC7270b mo2440c(Runnable runnable, long j, TimeUnit timeUnit) {
            long m2567a = m2567a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return m2439d(new RunnableC7386a(runnable, this, m2567a), m2567a);
        }

        /* renamed from: d */
        AbstractC7270b m2439d(Runnable runnable, long j) {
            if (this.f29758d) {
                return EnumC7292c.INSTANCE;
            }
            C7387b c7387b = new C7387b(runnable, Long.valueOf(j), this.f29757c.incrementAndGet());
            this.f29755a.add(c7387b);
            if (this.f29756b.getAndIncrement() != 0) {
                return C7271c.m2554b(new RunnableC7389a(c7387b));
            }
            int i = 1;
            while (!this.f29758d) {
                C7387b poll = this.f29755a.poll();
                if (poll == null) {
                    i = this.f29756b.addAndGet(-i);
                    if (i == 0) {
                        return EnumC7292c.INSTANCE;
                    }
                } else if (!poll.f29754d) {
                    poll.f29751a.run();
                }
            }
            this.f29755a.clear();
            return EnumC7292c.INSTANCE;
        }

        @Override // p397d.p398a.p402o.AbstractC7270b
        public void dispose() {
            this.f29758d = true;
        }
    }

    C7385k() {
    }

    /* renamed from: d */
    public static C7385k m2443d() {
        return f29747b;
    }

    @Override // p397d.p398a.AbstractC7257k
    /* renamed from: a */
    public AbstractC7257k.AbstractC7259b mo2446a() {
        return new C7388c();
    }

    @Override // p397d.p398a.AbstractC7257k
    /* renamed from: b */
    public AbstractC7270b mo2445b(Runnable runnable) {
        C7403a.m2401r(runnable).run();
        return EnumC7292c.INSTANCE;
    }

    @Override // p397d.p398a.AbstractC7257k
    /* renamed from: c */
    public AbstractC7270b mo2444c(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            C7403a.m2401r(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            C7403a.m2403p(e);
        }
        return EnumC7292c.INSTANCE;
    }
}
