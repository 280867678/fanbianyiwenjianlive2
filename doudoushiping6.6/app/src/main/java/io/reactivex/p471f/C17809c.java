package io.reactivex.p471f;

import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17790c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.f.c */
/* loaded from: classes.dex */
public final class C17809c extends AbstractC17743ah {

    /* renamed from: b */
    final Queue<C17812b> f56441b = new PriorityBlockingQueue(11);

    /* renamed from: c */
    long f56442c;

    /* renamed from: d */
    volatile long f56443d;

    public C17809c() {
    }

    public C17809c(long j, TimeUnit timeUnit) {
        this.f56443d = timeUnit.toNanos(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.f.c$b */
    /* loaded from: classes.dex */
    public static final class C17812b implements Comparable<C17812b> {

        /* renamed from: a */
        final long f56448a;

        /* renamed from: b */
        final Runnable f56449b;

        /* renamed from: c */
        final C17810a f56450c;

        /* renamed from: d */
        final long f56451d;

        C17812b(C17810a aVar, long j, Runnable runnable, long j2) {
            this.f56448a = j;
            this.f56449b = runnable;
            this.f56450c = aVar;
            this.f56451d = j2;
        }

        public String toString() {
            return String.format("TimedRunnable(time = %d, run = %s)", Long.valueOf(this.f56448a), this.f56449b.toString());
        }

        /* renamed from: a */
        public int compareTo(C17812b bVar) {
            long j = this.f56448a;
            long j2 = bVar.f56448a;
            if (j == j2) {
                return C17871a.m16935a(this.f56451d, bVar.f56451d);
            }
            return C17871a.m16935a(j, j2);
        }
    }

    @Override // io.reactivex.AbstractC17743ah
    /* renamed from: a */
    public long mo17008a(@AbstractC17758e TimeUnit timeUnit) {
        return timeUnit.convert(this.f56443d, TimeUnit.NANOSECONDS);
    }

    /* renamed from: a */
    public void m17009a(long j, TimeUnit timeUnit) {
        m17007b(this.f56443d + timeUnit.toNanos(j), TimeUnit.NANOSECONDS);
    }

    /* renamed from: b */
    public void m17007b(long j, TimeUnit timeUnit) {
        m17010a(timeUnit.toNanos(j));
    }

    /* renamed from: e */
    public void m17006e() {
        m17010a(this.f56443d);
    }

    /* renamed from: a */
    private void m17010a(long j) {
        while (true) {
            C17812b peek = this.f56441b.peek();
            if (peek == null || peek.f56448a > j) {
                break;
            }
            this.f56443d = peek.f56448a == 0 ? this.f56443d : peek.f56448a;
            this.f56441b.remove(peek);
            if (!peek.f56450c.f56444a) {
                peek.f56449b.run();
            }
        }
        this.f56443d = j;
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: b */
    public AbstractC17743ah.AbstractC17746c mo16608b() {
        return new C17810a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.f.c$a */
    /* loaded from: classes.dex */
    public final class C17810a extends AbstractC17743ah.AbstractC17746c {

        /* renamed from: a */
        volatile boolean f56444a;

        C17810a() {
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f56444a = true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f56444a;
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16603a(@AbstractC17758e Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit) {
            if (this.f56444a) {
                return EmptyDisposable.INSTANCE;
            }
            long nanos = C17809c.this.f56443d + timeUnit.toNanos(j);
            C17809c cVar = C17809c.this;
            long j2 = cVar.f56442c;
            cVar.f56442c = 1 + j2;
            C17812b bVar = new C17812b(this, nanos, runnable, j2);
            C17809c.this.f56441b.add(bVar);
            return C17790c.m17126a(new RunnableC17811a(bVar));
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16605a(@AbstractC17758e Runnable runnable) {
            if (this.f56444a) {
                return EmptyDisposable.INSTANCE;
            }
            C17809c cVar = C17809c.this;
            long j = cVar.f56442c;
            cVar.f56442c = 1 + j;
            C17812b bVar = new C17812b(this, 0L, runnable, j);
            C17809c.this.f56441b.add(bVar);
            return C17790c.m17126a(new RunnableC17811a(bVar));
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        /* renamed from: a */
        public long mo17005a(@AbstractC17758e TimeUnit timeUnit) {
            return C17809c.this.mo17008a(timeUnit);
        }

        /* renamed from: io.reactivex.f.c$a$a */
        /* loaded from: classes.dex */
        final class RunnableC17811a implements Runnable {

            /* renamed from: a */
            final C17812b f56446a;

            RunnableC17811a(C17812b bVar) {
                this.f56446a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C17809c.this.f56441b.remove(this.f56446a);
            }
        }
    }
}
