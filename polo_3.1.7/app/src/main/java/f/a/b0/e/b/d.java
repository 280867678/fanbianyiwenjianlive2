package f.a.b0.e.b;

import f.a.a0.e;
import f.a.a0.i;
import f.a.f;
import f.a.g;
import h.b.b;
import h.b.c;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* compiled from: FlowableDoOnLifecycle.java */
/* loaded from: classes2.dex */
public final class d<T> extends f.a.b0.e.b.a<T, T> {

    /* renamed from: d  reason: collision with root package name */
    public final e<? super c> f14311d;

    /* renamed from: e  reason: collision with root package name */
    public final i f14312e;

    /* renamed from: f  reason: collision with root package name */
    public final f.a.a0.a f14313f;

    /* compiled from: FlowableDoOnLifecycle.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements g<T>, c {

        /* renamed from: b  reason: collision with root package name */
        public final b<? super T> f14314b;

        /* renamed from: c  reason: collision with root package name */
        public final e<? super c> f14315c;

        /* renamed from: d  reason: collision with root package name */
        public final i f14316d;

        /* renamed from: e  reason: collision with root package name */
        public final f.a.a0.a f14317e;

        /* renamed from: f  reason: collision with root package name */
        public c f14318f;

        public a(b<? super T> bVar, e<? super c> eVar, i iVar, f.a.a0.a aVar) {
            this.f14314b = bVar;
            this.f14315c = eVar;
            this.f14317e = aVar;
            this.f14316d = iVar;
        }

        @Override // h.b.c
        public void cancel() {
            c cVar = this.f14318f;
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (cVar != subscriptionHelper) {
                this.f14318f = subscriptionHelper;
                try {
                    this.f14317e.run();
                } catch (Throwable th) {
                    f.a.z.a.b(th);
                    f.a.e0.a.b(th);
                }
                cVar.cancel();
            }
        }

        @Override // h.b.b
        public void onComplete() {
            if (this.f14318f != SubscriptionHelper.CANCELLED) {
                this.f14314b.onComplete();
            }
        }

        @Override // h.b.b
        public void onError(Throwable th) {
            if (this.f14318f != SubscriptionHelper.CANCELLED) {
                this.f14314b.onError(th);
            } else {
                f.a.e0.a.b(th);
            }
        }

        @Override // h.b.b
        public void onNext(T t) {
            this.f14314b.onNext(t);
        }

        @Override // f.a.g, h.b.b
        public void onSubscribe(c cVar) {
            try {
                this.f14315c.accept(cVar);
                if (SubscriptionHelper.validate(this.f14318f, cVar)) {
                    this.f14318f = cVar;
                    this.f14314b.onSubscribe(this);
                }
            } catch (Throwable th) {
                f.a.z.a.b(th);
                cVar.cancel();
                this.f14318f = SubscriptionHelper.CANCELLED;
                EmptySubscription.error(th, this.f14314b);
            }
        }

        @Override // h.b.c
        public void request(long j) {
            try {
                this.f14316d.a(j);
            } catch (Throwable th) {
                f.a.z.a.b(th);
                f.a.e0.a.b(th);
            }
            this.f14318f.request(j);
        }
    }

    public d(f<T> fVar, e<? super c> eVar, i iVar, f.a.a0.a aVar) {
        super(fVar);
        this.f14311d = eVar;
        this.f14312e = iVar;
        this.f14313f = aVar;
    }

    @Override // f.a.f
    public void b(b<? super T> bVar) {
        this.f14285c.a((g) new a(bVar, this.f14311d, this.f14312e, this.f14313f));
    }
}
