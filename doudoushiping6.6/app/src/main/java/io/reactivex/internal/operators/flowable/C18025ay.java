package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.ay */
/* loaded from: classes3.dex */
public final class C18025ay<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17769c<T, T, T> f57168c;

    public C18025ay(AbstractC18536j<T> jVar, AbstractC17769c<T, T, T> cVar) {
        super(jVar);
        this.f57168c = cVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18026a(cVar, this.f57168c));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.ay$a */
    /* loaded from: classes.dex */
    static final class C18026a<T> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f57169a;

        /* renamed from: b */
        final AbstractC17769c<T, T, T> f57170b;

        /* renamed from: c */
        AbstractC20361d f57171c;

        /* renamed from: d */
        T f57172d;

        /* renamed from: e */
        boolean f57173e;

        C18026a(AbstractC20360c<? super T> cVar, AbstractC17769c<T, T, T> cVar2) {
            this.f57169a = cVar;
            this.f57170b = cVar2;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57171c, dVar)) {
                this.f57171c = dVar;
                this.f57169a.onSubscribe(this);
            }
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f57173e) {
                AbstractC20360c<? super T> cVar = this.f57169a;
                T t2 = this.f57172d;
                if (t2 == null) {
                    this.f57172d = t;
                    cVar.onNext(t);
                    return;
                }
                try {
                    ?? r4 = (T) C17871a.m16931a((Object) this.f57170b.apply(t2, t), "The value returned by the accumulator is null");
                    this.f57172d = r4;
                    cVar.onNext(r4);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f57171c.cancel();
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57173e) {
                C17793a.m17090a(th);
                return;
            }
            this.f57173e = true;
            this.f57169a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57173e) {
                this.f57173e = true;
                this.f57169a.onComplete();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f57171c.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f57171c.cancel();
        }
    }
}
