package io.reactivex.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.subscribers.d */
/* loaded from: classes3.dex */
public final class C18582d<T> implements AbstractC18541o<T>, AbstractC20361d {

    /* renamed from: a */
    final AbstractC20360c<? super T> f59200a;

    /* renamed from: b */
    AbstractC20361d f59201b;

    /* renamed from: c */
    boolean f59202c;

    public C18582d(AbstractC20360c<? super T> cVar) {
        this.f59200a = cVar;
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.validate(this.f59201b, dVar)) {
            this.f59201b = dVar;
            try {
                this.f59200a.onSubscribe(this);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f59202c = true;
                try {
                    dVar.cancel();
                    C17793a.m17090a(th);
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    C17793a.m17090a(new CompositeException(th, th2));
                }
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        if (!this.f59202c) {
            if (this.f59201b == null) {
                m15543a();
            } else if (t == null) {
                NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                try {
                    this.f59201b.cancel();
                    onError(nullPointerException);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    onError(new CompositeException(nullPointerException, th));
                }
            } else {
                try {
                    this.f59200a.onNext(t);
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    try {
                        this.f59201b.cancel();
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
    void m15543a() {
        this.f59202c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f59200a.onSubscribe(EmptySubscription.INSTANCE);
            try {
                this.f59200a.onError(nullPointerException);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            C17797a.m17024b(th2);
            C17793a.m17090a(new CompositeException(nullPointerException, th2));
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        if (this.f59202c) {
            C17793a.m17090a(th);
            return;
        }
        this.f59202c = true;
        if (this.f59201b == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.f59200a.onSubscribe(EmptySubscription.INSTANCE);
                try {
                    this.f59200a.onError(new CompositeException(th, nullPointerException));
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
                this.f59200a.onError(th);
            } catch (Throwable th4) {
                C17797a.m17024b(th4);
                C17793a.m17090a(new CompositeException(th, th4));
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        if (!this.f59202c) {
            this.f59202c = true;
            if (this.f59201b == null) {
                m15542b();
                return;
            }
            try {
                this.f59200a.onComplete();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
        }
    }

    /* renamed from: b */
    void m15542b() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f59200a.onSubscribe(EmptySubscription.INSTANCE);
            try {
                this.f59200a.onError(nullPointerException);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            C17797a.m17024b(th2);
            C17793a.m17090a(new CompositeException(nullPointerException, th2));
        }
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        try {
            this.f59201b.request(j);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            try {
                this.f59201b.cancel();
                C17793a.m17090a(th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                C17793a.m17090a(new CompositeException(th, th2));
            }
        }
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        try {
            this.f59201b.cancel();
        } catch (Throwable th) {
            C17797a.m17024b(th);
            C17793a.m17090a(th);
        }
    }
}
