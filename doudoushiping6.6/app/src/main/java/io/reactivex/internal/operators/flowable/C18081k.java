package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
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
import io.reactivex.subscribers.C18583e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.k */
/* loaded from: classes3.dex */
public final class C18081k<T, U extends Collection<? super T>> extends AbstractC17985a<T, U> {

    /* renamed from: c */
    final long f57343c;

    /* renamed from: d */
    final long f57344d;

    /* renamed from: e */
    final TimeUnit f57345e;

    /* renamed from: f */
    final AbstractC17743ah f57346f;

    /* renamed from: g */
    final Callable<U> f57347g;

    /* renamed from: h */
    final int f57348h;

    /* renamed from: i */
    final boolean f57349i;

    public C18081k(AbstractC18536j<T> jVar, long j, long j2, TimeUnit timeUnit, AbstractC17743ah ahVar, Callable<U> callable, int i, boolean z) {
        super(jVar);
        this.f57343c = j;
        this.f57344d = j2;
        this.f57345e = timeUnit;
        this.f57346f = ahVar;
        this.f57347g = callable;
        this.f57348h = i;
        this.f57349i = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super U> cVar) {
        if (this.f57343c == this.f57344d && this.f57348h == Integer.MAX_VALUE) {
            this.f57088b.m16385a((AbstractC18541o) new RunnableC18083b(new C18583e(cVar), this.f57347g, this.f57343c, this.f57345e, this.f57346f));
            return;
        }
        AbstractC17743ah.AbstractC17746c b = this.f57346f.mo16608b();
        if (this.f57343c == this.f57344d) {
            this.f57088b.m16385a((AbstractC18541o) new RunnableC18082a(new C18583e(cVar), this.f57347g, this.f57343c, this.f57345e, this.f57348h, this.f57349i, b));
        } else {
            this.f57088b.m16385a((AbstractC18541o) new RunnableC18084c(new C18583e(cVar), this.f57347g, this.f57343c, this.f57344d, this.f57345e, b));
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.k$b */
    /* loaded from: classes.dex */
    static final class RunnableC18083b<T, U extends Collection<? super T>> extends AbstractC18513h<T, U, U> implements AbstractC17789b, Runnable, AbstractC20361d {

        /* renamed from: a */
        final Callable<U> f57361a;

        /* renamed from: b */
        final long f57362b;

        /* renamed from: c */
        final TimeUnit f57363c;

        /* renamed from: d */
        final AbstractC17743ah f57364d;

        /* renamed from: e */
        AbstractC20361d f57365e;

        /* renamed from: f */
        U f57366f;

        /* renamed from: g */
        final AtomicReference<AbstractC17789b> f57367g = new AtomicReference<>();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.subscribers.AbstractC18513h, io.reactivex.internal.util.AbstractC18532m
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo16535a(AbstractC20360c cVar, Object obj) {
            return m16810a((AbstractC20360c<? super AbstractC20360c>) cVar, (AbstractC20360c) ((Collection) obj));
        }

        RunnableC18083b(AbstractC20360c<? super U> cVar, Callable<U> callable, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            super(cVar, new MpscLinkedQueue());
            this.f57361a = callable;
            this.f57362b = j;
            this.f57363c = timeUnit;
            this.f57364d = ahVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57365e, dVar)) {
                this.f57365e = dVar;
                try {
                    this.f57366f = (U) C17871a.m16931a(this.f57361a.call(), "The supplied buffer is null");
                    this.f58927n.onSubscribe(this);
                    if (!this.f58929p) {
                        dVar.request(Long.MAX_VALUE);
                        AbstractC17743ah ahVar = this.f57364d;
                        long j = this.f57362b;
                        AbstractC17789b a = ahVar.mo16614a(this, j, j, this.f57363c);
                        if (!this.f57367g.compareAndSet(null, a)) {
                            a.dispose();
                        }
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    cancel();
                    EmptySubscription.error(th, this.f58927n);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            synchronized (this) {
                U u = this.f57366f;
                if (u != null) {
                    u.add(t);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            DisposableHelper.dispose(this.f57367g);
            synchronized (this) {
                this.f57366f = null;
            }
            this.f58927n.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            DisposableHelper.dispose(this.f57367g);
            synchronized (this) {
                U u = this.f57366f;
                if (u != null) {
                    this.f57366f = null;
                    this.f58928o.offer(u);
                    this.f58930q = true;
                    if (mo16532e()) {
                        C18533n.m16525a((AbstractC17830n) this.f58928o, (AbstractC20360c) this.f58927n, false, (AbstractC17789b) null, (AbstractC18532m) this);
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
            this.f58929p = true;
            this.f57365e.cancel();
            DisposableHelper.dispose(this.f57367g);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U u = (U) C17871a.m16931a(this.f57361a.call(), "The supplied buffer is null");
                synchronized (this) {
                    U u2 = this.f57366f;
                    if (u2 != null) {
                        this.f57366f = u;
                        m16593a(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                cancel();
                this.f58927n.onError(th);
            }
        }

        /* renamed from: a */
        public boolean m16810a(AbstractC20360c<? super U> cVar, U u) {
            this.f58927n.onNext(u);
            return true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            cancel();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57367g.get() == DisposableHelper.DISPOSED;
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.k$c */
    /* loaded from: classes.dex */
    static final class RunnableC18084c<T, U extends Collection<? super T>> extends AbstractC18513h<T, U, U> implements Runnable, AbstractC20361d {

        /* renamed from: a */
        final Callable<U> f57368a;

        /* renamed from: b */
        final long f57369b;

        /* renamed from: c */
        final long f57370c;

        /* renamed from: d */
        final TimeUnit f57371d;

        /* renamed from: e */
        final AbstractC17743ah.AbstractC17746c f57372e;

        /* renamed from: f */
        final List<U> f57373f = new LinkedList();

        /* renamed from: g */
        AbstractC20361d f57374g;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.subscribers.AbstractC18513h, io.reactivex.internal.util.AbstractC18532m
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo16535a(AbstractC20360c cVar, Object obj) {
            return m16807a((AbstractC20360c<? super AbstractC20360c>) cVar, (AbstractC20360c) ((Collection) obj));
        }

        RunnableC18084c(AbstractC20360c<? super U> cVar, Callable<U> callable, long j, long j2, TimeUnit timeUnit, AbstractC17743ah.AbstractC17746c cVar2) {
            super(cVar, new MpscLinkedQueue());
            this.f57368a = callable;
            this.f57369b = j;
            this.f57370c = j2;
            this.f57371d = timeUnit;
            this.f57372e = cVar2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57374g, dVar)) {
                this.f57374g = dVar;
                try {
                    Collection collection = (Collection) C17871a.m16931a(this.f57368a.call(), "The supplied buffer is null");
                    this.f57373f.add(collection);
                    this.f58927n.onSubscribe(this);
                    dVar.request(Long.MAX_VALUE);
                    AbstractC17743ah.AbstractC17746c cVar = this.f57372e;
                    long j = this.f57370c;
                    cVar.mo16638a(this, j, j, this.f57371d);
                    this.f57372e.mo16603a(new RunnableC18085a(collection), this.f57369b, this.f57371d);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f57372e.dispose();
                    dVar.cancel();
                    EmptySubscription.error(th, this.f58927n);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            synchronized (this) {
                for (U u : this.f57373f) {
                    u.add(t);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f58930q = true;
            this.f57372e.dispose();
            m16809a();
            this.f58927n.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            ArrayList<Collection> arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f57373f);
                this.f57373f.clear();
            }
            for (Collection collection : arrayList) {
                this.f58928o.offer(collection);
            }
            this.f58930q = true;
            if (mo16532e()) {
                C18533n.m16525a((AbstractC17830n) this.f58928o, (AbstractC20360c) this.f58927n, false, (AbstractC17789b) this.f57372e, (AbstractC18532m) this);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            m16592b(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f58929p = true;
            this.f57374g.cancel();
            this.f57372e.dispose();
            m16809a();
        }

        /* renamed from: a */
        void m16809a() {
            synchronized (this) {
                this.f57373f.clear();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            if (!this.f58929p) {
                try {
                    Collection collection = (Collection) C17871a.m16931a(this.f57368a.call(), "The supplied buffer is null");
                    synchronized (this) {
                        if (!this.f58929p) {
                            this.f57373f.add(collection);
                            this.f57372e.mo16603a(new RunnableC18085a(collection), this.f57369b, this.f57371d);
                        }
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    cancel();
                    this.f58927n.onError(th);
                }
            }
        }

        /* renamed from: a */
        public boolean m16807a(AbstractC20360c<? super U> cVar, U u) {
            cVar.onNext(u);
            return true;
        }

        /* renamed from: io.reactivex.internal.operators.flowable.k$c$a */
        /* loaded from: classes.dex */
        final class RunnableC18085a implements Runnable {

            /* renamed from: b */
            private final U f57376b;

            RunnableC18085a(U u) {
                this.f57376b = u;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (RunnableC18084c.this) {
                    RunnableC18084c.this.f57373f.remove(this.f57376b);
                }
                RunnableC18084c cVar = RunnableC18084c.this;
                cVar.m16591b(this.f57376b, false, cVar.f57372e);
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.k$a */
    /* loaded from: classes.dex */
    static final class RunnableC18082a<T, U extends Collection<? super T>> extends AbstractC18513h<T, U, U> implements AbstractC17789b, Runnable, AbstractC20361d {

        /* renamed from: a */
        final Callable<U> f57350a;

        /* renamed from: b */
        final long f57351b;

        /* renamed from: c */
        final TimeUnit f57352c;

        /* renamed from: d */
        final int f57353d;

        /* renamed from: e */
        final boolean f57354e;

        /* renamed from: f */
        final AbstractC17743ah.AbstractC17746c f57355f;

        /* renamed from: g */
        U f57356g;

        /* renamed from: h */
        AbstractC17789b f57357h;

        /* renamed from: i */
        AbstractC20361d f57358i;

        /* renamed from: j */
        long f57359j;

        /* renamed from: k */
        long f57360k;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.subscribers.AbstractC18513h, io.reactivex.internal.util.AbstractC18532m
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo16535a(AbstractC20360c cVar, Object obj) {
            return m16811a((AbstractC20360c<? super AbstractC20360c>) cVar, (AbstractC20360c) ((Collection) obj));
        }

        RunnableC18082a(AbstractC20360c<? super U> cVar, Callable<U> callable, long j, TimeUnit timeUnit, int i, boolean z, AbstractC17743ah.AbstractC17746c cVar2) {
            super(cVar, new MpscLinkedQueue());
            this.f57350a = callable;
            this.f57351b = j;
            this.f57352c = timeUnit;
            this.f57353d = i;
            this.f57354e = z;
            this.f57355f = cVar2;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57358i, dVar)) {
                this.f57358i = dVar;
                try {
                    this.f57356g = (U) C17871a.m16931a(this.f57350a.call(), "The supplied buffer is null");
                    this.f58927n.onSubscribe(this);
                    AbstractC17743ah.AbstractC17746c cVar = this.f57355f;
                    long j = this.f57351b;
                    this.f57357h = cVar.mo16638a(this, j, j, this.f57352c);
                    dVar.request(Long.MAX_VALUE);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f57355f.dispose();
                    dVar.cancel();
                    EmptySubscription.error(th, this.f58927n);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            synchronized (this) {
                U u = this.f57356g;
                if (u != null) {
                    u.add(t);
                    if (u.size() >= this.f57353d) {
                        this.f57356g = null;
                        this.f57359j++;
                        if (this.f57354e) {
                            this.f57357h.dispose();
                        }
                        m16591b(u, false, this);
                        try {
                            U u2 = (U) C17871a.m16931a(this.f57350a.call(), "The supplied buffer is null");
                            synchronized (this) {
                                this.f57356g = u2;
                                this.f57360k++;
                            }
                            if (this.f57354e) {
                                AbstractC17743ah.AbstractC17746c cVar = this.f57355f;
                                long j = this.f57351b;
                                this.f57357h = cVar.mo16638a(this, j, j, this.f57352c);
                            }
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            cancel();
                            this.f58927n.onError(th);
                        }
                    }
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            synchronized (this) {
                this.f57356g = null;
            }
            this.f58927n.onError(th);
            this.f57355f.dispose();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            U u;
            synchronized (this) {
                u = this.f57356g;
                this.f57356g = null;
            }
            this.f58928o.offer(u);
            this.f58930q = true;
            if (mo16532e()) {
                C18533n.m16525a((AbstractC17830n) this.f58928o, (AbstractC20360c) this.f58927n, false, (AbstractC17789b) this, (AbstractC18532m) this);
            }
            this.f57355f.dispose();
        }

        /* renamed from: a */
        public boolean m16811a(AbstractC20360c<? super U> cVar, U u) {
            cVar.onNext(u);
            return true;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            m16592b(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.f58929p) {
                this.f58929p = true;
                dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            synchronized (this) {
                this.f57356g = null;
            }
            this.f57358i.cancel();
            this.f57355f.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57355f.isDisposed();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U u = (U) C17871a.m16931a(this.f57350a.call(), "The supplied buffer is null");
                synchronized (this) {
                    U u2 = this.f57356g;
                    if (u2 != null && this.f57359j == this.f57360k) {
                        this.f57356g = u;
                        m16591b(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                cancel();
                this.f58927n.onError(th);
            }
        }
    }
}
