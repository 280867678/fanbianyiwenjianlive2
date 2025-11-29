package io.reactivex.subjects;

import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.util.C18519a;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p470e.C17793a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.reactivex.subjects.b */
/* loaded from: classes.dex */
public final class C18577b<T> extends AbstractC18578c<T> implements C18519a.AbstractC18520a<Object> {

    /* renamed from: a */
    final AbstractC18578c<T> f59185a;

    /* renamed from: b */
    boolean f59186b;

    /* renamed from: c */
    C18519a<Object> f59187c;

    /* renamed from: d */
    volatile boolean f59188d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C18577b(AbstractC18578c<T> cVar) {
        this.f59185a = cVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f59185a.subscribe(agVar);
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        boolean z = true;
        if (!this.f59188d) {
            synchronized (this) {
                if (!this.f59188d) {
                    if (this.f59186b) {
                        C18519a<Object> aVar = this.f59187c;
                        if (aVar == null) {
                            aVar = new C18519a<>(4);
                            this.f59187c = aVar;
                        }
                        aVar.m16582a((C18519a<Object>) NotificationLite.disposable(bVar));
                        return;
                    }
                    this.f59186b = true;
                    z = false;
                }
            }
        }
        if (z) {
            bVar.dispose();
            return;
        }
        this.f59185a.onSubscribe(bVar);
        m15575a();
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        if (!this.f59188d) {
            synchronized (this) {
                if (!this.f59188d) {
                    if (this.f59186b) {
                        C18519a<Object> aVar = this.f59187c;
                        if (aVar == null) {
                            aVar = new C18519a<>(4);
                            this.f59187c = aVar;
                        }
                        aVar.m16582a((C18519a<Object>) NotificationLite.next(t));
                        return;
                    }
                    this.f59186b = true;
                    this.f59185a.onNext(t);
                    m15575a();
                }
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        boolean z;
        if (this.f59188d) {
            C17793a.m17090a(th);
            return;
        }
        synchronized (this) {
            if (this.f59188d) {
                z = true;
            } else {
                this.f59188d = true;
                if (this.f59186b) {
                    C18519a<Object> aVar = this.f59187c;
                    if (aVar == null) {
                        aVar = new C18519a<>(4);
                        this.f59187c = aVar;
                    }
                    aVar.m16579b(NotificationLite.error(th));
                    return;
                }
                z = false;
                this.f59186b = true;
            }
            if (z) {
                C17793a.m17090a(th);
            } else {
                this.f59185a.onError(th);
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        if (!this.f59188d) {
            synchronized (this) {
                if (!this.f59188d) {
                    this.f59188d = true;
                    if (this.f59186b) {
                        C18519a<Object> aVar = this.f59187c;
                        if (aVar == null) {
                            aVar = new C18519a<>(4);
                            this.f59187c = aVar;
                        }
                        aVar.m16582a((C18519a<Object>) NotificationLite.complete());
                        return;
                    }
                    this.f59186b = true;
                    this.f59185a.onComplete();
                }
            }
        }
    }

    /* renamed from: a */
    void m15575a() {
        C18519a<Object> aVar;
        while (true) {
            synchronized (this) {
                aVar = this.f59187c;
                if (aVar == null) {
                    this.f59186b = false;
                    return;
                }
                this.f59187c = null;
            }
            aVar.m16583a((C18519a.AbstractC18520a<? super Object>) this);
        }
    }

    @Override // io.reactivex.internal.util.C18519a.AbstractC18520a, io.reactivex.p468c.AbstractC17784r
    public boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.f59185a);
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: b */
    public boolean mo15571b() {
        return this.f59185a.mo15571b();
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: c */
    public boolean mo15570c() {
        return this.f59185a.mo15570c();
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    @AbstractC17759f
    /* renamed from: S */
    public Throwable mo15573S() {
        return this.f59185a.mo15573S();
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: R */
    public boolean mo15574R() {
        return this.f59185a.mo15574R();
    }
}
