package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.p472a.AbstractC17820d;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.p468c.AbstractC17770d;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public final class ObservableSequenceEqualSingle<T> extends AbstractC17748ai<Boolean> implements AbstractC17820d<Boolean> {

    /* renamed from: a */
    final AbstractC17740ae<? extends T> f57949a;

    /* renamed from: b */
    final AbstractC17740ae<? extends T> f57950b;

    /* renamed from: c */
    final AbstractC17770d<? super T, ? super T> f57951c;

    /* renamed from: d */
    final int f57952d;

    public ObservableSequenceEqualSingle(AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17770d<? super T, ? super T> dVar, int i) {
        this.f57949a = aeVar;
        this.f57950b = aeVar2;
        this.f57951c = dVar;
        this.f57952d = i;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    public void mo15609b(AbstractC17751al<? super Boolean> alVar) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(alVar, this.f57952d, this.f57949a, this.f57950b, this.f57951c);
        alVar.onSubscribe(equalCoordinator);
        equalCoordinator.subscribe();
    }

    @Override // io.reactivex.internal.p472a.AbstractC17820d
    /* renamed from: R_ */
    public AbstractC18590z<Boolean> mo16682R_() {
        return C17793a.m17093a(new ObservableSequenceEqual(this.f57949a, this.f57950b, this.f57951c, this.f57952d));
    }

    /* loaded from: classes.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements AbstractC17789b {
        private static final long serialVersionUID = -6178010334400373240L;
        final AbstractC17751al<? super Boolean> actual;
        volatile boolean cancelled;
        final AbstractC17770d<? super T, ? super T> comparer;
        final AbstractC17740ae<? extends T> first;
        final C18226a<T>[] observers;
        final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
        final AbstractC17740ae<? extends T> second;

        /* renamed from: v1 */
        T f57953v1;

        /* renamed from: v2 */
        T f57954v2;

        EqualCoordinator(AbstractC17751al<? super Boolean> alVar, int i, AbstractC17740ae<? extends T> aeVar, AbstractC17740ae<? extends T> aeVar2, AbstractC17770d<? super T, ? super T> dVar) {
            this.actual = alVar;
            this.first = aeVar;
            this.second = aeVar2;
            this.comparer = dVar;
            this.observers = r3;
            C18226a<T>[] aVarArr = {new C18226a<>(this, 0, i), new C18226a<>(this, 1, i)};
        }

        boolean setDisposable(AbstractC17789b bVar, int i) {
            return this.resources.setResource(i, bVar);
        }

        void subscribe() {
            C18226a<T>[] aVarArr = this.observers;
            this.first.subscribe(aVarArr[0]);
            this.second.subscribe(aVarArr[1]);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.resources.dispose();
                if (getAndIncrement() == 0) {
                    C18226a<T>[] aVarArr = this.observers;
                    aVarArr[0].f57956b.clear();
                    aVarArr[1].f57956b.clear();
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
                C18226a<T>[] aVarArr = this.observers;
                C18226a<T> aVar = aVarArr[0];
                C18470a<T> aVar2 = aVar.f57956b;
                C18226a<T> aVar3 = aVarArr[1];
                C18470a<T> aVar4 = aVar3.f57956b;
                int i = 1;
                while (!this.cancelled) {
                    boolean z = aVar.f57958d;
                    if (!z || (th2 = aVar.f57959e) == null) {
                        boolean z2 = aVar3.f57958d;
                        if (!z2 || (th = aVar3.f57959e) == null) {
                            if (this.f57953v1 == null) {
                                this.f57953v1 = aVar2.poll();
                            }
                            boolean z3 = this.f57953v1 == null;
                            if (this.f57954v2 == null) {
                                this.f57954v2 = aVar4.poll();
                            }
                            boolean z4 = this.f57954v2 == null;
                            if (z && z2 && z3 && z4) {
                                this.actual.onSuccess(true);
                                return;
                            } else if (!z || !z2 || z3 == z4) {
                                if (!z3 && !z4) {
                                    try {
                                        if (!this.comparer.mo16929a((T) this.f57953v1, (T) this.f57954v2)) {
                                            cancel(aVar2, aVar4);
                                            this.actual.onSuccess(false);
                                            return;
                                        }
                                        this.f57953v1 = null;
                                        this.f57954v2 = null;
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
                                this.actual.onSuccess(false);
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
    /* renamed from: io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle$a */
    /* loaded from: classes.dex */
    public static final class C18226a<T> implements AbstractC17742ag<T> {

        /* renamed from: a */
        final EqualCoordinator<T> f57955a;

        /* renamed from: b */
        final C18470a<T> f57956b;

        /* renamed from: c */
        final int f57957c;

        /* renamed from: d */
        volatile boolean f57958d;

        /* renamed from: e */
        Throwable f57959e;

        C18226a(EqualCoordinator<T> equalCoordinator, int i, int i2) {
            this.f57955a = equalCoordinator;
            this.f57957c = i;
            this.f57956b = new C18470a<>(i2);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            this.f57955a.setDisposable(bVar, this.f57957c);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            this.f57956b.offer(t);
            this.f57955a.drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f57959e = th;
            this.f57958d = true;
            this.f57955a.drain();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            this.f57958d = true;
            this.f57955a.drain();
        }
    }
}
