package io.reactivex.internal.disposables;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.QueueDisposable;

/* loaded from: classes2.dex */
public enum EmptyDisposable implements QueueDisposable<Object> {
    INSTANCE,
    NEVER;

    /* renamed from: a */
    public static void m5609a(Observer<?> observer) {
        observer.mo119a((Disposable) INSTANCE);
        observer.mo115c();
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    /* renamed from: a */
    public int mo4461a(int i) {
        return i & 2;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return this == INSTANCE;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    public Object poll() throws Exception {
        return null;
    }

    /* renamed from: a */
    public static void m5610a(MaybeObserver<?> maybeObserver) {
        maybeObserver.mo4502a(INSTANCE);
        maybeObserver.mo4497c();
    }

    /* renamed from: a */
    public static void m5606a(Throwable th, Observer<?> observer) {
        observer.mo119a((Disposable) INSTANCE);
        observer.mo117a(th);
    }

    /* renamed from: a */
    public static void m5611a(CompletableObserver completableObserver) {
        completableObserver.mo4508a(INSTANCE);
        completableObserver.mo4503c();
    }

    /* renamed from: a */
    public static void m5608a(Throwable th, CompletableObserver completableObserver) {
        completableObserver.mo4508a(INSTANCE);
        completableObserver.mo4506a(th);
    }

    /* renamed from: a */
    public static void m5605a(Throwable th, SingleObserver<?> singleObserver) {
        singleObserver.mo4477a(INSTANCE);
        singleObserver.mo4475a(th);
    }

    /* renamed from: a */
    public static void m5607a(Throwable th, MaybeObserver<?> maybeObserver) {
        maybeObserver.mo4502a(INSTANCE);
        maybeObserver.mo4500a(th);
    }
}
