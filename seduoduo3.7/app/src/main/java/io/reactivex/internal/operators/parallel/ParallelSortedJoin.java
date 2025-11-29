package io.reactivex.internal.operators.parallel;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelSortedJoin<T> extends Flowable<T> {

    /* renamed from: b */
    public final ParallelFlowable<List<T>> f39338b;

    /* renamed from: c */
    public final Comparator<? super T> f39339c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class SortedJoinInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<List<T>> {

        /* renamed from: a */
        public final SortedJoinSubscription<T> f39340a;

        /* renamed from: b */
        public final int f39341b;

        public SortedJoinInnerSubscriber(SortedJoinSubscription<T> sortedJoinSubscription, int i) {
            this.f39340a = sortedJoinSubscription;
            this.f39341b = i;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo291a(Object obj) {
            m4848a((List) ((List) obj));
        }

        /* renamed from: b */
        public void m4847b() {
            SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
        }

        /* renamed from: a */
        public void m4848a(List<T> list) {
            this.f39340a.m4845a(list, this.f39341b);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f39340a.m4846a(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        SortedJoinSubscription sortedJoinSubscription = new SortedJoinSubscription(subscriber, this.f39338b.mo4608a(), this.f39339c);
        subscriber.mo289a((Subscription) sortedJoinSubscription);
        this.f39338b.mo4607a(sortedJoinSubscription.f39343b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class SortedJoinSubscription<T> extends AtomicInteger implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f39342a;

        /* renamed from: b */
        public final SortedJoinInnerSubscriber<T>[] f39343b;

        /* renamed from: c */
        public final List<T>[] f39344c;

        /* renamed from: d */
        public final int[] f39345d;

        /* renamed from: e */
        public final Comparator<? super T> f39346e;

        /* renamed from: g */
        public volatile boolean f39348g;

        /* renamed from: f */
        public final AtomicLong f39347f = new AtomicLong();

        /* renamed from: h */
        public final AtomicInteger f39349h = new AtomicInteger();

        /* renamed from: i */
        public final AtomicReference<Throwable> f39350i = new AtomicReference<>();

        public SortedJoinSubscription(Subscriber<? super T> subscriber, int i, Comparator<? super T> comparator) {
            this.f39342a = subscriber;
            this.f39346e = comparator;
            SortedJoinInnerSubscriber<T>[] sortedJoinInnerSubscriberArr = new SortedJoinInnerSubscriber[i];
            for (int i2 = 0; i2 < i; i2++) {
                sortedJoinInnerSubscriberArr[i2] = new SortedJoinInnerSubscriber<>(this, i2);
            }
            this.f39343b = sortedJoinInnerSubscriberArr;
            this.f39344c = new List[i];
            this.f39345d = new int[i];
            this.f39349h.lazySet(i);
        }

        /* renamed from: a */
        public void m4845a(List<T> list, int i) {
            this.f39344c[i] = list;
            if (this.f39349h.decrementAndGet() == 0) {
                m4843c();
            }
        }

        /* renamed from: b */
        public void m4844b() {
            for (SortedJoinInnerSubscriber<T> sortedJoinInnerSubscriber : this.f39343b) {
                sortedJoinInnerSubscriber.m4847b();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f39347f, j);
                if (this.f39349h.get() == 0) {
                    m4843c();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f39348g) {
                this.f39348g = true;
                m4844b();
                if (getAndIncrement() == 0) {
                    Arrays.fill(this.f39344c, (Object) null);
                }
            }
        }

        /* renamed from: a */
        public void m4846a(Throwable th) {
            if (this.f39350i.compareAndSet(null, th)) {
                m4843c();
            } else if (th != this.f39350i.get()) {
                RxJavaPlugins.m4582b(th);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x00a3, code lost:
            if (r15 != 0) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00a7, code lost:
            if (r18.f39348g == false) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00a9, code lost:
            java.util.Arrays.fill(r3, (java.lang.Object) null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00ac, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00ad, code lost:
            r5 = r18.f39350i.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00b5, code lost:
            if (r5 == null) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00b7, code lost:
            m4844b();
            java.util.Arrays.fill(r3, (java.lang.Object) null);
            r2.mo290a(r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00c0, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00c1, code lost:
            r5 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00c2, code lost:
            if (r5 >= r4) goto L88;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00cc, code lost:
            if (r0[r5] == r3[r5].size()) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00ce, code lost:
            r16 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00d1, code lost:
            r5 = r5 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00d4, code lost:
            r16 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00d6, code lost:
            if (r16 == false) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00d8, code lost:
            java.util.Arrays.fill(r3, (java.lang.Object) null);
            r2.mo288c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00de, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00e3, code lost:
            if (r11 == 0) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00ec, code lost:
            if (r7 == Long.MAX_VALUE) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00ee, code lost:
            r18.f39347f.addAndGet(-r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00f4, code lost:
            r5 = get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00f8, code lost:
            if (r5 != r6) goto L81;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00fa, code lost:
            r5 = addAndGet(-r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x00ff, code lost:
            if (r5 != 0) goto L82;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0101, code lost:
            return;
         */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m4843c() {
            /*
                Method dump skipped, instructions count: 261
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelSortedJoin.SortedJoinSubscription.m4843c():void");
        }
    }
}
