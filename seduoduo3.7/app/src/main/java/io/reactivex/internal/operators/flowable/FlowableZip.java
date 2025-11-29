package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableZip<T, R> extends Flowable<R> {

    /* renamed from: b */
    public final Publisher<? extends T>[] f37348b;

    /* renamed from: c */
    public final Iterable<? extends Publisher<? extends T>> f37349c;

    /* renamed from: d */
    public final Function<? super Object[], ? extends R> f37350d;

    /* renamed from: e */
    public final int f37351e;

    /* renamed from: f */
    public final boolean f37352f;

    public FlowableZip(Publisher<? extends T>[] publisherArr, Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.f37348b = publisherArr;
        this.f37349c = iterable;
        this.f37350d = function;
        this.f37351e = i;
        this.f37352f = z;
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        int i;
        Publisher<? extends T>[] publisherArr = this.f37348b;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            i = 0;
            for (Publisher<? extends T> publisher : this.f37349c) {
                if (i == publisherArr.length) {
                    Publisher<? extends T>[] publisherArr2 = new Publisher[(i >> 2) + i];
                    System.arraycopy(publisherArr, 0, publisherArr2, 0, i);
                    publisherArr = publisherArr2;
                }
                i++;
                publisherArr[i] = publisher;
            }
        } else {
            i = publisherArr.length;
        }
        if (i == 0) {
            EmptySubscription.m4717a(subscriber);
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(subscriber, this.f37350d, i, this.f37351e, this.f37352f);
        subscriber.mo289a((Subscription) zipCoordinator);
        zipCoordinator.m5241a(publisherArr, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ZipSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {

        /* renamed from: a */
        public final ZipCoordinator<T, R> f37361a;

        /* renamed from: b */
        public final int f37362b;

        /* renamed from: c */
        public final int f37363c;

        /* renamed from: d */
        public SimpleQueue<T> f37364d;

        /* renamed from: e */
        public long f37365e;

        /* renamed from: f */
        public volatile boolean f37366f;

        /* renamed from: g */
        public int f37367g;

        public ZipSubscriber(ZipCoordinator<T, R> zipCoordinator, int i) {
            this.f37361a = zipCoordinator;
            this.f37362b = i;
            this.f37363c = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4706a((AtomicReference<Subscription>) this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(7);
                    if (a == 1) {
                        this.f37367g = a;
                        this.f37364d = queueSubscription;
                        this.f37366f = true;
                        this.f37361a.m5239c();
                        return;
                    } else if (a == 2) {
                        this.f37367g = a;
                        this.f37364d = queueSubscription;
                        subscription.mo287c(this.f37362b);
                        return;
                    }
                }
                this.f37364d = new SpscArrayQueue(this.f37362b);
                subscription.mo287c(this.f37362b);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f37366f = true;
            this.f37361a.m5239c();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (this.f37367g != 1) {
                long j2 = this.f37365e + j;
                if (j2 >= this.f37363c) {
                    this.f37365e = 0L;
                    get().mo287c(j2);
                    return;
                }
                this.f37365e = j2;
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (this.f37367g != 2) {
                this.f37364d.offer(t);
            }
            this.f37361a.m5239c();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f37361a.m5242a(this, th);
        }
    }

    /* loaded from: classes2.dex */
    static final class ZipCoordinator<T, R> extends AtomicInteger implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f37353a;

        /* renamed from: b */
        public final ZipSubscriber<T, R>[] f37354b;

        /* renamed from: c */
        public final Function<? super Object[], ? extends R> f37355c;

        /* renamed from: d */
        public final AtomicLong f37356d;

        /* renamed from: e */
        public final AtomicThrowable f37357e;

        /* renamed from: f */
        public final boolean f37358f;

        /* renamed from: g */
        public volatile boolean f37359g;

        /* renamed from: h */
        public final Object[] f37360h;

        public ZipCoordinator(Subscriber<? super R> subscriber, Function<? super Object[], ? extends R> function, int i, int i2, boolean z) {
            this.f37353a = subscriber;
            this.f37355c = function;
            this.f37358f = z;
            ZipSubscriber<T, R>[] zipSubscriberArr = new ZipSubscriber[i];
            for (int i3 = 0; i3 < i; i3++) {
                zipSubscriberArr[i3] = new ZipSubscriber<>(this, i2);
            }
            this.f37360h = new Object[i];
            this.f37354b = zipSubscriberArr;
            this.f37356d = new AtomicLong();
            this.f37357e = new AtomicThrowable();
        }

        /* renamed from: a */
        public void m5241a(Publisher<? extends T>[] publisherArr, int i) {
            ZipSubscriber<T, R>[] zipSubscriberArr = this.f37354b;
            for (int i2 = 0; i2 < i && !this.f37359g; i2++) {
                if (this.f37358f || this.f37357e.get() == null) {
                    publisherArr[i2].mo292a(zipSubscriberArr[i2]);
                } else {
                    return;
                }
            }
        }

        /* renamed from: b */
        public void m5240b() {
            for (ZipSubscriber<T, R> zipSubscriber : this.f37354b) {
                zipSubscriber.cancel();
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f37356d, j);
                m5239c();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f37359g) {
                this.f37359g = true;
                m5240b();
            }
        }

        /* renamed from: a */
        public void m5242a(ZipSubscriber<T, R> zipSubscriber, Throwable th) {
            if (this.f37357e.m4696a(th)) {
                zipSubscriber.f37366f = true;
                m5239c();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* JADX WARN: Code restructure failed: missing block: B:124:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00cc, code lost:
            if (r16 != 0) goto L87;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00d0, code lost:
            if (r18.f37359g == false) goto L55;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00d2, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00d5, code lost:
            if (r18.f37358f != false) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00dd, code lost:
            if (r18.f37357e.get() == null) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00df, code lost:
            m5240b();
            r2.mo290a(r18.f37357e.m4695b());
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00eb, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00ec, code lost:
            r6 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00ed, code lost:
            if (r6 >= r4) goto L117;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00ef, code lost:
            r0 = r3[r6];
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00f3, code lost:
            if (r5[r6] != null) goto L118;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00f5, code lost:
            r10 = r0.f37366f;
            r0 = r0.f37364d;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00f9, code lost:
            if (r0 == null) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00fb, code lost:
            r0 = r0.poll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0100, code lost:
            r0 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x0101, code lost:
            if (r0 != null) goto L71;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0103, code lost:
            r11 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0105, code lost:
            r11 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x0106, code lost:
            if (r10 == false) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0108, code lost:
            if (r11 == false) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x010a, code lost:
            m5240b();
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0115, code lost:
            if (r18.f37357e.get() == null) goto L77;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x0117, code lost:
            r2.mo290a(r18.f37357e.m4695b());
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0121, code lost:
            r2.mo288c();
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0124, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0125, code lost:
            if (r11 != false) goto L119;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0127, code lost:
            r5[r6] = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x012a, code lost:
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x012b, code lost:
            io.reactivex.exceptions.Exceptions.m5628b(r0);
            r18.f37357e.m4696a(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x0135, code lost:
            if (r18.f37358f == false) goto L106;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0137, code lost:
            m5240b();
            r2.mo290a(r18.f37357e.m4695b());
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x0143, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0144, code lost:
            r6 = r6 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x014b, code lost:
            if (r12 == 0) goto L95;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x014d, code lost:
            r0 = r3.length;
            r6 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x014f, code lost:
            if (r6 >= r0) goto L122;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x0151, code lost:
            r3[r6].mo287c(r12);
            r6 = r6 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x0160, code lost:
            if (r8 == Long.MAX_VALUE) goto L95;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x0162, code lost:
            r18.f37356d.addAndGet(-r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x0168, code lost:
            r7 = addAndGet(-r7);
         */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5239c() {
            /*
                Method dump skipped, instructions count: 368
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableZip.ZipCoordinator.m5239c():void");
        }
    }
}
