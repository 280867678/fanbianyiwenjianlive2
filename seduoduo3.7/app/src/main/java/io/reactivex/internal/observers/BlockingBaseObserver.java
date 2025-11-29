package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public abstract class BlockingBaseObserver<T> extends CountDownLatch implements Observer<T>, Disposable {

    /* renamed from: a */
    public T f35624a;

    /* renamed from: b */
    public Throwable f35625b;

    /* renamed from: c */
    public Disposable f35626c;

    /* renamed from: d */
    public volatile boolean f35627d;

    public BlockingBaseObserver() {
        super(1);
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public final void mo119a(Disposable disposable) {
        this.f35626c = disposable;
        if (this.f35627d) {
            disposable.mo124a();
        }
    }

    /* renamed from: b */
    public final T m5568b() {
        if (getCount() != 0) {
            try {
                BlockingHelper.m4688a();
                await();
            } catch (InterruptedException e) {
                mo124a();
                throw ExceptionHelper.m4673b(e);
            }
        }
        Throwable th = this.f35625b;
        if (th == null) {
            return this.f35624a;
        }
        throw ExceptionHelper.m4673b(th);
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public final void mo115c() {
        countDown();
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public final boolean mo123d() {
        return this.f35627d;
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public final void mo124a() {
        this.f35627d = true;
        Disposable disposable = this.f35626c;
        if (disposable != null) {
            disposable.mo124a();
        }
    }
}
