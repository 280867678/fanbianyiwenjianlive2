package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R> {

    /* renamed from: b */
    public final ObservableSource<? extends TRight> f38420b;

    /* renamed from: c */
    public final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> f38421c;

    /* renamed from: d */
    public final Function<? super TRight, ? extends ObservableSource<TRightEnd>> f38422d;

    /* renamed from: e */
    public final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> f38423e;

    /* loaded from: classes2.dex */
    static final class GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, JoinSupport {

        /* renamed from: a */
        public static final Integer f38424a = 1;

        /* renamed from: b */
        public static final Integer f38425b = 2;

        /* renamed from: c */
        public static final Integer f38426c = 3;

        /* renamed from: d */
        public static final Integer f38427d = 4;

        /* renamed from: e */
        public final Observer<? super R> f38428e;

        /* renamed from: k */
        public final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> f38434k;

        /* renamed from: l */
        public final Function<? super TRight, ? extends ObservableSource<TRightEnd>> f38435l;

        /* renamed from: m */
        public final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> f38436m;

        /* renamed from: o */
        public int f38438o;

        /* renamed from: p */
        public int f38439p;

        /* renamed from: q */
        public volatile boolean f38440q;

        /* renamed from: g */
        public final CompositeDisposable f38430g = new CompositeDisposable();

        /* renamed from: f */
        public final SpscLinkedArrayQueue<Object> f38429f = new SpscLinkedArrayQueue<>(Observable.m5691b());

        /* renamed from: h */
        public final Map<Integer, UnicastSubject<TRight>> f38431h = new LinkedHashMap();

        /* renamed from: i */
        public final Map<Integer, TRight> f38432i = new LinkedHashMap();

        /* renamed from: j */
        public final AtomicReference<Throwable> f38433j = new AtomicReference<>();

        /* renamed from: n */
        public final AtomicInteger f38437n = new AtomicInteger(2);

        public GroupJoinDisposable(Observer<? super R> observer, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> function, Function<? super TRight, ? extends ObservableSource<TRightEnd>> function2, BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> biFunction) {
            this.f38428e = observer;
            this.f38434k = function;
            this.f38435l = function2;
            this.f38436m = biFunction;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38440q) {
                this.f38440q = true;
                m5034b();
                if (getAndIncrement() == 0) {
                    this.f38429f.clear();
                }
            }
        }

        /* renamed from: b */
        public void m5034b() {
            this.f38430g.mo124a();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public void m5033c() {
            if (getAndIncrement() == 0) {
                SpscLinkedArrayQueue<?> spscLinkedArrayQueue = this.f38429f;
                Observer<? super R> observer = this.f38428e;
                int i = 1;
                while (!this.f38440q) {
                    if (this.f38433j.get() != null) {
                        spscLinkedArrayQueue.clear();
                        m5034b();
                        m5036a(observer);
                        return;
                    }
                    boolean z = this.f38437n.get() == 0;
                    Integer num = (Integer) spscLinkedArrayQueue.poll();
                    boolean z2 = num == null;
                    if (z && z2) {
                        for (UnicastSubject<TRight> unicastSubject : this.f38431h.values()) {
                            unicastSubject.mo115c();
                        }
                        this.f38431h.clear();
                        this.f38432i.clear();
                        this.f38430g.mo124a();
                        observer.mo115c();
                        return;
                    } else if (z2) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        Object poll = spscLinkedArrayQueue.poll();
                        if (num == f38424a) {
                            UnicastSubject<TRight> l = UnicastSubject.m4464l();
                            int i2 = this.f38438o;
                            this.f38438o = i2 + 1;
                            this.f38431h.put(Integer.valueOf(i2), l);
                            try {
                                ObservableSource apply = this.f38434k.apply(poll);
                                ObjectHelper.m5573a(apply, "The leftEnd returned a null ObservableSource");
                                ObservableSource observableSource = apply;
                                LeftRightEndObserver leftRightEndObserver = new LeftRightEndObserver(this, true, i2);
                                this.f38430g.mo5602b(leftRightEndObserver);
                                observableSource.mo4970a(leftRightEndObserver);
                                if (this.f38433j.get() != null) {
                                    spscLinkedArrayQueue.clear();
                                    m5034b();
                                    m5036a(observer);
                                    return;
                                }
                                try {
                                    Object obj = (R) this.f38436m.apply(poll, l);
                                    ObjectHelper.m5573a(obj, "The resultSelector returned a null value");
                                    observer.mo118a((Observer<? super R>) obj);
                                    for (TRight tright : this.f38432i.values()) {
                                        l.mo118a((UnicastSubject<TRight>) tright);
                                    }
                                } catch (Throwable th) {
                                    m5035a(th, observer, spscLinkedArrayQueue);
                                    return;
                                }
                            } catch (Throwable th2) {
                                m5035a(th2, observer, spscLinkedArrayQueue);
                                return;
                            }
                        } else if (num == f38425b) {
                            int i3 = this.f38439p;
                            this.f38439p = i3 + 1;
                            this.f38432i.put(Integer.valueOf(i3), poll);
                            try {
                                ObservableSource apply2 = this.f38435l.apply(poll);
                                ObjectHelper.m5573a(apply2, "The rightEnd returned a null ObservableSource");
                                ObservableSource observableSource2 = apply2;
                                LeftRightEndObserver leftRightEndObserver2 = new LeftRightEndObserver(this, false, i3);
                                this.f38430g.mo5602b(leftRightEndObserver2);
                                observableSource2.mo4970a(leftRightEndObserver2);
                                if (this.f38433j.get() != null) {
                                    spscLinkedArrayQueue.clear();
                                    m5034b();
                                    m5036a(observer);
                                    return;
                                }
                                for (UnicastSubject<TRight> unicastSubject2 : this.f38431h.values()) {
                                    unicastSubject2.mo118a((UnicastSubject<TRight>) poll);
                                }
                            } catch (Throwable th3) {
                                m5035a(th3, observer, spscLinkedArrayQueue);
                                return;
                            }
                        } else if (num == f38426c) {
                            LeftRightEndObserver leftRightEndObserver3 = (LeftRightEndObserver) poll;
                            UnicastSubject<TRight> remove = this.f38431h.remove(Integer.valueOf(leftRightEndObserver3.f38443c));
                            this.f38430g.mo5604a(leftRightEndObserver3);
                            if (remove != null) {
                                remove.mo115c();
                            }
                        } else if (num == f38427d) {
                            LeftRightEndObserver leftRightEndObserver4 = (LeftRightEndObserver) poll;
                            this.f38432i.remove(Integer.valueOf(leftRightEndObserver4.f38443c));
                            this.f38430g.mo5604a(leftRightEndObserver4);
                        }
                    }
                }
                spscLinkedArrayQueue.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38440q;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* renamed from: b */
        public void mo5018b(Throwable th) {
            if (ExceptionHelper.m4674a(this.f38433j, th)) {
                this.f38437n.decrementAndGet();
                m5033c();
                return;
            }
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void m5036a(Observer<?> observer) {
            Throwable a = ExceptionHelper.m4675a(this.f38433j);
            for (UnicastSubject<TRight> unicastSubject : this.f38431h.values()) {
                unicastSubject.mo117a(a);
            }
            this.f38431h.clear();
            this.f38432i.clear();
            observer.mo117a(a);
        }

        /* renamed from: a */
        public void m5035a(Throwable th, Observer<?> observer, SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
            Exceptions.m5628b(th);
            ExceptionHelper.m4674a(this.f38433j, th);
            spscLinkedArrayQueue.clear();
            m5034b();
            m5036a(observer);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5024a(LeftRightObserver leftRightObserver) {
            this.f38430g.mo5601c(leftRightObserver);
            this.f38437n.decrementAndGet();
            m5033c();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5020a(boolean z, Object obj) {
            synchronized (this) {
                this.f38429f.m4801a(z ? f38424a : f38425b, (Integer) obj);
            }
            m5033c();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5021a(boolean z, LeftRightEndObserver leftRightEndObserver) {
            synchronized (this) {
                this.f38429f.m4801a(z ? f38426c : f38427d, (Integer) leftRightEndObserver);
            }
            m5033c();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableGroupJoin.JoinSupport
        /* renamed from: a */
        public void mo5023a(Throwable th) {
            if (ExceptionHelper.m4674a(this.f38433j, th)) {
                m5033c();
            } else {
                RxJavaPlugins.m4582b(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface JoinSupport {
        /* renamed from: a */
        void mo5024a(LeftRightObserver leftRightObserver);

        /* renamed from: a */
        void mo5023a(Throwable th);

        /* renamed from: a */
        void mo5021a(boolean z, LeftRightEndObserver leftRightEndObserver);

        /* renamed from: a */
        void mo5020a(boolean z, Object obj);

        /* renamed from: b */
        void mo5018b(Throwable th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class LeftRightEndObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable {

        /* renamed from: a */
        public final JoinSupport f38441a;

        /* renamed from: b */
        public final boolean f38442b;

        /* renamed from: c */
        public final int f38443c;

        public LeftRightEndObserver(JoinSupport joinSupport, boolean z, int i) {
            this.f38441a = joinSupport;
            this.f38442b = z;
            this.f38443c = i;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38441a.mo5021a(this.f38442b, this);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(Object obj) {
            if (DisposableHelper.m5617a((AtomicReference<Disposable>) this)) {
                this.f38441a.mo5021a(this.f38442b, this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38441a.mo5023a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class LeftRightObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable {

        /* renamed from: a */
        public final JoinSupport f38444a;

        /* renamed from: b */
        public final boolean f38445b;

        public LeftRightObserver(JoinSupport joinSupport, boolean z) {
            this.f38444a = joinSupport;
            this.f38445b = z;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38444a.mo5024a(this);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(Object obj) {
            this.f38444a.mo5020a(this.f38445b, obj);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38444a.mo5018b(th);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super R> observer) {
        GroupJoinDisposable groupJoinDisposable = new GroupJoinDisposable(observer, this.f38421c, this.f38422d, this.f38423e);
        observer.mo119a((Disposable) groupJoinDisposable);
        LeftRightObserver leftRightObserver = new LeftRightObserver(groupJoinDisposable, true);
        groupJoinDisposable.f38430g.mo5602b(leftRightObserver);
        LeftRightObserver leftRightObserver2 = new LeftRightObserver(groupJoinDisposable, false);
        groupJoinDisposable.f38430g.mo5602b(leftRightObserver2);
        this.f37911a.mo4970a(leftRightObserver);
        this.f38420b.mo4970a(leftRightObserver2);
    }
}
