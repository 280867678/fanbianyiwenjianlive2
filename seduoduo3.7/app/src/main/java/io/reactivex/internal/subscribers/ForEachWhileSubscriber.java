package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ForEachWhileSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Disposable {

    /* renamed from: a */
    public final Predicate<? super T> f39749a;

    /* renamed from: b */
    public final Consumer<? super Throwable> f39750b;

    /* renamed from: c */
    public final Action f39751c;

    /* renamed from: d */
    public boolean f39752d;

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo289a(Subscription subscription) {
        SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: c */
    public void mo288c() {
        if (!this.f39752d) {
            this.f39752d = true;
            try {
                this.f39751c.run();
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: d */
    public boolean mo123d() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo291a(T t) {
        if (!this.f39752d) {
            try {
                if (!this.f39749a.test(t)) {
                    mo124a();
                    mo288c();
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                mo124a();
                mo290a(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    /* renamed from: a */
    public void mo290a(Throwable th) {
        if (this.f39752d) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        this.f39752d = true;
        try {
            this.f39750b.accept(th);
        } catch (Throwable th2) {
            Exceptions.m5628b(th2);
            RxJavaPlugins.m4582b(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.disposables.Disposable
    /* renamed from: a */
    public void mo124a() {
        SubscriptionHelper.m4709a(this);
    }
}
