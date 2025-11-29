package com.slzhibo.library.utils.rxlifecycle2;

import com.slzhibo.library.utils.rxlifecycle2.internal.Preconditions;
import io.reactivex.BackpressureStrategy;
import io1.reactivex.Completable;
import io1.reactivex.CompletableSource;
import io1.reactivex.CompletableTransformer;
import io1.reactivex.Flowable;
import io1.reactivex.FlowableTransformer;
import io1.reactivex.Maybe;
import io1.reactivex.MaybeSource;
import io1.reactivex.MaybeTransformer;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Single;
import io1.reactivex.SingleSource;
import io1.reactivex.SingleTransformer;
import org1.p534b.Publisher;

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
