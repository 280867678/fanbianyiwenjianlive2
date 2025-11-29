package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.annotations.Nullable;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicFuseableObserver;

/* loaded from: classes2.dex */
public final class ObservableMap<T, U> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final Function<? super T, ? extends U> f38529b;

    public ObservableMap(ObservableSource<T> observableSource, Function<? super T, ? extends U> function) {
        super(observableSource);
        this.f38529b = function;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super U> observer) {
        this.f37911a.mo4970a(new MapObserver(observer, this.f38529b));
    }

    /* loaded from: classes2.dex */
    static final class MapObserver<T, U> extends BasicFuseableObserver<T, U> {

        /* renamed from: f */
        public final Function<? super T, ? extends U> f38530f;

        public MapObserver(Observer<? super U> observer, Function<? super T, ? extends U> function) {
            super(observer);
            this.f38530f = function;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            if (!this.f35621d) {
                if (this.f35622e != 0) {
                    this.f35618a.mo118a((Observer<? super R>) null);
                    return;
                }
                try {
                    U apply = this.f38530f.apply(t);
                    ObjectHelper.m5573a(apply, "The mapper function returned a null value.");
                    this.f35618a.mo118a((Observer<? super R>) apply);
                } catch (Throwable th) {
                    m5570b(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        @Nullable
        public U poll() throws Exception {
            T poll = this.f35620c.poll();
            if (poll == null) {
                return null;
            }
            U apply = this.f38530f.apply(poll);
            ObjectHelper.m5573a(apply, "The mapper function returned a null value.");
            return apply;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        /* renamed from: a */
        public int mo4461a(int i) {
            return m5571b(i);
        }
    }
}
