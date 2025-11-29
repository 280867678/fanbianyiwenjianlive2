package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.p468c.AbstractC17770d;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class ObservableSequenceEqual<T> extends AbstractC18590z<Boolean> {

    /* renamed from: a */
    final AbstractC17740ae<? extends T> f57938a;

    /* renamed from: b */
    final AbstractC17740ae<? extends T> f57939b;

    /* renamed from: c */
    final AbstractC17770d<? super T, ? super T> f57940c;

    /* renamed from: d */
    final int f57941d;

    public ObservableSequenceEqual(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17770d<? super T, ? super T> dVar, int i) {
        this.f57938a = aeVar;
        this.f57939b = aeVar2;
        this.f57940c = dVar;
        this.f57941d = i;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super Boolean> agVar) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(agVar, this.f57941d, this.f57938a, this.f57939b, this.f57940c);
        agVar.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe();
    }

    /* loaded from: classes.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements AbstractC17789b {
        private static final long serialVersionUID = -6178010334400373240L;
        final AbstractC17742ag<? super Boolean> actual;
        volatile boolean cancelled;
        final AbstractC17770d<? super T, ? super T> comparer;
        final AbstractC17740ae<? extends T> first;
        final C18225a<T>[] observers;
        final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
        final AbstractC17740ae<? extends T> second;

        /* renamed from: v1 */
        T f57942v1;

        /* renamed from: v2 */
        T f57943v2;

        EqualCoordinator(AbstractC17742ag<? super Boolean> agVar, int i, AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17770d<? super T, ? super T> dVar) {
            this.actual = agVar;
            this.first = aeVar;
            this.second = aeVar2;
            this.comparer = dVar;
            this.observers = r3;
            C18225a<T>[] aVarArr = {new C18225a<>(this, 0, i), new C18225a<>(this, 1, i)};
        }

        boolean setDisposable(AbstractC17789b bVar, int i) {
            return this.resources.setResource(i, bVar);
        }

        void subscribe() {
            C18225a<T>[] aVarArr = this.observers;
            this.first.subscribe(aVarArr[0]);
            this.second.subscribe(aVarArr[1]);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.resources.dispose();
                if (getAndIncrement() == 0) {
                    C18225a<T>[] aVarArr = this.observers;
                    aVarArr[0].f57945b.clear();
                    aVarArr[1].f57945b.clear();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled;
        }

        void cancel(C18470a<T> aVar, C18470a<T> aVar2) {
            this.cancelled = true;
            aVar.clear();
            aVar2.clear();
        }

        void drain() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() == 0) {
                C18225a<T>[] aVarArr = this.observers;
                C18225a<T> aVar = aVarArr[0];
                C18470a<T> aVar2 = aVar.f57945b;
                C18225a<T> aVar3 = aVarArr[1];
                C18470a<T> aVar4 = aVar3.f57945b;
                int i = 1;
                while (!this.cancelled) {
                    boolean z = aVar.f57947d;
                    if (!z || (th2 = aVar.f57948e) == null) {
                        boolean z2 = aVar3.f57947d;
                        if (!z2 || (th = aVar3.f57948e) == null) {
                            if (this.f57942v1 == null) {
                                this.f57942v1 = aVar2.poll();
                            }
                            boolean z3 = this.f57942v1 == null;
                            if (this.f57943v2 == null) {
                                this.f57943v2 = aVar4.poll();
                            }
                            boolean z4 = this.f57943v2 == null;
                            if (z && z2 && z3 && z4) {
                                this.actual.onNext(true);
                                this.actual.onComplete();
                                return;
                            } else if (!z || !z2 || z3 == z4) {
                                if (!z3 && !z4) {
                                    try {
                                        if (!this.comparer.mo16929a((T) this.f57942v1, (T) this.f57943v2)) {
                                            cancel(aVar2, aVar4);
                                            this.actual.onNext(false);
                                            this.actual.onComplete();
                                            return;
                                        }
                                        this.f57942v1 = null;
                                        this.f57943v2 = null;
                                    } catch (Throwable th3) {
                                        C17797a.m17024b(th3);
                                        cancel(aVar2, aVar4);
                                        this.actual.onError(th3);
                                        return;
                                    }
                                }
                                if (z3 || z4) {
                                    i = addAndGet(-i);
                                    if (i == 0) {
                                        return;
                                    }
                                }
                            } else {
                                cancel(aVar2, aVar4);
                                this.actual.onNext(false);
                                this.actual.onComplete();
                                return;
                            }
                        } else {
                            cancel(aVar2, aVar4);
                            this.actual.onError(th);
                            return;
                        }
                    } else {
                        cancel(aVar2, aVar4);
                        this.actual.onError(th2);
                        return;
                    }
                }
                aVar2.clear();
                aVar4.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableSequenceEqual$a */
    /* loaded from: classes.dex */
    public static final class C18225a<T> implements AbstractC17742ag<T> {

        /* renamed from: a */
        final EqualCoordinator<T> f57944a;

        /* renamed from: b */
        final C18470a<T> f57945b;

        /* renamed from: c */
        final int f57946c;

        /* renamed from: d */
        volatile boolean f57947d;

        /* renamed from: e */
        Throwable f57948e;

        C18225a(EqualCoordinator<T> equalCoordinator, int i, int i2) {
            this.f57944a = equalCoordinator;
            this.f57946c = i;
            this.f57945b = new C18470a<>(i2);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f57944a.setDisposable(bVar, this.f57946c);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f57945b.offer(t);
            this.f57944a.drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f57948e = th;
            this.f57947d = true;
            this.f57944a.drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f57947d = true;
            this.f57944a.drain();
        }
    }
}
