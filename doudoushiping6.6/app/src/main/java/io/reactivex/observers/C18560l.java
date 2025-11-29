package io.reactivex.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.C18519a;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p470e.C17793a;

/* renamed from: io.reactivex.observers.l */
/* loaded from: classes.dex */
public final class C18560l<T> implements AbstractC17742ag<T>, AbstractC17789b {

    /* renamed from: c */
    static final int f59044c = 4;

    /* renamed from: a */
    final AbstractC17742ag<? super T> f59045a;

    /* renamed from: b */
    final boolean f59046b;

    /* renamed from: d */
    AbstractC17789b f59047d;

    /* renamed from: e */
    boolean f59048e;

    /* renamed from: f */
    C18519a<Object> f59049f;

    /* renamed from: g */
    volatile boolean f59050g;

    public C18560l(@AbstractC17758e AbstractC17742ag<? super T> agVar) {
        this(agVar, false);
    }

    public C18560l(@AbstractC17758e AbstractC17742ag<? super T> agVar, boolean z) {
        this.f59045a = agVar;
        this.f59046b = z;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(@AbstractC17758e AbstractC17789b bVar) {
        if (DisposableHelper.validate(this.f59047d, bVar)) {
            this.f59047d = bVar;
            this.f59045a.onSubscribe(this);
        }
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public void dispose() {
        this.f59047d.dispose();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public boolean isDisposed() {
        return this.f59047d.isDisposed();
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(@AbstractC17758e T t) {
        if (!this.f59050g) {
            if (t == null) {
                this.f59047d.dispose();
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            synchronized (this) {
                if (!this.f59050g) {
                    if (this.f59048e) {
                        C18519a<Object> aVar = this.f59049f;
                        if (aVar == null) {
                            aVar = new C18519a<>(4);
                            this.f59049f = aVar;
                        }
                        aVar.m16582a((C18519a<Object>) NotificationLite.next(t));
                        return;
                    }
                    this.f59048e = true;
                    this.f59045a.onNext(t);
                    m15941a();
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(@AbstractC17758e Throwable th) {
        if (this.f59050g) {
            C17793a.m17090a(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f59050g) {
                if (this.f59048e) {
                    this.f59050g = true;
                    C18519a<Object> aVar = this.f59049f;
                    if (aVar == null) {
                        aVar = new C18519a<>(4);
                        this.f59049f = aVar;
                    }
                    Object error = NotificationLite.error(th);
                    if (this.f59046b) {
                        aVar.m16582a((C18519a<Object>) error);
                    } else {
                        aVar.m16579b(error);
                    }
                    return;
                }
                this.f59050g = true;
                this.f59048e = true;
                z = false;
            }
            if (z) {
                C17793a.m17090a(th);
            } else {
                this.f59045a.onError(th);
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        if (!this.f59050g) {
            synchronized (this) {
                if (!this.f59050g) {
                    if (this.f59048e) {
                        C18519a<Object> aVar = this.f59049f;
                        if (aVar == null) {
                            aVar = new C18519a<>(4);
                            this.f59049f = aVar;
                        }
                        aVar.m16582a((C18519a<Object>) NotificationLite.complete());
                        return;
                    }
                    this.f59050g = true;
                    this.f59048e = true;
                    this.f59045a.onComplete();
                }
            }
        }
    }

    /* renamed from: a */
    void m15941a() {
        C18519a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f59049f;
                if (aVar == null) {
                    this.f59048e = false;
                    return;
                }
                this.f59049f = null;
            }
        } while (!aVar.m16584a((AbstractC17742ag<? super T>) this.f59045a));
    }
}
