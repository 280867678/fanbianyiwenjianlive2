package io.reactivex.processors;

import io.reactivex.annotations.AbstractC17754a;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17760g;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

@AbstractC17760g(m17164a = AbstractC17760g.f56392a)
@AbstractC17757d
@AbstractC17754a(m17165a = BackpressureKind.FULL)
/* loaded from: classes3.dex */
public final class MulticastProcessor<T> extends AbstractC18569a<T> {

    /* renamed from: n */
    static final MulticastSubscription[] f59067n = new MulticastSubscription[0];

    /* renamed from: o */
    static final MulticastSubscription[] f59068o = new MulticastSubscription[0];

    /* renamed from: f */
    final int f59073f;

    /* renamed from: g */
    final int f59074g;

    /* renamed from: h */
    final boolean f59075h;

    /* renamed from: i */
    volatile AbstractC17831o<T> f59076i;

    /* renamed from: j */
    volatile boolean f59077j;

    /* renamed from: k */
    volatile Throwable f59078k;

    /* renamed from: l */
    int f59079l;

    /* renamed from: m */
    int f59080m;

    /* renamed from: b */
    final AtomicInteger f59069b = new AtomicInteger();

    /* renamed from: d */
    final AtomicReference<MulticastSubscription<T>[]> f59071d = new AtomicReference<>(f59067n);

    /* renamed from: c */
    final AtomicReference<AbstractC20361d> f59070c = new AtomicReference<>();

