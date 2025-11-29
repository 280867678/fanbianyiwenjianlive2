package io.reactivex.internal.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.util.C18522c;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

/* renamed from: io.reactivex.internal.observers.c */
/* loaded from: classes2.dex */
public abstract class AbstractC17875c<T> extends CountDownLatch implements AbstractC17742ag<T>, AbstractC17789b {

    /* renamed from: a */
    T f56514a;

    /* renamed from: b */
    Throwable f56515b;

    /* renamed from: c */
    AbstractC17789b f56516c;

    /* renamed from: d */
    volatile boolean f56517d;

    public AbstractC17875c() {
        super(1);
    }

    @Override // io.reactivex.AbstractC17742ag
    public final void onSubscribe(AbstractC17789b bVar) {
        this.f56516c = bVar;
        if (this.f56517d) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public final void onComplete() {
        countDown();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final void dispose() {
        this.f56517d = true;
        AbstractC17789b bVar = this.f56516c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return this.f56517d;
    }

    /* renamed from: a */
    public final T m16924a() {
        if (getCount() != 0) {
            try {
                C18522c.m16572a();
                await();
            } catch (InterruptedException e) {
                dispose();
                throw ExceptionHelper.m16589a(e);
            }
        }
        Throwable th = this.f56515b;
        if (th == null) {
            return this.f56514a;
        }
        throw ExceptionHelper.m16589a(th);
    }
}
