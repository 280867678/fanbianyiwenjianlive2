package p067e.slzhibo.library.ui.view.widget.rxbinding2;

import io1.reactivex.Observable;
import io1.reactivex.Observer;

/* renamed from: e.t.a.h.f.k.a0.a */
/* loaded from: classes2.dex */
public abstract class InitialValueObservable<T> extends Observable<T> {
    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public final void mo100b(Observer<? super T> rVar) {
        mo2836c(rVar);
        rVar.onNext(mo2835l());
    }

    /* renamed from: c */
    public abstract void mo2836c(Observer<? super T> rVar);

    /* renamed from: l */
    public abstract T mo2835l();
}
