package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.flowable.C18011aq;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableCombineLatest<T, R> extends AbstractC18536j<R> {
    @AbstractC17759f

    /* renamed from: b */
    final AbstractC20359b<? extends T>[] f56741b;
    @AbstractC17759f

    /* renamed from: c */
    final Iterable<? extends AbstractC20359b<? extends T>> f56742c;

    /* renamed from: d */
    final AbstractC17774h<? super Object[], ? extends R> f56743d;

    /* renamed from: e */
    final int f56744e;

    /* renamed from: f */
    final boolean f56745f;

    public FlowableCombineLatest(@AbstractC17758e AbstractC20359b<? extends T>[] bVarArr, @AbstractC17758e AbstractC17774h<? super Object[], ? extends R> hVar, int i, boolean z) {
        this.f56741b = bVarArr;
        this.f56742c = null;
        this.f56743d = hVar;
        this.f56744e = i;
        this.f56745f = z;
    }

    public FlowableCombineLatest(@AbstractC17758e Iterable<? extends AbstractC20359b<? extends T>> iterable, @AbstractC17758e AbstractC17774h<? super Object[], ? extends R> hVar, int i, boolean z) {
        this.f56741b = null;
        this.f56742c = iterable;
        this.f56743d = hVar;
        this.f56744e = i;
        this.f56745f = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super R> cVar) {
        int i;
        AbstractC20359b<? extends T>[] bVarArr = this.f56741b;
        if (bVarArr == null) {
            bVarArr = new AbstractC20359b[8];
            try {
                Iterator it2 = (Iterator) C17871a.m16931a(this.f56742c.iterator(), "The iterator returned is null");
                i = 0;
                while (it2.hasNext()) {
                    try {
                        try {
                            AbstractC20359b<? extends T> bVar = (AbstractC20359b) C17871a.m16931a(it2.next(), "The publisher returned by the iterator is null");
                            if (i == bVarArr.length) {
                                AbstractC20359b<? extends T>[] bVarArr2 = new AbstractC20359b[(i >> 2) + i];
                                System.arraycopy(bVarArr, 0, bVarArr2, 0, i);
                                bVarArr = bVarArr2;
                            }
                            i++;
                            bVarArr[i] = bVar;
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            EmptySubscription.error(th, cVar);
                            return;
                        }
                    } catch (Throwable th2) {
                        C17797a.m17024b(th2);
                        EmptySubscription.error(th2, cVar);
                        return;
                    }
                }
            } catch (Throwable th3) {
                C17797a.m17024b(th3);
                EmptySubscription.error(th3, cVar);
                return;
            }
        } else {
            i = bVarArr.length;
        }
        if (i == 0) {
            EmptySubscription.complete(cVar);
        } else if (i == 1) {
            bVarArr[0].subscribe(new C18011aq.C18013b(cVar, new C17937a()));
        } else {
            CombineLatestCoordinator combineLatestCoordinator = new CombineLatestCoordinator(cVar, this.f56743d, i, this.f56744e, this.f56745f);
            cVar.onSubscribe(combineLatestCoordinator);
            combineLatestCoordinator.subscribe(bVarArr, i);
        }
    }

    /* loaded from: classes.dex */
    static final class CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {
        private static final long serialVersionUID = -5082275438355852221L;
        final AbstractC20360c<? super R> actual;
        volatile boolean cancelled;
        final AbstractC17774h<? super Object[], ? extends R> combiner;
        int completedSources;
        final boolean delayErrors;
        volatile boolean done;
        final AtomicReference<Throwable> error;
        final Object[] latest;
        int nonEmptySources;
        boolean outputFused;
        final C18470a<Object> queue;
        final AtomicLong requested;
        final CombineLatestInnerSubscriber<T>[] subscribers;

        CombineLatestCoordinator(AbstractC20360c<? super R> cVar, AbstractC17774h<? super Object[], ? extends R> hVar, int i, int i2, boolean z) {
            this.actual = cVar;
            this.combiner = hVar;
            CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = new CombineLatestInnerSubscriber[i];
            for (int i3 = 0; i3 < i; i3++) {
                combineLatestInnerSubscriberArr[i3] = new CombineLatestInnerSubscriber<>(this, i3, i2);
            }
            this.subscribers = combineLatestInnerSubscriberArr;
            this.latest = new Object[i];
            this.queue = new C18470a<>(i2);
            this.requested = new AtomicLong();
            this.error = new AtomicReference<>();
            this.delayErrors = z;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                drain();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.cancelled = true;
            cancelAll();
        }

        void subscribe(AbstractC20359b<? extends T>[] bVarArr, int i) {
            CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = this.subscribers;
            for (int i2 = 0; i2 < i && !this.done && !this.cancelled; i2++) {
                bVarArr[i2].subscribe(combineLatestInnerSubscriberArr[i2]);
            }
        }

        void innerValue(int i, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.latest;
                int i2 = this.nonEmptySources;
                if (objArr[i] == null) {
                    i2++;
                    this.nonEmptySources = i2;
                }
                objArr[i] = t;
                if (objArr.length == i2) {
                    this.queue.offer(this.subscribers[i], objArr.clone());
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                this.subscribers[i].requestOne();
            } else {
                drain();
            }
        }

        void innerComplete(int i) {
            synchronized (this) {
                Object[] objArr = this.latest;
                if (objArr[i] != null) {
                    int i2 = this.completedSources + 1;
                    if (i2 == objArr.length) {
                        this.done = true;
                    } else {
                        this.completedSources = i2;
                        return;
                    }
                } else {
                    this.done = true;
                }
                drain();
            }
        }

        void innerError(int i, Throwable th) {
            if (!ExceptionHelper.m16587a(this.error, th)) {
                C17793a.m17090a(th);
            } else if (!this.delayErrors) {
                cancelAll();
                this.done = true;
                drain();
            } else {
                innerComplete(i);
            }
        }

        void drainOutput() {
            AbstractC20360c<? super R> cVar = this.actual;
            C18470a<Object> aVar = this.queue;
            int i = 1;
            while (!this.cancelled) {
                Throwable th = this.error.get();
                if (th != null) {
                    aVar.clear();
                    cVar.onError(th);
                    return;
                }
                boolean z = this.done;
                boolean isEmpty = aVar.isEmpty();
                if (!isEmpty) {
                    cVar.onNext(null);
                }
                if (!z || !isEmpty) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    cVar.onComplete();
                    return;
                }
            }
            aVar.clear();
        }

        void drainAsync() {
            AbstractC20360c<? super R> cVar = this.actual;
            C18470a<?> aVar = this.queue;
            int i = 1;
            do {
                long j = this.requested.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.done;
                    Object poll = aVar.poll();
                    boolean z2 = poll == null;
                    if (!checkTerminated(z, z2, cVar, aVar)) {
                        if (z2) {
                            break;
                        }
                        try {
                            cVar.onNext((Object) C17871a.m16931a(this.combiner.apply((Object[]) aVar.poll()), "The combiner returned a null value"));
                            ((CombineLatestInnerSubscriber) poll).requestOne();
                            j2++;
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            cancelAll();
                            ExceptionHelper.m16587a(this.error, th);
                            cVar.onError(ExceptionHelper.m16588a(this.error));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (j2 != j || !checkTerminated(this.done, aVar.isEmpty(), cVar, aVar)) {
                    if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                        this.requested.addAndGet(-j2);
                    }
                    i = addAndGet(-i);
                } else {
                    return;
                }
            } while (i != 0);
        }

        void drain() {
            if (getAndIncrement() == 0) {
                if (this.outputFused) {
                    drainOutput();
                } else {
                    drainAsync();
                }
            }
        }

        boolean checkTerminated(boolean z, boolean z2, AbstractC20360c<?> cVar, C18470a<?> aVar) {
            if (this.cancelled) {
                cancelAll();
                aVar.clear();
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!this.delayErrors) {
                    Throwable a = ExceptionHelper.m16588a(this.error);
                    if (a != null && a != ExceptionHelper.f58984a) {
                        cancelAll();
                        aVar.clear();
                        cVar.onError(a);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        cancelAll();
                        cVar.onComplete();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    cancelAll();
                    Throwable a2 = ExceptionHelper.m16588a(this.error);
                    if (a2 == null || a2 == ExceptionHelper.f58984a) {
                        cVar.onComplete();
                    } else {
                        cVar.onError(a2);
                    }
                    return true;
                }
            }
        }

        void cancelAll() {
            for (CombineLatestInnerSubscriber<T> combineLatestInnerSubscriber : this.subscribers) {
                combineLatestInnerSubscriber.cancel();
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            boolean z = false;
            if ((i & 4) != 0) {
                return 0;
            }
            int i2 = i & 2;
            if (i2 != 0) {
                z = true;
            }
            this.outputFused = z;
            return i2;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public R poll() throws Exception {
            Object poll = this.queue.poll();
            if (poll == null) {
                return null;
            }
            R r = (R) C17871a.m16931a(this.combiner.apply((Object[]) this.queue.poll()), "The combiner returned a null value");
            ((CombineLatestInnerSubscriber) poll).requestOne();
            return r;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class CombineLatestInnerSubscriber<T> extends AtomicReference<AbstractC20361d> implements AbstractC18541o<T> {
        private static final long serialVersionUID = -8730235182291002949L;
        final int index;
        final int limit;
        final CombineLatestCoordinator<T, ?> parent;
        final int prefetch;
        int produced;

        CombineLatestInnerSubscriber(CombineLatestCoordinator<T, ?> combineLatestCoordinator, int i, int i2) {
            this.parent = combineLatestCoordinator;
            this.index = i;
            this.prefetch = i2;
            this.limit = i2 - (i2 >> 2);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.setOnce(this, dVar, this.prefetch);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.parent.innerValue(this.index, t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.parent.innerError(this.index, th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        public void requestOne() {
            int i = this.produced + 1;
            if (i == this.limit) {
                this.produced = 0;
                get().request(i);
                return;
            }
            this.produced = i;
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableCombineLatest$a */
    /* loaded from: classes.dex */
    final class C17937a implements AbstractC17774h<T, R> {
        C17937a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.p468c.AbstractC17774h
        public R apply(T t) throws Exception {
            return FlowableCombineLatest.this.f56743d.apply(new Object[]{t});
        }
    }
}
