package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class SafeSubscriber<T> implements FlowableSubscriber<T>, Subscription {

    /* renamed from: a */
    public final Subscriber<? super T> f40126a;

    /* renamed from: b */
    public Subscription f40127b;

    /* renamed from: c */
    public boolean f40128c;

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        if (SubscriptionHelper.m4704a(this.f40127b, subscription)) {
            this.f40127b = subscription;
            try {
                this.f40126a.mo289a((Subscription) this);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f40128c = true;
                try {
                    subscription.cancel();
                    RxJavaPlugins.m4582b(th);
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    RxJavaPlugins.m4582b(new CompositeException(th, th2));
                }
            }
        }
    }

    /* renamed from: b */
    public void m4453b() {
        this.f40128c = true;
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f40126a.mo289a((Subscription) EmptySubscription.INSTANCE);
            try {
                this.f40126a.mo290a((Throwable) nullPointerException);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            RxJavaPlugins.m4582b(new CompositeException(nullPointerException, th2));
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        if (!this.f40128c) {
            this.f40128c = true;
            if (this.f40127b == null) {
                m4454a();
                return;
            }
            try {
                this.f40126a.mo288c();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        try {
            this.f40127b.cancel();
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            RxJavaPlugins.m4582b(th);
        }
    }

    @Override // org.reactivestreams.Subscription
    /* renamed from: c */
    public void mo287c(long j) {
        try {
            this.f40127b.mo287c(j);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            try {
                this.f40127b.cancel();
                RxJavaPlugins.m4582b(th);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                RxJavaPlugins.m4582b(new CompositeException(th, th2));
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        if (!this.f40128c) {
            if (this.f40127b == null) {
                m4453b();
            } else if (t == null) {
                NullPointerException nullPointerException = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                try {
                    this.f40127b.cancel();
                    mo290a((Throwable) nullPointerException);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    mo290a((Throwable) new CompositeException(nullPointerException, th));
                }
            } else {
                try {
                    this.f40126a.mo291a((Subscriber<? super T>) t);
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    try {
                        this.f40127b.cancel();
                        mo290a(th2);
                    } catch (Throwable th3) {
                        Exceptions.m5628b(th3);
                        mo290a((Throwable) new CompositeException(th2, th3));
                    }
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        if (this.f40128c) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f40128c = true;
        if (this.f40127b == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.f40126a.mo289a((Subscription) EmptySubscription.INSTANCE);
                try {
                    this.f40126a.mo290a((Throwable) new CompositeException(th, nullPointerException));
                } catch (Throwable th2) {
                    Exceptions.m5628b(th2);
                    RxJavaPlugins.m4582b(new CompositeException(th, nullPointerException, th2));
                }
            } catch (Throwable th3) {
                Exceptions.m5628b(th3);
                RxJavaPlugins.m4582b(new CompositeException(th, nullPointerException, th3));
            }
        } else {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            try {
                this.f40126a.mo290a(th);
            } catch (Throwable th4) {
                Exceptions.m5628b(th4);
                RxJavaPlugins.m4582b(new CompositeException(th, th4));
            }
        }
    }

    /* renamed from: a */
    public void m4454a() {
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.f40126a.mo289a((Subscription) EmptySubscription.INSTANCE);
            try {
                this.f40126a.mo290a((Throwable) nullPointerException);
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(new CompositeException(nullPointerException, th));
            }
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            RxJavaPlugins.m4582b(new CompositeException(nullPointerException, th2));
        }
    }
}
