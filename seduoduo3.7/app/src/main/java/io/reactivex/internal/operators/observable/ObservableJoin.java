package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableGroupJoin;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R> {

    /* renamed from: b */
    public final ObservableSource<? extends TRight> f38496b;

    /* renamed from: c */
    public final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> f38497c;

    /* renamed from: d */
    public final Function<? super TRight, ? extends ObservableSource<TRightEnd>> f38498d;

    /* renamed from: e */
    public final BiFunction<? super TLeft, ? super TRight, ? extends R> f38499e;

    /* loaded from: classes2.dex */
    static final class JoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, ObservableGroupJoin.JoinSupport {

        /* renamed from: a */
        public static final Integer f38500a = 1;

        /* renamed from: b */
        public static final Integer f38501b = 2;

        /* renamed from: c */
        public static final Integer f38502c = 3;

        /* renamed from: d */
        public static final Integer f38503d = 4;

        /* renamed from: e */
        public final Observer<? super R> f38504e;

        /* renamed from: k */
        public final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> f38510k;

        /* renamed from: l */
        public final Function<? super TRight, ? extends ObservableSource<TRightEnd>> f38511l;

        /* renamed from: m */
        public final BiFunction<? super TLeft, ? super TRight, ? extends R> f38512m;

        /* renamed from: o */
        public int f38514o;

        /* renamed from: p */
        public int f38515p;

        /* renamed from: q */
        public volatile boolean f38516q;

        /* renamed from: g */
        public final CompositeDisposable f38506g = new CompositeDisposable();

        /* renamed from: f */
        public final SpscLinkedArrayQueue<Object> f38505f = new SpscLinkedArrayQueue<>(Observable.m5691b());

        /* renamed from: h */
        public final Map<Integer, TLeft> f38507h = new LinkedHashMap();

        /* renamed from: i */
        public final Map<Integer, TRight> f38508i = new LinkedHashMap();

        /* renamed from: j */
        public final AtomicReference<Throwable> f38509j = new AtomicReference<>();

        /* renamed from: n */
        public final AtomicInteger f38513n = new AtomicInteger(2);

        public JoinDisposable(Observer<? super R> observer, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super TLeft, ? super TRight, ? extends R> biFunction) {
            this.f38504e = observer;
            this.f38510k = function;
            this.f38511l = function2;
            this.f38512m = biFunction;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38516q) {
                this.f38516q = true;
                m5019b();
                if (getAndIncrement() == 0) {
                    this.f38505f.clear();
                }
            }
        }

        /* renamed from: b */
        public void m5019b() {
            this.f38506g.mo124a();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public void m5017c() {
            if (getAndIncrement() == 0) {
                SpscLinkedArrayQueue<?> spscLinkedArrayQueue = this.f38505f;
                Observer<? super R> observer = this.f38504e;
                int i = 1;
                while (!this.f38516q) {
                    if (this.f38509j.get() != null) {
                        spscLinkedArrayQueue.clear();
                        m5019b();
                        m5025a(observer);
                        return;
                    }
                    boolean z = this.f38513n.get() == 0;
                    Integer num = (Integer) spscLinkedArrayQueue.poll();
                    boolean z2 = num == null;
                    if (z && z2) {
                        this.f38507h.clear();
                        this.f38508i.clear();
                        this.f38506g.mo124a();
                        observer.mo115c();
                        return;
                    } else if (z2) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        Object poll = spscLinkedArrayQueue.poll();
                        if (num == f38500a) {
                            int i2 = this.f38514o;
                            this.f38514o = i2 + 1;
                            this.f38507h.put(Integer.valueOf(i2), poll);
                            try {
                                ObservableSource apply = this.f38510k.apply(poll);
                                ObjectHelper.m5573a(apply, "The leftEnd returned a null ObservableSource");
                                ObservableSource observableSource = apply;
                                ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver = new ObservableGroupJoin.LeftRightEndObserver(this, true, i2);
                                this.f38506g.mo5602b(leftRightEndObserver);
                                observableSource.mo4970a(leftRightEndObserver);
                                if (this.f38509j.get() != null) {
                                    spscLinkedArrayQueue.clear();
                                    m5019b();
                                    m5025a(observer);
                                    return;
                                }
                                for (TRight tright : this.f38508i.values()) {
                                    try {
                                        Object obj = (R) this.f38512m.apply(poll, tright);
                                        ObjectHelper.m5573a(obj, "The resultSelector returned a null value");
                                        observer.mo118a((Observer<? super R>) obj);
                                    } catch (Throwable th) {
                                        m5022a(th, observer, spscLinkedArrayQueue);
                                        return;
                                    }
                                }
                                continue;
                            } catch (Throwable th2) {
                                m5022a(th2, observer, spscLinkedArrayQueue);
                                return;
                            }
                        } else if (num == f38501b) {
                            int i3 = this.f38515p;
                            this.f38515p = i3 + 1;
                            this.f38508i.put(Integer.valueOf(i3), poll);
                            try {
                                ObservableSource apply2 = this.f38511l.apply(poll);
                                ObjectHelper.m5573a(apply2, "The rightEnd returned a null ObservableSource");
                                ObservableSource observableSource2 = apply2;
                                ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver2 = new ObservableGroupJoin.LeftRightEndObserver(this, false, i3);
                                this.f38506g.mo5602b(leftRightEndObserver2);
                                observableSource2.mo4970a(leftRightEndObserver2);
                                if (this.f38509j.get() != null) {
                                    spscLinkedArrayQueue.clear();
                                    m5019b();
                                    m5025a(observer);
                                    return;
                                }
                                for (TLeft tleft : this.f38507h.values()) {
                                    try {
                                        Object obj2 = (R) this.f38512m.apply(tleft, poll);
                                        ObjectHelper.m5573a(obj2, "The resultSelector returned a null value");
                                        observer.mo118a((Observer<? super R>) obj2);
                                    } catch (Throwable th3) {
                                        m5022a(th3, observer, spscLinkedArrayQueue);
                                        return;
                                    }
                                }
                                continue;
                            } catch (Throwable th4) {
                                m5022a(th4, observer, spscLinkedArrayQueue);
                                return;
                            }
                        } else if (num == f38502c) {
                            ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver3 = (ObservableGroupJoin.LeftRightEndObserver) poll;
                            this.f38507h.remove(Integer.valueOf(leftRightEndObserver3.f38443c));
                            this.f38506g.mo5604a(leftRightEndObserver3);
                        } else {
                            ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver4 = (ObservableGroupJoin.LeftRightEndObserver) poll;
                            this.f38508i.remove(Integer.valueOf(leftRightEndObserver4.f38443c));
                            this.f38506g.mo5604a(leftRightEndObserver4);
                        }
                    }
                }
                spscLinkedArrayQueue.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38516q;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* renamed from: b */
        public void mo5018b(Throwable th) {
            if (ExceptionHelper.m4674a(this.f38509j, th)) {
                this.f38513n.decrementAndGet();
                m5017c();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void m5025a(Observer<?> observer) {
            Throwable a = ExceptionHelper.m4675a(this.f38509j);
            this.f38507h.clear();
            this.f38508i.clear();
            observer.mo117a(a);
        }

        /* renamed from: a */
        public void m5022a(Throwable th, Observer<?> observer, SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
            Exceptions.m5628b(th);
            ExceptionHelper.m4674a(this.f38509j, th);
            spscLinkedArrayQueue.clear();
            m5019b();
            m5025a(observer);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5024a(ObservableGroupJoin.LeftRightObserver leftRightObserver) {
            this.f38506g.mo5601c(leftRightObserver);
            this.f38513n.decrementAndGet();
            m5017c();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5020a(boolean z, Object obj) {
            synchronized (this) {
                this.f38505f.m4801a(z ? f38500a : f38501b, (Integer) obj);
            }
            m5017c();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5021a(boolean z, ObservableGroupJoin.LeftRightEndObserver leftRightEndObserver) {
            synchronized (this) {
                this.f38505f.m4801a(z ? f38502c : f38503d, (Integer) leftRightEndObserver);
            }
            m5017c();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5023a(Throwable th) {
            if (ExceptionHelper.m4674a(this.f38509j, th)) {
                m5017c();
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        JoinDisposable joinDisposable = new JoinDisposable(observer, this.f38497c, this.f38498d, this.f38499e);
        observer.mo119a((Disposable) joinDisposable);
        ObservableGroupJoin.LeftRightObserver leftRightObserver = new ObservableGroupJoin.LeftRightObserver(joinDisposable, true);
        joinDisposable.f38506g.mo5602b(leftRightObserver);
        ObservableGroupJoin.LeftRightObserver leftRightObserver2 = new ObservableGroupJoin.LeftRightObserver(joinDisposable, false);
        joinDisposable.f38506g.mo5602b(leftRightObserver2);
        this.f37911a.mo4970a(leftRightObserver);
        this.f38496b.mo4970a(leftRightObserver2);
    }
}
