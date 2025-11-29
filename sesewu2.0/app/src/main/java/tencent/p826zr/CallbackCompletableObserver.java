package tencent.p826zr;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.CompletableObserver;
import tencent.p640tr.Disposable;
import tencent.p671ur.OnErrorNotImplementedException;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.Action;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.zr.e */
/* loaded from: classes.dex */
public final class CallbackCompletableObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable, AbstractC5960c<Throwable> {
    private static final long serialVersionUID = -4361286194466301354L;
    public final Action onComplete;
    public final AbstractC5960c<? super Throwable> onError;

    public CallbackCompletableObserver(AbstractC5960c<? super Throwable> cVar, Action aVar) {
        this.onError = cVar;
        this.onComplete = aVar;
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: a */
    public void mo28a(Throwable th) {
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            C4209e.m5271h(th2);
            RxJavaPlugins.m7678m(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // tencent.p702vr.AbstractC5960c
    public void accept(Throwable th) {
        RxJavaPlugins.m7678m(new OnErrorNotImplementedException(th));
    }

    @Override // tencent.p578rr.CompletableObserver
    /* renamed from: b */
    public void mo27b() {
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            C4209e.m5271h(th);
            RxJavaPlugins.m7678m(th);
        }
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
