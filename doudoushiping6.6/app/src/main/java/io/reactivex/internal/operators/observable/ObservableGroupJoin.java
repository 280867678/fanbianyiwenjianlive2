package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import io.reactivex.subjects.UnicastSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractC18238a<TLeft, R> {

    /* renamed from: b */
    final AbstractC17740ae<? extends TRight> f57821b;

    /* renamed from: c */
    final AbstractC17774h<? super TLeft, ? extends AbstractC17740ae<TLeftEnd>> f57822c;

    /* renamed from: d */
    final AbstractC17774h<? super TRight, ? extends AbstractC17740ae<TRightEnd>> f57823d;

    /* renamed from: e */
    final AbstractC17769c<? super TLeft, ? super AbstractC18590z<TRight>, ? extends R> f57824e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableGroupJoin$a */
    /* loaded from: classes.dex */
    public interface AbstractC18195a {
        void innerClose(boolean z, LeftRightEndObserver leftRightEndObserver);

        void innerCloseError(Throwable th);

        void innerComplete(LeftRightObserver leftRightObserver);

        void innerError(Throwable th);

        void innerValue(boolean z, Object obj);
    }

    public ObservableGroupJoin(AbstractC17740ae<TLeft> aeVar, AbstractC17740ae<? extends TRight> aeVar2, AbstractC17774h<? super TLeft, ? extends AbstractC17740ae<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC17740ae<TRightEnd>> hVar2, AbstractC17769c<? super TLeft, ? super AbstractC18590z<TRight>, ? extends R> cVar) {
        super(aeVar);
        this.f57821b = aeVar2;
        this.f57822c = hVar;
        this.f57823d = hVar2;
        this.f57824e = cVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super R> agVar) {
        GroupJoinDisposable groupJoinDisposable = new GroupJoinDisposable(agVar, this.f57822c, this.f57823d, this.f57824e);
        agVar.onSubscribe(groupJoinDisposable);
        LeftRightObserver leftRightObserver = new LeftRightObserver(groupJoinDisposable, true);
        groupJoinDisposable.disposables.mo16997a(leftRightObserver);
        LeftRightObserver leftRightObserver2 = new LeftRightObserver(groupJoinDisposable, false);
        groupJoinDisposable.disposables.mo16997a(leftRightObserver2);
        this.f58049a.subscribe(leftRightObserver);
        this.f57821b.subscribe(leftRightObserver2);
    }

    /* loaded from: classes.dex */
    static final class GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements AbstractC17789b, AbstractC18195a {
        private static final long serialVersionUID = -6071216598687999801L;
        final AbstractC17742ag<? super R> actual;
        volatile boolean cancelled;
        final AbstractC17774h<? super TLeft, ? extends AbstractC17740ae<TLeftEnd>> leftEnd;
        int leftIndex;
        final AbstractC17769c<? super TLeft, ? super AbstractC18590z<TRight>, ? extends R> resultSelector;
        final AbstractC17774h<? super TRight, ? extends AbstractC17740ae<TRightEnd>> rightEnd;
        int rightIndex;
        static final Integer LEFT_VALUE = 1;
        static final Integer RIGHT_VALUE = 2;
        static final Integer LEFT_CLOSE = 3;
        static final Integer RIGHT_CLOSE = 4;
        final C17788a disposables = new C17788a();
        final C18470a<Object> queue = new C18470a<>(AbstractC18590z.m15232d());
        final Map<Integer, UnicastSubject<TRight>> lefts = new LinkedHashMap();
        final Map<Integer, TRight> rights = new LinkedHashMap();
        final AtomicReference<Throwable> error = new AtomicReference<>();
        final AtomicInteger active = new AtomicInteger(2);

        GroupJoinDisposable(AbstractC17742ag<? super R> agVar, AbstractC17774h<? super TLeft, ? extends AbstractC17740ae<TLeftEnd>> hVar, AbstractC17774h<? super TRight, ? extends AbstractC17740ae<TRightEnd>> hVar2, AbstractC17769c<? super TLeft, ? super AbstractC18590z<TRight>, ? extends R> cVar) {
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
            for (UnicastSubject<TRight> unicastSubject : this.lefts.values()) {
                unicastSubject.onError(a);
            }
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
                        for (UnicastSubject<TRight> unicastSubject : this.lefts.values()) {
                            unicastSubject.onComplete();
                        }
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
                            UnicastSubject<TRight> a = UnicastSubject.m15598a();
                            int i2 = this.leftIndex;
                            this.leftIndex = i2 + 1;
                            this.lefts.put(Integer.valueOf(i2), a);
                            try {
                                AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.leftEnd.apply(poll), "The leftEnd returned a null ObservableSource");
                                LeftRightEndObserver leftRightEndObserver = new LeftRightEndObserver(this, true, i2);
                                this.disposables.mo16997a(leftRightEndObserver);
                                aeVar.subscribe(leftRightEndObserver);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    cancelAll();
                                    errorAll(agVar);
                                    return;
                                }
                                try {
                                    agVar.onNext((Object) C17871a.m16931a(this.resultSelector.apply(poll, a), "The resultSelector returned a null value"));
                                    for (TRight tright : this.rights.values()) {
                                        a.onNext(tright);
                                    }
                                } catch (Throwable th) {
                                    fail(th, agVar, aVar);
                                    return;
                                }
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
                                LeftRightEndObserver leftRightEndObserver2 = new LeftRightEndObserver(this, false, i3);
                                this.disposables.mo16997a(leftRightEndObserver2);
                                aeVar2.subscribe(leftRightEndObserver2);
                                if (this.error.get() != null) {
                                    aVar.clear();
                                    cancelAll();
                                    errorAll(agVar);
                                    return;
                                }
                                for (UnicastSubject<TRight> unicastSubject2 : this.lefts.values()) {
                                    unicastSubject2.onNext(poll);
                                }
                            } catch (Throwable th3) {
                                fail(th3, agVar, aVar);
                                return;
                            }
                        } else if (num == LEFT_CLOSE) {
                            LeftRightEndObserver leftRightEndObserver3 = (LeftRightEndObserver) poll;
                            UnicastSubject<TRight> remove = this.lefts.remove(Integer.valueOf(leftRightEndObserver3.index));
                            this.disposables.mo16994b(leftRightEndObserver3);
                            if (remove != null) {
                                remove.onComplete();
                            }
                        } else if (num == RIGHT_CLOSE) {
                            LeftRightEndObserver leftRightEndObserver4 = (LeftRightEndObserver) poll;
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
        public void innerComplete(LeftRightObserver leftRightObserver) {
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
        public void innerClose(boolean z, LeftRightEndObserver leftRightEndObserver) {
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

    /* loaded from: classes.dex */
    static final class LeftRightObserver extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<Object>, AbstractC17789b {
        private static final long serialVersionUID = 1883890389173668373L;
        final boolean isLeft;
        final AbstractC18195a parent;

        /* JADX INFO: Access modifiers changed from: package-private */
        public LeftRightObserver(AbstractC18195a aVar, boolean z) {
            this.parent = aVar;
            this.isLeft = z;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(Object obj) {
            this.parent.innerValue(this.isLeft, obj);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.parent.innerComplete(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class LeftRightEndObserver extends AtomicReference<AbstractC17789b> implements AbstractC17742ag<Object>, AbstractC17789b {
        private static final long serialVersionUID = 1883890389173668373L;
        final int index;
        final boolean isLeft;
        final AbstractC18195a parent;

        /* JADX INFO: Access modifiers changed from: package-private */
        public LeftRightEndObserver(AbstractC18195a aVar, boolean z, int i) {
            this.parent = aVar;
            this.isLeft = z;
            this.index = i;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(Object obj) {
            if (DisposableHelper.dispose(this)) {
                this.parent.innerClose(this.isLeft, this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.parent.innerCloseError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.parent.innerClose(this.isLeft, this);
        }
    }
}
