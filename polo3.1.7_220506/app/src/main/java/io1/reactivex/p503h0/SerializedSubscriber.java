package io1.reactivex.p503h0;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.p484b0.p497i.AppendOnlyLinkedArrayList;
import io1.reactivex.plugins.RxJavaPlugins;
import org1.p534b.AbstractC6273c;
import org1.p534b.Subscriber;

/* renamed from: f.a.h0.a */
/* loaded from: classes2.dex */
public final class SerializedSubscriber<T> implements FlowableSubscriber<T>, AbstractC6273c {

    /* renamed from: b */
    public final Subscriber<? super T> f20826b;

    /* renamed from: c */
    public final boolean f20827c;

    /* renamed from: d */
    public AbstractC6273c f20828d;

    /* renamed from: e */
    public boolean f20829e;

    /* renamed from: f */
    public AppendOnlyLinkedArrayList<Object> f20830f;

    /* renamed from: g */
    public volatile boolean f20831g;

    public SerializedSubscriber(Subscriber<? super T> bVar) {
        this(bVar, false);
    }

    /* renamed from: a */
    public void m536a() {
        AppendOnlyLinkedArrayList<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f20830f;
                if (aVar == null) {
                    this.f20829e = false;
                    return;
                }
                this.f20830f = null;
            }
        } while (!aVar.m631a((Subscriber<? super T>) this.f20826b));
    }

    @Override // p522h.p534b.AbstractC6273c
    public void cancel() {
        this.f20828d.cancel();
    }

    @Override // p522h.p534b.Subscriber
    public void onComplete() {
        if (!this.f20831g) {
            synchronized (this) {
                if (!this.f20831g) {
                    if (this.f20829e) {
                        AppendOnlyLinkedArrayList<Object> aVar = this.f20830f;
                        if (aVar == null) {
                            aVar = new AppendOnlyLinkedArrayList<>(4);
                            this.f20830f = aVar;
                        }
                        aVar.m630a((AppendOnlyLinkedArrayList<Object>) NotificationLite.complete());
                        return;
                    }
                    this.f20831g = true;
                    this.f20829e = true;
                    this.f20826b.onComplete();
                }
            }
        }
    }

    @Override // p522h.p534b.Subscriber
    public void onError(Throwable th) {
        if (this.f20831g) {
            RxJavaPlugins.m586b(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f20831g) {
                if (this.f20829e) {
                    this.f20831g = true;
                    AppendOnlyLinkedArrayList<Object> aVar = this.f20830f;
                    if (aVar == null) {
                        aVar = new AppendOnlyLinkedArrayList<>(4);
                        this.f20830f = aVar;
                    }
                    Object error = NotificationLite.error(th);
                    if (this.f20827c) {
                        aVar.m630a((AppendOnlyLinkedArrayList<Object>) error);
                    } else {
                        aVar.m629b(error);
                    }
                    return;
                }
                this.f20831g = true;
                this.f20829e = true;
                z = false;
            }
            if (z) {
                RxJavaPlugins.m586b(th);
            } else {
                this.f20826b.onError(th);
            }
        }
    }

    @Override // p522h.p534b.Subscriber
    public void onNext(T t) {
        if (!this.f20831g) {
            if (t == null) {
                this.f20828d.cancel();
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            synchronized (this) {
                if (!this.f20831g) {
                    if (this.f20829e) {
                        AppendOnlyLinkedArrayList<Object> aVar = this.f20830f;
                        if (aVar == null) {
                            aVar = new AppendOnlyLinkedArrayList<>(4);
                            this.f20830f = aVar;
                        }
                        aVar.m630a((AppendOnlyLinkedArrayList<Object>) NotificationLite.next(t));
                        return;
                    }
                    this.f20829e = true;
                    this.f20826b.onNext(t);
                    m536a();
                }
            }
        }
    }

    @Override // p481f.p482a.FlowableSubscriber, p522h.p534b.Subscriber
    public void onSubscribe(AbstractC6273c cVar) {
        if (SubscriptionHelper.validate(this.f20828d, cVar)) {
            this.f20828d = cVar;
            this.f20826b.onSubscribe(this);
        }
    }

    @Override // p522h.p534b.AbstractC6273c
    public void request(long j) {
        this.f20828d.request(j);
    }

    public SerializedSubscriber(Subscriber<? super T> bVar, boolean z) {
        this.f20826b = bVar;
        this.f20827c = z;
    }
}
