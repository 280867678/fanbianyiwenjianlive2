package io.reactivex.internal.disposables;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC18584t;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.p472a.AbstractC17826j;

/* loaded from: classes3.dex */
public enum EmptyDisposable implements AbstractC17826j<Object> {
    INSTANCE,
    NEVER;

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public void clear() {
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    @AbstractC17759f
    public Object poll() throws Exception {
        return null;
    }

    @Override // io.reactivex.internal.p472a.AbstractC17827k
    public int requestFusion(int i) {
        return i & 2;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    public static void complete(AbstractC17742ag<?> agVar) {
        agVar.onSubscribe(INSTANCE);
        agVar.onComplete();
    }

    public static void complete(AbstractC18584t<?> tVar) {
        tVar.onSubscribe(INSTANCE);
        tVar.onComplete();
    }

    public static void error(Throwable th, AbstractC17742ag<?> agVar) {
        agVar.onSubscribe(INSTANCE);
        agVar.onError(th);
    }

    public static void complete(AbstractC17785d dVar) {
        dVar.onSubscribe(INSTANCE);
        dVar.onComplete();
    }

    public static void error(Throwable th, AbstractC17785d dVar) {
        dVar.onSubscribe(INSTANCE);
        dVar.onError(th);
    }

    public static void error(Throwable th, AbstractC17751al<?> alVar) {
        alVar.onSubscribe(INSTANCE);
        alVar.onError(th);
    }

    public static void error(Throwable th, AbstractC18584t<?> tVar) {
        tVar.onSubscribe(INSTANCE);
        tVar.onError(th);
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.p472a.AbstractC17831o
    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
