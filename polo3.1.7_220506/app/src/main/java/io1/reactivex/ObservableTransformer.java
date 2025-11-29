package io1.reactivex;

/* renamed from: f.a.q */
/* loaded from: classes2.dex */
public interface ObservableTransformer<Upstream, Downstream> {
    ObservableSource<Downstream> apply(Observable<Upstream> mVar);
}
