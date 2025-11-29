package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import io.reactivex.subscribers.AbstractC18580b;
import io.reactivex.subscribers.C18583e;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableDebounce<T, U> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends AbstractC20359b<U>> f56769c;

    public FlowableDebounce(AbstractC18536j<T> jVar, AbstractC17774h<? super T, ? extends AbstractC20359b<U>> hVar) {
        super(jVar);
        this.f56769c = hVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new DebounceSubscriber(new C18583e(cVar), this.f56769c));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class DebounceSubscriber<T, U> extends AtomicLong implements AbstractC18541o<T>, AbstractC20361d {
        private static final long serialVersionUID = 6725975399620862591L;
        final AbstractC20360c<? super T> actual;
        final AbstractC17774h<? super T, ? extends AbstractC20359b<U>> debounceSelector;
        final AtomicReference<AbstractC17789b> debouncer = new AtomicReference<>();
        boolean done;
        volatile long index;

        /* renamed from: s */
        AbstractC20361d f56770s;

        DebounceSubscriber(AbstractC20360c<? super T> cVar, AbstractC17774h<? super T, ? extends AbstractC20359b<U>> hVar) {
            this.actual = cVar;
            this.debounceSelector = hVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56770s, dVar)) {
                this.f56770s = dVar;
                this.actual.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.done) {
                long j = this.index + 1;
                this.index = j;
                AbstractC17789b bVar = this.debouncer.get();
                if (bVar != null) {
                    bVar.dispose();
                }
                try {
                    AbstractC20359b bVar2 = (AbstractC20359b) C17871a.m16931a(this.debounceSelector.apply(t), "The publisher supplied is null");
                    C17942a aVar = new C17942a(this, j, t);
                    if (this.debouncer.compareAndSet(bVar, aVar)) {
                        bVar2.subscribe(aVar);
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    cancel();
                    this.actual.onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            DisposableHelper.dispose(this.debouncer);
            this.actual.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                AbstractC17789b bVar = this.debouncer.get();
                if (!DisposableHelper.isDisposed(bVar)) {
                    ((C17942a) bVar).m16900a();
                    DisposableHelper.dispose(this.debouncer);
                    this.actual.onComplete();
                }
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
            this.f56770s.cancel();
            DisposableHelper.dispose(this.debouncer);
        }

        void emit(long j, T t) {
            if (j != this.index) {
                return;
            }
            if (get() != 0) {
                this.actual.onNext(t);
                C18521b.m16574c(this, 1L);
                return;
            }
            cancel();
            this.actual.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
        }

        /* renamed from: io.reactivex.internal.operators.flowable.FlowableDebounce$DebounceSubscriber$a */
        /* loaded from: classes.dex */
        static final class C17942a<T, U> extends AbstractC18580b<U> {

            /* renamed from: a */
            final DebounceSubscriber<T, U> f56771a;

            /* renamed from: b */
            final long f56772b;

            /* renamed from: c */
            final T f56773c;

            /* renamed from: d */
            boolean f56774d;

            /* renamed from: e */
            final AtomicBoolean f56775e = new AtomicBoolean();

            C17942a(DebounceSubscriber<T, U> debounceSubscriber, long j, T t) {
                this.f56771a = debounceSubscriber;
                this.f56772b = j;
                this.f56773c = t;
            }

            @Override // org.p551b.AbstractC20360c
            public void onNext(U u) {
                if (!this.f56774d) {
                    this.f56774d = true;
                    m15547d();
                    m16900a();
                }
            }

            /* renamed from: a */
            void m16900a() {
                if (this.f56775e.compareAndSet(false, true)) {
                    this.f56771a.emit(this.f56772b, this.f56773c);
                }
            }

            @Override // org.p551b.AbstractC20360c
            public void onError(Throwable th) {
                if (this.f56774d) {
                    C17793a.m17090a(th);
                    return;
                }
                this.f56774d = true;
                this.f56771a.onError(th);
            }

            @Override // org.p551b.AbstractC20360c
            public void onComplete() {
                if (!this.f56774d) {
                    this.f56774d = true;
                    m16900a();
                }
            }
        }
    }
}
