package io.reactivex.internal.observers;

import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.util.C18522c;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: io.reactivex.internal.observers.f */
/* loaded from: classes.dex */
public final class C17878f<T> extends CountDownLatch implements AbstractC17751al<T>, AbstractC17785d, AbstractC18584t<T> {

    /* renamed from: a */
    T f56518a;

    /* renamed from: b */
    Throwable f56519b;

    /* renamed from: c */
    AbstractC17789b f56520c;

    /* renamed from: d */
    volatile boolean f56521d;

    public C17878f() {
        super(1);
    }

    /* renamed from: a */
    void m16923a() {
        this.f56521d = true;
        AbstractC17789b bVar = this.f56520c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC17751al
    public void onSubscribe(AbstractC17789b bVar) {
        this.f56520c = bVar;
        if (this.f56521d) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC17751al
    public void onSuccess(T t) {
        this.f56518a = t;
        countDown();
    }

    @Override // io.reactivex.AbstractC17751al
    public void onError(Throwable th) {
        this.f56519b = th;
        countDown();
    }

    @Override // io.reactivex.AbstractC17785d
    public void onComplete() {
        countDown();
    }

    /* renamed from: b */
    public T m16920b() {
        if (getCount() != 0) {
            try {
                C18522c.m16572a();
                await();
            } catch (InterruptedException e) {
                m16923a();
                throw ExceptionHelper.m16589a(e);
            }
        }
        Throwable th = this.f56519b;
        if (th == null) {
            return this.f56518a;
        }
        throw ExceptionHelper.m16589a(th);
    }

    /* renamed from: a */
    public T m16921a(T t) {
        if (getCount() != 0) {
            try {
                C18522c.m16572a();
                await();
            } catch (InterruptedException e) {
                m16923a();
                throw ExceptionHelper.m16589a(e);
            }
        }
        Throwable th = this.f56519b;
        if (th == null) {
            T t2 = this.f56518a;
            return t2 != null ? t2 : t;
        }
        throw ExceptionHelper.m16589a(th);
    }

    /* renamed from: c */
    public Throwable m16918c() {
        if (getCount() != 0) {
            try {
                C18522c.m16572a();
                await();
            } catch (InterruptedException e) {
                m16923a();
                return e;
            }
        }
        return this.f56519b;
    }

    /* renamed from: a */
    public Throwable m16922a(long j, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                C18522c.m16572a();
                if (!await(j, timeUnit)) {
                    m16923a();
                    throw ExceptionHelper.m16589a(new TimeoutException());
                }
            } catch (InterruptedException e) {
                m16923a();
                throw ExceptionHelper.m16589a(e);
            }
        }
        return this.f56519b;
    }

    /* renamed from: b */
    public boolean m16919b(long j, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                C18522c.m16572a();
                if (!await(j, timeUnit)) {
                    m16923a();
                    return false;
                }
            } catch (InterruptedException e) {
                m16923a();
                throw ExceptionHelper.m16589a(e);
            }
        }
        Throwable th = this.f56519b;
        if (th == null) {
            return true;
        }
        throw ExceptionHelper.m16589a(th);
    }
}
