package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicFuseableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class ObservableDistinct<T, K> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Function<? super T, K> f38233b;

    /* renamed from: c */
    public final Callable<? extends Collection<? super K>> f38234c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        try {
            Collection<? super K> call = this.f38234c.call();
            ObjectHelper.m5573a(call, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f37911a.mo4970a(new DistinctObserver(observer, this.f38233b, call));
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptyDisposable.m5606a(th, observer);
        }
    }

    /* loaded from: classes2.dex */
    static final class DistinctObserver<T, K> extends BasicFuseableObserver<T, T> {

        /* renamed from: f */
        public final Collection<? super K> f38235f;

        /* renamed from: g */
        public final Function<? super T, K> f38236g;

        public DistinctObserver(Observer<? super T> observer, Function<? super T, K> function, Collection<? super K> collection) {
            super(observer);
            this.f38236g = function;
            this.f38235f = collection;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f35621d) {
                if (this.f35622e == 0) {
                    try {
                        K apply = this.f38236g.apply(t);
                        ObjectHelper.m5573a(apply, "The keySelector returned a null key");
                        if (this.f38235f.add(apply)) {
                            this.f35618a.mo118a((Observer<? super R>) t);
                        }
                    } catch (Throwable th) {
                        m5570b(th);
                    }
                } else {
                    this.f35618a.mo118a((Observer<? super R>) null);
                }
            }
        }

        @Override // io.reactivex.internal.observers.BasicFuseableObserver, io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            if (!this.f35621d) {
                this.f35621d = true;
                this.f38235f.clear();
                this.f35618a.mo115c();
            }
        }

        @Override // io.reactivex.internal.observers.BasicFuseableObserver, io.reactivex.internal.fuseable.SimpleQueue
        public void clear() {
            this.f38235f.clear();
            super.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            T poll;
            Collection<? super K> collection;
            Object obj;
            do {
                poll = this.f35620c.poll();
                if (poll == null) {
                    break;
                }
                collection = this.f38235f;
                obj = (K) this.f38236g.apply(poll);
                ObjectHelper.m5573a(obj, "The keySelector returned a null key");
            } while (!collection.add(obj));
            return poll;
        }

        @Override // io.reactivex.internal.observers.BasicFuseableObserver, io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            if (this.f35621d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f35621d = true;
            this.f38235f.clear();
            this.f35618a.mo117a(th);
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return m5571b(i);
        }
    }
}
