package p392d.p393a.p400r.p410g;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p392d.p393a.AbstractC6915k;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p397o.C6929c;
import p392d.p393a.p400r.p401a.EnumC6950c;
import p392d.p393a.p400r.p402b.C6968b;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.r.g.k */
/* loaded from: classes2.dex */
public final class C7043k extends AbstractC6915k {

    /* renamed from: b */
    private static final C7043k f28989b = new C7043k();

    /* renamed from: d.a.r.g.k$a */
    /* loaded from: classes2.dex */
    static final class RunnableC7044a implements Runnable {

        /* renamed from: a */
        private final Runnable f28990a;

        /* renamed from: b */
        private final C7046c f28991b;

        /* renamed from: c */
        private final long f28992c;

        RunnableC7044a(Runnable runnable, C7046c c7046c, long j) {
            this.f28990a = runnable;
            this.f28991b = c7046c;
            this.f28992c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f28991b.f29000d) {
                long m2438a = this.f28991b.m2438a(TimeUnit.MILLISECONDS);
                long j = this.f28992c;
                if (j > m2438a) {
                    try {
                        Thread.sleep(j - m2438a);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        C7061a.m2274p(e);
                        return;
                    }
                }
                if (this.f28991b.f29000d) {
                    return;
                }
                this.f28990a.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.g.k$b */
    /* loaded from: classes2.dex */
    public static final class C7045b implements Comparable<C7045b> {

        /* renamed from: a */
        final Runnable f28993a;

        /* renamed from: b */
        final long f28994b;

        /* renamed from: c */
        final int f28995c;

        /* renamed from: d */
        volatile boolean f28996d;

        C7045b(Runnable runnable, Long l, int i) {
            this.f28993a = runnable;
            this.f28994b = l.longValue();
            this.f28995c = i;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C7045b c7045b) {
            int m2401b = C6968b.m2401b(this.f28994b, c7045b.f28994b);
            return m2401b == 0 ? C6968b.m2402a(this.f28995c, c7045b.f28995c) : m2401b;
        }
    }

    /* renamed from: d.a.r.g.k$c */
    /* loaded from: classes2.dex */
    static final class C7046c extends AbstractC6915k.AbstractC6917b implements AbstractC6928b {

        /* renamed from: a */
        final PriorityBlockingQueue<C7045b> f28997a = new PriorityBlockingQueue<>();

        /* renamed from: b */
        private final AtomicInteger f28998b = new AtomicInteger();

        /* renamed from: c */
        final AtomicInteger f28999c = new AtomicInteger();

        /* renamed from: d */
        volatile boolean f29000d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d.a.r.g.k$c$a */
        /* loaded from: classes2.dex */
        public final class RunnableC7047a implements Runnable {

            /* renamed from: a */
            final C7045b f29001a;

            RunnableC7047a(C7045b c7045b) {
                this.f29001a = c7045b;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f29001a.f28996d = true;
                C7046c.this.f28997a.remove(this.f29001a);
            }
        }

        C7046c() {
        }

        @Override // p392d.p393a.AbstractC6915k.AbstractC6917b
        /* renamed from: b */
        public AbstractC6928b mo2312b(Runnable runnable) {
            return m2310d(runnable, m2438a(TimeUnit.MILLISECONDS));
        }

        @Override // p392d.p393a.AbstractC6915k.AbstractC6917b
        /* renamed from: c */
        public AbstractC6928b mo2311c(Runnable runnable, long j, TimeUnit timeUnit) {
            long m2438a = m2438a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return m2310d(new RunnableC7044a(runnable, this, m2438a), m2438a);
        }

        /* renamed from: d */
        AbstractC6928b m2310d(Runnable runnable, long j) {
            if (this.f29000d) {
                return EnumC6950c.INSTANCE;
            }
            C7045b c7045b = new C7045b(runnable, Long.valueOf(j), this.f28999c.incrementAndGet());
            this.f28997a.add(c7045b);
            if (this.f28998b.getAndIncrement() != 0) {
                return C6929c.m2425b(new RunnableC7047a(c7045b));
            }
            int i = 1;
            while (!this.f29000d) {
                C7045b poll = this.f28997a.poll();
                if (poll == null) {
                    i = this.f28998b.addAndGet(-i);
                    if (i == 0) {
                        return EnumC6950c.INSTANCE;
                    }
                } else if (!poll.f28996d) {
                    poll.f28993a.run();
                }
            }
            this.f28997a.clear();
            return EnumC6950c.INSTANCE;
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            this.f29000d = true;
        }
    }

    C7043k() {
    }

    /* renamed from: d */
    public static C7043k m2314d() {
        return f28989b;
    }

    @Override // p392d.p393a.AbstractC6915k
    /* renamed from: a */
    public AbstractC6915k.AbstractC6917b mo2317a() {
        return new C7046c();
    }

    @Override // p392d.p393a.AbstractC6915k
    /* renamed from: b */
    public AbstractC6928b mo2316b(Runnable runnable) {
        C7061a.m2272r(runnable).run();
        return EnumC6950c.INSTANCE;
    }

    @Override // p392d.p393a.AbstractC6915k
    /* renamed from: c */
    public AbstractC6928b mo2315c(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            C7061a.m2272r(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            C7061a.m2274p(e);
        }
        return EnumC6950c.INSTANCE;
    }
}
