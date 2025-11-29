package tencent.p826zr;

import java.util.concurrent.atomic.AtomicReference;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p578rr.AbstractC5236i;
import tencent.p640tr.Disposable;
import tencent.p671ur.CompositeException;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.Action;
import tencent.p733wr.DisposableHelper;

/* renamed from: tencent.zr.h */
/* loaded from: classes.dex */
public final class LambdaObserver<T> extends AtomicReference<Disposable> implements AbstractC5236i<T>, Disposable {
    private static final long serialVersionUID = -7251123623727029452L;
    public final Action onComplete;
    public final AbstractC5960c<? super Throwable> onError;
    public final AbstractC5960c<? super T> onNext;
    public final AbstractC5960c<? super Disposable> onSubscribe;

    public LambdaObserver(AbstractC5960c<? super T> cVar, AbstractC5960c<? super Throwable> cVar2, Action aVar, AbstractC5960c<? super Disposable> cVar3) {
        this.onNext = cVar;
        this.onError = cVar2;
        this.onComplete = aVar;
        this.onSubscribe = cVar3;
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: a */
    public void mo25a(Throwable th) {
        if (!mo20i()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                C4209e.m5271h(th2);
                RxJavaPlugins.m7678m(new CompositeException(th, th2));
            }
        } else {
            RxJavaPlugins.m7678m(th);
        }
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: b */
    public void mo24b() {
        if (!mo20i()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                C4209e.m5271h(th);
                RxJavaPlugins.m7678m(th);
            }
        }
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: c */
    public void mo23c(Disposable bVar) {
        if (DisposableHelper.m1733h(this, bVar)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                C4209e.m5271h(th);
                bVar.mo21f();
                mo25a(th);
            }
        }
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: d */
    public void mo22d(T t) {
        if (!mo20i()) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                C4209e.m5271h(th);
                get().mo21f();
                mo25a(th);
            }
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
