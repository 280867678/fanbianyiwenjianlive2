package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.p468c.AbstractC17774h;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class SingleFlatMapIterableObservable<T, R> extends AbstractC18590z<R> {

    /* renamed from: a */
    final AbstractC17761ao<T> f58654a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends Iterable<? extends R>> f58655b;

    public SingleFlatMapIterableObservable(AbstractC17761ao<T> aoVar, AbstractC17774h<? super T, ? extends Iterable<? extends R>> hVar) {
        this.f58654a = aoVar;
        this.f58655b = hVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        this.f58654a.mo17163a(new FlatMapIterableObserver(agVar, this.f58655b));
    }

    /* loaded from: classes.dex */
    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueDisposable<R> implements AbstractC17751al<T> {
        private static final long serialVersionUID = -8938804753851907758L;
        final AbstractC17742ag<? super R> actual;
        volatile boolean cancelled;

        /* renamed from: d */
        AbstractC17789b f58656d;

        /* renamed from: it */
        volatile Iterator<? extends R> f58657it;
        final AbstractC17774h<? super T, ? extends Iterable<? extends R>> mapper;
        boolean outputFused;

        FlatMapIterableObserver(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super T, ? extends Iterable<? extends R>> hVar) {
            this.actual = agVar;
            this.mapper = hVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58656d, bVar)) {
                this.f58656d = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            AbstractC17742ag<? super R> agVar = this.actual;
            try {
                Iterator<? extends R> it2 = this.mapper.apply(t).iterator();
                if (!it2.hasNext()) {
                    agVar.onComplete();
                } else if (this.outputFused) {
                    this.f58657it = it2;
                    agVar.onNext(null);
                    agVar.onComplete();
                } else {
                    while (!this.cancelled) {
                        try {
                            agVar.onNext((R) it2.next());
                            if (!this.cancelled) {
                                try {
                                    if (!it2.hasNext()) {
                                        agVar.onComplete();
                                        return;
                                    }
                                } catch (Throwable th) {
                                    C17797a.m17024b(th);
                                    agVar.onError(th);
                                    return;
                                }
                            } else {
                                return;
                            }
                        } catch (Throwable th2) {
                            C17797a.m17024b(th2);
                            agVar.onError(th2);
                            return;
                        }
                    }
                }
            } catch (Throwable th3) {
                C17797a.m17024b(th3);
                this.actual.onError(th3);
            }
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f58656d = DisposableHelper.DISPOSED;
            this.actual.onError(th);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.cancelled = true;
            this.f58656d.dispose();
            this.f58656d = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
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
            this.f58657it = null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.f58657it == null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public R poll() throws Exception {
            Iterator<? extends R> it2 = this.f58657it;
            if (it2 == null) {
                return null;
            }
            R r = (R) C17871a.m16931a(it2.next(), "The iterator returned a null value");
            if (!it2.hasNext()) {
                this.f58657it = null;
            }
            return r;
        }
    }
}
