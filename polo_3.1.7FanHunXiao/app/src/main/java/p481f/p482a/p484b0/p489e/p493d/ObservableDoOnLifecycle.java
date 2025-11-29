package p481f.p482a.p484b0.p489e.p493d;

import p481f.p482a.Observable;
import p481f.p482a.Observer;
import p481f.p482a.p483a0.Action;
import p481f.p482a.p483a0.Consumer;
import p481f.p482a.p484b0.p488d.DisposableLambdaObserver;
import p481f.p482a.p507y.Disposable;

/* renamed from: f.a.b0.e.d.c */
/* loaded from: classes2.dex */
public final class ObservableDoOnLifecycle<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: c */
    public final Consumer<? super Disposable> f20611c;

    /* renamed from: d */
    public final Action f20612d;

    public ObservableDoOnLifecycle(Observable<T> mVar, Consumer<? super Disposable> eVar, Action aVar) {
        super(mVar);
        this.f20611c = eVar;
        this.f20612d = aVar;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        this.f20595b.mo118a(new DisposableLambdaObserver(rVar, this.f20611c, this.f20612d));
    }
}
