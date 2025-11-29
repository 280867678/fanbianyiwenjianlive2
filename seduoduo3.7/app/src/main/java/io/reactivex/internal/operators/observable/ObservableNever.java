package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;

/* loaded from: classes2.dex */
public final class ObservableNever extends Observable<Object> {

    /* renamed from: a */
    public static final Observable<Object> f38571a = new ObservableNever();

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Object> observer) {
        observer.mo119a((Disposable) EmptyDisposable.NEVER);
    }
}
