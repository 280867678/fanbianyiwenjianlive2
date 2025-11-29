package io.reactivex.internal.operators.parallel;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.p470e.C17793a;
import io.reactivex.parallel.AbstractC18562a;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class ParallelSortedJoin<T> extends AbstractC18536j<T> {

    /* renamed from: b */
    final AbstractC18562a<List<T>> f58538b;

    /* renamed from: c */
    final Comparator<? super T> f58539c;

    public ParallelSortedJoin(AbstractC18562a<List<T>> aVar, Comparator<? super T> comparator) {
        this.f58538b = aVar;
        this.f58539c = comparator;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        SortedJoinSubscription sortedJoinSubscription = new SortedJoinSubscription(cVar, this.f58538b.mo15940a(), this.f58539c);
        cVar.onSubscribe(sortedJoinSubscription);
        this.f58538b.mo15909a(sortedJoinSubscription.subscribers);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class SortedJoinSubscription<T> extends AtomicInteger implements AbstractC20361d {
        private static final long serialVersionUID = 3481980673745556697L;
        final AbstractC20360c<? super T> actual;
        volatile boolean cancelled;
        final Comparator<? super T> comparator;
        final int[] indexes;
        final List<T>[] lists;
        final SortedJoinInnerSubscriber<T>[] subscribers;
        final AtomicLong requested = new AtomicLong();
        final AtomicInteger remaining = new AtomicInteger();
        final AtomicReference<Throwable> error = new AtomicReference<>();

        SortedJoinSubscription(AbstractC20360c<? super T> cVar, int i, Comparator<? super T> comparator) {
            this.actual = cVar;
            this.comparator = comparator;
            SortedJoinInnerSubscriber<T>[] sortedJoinInnerSubscriberArr = new SortedJoinInnerSubscriber[i];
            for (int i2 = 0; i2 < i; i2++) {
                sortedJoinInnerSubscriberArr[i2] = new SortedJoinInnerSubscriber<>(this, i2);
            }
            this.subscribers = sortedJoinInnerSubscriberArr;
            this.lists = new List[i];
            this.indexes = new int[i];
            this.remaining.lazySet(i);
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
                if (this.remaining.get() == 0) {
                    drain();
                }
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                cancelAll();
                if (getAndIncrement() == 0) {
                    Arrays.fill(this.lists, (Object) null);
                }
            }
        }

        void cancelAll() {
            for (SortedJoinInnerSubscriber<T> sortedJoinInnerSubscriber : this.subscribers) {
                sortedJoinInnerSubscriber.cancel();
            }
        }

        void innerNext(List<T> list, int i) {
            this.lists[i] = list;
            if (this.remaining.decrementAndGet() == 0) {
                drain();
            }
        }

        void innerError(Throwable th) {
            if (this.error.compareAndSet(null, th)) {
                drain();
            } else if (th != this.error.get()) {
                C17793a.m17090a(th);
            }
        }

        void drain() {
            boolean z;
            T t;
            if (getAndIncrement() == 0) {
                AbstractC20360c<? super T> cVar = this.actual;
                List<T>[] listArr = this.lists;
                int[] iArr = this.indexes;
                int length = iArr.length;
                int i = 1;
                while (true) {
                    long j = this.requested.get();
                    long j2 = 0;
                    while (j2 != j) {
                        if (this.cancelled) {
                            Arrays.fill(listArr, (Object) null);
                            return;
                        }
                        Throwable th = this.error.get();
                        if (th != null) {
                            cancelAll();
                            Arrays.fill(listArr, (Object) null);
                            cVar.onError(th);
                            return;
                        }
                        int i2 = 0;
                        int i3 = -1;
                        Object obj = (Object) null;
                        while (i2 < length) {
                            List<T> list = listArr[i2];
                            int i4 = iArr[i2];
                            if (list.size() != i4) {
                                if (obj == null) {
                                    t = list.get(i4);
                                } else {
                                    t = list.get(i4);
                                    try {
                                        if (!(this.comparator.compare(obj, t) > 0)) {
                                        }
                                    } catch (Throwable th2) {
                                        C17797a.m17024b(th2);
                                        cancelAll();
                                        Arrays.fill(listArr, (Object) null);
                                        if (!this.error.compareAndSet(null, th2)) {
                                            C17793a.m17090a(th2);
                                        }
                                        cVar.onError(this.error.get());
                                        return;
                                    }
                                }
                                obj = (Object) t;
                                i3 = i2;
                            }
                            i2++;
                            obj = obj;
                        }
                        if (obj == null) {
                            Arrays.fill(listArr, (Object) null);
                            cVar.onComplete();
                            return;
                        }
                        cVar.onNext(obj);
                        iArr[i3] = iArr[i3] + 1;
                        j2++;
                    }
                    if (j2 == j) {
                        if (this.cancelled) {
                            Arrays.fill(listArr, (Object) null);
                            return;
                        }
                        Throwable th3 = this.error.get();
                        if (th3 != null) {
                            cancelAll();
                            Arrays.fill(listArr, (Object) null);
                            cVar.onError(th3);
                            return;
                        }
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                z = true;
                                break;
                            } else if (iArr[i5] != listArr[i5].size()) {
                                z = false;
                                break;
                            } else {
                                i5++;
                            }
                        }
                        if (z) {
                            Arrays.fill(listArr, (Object) null);
                            cVar.onComplete();
                            return;
                        }
                    }
                    if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                        this.requested.addAndGet(-j2);
                    }
                    int i6 = get();
                    if (i6 != i || (i6 = addAndGet(-i)) != 0) {
                        i = i6;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class SortedJoinInnerSubscriber<T> extends AtomicReference<AbstractC20361d> implements AbstractC18541o<List<T>> {
        private static final long serialVersionUID = 6751017204873808094L;
        final int index;
        final SortedJoinSubscription<T> parent;

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
        }

        @Override // org.p551b.AbstractC20360c
        public /* bridge */ /* synthetic */ void onNext(Object obj) {
            onNext((List) ((List) obj));
        }

        SortedJoinInnerSubscriber(SortedJoinSubscription<T> sortedJoinSubscription, int i) {
            this.parent = sortedJoinSubscription;
            this.index = i;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
        }

        public void onNext(List<T> list) {
            this.parent.innerNext(list, this.index);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        void cancel() {
            SubscriptionHelper.cancel(this);
        }
    }
}
