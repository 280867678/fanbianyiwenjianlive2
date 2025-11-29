package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.AbstractC18513h;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.AbstractC18580b;
import io.reactivex.subscribers.C18583e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.flowable.bk */
/* loaded from: classes3.dex */
public final class C18049bk<T, B, V> extends AbstractC17985a<T, AbstractC18536j<T>> {

    /* renamed from: c */
    final AbstractC20359b<B> f57228c;

    /* renamed from: d */
    final AbstractC17774h<? super B, ? extends AbstractC20359b<V>> f57229d;

    /* renamed from: e */
    final int f57230e;

    public C18049bk(AbstractC18536j<T> jVar, AbstractC20359b<B> bVar, AbstractC17774h<? super B, ? extends AbstractC20359b<V>> hVar, int i) {
        super(jVar);
        this.f57228c = bVar;
        this.f57229d = hVar;
        this.f57230e = i;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super AbstractC18536j<T>> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new C18052c(new C18583e(cVar), this.f57228c, this.f57229d, this.f57230e));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.bk$c */
    /* loaded from: classes.dex */
    public static final class C18052c<T, B, V> extends AbstractC18513h<T, Object, AbstractC18536j<T>> implements AbstractC20361d {

        /* renamed from: a */
        final AbstractC20359b<B> f57235a;

        /* renamed from: b */
        final AbstractC17774h<? super B, ? extends AbstractC20359b<V>> f57236b;

        /* renamed from: c */
        final int f57237c;

        /* renamed from: e */
        AbstractC20361d f57239e;

        /* renamed from: f */
        final AtomicReference<AbstractC17789b> f57240f = new AtomicReference<>();

        /* renamed from: h */
        final AtomicLong f57242h = new AtomicLong();

        /* renamed from: d */
        final C17788a f57238d = new C17788a();

        /* renamed from: g */
        final List<UnicastProcessor<T>> f57241g = new ArrayList();

        @Override // io.reactivex.internal.subscribers.AbstractC18513h, io.reactivex.internal.util.AbstractC18532m
        /* renamed from: a */
        public boolean mo16535a(AbstractC20360c<? super AbstractC18536j<T>> cVar, Object obj) {
            return false;
        }

