package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p470e.C17793a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

@AbstractC17757d
/* loaded from: classes3.dex */
public final class FlowableDoFinally<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17767a f56780c;

    public FlowableDoFinally(AbstractC18536j<T> jVar, AbstractC17767a aVar) {
        super(jVar);
        this.f56780c = aVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        if (cVar instanceof AbstractC17817a) {
            this.f57088b.m16385a((AbstractC18541o) new DoFinallyConditionalSubscriber((AbstractC17817a) cVar, this.f56780c));
        } else {
            this.f57088b.m16385a((AbstractC18541o) new DoFinallySubscriber(cVar, this.f56780c));
        }
    }

    /* loaded from: classes.dex */
    static final class DoFinallySubscriber<T> extends BasicIntQueueSubscription<T> implements AbstractC18541o<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final AbstractC20360c<? super T> actual;
        final AbstractC17767a onFinally;

        /* renamed from: qs */
        AbstractC17828l<T> f56783qs;

        /* renamed from: s */
        AbstractC20361d f56784s;
        boolean syncFused;

        DoFinallySubscriber(AbstractC20360c<? super T> cVar, AbstractC17767a aVar) {
            this.actual = cVar;
            this.onFinally = aVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56784s, dVar)) {
                this.f56784s = dVar;
                if (dVar instanceof AbstractC17828l) {
                    this.f56783qs = (AbstractC17828l) dVar;
                }
                this.actual.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.actual.onError(th);
            runFinally();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.actual.onComplete();
            runFinally();
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f56784s.cancel();
            runFinally();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f56784s.request(j);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            AbstractC17828l<T> lVar = this.f56783qs;
            if (lVar == null || (i & 4) != 0) {
                return 0;
            }
            int requestFusion = lVar.requestFusion(i);
            if (requestFusion != 0) {
                boolean z = true;
                if (requestFusion != 1) {
                    z = false;
                }
                this.syncFused = z;
            }
            return requestFusion;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.f56783qs.clear();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.f56783qs.isEmpty();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            T poll = this.f56783qs.poll();
            if (poll == null && this.syncFused) {
                runFinally();
            }
            return poll;
        }

        void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    C17793a.m17090a(th);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    static final class DoFinallyConditionalSubscriber<T> extends BasicIntQueueSubscription<T> implements AbstractC17817a<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        final AbstractC17817a<? super T> actual;
        final AbstractC17767a onFinally;

        /* renamed from: qs */
        AbstractC17828l<T> f56781qs;

        /* renamed from: s */
        AbstractC20361d f56782s;
        boolean syncFused;

        DoFinallyConditionalSubscriber(AbstractC17817a<? super T> aVar, AbstractC17767a aVar2) {
            this.actual = aVar;
            this.onFinally = aVar2;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56782s, dVar)) {
                this.f56782s = dVar;
                if (dVar instanceof AbstractC17828l) {
                    this.f56781qs = (AbstractC17828l) dVar;
                }
                this.actual.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            this.actual.onNext(t);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            return this.actual.tryOnNext(t);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.actual.onError(th);
            runFinally();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.actual.onComplete();
            runFinally();
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f56782s.cancel();
            runFinally();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f56782s.request(j);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            AbstractC17828l<T> lVar = this.f56781qs;
            if (lVar == null || (i & 4) != 0) {
                return 0;
            }
            int requestFusion = lVar.requestFusion(i);
            if (requestFusion != 0) {
                boolean z = true;
                if (requestFusion != 1) {
                    z = false;
                }
                this.syncFused = z;
            }
            return requestFusion;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.f56781qs.clear();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.f56781qs.isEmpty();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() throws Exception {
            T poll = this.f56781qs.poll();
            if (poll == null && this.syncFused) {
                runFinally();
            }
            return poll;
        }

        void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    C17793a.m17090a(th);
                }
            }
        }
    }
}
