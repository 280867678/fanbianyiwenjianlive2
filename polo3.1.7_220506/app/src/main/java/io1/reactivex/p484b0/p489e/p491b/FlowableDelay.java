package io1.reactivex.p484b0.p489e.p491b;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.Flowable;
import io1.reactivex.FlowableSubscriber;
import io1.reactivex.p503h0.SerializedSubscriber;
import org1.p534b.AbstractC6273c;
import org1.p534b.Subscriber;

/* renamed from: f.a.b0.e.b.b */
/* loaded from: classes2.dex */
public final class FlowableDelay<T> extends AbstractFlowableWithUpstream<T, T> {

    /* renamed from: d */
    public final long f20549d;

    /* renamed from: e */
    public final TimeUnit f20550e;

    /* renamed from: f */
    public final AbstractC6211s f20551f;

    /* renamed from: g */
    public final boolean f20552g;

    /* compiled from: FlowableDelay.java */
    /* renamed from: f.a.b0.e.b.b$a */
    /* loaded from: classes2.dex */
    public static final class C6160a<T> implements FlowableSubscriber<T>, AbstractC6273c {

        /* renamed from: b */
        public final Subscriber<? super T> f20553b;

        /* renamed from: c */
        public final long f20554c;

        /* renamed from: d */
        public final TimeUnit f20555d;

        /* renamed from: e */
        public final AbstractC6211s.AbstractC6214c f20556e;

        /* renamed from: f */
        public final boolean f20557f;

        /* renamed from: g */
        public AbstractC6273c f20558g;

        /* compiled from: FlowableDelay.java */
        /* renamed from: f.a.b0.e.b.b$a$a */
        /* loaded from: classes2.dex */
        public final class RunnableC6161a implements Runnable {
            public RunnableC6161a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C6160a.this.f20553b.onComplete();
                } finally {
                    C6160a.this.f20556e.dispose();
                }
            }
        }

        /* compiled from: FlowableDelay.java */
        /* renamed from: f.a.b0.e.b.b$a$b */
        /* loaded from: classes2.dex */
        public final class RunnableC6162b implements Runnable {

            /* renamed from: b */
            public final Throwable f20560b;

            public RunnableC6162b(Throwable th) {
                this.f20560b = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C6160a.this.f20553b.onError(this.f20560b);
                } finally {
                    C6160a.this.f20556e.dispose();
                }
            }
        }

        /* compiled from: FlowableDelay.java */
        /* renamed from: f.a.b0.e.b.b$a$c */
        /* loaded from: classes2.dex */
        public final class RunnableC6163c implements Runnable {

            /* renamed from: b */
            public final T f20562b;

            public RunnableC6163c(T t) {
                this.f20562b = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                C6160a.this.f20553b.onNext((T) this.f20562b);
            }
        }

        public C6160a(Subscriber<? super T> bVar, long j, TimeUnit timeUnit, AbstractC6211s.AbstractC6214c cVar, boolean z) {
            this.f20553b = bVar;
            this.f20554c = j;
            this.f20555d = timeUnit;
            this.f20556e = cVar;
            this.f20557f = z;
        }

        @Override // p522h.p534b.AbstractC6273c
        public void cancel() {
            this.f20558g.cancel();
            this.f20556e.dispose();
        }

        @Override // p522h.p534b.Subscriber
        public void onComplete() {
            this.f20556e.mo450a(new RunnableC6161a(), this.f20554c, this.f20555d);
        }

        @Override // p522h.p534b.Subscriber
        public void onError(Throwable th) {
            this.f20556e.mo450a(new RunnableC6162b(th), this.f20557f ? this.f20554c : 0L, this.f20555d);
        }

        @Override // p522h.p534b.Subscriber
        public void onNext(T t) {
            this.f20556e.mo450a(new RunnableC6163c(t), this.f20554c, this.f20555d);
        }

        @Override // p481f.p482a.FlowableSubscriber, p522h.p534b.Subscriber
        public void onSubscribe(AbstractC6273c cVar) {
            if (SubscriptionHelper.validate(this.f20558g, cVar)) {
                this.f20558g = cVar;
                this.f20553b.onSubscribe(this);
            }
        }

        @Override // p522h.p534b.AbstractC6273c
        public void request(long j) {
            this.f20558g.request(j);
        }
    }

    public FlowableDelay(Flowable<T> fVar, long j, TimeUnit timeUnit, AbstractC6211s sVar, boolean z) {
        super(fVar);
        this.f20549d = j;
        this.f20550e = timeUnit;
        this.f20551f = sVar;
        this.f20552g = z;
    }

    @Override // p481f.p482a.Flowable
    /* renamed from: b */
    public void mo106b(Subscriber<? super T> bVar) {
        this.f20548c.m564a((FlowableSubscriber) new C6160a(this.f20552g ? bVar : new SerializedSubscriber(bVar), this.f20549d, this.f20550e, this.f20551f.mo452a(), this.f20552g));
    }
}
