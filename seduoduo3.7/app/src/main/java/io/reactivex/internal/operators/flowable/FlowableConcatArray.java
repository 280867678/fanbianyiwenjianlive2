package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableConcatArray<T> extends Flowable<T> {

    /* renamed from: b */
    public final Publisher<? extends T>[] f36073b;

    /* renamed from: c */
    public final boolean f36074c;

    /* loaded from: classes2.dex */
    static final class ConcatArraySubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T> {

        /* renamed from: i */
        public final Subscriber<? super T> f36075i;

        /* renamed from: j */
        public final Publisher<? extends T>[] f36076j;

        /* renamed from: k */
        public final boolean f36077k;

        /* renamed from: l */
        public final AtomicInteger f36078l = new AtomicInteger();

        /* renamed from: m */
        public int f36079m;

        /* renamed from: n */
        public List<Throwable> f36080n;

        /* renamed from: o */
        public long f36081o;

        public ConcatArraySubscriber(Publisher<? extends T>[] publisherArr, boolean z, Subscriber<? super T> subscriber) {
            super(false);
            this.f36075i = subscriber;
            this.f36076j = publisherArr;
            this.f36077k = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            m4714b(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (this.f36078l.getAndIncrement() == 0) {
                Publisher<? extends T>[] publisherArr = this.f36076j;
                int length = publisherArr.length;
                int i = this.f36079m;
                while (i != length) {
                    Publisher<? extends T> publisher = publisherArr[i];
                    if (publisher == null) {
                        NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                        if (this.f36077k) {
                            List list = this.f36080n;
                            if (list == null) {
                                list = new ArrayList((length - i) + 1);
                                this.f36080n = list;
                            }
                            list.add(nullPointerException);
                            i++;
                        } else {
                            this.f36075i.mo290a((Throwable) nullPointerException);
                            return;
                        }
                    } else {
                        long j = this.f36081o;
                        if (j != 0) {
                            this.f36081o = 0L;
                            m4715b(j);
                        }
                        publisher.mo292a(this);
                        i++;
                        this.f36079m = i;
                        if (this.f36078l.decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
                List<Throwable> list2 = this.f36080n;
                if (list2 == null) {
                    this.f36075i.mo288c();
                } else if (list2.size() == 1) {
                    this.f36075i.mo290a(list2.get(0));
                } else {
                    this.f36075i.mo290a((Throwable) new CompositeException(list2));
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            this.f36081o++;
            this.f36075i.mo291a((Subscriber<? super T>) t);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f36077k) {
                List list = this.f36080n;
                if (list == null) {
                    list = new ArrayList((this.f36076j.length - this.f36079m) + 1);
                    this.f36080n = list;
                }
                list.add(th);
                mo288c();
                return;
            }
            this.f36075i.mo290a(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super T> subscriber) {
        ConcatArraySubscriber concatArraySubscriber = new ConcatArraySubscriber(this.f36073b, this.f36074c, subscriber);
        subscriber.mo289a((Subscription) concatArraySubscriber);
        concatArraySubscriber.mo288c();
    }
}
