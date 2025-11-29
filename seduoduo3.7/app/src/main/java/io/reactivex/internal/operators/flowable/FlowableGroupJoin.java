package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class FlowableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractFlowableWithUpstream<TLeft, R> {

    /* renamed from: c */
    public final Publisher<? extends TRight> f36466c;

    /* renamed from: d */
    public final Function<? super TLeft, ? extends Publisher<TLeftEnd>> f36467d;

    /* renamed from: e */
    public final Function<? super TRight, ? extends Publisher<TRightEnd>> f36468e;

    /* renamed from: f */
    public final BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> f36469f;

    /* loaded from: classes2.dex */
    static final class GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, JoinSupport {

        /* renamed from: a */
        public static final Integer f36470a = 1;

        /* renamed from: b */
        public static final Integer f36471b = 2;

        /* renamed from: c */
        public static final Integer f36472c = 3;

        /* renamed from: d */
        public static final Integer f36473d = 4;

        /* renamed from: e */
        public final Subscriber<? super R> f36474e;

        /* renamed from: l */
        public final Function<? super TLeft, ? extends Publisher<TLeftEnd>> f36481l;

        /* renamed from: m */
        public final Function<? super TRight, ? extends Publisher<TRightEnd>> f36482m;

        /* renamed from: n */
        public final BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> f36483n;

        /* renamed from: p */
        public int f36485p;

        /* renamed from: q */
        public int f36486q;

        /* renamed from: r */
        public volatile boolean f36487r;

        /* renamed from: f */
        public final AtomicLong f36475f = new AtomicLong();

        /* renamed from: h */
        public final CompositeDisposable f36477h = new CompositeDisposable();

        /* renamed from: g */
        public final SpscLinkedArrayQueue<Object> f36476g = new SpscLinkedArrayQueue<>(Flowable.m5733e());

        /* renamed from: i */
        public final Map<Integer, UnicastProcessor<TRight>> f36478i = new LinkedHashMap();

        /* renamed from: j */
        public final Map<Integer, TRight> f36479j = new LinkedHashMap();

        /* renamed from: k */
        public final AtomicReference<Throwable> f36480k = new AtomicReference<>();

        /* renamed from: o */
        public final AtomicInteger f36484o = new AtomicInteger(2);

        public GroupJoinSubscription(Subscriber<? super R> subscriber, Function<? super TLeft, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> biFunction) {
            this.f36474e = subscriber;
            this.f36481l = function;
            this.f36482m = function2;
            this.f36483n = biFunction;
        }

        /* renamed from: a */
        public void m5407a(Subscriber<?> subscriber) {
            Throwable a = ExceptionHelper.m4675a(this.f36480k);
            for (UnicastProcessor<TRight> unicastProcessor : this.f36478i.values()) {
                unicastProcessor.mo290a(a);
            }
            this.f36478i.clear();
            this.f36479j.clear();
            subscriber.mo290a(a);
        }

        /* renamed from: b */
        public void m5406b() {
            this.f36477h.mo124a();
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            if (SubscriptionHelper.m4703b(j)) {
                BackpressureHelper.m4693a(this.f36475f, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (!this.f36487r) {
                this.f36487r = true;
                m5406b();
                if (getAndIncrement() == 0) {
                    this.f36476g.clear();
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* renamed from: b */
        public void mo5389b(Throwable th) {
            if (ExceptionHelper.m4674a(this.f36480k, th)) {
                this.f36484o.decrementAndGet();
                m5405c();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public void m5405c() {
            if (getAndIncrement() == 0) {
                SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.f36476g;
                Subscriber<? super R> subscriber = this.f36474e;
                int i = 1;
                while (!this.f36487r) {
                    if (this.f36480k.get() != null) {
                        spscLinkedArrayQueue.clear();
                        m5406b();
                        m5407a(subscriber);
                        return;
                    }
                    boolean z = this.f36484o.get() == 0;
                    Integer num = (Integer) spscLinkedArrayQueue.poll();
                    boolean z2 = num == null;
                    if (z && z2) {
                        for (UnicastProcessor<TRight> unicastProcessor : this.f36478i.values()) {
                            unicastProcessor.mo288c();
                        }
                        this.f36478i.clear();
                        this.f36479j.clear();
                        this.f36477h.mo124a();
                        subscriber.mo288c();
                        return;
                    } else if (z2) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        Object poll = spscLinkedArrayQueue.poll();
                        if (num == f36470a) {
                            UnicastProcessor<TRight> l = UnicastProcessor.m4533l();
                            int i2 = this.f36485p;
                            this.f36485p = i2 + 1;
                            this.f36478i.put(Integer.valueOf(i2), l);
                            try {
                                Publisher apply = this.f36481l.apply(poll);
                                ObjectHelper.m5573a(apply, "The leftEnd returned a null Publisher");
                                Publisher publisher = apply;
                                LeftRightEndSubscriber leftRightEndSubscriber = new LeftRightEndSubscriber(this, true, i2);
                                this.f36477h.mo5602b(leftRightEndSubscriber);
                                publisher.mo292a(leftRightEndSubscriber);
                                if (this.f36480k.get() != null) {
                                    spscLinkedArrayQueue.clear();
                                    m5406b();
                                    m5407a(subscriber);
                                    return;
                                }
                                try {
                                    Object obj = (R) this.f36483n.apply(poll, l);
                                    ObjectHelper.m5573a(obj, "The resultSelector returned a null value");
                                    if (this.f36475f.get() != 0) {
                                        subscriber.mo291a((Subscriber<? super R>) obj);
                                        BackpressureHelper.m4690c(this.f36475f, 1L);
                                        for (TRight tright : this.f36479j.values()) {
                                            l.mo291a((UnicastProcessor<TRight>) tright);
                                        }
                                    } else {
                                        m5408a(new MissingBackpressureException("Could not emit value due to lack of requests"), subscriber, spscLinkedArrayQueue);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    m5408a(th, subscriber, spscLinkedArrayQueue);
                                    return;
                                }
                            } catch (Throwable th2) {
                                m5408a(th2, subscriber, spscLinkedArrayQueue);
                                return;
                            }
                        } else if (num == f36471b) {
                            int i3 = this.f36486q;
                            this.f36486q = i3 + 1;
                            this.f36479j.put(Integer.valueOf(i3), poll);
                            try {
                                Publisher apply2 = this.f36482m.apply(poll);
                                ObjectHelper.m5573a(apply2, "The rightEnd returned a null Publisher");
                                Publisher publisher2 = apply2;
                                LeftRightEndSubscriber leftRightEndSubscriber2 = new LeftRightEndSubscriber(this, false, i3);
                                this.f36477h.mo5602b(leftRightEndSubscriber2);
                                publisher2.mo292a(leftRightEndSubscriber2);
                                if (this.f36480k.get() != null) {
                                    spscLinkedArrayQueue.clear();
                                    m5406b();
                                    m5407a(subscriber);
                                    return;
                                }
                                for (UnicastProcessor<TRight> unicastProcessor2 : this.f36478i.values()) {
                                    unicastProcessor2.mo291a((UnicastProcessor<TRight>) poll);
                                }
                            } catch (Throwable th3) {
                                m5408a(th3, subscriber, spscLinkedArrayQueue);
                                return;
                            }
                        } else if (num == f36472c) {
                            LeftRightEndSubscriber leftRightEndSubscriber3 = (LeftRightEndSubscriber) poll;
                            UnicastProcessor<TRight> remove = this.f36478i.remove(Integer.valueOf(leftRightEndSubscriber3.f36490c));
                            this.f36477h.mo5604a(leftRightEndSubscriber3);
                            if (remove != null) {
                                remove.mo288c();
                            }
                        } else if (num == f36473d) {
                            LeftRightEndSubscriber leftRightEndSubscriber4 = (LeftRightEndSubscriber) poll;
                            this.f36479j.remove(Integer.valueOf(leftRightEndSubscriber4.f36490c));
                            this.f36477h.mo5604a(leftRightEndSubscriber4);
                        }
                    }
                }
                spscLinkedArrayQueue.clear();
            }
        }

        /* renamed from: a */
        public void m5408a(Throwable th, Subscriber<?> subscriber, SimpleQueue<?> simpleQueue) {
            Exceptions.m5628b(th);
            ExceptionHelper.m4674a(this.f36480k, th);
            simpleQueue.clear();
            m5406b();
            m5407a(subscriber);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5396a(LeftRightSubscriber leftRightSubscriber) {
            this.f36477h.mo5601c(leftRightSubscriber);
            this.f36484o.decrementAndGet();
            m5405c();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5391a(boolean z, Object obj) {
            synchronized (this) {
                this.f36476g.m4801a(z ? f36470a : f36471b, (Integer) obj);
            }
            m5405c();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5392a(boolean z, LeftRightEndSubscriber leftRightEndSubscriber) {
            synchronized (this) {
                this.f36476g.m4801a(z ? f36472c : f36473d, (Integer) leftRightEndSubscriber);
            }
            m5405c();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5395a(Throwable th) {
            if (ExceptionHelper.m4674a(this.f36480k, th)) {
                m5405c();
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface JoinSupport {
        /* renamed from: a */
        void mo5396a(LeftRightSubscriber leftRightSubscriber);

        /* renamed from: a */
        void mo5395a(Throwable th);

        /* renamed from: a */
        void mo5392a(boolean z, LeftRightEndSubscriber leftRightEndSubscriber);

        /* renamed from: a */
        void mo5391a(boolean z, Object obj);

        /* renamed from: b */
        void mo5389b(Throwable th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class LeftRightEndSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {

        /* renamed from: a */
        public final JoinSupport f36488a;

        /* renamed from: b */
        public final boolean f36489b;

        /* renamed from: c */
        public final int f36490c;

        public LeftRightEndSubscriber(JoinSupport joinSupport, boolean z, int i) {
            this.f36488a = joinSupport;
            this.f36489b = z;
            this.f36490c = i;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36488a.mo5392a(this.f36489b, this);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            if (SubscriptionHelper.m4709a(this)) {
                this.f36488a.mo5392a(this.f36489b, this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36488a.mo5395a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class LeftRightSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {

        /* renamed from: a */
        public final JoinSupport f36491a;

        /* renamed from: b */
        public final boolean f36492b;

        public LeftRightSubscriber(JoinSupport joinSupport, boolean z) {
            this.f36491a = joinSupport;
            this.f36492b = z;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            SubscriptionHelper.m4709a(this);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            this.f36491a.mo5396a(this);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            SubscriptionHelper.m4705a(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(Object obj) {
            this.f36491a.mo5391a(this.f36492b, obj);
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            this.f36491a.mo5389b(th);
        }
    }

    @Override // io.reactivex.Flowable
    /* renamed from: b */
    public void mo4536b(Subscriber<? super R> subscriber) {
        GroupJoinSubscription groupJoinSubscription = new GroupJoinSubscription(subscriber, this.f36467d, this.f36468e, this.f36469f);
        subscriber.mo289a((Subscription) groupJoinSubscription);
        LeftRightSubscriber leftRightSubscriber = new LeftRightSubscriber(groupJoinSubscription, true);
        groupJoinSubscription.f36477h.mo5602b(leftRightSubscriber);
        LeftRightSubscriber leftRightSubscriber2 = new LeftRightSubscriber(groupJoinSubscription, false);
        groupJoinSubscription.f36477h.mo5602b(leftRightSubscriber2);
        this.f35855b.m5745a((FlowableSubscriber) leftRightSubscriber);
        this.f36466c.mo292a(leftRightSubscriber2);
    }
}
