package com.slzhibo.library.utils.rxlifecycle2;

import com.slzhibo.library.utils.rxlifecycle2.internal.Preconditions;
import io.reactivex.BackpressureStrategy;
import p481f.p482a.Completable;
import p481f.p482a.CompletableSource;
import p481f.p482a.CompletableTransformer;
import p481f.p482a.Flowable;
import p481f.p482a.FlowableTransformer;
import p481f.p482a.Maybe;
import p481f.p482a.MaybeSource;
import p481f.p482a.MaybeTransformer;
import p481f.p482a.Observable;
import p481f.p482a.ObservableSource;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Single;
import p481f.p482a.SingleSource;
import p481f.p482a.SingleTransformer;
import p522h.p534b.Publisher;

/* loaded from: classes2.dex */
public final class LifecycleTransformer<T> implements ObservableTransformer<T, T>, FlowableTransformer<T, T>, SingleTransformer<T, T>, MaybeTransformer<T, T>, CompletableTransformer {
    public final Observable<?> observable;

    public LifecycleTransformer(Observable<?> mVar) {
        Preconditions.checkNotNull(mVar, "observable == null");
        this.observable = mVar;
    }

    @Override // p481f.p482a.ObservableTransformer
    public ObservableSource<T> apply(Observable<T> mVar) {
        return mVar.m514a((ObservableSource) this.observable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LifecycleTransformer.class != obj.getClass()) {
            return false;
        }
        return this.observable.equals(((LifecycleTransformer) obj).observable);
    }

    public int hashCode() {
        return this.observable.hashCode();
    }

    public String toString() {
        return "LifecycleTransformer{observable=" + this.observable + '}';
    }

    public Publisher<T> apply(Flowable<T> fVar) {
        return fVar.m561a((Publisher) this.observable.m505a(BackpressureStrategy.LATEST));
    }

    public SingleSource<T> apply(Single<T> tVar) {
        return tVar.m461a(this.observable.m488c());
    }

    public MaybeSource<T> apply(Maybe<T> iVar) {
        return iVar.m535a(this.observable.m498b());
    }

    public CompletableSource apply(Completable aVar) {
        return Completable.m717a(aVar, this.observable.m493b(Functions.CANCEL_COMPLETABLE));
    }
}
