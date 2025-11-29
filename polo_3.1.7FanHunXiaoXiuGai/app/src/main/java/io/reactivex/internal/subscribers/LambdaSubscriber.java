package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.p484b0.p486b.Functions;
import io1.reactivex.p499d0.LambdaConsumerIntrospection;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;
import io1.reactivex.p508z.Exceptions;
import org1.p534b.AbstractC6273c;

/* loaded from: classes2.dex */
public final class LambdaSubscriber<T> extends AtomicReference<AbstractC6273c> implements FlowableSubscriber<T>, AbstractC6273c, Disposable, LambdaConsumerIntrospection {
    public static final long serialVersionUID = -7251123623727029452L;
    public final Action onComplete;
    public final Consumer<? super Throwable> onError;
    public final Consumer<? super T> onNext;
    public final Consumer<? super AbstractC6273c> onSubscribe;

    public LambdaSubscriber(Consumer<? super T> eVar, Consumer<? super Throwable> eVar2, Action aVar, Consumer<? super AbstractC6273c> eVar3) {
        this.onNext = eVar;
        this.onError = eVar2;
        this.onComplete = aVar;
        this.onSubscribe = eVar3;
    }

    @Override // p522h.p534b.AbstractC6273c
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // p481f.p482a.p507y.Disposable
    public void dispose() {
        cancel();
    }

    public boolean hasCustomOnError() {
        return this.onError != Functions.f20530e;
    }

    @Override // p481f.p482a.p507y.Disposable
    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // p522h.p534b.Subscriber
    public void onComplete() {
        AbstractC6273c cVar = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (cVar != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                Exceptions.m440b(th);
                RxJavaPlugins.m586b(th);
            }
        }
    }

    @Override // p522h.p534b.Subscriber
    public void onError(Throwable th) {
        AbstractC6273c cVar = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (cVar != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                Exceptions.m440b(th2);
                RxJavaPlugins.m586b(new CompositeException(th, th2));
            }
        } else {
            RxJavaPlugins.m586b(th);
        }
    }

    @Override // p522h.p534b.Subscriber
    public void onNext(T t) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                Exceptions.m440b(th);
                get().cancel();
                onError(th);
            }
        }
    }

    @Override // p481f.p482a.FlowableSubscriber, p522h.p534b.Subscriber
    public void onSubscribe(AbstractC6273c cVar) {
        if (SubscriptionHelper.setOnce(this, cVar)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                Exceptions.m440b(th);
                cVar.cancel();
                onError(th);
            }
        }
    }

    @Override // p522h.p534b.AbstractC6273c
    public void request(long j) {
        get().request(j);
    }
}