    /* renamed from: e */
    final AtomicBoolean f59072e = new AtomicBoolean();

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: T */
    public static <T> MulticastProcessor<T> m15872T() {
        return new MulticastProcessor<>(m16486a(), false);
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: b */
    public static <T> MulticastProcessor<T> m15865b(boolean z) {
        return new MulticastProcessor<>(m16486a(), z);
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: m */
    public static <T> MulticastProcessor<T> m15864m(int i) {
        return new MulticastProcessor<>(i, false);
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: b */
    public static <T> MulticastProcessor<T> m15867b(int i, boolean z) {
        return new MulticastProcessor<>(i, z);
    }

    MulticastProcessor(int i, boolean z) {
        C17871a.m16936a(i, "bufferSize");
        this.f59073f = i;
        this.f59074g = i - (i >> 2);
        this.f59075h = z;
    }

    /* renamed from: Y */
    public void m15871Y() {
        if (SubscriptionHelper.setOnce(this.f59070c, EmptySubscription.INSTANCE)) {
            this.f59076i = new SpscArrayQueue(this.f59073f);
        }
    }

    /* renamed from: Z */
    public void m15870Z() {
        if (SubscriptionHelper.setOnce(this.f59070c, EmptySubscription.INSTANCE)) {
            this.f59076i = new C18470a(this.f59073f);
        }
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.setOnce(this.f59070c, dVar)) {
            if (dVar instanceof AbstractC17828l) {
                AbstractC17828l lVar = (AbstractC17828l) dVar;
                int requestFusion = lVar.requestFusion(3);
                if (requestFusion == 1) {
                    this.f59080m = requestFusion;
                    this.f59076i = lVar;
                    this.f59077j = true;
                    m15868aa();
                    return;
                } else if (requestFusion == 2) {
                    this.f59080m = requestFusion;
                    this.f59076i = lVar;
                    dVar.request(this.f59073f);
                    return;
                }
            }
            this.f59076i = new SpscArrayQueue(this.f59073f);
            dVar.request(this.f59073f);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        if (!this.f59072e.get()) {
            if (this.f59080m == 0) {
                C17871a.m16931a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
                if (!this.f59076i.offer(t)) {
                    SubscriptionHelper.cancel(this.f59070c);
                    onError(new MissingBackpressureException());
                    return;
                }
            }
            m15868aa();
        }
    }

    /* renamed from: m */
    public boolean m15863m(T t) {
        if (this.f59072e.get()) {
            return false;
        }
        C17871a.m16931a((Object) t, "offer called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59080m != 0 || !this.f59076i.offer(t)) {
            return false;
        }
        m15868aa();
        return true;
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59072e.compareAndSet(false, true)) {
            this.f59078k = th;
            this.f59077j = true;
            m15868aa();
            return;
        }
        C17793a.m17090a(th);
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        if (this.f59072e.compareAndSet(false, true)) {
            this.f59077j = true;
            m15868aa();
        }
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: U */
    public boolean mo15816U() {
        return this.f59071d.get().length != 0;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: V */
    public boolean mo15815V() {
        return this.f59072e.get() && this.f59078k != null;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: W */
    public boolean mo15814W() {
        return this.f59072e.get() && this.f59078k == null;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: X */
    public Throwable mo15813X() {
        if (this.f59072e.get()) {
            return this.f59078k;
        }
        return null;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        Throwable th;
        MulticastSubscription<T> multicastSubscription = new MulticastSubscription<>(cVar, this);
        cVar.onSubscribe(multicastSubscription);
        if (m15869a((MulticastSubscription) multicastSubscription)) {
            if (multicastSubscription.get() == Long.MIN_VALUE) {
                m15866b((MulticastSubscription) multicastSubscription);
            } else {
                m15868aa();
            }
        } else if ((this.f59072e.get() || !this.f59075h) && (th = this.f59078k) != null) {
            cVar.onError(th);
        } else {
            cVar.onComplete();
        }
    }

    /* renamed from: a */
    boolean m15869a(MulticastSubscription<T> multicastSubscription) {
        MulticastSubscription<T>[] multicastSubscriptionArr;
        MulticastSubscription<T>[] multicastSubscriptionArr2;
        do {
            multicastSubscriptionArr = this.f59071d.get();
            if (multicastSubscriptionArr == f59068o) {
                return false;
            }
            int length = multicastSubscriptionArr.length;
            multicastSubscriptionArr2 = new MulticastSubscription[length + 1];
            System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
            multicastSubscriptionArr2[length] = multicastSubscription;
        } while (!this.f59071d.compareAndSet(multicastSubscriptionArr, multicastSubscriptionArr2));
        return true;
    }

    /* renamed from: b */
    void m15866b(MulticastSubscription<T> multicastSubscription) {
        while (true) {
            MulticastSubscription<T>[] multicastSubscriptionArr = this.f59071d.get();
            int length = multicastSubscriptionArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (multicastSubscriptionArr[i2] == multicastSubscription) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length != 1) {
                        MulticastSubscription<T>[] multicastSubscriptionArr2 = new MulticastSubscription[length - 1];
                        System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, i);
                        System.arraycopy(multicastSubscriptionArr, i + 1, multicastSubscriptionArr2, i, (length - i) - 1);
                        if (this.f59071d.compareAndSet(multicastSubscriptionArr, multicastSubscriptionArr2)) {
                            return;
                        }
                    } else if (this.f59075h) {
                        if (this.f59071d.compareAndSet(multicastSubscriptionArr, f59068o)) {
                            SubscriptionHelper.cancel(this.f59070c);
                            this.f59072e.set(true);
                            return;
                        }
                    } else if (this.f59071d.compareAndSet(multicastSubscriptionArr, f59067n)) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: aa */
    void m15868aa() {
        boolean z;
        T t;
        if (this.f59069b.getAndIncrement() == 0) {
            AtomicReference<MulticastSubscription<T>[]> atomicReference = this.f59071d;
            int i = this.f59079l;
            int i2 = this.f59074g;
            int i3 = this.f59080m;
            int i4 = 1;
            while (true) {
                AbstractC17831o<T> oVar = this.f59076i;
                if (oVar != null) {
                    MulticastSubscription<T>[] multicastSubscriptionArr = atomicReference.get();
                    if (multicastSubscriptionArr.length != 0) {
                        int length = multicastSubscriptionArr.length;
                        long j = -1;
                        long j2 = -1;
                        int i5 = 0;
                        while (i5 < length) {
                            MulticastSubscription<T> multicastSubscription = multicastSubscriptionArr[i5];
                            long j3 = multicastSubscription.get();
                            if (j3 >= 0) {
                                if (j2 == j) {
                                    j2 = j3 - multicastSubscription.emitted;
                                } else {
                                    j2 = Math.min(j2, j3 - multicastSubscription.emitted);
                                }
                            }
                            i5++;
                            j = -1;
                        }
                        int i6 = i;
                        while (j2 > 0) {
                            MulticastSubscription<T>[] multicastSubscriptionArr2 = atomicReference.get();
                            if (multicastSubscriptionArr2 == f59068o) {
                                oVar.clear();
                                return;
                            } else if (multicastSubscriptionArr != multicastSubscriptionArr2) {
                                break;
                            } else {
                                try {
                                    z = this.f59077j;
                                    t = oVar.poll();
                                } catch (Throwable th) {
                                    C17797a.m17024b(th);
                                    SubscriptionHelper.cancel(this.f59070c);
                                    t = null;
                                    this.f59078k = th;
                                    this.f59077j = true;
                                    z = true;
                                }
                                boolean z2 = t == null;
                                if (z && z2) {
                                    Throwable th2 = this.f59078k;
                                    if (th2 != null) {
                                        for (MulticastSubscription<T> multicastSubscription2 : atomicReference.getAndSet(f59068o)) {
                                            multicastSubscription2.onError(th2);
                                        }
                                        return;
                                    }
                                    for (MulticastSubscription<T> multicastSubscription3 : atomicReference.getAndSet(f59068o)) {
                                        multicastSubscription3.onComplete();
                                    }
                                    return;
                                } else if (z2) {
                                    break;
                                } else {
                                    for (MulticastSubscription<T> multicastSubscription4 : multicastSubscriptionArr) {
                                        multicastSubscription4.onNext(t);
                                    }
                                    j2--;
                                    if (i3 != 1) {
                                        int i7 = i6 + 1;
                                        if (i7 == i2) {
                                            this.f59070c.get().request(i2);
                                            i6 = 0;
                                        } else {
                                            i6 = i7;
                                        }
                                    }
                                }
                            }
                        }
                        if (j2 == 0) {
                            MulticastSubscription<T>[] multicastSubscriptionArr3 = atomicReference.get();
                            if (multicastSubscriptionArr3 == f59068o) {
                                oVar.clear();
                                return;
                            } else if (multicastSubscriptionArr != multicastSubscriptionArr3) {
                                i = i6;
                            } else if (this.f59077j && oVar.isEmpty()) {
                                Throwable th3 = this.f59078k;
                                if (th3 != null) {
                                    for (MulticastSubscription<T> multicastSubscription5 : atomicReference.getAndSet(f59068o)) {
                                        multicastSubscription5.onError(th3);
                                    }
                                    return;
                                }
                                for (MulticastSubscription<T> multicastSubscription6 : atomicReference.getAndSet(f59068o)) {
                                    multicastSubscription6.onComplete();
                                }
                                return;
                            }
                        }
                        i = i6;
                    }
                }
                i4 = this.f59069b.addAndGet(-i4);
                if (i4 == 0) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class MulticastSubscription<T> extends AtomicLong implements AbstractC20361d {
        private static final long serialVersionUID = -363282618957264509L;
        final AbstractC20360c<? super T> actual;
        long emitted;
        final MulticastProcessor<T> parent;

        MulticastSubscription(AbstractC20360c<? super T> cVar, MulticastProcessor<T> multicastProcessor) {
            this.actual = cVar;
            this.parent = multicastProcessor;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            long j2;
            long j3;
            if (SubscriptionHelper.validate(j)) {
                do {
                    j2 = get();
                    if (j2 != Long.MIN_VALUE) {
                        j3 = Long.MAX_VALUE;
                        if (j2 != Long.MAX_VALUE) {
                            long j4 = j2 + j;
                            if (j4 >= 0) {
                                j3 = j4;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } while (!compareAndSet(j2, j3));
                this.parent.m15868aa();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.m15866b((MulticastSubscription) this);
            }
        }

        void onNext(T t) {
            if (get() != Long.MIN_VALUE) {
                this.emitted++;
                this.actual.onNext(t);
            }
        }

        void onError(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.actual.onError(th);
            }
        }

        void onComplete() {
            if (get() != Long.MIN_VALUE) {
                this.actual.onComplete();
            }
        }
    }
}