        C18052c(AbstractC20360c<? super AbstractC18536j<T>> cVar, AbstractC20359b<B> bVar, AbstractC17774h<? super B, ? extends AbstractC20359b<V>> hVar, int i) {
            super(cVar, new MpscLinkedQueue());
            this.f57235a = bVar;
            this.f57236b = hVar;
            this.f57237c = i;
            this.f57242h.lazySet(1L);
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f57239e, dVar)) {
                this.f57239e = dVar;
                this.f58927n.onSubscribe(this);
                if (!this.f58929p) {
                    C18051b bVar = new C18051b(this);
                    if (this.f57240f.compareAndSet(null, bVar)) {
                        this.f57242h.getAndIncrement();
                        dVar.request(Long.MAX_VALUE);
                        this.f57235a.subscribe(bVar);
                    }
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f58930q) {
                if (m16590f()) {
                    for (UnicastProcessor<T> unicastProcessor : this.f57241g) {
                        unicastProcessor.onNext(t);
                    }
                    if (mo16537a(-1) == 0) {
                        return;
                    }
                } else {
                    this.f58928o.offer(NotificationLite.next(t));
                    if (!mo16532e()) {
                        return;
                    }
                }
                m16836b();
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58930q) {
                C17793a.m17090a(th);
                return;
            }
            this.f58931r = th;
            this.f58930q = true;
            if (mo16532e()) {
                m16836b();
            }
            if (this.f57242h.decrementAndGet() == 0) {
                this.f57238d.dispose();
            }
            this.f58927n.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58930q) {
                this.f58930q = true;
                if (mo16532e()) {
                    m16836b();
                }
                if (this.f57242h.decrementAndGet() == 0) {
                    this.f57238d.dispose();
                }
                this.f58927n.onComplete();
            }
        }

        /* renamed from: a */
        void m16837a(Throwable th) {
            this.f57239e.cancel();
            this.f57238d.dispose();
            DisposableHelper.dispose(this.f57240f);
            this.f58927n.onError(th);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            m16592b(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f58929p = true;
        }

        /* renamed from: a */
        void m16840a() {
            this.f57238d.dispose();
            DisposableHelper.dispose(this.f57240f);
        }

        /* renamed from: b */
        void m16836b() {
            AbstractC17831o oVar = this.f58928o;
            AbstractC20360c<? super V> cVar = this.f58927n;
            List<UnicastProcessor<T>> list = this.f57241g;
            int i = 1;
            while (true) {
                boolean z = this.f58930q;
                Object poll = oVar.poll();
                boolean z2 = poll == null;
                if (z && z2) {
                    m16840a();
                    Throwable th = this.f58931r;
                    if (th != null) {
                        for (UnicastProcessor<T> unicastProcessor : list) {
                            unicastProcessor.onError(th);
                        }
                    } else {
                        for (UnicastProcessor<T> unicastProcessor2 : list) {
                            unicastProcessor2.onComplete();
                        }
                    }
                    list.clear();
                    return;
                } else if (z2) {
                    i = mo16537a(-i);
                    if (i == 0) {
                        return;
                    }
                } else if (poll instanceof C18053d) {
                    C18053d dVar = (C18053d) poll;
                    if (dVar.f57243a != null) {
                        if (list.remove(dVar.f57243a)) {
                            dVar.f57243a.onComplete();
                            if (this.f57242h.decrementAndGet() == 0) {
                                m16840a();
                                return;
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f58929p) {
                        UnicastProcessor<T> m = UnicastProcessor.m15819m(this.f57237c);
                        long h = mo16530h();
                        if (h != 0) {
                            list.add(m);
                            cVar.onNext(m);
                            if (h != Long.MAX_VALUE) {
                                mo16536a(1L);
                            }
                            try {
                                AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.f57236b.apply((B) dVar.f57244b), "The publisher supplied is null");
                                C18050a aVar = new C18050a(this, m);
                                if (this.f57238d.mo16997a(aVar)) {
                                    this.f57242h.getAndIncrement();
                                    bVar.subscribe(aVar);
                                }
                            } catch (Throwable th2) {
                                this.f58929p = true;
                                cVar.onError(th2);
                            }
                        } else {
                            this.f58929p = true;
                            cVar.onError(new MissingBackpressureException("Could not deliver new window due to lack of requests"));
                        }
                    }
                } else {
                    for (UnicastProcessor<T> unicastProcessor3 : list) {
                        unicastProcessor3.onNext((T) NotificationLite.getValue(poll));
                    }
                }
            }
        }

        /* renamed from: a */
        void m16838a(B b) {
            this.f58928o.offer(new C18053d(null, b));
            if (mo16532e()) {
                m16836b();
            }
        }

        /* renamed from: a */
        void m16839a(C18050a<T, V> aVar) {
            this.f57238d.mo16993c(aVar);
            this.f58928o.offer(new C18053d(aVar.f57232b, null));
            if (mo16532e()) {
                m16836b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.bk$d */
    /* loaded from: classes.dex */
    public static final class C18053d<T, B> {

        /* renamed from: a */
        final UnicastProcessor<T> f57243a;

        /* renamed from: b */
        final B f57244b;

        C18053d(UnicastProcessor<T> unicastProcessor, B b) {
            this.f57243a = unicastProcessor;
            this.f57244b = b;
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.bk$b */
    /* loaded from: classes.dex */
    static final class C18051b<T, B> extends AbstractC18580b<B> {

        /* renamed from: a */
        final C18052c<T, B, ?> f57234a;

        C18051b(C18052c<T, B, ?> cVar) {
            this.f57234a = cVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(B b) {
            this.f57234a.m16838a((C18052c<T, B, ?>) b);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f57234a.m16837a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f57234a.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.bk$a */
    /* loaded from: classes.dex */
    public static final class C18050a<T, V> extends AbstractC18580b<V> {

        /* renamed from: a */
        final C18052c<T, ?, V> f57231a;

        /* renamed from: b */
        final UnicastProcessor<T> f57232b;

        /* renamed from: c */
        boolean f57233c;

        C18050a(C18052c<T, ?, V> cVar, UnicastProcessor<T> unicastProcessor) {
            this.f57231a = cVar;
            this.f57232b = unicastProcessor;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(V v) {
            m15547d();
            onComplete();
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f57233c) {
                C17793a.m17090a(th);
                return;
            }
            this.f57233c = true;
            this.f57231a.m16837a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f57233c) {
                this.f57233c = true;
                this.f57231a.m16839a((C18050a) this);
            }
        }
    }
}
