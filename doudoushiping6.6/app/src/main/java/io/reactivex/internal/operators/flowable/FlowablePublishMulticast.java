package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.C18533n;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowablePublishMulticast<T, R> extends AbstractC17985a<T, R> {

    /* renamed from: c */
    final AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<? extends R>> f56907c;

    /* renamed from: d */
    final int f56908d;

    /* renamed from: e */
    final boolean f56909e;

    public FlowablePublishMulticast(AbstractC18536j<T> jVar, AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<? extends R>> hVar, int i, boolean z) {
        super(jVar);
        this.f56907c = hVar;
        this.f56908d = i;
        this.f56909e = z;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        C17963a aVar = new C17963a(this.f56908d, this.f56909e);
        try {
            ((AbstractC20359b) C17871a.m16931a(this.f56907c.apply(aVar), "selector returned a null Publisher")).subscribe(new C17964b(cVar, aVar));
            this.f57088b.m16385a((AbstractC18541o) aVar);
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptySubscription.error(th, cVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.FlowablePublishMulticast$b */
    /* loaded from: classes.dex */
    static final class C17964b<R> implements AbstractC18541o<R>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super R> f56923a;

        /* renamed from: b */
        final C17963a<?> f56924b;

        /* renamed from: c */
        AbstractC20361d f56925c;

        C17964b(AbstractC20360c<? super R> cVar, C17963a<?> aVar) {
            this.f56923a = cVar;
            this.f56924b = aVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f56925c, dVar)) {
                this.f56925c = dVar;
                this.f56923a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(R r) {
            this.f56923a.onNext(r);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.f56923a.onError(th);
            this.f56924b.dispose();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.f56923a.onComplete();
            this.f56924b.dispose();
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f56925c.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f56925c.cancel();
            this.f56924b.dispose();
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.FlowablePublishMulticast$a */
    /* loaded from: classes.dex */
    static final class C17963a<T> extends AbstractC18536j<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: b */
        static final MulticastSubscription[] f56910b = new MulticastSubscription[0];

        /* renamed from: c */
        static final MulticastSubscription[] f56911c = new MulticastSubscription[0];

        /* renamed from: f */
        final int f56914f;

        /* renamed from: g */
        final int f56915g;

        /* renamed from: h */
        final boolean f56916h;

        /* renamed from: j */
        volatile AbstractC17831o<T> f56918j;

        /* renamed from: k */
        int f56919k;

        /* renamed from: l */
        volatile boolean f56920l;

        /* renamed from: m */
        Throwable f56921m;

        /* renamed from: n */
        int f56922n;

        /* renamed from: d */
        final AtomicInteger f56912d = new AtomicInteger();

        /* renamed from: i */
        final AtomicReference<AbstractC20361d> f56917i = new AtomicReference<>();

        /* renamed from: e */
        final AtomicReference<MulticastSubscription<T>[]> f56913e = new AtomicReference<>(f56910b);

        C17963a(int i, boolean z) {
            this.f56914f = i;
            this.f56915g = i - (i >> 2);
            this.f56916h = z;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.setOnce(this.f56917i, dVar)) {
                if (dVar instanceof AbstractC17828l) {
                    AbstractC17828l lVar = (AbstractC17828l) dVar;
                    int requestFusion = lVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.f56919k = requestFusion;
                        this.f56918j = lVar;
                        this.f56920l = true;
                        m16863T();
                        return;
                    } else if (requestFusion == 2) {
                        this.f56919k = requestFusion;
                        this.f56918j = lVar;
                        C18533n.m16523a(dVar, this.f56914f);
                        return;
                    }
                }
                this.f56918j = C18533n.m16529a(this.f56914f);
                C18533n.m16523a(dVar, this.f56914f);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            AbstractC17831o<T> oVar;
            SubscriptionHelper.cancel(this.f56917i);
            if (this.f56912d.getAndIncrement() == 0 && (oVar = this.f56918j) != null) {
                oVar.clear();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return SubscriptionHelper.isCancelled(this.f56917i.get());
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f56920l) {
                if (this.f56919k != 0 || this.f56918j.offer(t)) {
                    m16863T();
                    return;
                }
                this.f56917i.get().cancel();
                onError(new MissingBackpressureException());
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f56920l) {
                C17793a.m17090a(th);
                return;
            }
            this.f56921m = th;
            this.f56920l = true;
            m16863T();
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f56920l) {
                this.f56920l = true;
                m16863T();
            }
        }

        /* renamed from: a */
        boolean m16861a(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription<T>[] multicastSubscriptionArr;
            MulticastSubscription<T>[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = this.f56913e.get();
                if (multicastSubscriptionArr == f56911c) {
                    return false;
                }
                int length = multicastSubscriptionArr.length;
                multicastSubscriptionArr2 = new MulticastSubscription[length + 1];
                System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
                multicastSubscriptionArr2[length] = multicastSubscription;
            } while (!this.f56913e.compareAndSet(multicastSubscriptionArr, multicastSubscriptionArr2));
            return true;
        }

        /* renamed from: b */
        void m16860b(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription<T>[] multicastSubscriptionArr;
            MulticastSubscription<T>[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = this.f56913e.get();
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
                        if (length == 1) {
                            multicastSubscriptionArr2 = f56910b;
                        } else {
                            MulticastSubscription<T>[] multicastSubscriptionArr3 = new MulticastSubscription[length - 1];
                            System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr3, 0, i);
                            System.arraycopy(multicastSubscriptionArr, i + 1, multicastSubscriptionArr3, i, (length - i) - 1);
                            multicastSubscriptionArr2 = multicastSubscriptionArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.f56913e.compareAndSet(multicastSubscriptionArr, multicastSubscriptionArr2));
        }

        @Override // io.reactivex.AbstractC18536j
        /* renamed from: d */
        protected void mo15812d(AbstractC20360c<? super T> cVar) {
            MulticastSubscription<T> multicastSubscription = new MulticastSubscription<>(cVar, this);
            cVar.onSubscribe(multicastSubscription);
            if (!m16861a((MulticastSubscription) multicastSubscription)) {
                Throwable th = this.f56921m;
                if (th != null) {
                    cVar.onError(th);
                } else {
                    cVar.onComplete();
                }
            } else if (multicastSubscription.isCancelled()) {
                m16860b((MulticastSubscription) multicastSubscription);
            } else {
                m16863T();
            }
        }

        /* renamed from: T */
        void m16863T() {
            AtomicReference<MulticastSubscription<T>[]> atomicReference;
            Throwable th;
            Throwable th2;
            if (this.f56912d.getAndIncrement() == 0) {
                AbstractC17831o<T> oVar = this.f56918j;
                int i = this.f56922n;
                int i2 = this.f56915g;
                boolean z = this.f56919k != 1;
                AtomicReference<MulticastSubscription<T>[]> atomicReference2 = this.f56913e;
                MulticastSubscription<T>[] multicastSubscriptionArr = atomicReference2.get();
                int i3 = i;
                int i4 = 1;
                while (true) {
                    int length = multicastSubscriptionArr.length;
                    if (oVar == null || length == 0) {
                        atomicReference = atomicReference2;
                    } else {
                        long j = Long.MAX_VALUE;
                        int i5 = length;
                        long j2 = Long.MAX_VALUE;
                        for (MulticastSubscription<T> multicastSubscription : multicastSubscriptionArr) {
                            atomicReference2 = atomicReference2;
                            long j3 = multicastSubscription.get() - multicastSubscription.emitted;
                            if (j3 == Long.MIN_VALUE) {
                                i5--;
                            } else if (j2 > j3) {
                                j2 = j3;
                            }
                        }
                        atomicReference = atomicReference2;
                        long j4 = 0;
                        if (i5 == 0) {
                            j2 = 0;
                        }
                        while (j2 != j4) {
                            if (isDisposed()) {
                                oVar.clear();
                                return;
                            }
                            boolean z2 = this.f56920l;
                            if (!z2 || this.f56916h || (th2 = this.f56921m) == null) {
                                try {
                                    T poll = oVar.poll();
                                    boolean z3 = poll == null;
                                    if (z2 && z3) {
                                        Throwable th3 = this.f56921m;
                                        if (th3 != null) {
                                            m16859b(th3);
                                            return;
                                        } else {
                                            m16862U();
                                            return;
                                        }
                                    } else if (z3) {
                                        break;
                                    } else {
                                        int length2 = multicastSubscriptionArr.length;
                                        int i6 = 0;
                                        boolean z4 = false;
                                        while (i6 < length2) {
                                            MulticastSubscription<T> multicastSubscription2 = multicastSubscriptionArr[i6];
                                            long j5 = multicastSubscription2.get();
                                            if (j5 != Long.MIN_VALUE) {
                                                if (j5 != j) {
                                                    multicastSubscription2.emitted++;
                                                }
                                                multicastSubscription2.actual.onNext(poll);
                                            } else {
                                                z4 = true;
                                            }
                                            i6++;
                                            j = Long.MAX_VALUE;
                                        }
                                        j2--;
                                        if (z && (i3 = i3 + 1) == i2) {
                                            this.f56917i.get().request(i2);
                                            i3 = 0;
                                        }
                                        MulticastSubscription<T>[] multicastSubscriptionArr2 = atomicReference.get();
                                        if (z4 || multicastSubscriptionArr2 != multicastSubscriptionArr) {
                                            multicastSubscriptionArr = multicastSubscriptionArr2;
                                            break;
                                        } else {
                                            j4 = 0;
                                            j = Long.MAX_VALUE;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    C17797a.m17024b(th4);
                                    SubscriptionHelper.cancel(this.f56917i);
                                    m16859b(th4);
                                    return;
                                }
                            } else {
                                m16859b(th2);
                                return;
                            }
                        }
                        if (j2 == j4) {
                            if (isDisposed()) {
                                oVar.clear();
                                return;
                            }
                            boolean z5 = this.f56920l;
                            if (z5 && !this.f56916h && (th = this.f56921m) != null) {
                                m16859b(th);
                                return;
                            } else if (z5 && oVar.isEmpty()) {
                                Throwable th5 = this.f56921m;
                                if (th5 != null) {
                                    m16859b(th5);
                                    return;
                                } else {
                                    m16862U();
                                    return;
                                }
                            }
                        }
                    }
                    this.f56922n = i3;
                    i4 = this.f56912d.addAndGet(-i4);
                    if (i4 != 0) {
                        if (oVar == null) {
                            oVar = this.f56918j;
                        }
                        multicastSubscriptionArr = atomicReference.get();
                        atomicReference2 = atomicReference;
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: b */
        void m16859b(Throwable th) {
            MulticastSubscription<T>[] andSet;
            for (MulticastSubscription<T> multicastSubscription : this.f56913e.getAndSet(f56911c)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.actual.onError(th);
                }
            }
        }

        /* renamed from: U */
        void m16862U() {
            MulticastSubscription<T>[] andSet;
            for (MulticastSubscription<T> multicastSubscription : this.f56913e.getAndSet(f56911c)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.actual.onComplete();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class MulticastSubscription<T> extends AtomicLong implements AbstractC20361d {
        private static final long serialVersionUID = 8664815189257569791L;
        final AbstractC20360c<? super T> actual;
        long emitted;
        final C17963a<T> parent;

        MulticastSubscription(AbstractC20360c<? super T> cVar, C17963a<T> aVar) {
            this.actual = cVar;
            this.parent = aVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16575b(this, j);
                this.parent.m16863T();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.m16860b((MulticastSubscription) this);
                this.parent.m16863T();
            }
        }

        public boolean isCancelled() {
            return get() == Long.MIN_VALUE;
        }
    }
}
