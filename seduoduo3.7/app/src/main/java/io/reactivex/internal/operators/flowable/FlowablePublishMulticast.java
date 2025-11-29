package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowablePublishMulticast<T, R> extends AbstractFlowableWithUpstream<T, R> {

    /* renamed from: c */
    public final Function<? super Flowable<T>, ? extends Publisher<? extends R>> f36727c;

    /* renamed from: d */
    public final int f36728d;

    /* renamed from: e */
    public final boolean f36729e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class MulticastSubscription<T> extends AtomicLong implements Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f36743a;

        /* renamed from: b */
        public final MulticastProcessor<T> f36744b;

        /* renamed from: c */
        public long f36745c;

        public MulticastSubscription(Subscriber<? super T> subscriber, MulticastProcessor<T> multicastProcessor) {
            this.f36743a = subscriber;
            this.f36744b = multicastProcessor;
        }

        /* renamed from: b */
        public boolean m5353b() {
            return get() == Long.MIN_VALUE;
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4691b(this, j);
                this.f36744b.m5354l();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f36744b.m5357b(this);
                this.f36744b.m5354l();
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        MulticastProcessor multicastProcessor = new MulticastProcessor(this.f36728d, this.f36729e);
        try {
            Publisher<? extends R> apply = this.f36727c.apply(multicastProcessor);
            ObjectHelper.m5573a(apply, "selector returned a null Publisher");
            apply.mo292a(new OutputCanceller(subscriber, multicastProcessor));
            this.f35855b.m5745a((FlowableSubscriber) multicastProcessor);
        } catch (Throwable th) {
            Exceptions.m5628b(th);
            EmptySubscription.m4718a(th, subscriber);
        }
    }

    /* loaded from: classes2.dex */
    static final class OutputCanceller<R> implements FlowableSubscriber<R>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f36746a;

        /* renamed from: b */
        public final MulticastProcessor<?> f36747b;

        /* renamed from: c */
        public Subscription f36748c;

        public OutputCanceller(Subscriber<? super R> subscriber, MulticastProcessor<?> multicastProcessor) {
            this.f36746a = subscriber;
            this.f36747b = multicastProcessor;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f36748c, subscription)) {
                this.f36748c = subscription;
                this.f36746a.mo289a((Subscription) this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36746a.mo288c();
            this.f36747b.mo124a();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f36748c.cancel();
            this.f36747b.mo124a();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f36748c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(R r) {
            this.f36746a.mo291a((Subscriber<? super R>) r);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36746a.mo290a(th);
            this.f36747b.mo124a();
        }
    }

    /* loaded from: classes2.dex */
    static final class MulticastProcessor<T> extends Flowable<T> implements FlowableSubscriber<T>, Disposable {

        /* renamed from: b */
        public static final MulticastSubscription[] f36730b = new MulticastSubscription[0];

        /* renamed from: c */
        public static final MulticastSubscription[] f36731c = new MulticastSubscription[0];

        /* renamed from: f */
        public final int f36734f;

        /* renamed from: g */
        public final int f36735g;

        /* renamed from: h */
        public final boolean f36736h;

        /* renamed from: j */
        public volatile SimpleQueue<T> f36738j;

        /* renamed from: k */
        public int f36739k;

        /* renamed from: l */
        public volatile boolean f36740l;

        /* renamed from: m */
        public Throwable f36741m;

        /* renamed from: n */
        public int f36742n;

        /* renamed from: d */
        public final AtomicInteger f36732d = new AtomicInteger();

        /* renamed from: i */
        public final AtomicReference<Subscription> f36737i = new AtomicReference<>();

        /* renamed from: e */
        public final AtomicReference<MulticastSubscription<T>[]> f36733e = new AtomicReference<>(f36730b);

        public MulticastProcessor(int i, boolean z) {
            this.f36734f = i;
            this.f36735g = i - (i >> 2);
            this.f36736h = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4706a(this.f36737i, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int a = queueSubscription.mo4461a(3);
                    if (a == 1) {
                        this.f36739k = a;
                        this.f36738j = queueSubscription;
                        this.f36740l = true;
                        m5354l();
                        return;
                    } else if (a == 2) {
                        this.f36739k = a;
                        this.f36738j = queueSubscription;
                        QueueDrainHelper.m4628a(subscription, this.f36734f);
                        return;
                    }
                }
                this.f36738j = QueueDrainHelper.m4634a(this.f36734f);
                QueueDrainHelper.m4628a(subscription, this.f36734f);
            }
        }

        /* renamed from: b */
        public void m5357b(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription<T>[] multicastSubscriptionArr;
            MulticastSubscription<T>[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = this.f36733e.get();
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
                            multicastSubscriptionArr2 = f36730b;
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
            } while (!this.f36733e.compareAndSet(multicastSubscriptionArr, multicastSubscriptionArr2));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f36740l) {
                this.f36740l = true;
                m5354l();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f36737i.get() == SubscriptionHelper.CANCELLED;
        }

        /* renamed from: k */
        public void m5355k() {
            MulticastSubscription<T>[] andSet;
            for (MulticastSubscription<T> multicastSubscription : this.f36733e.getAndSet(f36731c)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.f36743a.mo288c();
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:129:?, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x00ea, code lost:
            r8 = r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x00fa, code lost:
            if (r7 != 0) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0100, code lost:
            if (mo123d() == false) goto L81;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0102, code lost:
            r0.clear();
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0105, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0106, code lost:
            r5 = r24.f36740l;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x0108, code lost:
            if (r5 == false) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x010c, code lost:
            if (r24.f36736h != false) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:85:0x010e, code lost:
            r6 = r24.f36741m;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0110, code lost:
            if (r6 == null) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x0112, code lost:
            m5356b(r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0115, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x0116, code lost:
            if (r5 == false) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x011c, code lost:
            if (r0.isEmpty() == false) goto L98;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x011e, code lost:
            r0 = r24.f36741m;
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x0120, code lost:
            if (r0 == null) goto L95;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x0122, code lost:
            m5356b(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x0126, code lost:
            m5355k();
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x0129, code lost:
            return;
         */
        /* renamed from: l */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void m5354l() {
            /*
                Method dump skipped, instructions count: 328
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowablePublishMulticast.MulticastProcessor.m5354l():void");
        }

        @Override // io.reactivex.Flowable
        /* renamed from: b */
        public void mo4536b(Subscriber<? super T> subscriber) {
            MulticastSubscription<T> multicastSubscription = new MulticastSubscription<>(subscriber, this);
            subscriber.mo289a((Subscription) multicastSubscription);
            if (!m5358a((MulticastSubscription) multicastSubscription)) {
                Throwable th = this.f36741m;
                if (th != null) {
                    subscriber.mo290a(th);
                } else {
                    subscriber.mo288c();
                }
            } else if (multicastSubscription.m5353b()) {
                m5357b(multicastSubscription);
            } else {
                m5354l();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            SimpleQueue<T> simpleQueue;
            SubscriptionHelper.m4709a(this.f36737i);
            if (this.f36732d.getAndIncrement() == 0 && (simpleQueue = this.f36738j) != null) {
                simpleQueue.clear();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!this.f36740l) {
                if (this.f36739k != 0 || this.f36738j.offer(t)) {
                    m5354l();
                    return;
                }
                this.f36737i.get().cancel();
                mo290a((Throwable) new MissingBackpressureException());
            }
        }

        /* renamed from: b */
        public void m5356b(Throwable th) {
            MulticastSubscription<T>[] andSet;
            for (MulticastSubscription<T> multicastSubscription : this.f36733e.getAndSet(f36731c)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.f36743a.mo290a(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36740l) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f36741m = th;
            this.f36740l = true;
            m5354l();
        }

        /* renamed from: a */
        public boolean m5358a(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription<T>[] multicastSubscriptionArr;
            MulticastSubscription<T>[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = this.f36733e.get();
                if (multicastSubscriptionArr == f36731c) {
                    return false;
                }
                int length = multicastSubscriptionArr.length;
                multicastSubscriptionArr2 = new MulticastSubscription[length + 1];
                System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
                multicastSubscriptionArr2[length] = multicastSubscription;
            } while (!this.f36733e.compareAndSet(multicastSubscriptionArr, multicastSubscriptionArr2));
            return true;
        }
    }
}
