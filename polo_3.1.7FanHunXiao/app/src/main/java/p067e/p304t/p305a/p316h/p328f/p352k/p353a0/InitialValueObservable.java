package p067e.p304t.p305a.p316h.p328f.p352k.p353a0;

import p481f.p482a.Observable;
import p481f.p482a.Observer;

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
