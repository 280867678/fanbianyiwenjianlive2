package p114io.reactivex.internal.operators.observable;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p114io.reactivex.Observer;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.exceptions.Exceptions;
import p114io.reactivex.functions.Function;
import p114io.reactivex.internal.disposables.DisposableHelper;
import p114io.reactivex.internal.functions.ObjectHelper;
import p114io.reactivex.observables.GroupedObservable;

/* renamed from: io.reactivex.internal.operators.observable.ObservableGroupBy$GroupByObserver */
public final class ObservableGroupBy$GroupByObserver<T, K, V> extends AtomicInteger implements Observer<T>, Disposable {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final boolean delayError;
    final Observer<? super GroupedObservable<K, V>> downstream;
    final Map<Object, ObservableGroupBy$GroupedUnicast<K, V>> groups;
    final Function<? super T, ? extends K> keySelector;
    Disposable upstream;
    final Function<? super T, ? extends V> valueSelector;

    public ObservableGroupBy$GroupByObserver(Observer<? super GroupedObservable<K, V>> observer, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i, boolean z) {
        this.downstream = observer;
        this.keySelector = function;
        this.valueSelector = function2;
        this.bufferSize = i;
        this.delayError = z;
        this.groups = new ConcurrentHashMap();
        lazySet(1);
    }

    @Override // p114io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.upstream, disposable)) {
            this.upstream = disposable;
            this.downstream.onSubscribe(this);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: io.reactivex.internal.operators.observable.ObservableGroupBy$GroupedUnicast */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p114io.reactivex.Observer
    public void onNext(T t) {
        Object obj;
        try {
            Object apply = this.keySelector.apply(t);
            if (apply != null) {
                obj = apply;
            } else {
                obj = NULL_KEY;
            }
            ObservableGroupBy$GroupedUnicast<K, V> observableGroupBy$GroupedUnicast = this.groups.get(obj);
            if (observableGroupBy$GroupedUnicast == null) {
                if (!this.cancelled.get()) {
                    observableGroupBy$GroupedUnicast = ObservableGroupBy$GroupedUnicast.createWith(apply, this.bufferSize, this, this.delayError);
                    this.groups.put(obj, observableGroupBy$GroupedUnicast);
                    getAndIncrement();
                    this.downstream.onNext(observableGroupBy$GroupedUnicast);
                } else {
                    return;
                }
            }
            try {
                Object apply2 = this.valueSelector.apply(t);
                ObjectHelper.requireNonNull(apply2, "The value supplied is null");
                observableGroupBy$GroupedUnicast.onNext(apply2);
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                this.upstream.dispose();
                onError(th);
            }
        } catch (Throwable th2) {
            Exceptions.throwIfFatal(th2);
            this.upstream.dispose();
            onError(th2);
        }
    }

    @Override // p114io.reactivex.Observer
    public void onError(Throwable th) {
        ArrayList<ObservableGroupBy$GroupedUnicast> arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        for (ObservableGroupBy$GroupedUnicast observableGroupBy$GroupedUnicast : arrayList) {
            observableGroupBy$GroupedUnicast.onError(th);
        }
        this.downstream.onError(th);
    }

    @Override // p114io.reactivex.Observer
    public void onComplete() {
        ArrayList<ObservableGroupBy$GroupedUnicast> arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        for (ObservableGroupBy$GroupedUnicast observableGroupBy$GroupedUnicast : arrayList) {
            observableGroupBy$GroupedUnicast.onComplete();
        }
        this.downstream.onComplete();
    }

    @Override // p114io.reactivex.disposables.Disposable
    public void dispose() {
        if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    @Override // p114io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.cancelled.get();
    }

    public void cancel(K k) {
        if (k == null) {
            k = (K) NULL_KEY;
        }
        this.groups.remove(k);
        if (decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }
}
