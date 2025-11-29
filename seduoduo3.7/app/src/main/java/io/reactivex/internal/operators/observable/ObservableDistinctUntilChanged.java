package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* loaded from: classes2.dex */
public final class ObservableDistinctUntilChanged<T, K> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Function<? super T, K> f38237b;

    /* renamed from: c */
    public final BiPredicate<? super K, ? super K> f38238c;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new DistinctUntilChangedObserver(observer, this.f38237b, this.f38238c));
    }

    /* loaded from: classes2.dex */
    static final class DistinctUntilChangedObserver<T, K> extends BasicFuseableObserver<T, T> {

        /* renamed from: f */
        public final Function<? super T, K> f38239f;

        /* renamed from: g */
        public final BiPredicate<? super K, ? super K> f38240g;

        /* renamed from: h */
        public K f38241h;

        /* renamed from: i */
        public boolean f38242i;

        public DistinctUntilChangedObserver(Observer<? super T> observer, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
            super(observer);
            this.f38239f = function;
            this.f38240g = biPredicate;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f35621d) {
                if (this.f35622e != 0) {
                    this.f35618a.mo118a((Observer<? super R>) t);
                    return;
                }
                try {
                    K apply = this.f38239f.apply(t);
                    if (this.f38242i) {
                        boolean test = this.f38240g.test((K) this.f38241h, apply);
                        this.f38241h = apply;
                        if (test) {
                            return;
                        }
                    } else {
                        this.f38242i = true;
                        this.f38241h = apply;
                    }
                    this.f35618a.mo118a((Observer<? super R>) t);
                } catch (Throwable th) {
                    m5570b(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            while (true) {
                T poll = this.f35620c.poll();
                if (poll == null) {
                    return null;
                }
                K apply = this.f38239f.apply(poll);
                if (!this.f38242i) {
                    this.f38242i = true;
                    this.f38241h = apply;
                    return poll;
                } else if (!this.f38240g.test((K) this.f38241h, apply)) {
                    this.f38241h = apply;
                    return poll;
                } else {
                    this.f38241h = apply;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return m5571b(i);
        }
    }
}
