package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.subscribers.C18583e;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.q */
/* loaded from: classes3.dex */
public final class C18093q<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final long f57399c;

    /* renamed from: d */
    final TimeUnit f57400d;

    /* renamed from: e */
    final AbstractC17743ah f57401e;

    /* renamed from: f */
    final boolean f57402f;

    public C18093q(AbstractC18536j<T> jVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        super(jVar);
        this.f57399c = j;
        this.f57400d = timeUnit;
        this.f57401e = ahVar;
        this.f57402f = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18094a(this.f57402f ? cVar : new C18583e(cVar), this.f57399c, this.f57400d, this.f57401e.mo16608b(), this.f57402f));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.q$a */
    /* loaded from: classes.dex */
    static final class C18094a<T> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57403a;

        /* renamed from: b */
        final long f57404b;

        /* renamed from: c */
        final TimeUnit f57405c;

        /* renamed from: d */
        final AbstractC17743ah.AbstractC17746c f57406d;

        /* renamed from: e */
        final boolean f57407e;

        /* renamed from: f */
        AbstractC20361d f57408f;

        C18094a(AbstractC20360c<? super T> cVar, long j, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar2, boolean z) {
            this.f57403a = cVar;
            this.f57404b = j;
            this.f57405c = timeUnit;
            this.f57406d = cVar2;
            this.f57407e = z;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57408f, dVar)) {
                this.f57408f = dVar;
                this.f57403a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.f57406d.mo16603a(new RunnableC18097c(t), this.f57404b, this.f57405c);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57406d.mo16603a(new RunnableC18096b(th), this.f57407e ? this.f57404b : 0L, this.f57405c);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57406d.mo16603a(new RunnableC18095a(), this.f57404b, this.f57405c);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57408f.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57408f.cancel();
            this.f57406d.dispose();
        }

        /* renamed from: io.reactivex.internal.operators.flowable.q$a$c */
        /* loaded from: classes.dex */
        final class RunnableC18097c implements Runnable {

            /* renamed from: b */
            private final T f57413b;

            RunnableC18097c(T t) {
                this.f57413b = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                C18094a.this.f57403a.onNext((T) this.f57413b);
            }
        }

        /* renamed from: io.reactivex.internal.operators.flowable.q$a$b */
        /* loaded from: classes.dex */
        final class RunnableC18096b implements Runnable {

            /* renamed from: b */
            private final Throwable f57411b;

            RunnableC18096b(Throwable th) {
                this.f57411b = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C18094a.this.f57403a.onError(this.f57411b);
                } finally {
                    C18094a.this.f57406d.dispose();
                }
            }
        }

        /* renamed from: io.reactivex.internal.operators.flowable.q$a$a */
        /* loaded from: classes.dex */
        final class RunnableC18095a implements Runnable {
            RunnableC18095a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    C18094a.this.f57403a.onComplete();
                } finally {
                    C18094a.this.f57406d.dispose();
                }
            }
        }
    }
}
