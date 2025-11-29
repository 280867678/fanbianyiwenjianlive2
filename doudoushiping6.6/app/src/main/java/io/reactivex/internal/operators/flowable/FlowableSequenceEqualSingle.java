package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18536j;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.operators.flowable.FlowableSequenceEqual;
import io.reactivex.internal.p472a.AbstractC17818b;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.p468c.AbstractC17770d;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import org.p551b.AbstractC20359b;

/* loaded from: classes3.dex */
public final class FlowableSequenceEqualSingle<T> extends AbstractC17748ai<Boolean> implements AbstractC17818b<Boolean> {

    /* renamed from: a */
    final AbstractC20359b<? extends T> f56986a;

    /* renamed from: b */
    final AbstractC20359b<? extends T> f56987b;

    /* renamed from: c */
    final AbstractC17770d<? super T, ? super T> f56988c;

    /* renamed from: d */
    final int f56989d;

    public FlowableSequenceEqualSingle(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2, AbstractC17770d<? super T, ? super T> dVar, int i) {
        this.f56986a = bVar;
        this.f56987b = bVar2;
        this.f56988c = dVar;
        this.f56989d = i;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    public void mo15609b(AbstractC17751al<? super Boolean> alVar) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(alVar, this.f56989d, this.f56988c);
        alVar.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe(this.f56986a, this.f56987b);
    }

    @Override // io.reactivex.internal.p472a.AbstractC17818b
    /* renamed from: M_ */
    public AbstractC18536j<Boolean> mo16805M_() {
        return C17793a.m17098a(new FlowableSequenceEqual(this.f56986a, this.f56987b, this.f56988c, this.f56989d));
    }

    /* loaded from: classes.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements AbstractC17789b, FlowableSequenceEqual.AbstractC17974a {
        private static final long serialVersionUID = -6178010334400373240L;
        final AbstractC17751al<? super Boolean> actual;
        final AbstractC17770d<? super T, ? super T> comparer;
        final AtomicThrowable error = new AtomicThrowable();
        final FlowableSequenceEqual.EqualSubscriber<T> first;
        final FlowableSequenceEqual.EqualSubscriber<T> second;

        /* renamed from: v1 */
        T f56990v1;

        /* renamed from: v2 */
        T f56991v2;

        EqualCoordinator(AbstractC17751al<? super Boolean> alVar, int i, AbstractC17770d<? super T, ? super T> dVar) {
            this.actual = alVar;
            this.comparer = dVar;
            this.first = new FlowableSequenceEqual.EqualSubscriber<>(this, i);
            this.second = new FlowableSequenceEqual.EqualSubscriber<>(this, i);
        }

        void subscribe(AbstractC20359b<? extends T> bVar, AbstractC20359b<? extends T> bVar2) {
            bVar.subscribe(this.first);
            bVar2.subscribe(this.second);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.first.cancel();
            this.second.cancel();
            if (getAndIncrement() == 0) {
                this.first.clear();
                this.second.clear();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return SubscriptionHelper.isCancelled(this.first.get());
        }

        void cancelAndClear() {
            this.first.cancel();
            this.first.clear();
            this.second.cancel();
            this.second.clear();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.AbstractC17974a
        public void drain() {
            if (getAndIncrement() == 0) {
                int i = 1;
                do {
                    AbstractC17831o<T> oVar = this.first.queue;
                    AbstractC17831o<T> oVar2 = this.second.queue;
                    if (oVar != null && oVar2 != null) {
                        while (!isDisposed()) {
                            if (this.error.get() != null) {
                                cancelAndClear();
                                this.actual.onError(this.error.terminate());
                                return;
                            }
                            boolean z = this.first.done;
                            T t = this.f56990v1;
                            if (t == null) {
                                try {
                                    t = oVar.poll();
                                    this.f56990v1 = t;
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
                            T t2 = this.f56991v2;
                            if (t2 == null) {
                                try {
                                    t2 = oVar2.poll();
                                    this.f56991v2 = t2;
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
                                this.actual.onSuccess(true);
                                return;
                            } else if (z && z3 && z2 != z4) {
                                cancelAndClear();
                                this.actual.onSuccess(false);
                                return;
                            } else if (!z2 && !z4) {
                                try {
                                    if (!this.comparer.mo16929a(t, t2)) {
                                        cancelAndClear();
                                        this.actual.onSuccess(false);
                                        return;
                                    }
                                    this.f56990v1 = null;
                                    this.f56991v2 = null;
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
                    } else if (isDisposed()) {
                        this.first.clear();
                        this.second.clear();
                        return;
                    } else if (this.error.get() != null) {
                        cancelAndClear();
                        this.actual.onError(this.error.terminate());
                        return;
                    }
                    i = addAndGet(-i);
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
}
