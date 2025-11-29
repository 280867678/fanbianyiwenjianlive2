package io1.reactivex.p484b0.p489e.p491b;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io1.reactivex.Flowable;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.LongConsumer;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.p508z.Exceptions;
import org1.p534b.AbstractC6273c;
import org1.p534b.Subscriber;

/* renamed from: f.a.b0.e.b.d */
/* loaded from: classes2.dex */
public final class FlowableDoOnLifecycle<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: d */
    public final Consumer<? super AbstractC6273c> f20576d;

    /* renamed from: e */
    public final LongConsumer f20577e;

    /* renamed from: f */
    public final Action f20578f;

    /* compiled from: FlowableDoOnLifecycle.java */
    /* renamed from: f.a.b0.e.b.d$a */
    /* loaded from: classes2.dex */
    public static final class C6166a<T> implements FlowableSubscriber<T>, AbstractC6273c {

        /* renamed from: b */
        public final Subscriber<? super T> f20579b;

        /* renamed from: c */
        public final Consumer<? super AbstractC6273c> f20580c;

        /* renamed from: d */
        public final LongConsumer f20581d;

        /* renamed from: e */
        public final Action f20582e;

        /* renamed from: f */
        public AbstractC6273c f20583f;

        public C6166a(Subscriber<? super T> bVar, Consumer<? super AbstractC6273c> eVar, LongConsumer iVar, Action aVar) {
            this.f20579b = bVar;
            this.f20580c = eVar;
            this.f20582e = aVar;
            this.f20581d = iVar;
        }

        @Override // p522h.p534b.AbstractC6273c
        public void cancel() {
            AbstractC6273c cVar = this.f20583f;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (cVar != subscriptionHelper) {
                this.f20583f = subscriptionHelper;
                try {
                    this.f20582e.run();
                } catch (Throwable th) {
                    Exceptions.m440b(th);
                    RxJavaPlugins.m586b(th);
                }
                cVar.cancel();
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onComplete() {
            if (this.f20583f != SubscriptionHelper.CANCELLED) {
                this.f20579b.onComplete();
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onError(Throwable th) {
            if (this.f20583f != SubscriptionHelper.CANCELLED) {
                this.f20579b.onError(th);
            } else {
                RxJavaPlugins.m586b(th);
            }
        }

        @Override // p522h.p534b.Subscriber
        public void onNext(T t) {
            this.f20579b.onNext(t);
        }

        @Override // p481f.p482a.FlowableSubscriber, p522h.p534b.Subscriber
        public void onSubscribe(AbstractC6273c cVar) {
            try {
                this.f20580c.accept(cVar);
                if (SubscriptionHelper.validate(this.f20583f, cVar)) {
                    this.f20583f = cVar;
                    this.f20579b.onSubscribe(this);
                }
            } catch (Throwable th) {
                Exceptions.m440b(th);
                cVar.cancel();
                this.f20583f = SubscriptionHelper.CANCELLED;
                EmptySubscription.error(th, this.f20579b);
            }
        }

        @Override // p522h.p534b.AbstractC6273c
        public void request(long j) {
            try {
                this.f20581d.mo702a(j);
            } catch (Throwable th) {
                Exceptions.m440b(th);
                RxJavaPlugins.m586b(th);
            }
            this.f20583f.request(j);
        }
    }

    public FlowableDoOnLifecycle(Flowable<T> fVar, Consumer<? super AbstractC6273c> eVar, LongConsumer iVar, Action aVar) {
        super(fVar);
        this.f20576d = eVar;
        this.f20577e = iVar;
        this.f20578f = aVar;
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super T> bVar) {
        this.f20548c.m564a((FlowableSubscriber) new C6166a(bVar, this.f20576d, this.f20577e, this.f20578f));
    }
}
