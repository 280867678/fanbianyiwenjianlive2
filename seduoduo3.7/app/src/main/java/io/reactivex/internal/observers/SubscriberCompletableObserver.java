package io.reactivex.internal.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class SubscriberCompletableObserver<T> implements CompletableObserver, Subscription {

    /* renamed from: a */
    public final Subscriber<? super T> f35672a;

    /* renamed from: b */
    public Disposable f35673b;

    public SubscriberCompletableObserver(Subscriber<? super T> subscriber) {
        this.f35672a = subscriber;
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: a */
    public void mo4506a(Throwable th) {
        this.f35672a.mo290a(th);
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: c */
    public void mo4503c() {
        this.f35672a.mo288c();
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f35673b.mo124a();
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: a */
    public void mo4508a(Disposable disposable) {
        if (DisposableHelper.m5618a(this.f35673b, disposable)) {
            this.f35673b = disposable;
            this.f35672a.mo289a((Subscription) this);
        }
    }
}
