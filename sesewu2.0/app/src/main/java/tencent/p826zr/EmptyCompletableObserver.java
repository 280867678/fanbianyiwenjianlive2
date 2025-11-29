package tencent.p826zr;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.CompletableObserver;
import tencent.p640tr.Disposable;
import tencent.p671ur.OnErrorNotImplementedException;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.zr.g */
/* loaded from: classes.dex */
public final class EmptyCompletableObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
    private static final long serialVersionUID = -7545121636549663526L;

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: a */
    public void mo28a(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        RxJavaPlugins.m7678m(new OnErrorNotImplementedException(th));
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: b */
    public void mo27b() {
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: c */
    public void mo26c(Disposable bVar) {
        DisposableHelper.m1733h(this, bVar);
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
