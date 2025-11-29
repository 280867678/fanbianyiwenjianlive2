package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.observable.ObservableGroupJoin;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractC18238a<TLeft, R> {

    /* renamed from: b */
    final AbstractC17740ae<? extends TRight> f57862b;

    /* renamed from: c */
    final AbstractC17774h<? super TLeft, ? extends AbstractC17740ae<TLeftEnd>> f57863c;

    /* renamed from: d */
    final AbstractC17774h<? super TRight, ? extends AbstractC17740ae<TRightEnd>> f57864d;

    /* renamed from: e */
    final AbstractC17769c<? super TLeft, ? super TRight, ? extends R> f57865e;

    public ObservableJoin(AbstractC17740ae<TLeft> aeVar, AbstractC17740ae<? extends TRight> aeVar2, AbstractC17774h<? super TLeft, ? extends AbstractC17740ae<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC17740ae<TRightEnd>> hVar2, AbstractC17769c<? super TLeft, ? super TRight, ? extends R> cVar) {
        super(aeVar);
        this.f57862b = aeVar2;
        this.f57863c = hVar;
        this.f57864d = hVar2;
        this.f57865e = cVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        JoinDisposable joinDisposable = new JoinDisposable(agVar, this.f57863c, this.f57864d, this.f57865e);
        agVar.onSubscribe(joinDisposable);
        ObservableGroupJoin.LeftRightObserver leftRightObserver = new ObservableGroupJoin.LeftRightObserver(joinDisposable, true);
        joinDisposable.disposables.mo16997a(leftRightObserver);
        ObservableGroupJoin.LeftRightObserver leftRightObserver2 = new ObservableGroupJoin.LeftRightObserver(joinDisposable, false);
        joinDisposable.disposables.mo16997a(leftRightObserver2);
        this.f58049a.subscribe(leftRightObserver);
        this.f57862b.subscribe(leftRightObserver2);
    }

    /* loaded from: classes.dex */
    static final class JoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements AbstractC17789b, ObservableGroupJoin.AbstractC18195a {
        private static final long serialVersionUID = -6071216598687999801L;
        final AbstractC17742ag<? super R> actual;
        volatile boolean cancelled;
        final AbstractC17774h<? super TLeft, ? extends AbstractC17740ae<TLeftEnd>> leftEnd;
        int leftIndex;
        final AbstractC17769c<? super TLeft, ? super TRight, ? extends R> resultSelector;
        final AbstractC17774h<? super TRight, ? extends AbstractC17740ae<TRightEnd>> rightEnd;
        int rightIndex;
        static final Integer LEFT_VALUE = 1;
        static final Integer RIGHT_VALUE = 2;
        static final Integer LEFT_CLOSE = 3;
        static final Integer RIGHT_CLOSE = 4;
        final C17788a disposables = new C17788a();
        final C18470a<Object> queue = new C18470a<>(AbstractC18590z.m15232d());
        final Map<Integer, TLeft> lefts = new LinkedHashMap();
        final Map<Integer, TRight> rights = new LinkedHashMap();
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final AtomicInteger active = new AtomicInteger(2);

        JoinDisposable(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super TLeft, ? extends AbstractC17740ae<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC17740ae<TRightEnd>> hVar2, AbstractC17769c<? super TLeft, ? super TRight, ? extends R> cVar) {
            this.actual = agVar;
            this.leftEnd = hVar;
            this.rightEnd = hVar2;
            this.resultSelector = cVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                cancelAll();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        void cancelAll() {
            this.disposables.dispose();
        }

        void errorAll(AbstractC17742ag<?> agVar) {
            Throwable a = ExceptionHelper.m16588a(this.error);
            this.lefts.clear();
            this.rights.clear();
            agVar.onError(a);
        }

        void fail(Throwable th, AbstractC17742ag<?> agVar, C18470a<?> aVar) {
            C17797a.m17024b(th);
            ExceptionHelper.m16587a(this.error, th);
            aVar.clear();
            cancelAll();
            errorAll(agVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        void drain() {
            if (getAndIncrement() == 0) {
                C18470a<?> aVar = this.queue;
                AbstractC17742ag<? super R> agVar = this.actual;
                int i = 1;
                while (!this.cancelled) {
                    if (this.error.get() != null) {
                        aVar.clear();
                        cancelAll();
                        errorAll(agVar);
                        return;
                    }
                    boolean z = this.active.get() == 0;
                    Integer num = (Integer) aVar.poll();
                    boolean z2 = num == null;
                    if (z && z2) {
                        this.lefts.clear();
                        this.rights.clear();
                        this.disposables.dispose();
                        agVar.onComplete();
                        return;
                    } else if (z2) {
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
                                AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.leftEnd.apply(poll), "The leftEnd returned a null ObservableSource");
                                ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver = new ObservableGroupJoin.LeftRightEndObserver(this, true, i2);
                                this.disposables.mo16997a(leftRightEndObserver);
                                aeVar.subscribe(leftRightEndObserver);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    cancelAll();
                                    errorAll(agVar);
                                    return;
                                }
                                for (TRight tright : this.rights.values()) {
                                    try {
                                        agVar.onNext((Object) C17871a.m16931a(this.resultSelector.apply(poll, tright), "The resultSelector returned a null value"));
                                    } catch (Throwable th) {
                                        fail(th, agVar, aVar);
                                        return;
                                    }
                                }
                                continue;
                            } catch (Throwable th2) {
                                fail(th2, agVar, aVar);
                                return;
                            }
                        } else if (num == RIGHT_VALUE) {
                            int i3 = this.rightIndex;
                            this.rightIndex = i3 + 1;
                            this.rights.put(Integer.valueOf(i3), poll);
                            try {
                                AbstractC17740ae aeVar2 = (AbstractC17740ae) C17871a.m16931a(this.rightEnd.apply(poll), "The rightEnd returned a null ObservableSource");
                                ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver2 = new ObservableGroupJoin.LeftRightEndObserver(this, false, i3);
                                this.disposables.mo16997a(leftRightEndObserver2);
                                aeVar2.subscribe(leftRightEndObserver2);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    cancelAll();
                                    errorAll(agVar);
                                    return;
                                }
                                for (TLeft tleft : this.lefts.values()) {
                                    try {
                                        agVar.onNext((Object) C17871a.m16931a(this.resultSelector.apply(tleft, poll), "The resultSelector returned a null value"));
                                    } catch (Throwable th3) {
                                        fail(th3, agVar, aVar);
                                        return;
                                    }
                                }
                                continue;
                            } catch (Throwable th4) {
                                fail(th4, agVar, aVar);
                                return;
                            }
                        } else if (num == LEFT_CLOSE) {
                            ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver3 = (ObservableGroupJoin.LeftRightEndObserver) poll;
                            this.lefts.remove(Integer.valueOf(leftRightEndObserver3.index));
                            this.disposables.mo16994b(leftRightEndObserver3);
                        } else {
                            ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver4 = (ObservableGroupJoin.LeftRightEndObserver) poll;
                            this.rights.remove(Integer.valueOf(leftRightEndObserver4.index));
                            this.disposables.mo16994b(leftRightEndObserver4);
                        }
                    }
                }
                aVar.clear();
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.AbstractC18195a
        public void innerError(Throwable th) {
            if (ExceptionHelper.m16587a(this.error, th)) {
                this.active.decrementAndGet();
                drain();
                return;
            }
            C17793a.m17090a(th);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.AbstractC18195a
        public void innerComplete(ObservableGroupJoin.LeftRightObserver leftRightObserver) {
            this.disposables.mo16993c(leftRightObserver);
            this.active.decrementAndGet();
            drain();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.AbstractC18195a
        public void innerValue(boolean z, Object obj) {
            synchronized (this) {
                this.queue.offer(z ? LEFT_VALUE : RIGHT_VALUE, obj);
            }
            drain();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.AbstractC18195a
        public void innerClose(boolean z, ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver) {
            synchronized (this) {
                this.queue.offer(z ? LEFT_CLOSE : RIGHT_CLOSE, leftRightEndObserver);
            }
            drain();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.AbstractC18195a
        public void innerCloseError(Throwable th) {
            if (ExceptionHelper.m16587a(this.error, th)) {
                drain();
            } else {
                C17793a.m17090a(th);
            }
        }
    }
}
