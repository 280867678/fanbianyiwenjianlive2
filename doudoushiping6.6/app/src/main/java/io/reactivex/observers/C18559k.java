package io.reactivex.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.observers.k */
/* loaded from: classes3.dex */
public final class C18559k<T> implements AbstractC17742ag<T>, AbstractC17789b {

    /* renamed from: a */
    final AbstractC17742ag<? super T> f59041a;

    /* renamed from: b */
    AbstractC17789b f59042b;

    /* renamed from: c */
    boolean f59043c;

    public C18559k(@AbstractC17758e AbstractC17742ag<? super T> agVar) {
        this.f59041a = agVar;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(@AbstractC17758e AbstractC17789b bVar) {
        if (DisposableHelper.validate(this.f59042b, bVar)) {
            this.f59042b = bVar;
            try {
                this.f59041a.onSubscribe(this);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f59043c = true;
                try {
                    bVar.dispose();
                    C17793a.m17090a(th);
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    C17793a.m17090a(new CompositeException(th, th2));
                }
            }
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        this.f59042b.dispose();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.f59042b.isDisposed();
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(@AbstractC17758e T t) {
        if (!this.f59043c) {
            if (this.f59042b == null) {
                m15943a();
            } else if (t == null) {
                NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                try {
                    this.f59042b.dispose();
                    onError(nullPointerException);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    onError(new CompositeException(nullPointerException, th));
                }
            } else {
                try {
                    this.f59041a.onNext(t);
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    try {
                        this.f59042b.dispose();
                        onError(th2);
                    } catch (Throwable th3) {
                        C17797a.m17024b(th3);
                        onError(new CompositeException(th2, th3));
                    }
                }
            }
        }
    }

    /* renamed from: a */
    void m15943a() {
        this.f59043c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f59041a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f59041a.onError(nullPointerException);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            C17797a.m17024b(th2);
            C17793a.m17090a(new CompositeException(nullPointerException, th2));
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(@AbstractC17758e Throwable th) {
        if (this.f59043c) {
            C17793a.m17090a(th);
            return;
        }
        this.f59043c = true;
        if (this.f59042b == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.f59041a.onSubscribe(EmptyDisposable.INSTANCE);
                try {
                    this.f59041a.onError(new CompositeException(th, nullPointerException));
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    C17793a.m17090a(new CompositeException(th, nullPointerException, th2));
                }
            } catch (Throwable th3) {
                C17797a.m17024b(th3);
                C17793a.m17090a(new CompositeException(th, nullPointerException, th3));
            }
        } else {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f59041a.onError(th);
            } catch (Throwable th4) {
                C17797a.m17024b(th4);
                C17793a.m17090a(new CompositeException(th, th4));
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        if (!this.f59043c) {
            this.f59043c = true;
            if (this.f59042b == null) {
                m15942b();
                return;
            }
            try {
                this.f59041a.onComplete();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
        }
    }

    /* renamed from: b */
    void m15942b() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f59041a.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.f59041a.onError(nullPointerException);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            C17797a.m17024b(th2);
            C17793a.m17090a(new CompositeException(nullPointerException, th2));
        }
    }
}
