package tencent.p826zr;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.SingleObserver;
import tencent.p640tr.Disposable;
import tencent.p671ur.CompositeException;
import tencent.p702vr.AbstractC5960c;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.zr.f */
/* loaded from: classes.dex */
public final class ConsumerSingleObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {
    private static final long serialVersionUID = -7012088219455310787L;
    public final AbstractC5960c<? super Throwable> onError;
    public final AbstractC5960c<? super T> onSuccess;

    public ConsumerSingleObserver(AbstractC5960c<? super T> cVar, AbstractC5960c<? super Throwable> cVar2) {
        this.onSuccess = cVar;
        this.onError = cVar2;
    }

    @Override // tencent.p578rr.SingleObserver
    /* renamed from: a */
    public void mo31a(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            C4209e.m5271h(th2);
            RxJavaPlugins.m7678m(new CompositeException(th, th2));
        }
    }

    @Override // tencent.p578rr.SingleObserver
    /* renamed from: c */
    public void mo30c(Disposable bVar) {
        DisposableHelper.m1733h(this, bVar);
    }

    @Override // tencent.p578rr.SingleObserver
    /* renamed from: d */
    public void mo29d(T t) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(t);
        } catch (Throwable th) {
            C4209e.m5271h(th);
            RxJavaPlugins.m7678m(th);
        }
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public void mo21f() {
        DisposableHelper.m1736a(this);
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public boolean mo20i() {
        return get() == DisposableHelper.DISPOSED;
    }
}
