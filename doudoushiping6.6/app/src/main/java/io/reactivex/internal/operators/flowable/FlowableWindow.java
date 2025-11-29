package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p470e.C17793a;
import io.reactivex.processors.UnicastProcessor;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableWindow<T> extends AbstractC17985a<T, AbstractC18536j<T>> {

    /* renamed from: c */
    final long f57059c;

    /* renamed from: d */
    final long f57060d;

    /* renamed from: e */
    final int f57061e;

    public FlowableWindow(AbstractC18536j<T> jVar, long j, long j2, int i) {
        super(jVar);
        this.f57059c = j;
        this.f57060d = j2;
        this.f57061e = i;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super AbstractC18536j<T>> cVar) {
        long j = this.f57060d;
        long j2 = this.f57059c;
        if (j == j2) {
            this.f57088b.m16385a((AbstractC18541o) new WindowExactSubscriber(cVar, this.f57059c, this.f57061e));
        } else if (j > j2) {
            this.f57088b.m16385a((AbstractC18541o) new WindowSkipSubscriber(cVar, this.f57059c, this.f57060d, this.f57061e));
        } else {
            this.f57088b.m16385a((AbstractC18541o) new WindowOverlapSubscriber(cVar, this.f57059c, this.f57060d, this.f57061e));
        }
    }

    /* loaded from: classes.dex */
    static final class WindowExactSubscriber<T> extends AtomicInteger implements AbstractC18541o<T>, Runnable, AbstractC20361d {
        private static final long serialVersionUID = -2365647875069161133L;
        final AbstractC20360c<? super AbstractC18536j<T>> actual;
        final int bufferSize;
        long index;
        final AtomicBoolean once = new AtomicBoolean();

        /* renamed from: s */
        AbstractC20361d f57062s;
        final long size;
        UnicastProcessor<T> window;

        WindowExactSubscriber(AbstractC20360c<? super AbstractC18536j<T>> cVar, long j, int i) {
            super(1);
            this.actual = cVar;
            this.size = j;
            this.bufferSize = i;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57062s, dVar)) {
                this.f57062s = dVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            long j = this.index;
            UnicastProcessor<T> unicastProcessor = this.window;
            if (j == 0) {
                getAndIncrement();
                unicastProcessor = UnicastProcessor.m15825a(this.bufferSize, (Runnable) this);
                this.window = unicastProcessor;
                this.actual.onNext(unicastProcessor);
            }
            long j2 = j + 1;
            unicastProcessor.onNext(t);
            if (j2 == this.size) {
                this.index = 0L;
                this.window = null;
                unicastProcessor.onComplete();
                return;
            }
            this.index = j2;
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onError(th);
            }
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onComplete();
            }
            this.actual.onComplete();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                this.f57062s.request(C18521b.m16576b(this.size, j));
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (this.once.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f57062s.cancel();
            }
        }
    }

    /* loaded from: classes.dex */
    static final class WindowSkipSubscriber<T> extends AtomicInteger implements AbstractC18541o<T>, Runnable, AbstractC20361d {
        private static final long serialVersionUID = -8792836352386833856L;
        final AbstractC20360c<? super AbstractC18536j<T>> actual;
        final int bufferSize;
        long index;

        /* renamed from: s */
        AbstractC20361d f57064s;
        final long size;
        final long skip;
        UnicastProcessor<T> window;
        final AtomicBoolean once = new AtomicBoolean();
        final AtomicBoolean firstRequest = new AtomicBoolean();

        WindowSkipSubscriber(AbstractC20360c<? super AbstractC18536j<T>> cVar, long j, long j2, int i) {
            super(1);
            this.actual = cVar;
            this.size = j;
            this.skip = j2;
            this.bufferSize = i;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57064s, dVar)) {
                this.f57064s = dVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            long j = this.index;
            UnicastProcessor<T> unicastProcessor = this.window;
            if (j == 0) {
                getAndIncrement();
                unicastProcessor = UnicastProcessor.m15825a(this.bufferSize, (Runnable) this);
                this.window = unicastProcessor;
                this.actual.onNext(unicastProcessor);
            }
            long j2 = j + 1;
            if (unicastProcessor != null) {
                unicastProcessor.onNext(t);
            }
            if (j2 == this.size) {
                this.window = null;
                unicastProcessor.onComplete();
            }
            if (j2 == this.skip) {
                this.index = 0L;
            } else {
                this.index = j2;
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onError(th);
            }
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            UnicastProcessor<T> unicastProcessor = this.window;
            if (unicastProcessor != null) {
                this.window = null;
                unicastProcessor.onComplete();
            }
            this.actual.onComplete();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (!SubscriptionHelper.validate(j)) {
                return;
            }
            if (this.firstRequest.get() || !this.firstRequest.compareAndSet(false, true)) {
                this.f57064s.request(C18521b.m16576b(this.skip, j));
                return;
            }
            this.f57064s.request(C18521b.m16578a(C18521b.m16576b(this.size, j), C18521b.m16576b(this.skip - this.size, j - 1)));
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (this.once.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f57064s.cancel();
            }
        }
    }

    /* loaded from: classes.dex */
    static final class WindowOverlapSubscriber<T> extends AtomicInteger implements AbstractC18541o<T>, Runnable, AbstractC20361d {
        private static final long serialVersionUID = 2428527070996323976L;
        final AbstractC20360c<? super AbstractC18536j<T>> actual;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        long index;
        long produced;
        final C18470a<UnicastProcessor<T>> queue;

        /* renamed from: s */
        AbstractC20361d f57063s;
        final long size;
        final long skip;
        final ArrayDeque<UnicastProcessor<T>> windows = new ArrayDeque<>();
        final AtomicBoolean once = new AtomicBoolean();
        final AtomicBoolean firstRequest = new AtomicBoolean();
        final AtomicLong requested = new AtomicLong();
        final AtomicInteger wip = new AtomicInteger();

        WindowOverlapSubscriber(AbstractC20360c<? super AbstractC18536j<T>> cVar, long j, long j2, int i) {
            super(1);
            this.actual = cVar;
            this.size = j;
            this.skip = j2;
            this.queue = new C18470a<>(i);
            this.bufferSize = i;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57063s, dVar)) {
                this.f57063s = dVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                long j = this.index;
                if (j == 0 && !this.cancelled) {
                    getAndIncrement();
                    UnicastProcessor<T> a = UnicastProcessor.m15825a(this.bufferSize, (Runnable) this);
                    this.windows.offer(a);
                    this.queue.offer(a);
                    drain();
                }
                long j2 = j + 1;
                Iterator<UnicastProcessor<T>> it2 = this.windows.iterator();
                while (it2.hasNext()) {
                    it2.next().onNext(t);
                }
                long j3 = this.produced + 1;
                if (j3 == this.size) {
                    this.produced = j3 - this.skip;
                    UnicastProcessor<T> poll = this.windows.poll();
                    if (poll != null) {
                        poll.onComplete();
                    }
                } else {
                    this.produced = j3;
                }
                if (j2 == this.skip) {
                    this.index = 0L;
                } else {
                    this.index = j2;
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            Iterator<UnicastProcessor<T>> it2 = this.windows.iterator();
            while (it2.hasNext()) {
                it2.next().onError(th);
            }
            this.windows.clear();
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                Iterator<UnicastProcessor<T>> it2 = this.windows.iterator();
                while (it2.hasNext()) {
                    it2.next().onComplete();
                }
                this.windows.clear();
                this.done = true;
                drain();
            }
        }

        void drain() {
            if (this.wip.getAndIncrement() == 0) {
                AbstractC20360c<? super AbstractC18536j<T>> cVar = this.actual;
                C18470a<UnicastProcessor<T>> aVar = this.queue;
                int i = 1;
                do {
                    long j = this.requested.get();
                    long j2 = 0;
                    while (j2 != j) {
                        boolean z = this.done;
                        UnicastProcessor<T> poll = aVar.poll();
                        boolean z2 = poll == null;
                        if (!checkTerminated(z, z2, cVar, aVar)) {
                            if (z2) {
                                break;
                            }
                            cVar.onNext(poll);
                            j2++;
                        } else {
                            return;
                        }
                    }
                    if (j2 != j || !checkTerminated(this.done, aVar.isEmpty(), cVar, aVar)) {
                        if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                            this.requested.addAndGet(-j2);
                        }
                        i = this.wip.addAndGet(-i);
                    } else {
                        return;
                    }
                } while (i != 0);
            }
        }

        boolean checkTerminated(boolean z, boolean z2, AbstractC20360c<?> cVar, C18470a<?> aVar) {
            if (this.cancelled) {
                aVar.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                Throwable th = this.error;
                if (th != null) {
                    aVar.clear();
                    cVar.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    cVar.onComplete();
                    return true;
                }
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                if (this.firstRequest.get() || !this.firstRequest.compareAndSet(false, true)) {
                    this.f57063s.request(C18521b.m16576b(this.skip, j));
                } else {
                    this.f57063s.request(C18521b.m16578a(this.size, C18521b.m16576b(this.skip, j - 1)));
                }
                drain();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.cancelled = true;
            if (this.once.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f57063s.cancel();
            }
        }
    }
}
