package p481f.p482a;

/* renamed from: f.a.q */
/* loaded from: classes2.dex */
public interface ObservableTransformer<Upstream, Downstream> {
    ObservableSource<Downstream> apply(Observable<Upstream> mVar);
}
