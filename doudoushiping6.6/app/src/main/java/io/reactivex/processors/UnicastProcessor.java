package io.reactivex.processors;

import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class UnicastProcessor<T> extends AbstractC18569a<T> {

    /* renamed from: b */
    final C18470a<T> f59110b;

    /* renamed from: c */
    final AtomicReference<Runnable> f59111c;

    /* renamed from: d */
    final boolean f59112d;

    /* renamed from: e */
    volatile boolean f59113e;

    /* renamed from: f */
    Throwable f59114f;

    /* renamed from: g */
    final AtomicReference<AbstractC20360c<? super T>> f59115g;

    /* renamed from: h */
    volatile boolean f59116h;

    /* renamed from: i */
    final AtomicBoolean f59117i;

    /* renamed from: j */
    final BasicIntQueueSubscription<T> f59118j;

    /* renamed from: k */
    final AtomicLong f59119k;

    /* renamed from: l */
    boolean f59120l;

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: T */
    public static <T> UnicastProcessor<T> m15828T() {
        return new UnicastProcessor<>(m16486a());
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: m */
    public static <T> UnicastProcessor<T> m15819m(int i) {
        return new UnicastProcessor<>(i);
    }

    @AbstractC17756c
    @AbstractC17757d
    @AbstractC17758e
    /* renamed from: b */
    public static <T> UnicastProcessor<T> m15822b(boolean z) {
        return new UnicastProcessor<>(m16486a(), null, z);
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public static <T> UnicastProcessor<T> m15825a(int i, Runnable runnable) {
        C17871a.m16931a(runnable, "onTerminate");
        return new UnicastProcessor<>(i, runnable);
    }

    @AbstractC17756c
    @AbstractC17757d
    @AbstractC17758e
    /* renamed from: a */
    public static <T> UnicastProcessor<T> m15824a(int i, Runnable runnable, boolean z) {
        C17871a.m16931a(runnable, "onTerminate");
        return new UnicastProcessor<>(i, runnable, z);
    }

    UnicastProcessor(int i) {
        this(i, null, true);
    }

    UnicastProcessor(int i, Runnable runnable) {
        this(i, runnable, true);
    }

    UnicastProcessor(int i, Runnable runnable, boolean z) {
        this.f59110b = new C18470a<>(C17871a.m16936a(i, "capacityHint"));
        this.f59111c = new AtomicReference<>(runnable);
        this.f59112d = z;
        this.f59115g = new AtomicReference<>();
        this.f59117i = new AtomicBoolean();
        this.f59118j = new UnicastQueueSubscription();
        this.f59119k = new AtomicLong();
    }

    /* renamed from: Y */
    void m15827Y() {
        Runnable andSet = this.f59111c.getAndSet(null);
        if (andSet != null) {
            andSet.run();
        }
    }

    /* renamed from: f */
    void m15821f(AbstractC20360c<? super T> cVar) {
        long j;
        C18470a<T> aVar = this.f59110b;
        boolean z = !this.f59112d;
        int i = 1;
        do {
            long j2 = this.f59119k.get();
            long j3 = 0;
            while (true) {
                if (j2 == j3) {
                    j = j3;
                    break;
                }
                boolean z2 = this.f59113e;
                T poll = aVar.poll();
                boolean z3 = poll == null;
                j = j3;
                if (!m15823a(z, z2, z3, cVar, aVar)) {
                    if (z3) {
                        break;
                    }
                    cVar.onNext(poll);
                    j3 = 1 + j;
                } else {
                    return;
                }
            }
            if (j2 != j || !m15823a(z, this.f59113e, aVar.isEmpty(), cVar, aVar)) {
                if (!(j == 0 || j2 == Long.MAX_VALUE)) {
                    this.f59119k.addAndGet(-j);
                }
                i = this.f59118j.addAndGet(-i);
            } else {
                return;
            }
        } while (i != 0);
    }

    /* renamed from: g */
    void m15820g(AbstractC20360c<? super T> cVar) {
        C18470a<T> aVar = this.f59110b;
        int i = 1;
        boolean z = !this.f59112d;
        while (!this.f59116h) {
            boolean z2 = this.f59113e;
            if (!z || !z2 || this.f59114f == null) {
                cVar.onNext(null);
                if (z2) {
                    this.f59115g.lazySet(null);
                    Throwable th = this.f59114f;
                    if (th != null) {
                        cVar.onError(th);
                        return;
                    } else {
                        cVar.onComplete();
                        return;
                    }
                } else {
                    i = this.f59118j.addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            } else {
                aVar.clear();
                this.f59115g.lazySet(null);
                cVar.onError(this.f59114f);
                return;
            }
        }
        aVar.clear();
        this.f59115g.lazySet(null);
    }

    /* renamed from: Z */
    void m15826Z() {
        if (this.f59118j.getAndIncrement() == 0) {
            int i = 1;
            AbstractC20360c<? super T> cVar = this.f59115g.get();
            while (cVar == null) {
                i = this.f59118j.addAndGet(-i);
                if (i != 0) {
                    cVar = this.f59115g.get();
                } else {
                    return;
                }
            }
            if (this.f59120l) {
                m15820g((AbstractC20360c) cVar);
            } else {
                m15821f((AbstractC20360c) cVar);
            }
        }
    }

    /* renamed from: a */
    boolean m15823a(boolean z, boolean z2, boolean z3, AbstractC20360c<? super T> cVar, C18470a<T> aVar) {
        if (this.f59116h) {
            aVar.clear();
            this.f59115g.lazySet(null);
            return true;
        } else if (!z2) {
            return false;
        } else {
            if (z && this.f59114f != null) {
                aVar.clear();
                this.f59115g.lazySet(null);
                cVar.onError(this.f59114f);
                return true;
            } else if (!z3) {
                return false;
            } else {
                Throwable th = this.f59114f;
                this.f59115g.lazySet(null);
                if (th != null) {
                    cVar.onError(th);
                } else {
                    cVar.onComplete();
                }
                return true;
            }
        }
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (this.f59113e || this.f59116h) {
            dVar.cancel();
        } else {
            dVar.request(Long.MAX_VALUE);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        C17871a.m16931a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f59113e && !this.f59116h) {
            this.f59110b.offer(t);
            m15826Z();
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59113e || this.f59116h) {
            C17793a.m17090a(th);
            return;
        }
        this.f59114f = th;
        this.f59113e = true;
        m15827Y();
        m15826Z();
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        if (!this.f59113e && !this.f59116h) {
            this.f59113e = true;
            m15827Y();
            m15826Z();
        }
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        if (this.f59117i.get() || !this.f59117i.compareAndSet(false, true)) {
            EmptySubscription.error(new IllegalStateException("This processor allows only a single Subscriber"), cVar);
            return;
        }
        cVar.onSubscribe(this.f59118j);
        this.f59115g.set(cVar);
        if (this.f59116h) {
            this.f59115g.lazySet(null);
        } else {
            m15826Z();
        }
    }

    /* loaded from: classes.dex */
    final class UnicastQueueSubscription extends BasicIntQueueSubscription<T> {
        private static final long serialVersionUID = -4896760517184205454L;

        UnicastQueueSubscription() {
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() {
            return UnicastProcessor.this.f59110b.poll();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return UnicastProcessor.this.f59110b.isEmpty();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            UnicastProcessor.this.f59110b.clear();
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            UnicastProcessor.this.f59120l = true;
            return 2;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(UnicastProcessor.this.f59119k, j);
                UnicastProcessor.this.m15826Z();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!UnicastProcessor.this.f59116h) {
                UnicastProcessor unicastProcessor = UnicastProcessor.this;
                unicastProcessor.f59116h = true;
                unicastProcessor.m15827Y();
                if (!UnicastProcessor.this.f59120l && UnicastProcessor.this.f59118j.getAndIncrement() == 0) {
                    UnicastProcessor.this.f59110b.clear();
                    UnicastProcessor.this.f59115g.lazySet(null);
                }
            }
        }
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: U */
    public boolean mo15816U() {
        return this.f59115g.get() != null;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    @AbstractC17759f
    /* renamed from: X */
    public Throwable mo15813X() {
        if (this.f59113e) {
            return this.f59114f;
        }
        return null;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: W */
    public boolean mo15814W() {
        return this.f59113e && this.f59114f == null;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: V */
    public boolean mo15815V() {
        return this.f59113e && this.f59114f != null;
    }
}
