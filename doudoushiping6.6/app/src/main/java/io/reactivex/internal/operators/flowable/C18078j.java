package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17830n;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.AbstractC18513h;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AbstractC18532m;
import io.reactivex.internal.util.C18533n;
import io.reactivex.subscribers.AbstractC18580b;
import io.reactivex.subscribers.C18583e;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.j */
/* loaded from: classes3.dex */
public final class C18078j<T, U extends Collection<? super T>, B> extends AbstractC17985a<T, U> {

    /* renamed from: c */
    final AbstractC20359b<B> f57335c;

    /* renamed from: d */
    final Callable<U> f57336d;

    public C18078j(AbstractC18536j<T> jVar, AbstractC20359b<B> bVar, Callable<U> callable) {
        super(jVar);
        this.f57335c = bVar;
        this.f57336d = callable;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super U> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18080b(new C18583e(cVar), this.f57336d, this.f57335c));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.j$b */
    /* loaded from: classes.dex */
    static final class C18080b<T, U extends Collection<? super T>, B> extends AbstractC18513h<T, U, U> implements AbstractC17789b, AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final Callable<U> f57338a;

        /* renamed from: b */
        final AbstractC20359b<B> f57339b;

        /* renamed from: c */
        AbstractC20361d f57340c;

        /* renamed from: d */
        AbstractC17789b f57341d;

        /* renamed from: e */
        U f57342e;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.subscribers.AbstractC18513h, io.reactivex.internal.util.AbstractC18532m
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo16535a(AbstractC20360c cVar, Object obj) {
            return m16812a((AbstractC20360c<? super AbstractC20360c>) cVar, (AbstractC20360c) ((Collection) obj));
        }

        C18080b(AbstractC20360c<? super U> cVar, Callable<U> callable, AbstractC20359b<B> bVar) {
            super(cVar, new MpscLinkedQueue());
            this.f57338a = callable;
            this.f57339b = bVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57340c, dVar)) {
                this.f57340c = dVar;
                try {
                    this.f57342e = (U) C17871a.m16931a(this.f57338a.call(), "The buffer supplied is null");
                    C18079a aVar = new C18079a(this);
                    this.f57341d = aVar;
                    this.f58927n.onSubscribe(this);
                    if (!this.f58929p) {
                        dVar.request(Long.MAX_VALUE);
                        this.f57339b.subscribe(aVar);
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58929p = true;
                    dVar.cancel();
                    EmptySubscription.error(th, this.f58927n);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            synchronized (this) {
                U u = this.f57342e;
                if (u != null) {
                    u.add(t);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            cancel();
            this.f58927n.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            synchronized (this) {
                U u = this.f57342e;
                if (u != null) {
                    this.f57342e = null;
                    this.f58928o.offer(u);
                    this.f58930q = true;
                    if (mo16532e()) {
                        C18533n.m16525a((AbstractC17830n) this.f58928o, (AbstractC20360c) this.f58927n, false, (AbstractC17789b) this, (AbstractC18532m) this);
                    }
                }
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            m16592b(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.f58929p) {
                this.f58929p = true;
                this.f57341d.dispose();
                this.f57340c.cancel();
                if (mo16532e()) {
                    this.f58928o.clear();
                }
            }
        }

        /* renamed from: a */
        void m16813a() {
            try {
                U u = (U) C17871a.m16931a(this.f57338a.call(), "The buffer supplied is null");
                synchronized (this) {
                    U u2 = this.f57342e;
                    if (u2 != null) {
                        this.f57342e = u;
                        m16593a(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                cancel();
                this.f58927n.onError(th);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            cancel();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58929p;
        }

        /* renamed from: a */
        public boolean m16812a(AbstractC20360c<? super U> cVar, U u) {
            this.f58927n.onNext(u);
            return true;
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.j$a */
    /* loaded from: classes.dex */
    static final class C18079a<T, U extends Collection<? super T>, B> extends AbstractC18580b<B> {

        /* renamed from: a */
        final C18080b<T, U, B> f57337a;

        C18079a(C18080b<T, U, B> bVar) {
            this.f57337a = bVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(B b) {
            this.f57337a.m16813a();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57337a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57337a.onComplete();
        }
    }
}
