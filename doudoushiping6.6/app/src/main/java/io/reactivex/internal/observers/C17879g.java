package io.reactivex.internal.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.internal.observers.g */
/* loaded from: classes.dex */
public final class C17879g<T> implements AbstractC17742ag<T>, AbstractC17789b {

    /* renamed from: a */
    final AbstractC17742ag<? super T> f56522a;

    /* renamed from: b */
    final AbstractC17773g<? super AbstractC17789b> f56523b;

    /* renamed from: c */
    final AbstractC17767a f56524c;

    /* renamed from: d */
    AbstractC17789b f56525d;

    public C17879g(AbstractC17742ag<? super T> agVar, AbstractC17773g<? super AbstractC17789b> gVar, AbstractC17767a aVar) {
        this.f56522a = agVar;
        this.f56523b = gVar;
        this.f56524c = aVar;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        try {
            this.f56523b.accept(bVar);
            if (DisposableHelper.validate(this.f56525d, bVar)) {
                this.f56525d = bVar;
                this.f56522a.onSubscribe(this);
            }
        } catch (Throwable th) {
            C17797a.m17024b(th);
            bVar.dispose();
            this.f56525d = DisposableHelper.DISPOSED;
            EmptyDisposable.error(th, this.f56522a);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        this.f56522a.onNext(t);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        if (this.f56525d != DisposableHelper.DISPOSED) {
            this.f56522a.onError(th);
        } else {
            C17793a.m17090a(th);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        if (this.f56525d != DisposableHelper.DISPOSED) {
            this.f56522a.onComplete();
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        try {
            this.f56524c.run();
        } catch (Throwable th) {
            C17797a.m17024b(th);
            C17793a.m17090a(th);
        }
        this.f56525d.dispose();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.f56525d.isDisposed();
    }
}
