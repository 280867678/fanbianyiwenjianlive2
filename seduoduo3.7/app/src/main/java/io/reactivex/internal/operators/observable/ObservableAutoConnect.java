package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableAutoConnect<T> extends Observable<T> {

    /* renamed from: a */
    public final ConnectableObservable<? extends T> f37968a;

    /* renamed from: b */
    public final int f37969b;

    /* renamed from: c */
    public final Consumer<? super Disposable> f37970c;

    /* renamed from: d */
    public final AtomicInteger f37971d;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37968a.mo4970a((Observer<? super Object>) observer);
        if (this.f37971d.incrementAndGet() == this.f37969b) {
            this.f37968a.mo4623b(this.f37970c);
        }
    }
}
