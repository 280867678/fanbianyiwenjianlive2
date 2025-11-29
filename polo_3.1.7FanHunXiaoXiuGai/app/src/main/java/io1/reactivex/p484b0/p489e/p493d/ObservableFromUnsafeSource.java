package io1.reactivex.p484b0.p489e.p493d;

import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;

/* renamed from: f.a.b0.e.d.l */
/* loaded from: classes2.dex */
public final class ObservableFromUnsafeSource<T> extends Observable<T> {

    /* renamed from: b */
    public final ObservableSource<T> f20639b;

    public ObservableFromUnsafeSource(ObservableSource<T> pVar) {
        this.f20639b = pVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f20639b.mo118a(rVar);
    }
}
