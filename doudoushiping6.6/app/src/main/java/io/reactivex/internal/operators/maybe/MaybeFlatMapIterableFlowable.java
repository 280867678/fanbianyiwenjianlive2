package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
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
public final class MaybeFlatMapIterableFlowable<T, R> extends AbstractC18536j<R> {

    /* renamed from: b */
    final AbstractC18587w<T> f57510b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends Iterable<? extends R>> f57511c;

    public MaybeFlatMapIterableFlowable(AbstractC18587w<T> wVar, AbstractC17774h<? super T, ? extends Iterable<? extends R>> hVar) {
        this.f57510b = wVar;
        this.f57511c = hVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        this.f57510b.mo15538a(new FlatMapIterableObserver(cVar, this.f57511c));
    }

    /* loaded from: classes.dex */
    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements AbstractC18584t<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        final AbstractC20360c<? super R> actual;
        volatile boolean cancelled;

        /* renamed from: d */
        AbstractC17789b f57512d;

        /* renamed from: it */
        volatile Iterator<? extends R> f57513it;
        final AbstractC17774h<? super T, ? extends Iterable<? extends R>> mapper;
        boolean outputFused;
        final AtomicLong requested = new AtomicLong();

        FlatMapIterableObserver(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends Iterable<? extends R>> hVar) {
            this.actual = cVar;
            this.mapper = hVar;
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57512d, bVar)) {
                this.f57512d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onSuccess(T t) {
            try {
                Iterator<? extends R> it2 = this.mapper.apply(t).iterator();
                if (!it2.hasNext()) {
                    this.actual.onComplete();
                    return;
                }
                this.f57513it = it2;
                drain();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.actual.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC18584t
        public void onError(Throwable th) {
            this.f57512d = DisposableHelper.DISPOSED;
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC18584t
        public void onComplete() {
            this.actual.onComplete();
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
            this.f57512d.dispose();
            this.f57512d = DisposableHelper.DISPOSED;
        }

        void fastPath(AbstractC20360c<? super R> cVar, Iterator<? extends R> it2) {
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

        void drain() {
            if (getAndIncrement() == 0) {
                AbstractC20360c<? super R> cVar = this.actual;
                Iterator<? extends R> it2 = this.f57513it;
                if (!this.outputFused || it2 == null) {
                    int i = 1;
                    while (true) {
                        if (it2 != null) {
                            long j = this.requested.get();
                            if (j == Long.MAX_VALUE) {
                                fastPath(cVar, it2);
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
                                it2 = this.f57513it;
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
            this.f57513it = null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.f57513it == null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public R poll() throws Exception {
            Iterator<? extends R> it2 = this.f57513it;
            if (it2 == null) {
                return null;
            }
            R r = (R) C17871a.m16931a(it2.next(), "The iterator returned a null value");
            if (!it2.hasNext()) {
                this.f57513it = null;
            }
            return r;
        }
    }
}
