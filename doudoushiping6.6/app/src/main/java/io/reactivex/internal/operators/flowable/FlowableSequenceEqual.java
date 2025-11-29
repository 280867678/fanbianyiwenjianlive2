package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.p468c.AbstractC17770d;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class FlowableSequenceEqual<T> extends AbstractC18536j<Boolean> {

    /* renamed from: b */
    final AbstractC20359b<? extends T> f56980b;

    /* renamed from: c */
    final AbstractC20359b<? extends T> f56981c;

    /* renamed from: d */
    final AbstractC17770d<? super T, ? super T> f56982d;

    /* renamed from: e */
    final int f56983e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableSequenceEqual$a */
    /* loaded from: classes.dex */
    public interface AbstractC17974a {
        void drain();

        void innerError(Throwable th);
    }

    public FlowableSequenceEqual(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2, AbstractC17770d<? super T, ? super T> dVar, int i) {
        this.f56980b = bVar;
        this.f56981c = bVar2;
        this.f56982d = dVar;
        this.f56983e = i;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super Boolean> cVar) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(cVar, this.f56983e, this.f56982d);
        cVar.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe(this.f56980b, this.f56981c);
    }

    /* loaded from: classes.dex */
    static final class EqualCoordinator<T> extends DeferredScalarSubscription<Boolean> implements AbstractC17974a {
        private static final long serialVersionUID = -6178010334400373240L;
        final AbstractC17770d<? super T, ? super T> comparer;
        final EqualSubscriber<T> first;
        final EqualSubscriber<T> second;

        /* renamed from: v1 */
        T f56984v1;

        /* renamed from: v2 */
        T f56985v2;
        final AtomicInteger wip = new AtomicInteger();
        final AtomicThrowable error = new AtomicThrowable();

        EqualCoordinator(AbstractC20360c<? super Boolean> cVar, int i, AbstractC17770d<? super T, ? super T> dVar) {
            super(cVar);
            this.comparer = dVar;
            this.first = new EqualSubscriber<>(this, i);
            this.second = new EqualSubscriber<>(this, i);
        }

        void subscribe(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2) {
            bVar.subscribe(this.first);
            bVar2.subscribe(this.second);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
        public void cancel() {
            super.cancel();
            this.first.cancel();
            this.second.cancel();
            if (this.wip.getAndIncrement() == 0) {
                this.first.clear();
                this.second.clear();
            }
        }

        void cancelAndClear() {
            this.first.cancel();
            this.first.clear();
            this.second.cancel();
            this.second.clear();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.AbstractC17974a
        public void drain() {
            if (this.wip.getAndIncrement() == 0) {
                int i = 1;
                do {
                    AbstractC17831o<T> oVar = this.first.queue;
                    AbstractC17831o<T> oVar2 = this.second.queue;
                    if (oVar != null && oVar2 != null) {
                        while (!isCancelled()) {
                            if (this.error.get() != null) {
                                cancelAndClear();
                                this.actual.onError(this.error.terminate());
                                return;
                            }
                            boolean z = this.first.done;
                            T t = this.f56984v1;
                            if (t == null) {
                                try {
                                    t = oVar.poll();
                                    this.f56984v1 = t;
                                } catch (Throwable th) {
                                    C17797a.m17024b(th);
                                    cancelAndClear();
                                    this.error.addThrowable(th);
                                    this.actual.onError(this.error.terminate());
                                    return;
                                }
                            }
                            boolean z2 = t == null;
                            boolean z3 = this.second.done;
                            T t2 = this.f56985v2;
                            if (t2 == null) {
                                try {
                                    t2 = oVar2.poll();
                                    this.f56985v2 = t2;
                                } catch (Throwable th2) {
                                    C17797a.m17024b(th2);
                                    cancelAndClear();
                                    this.error.addThrowable(th2);
                                    this.actual.onError(this.error.terminate());
                                    return;
                                }
                            }
                            boolean z4 = t2 == null;
                            if (z && z3 && z2 && z4) {
                                complete(true);
                                return;
                            } else if (z && z3 && z2 != z4) {
                                cancelAndClear();
                                complete(false);
                                return;
                            } else if (!z2 && !z4) {
                                try {
                                    if (!this.comparer.mo16929a(t, t2)) {
                                        cancelAndClear();
                                        complete(false);
                                        return;
                                    }
                                    this.f56984v1 = null;
                                    this.f56985v2 = null;
                                    this.first.request();
                                    this.second.request();
                                } catch (Throwable th3) {
                                    C17797a.m17024b(th3);
                                    cancelAndClear();
                                    this.error.addThrowable(th3);
                                    this.actual.onError(this.error.terminate());
                                    return;
                                }
                            }
                        }
                        this.first.clear();
                        this.second.clear();
                        return;
                    } else if (isCancelled()) {
                        this.first.clear();
                        this.second.clear();
                        return;
                    } else if (this.error.get() != null) {
                        cancelAndClear();
                        this.actual.onError(this.error.terminate());
                        return;
                    }
                    i = this.wip.addAndGet(-i);
                } while (i != 0);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.AbstractC17974a
        public void innerError(Throwable th) {
            if (this.error.addThrowable(th)) {
                drain();
            } else {
                C17793a.m17090a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class EqualSubscriber<T> extends AtomicReference<AbstractC20361d> implements AbstractC18541o<T> {
        private static final long serialVersionUID = 4804128302091633067L;
        volatile boolean done;
        final int limit;
        final AbstractC17974a parent;
        final int prefetch;
        long produced;
        volatile AbstractC17831o<T> queue;
        int sourceMode;

        /* JADX INFO: Access modifiers changed from: package-private */
        public EqualSubscriber(AbstractC17974a aVar, int i) {
            this.parent = aVar;
            this.limit = i - (i >> 2);
            this.prefetch = i;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.setOnce(this, dVar)) {
                if (dVar instanceof AbstractC17828l) {
                    AbstractC17828l lVar = (AbstractC17828l) dVar;
                    int requestFusion = lVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        this.done = true;
                        this.parent.drain();
                        return;
                    } else if (requestFusion == 2) {
                        this.sourceMode = requestFusion;
                        this.queue = lVar;
                        dVar.request(this.prefetch);
                        return;
                    }
                }
                this.queue = new SpscArrayQueue(this.prefetch);
                dVar.request(this.prefetch);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (this.sourceMode != 0 || this.queue.offer(t)) {
                this.parent.drain();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        public void request() {
            if (this.sourceMode != 1) {
                long j = this.produced + 1;
                if (j >= this.limit) {
                    this.produced = 0L;
                    get().request(j);
                    return;
                }
                this.produced = j;
            }
        }

        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void clear() {
            AbstractC17831o<T> oVar = this.queue;
            if (oVar != null) {
                oVar.clear();
            }
        }
    }
}
