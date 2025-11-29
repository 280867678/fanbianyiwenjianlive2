package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableOnBackpressureDrop<T> extends AbstractC17985a<T, T> implements AbstractC17773g<T> {

    /* renamed from: c */
    final AbstractC17773g<? super T> f56894c;

    @Override // io.reactivex.p468c.AbstractC17773g
    public void accept(T t) {
    }

    public FlowableOnBackpressureDrop(AbstractC18536j<T> jVar) {
        super(jVar);
        this.f56894c = this;
    }

    public FlowableOnBackpressureDrop(AbstractC18536j<T> jVar, AbstractC17773g<? super T> gVar) {
        super(jVar);
        this.f56894c = gVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new BackpressureDropSubscriber(cVar, this.f56894c));
    }

    /* loaded from: classes.dex */
    static final class BackpressureDropSubscriber<T> extends AtomicLong implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = -6246093802440953054L;
        final AbstractC20360c<? super T> actual;
        boolean done;
        final AbstractC17773g<? super T> onDrop;

        /* renamed from: s */
        AbstractC20361d f56895s;

        BackpressureDropSubscriber(AbstractC20360c<? super T> cVar, AbstractC17773g<? super T> gVar) {
            this.actual = cVar;
            this.onDrop = gVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56895s, dVar)) {
                this.f56895s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                if (get() != 0) {
                    this.actual.onNext(t);
                    C18521b.m16574c(this, 1L);
                    return;
                }
                try {
                    this.onDrop.accept(t);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    cancel();
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                this.actual.onComplete();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this, j);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f56895s.cancel();
        }
    }
}
