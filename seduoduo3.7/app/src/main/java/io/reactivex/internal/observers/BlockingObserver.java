package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class BlockingObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

    /* renamed from: a */
    public static final Object f35632a = new Object();

    /* renamed from: b */
    public final Queue<Object> f35633b;

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        DisposableHelper.m5613c(this, disposable);
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        this.f35633b.offer(NotificationLite.m4654c());
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        Queue<Object> queue = this.f35633b;
        NotificationLite.m4651e(t);
        queue.offer(t);
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        this.f35633b.offer(NotificationLite.m4659a(th));
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        if (DisposableHelper.m5617a((AtomicReference<Disposable>) this)) {
            this.f35633b.offer(f35632a);
        }
    }
}
