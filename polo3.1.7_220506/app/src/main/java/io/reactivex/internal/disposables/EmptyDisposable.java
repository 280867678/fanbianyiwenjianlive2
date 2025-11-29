package io.reactivex.internal.disposables;

import io1.reactivex.CompletableObserver;
import io1.reactivex.MaybeObserver;
import io1.reactivex.Observer;
import io1.reactivex.SingleObserver;
import io1.reactivex.p484b0.p487c.QueueDisposable;

/* loaded from: classes2.dex */
public enum EmptyDisposable implements QueueDisposable<Object> {
    INSTANCE,
    NEVER;

    public static void complete(Observer<?> rVar) {
        rVar.onSubscribe(INSTANCE);
        rVar.onComplete();
    }

    public static void error(Throwable th, Observer<?> rVar) {
        rVar.onSubscribe(INSTANCE);
        rVar.onError(th);
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public void clear() {
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public boolean isEmpty() {
        return true;
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p481f.p482a.p484b0.p487c.SimpleQueue
    public Object poll() throws Exception {
        return null;
    }

    @Override // p481f.p482a.p484b0.p487c.QueueFuseable
    public int requestFusion(int i) {
        return i & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(MaybeObserver<?> jVar) {
        jVar.onSubscribe(INSTANCE);
        jVar.onComplete();
    }

    public static void error(Throwable th, CompletableObserver bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onError(th);
    }

    public static void complete(CompletableObserver bVar) {
        bVar.onSubscribe(INSTANCE);
        bVar.onComplete();
    }

    public static void error(Throwable th, SingleObserver<?> uVar) {
        uVar.onSubscribe(INSTANCE);
        uVar.onError(th);
    }

    public static void error(Throwable th, MaybeObserver<?> jVar) {
        jVar.onSubscribe(INSTANCE);
        jVar.onError(th);
    }
}
