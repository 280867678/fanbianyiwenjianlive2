package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableSequenceEqual<T> extends Observable<Boolean> {

    /* renamed from: a */
    public final ObservableSource<? extends T> f38772a;

    /* renamed from: b */
    public final ObservableSource<? extends T> f38773b;

    /* renamed from: c */
    public final BiPredicate<? super T, ? super T> f38774c;

    /* renamed from: d */
    public final int f38775d;

    /* loaded from: classes2.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {

        /* renamed from: a */
        public final Observer<? super Boolean> f38776a;

        /* renamed from: b */
        public final BiPredicate<? super T, ? super T> f38777b;

        /* renamed from: c */
        public final ArrayCompositeDisposable f38778c = new ArrayCompositeDisposable(2);

        /* renamed from: d */
        public final ObservableSource<? extends T> f38779d;

        /* renamed from: e */
        public final ObservableSource<? extends T> f38780e;

        /* renamed from: f */
        public final EqualObserver<T>[] f38781f;

        /* renamed from: g */
        public volatile boolean f38782g;

        /* renamed from: h */
        public T f38783h;

        /* renamed from: i */
        public T f38784i;

        public EqualCoordinator(Observer<? super Boolean> observer, int i, ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate) {
            this.f38776a = observer;
            this.f38779d = observableSource;
            this.f38780e = observableSource2;
            this.f38777b = biPredicate;
            this.f38781f = r3;
            EqualObserver<T>[] equalObserverArr = {new EqualObserver<>(this, 0, i), new EqualObserver<>(this, 1, i)};
        }

        /* renamed from: a */
        public boolean m4943a(Disposable disposable, int i) {
            return this.f38778c.m5620a(i, disposable);
        }

        /* renamed from: b */
        public void m4941b() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() == 0) {
                EqualObserver<T>[] equalObserverArr = this.f38781f;
                EqualObserver<T> equalObserver = equalObserverArr[0];
                SpscLinkedArrayQueue<T> spscLinkedArrayQueue = equalObserver.f38786b;
                EqualObserver<T> equalObserver2 = equalObserverArr[1];
                SpscLinkedArrayQueue<T> spscLinkedArrayQueue2 = equalObserver2.f38786b;
                int i = 1;
                while (!this.f38782g) {
                    boolean z = equalObserver.f38788d;
                    if (!z || (th2 = equalObserver.f38789e) == null) {
                        boolean z2 = equalObserver2.f38788d;
                        if (!z2 || (th = equalObserver2.f38789e) == null) {
                            if (this.f38783h == null) {
                                this.f38783h = spscLinkedArrayQueue.poll();
                            }
                            boolean z3 = this.f38783h == null;
                            if (this.f38784i == null) {
                                this.f38784i = spscLinkedArrayQueue2.poll();
                            }
                            boolean z4 = this.f38784i == null;
                            if (z && z2 && z3 && z4) {
                                this.f38776a.mo118a((Observer<? super Boolean>) true);
                                this.f38776a.mo115c();
                                return;
                            } else if (!z || !z2 || z3 == z4) {
                                if (!z3 && !z4) {
                                    try {
                                        if (!this.f38777b.test((T) this.f38783h, (T) this.f38784i)) {
                                            m4942a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                                            this.f38776a.mo118a((Observer<? super Boolean>) false);
                                            this.f38776a.mo115c();
                                            return;
                                        }
                                        this.f38783h = null;
                                        this.f38784i = null;
                                    } catch (Throwable th3) {
                                        Exceptions.m5628b(th3);
                                        m4942a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                                        this.f38776a.mo117a(th3);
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
                                m4942a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                                this.f38776a.mo118a((Observer<? super Boolean>) false);
                                this.f38776a.mo115c();
                                return;
                            }
                        } else {
                            m4942a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                            this.f38776a.mo117a(th);
                            return;
                        }
                    } else {
                        m4942a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                        this.f38776a.mo117a(th2);
                        return;
                    }
                }
                spscLinkedArrayQueue.clear();
                spscLinkedArrayQueue2.clear();
            }
        }

        /* renamed from: c */
        public void m4940c() {
            EqualObserver<T>[] equalObserverArr = this.f38781f;
            this.f38779d.mo4970a(equalObserverArr[0]);
            this.f38780e.mo4970a(equalObserverArr[1]);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38782g;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38782g) {
                this.f38782g = true;
                this.f38778c.mo124a();
                if (getAndIncrement() == 0) {
                    EqualObserver<T>[] equalObserverArr = this.f38781f;
                    equalObserverArr[0].f38786b.clear();
                    equalObserverArr[1].f38786b.clear();
                }
            }
        }

        /* renamed from: a */
        public void m4942a(SpscLinkedArrayQueue<T> spscLinkedArrayQueue, SpscLinkedArrayQueue<T> spscLinkedArrayQueue2) {
            this.f38782g = true;
            spscLinkedArrayQueue.clear();
            spscLinkedArrayQueue2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class EqualObserver<T> implements Observer<T> {

        /* renamed from: a */
        public final EqualCoordinator<T> f38785a;

        /* renamed from: b */
        public final SpscLinkedArrayQueue<T> f38786b;

        /* renamed from: c */
        public final int f38787c;

        /* renamed from: d */
        public volatile boolean f38788d;

        /* renamed from: e */
        public Throwable f38789e;

        public EqualObserver(EqualCoordinator<T> equalCoordinator, int i, int i2) {
            this.f38785a = equalCoordinator;
            this.f38787c = i;
            this.f38786b = new SpscLinkedArrayQueue<>(i2);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f38785a.m4943a(disposable, this.f38787c);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38788d = true;
            this.f38785a.m4941b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38786b.offer(t);
            this.f38785a.m4941b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38789e = th;
            this.f38788d = true;
            this.f38785a.m4941b();
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Boolean> observer) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(observer, this.f38775d, this.f38772a, this.f38773b, this.f38774c);
        observer.mo119a((Disposable) equalCoordinator);
        equalCoordinator.m4940c();
    }
}
