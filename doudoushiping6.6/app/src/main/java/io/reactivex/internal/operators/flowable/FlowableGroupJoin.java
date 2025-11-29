package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17831o;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import io.reactivex.processors.UnicastProcessor;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractC17985a<TLeft, R> {

    /* renamed from: c */
    final AbstractC20359b<? extends TRight> f56828c;

    /* renamed from: d */
    final AbstractC17774h<? super TLeft, ? extends AbstractC20359b<TLeftEnd>> f56829d;

    /* renamed from: e */
    final AbstractC17774h<? super TRight, ? extends AbstractC20359b<TRightEnd>> f56830e;

    /* renamed from: f */
    final AbstractC17769c<? super TLeft, ? super AbstractC18536j<TRight>, ? extends R> f56831f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableGroupJoin$a */
    /* loaded from: classes.dex */
    public interface AbstractC17945a {
        void innerClose(boolean z, LeftRightEndSubscriber leftRightEndSubscriber);

        void innerCloseError(Throwable th);

        void innerComplete(LeftRightSubscriber leftRightSubscriber);

        void innerError(Throwable th);

        void innerValue(boolean z, Object obj);
    }

    public FlowableGroupJoin(AbstractC18536j<TLeft> jVar, AbstractC20359b<? extends TRight> bVar, AbstractC17774h<? super TLeft, ? extends AbstractC20359b<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC20359b<TRightEnd>> hVar2, AbstractC17769c<? super TLeft, ? super AbstractC18536j<TRight>, ? extends R> cVar) {
        super(jVar);
        this.f56828c = bVar;
        this.f56829d = hVar;
        this.f56830e = hVar2;
        this.f56831f = cVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        GroupJoinSubscription groupJoinSubscription = new GroupJoinSubscription(cVar, this.f56829d, this.f56830e, this.f56831f);
        cVar.onSubscribe(groupJoinSubscription);
        LeftRightSubscriber leftRightSubscriber = new LeftRightSubscriber(groupJoinSubscription, true);
        groupJoinSubscription.disposables.mo16997a(leftRightSubscriber);
        LeftRightSubscriber leftRightSubscriber2 = new LeftRightSubscriber(groupJoinSubscription, false);
        groupJoinSubscription.disposables.mo16997a(leftRightSubscriber2);
        this.f57088b.m16385a((AbstractC18541o) leftRightSubscriber);
        this.f56828c.subscribe(leftRightSubscriber2);
    }

    /* loaded from: classes.dex */
    static final class GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements AbstractC17945a, AbstractC20361d {
        private static final long serialVersionUID = -6071216598687999801L;
        final AbstractC20360c<? super R> actual;
        volatile boolean cancelled;
        final AbstractC17774h<? super TLeft, ? extends AbstractC20359b<TLeftEnd>> leftEnd;
        int leftIndex;
        final AbstractC17769c<? super TLeft, ? super AbstractC18536j<TRight>, ? extends R> resultSelector;
        final AbstractC17774h<? super TRight, ? extends AbstractC20359b<TRightEnd>> rightEnd;
        int rightIndex;
        static final Integer LEFT_VALUE = 1;
        static final Integer RIGHT_VALUE = 2;
        static final Integer LEFT_CLOSE = 3;
        static final Integer RIGHT_CLOSE = 4;
        final AtomicLong requested = new AtomicLong();
        final C17788a disposables = new C17788a();
        final C18470a<Object> queue = new C18470a<>(AbstractC18536j.m16486a());
        final Map<Integer, UnicastProcessor<TRight>> lefts = new LinkedHashMap();
        final Map<Integer, TRight> rights = new LinkedHashMap();
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final AtomicInteger active = new AtomicInteger(2);

        GroupJoinSubscription(AbstractC20360c<? super R> cVar, AbstractC17774h<? super TLeft, ? extends AbstractC20359b<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC20359b<TRightEnd>> hVar2, AbstractC17769c<? super TLeft, ? super AbstractC18536j<TRight>, ? extends R> cVar2) {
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
            for (UnicastProcessor<TRight> unicastProcessor : this.lefts.values()) {
                unicastProcessor.onError(a);
            }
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
                int i = 1;
                while (!this.cancelled) {
                    if (this.error.get() != null) {
                        aVar.clear();
                        cancelAll();
                        errorAll(cVar);
                        return;
                    }
                    boolean z = this.active.get() == 0;
                    Integer num = (Integer) aVar.poll();
                    boolean z2 = num == null;
                    if (z && z2) {
                        for (UnicastProcessor<TRight> unicastProcessor : this.lefts.values()) {
                            unicastProcessor.onComplete();
                        }
                        this.lefts.clear();
                        this.rights.clear();
                        this.disposables.dispose();
                        cVar.onComplete();
                        return;
                    } else if (z2) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        Object poll = aVar.poll();
                        if (num == LEFT_VALUE) {
                            UnicastProcessor<TRight> T = UnicastProcessor.m15828T();
                            int i2 = this.leftIndex;
                            this.leftIndex = i2 + 1;
                            this.lefts.put(Integer.valueOf(i2), T);
                            try {
                                AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.leftEnd.apply(poll), "The leftEnd returned a null Publisher");
                                LeftRightEndSubscriber leftRightEndSubscriber = new LeftRightEndSubscriber(this, true, i2);
                                this.disposables.mo16997a(leftRightEndSubscriber);
                                bVar.subscribe(leftRightEndSubscriber);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    cancelAll();
                                    errorAll(cVar);
                                    return;
                                }
                                try {
                                    Object obj = (Object) C17871a.m16931a(this.resultSelector.apply(poll, T), "The resultSelector returned a null value");
                                    if (this.requested.get() != 0) {
                                        cVar.onNext(obj);
                                        C18521b.m16574c(this.requested, 1L);
                                        for (TRight tright : this.rights.values()) {
                                            T.onNext(tright);
                                        }
                                    } else {
                                        fail(new MissingBackpressureException("Could not emit value due to lack of requests"), cVar, aVar);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    fail(th, cVar, aVar);
                                    return;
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
                                LeftRightEndSubscriber leftRightEndSubscriber2 = new LeftRightEndSubscriber(this, false, i3);
                                this.disposables.mo16997a(leftRightEndSubscriber2);
                                bVar2.subscribe(leftRightEndSubscriber2);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    cancelAll();
                                    errorAll(cVar);
                                    return;
                                }
                                for (UnicastProcessor<TRight> unicastProcessor2 : this.lefts.values()) {
                                    unicastProcessor2.onNext(poll);
                                }
                            } catch (Throwable th3) {
                                fail(th3, cVar, aVar);
                                return;
                            }
                        } else if (num == LEFT_CLOSE) {
                            LeftRightEndSubscriber leftRightEndSubscriber3 = (LeftRightEndSubscriber) poll;
                            UnicastProcessor<TRight> remove = this.lefts.remove(Integer.valueOf(leftRightEndSubscriber3.index));
                            this.disposables.mo16994b(leftRightEndSubscriber3);
                            if (remove != null) {
                                remove.onComplete();
                            }
                        } else if (num == RIGHT_CLOSE) {
                            LeftRightEndSubscriber leftRightEndSubscriber4 = (LeftRightEndSubscriber) poll;
                            this.rights.remove(Integer.valueOf(leftRightEndSubscriber4.index));
                            this.disposables.mo16994b(leftRightEndSubscriber4);
                        }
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
        public void innerComplete(LeftRightSubscriber leftRightSubscriber) {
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
        public void innerClose(boolean z, LeftRightEndSubscriber leftRightEndSubscriber) {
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

    /* loaded from: classes.dex */
    static final class LeftRightSubscriber extends AtomicReference<AbstractC20361d> implements AbstractC17789b, AbstractC18541o<Object> {
        private static final long serialVersionUID = 1883890389173668373L;
        final boolean isLeft;
        final AbstractC17945a parent;

        /* JADX INFO: Access modifiers changed from: package-private */
        public LeftRightSubscriber(AbstractC17945a aVar, boolean z) {
            this.parent = aVar;
            this.isLeft = z;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return SubscriptionHelper.isCancelled(get());
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(Object obj) {
            this.parent.innerValue(this.isLeft, obj);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.parent.innerComplete(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class LeftRightEndSubscriber extends AtomicReference<AbstractC20361d> implements AbstractC17789b, AbstractC18541o<Object> {
        private static final long serialVersionUID = 1883890389173668373L;
        final int index;
        final boolean isLeft;
        final AbstractC17945a parent;

        /* JADX INFO: Access modifiers changed from: package-private */
        public LeftRightEndSubscriber(AbstractC17945a aVar, boolean z, int i) {
            this.parent = aVar;
            this.isLeft = z;
            this.index = i;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return SubscriptionHelper.isCancelled(get());
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(Object obj) {
            if (SubscriptionHelper.cancel(this)) {
                this.parent.innerClose(this.isLeft, this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.parent.innerCloseError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.parent.innerClose(this.isLeft, this);
        }
    }
}
