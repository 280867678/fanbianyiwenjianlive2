package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17830n;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.AbstractC18513h;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AbstractC18532m;
import io.reactivex.internal.util.C18533n;
import io.reactivex.p470e.C17793a;
import io.reactivex.subscribers.AbstractC18580b;
import io.reactivex.subscribers.C18583e;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.i */
/* loaded from: classes3.dex */
public final class C18075i<T, U extends Collection<? super T>, B> extends AbstractC17985a<T, U> {

    /* renamed from: c */
    final Callable<? extends AbstractC20359b<B>> f57326c;

    /* renamed from: d */
    final Callable<U> f57327d;

    public C18075i(AbstractC18536j<T> jVar, Callable<? extends AbstractC20359b<B>> callable, Callable<U> callable2) {
        super(jVar);
        this.f57326c = callable;
        this.f57327d = callable2;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super U> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18077b(new C18583e(cVar), this.f57327d, this.f57326c));
    }

    /* renamed from: io.reactivex.internal.operators.flowable.i$b */
    /* loaded from: classes.dex */
    static final class C18077b<T, U extends Collection<? super T>, B> extends AbstractC18513h<T, U, U> implements AbstractC17789b, AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final Callable<U> f57330a;

        /* renamed from: b */
        final Callable<? extends AbstractC20359b<B>> f57331b;

        /* renamed from: c */
        AbstractC20361d f57332c;

        /* renamed from: d */
        final AtomicReference<AbstractC17789b> f57333d = new AtomicReference<>();

        /* renamed from: e */
        U f57334e;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.subscribers.AbstractC18513h, io.reactivex.internal.util.AbstractC18532m
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo16535a(AbstractC20360c cVar, Object obj) {
            return m16815a((AbstractC20360c<? super AbstractC20360c>) cVar, (AbstractC20360c) ((Collection) obj));
        }

        C18077b(AbstractC20360c<? super U> cVar, Callable<U> callable, Callable<? extends AbstractC20359b<B>> callable2) {
            super(cVar, new MpscLinkedQueue());
            this.f57330a = callable;
            this.f57331b = callable2;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57332c, dVar)) {
                this.f57332c = dVar;
                AbstractC20360c<? super V> cVar = this.f58927n;
                try {
                    this.f57334e = (U) C17871a.m16931a(this.f57330a.call(), "The buffer supplied is null");
                    try {
                        AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.f57331b.call(), "The boundary publisher supplied is null");
                        C18076a aVar = new C18076a(this);
                        this.f57333d.set(aVar);
                        cVar.onSubscribe(this);
                        if (!this.f58929p) {
                            dVar.request(Long.MAX_VALUE);
                            bVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        this.f58929p = true;
                        dVar.cancel();
                        EmptySubscription.error(th, cVar);
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    this.f58929p = true;
                    dVar.cancel();
                    EmptySubscription.error(th2, cVar);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            synchronized (this) {
                U u = this.f57334e;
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
                U u = this.f57334e;
                if (u != null) {
                    this.f57334e = null;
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
                this.f57332c.cancel();
                m16816a();
                if (mo16532e()) {
                    this.f58928o.clear();
                }
            }
        }

        /* renamed from: a */
        void m16816a() {
            DisposableHelper.dispose(this.f57333d);
        }

        /* renamed from: b */
        void m16814b() {
            try {
                U u = (U) C17871a.m16931a(this.f57330a.call(), "The buffer supplied is null");
                try {
                    AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.f57331b.call(), "The boundary publisher supplied is null");
                    C18076a aVar = new C18076a(this);
                    if (DisposableHelper.replace(this.f57333d, aVar)) {
                        synchronized (this) {
                            U u2 = this.f57334e;
                            if (u2 != null) {
                                this.f57334e = u;
                                bVar.subscribe(aVar);
                                m16593a(u2, false, this);
                            }
                        }
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f58929p = true;
                    this.f57332c.cancel();
                    this.f58927n.onError(th);
                }
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                cancel();
                this.f58927n.onError(th2);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57332c.cancel();
            m16816a();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57333d.get() == DisposableHelper.DISPOSED;
        }

        /* renamed from: a */
        public boolean m16815a(AbstractC20360c<? super U> cVar, U u) {
            this.f58927n.onNext(u);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.i$a */
    /* loaded from: classes.dex */
    public static final class C18076a<T, U extends Collection<? super T>, B> extends AbstractC18580b<B> {

        /* renamed from: a */
        final C18077b<T, U, B> f57328a;

        /* renamed from: b */
        boolean f57329b;

        C18076a(C18077b<T, U, B> bVar) {
            this.f57328a = bVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(B b) {
            if (!this.f57329b) {
                this.f57329b = true;
                m15547d();
                this.f57328a.m16814b();
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57329b) {
                C17793a.m17090a(th);
                return;
            }
            this.f57329b = true;
            this.f57328a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57329b) {
                this.f57329b = true;
                this.f57328a.m16814b();
            }
        }
    }
}
