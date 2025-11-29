package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Notification;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;

/* loaded from: classes2.dex */
public final class FlowableMaterialize<T> extends AbstractFlowableWithUpstream<T, Notification<T>> {
    public FlowableMaterialize(Flowable<T> flowable) {
        super(flowable);
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super Notification<T>> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new MaterializeSubscriber(subscriber));
    }

    /* loaded from: classes2.dex */
    static final class MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, Notification<T>> {
        public MaterializeSubscriber(Subscriber<? super Notification<T>> subscriber) {
            super(subscriber);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f39777d++;
            this.f39774a.mo291a((Subscriber<? super R>) Notification.m5721a(t));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            m4724d(Notification.m5722a());
        }

        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
        /* renamed from: e */
        public /* bridge */ /* synthetic */ void mo4723e(Object obj) {
            m5387a((Notification) ((Notification) obj));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            m4724d(Notification.m5720a(th));
        }

        /* renamed from: a */
        public void m5387a(Notification<T> notification) {
            if (notification.m5716e()) {
                RxJavaPlugins.m4582b(notification.m5719b());
            }
        }
    }
}
