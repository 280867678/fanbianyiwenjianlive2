package io.reactivex.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18519a;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.subscribers.e */
/* loaded from: classes.dex */
public final class C18583e<T> implements AbstractC18541o<T>, AbstractC20361d {

    /* renamed from: c */
    static final int f59203c = 4;

    /* renamed from: a */
    final AbstractC20360c<? super T> f59204a;

    /* renamed from: b */
    final boolean f59205b;

    /* renamed from: d */
    AbstractC20361d f59206d;

    /* renamed from: e */
    boolean f59207e;

    /* renamed from: f */
    C18519a<Object> f59208f;

    /* renamed from: g */
    volatile boolean f59209g;

    public C18583e(AbstractC20360c<? super T> cVar) {
        this(cVar, false);
    }

    public C18583e(AbstractC20360c<? super T> cVar, boolean z) {
        this.f59204a = cVar;
        this.f59205b = z;
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.validate(this.f59206d, dVar)) {
            this.f59206d = dVar;
            this.f59204a.onSubscribe(this);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        if (!this.f59209g) {
            if (t == null) {
                this.f59206d.cancel();
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            synchronized (this) {
                if (!this.f59209g) {
                    if (this.f59207e) {
                        C18519a<Object> aVar = this.f59208f;
                        if (aVar == null) {
                            aVar = new C18519a<>(4);
                            this.f59208f = aVar;
                        }
                        aVar.m16582a((C18519a<Object>) NotificationLite.next(t));
                        return;
                    }
                    this.f59207e = true;
                    this.f59204a.onNext(t);
                    m15541a();
                }
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        if (this.f59209g) {
            C17793a.m17090a(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f59209g) {
                if (this.f59207e) {
                    this.f59209g = true;
                    C18519a<Object> aVar = this.f59208f;
                    if (aVar == null) {
                        aVar = new C18519a<>(4);
                        this.f59208f = aVar;
                    }
                    Object error = NotificationLite.error(th);
                    if (this.f59205b) {
                        aVar.m16582a((C18519a<Object>) error);
                    } else {
                        aVar.m16579b(error);
                    }
                    return;
                }
                this.f59209g = true;
                this.f59207e = true;
                z = false;
            }
            if (z) {
                C17793a.m17090a(th);
            } else {
                this.f59204a.onError(th);
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        if (!this.f59209g) {
            synchronized (this) {
                if (!this.f59209g) {
                    if (this.f59207e) {
                        C18519a<Object> aVar = this.f59208f;
                        if (aVar == null) {
                            aVar = new C18519a<>(4);
                            this.f59208f = aVar;
                        }
                        aVar.m16582a((C18519a<Object>) NotificationLite.complete());
                        return;
                    }
                    this.f59209g = true;
                    this.f59207e = true;
                    this.f59204a.onComplete();
                }
            }
        }
    }

    /* renamed from: a */
    void m15541a() {
        C18519a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f59208f;
                if (aVar == null) {
                    this.f59207e = false;
                    return;
                }
                this.f59208f = null;
            }
        } while (!aVar.m16580a((AbstractC20360c<? super T>) this.f59204a));
    }

    @Override // org.p551b.AbstractC20361d
    public void request(long j) {
        this.f59206d.request(j);
    }

    @Override // org.p551b.AbstractC20361d
    public void cancel() {
        this.f59206d.cancel();
    }
}
