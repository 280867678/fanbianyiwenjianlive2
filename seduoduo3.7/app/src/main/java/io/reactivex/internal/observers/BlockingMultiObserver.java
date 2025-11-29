package io.reactivex.internal.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public final class BlockingMultiObserver<T> extends CountDownLatch implements SingleObserver<T>, CompletableObserver, MaybeObserver<T> {

    /* renamed from: a */
    public T f35628a;

    /* renamed from: b */
    public Throwable f35629b;

    /* renamed from: c */
    public Disposable f35630c;

    /* renamed from: d */
    public volatile boolean f35631d;

    public BlockingMultiObserver() {
        super(1);
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4477a(Disposable disposable) {
        this.f35630c = disposable;
        if (this.f35631d) {
            disposable.mo124a();
        }
    }

    /* renamed from: b */
    public void m5566b() {
        this.f35631d = true;
        Disposable disposable = this.f35630c;
        if (disposable != null) {
            disposable.mo124a();
        }
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: c */
    public void mo4472c(T t) {
        this.f35628a = t;
        countDown();
    }

    @Override // io.reactivex.CompletableObserver
    /* renamed from: c */
    public void mo4503c() {
        countDown();
    }

    @Override // io.reactivex.SingleObserver
    /* renamed from: a */
    public void mo4475a(Throwable th) {
        this.f35629b = th;
        countDown();
    }

    /* renamed from: a */
    public T m5567a() {
        if (getCount() != 0) {
            try {
                BlockingHelper.m4688a();
                await();
            } catch (InterruptedException e) {
                m5566b();
                throw ExceptionHelper.m4673b(e);
            }
        }
        Throwable th = this.f35629b;
        if (th == null) {
            return this.f35628a;
        }
        throw ExceptionHelper.m4673b(th);
    }
}
