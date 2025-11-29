package io.reactivex.processors;

import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.util.C18519a;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.reactivex.processors.b */
/* loaded from: classes.dex */
public final class C18570b<T> extends AbstractC18569a<T> {

    /* renamed from: b */
    final AbstractC18569a<T> f59121b;

    /* renamed from: c */
    boolean f59122c;

    /* renamed from: d */
    C18519a<Object> f59123d;

    /* renamed from: e */
    volatile boolean f59124e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C18570b(AbstractC18569a<T> aVar) {
        this.f59121b = aVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f59121b.subscribe(cVar);
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        boolean z = true;
        if (!this.f59124e) {
            synchronized (this) {
                if (!this.f59124e) {
                    if (this.f59122c) {
                        C18519a<Object> aVar = this.f59123d;
                        if (aVar == null) {
                            aVar = new C18519a<>(4);
                            this.f59123d = aVar;
                        }
                        aVar.m16582a((C18519a<Object>) NotificationLite.subscription(dVar));
                        return;
                    }
                    this.f59122c = true;
                    z = false;
                }
            }
        }
        if (z) {
            dVar.cancel();
            return;
        }
        this.f59121b.onSubscribe(dVar);
        m15817T();
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        if (!this.f59124e) {
            synchronized (this) {
                if (!this.f59124e) {
                    if (this.f59122c) {
                        C18519a<Object> aVar = this.f59123d;
                        if (aVar == null) {
                            aVar = new C18519a<>(4);
                            this.f59123d = aVar;
                        }
                        aVar.m16582a((C18519a<Object>) NotificationLite.next(t));
                        return;
                    }
                    this.f59122c = true;
                    this.f59121b.onNext(t);
                    m15817T();
                }
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        boolean z;
        if (this.f59124e) {
            C17793a.m17090a(th);
            return;
        }
        synchronized (this) {
            if (this.f59124e) {
                z = true;
            } else {
                this.f59124e = true;
                if (this.f59122c) {
                    C18519a<Object> aVar = this.f59123d;
                    if (aVar == null) {
                        aVar = new C18519a<>(4);
                        this.f59123d = aVar;
                    }
                    aVar.m16579b(NotificationLite.error(th));
                    return;
                }
                z = false;
                this.f59122c = true;
            }
            if (z) {
                C17793a.m17090a(th);
            } else {
                this.f59121b.onError(th);
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        if (!this.f59124e) {
            synchronized (this) {
                if (!this.f59124e) {
                    this.f59124e = true;
                    if (this.f59122c) {
                        C18519a<Object> aVar = this.f59123d;
                        if (aVar == null) {
                            aVar = new C18519a<>(4);
                            this.f59123d = aVar;
                        }
                        aVar.m16582a((C18519a<Object>) NotificationLite.complete());
                        return;
                    }
                    this.f59122c = true;
                    this.f59121b.onComplete();
                }
            }
        }
    }

    /* renamed from: T */
    void m15817T() {
        C18519a<Object> aVar;
        while (true) {
            synchronized (this) {
                aVar = this.f59123d;
                if (aVar == null) {
                    this.f59122c = false;
                    return;
                }
                this.f59123d = null;
            }
            aVar.m16580a((AbstractC20360c) this.f59121b);
        }
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: U */
    public boolean mo15816U() {
        return this.f59121b.mo15816U();
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: V */
    public boolean mo15815V() {
        return this.f59121b.mo15815V();
    }

    @Override // io.reactivex.processors.AbstractC18569a
    @AbstractC17759f
    /* renamed from: X */
    public Throwable mo15813X() {
        return this.f59121b.mo15813X();
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: W */
    public boolean mo15814W() {
        return this.f59121b.mo15814W();
    }
}
