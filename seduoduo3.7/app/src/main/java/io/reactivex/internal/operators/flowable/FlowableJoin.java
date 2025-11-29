package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.operators.flowable.FlowableGroupJoin;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractFlowableWithUpstream<TLeft, R> {

    /* renamed from: c */
    public final Publisher<? extends TRight> f36545c;

    /* renamed from: d */
    public final Function<? super TLeft, ? extends Publisher<TLeftEnd>> f36546d;

    /* renamed from: e */
    public final Function<? super TRight, ? extends Publisher<TRightEnd>> f36547e;

    /* renamed from: f */
    public final BiFunction<? super TLeft, ? super TRight, ? extends R> f36548f;

    /* loaded from: classes2.dex */
    static final class JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, FlowableGroupJoin.JoinSupport {

        /* renamed from: a */
        public static final Integer f36549a = 1;

        /* renamed from: b */
        public static final Integer f36550b = 2;

        /* renamed from: c */
        public static final Integer f36551c = 3;

        /* renamed from: d */
        public static final Integer f36552d = 4;

        /* renamed from: e */
        public final Subscriber<? super R> f36553e;

        /* renamed from: l */
        public final Function<? super TLeft, ? extends Publisher<TLeftEnd>> f36560l;

        /* renamed from: m */
        public final Function<? super TRight, ? extends Publisher<TRightEnd>> f36561m;

        /* renamed from: n */
        public final BiFunction<? super TLeft, ? super TRight, ? extends R> f36562n;

        /* renamed from: p */
        public int f36564p;

        /* renamed from: q */
        public int f36565q;

        /* renamed from: r */
        public volatile boolean f36566r;

        /* renamed from: f */
        public final AtomicLong f36554f = new AtomicLong();

        /* renamed from: h */
        public final CompositeDisposable f36556h = new CompositeDisposable();

        /* renamed from: g */
        public final SpscLinkedArrayQueue<Object> f36555g = new SpscLinkedArrayQueue<>(Flowable.m5733e());

        /* renamed from: i */
        public final Map<Integer, TLeft> f36557i = new LinkedHashMap();

        /* renamed from: j */
        public final Map<Integer, TRight> f36558j = new LinkedHashMap();

        /* renamed from: k */
        public final AtomicReference<Throwable> f36559k = new AtomicReference<>();

        /* renamed from: o */
        public final AtomicInteger f36563o = new AtomicInteger(2);

        public JoinSubscription(Subscriber<? super R> subscriber, Function<? super TLeft, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super TLeft, ? super TRight, ? extends R> biFunction) {
            this.f36553e = subscriber;
            this.f36560l = function;
            this.f36561m = function2;
            this.f36562n = biFunction;
        }

        /* renamed from: a */
        public void m5393a(Subscriber<?> subscriber) {
            Throwable a = ExceptionHelper.m4675a(this.f36559k);
            this.f36557i.clear();
            this.f36558j.clear();
            subscriber.mo290a(a);
        }

        /* renamed from: b */
        public void m5390b() {
            this.f36556h.mo124a();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36554f, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f36566r) {
                this.f36566r = true;
                m5390b();
                if (getAndIncrement() == 0) {
                    this.f36555g.clear();
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* renamed from: b */
        public void mo5389b(Throwable th) {
            if (ExceptionHelper.m4674a(this.f36559k, th)) {
                this.f36563o.decrementAndGet();
                m5388c();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public void m5388c() {
            if (getAndIncrement() == 0) {
                SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.f36555g;
                Subscriber<? super R> subscriber = this.f36553e;
                boolean z = true;
                int i = 1;
                while (!this.f36566r) {
                    if (this.f36559k.get() != null) {
                        spscLinkedArrayQueue.clear();
                        m5390b();
                        m5393a(subscriber);
                        return;
                    }
                    boolean z2 = this.f36563o.get() == 0;
                    Integer num = (Integer) spscLinkedArrayQueue.poll();
                    boolean z3 = num == null;
                    if (z2 && z3) {
                        this.f36557i.clear();
                        this.f36558j.clear();
                        this.f36556h.mo124a();
                        subscriber.mo288c();
                        return;
                    } else if (z3) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        Object poll = spscLinkedArrayQueue.poll();
                        if (num == f36549a) {
                            int i2 = this.f36564p;
                            this.f36564p = i2 + 1;
                            this.f36557i.put(Integer.valueOf(i2), poll);
                            try {
                                Publisher apply = this.f36560l.apply(poll);
                                ObjectHelper.m5573a(apply, "The leftEnd returned a null Publisher");
                                Publisher publisher = apply;
                                FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber = new FlowableGroupJoin.LeftRightEndSubscriber(this, z, i2);
                                this.f36556h.mo5602b(leftRightEndSubscriber);
                                publisher.mo292a(leftRightEndSubscriber);
                                if (this.f36559k.get() != null) {
                                    spscLinkedArrayQueue.clear();
                                    m5390b();
                                    m5393a(subscriber);
                                    return;
                                }
                                long j = this.f36554f.get();
                                long j2 = 0;
                                for (TRight tright : this.f36558j.values()) {
                                    try {
                                        Object obj = (R) this.f36562n.apply(poll, tright);
                                        ObjectHelper.m5573a(obj, "The resultSelector returned a null value");
                                        if (j2 != j) {
                                            subscriber.mo291a((Subscriber<? super R>) obj);
                                            j2++;
                                        } else {
                                            ExceptionHelper.m4674a(this.f36559k, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                            spscLinkedArrayQueue.clear();
                                            m5390b();
                                            m5393a(subscriber);
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        m5394a(th, subscriber, spscLinkedArrayQueue);
                                        return;
                                    }
                                }
                                if (j2 != 0) {
                                    BackpressureHelper.m4690c(this.f36554f, j2);
                                }
                            } catch (Throwable th2) {
                                m5394a(th2, subscriber, spscLinkedArrayQueue);
                                return;
                            }
                        } else if (num == f36550b) {
                            int i3 = this.f36565q;
                            this.f36565q = i3 + 1;
                            this.f36558j.put(Integer.valueOf(i3), poll);
                            try {
                                Publisher apply2 = this.f36561m.apply(poll);
                                ObjectHelper.m5573a(apply2, "The rightEnd returned a null Publisher");
                                Publisher publisher2 = apply2;
                                FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber2 = new FlowableGroupJoin.LeftRightEndSubscriber(this, false, i3);
                                this.f36556h.mo5602b(leftRightEndSubscriber2);
                                publisher2.mo292a(leftRightEndSubscriber2);
                                if (this.f36559k.get() != null) {
                                    spscLinkedArrayQueue.clear();
                                    m5390b();
                                    m5393a(subscriber);
                                    return;
                                }
                                long j3 = this.f36554f.get();
                                long j4 = 0;
                                for (TLeft tleft : this.f36557i.values()) {
                                    try {
                                        Object obj2 = (R) this.f36562n.apply(tleft, poll);
                                        ObjectHelper.m5573a(obj2, "The resultSelector returned a null value");
                                        if (j4 != j3) {
                                            subscriber.mo291a((Subscriber<? super R>) obj2);
                                            j4++;
                                        } else {
                                            ExceptionHelper.m4674a(this.f36559k, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                            spscLinkedArrayQueue.clear();
                                            m5390b();
                                            m5393a(subscriber);
                                            return;
                                        }
                                    } catch (Throwable th3) {
                                        m5394a(th3, subscriber, spscLinkedArrayQueue);
                                        return;
                                    }
                                }
                                if (j4 != 0) {
                                    BackpressureHelper.m4690c(this.f36554f, j4);
                                }
                            } catch (Throwable th4) {
                                m5394a(th4, subscriber, spscLinkedArrayQueue);
                                return;
                            }
                        } else if (num == f36551c) {
                            FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber3 = (FlowableGroupJoin.LeftRightEndSubscriber) poll;
                            this.f36557i.remove(Integer.valueOf(leftRightEndSubscriber3.f36490c));
                            this.f36556h.mo5604a(leftRightEndSubscriber3);
                        } else if (num == f36552d) {
                            FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber4 = (FlowableGroupJoin.LeftRightEndSubscriber) poll;
                            this.f36558j.remove(Integer.valueOf(leftRightEndSubscriber4.f36490c));
                            this.f36556h.mo5604a(leftRightEndSubscriber4);
                        }
                        z = true;
                    }
                }
                spscLinkedArrayQueue.clear();
            }
        }

        /* renamed from: a */
        public void m5394a(Throwable th, Subscriber<?> subscriber, SimpleQueue<?> simpleQueue) {
            Exceptions.m5628b(th);
            ExceptionHelper.m4674a(this.f36559k, th);
            simpleQueue.clear();
            m5390b();
            m5393a(subscriber);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5396a(FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber) {
            this.f36556h.mo5601c(leftRightSubscriber);
            this.f36563o.decrementAndGet();
            m5388c();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5391a(boolean z, Object obj) {
            synchronized (this) {
                this.f36555g.m4801a(z ? f36549a : f36550b, (Integer) obj);
            }
            m5388c();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5392a(boolean z, FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber) {
            synchronized (this) {
                this.f36555g.m4801a(z ? f36551c : f36552d, (Integer) leftRightEndSubscriber);
            }
            m5388c();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5395a(Throwable th) {
            if (ExceptionHelper.m4674a(this.f36559k, th)) {
                m5388c();
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        JoinSubscription joinSubscription = new JoinSubscription(subscriber, this.f36546d, this.f36547e, this.f36548f);
        subscriber.mo289a((Subscription) joinSubscription);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, true);
        joinSubscription.f36556h.mo5602b(leftRightSubscriber);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber2 = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, false);
        joinSubscription.f36556h.mo5602b(leftRightSubscriber2);
        this.f35855b.m5745a((FlowableSubscriber) leftRightSubscriber);
        this.f36545c.mo292a(leftRightSubscriber2);
    }
}
