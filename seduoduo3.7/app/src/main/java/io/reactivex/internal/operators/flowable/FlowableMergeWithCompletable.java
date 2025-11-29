package io.reactivex.internal.operators.flowable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableMergeWithCompletable<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: c */
    public final CompletableSource f36594c;

    /* loaded from: classes2.dex */
    static final class MergeWithSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36595a;

        /* renamed from: b */
        public final AtomicReference<Subscription> f36596b = new AtomicReference<>();

        /* renamed from: c */
        public final OtherObserver f36597c = new OtherObserver(this);

        /* renamed from: d */
        public final AtomicThrowable f36598d = new AtomicThrowable();

        /* renamed from: e */
        public final AtomicLong f36599e = new AtomicLong();

        /* renamed from: f */
        public volatile boolean f36600f;

        /* renamed from: g */
        public volatile boolean f36601g;

        /* loaded from: classes2.dex */
        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver {

            /* renamed from: a */
            public final MergeWithSubscriber<?> f36602a;

            public OtherObserver(MergeWithSubscriber<?> mergeWithSubscriber) {
                this.f36602a = mergeWithSubscriber;
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(Disposable disposable) {
                DisposableHelper.m5613c(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                this.f36602a.m5386b();
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(Throwable th) {
                this.f36602a.m5385b(th);
            }
        }

        public MergeWithSubscriber(Subscriber<? super T> subscriber) {
            this.f36595a = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4707a(this.f36596b, this.f36599e, subscription);
        }

        /* renamed from: b */
        public void m5385b(Throwable th) {
            SubscriptionHelper.m4709a(this.f36596b);
            HalfSerializer.m4668a((Subscriber<?>) this.f36595a, th, (AtomicInteger) this, this.f36598d);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36600f = true;
            if (this.f36601g) {
                HalfSerializer.m4667a(this.f36595a, this, this.f36598d);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this.f36596b);
            DisposableHelper.m5617a(this.f36597c);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            HalfSerializer.m4669a(this.f36595a, t, this, this.f36598d);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            SubscriptionHelper.m4709a(this.f36596b);
            HalfSerializer.m4668a((Subscriber<?>) this.f36595a, th, (AtomicInteger) this, this.f36598d);
        }

        /* renamed from: b */
        public void m5386b() {
            this.f36601g = true;
            if (this.f36600f) {
                HalfSerializer.m4667a(this.f36595a, this, this.f36598d);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            SubscriptionHelper.m4708a(this.f36596b, this.f36599e, j);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        MergeWithSubscriber mergeWithSubscriber = new MergeWithSubscriber(subscriber);
        subscriber.mo289a((Subscription) mergeWithSubscriber);
        this.f35855b.m5745a((FlowableSubscriber) mergeWithSubscriber);
        this.f36594c.mo5750a(mergeWithSubscriber.f36597c);
    }
}
