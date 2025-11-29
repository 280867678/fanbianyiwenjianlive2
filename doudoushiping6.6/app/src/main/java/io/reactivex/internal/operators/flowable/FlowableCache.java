package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.C18527h;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableCache<T> extends AbstractC17985a<T, T> {

    /* renamed from: c */
    final C17936a<T> f56727c;

    /* renamed from: d */
    final AtomicBoolean f56728d = new AtomicBoolean();

    public FlowableCache(AbstractC18536j<T> jVar, int i) {
        super(jVar);
        this.f56727c = new C17936a<>(jVar, i);
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        boolean z;
        ReplaySubscription<T> replaySubscription = new ReplaySubscription<>(cVar, this.f56727c);
        cVar.onSubscribe(replaySubscription);
        if (!this.f56727c.m16903a((ReplaySubscription) replaySubscription) || replaySubscription.requested.get() != Long.MIN_VALUE) {
            z = true;
        } else {
            this.f56727c.m16902b(replaySubscription);
            z = false;
        }
        if (!this.f56728d.get() && this.f56728d.compareAndSet(false, true)) {
            this.f56727c.m16904a();
        }
        if (z) {
            replaySubscription.replay();
        }
    }

    /* renamed from: T */
    boolean m16907T() {
        return this.f56727c.f56735f;
    }

    /* renamed from: U */
    boolean m16906U() {
        return this.f56727c.f56734c.get().length != 0;
    }

    /* renamed from: V */
    int m16905V() {
        return this.f56727c.m16554c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableCache$a */
    /* loaded from: classes.dex */
    public static final class C17936a<T> extends C18527h implements AbstractC18541o<T> {

        /* renamed from: d */
        static final ReplaySubscription[] f56730d = new ReplaySubscription[0];

        /* renamed from: e */
        static final ReplaySubscription[] f56731e = new ReplaySubscription[0];

        /* renamed from: a */
        final AbstractC18536j<T> f56732a;

        /* renamed from: b */
        final AtomicReference<AbstractC20361d> f56733b = new AtomicReference<>();

        /* renamed from: c */
        final AtomicReference<ReplaySubscription<T>[]> f56734c = new AtomicReference<>(f56730d);

        /* renamed from: f */
        volatile boolean f56735f;

        /* renamed from: g */
        boolean f56736g;

        C17936a(AbstractC18536j<T> jVar, int i) {
            super(i);
            this.f56732a = jVar;
        }

        /* renamed from: a */
        public boolean m16903a(ReplaySubscription<T> replaySubscription) {
            ReplaySubscription<T>[] replaySubscriptionArr;
            ReplaySubscription<T>[] replaySubscriptionArr2;
            do {
                replaySubscriptionArr = this.f56734c.get();
                if (replaySubscriptionArr == f56731e) {
                    return false;
                }
                int length = replaySubscriptionArr.length;
                replaySubscriptionArr2 = new ReplaySubscription[length + 1];
                System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr2, 0, length);
                replaySubscriptionArr2[length] = replaySubscription;
            } while (!this.f56734c.compareAndSet(replaySubscriptionArr, replaySubscriptionArr2));
            return true;
        }

        /* renamed from: b */
        public void m16902b(ReplaySubscription<T> replaySubscription) {
            ReplaySubscription<T>[] replaySubscriptionArr;
            ReplaySubscription<T>[] replaySubscriptionArr2;
            do {
                replaySubscriptionArr = this.f56734c.get();
                int length = replaySubscriptionArr.length;
                if (length != 0) {
                    int i = -1;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        } else if (replaySubscriptionArr[i2].equals(replaySubscription)) {
                            i = i2;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (i >= 0) {
                        if (length == 1) {
                            replaySubscriptionArr2 = f56730d;
                        } else {
                            ReplaySubscription<T>[] replaySubscriptionArr3 = new ReplaySubscription[length - 1];
                            System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr3, 0, i);
                            System.arraycopy(replaySubscriptionArr, i + 1, replaySubscriptionArr3, i, (length - i) - 1);
                            replaySubscriptionArr2 = replaySubscriptionArr3;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } while (!this.f56734c.compareAndSet(replaySubscriptionArr, replaySubscriptionArr2));
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.setOnce(this.f56733b, dVar, Long.MAX_VALUE);
        }

        /* renamed from: a */
        public void m16904a() {
            this.f56732a.m16385a((AbstractC18541o) this);
            this.f56735f = true;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f56736g) {
                m16556a(NotificationLite.next(t));
                for (ReplaySubscription<T> replaySubscription : this.f56734c.get()) {
                    replaySubscription.replay();
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (!this.f56736g) {
                this.f56736g = true;
                m16556a(NotificationLite.error(th));
                SubscriptionHelper.cancel(this.f56733b);
                for (ReplaySubscription<T> replaySubscription : this.f56734c.getAndSet(f56731e)) {
                    replaySubscription.replay();
                }
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f56736g) {
                this.f56736g = true;
                m16556a(NotificationLite.complete());
                SubscriptionHelper.cancel(this.f56733b);
                for (ReplaySubscription<T> replaySubscription : this.f56734c.getAndSet(f56731e)) {
                    replaySubscription.replay();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class ReplaySubscription<T> extends AtomicInteger implements AbstractC20361d {

        /* renamed from: a */
        private static final long f56729a = Long.MIN_VALUE;
        private static final long serialVersionUID = -2557562030197141021L;
        final AbstractC20360c<? super T> child;
        Object[] currentBuffer;
        int currentIndexInBuffer;
        long emitted;
        int index;
        final AtomicLong requested = new AtomicLong();
        final C17936a<T> state;

        ReplaySubscription(AbstractC20360c<? super T> cVar, C17936a<T> aVar) {
            this.child = cVar;
            this.state = aVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16575b(this.requested, j);
                replay();
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (this.requested.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.state.m16902b(this);
            }
        }

        public void replay() {
            if (getAndIncrement() == 0) {
                AbstractC20360c<? super T> cVar = this.child;
                AtomicLong atomicLong = this.requested;
                long j = this.emitted;
                int i = 1;
                int i2 = 1;
                while (true) {
                    long j2 = atomicLong.get();
                    if (j2 != Long.MIN_VALUE) {
                        int c = this.state.m16554c();
                        if (c != 0) {
                            Object[] objArr = this.currentBuffer;
                            if (objArr == null) {
                                objArr = this.state.m16555b();
                                this.currentBuffer = objArr;
                            }
                            int length = objArr.length - i;
                            int i3 = this.index;
                            int i4 = this.currentIndexInBuffer;
                            while (i3 < c && j != j2) {
                                if (atomicLong.get() != Long.MIN_VALUE) {
                                    if (i4 == length) {
                                        objArr = (Object[]) objArr[length];
                                        i4 = 0;
                                    }
                                    if (!NotificationLite.accept(objArr[i4], cVar)) {
                                        i4++;
                                        i3++;
                                        j++;
                                    } else {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            }
                            if (atomicLong.get() != Long.MIN_VALUE) {
                                if (j2 == j) {
                                    Object obj = objArr[i4];
                                    if (NotificationLite.isComplete(obj)) {
                                        cVar.onComplete();
                                        return;
                                    } else if (NotificationLite.isError(obj)) {
                                        cVar.onError(NotificationLite.getError(obj));
                                        return;
                                    }
                                }
                                this.index = i3;
                                this.currentIndexInBuffer = i4;
                                this.currentBuffer = objArr;
                            } else {
                                return;
                            }
                        }
                        this.emitted = j;
                        i2 = addAndGet(-i2);
                        if (i2 != 0) {
                            i = 1;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
