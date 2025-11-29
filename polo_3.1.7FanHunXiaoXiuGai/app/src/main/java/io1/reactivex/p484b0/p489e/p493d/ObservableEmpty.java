package io1.reactivex.p484b0.p489e.p493d;

import io.reactivex.internal.disposables.EmptyDisposable;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p487c.ScalarCallable;

/* renamed from: f.a.b0.e.d.f */
/* loaded from: classes2.dex */
public final class ObservableEmpty extends Observable<Object> implements ScalarCallable<Object> {

    /* renamed from: b */
    public static final Observable<Object> f20622b = new ObservableEmpty();

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super Object> rVar) {
        EmptyDisposable.complete(rVar);
    }

    @Override // p481f.p482a.p484b0.p487c.ScalarCallable, java.util.concurrent.Callable
    public Object call() {
        return null;
    }
}
