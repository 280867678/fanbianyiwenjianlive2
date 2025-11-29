package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.flowable.FlowableGroupJoin;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractC17985a<TLeft, R> {

    /* renamed from: c */
    final AbstractC20359b<? extends TRight> f56869c;

    /* renamed from: d */
    final AbstractC17774h<? super TLeft, ? extends AbstractC20359b<TLeftEnd>> f56870d;

    /* renamed from: e */
    final AbstractC17774h<? super TRight, ? extends AbstractC20359b<TRightEnd>> f56871e;

    /* renamed from: f */
    final AbstractC17769c<? super TLeft, ? super TRight, ? extends R> f56872f;

    public FlowableJoin(AbstractC18536j<TLeft> jVar, AbstractC20359b<? extends TRight> bVar, AbstractC17774h<? super TLeft, ? extends AbstractC20359b<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC20359b<TRightEnd>> hVar2, AbstractC17769c<? super TLeft, ? super TRight, ? extends R> cVar) {
        super(jVar);
        this.f56869c = bVar;
        this.f56870d = hVar;
        this.f56871e = hVar2;
        this.f56872f = cVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        JoinSubscription joinSubscription = new JoinSubscription(cVar, this.f56870d, this.f56871e, this.f56872f);
        cVar.onSubscribe(joinSubscription);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, true);
        joinSubscription.disposables.mo16997a(leftRightSubscriber);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber2 = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, false);
        joinSubscription.disposables.mo16997a(leftRightSubscriber2);
        this.f57088b.m16385a((AbstractC18541o) leftRightSubscriber);
        this.f56869c.subscribe(leftRightSubscriber2);
    }

    /* loaded from: classes.dex */
    static final class JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements FlowableGroupJoin.AbstractC17945a, AbstractC20361d {
        private static final long serialVersionUID = -6071216598687999801L;
        final AbstractC20360c<? super R> actual;
        volatile boolean cancelled;
        final AbstractC17774h<? super TLeft, ? extends AbstractC20359b<TLeftEnd>> leftEnd;
        int leftIndex;
        final AbstractC17769c<? super TLeft, ? super TRight, ? extends R> resultSelector;
        final AbstractC17774h<? super TRight, ? extends AbstractC20359b<TRightEnd>> rightEnd;
        int rightIndex;
        static final Integer LEFT_VALUE = 1;
        static final Integer RIGHT_VALUE = 2;
        static final Integer LEFT_CLOSE = 3;
        static final Integer RIGHT_CLOSE = 4;
        final AtomicLong requested = new AtomicLong();
        final C17788a disposables = new C17788a();
        final C18470a<Object> queue = new C18470a<>(AbstractC18536j.m16486a());
        final Map<Integer, TLeft> lefts = new LinkedHashMap();
        final Map<Integer, TRight> rights = new LinkedHashMap();
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final AtomicInteger active = new AtomicInteger(2);

        JoinSubscription(AbstractC20360c<? super R> cVar, AbstractC17774h<? super TLeft, ? extends AbstractC20359b<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC20359b<TRightEnd>> hVar2, AbstractC17769c<? super TLeft, ? super TRight, ? extends R> cVar2) {
            this.actual = cVar;
            this.leftEnd = hVar;
            this.rightEnd = hVar2;
            this.resultSelector = cVar2;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this.requested, j);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                cancelAll();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        void cancelAll() {
            this.disposables.dispose();
        }

        void errorAll(AbstractC20360c<?> cVar) {
            Throwable a = ExceptionHelper.m16588a(this.error);
            this.lefts.clear();
            this.rights.clear();
            cVar.onError(a);
        }

        void fail(Throwable th, AbstractC20360c<?> cVar, AbstractC17831o<?> oVar) {
            C17797a.m17024b(th);
            ExceptionHelper.m16587a(this.error, th);
            oVar.clear();
            cancelAll();
            errorAll(cVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void drain() {
            if (getAndIncrement() == 0) {
                C18470a<Object> aVar = this.queue;
                AbstractC20360c<? super R> cVar = this.actual;
                boolean z = true;
                int i = 1;
                while (!this.cancelled) {
                    if (this.error.get() != null) {
                        aVar.clear();
                        cancelAll();
                        errorAll(cVar);
                        return;
                    }
                    boolean z2 = this.active.get() == 0;
                    Integer num = (Integer) aVar.poll();
                    boolean z3 = num == null;
                    if (z2 && z3) {
                        this.lefts.clear();
                        this.rights.clear();
                        this.disposables.dispose();
                        cVar.onComplete();
                        return;
                    } else if (z3) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        Object poll = aVar.poll();
                        if (num == LEFT_VALUE) {
                            int i2 = this.leftIndex;
                            this.leftIndex = i2 + 1;
                            this.lefts.put(Integer.valueOf(i2), poll);
                            try {
                                AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.leftEnd.apply(poll), "The leftEnd returned a null Publisher");
                                FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber = new FlowableGroupJoin.LeftRightEndSubscriber(this, z, i2);
                                this.disposables.mo16997a(leftRightEndSubscriber);
                                bVar.subscribe(leftRightEndSubscriber);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    cancelAll();
                                    errorAll(cVar);
                                    return;
                                }
                                long j = this.requested.get();
                                long j2 = 0;
                                for (TRight tright : this.rights.values()) {
                                    try {
                                        Object obj = (Object) C17871a.m16931a(this.resultSelector.apply(poll, tright), "The resultSelector returned a null value");
                                        if (j2 != j) {
                                            cVar.onNext(obj);
                                            j2++;
                                        } else {
                                            ExceptionHelper.m16587a(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                            aVar.clear();
                                            cancelAll();
                                            errorAll(cVar);
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        fail(th, cVar, aVar);
                                        return;
                                    }
                                }
                                if (j2 != 0) {
                                    C18521b.m16574c(this.requested, j2);
                                }
                            } catch (Throwable th2) {
                                fail(th2, cVar, aVar);
                                return;
                            }
                        } else if (num == RIGHT_VALUE) {
                            int i3 = this.rightIndex;
                            this.rightIndex = i3 + 1;
                            this.rights.put(Integer.valueOf(i3), poll);
                            try {
                                AbstractC20359b bVar2 = (AbstractC20359b) C17871a.m16931a(this.rightEnd.apply(poll), "The rightEnd returned a null Publisher");
                                FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber2 = new FlowableGroupJoin.LeftRightEndSubscriber(this, false, i3);
                                this.disposables.mo16997a(leftRightEndSubscriber2);
                                bVar2.subscribe(leftRightEndSubscriber2);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    cancelAll();
                                    errorAll(cVar);
                                    return;
                                }
                                long j3 = this.requested.get();
                                long j4 = 0;
                                for (TLeft tleft : this.lefts.values()) {
                                    try {
                                        Object obj2 = (Object) C17871a.m16931a(this.resultSelector.apply(tleft, poll), "The resultSelector returned a null value");
                                        if (j4 != j3) {
                                            cVar.onNext(obj2);
                                            j4++;
                                        } else {
                                            ExceptionHelper.m16587a(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                            aVar.clear();
                                            cancelAll();
                                            errorAll(cVar);
                                            return;
                                        }
                                    } catch (Throwable th3) {
                                        fail(th3, cVar, aVar);
                                        return;
                                    }
                                }
                                if (j4 != 0) {
                                    C18521b.m16574c(this.requested, j4);
                                }
                            } catch (Throwable th4) {
                                fail(th4, cVar, aVar);
                                return;
                            }
                        } else if (num == LEFT_CLOSE) {
                            FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber3 = (FlowableGroupJoin.LeftRightEndSubscriber) poll;
                            this.lefts.remove(Integer.valueOf(leftRightEndSubscriber3.index));
                            this.disposables.mo16994b(leftRightEndSubscriber3);
                        } else if (num == RIGHT_CLOSE) {
                            FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber4 = (FlowableGroupJoin.LeftRightEndSubscriber) poll;
                            this.rights.remove(Integer.valueOf(leftRightEndSubscriber4.index));
                            this.disposables.mo16994b(leftRightEndSubscriber4);
                        }
                        z = true;
                    }
                }
                aVar.clear();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.AbstractC17945a
        public void innerError(Throwable th) {
            if (ExceptionHelper.m16587a(this.error, th)) {
                this.active.decrementAndGet();
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.AbstractC17945a
        public void innerComplete(FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber) {
            this.disposables.mo16993c(leftRightSubscriber);
            this.active.decrementAndGet();
            drain();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.AbstractC17945a
        public void innerValue(boolean z, Object obj) {
            synchronized (this) {
                this.queue.offer(z ? LEFT_VALUE : RIGHT_VALUE, obj);
            }
            drain();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.AbstractC17945a
        public void innerClose(boolean z, FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber) {
            synchronized (this) {
                this.queue.offer(z ? LEFT_CLOSE : RIGHT_CLOSE, leftRightEndSubscriber);
            }
            drain();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.AbstractC17945a
        public void innerCloseError(Throwable th) {
            if (ExceptionHelper.m16587a(this.error, th)) {
                drain();
            } else {
                C17793a.m17090a(th);
            }
        }
    }
}
