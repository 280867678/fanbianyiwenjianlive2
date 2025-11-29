package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableBufferExactBoundary<T, U extends Collection<? super T>, B> extends AbstractFlowableWithUpstream<T, U> {

    /* renamed from: c */
    public final Publisher<B> f35976c;

    /* renamed from: d */
    public final Callable<U> f35977d;

    /* loaded from: classes2.dex */
    static final class BufferBoundarySubscriber<T, U extends Collection<? super T>, B> extends DisposableSubscriber<B> {

        /* renamed from: b */
        public final BufferExactBoundarySubscriber<T, U, B> f35978b;

        public BufferBoundarySubscriber(BufferExactBoundarySubscriber<T, U, B> bufferExactBoundarySubscriber) {
            this.f35978b = bufferExactBoundarySubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(B b) {
            this.f35978b.m5514h();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f35978b.mo288c();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f35978b.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class BufferExactBoundarySubscriber<T, U extends Collection<? super T>, B> extends QueueDrainSubscriber<T, U, U> implements FlowableSubscriber<T>, Subscription, Disposable {

        /* renamed from: h */
        public final Callable<U> f35979h;

        /* renamed from: i */
        public final Publisher<B> f35980i;

        /* renamed from: j */
        public Subscription f35981j;

        /* renamed from: k */
        public Disposable f35982k;

        /* renamed from: l */
        public U f35983l;

        public BufferExactBoundarySubscriber(Subscriber<? super U> subscriber, Callable<U> callable, Publisher<B> publisher) {
            super(subscriber, new MpscLinkedQueue());
            this.f35979h = callable;
            this.f35980i = publisher;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo4637a(Subscriber subscriber, Object obj) {
            return m5515a((Subscriber<? super Subscriber>) subscriber, (Subscriber) ((Collection) obj));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            synchronized (this) {
                U u = this.f35983l;
                if (u != null) {
                    this.f35983l = null;
                    this.f39768d.offer(u);
                    this.f39770f = true;
                    if (m4726f()) {
                        QueueDrainHelper.m4630a((SimplePlainQueue) this.f39768d, (Subscriber) this.f39767c, false, (Disposable) this, (QueueDrain) this);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f39769e) {
                this.f39769e = true;
                this.f35982k.mo124a();
                this.f35981j.cancel();
                if (m4726f()) {
                    this.f39768d.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39769e;
        }

        /* renamed from: h */
        public void m5514h() {
            try {
                U call = this.f35979h.call();
                ObjectHelper.m5573a(call, "The buffer supplied is null");
                U u = call;
                synchronized (this) {
                    U u2 = this.f35983l;
                    if (u2 != null) {
                        this.f35983l = u;
                        m4729a(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                cancel();
                this.f39767c.mo290a(th);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f35981j, subscription)) {
                this.f35981j = subscription;
                try {
                    U call = this.f35979h.call();
                    ObjectHelper.m5573a(call, "The buffer supplied is null");
                    this.f35983l = call;
                    BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(this);
                    this.f35982k = bufferBoundarySubscriber;
                    this.f39767c.mo289a((Subscription) this);
                    if (!this.f39769e) {
                        subscription.mo287c(Long.MAX_VALUE);
                        this.f35980i.mo292a(bufferBoundarySubscriber);
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f39769e = true;
                    subscription.cancel();
                    EmptySubscription.m4718a(th, this.f39767c);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            m4728b(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            synchronized (this) {
                U u = this.f35983l;
                if (u != null) {
                    u.add(t);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            cancel();
            this.f39767c.mo290a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            cancel();
        }

        /* renamed from: a */
        public boolean m5515a(Subscriber<? super U> subscriber, U u) {
            this.f39767c.mo291a((Subscriber<? super V>) u);
            return true;
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super U> subscriber) {
        this.f35855b.m5745a((FlowableSubscriber) new BufferExactBoundarySubscriber(new SerializedSubscriber(subscriber), this.f35977d, this.f35976c));
    }
}
