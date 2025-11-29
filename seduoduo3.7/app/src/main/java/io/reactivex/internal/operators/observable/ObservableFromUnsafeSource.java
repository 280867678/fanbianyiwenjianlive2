package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;

/* loaded from: classes2.dex */
public final class ObservableFromUnsafeSource<T> extends Observable<T> {

    /* renamed from: a */
    public final ObservableSource<T> f38386a;

    public ObservableFromUnsafeSource(ObservableSource<T> observableSource) {
        this.f38386a = observableSource;
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f38386a.mo4970a(observer);
    }
}
