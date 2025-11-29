package p114io.reactivex.internal.operators.observable;

import p114io.reactivex.ObservableSource;
import p114io.reactivex.Observer;
import p114io.reactivex.functions.Function;
import p114io.reactivex.internal.functions.ObjectHelper;
import p114io.reactivex.internal.observers.BasicFuseableObserver;

/* renamed from: io.reactivex.internal.operators.observable.ObservableMap */
public final class ObservableMap<T, U> extends AbstractObservableWithUpstream<T, U> {
    final Function<? super T, ? extends U> function;

    public ObservableMap(ObservableSource<T> observableSource, Function<? super T, ? extends U> function2) {
        super(observableSource);
        this.function = function2;
    }

    @Override // p114io.reactivex.Observable
    public void subscribeActual(Observer<? super U> observer) {
        this.source.subscribe(new MapObserver(observer, this.function));
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableMap$MapObserver */
    static final class MapObserver<T, U> extends BasicFuseableObserver<T, U> {
        final Function<? super T, ? extends U> mapper;

        MapObserver(Observer<? super U> observer, Function<? super T, ? extends U> function) {
            super(observer);
            this.mapper = function;
        }

        @Override // p114io.reactivex.Observer
        public void onNext(T t) {
            if (!this.done) {
                if (this.sourceMode != 0) {
                    this.downstream.onNext(null);
                    return;
                }
                try {
                    Object apply = this.mapper.apply(t);
                    ObjectHelper.requireNonNull(apply, "The mapper function returned a null value.");
                    this.downstream.onNext(apply);
                } catch (Throwable th) {
                    fail(th);
                }
            }
        }

        @Override // p114io.reactivex.internal.fuseable.QueueFuseable
        public int requestFusion(int i) {
            return transitiveBoundaryFusion(i);
        }

        @Override // p114io.reactivex.internal.fuseable.SimpleQueue
        public U poll() throws Exception {
            T poll = this.f3019qd.poll();
            if (poll == null) {
                return null;
            }
            U u = (U) this.mapper.apply(poll);
            ObjectHelper.requireNonNull(u, "The mapper function returned a null value.");
            return u;
        }
    }
}
