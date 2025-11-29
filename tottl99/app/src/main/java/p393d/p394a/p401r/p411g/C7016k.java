package p393d.p394a.p401r.p411g;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p393d.p394a.AbstractC6888k;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p398o.C6902c;
import p393d.p394a.p401r.p402a.EnumC6923c;
import p393d.p394a.p401r.p403b.C6941b;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.r.g.k */
/* loaded from: classes2.dex */
public final class C7016k extends AbstractC6888k {

    /* renamed from: b */
    private static final C7016k f26140b = new C7016k();

    /* renamed from: d.a.r.g.k$a */
    /* loaded from: classes2.dex */
    static final class RunnableC7017a implements Runnable {

        /* renamed from: a */
        private final Runnable f26141a;

        /* renamed from: b */
        private final C7019c f26142b;

        /* renamed from: c */
        private final long f26143c;

        RunnableC7017a(Runnable runnable, C7019c c7019c, long j) {
            this.f26141a = runnable;
            this.f26142b = c7019c;
            this.f26143c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f26142b.f26151d) {
                long mo24619a = this.f26142b.mo24619a(TimeUnit.MILLISECONDS);
                long j = this.f26143c;
                if (j > mo24619a) {
                    try {
                        Thread.sleep(j - mo24619a);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        C7034a.m30179p(e);
                        return;
                    }
                }
                if (this.f26142b.f26151d) {
                    return;
                }
                this.f26141a.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.g.k$b */
    /* loaded from: classes2.dex */
    public static final class C7018b implements Comparable<C7018b> {

        /* renamed from: a */
        final Runnable f26144a;

        /* renamed from: b */
        final long f26145b;

        /* renamed from: c */
        final int f26146c;

        /* renamed from: d */
        volatile boolean f26147d;

        C7018b(Runnable runnable, Long l, int i) {
            this.f26144a = runnable;
            this.f26145b = l.longValue();
            this.f26146c = i;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C7018b c7018b) {
            int m29980b = C6941b.m29980b(this.f26145b, c7018b.f26145b);
            return m29980b == 0 ? C6941b.m29979a(this.f26146c, c7018b.f26146c) : m29980b;
        }
    }

    /* renamed from: d.a.r.g.k$c */
    /* loaded from: classes2.dex */
    static final class C7019c extends AbstractC6888k.AbstractC6890b implements AbstractC6901b {

        /* renamed from: a */
        final PriorityBlockingQueue<C7018b> f26148a = new PriorityBlockingQueue<>();

        /* renamed from: b */
        private final AtomicInteger f26149b = new AtomicInteger();

        /* renamed from: c */
        final AtomicInteger f26150c = new AtomicInteger();

        /* renamed from: d */
        volatile boolean f26151d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d.a.r.g.k$c$a */
        /* loaded from: classes2.dex */
        public final class RunnableC7020a implements Runnable {

            /* renamed from: a */
            final C7018b f26152a;

            RunnableC7020a(C7018b c7018b) {
                this.f26152a = c7018b;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f26152a.f26147d = true;
                C7019c.this.f26148a.remove(this.f26152a);
            }
        }

        C7019c() {
        }

        @Override // p393d.p394a.AbstractC6888k.AbstractC6890b
        /* renamed from: b */
        public AbstractC6901b mo24620b(Runnable runnable) {
            return mo24735d(runnable, mo24619a(TimeUnit.MILLISECONDS));
        }

        @Override // p393d.p394a.AbstractC6888k.AbstractC6890b
        /* renamed from: c */
        public AbstractC6901b mo24621c(Runnable runnable, long j, TimeUnit timeUnit) {
            long mo24619a = mo24619a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return mo24735d(new RunnableC7017a(runnable, this, mo24619a), mo24619a);
        }

        /* renamed from: d */
        AbstractC6901b mo24735d(Runnable runnable, long j) {
            if (this.f26151d) {
                return EnumC6923c.INSTANCE;
            }
            C7018b c7018b = new C7018b(runnable, Long.valueOf(j), this.f26150c.incrementAndGet());
            this.f26148a.add(c7018b);
            if (this.f26149b.getAndIncrement() != 0) {
                return C6902c.m29941b(new RunnableC7020a(c7018b));
            }
            int i = 1;
            while (!this.f26151d) {
                C7018b poll = this.f26148a.poll();
                if (poll == null) {
                    i = this.f26149b.addAndGet(-i);
                    if (i == 0) {
                        return EnumC6923c.INSTANCE;
                    }
                } else if (!poll.f26147d) {
                    poll.f26144a.run();
                }
            }
            this.f26148a.clear();
            return EnumC6923c.INSTANCE;
        }

        @Override // p393d.p394a.p398o.AbstractC6901b
        public void dispose() {
            this.f26151d = true;
        }
    }

    C7016k() {
    }

    /* renamed from: d */
    public static C7016k m30135d() {
        return f26140b;
    }

    @Override // p393d.p394a.AbstractC6888k
    /* renamed from: a */
    public AbstractC6888k.AbstractC6890b mo24614a() {
        return new C7019c();
    }

    @Override // p393d.p394a.AbstractC6888k
    /* renamed from: b */
    public AbstractC6901b mo24615b(Runnable runnable) {
        C7034a.m30181r(runnable).run();
        return EnumC6923c.INSTANCE;
    }

    @Override // p393d.p394a.AbstractC6888k
    /* renamed from: c */
    public AbstractC6901b mo24616c(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            C7034a.m30181r(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            C7034a.m30179p(e);
        }
        return EnumC6923c.INSTANCE;
    }
}
