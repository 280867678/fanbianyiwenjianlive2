package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18536j;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p468c.AbstractC17774h;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;

/* loaded from: classes.dex */
public final class SingleFlatMapIterableFlowable<T, R> extends AbstractC18536j<R> {

    /* renamed from: b */
    final AbstractC17761ao<T> f58650b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends Iterable<? extends R>> f58651c;

    public SingleFlatMapIterableFlowable(AbstractC17761ao<T> aoVar, AbstractC17774h<? super T, ? extends Iterable<? extends R>> hVar) {
        this.f58650b = aoVar;
        this.f58651c = hVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        this.f58650b.mo17163a(new FlatMapIterableObserver(cVar, this.f58651c));
    }

    /* loaded from: classes.dex */
    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements AbstractC17751al<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        final AbstractC20360c<? super R> actual;
        volatile boolean cancelled;

        /* renamed from: d */
        AbstractC17789b f58652d;

        /* renamed from: it */
        volatile Iterator<? extends R> f58653it;
        final AbstractC17774h<? super T, ? extends Iterable<? extends R>> mapper;
        boolean outputFused;
        final AtomicLong requested = new AtomicLong();

        FlatMapIterableObserver(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends Iterable<? extends R>> hVar) {
            this.actual = cVar;
            this.mapper = hVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58652d, bVar)) {
                this.f58652d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            try {
                Iterator<? extends R> it2 = this.mapper.apply(t).iterator();
                if (!it2.hasNext()) {
                    this.actual.onComplete();
                    return;
                }
                this.f58653it = it2;
                drain();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.actual.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f58652d = DisposableHelper.DISPOSED;
            this.actual.onError(th);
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
            this.f58652d.dispose();
            this.f58652d = DisposableHelper.DISPOSED;
        }

        void drain() {
            if (getAndIncrement() == 0) {
                AbstractC20360c<? super R> cVar = this.actual;
                Iterator<? extends R> it2 = this.f58653it;
                if (!this.outputFused || it2 == null) {
                    int i = 1;
                    while (true) {
                        if (it2 != null) {
                            long j = this.requested.get();
                            if (j == Long.MAX_VALUE) {
                                slowPath(cVar, it2);
                                return;
                            }
                            long j2 = 0;
                            while (j2 != j) {
                                if (!this.cancelled) {
                                    try {
                                        cVar.onNext((Object) C17871a.m16931a(it2.next(), "The iterator returned a null value"));
                                        if (!this.cancelled) {
                                            j2++;
                                            try {
                                                if (!it2.hasNext()) {
                                                    cVar.onComplete();
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                C17797a.m17024b(th);
                                                cVar.onError(th);
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } catch (Throwable th2) {
                                        C17797a.m17024b(th2);
                                        cVar.onError(th2);
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                            if (j2 != 0) {
                                C18521b.m16574c(this.requested, j2);
                            }
                        }
                        i = addAndGet(-i);
                        if (i != 0) {
                            if (it2 == null) {
                                it2 = this.f58653it;
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    cVar.onNext(null);
                    cVar.onComplete();
                }
            }
        }

        void slowPath(AbstractC20360c<? super R> cVar, Iterator<? extends R> it2) {
            while (!this.cancelled) {
                try {
                    cVar.onNext((R) it2.next());
                    if (!this.cancelled) {
                        try {
                            if (!it2.hasNext()) {
                                cVar.onComplete();
                                return;
                            }
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            cVar.onError(th);
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    cVar.onError(th2);
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.outputFused = true;
            return 2;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.f58653it = null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.f58653it == null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public R poll() throws Exception {
            Iterator<? extends R> it2 = this.f58653it;
            if (it2 == null) {
                return null;
            }
            R r = (R) C17871a.m16931a(it2.next(), "The iterator returned a null value");
            if (!it2.hasNext()) {
                this.f58653it = null;
            }
            return r;
        }
    }
}
