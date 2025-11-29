package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class SerializedSubscriber<T> implements FlowableSubscriber<T>, Subscription {

    /* renamed from: a */
    public final Subscriber<? super T> f40129a;

    /* renamed from: b */
    public final boolean f40130b;

    /* renamed from: c */
    public Subscription f40131c;

    /* renamed from: d */
    public boolean f40132d;

    /* renamed from: e */
    public AppendOnlyLinkedArrayList<Object> f40133e;

    /* renamed from: f */
    public volatile boolean f40134f;

    public SerializedSubscriber(Subscriber<? super T> subscriber) {
        this(subscriber, false);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4704a(this.f40131c, subscription)) {
            this.f40131c = subscription;
            this.f40129a.mo289a((Subscription) this);
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        if (!this.f40134f) {
            synchronized (this) {
                if (!this.f40134f) {
                    if (this.f40132d) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f40133e;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                            this.f40133e = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) NotificationLite.m4654c());
                        return;
                    }
                    this.f40134f = true;
                    this.f40132d = true;
                    this.f40129a.mo288c();
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.f40131c.cancel();
    }

    public SerializedSubscriber(Subscriber<? super T> subscriber, boolean z) {
        this.f40129a = subscriber;
        this.f40130b = z;
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        if (!this.f40134f) {
            if (t == null) {
                this.f40131c.cancel();
                mo290a((Throwable) new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            synchronized (this) {
                if (!this.f40134f) {
                    if (this.f40132d) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f40133e;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                            this.f40133e = appendOnlyLinkedArrayList;
                        }
                        NotificationLite.m4651e(t);
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) t);
                        return;
                    }
                    this.f40132d = true;
                    this.f40129a.mo291a((Subscriber<? super T>) t);
                    m4452a();
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        this.f40131c.mo287c(j);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        if (this.f40134f) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f40134f) {
                if (this.f40132d) {
                    this.f40134f = true;
                    AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f40133e;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                        this.f40133e = appendOnlyLinkedArrayList;
                    }
                    Object a = NotificationLite.m4659a(th);
                    if (this.f40130b) {
                        appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) a);
                    } else {
                        appendOnlyLinkedArrayList.m4697b(a);
                    }
                    return;
                }
                this.f40134f = true;
                this.f40132d = true;
                z = false;
            }
            if (z) {
                RxJavaPlugins.m4582b(th);
            } else {
                this.f40129a.mo290a(th);
            }
        }
    }

    /* renamed from: a */
    public void m4452a() {
        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList;
        do {
            synchronized (this) {
                appendOnlyLinkedArrayList = this.f40133e;
                if (appendOnlyLinkedArrayList == null) {
                    this.f40132d = false;
                    return;
                }
                this.f40133e = null;
            }
        } while (!appendOnlyLinkedArrayList.m4698a((Subscriber<? super T>) this.f40129a));
    }
}
