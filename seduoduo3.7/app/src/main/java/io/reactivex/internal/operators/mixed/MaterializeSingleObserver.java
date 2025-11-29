package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Notification;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Experimental;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

@Experimental
/* loaded from: classes2.dex */
public final class MaterializeSingleObserver<T> implements SingleObserver<T>, MaybeObserver<T>, CompletableObserver, Disposable {

    /* renamed from: a */
    public final SingleObserver<? super Notification<T>> f37807a;

    /* renamed from: b */
    public Disposable f37808b;

    public MaterializeSingleObserver(SingleObserver<? super Notification<T>> singleObserver) {
        this.f37807a = singleObserver;
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4477a(Disposable disposable) {
        if (DisposableHelper.m5618a(this.f37808b, disposable)) {
            this.f37808b = disposable;
            this.f37807a.mo4477a(this);
        }
    }

    @Override // io.reactivex.MaybeObserver
    /* renamed from: c */
    public void mo4497c() {
        this.f37807a.mo4472c(Notification.m5722a());
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this.f37808b.mo123d();
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: c */
    public void mo4472c(T t) {
        this.f37807a.mo4472c(Notification.m5721a(t));
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4475a(Throwable th) {
        this.f37807a.mo4472c(Notification.m5720a(th));
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        this.f37808b.mo124a();
    }
}
