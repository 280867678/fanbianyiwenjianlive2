package io.reactivex.internal.operators.flowable;

import android.support.v7.widget.RecyclerView;
import f.a.b0.e.b.a;
import f.a.b0.i.d;
import f.a.f;
import f.a.g;
import h.b.b;
import h.b.c;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class FlowableTakeUntil<T, U> extends a<T, T> {

    /* renamed from: d  reason: collision with root package name */
    public final h.b.a<? extends U> f14837d;

    /* loaded from: classes2.dex */
    public static final class TakeUntilMainSubscriber<T> extends AtomicInteger implements g<T>, c {
        public static final long serialVersionUID = -4945480365982832967L;
        public final b<? super T> downstream;
        public final AtomicLong requested = new AtomicLong();
        public final AtomicReference<c> upstream = new AtomicReference<>();
        public final TakeUntilMainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
        public final AtomicThrowable error = new AtomicThrowable();

        /* loaded from: classes2.dex */
        public final class OtherSubscriber extends AtomicReference<c> implements g<Object> {
            public static final long serialVersionUID = -3592821756711087922L;

            public OtherSubscriber() {
            }

            @Override // h.b.b
            public void onComplete() {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.upstream);
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                d.a(takeUntilMainSubscriber.downstream, takeUntilMainSubscriber, takeUntilMainSubscriber.error);
            }

            @Override // h.b.b
            public void onError(Throwable th) {
                SubscriptionHelper.cancel(TakeUntilMainSubscriber.this.upstream);
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                d.a((b<?>) takeUntilMainSubscriber.downstream, th, (AtomicInteger) takeUntilMainSubscriber, takeUntilMainSubscriber.error);
            }

            @Override // h.b.b
            public void onNext(Object obj) {
                SubscriptionHelper.cancel(this);
                onComplete();
            }

            @Override // f.a.g, h.b.b
            public void onSubscribe(c cVar) {
                SubscriptionHelper.setOnce(this, cVar, RecyclerView.FOREVER_NS);
            }
        }

        public TakeUntilMainSubscriber(b<? super T> bVar) {
            this.downstream = bVar;
        }

        @Override // h.b.c
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            SubscriptionHelper.cancel(this.other);
        }

        @Override // h.b.b
        public void onComplete() {
            SubscriptionHelper.cancel(this.other);
            d.a(this.downstream, this, this.error);
        }

        @Override // h.b.b
        public void onError(Throwable th) {
            SubscriptionHelper.cancel(this.other);
            d.a((b<?>) this.downstream, th, (AtomicInteger) this, this.error);
        }

        @Override // h.b.b
        public void onNext(T t) {
            d.a(this.downstream, t, this, this.error);
        }

        @Override // f.a.g, h.b.b
        public void onSubscribe(c cVar) {
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, cVar);
        }

        @Override // h.b.c
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
        }
    }

    public FlowableTakeUntil(f<T> fVar, h.b.a<? extends U> aVar) {
        super(fVar);
        this.f14837d = aVar;
    }

    @Override // f.a.f
    public void b(b<? super T> bVar) {
        TakeUntilMainSubscriber takeUntilMainSubscriber = new TakeUntilMainSubscriber(bVar);
        bVar.onSubscribe(takeUntilMainSubscriber);
        this.f14837d.a(takeUntilMainSubscriber.other);
        this.f14285c.a((g) takeUntilMainSubscriber);
    }
}
