package f.a.b0.d;

import f.a.a0.a;
import f.a.a0.e;
import f.a.r;
import f.a.y.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* compiled from: DisposableLambdaObserver.java */
/* loaded from: classes2.dex */
public final class c<T> implements r<T>, b {

    /* renamed from: b  reason: collision with root package name */
    public final r<? super T> f14280b;

    /* renamed from: c  reason: collision with root package name */
    public final e<? super b> f14281c;

    /* renamed from: d  reason: collision with root package name */
    public final a f14282d;

    /* renamed from: e  reason: collision with root package name */
    public b f14283e;

    public c(r<? super T> rVar, e<? super b> eVar, a aVar) {
        this.f14280b = rVar;
        this.f14281c = eVar;
        this.f14282d = aVar;
    }

    @Override // f.a.y.b
    public void dispose() {
        b bVar = this.f14283e;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f14283e = disposableHelper;
            try {
                this.f14282d.run();
            } catch (Throwable th) {
                f.a.z.a.b(th);
                f.a.e0.a.b(th);
            }
            bVar.dispose();
        }
    }

    @Override // f.a.y.b
    public boolean isDisposed() {
        return this.f14283e.isDisposed();
    }

    @Override // f.a.r
    public void onComplete() {
        b bVar = this.f14283e;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f14283e = disposableHelper;
            this.f14280b.onComplete();
        }
    }

    @Override // f.a.r
    public void onError(Throwable th) {
        b bVar = this.f14283e;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (bVar != disposableHelper) {
            this.f14283e = disposableHelper;
            this.f14280b.onError(th);
            return;
        }
        f.a.e0.a.b(th);
    }

    @Override // f.a.r
    public void onNext(T t) {
        this.f14280b.onNext(t);
    }

    @Override // f.a.r
    public void onSubscribe(b bVar) {
        try {
            this.f14281c.accept(bVar);
            if (DisposableHelper.validate(this.f14283e, bVar)) {
                this.f14283e = bVar;
                this.f14280b.onSubscribe(this);
            }
        } catch (Throwable th) {
            f.a.z.a.b(th);
            bVar.dispose();
            this.f14283e = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th, this.f14280b);
        }
    }
}
