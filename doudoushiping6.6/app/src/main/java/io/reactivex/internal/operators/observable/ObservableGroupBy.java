package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.queue.C18470a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p469d.AbstractC17787b;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class ObservableGroupBy<T, K, V> extends AbstractC18238a<T, AbstractC17787b<K, V>> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends K> f57815b;

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends V> f57816c;

    /* renamed from: d */
    final int f57817d;

    /* renamed from: e */
    final boolean f57818e;

    public ObservableGroupBy(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, int i, boolean z) {
        super(aeVar);
        this.f57815b = hVar;
        this.f57816c = hVar2;
        this.f57817d = i;
        this.f57818e = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super AbstractC17787b<K, V>> agVar) {
        this.f58049a.subscribe(new GroupByObserver(agVar, this.f57815b, this.f57816c, this.f57817d, this.f57818e));
    }

    /* loaded from: classes.dex */
    public static final class GroupByObserver<T, K, V> extends AtomicInteger implements AbstractC17742ag<T>, AbstractC17789b {
        static final Object NULL_KEY = new Object();
        private static final long serialVersionUID = -3688291656102519502L;
        final AbstractC17742ag<? super AbstractC17787b<K, V>> actual;
        final int bufferSize;
        final boolean delayError;
        final AbstractC17774h<? super T, ? extends K> keySelector;

        /* renamed from: s */
        AbstractC17789b f57819s;
        final AbstractC17774h<? super T, ? extends V> valueSelector;
        final AtomicBoolean cancelled = new AtomicBoolean();
        final Map<Object, C18194a<K, V>> groups = new ConcurrentHashMap();

        public GroupByObserver(AbstractC17742ag<? super AbstractC17787b<K, V>> agVar, AbstractC17774h<? super T, ? extends K> hVar, AbstractC17774h<? super T, ? extends V> hVar2, int i, boolean z) {
            this.actual = agVar;
            this.keySelector = hVar;
            this.valueSelector = hVar2;
            this.bufferSize = i;
            this.delayError = z;
            lazySet(1);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57819s, bVar)) {
                this.f57819s = bVar;
                this.actual.onSubscribe(this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            try {
                K apply = this.keySelector.apply(t);
                Object obj = apply != null ? apply : NULL_KEY;
                C18194a<K, V> aVar = this.groups.get(obj);
                if (aVar == null) {
                    if (!this.cancelled.get()) {
                        aVar = C18194a.m16771a(apply, this.bufferSize, this, this.delayError);
                        this.groups.put(obj, aVar);
                        getAndIncrement();
                        this.actual.onNext(aVar);
                    } else {
                        return;
                    }
                }
                try {
                    aVar.m16769m((C18194a) C17871a.m16931a(this.valueSelector.apply(t), "The value supplied is null"));
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    this.f57819s.dispose();
                    onError(th);
                }
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.f57819s.dispose();
                onError(th2);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            ArrayList<C18194a> arrayList = new ArrayList(this.groups.values());
            this.groups.clear();
            for (C18194a aVar : arrayList) {
                aVar.m16770b(th);
            }
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            ArrayList<C18194a> arrayList = new ArrayList(this.groups.values());
            this.groups.clear();
            for (C18194a aVar : arrayList) {
                aVar.m16772a();
            }
            this.actual.onComplete();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.f57819s.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled.get();
        }

        public void cancel(K k) {
            if (k == null) {
                k = (K) NULL_KEY;
            }
            this.groups.remove(k);
            if (decrementAndGet() == 0) {
                this.f57819s.dispose();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableGroupBy$a */
    /* loaded from: classes.dex */
    public static final class C18194a<K, T> extends AbstractC17787b<K, T> {

        /* renamed from: a */
        final State<T, K> f57820a;

        /* renamed from: a */
        public static <T, K> C18194a<K, T> m16771a(K k, int i, GroupByObserver<?, K, T> groupByObserver, boolean z) {
            return new C18194a<>(k, new State(i, groupByObserver, k, z));
        }

        protected C18194a(K k, State<T, K> state) {
            super(k);
            this.f57820a = state;
        }

        @Override // io.reactivex.AbstractC18590z
        /* renamed from: a */
        protected void mo409a(AbstractC17742ag<? super T> agVar) {
            this.f57820a.subscribe(agVar);
        }

        /* renamed from: m */
        public void m16769m(T t) {
            this.f57820a.onNext(t);
        }

        /* renamed from: b */
        public void m16770b(Throwable th) {
            this.f57820a.onError(th);
        }

        /* renamed from: a */
        public void m16772a() {
            this.f57820a.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class State<T, K> extends AtomicInteger implements AbstractC17740ae<T>, AbstractC17789b {
        private static final long serialVersionUID = -3852313036005250360L;
        final boolean delayError;
        volatile boolean done;
        Throwable error;
        final K key;
        final GroupByObserver<?, K, T> parent;
        final C18470a<T> queue;
        final AtomicBoolean cancelled = new AtomicBoolean();
        final AtomicBoolean once = new AtomicBoolean();
        final AtomicReference<AbstractC17742ag<? super T>> actual = new AtomicReference<>();

        State(int i, GroupByObserver<?, K, T> groupByObserver, K k, boolean z) {
            this.queue = new C18470a<>(i);
            this.parent = groupByObserver;
            this.key = k;
            this.delayError = z;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.actual.lazySet(null);
                this.parent.cancel(this.key);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.cancelled.get();
        }

        @Override // io.reactivex.AbstractC17740ae
        public void subscribe(AbstractC17742ag<? super T> agVar) {
            if (this.once.compareAndSet(false, true)) {
                agVar.onSubscribe(this);
                this.actual.lazySet(agVar);
                if (this.cancelled.get()) {
                    this.actual.lazySet(null);
                } else {
                    drain();
                }
            } else {
                EmptyDisposable.error(new IllegalStateException("Only one Observer allowed!"), agVar);
            }
        }

        public void onNext(T t) {
            this.queue.offer(t);
            drain();
        }

        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        void drain() {
            if (getAndIncrement() == 0) {
                C18470a<T> aVar = this.queue;
                boolean z = this.delayError;
                AbstractC17742ag<? super T> agVar = this.actual.get();
                int i = 1;
                while (true) {
                    if (agVar != null) {
                        while (true) {
                            boolean z2 = this.done;
                            Object obj = (T) aVar.poll();
                            boolean z3 = obj == null;
                            if (!checkTerminated(z2, z3, agVar, z)) {
                                if (z3) {
                                    break;
                                }
                                agVar.onNext(obj);
                            } else {
                                return;
                            }
                        }
                    }
                    i = addAndGet(-i);
                    if (i != 0) {
                        if (agVar == null) {
                            agVar = this.actual.get();
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        boolean checkTerminated(boolean z, boolean z2, AbstractC17742ag<? super T> agVar, boolean z3) {
            if (this.cancelled.get()) {
                this.queue.clear();
                this.parent.cancel(this.key);
                this.actual.lazySet(null);
                return true;
            } else if (!z) {
                return false;
            } else {
                if (!z3) {
                    Throwable th = this.error;
                    if (th != null) {
                        this.queue.clear();
                        this.actual.lazySet(null);
                        agVar.onError(th);
                        return true;
                    } else if (!z2) {
                        return false;
                    } else {
                        this.actual.lazySet(null);
                        agVar.onComplete();
                        return true;
                    }
                } else if (!z2) {
                    return false;
                } else {
                    Throwable th2 = this.error;
                    this.actual.lazySet(null);
                    if (th2 != null) {
                        agVar.onError(th2);
                    } else {
                        agVar.onComplete();
                    }
                    return true;
                }
            }
        }
    }
}
