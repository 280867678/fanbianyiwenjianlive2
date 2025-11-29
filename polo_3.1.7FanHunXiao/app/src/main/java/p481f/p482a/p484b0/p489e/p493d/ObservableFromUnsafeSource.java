package p481f.p482a.p484b0.p489e.p493d;

import p481f.p482a.Observable;
import p481f.p482a.ObservableSource;
import p481f.p482a.Observer;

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
