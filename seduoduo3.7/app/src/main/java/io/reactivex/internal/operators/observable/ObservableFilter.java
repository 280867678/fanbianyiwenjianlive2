package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* loaded from: classes2.dex */
public final class ObservableFilter<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final Predicate<? super T> f38292b;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new FilterObserver(observer, this.f38292b));
    }

    /* loaded from: classes2.dex */
    static final class FilterObserver<T> extends BasicFuseableObserver<T, T> {

        /* renamed from: f */
        public final Predicate<? super T> f38293f;

        public FilterObserver(Observer<? super T> observer, Predicate<? super T> predicate) {
            super(observer);
            this.f38293f = predicate;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (this.f35622e == 0) {
                try {
                    if (this.f38293f.test(t)) {
                        this.f35618a.mo118a((Observer<? super R>) t);
                    }
                } catch (Throwable th) {
                    m5570b(th);
                }
            } else {
                this.f35618a.mo118a((Observer<? super R>) null);
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public T poll() throws Exception {
            T poll;
            do {
                poll = this.f35620c.poll();
                if (poll == null) {
                    break;
                }
            } while (!this.f38293f.test(poll));
            return poll;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return m5571b(i);
        }
    }
}
