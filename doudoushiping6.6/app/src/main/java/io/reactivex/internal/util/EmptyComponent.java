package io.reactivex.internal.util;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC18541o;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public enum EmptyComponent implements AbstractC17742ag<Object>, AbstractC17751al<Object>, AbstractC17785d, AbstractC17789b, AbstractC18541o<Object>, AbstractC18584t<Object>, AbstractC20361d {
    INSTANCE;

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return true;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(Object obj) {
    }

    @Override // io.reactivex.AbstractC17751al
    public void onSuccess(Object obj) {
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
    }

    public static <T> AbstractC20360c<T> asSubscriber() {
        return INSTANCE;
    }

    public static <T> AbstractC17742ag<T> asObserver() {
        return INSTANCE;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        bVar.dispose();
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        dVar.cancel();
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        C17793a.m17090a(th);
    }
}
