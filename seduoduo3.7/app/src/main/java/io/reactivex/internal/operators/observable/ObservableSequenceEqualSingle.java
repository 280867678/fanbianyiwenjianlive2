package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableSequenceEqualSingle<T> extends Single<Boolean> implements FuseToObservable<Boolean> {

    /* renamed from: a */
    public final ObservableSource<? extends T> f38790a;

    /* renamed from: b */
    public final ObservableSource<? extends T> f38791b;

    /* renamed from: c */
    public final BiPredicate<? super T, ? super T> f38792c;

    /* renamed from: d */
    public final int f38793d;

    /* loaded from: classes2.dex */
    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {

        /* renamed from: a */
        public final SingleObserver<? super Boolean> f38794a;

        /* renamed from: b */
        public final BiPredicate<? super T, ? super T> f38795b;

        /* renamed from: c */
        public final ArrayCompositeDisposable f38796c = new ArrayCompositeDisposable(2);

        /* renamed from: d */
        public final ObservableSource<? extends T> f38797d;

        /* renamed from: e */
        public final ObservableSource<? extends T> f38798e;

        /* renamed from: f */
        public final EqualObserver<T>[] f38799f;

        /* renamed from: g */
        public volatile boolean f38800g;

        /* renamed from: h */
        public T f38801h;

        /* renamed from: i */
        public T f38802i;

        public EqualCoordinator(SingleObserver<? super Boolean> singleObserver, int i, ObservableSource<? extends T> observableSource, ObservableSource<? extends T> observableSource2, BiPredicate<? super T, ? super T> biPredicate) {
            this.f38794a = singleObserver;
            this.f38797d = observableSource;
            this.f38798e = observableSource2;
            this.f38795b = biPredicate;
            this.f38799f = r3;
            EqualObserver<T>[] equalObserverArr = {new EqualObserver<>(this, 0, i), new EqualObserver<>(this, 1, i)};
        }

        /* renamed from: a */
        public boolean m4939a(Disposable disposable, int i) {
            return this.f38796c.m5620a(i, disposable);
        }

        /* renamed from: b */
        public void m4937b() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() == 0) {
                EqualObserver<T>[] equalObserverArr = this.f38799f;
                EqualObserver<T> equalObserver = equalObserverArr[0];
                SpscLinkedArrayQueue<T> spscLinkedArrayQueue = equalObserver.f38804b;
                EqualObserver<T> equalObserver2 = equalObserverArr[1];
                SpscLinkedArrayQueue<T> spscLinkedArrayQueue2 = equalObserver2.f38804b;
                int i = 1;
                while (!this.f38800g) {
                    boolean z = equalObserver.f38806d;
                    if (!z || (th2 = equalObserver.f38807e) == null) {
                        boolean z2 = equalObserver2.f38806d;
                        if (!z2 || (th = equalObserver2.f38807e) == null) {
                            if (this.f38801h == null) {
                                this.f38801h = spscLinkedArrayQueue.poll();
                            }
                            boolean z3 = this.f38801h == null;
                            if (this.f38802i == null) {
                                this.f38802i = spscLinkedArrayQueue2.poll();
                            }
                            boolean z4 = this.f38802i == null;
                            if (z && z2 && z3 && z4) {
                                this.f38794a.mo4472c(true);
                                return;
                            } else if (!z || !z2 || z3 == z4) {
                                if (!z3 && !z4) {
                                    try {
                                        if (!this.f38795b.test((T) this.f38801h, (T) this.f38802i)) {
                                            m4938a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                                            this.f38794a.mo4472c(false);
                                            return;
                                        }
                                        this.f38801h = null;
                                        this.f38802i = null;
                                    } catch (Throwable th3) {
                                        Exceptions.m5628b(th3);
                                        m4938a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                                        this.f38794a.mo4475a(th3);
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
                                m4938a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                                this.f38794a.mo4472c(false);
                                return;
                            }
                        } else {
                            m4938a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                            this.f38794a.mo4475a(th);
                            return;
                        }
                    } else {
                        m4938a(spscLinkedArrayQueue, spscLinkedArrayQueue2);
                        this.f38794a.mo4475a(th2);
                        return;
                    }
                }
                spscLinkedArrayQueue.clear();
                spscLinkedArrayQueue2.clear();
            }
        }

        /* renamed from: c */
        public void m4936c() {
            EqualObserver<T>[] equalObserverArr = this.f38799f;
            this.f38797d.mo4970a(equalObserverArr[0]);
            this.f38798e.mo4970a(equalObserverArr[1]);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38800g;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38800g) {
                this.f38800g = true;
                this.f38796c.mo124a();
                if (getAndIncrement() == 0) {
                    EqualObserver<T>[] equalObserverArr = this.f38799f;
                    equalObserverArr[0].f38804b.clear();
                    equalObserverArr[1].f38804b.clear();
                }
            }
        }

        /* renamed from: a */
        public void m4938a(SpscLinkedArrayQueue<T> spscLinkedArrayQueue, SpscLinkedArrayQueue<T> spscLinkedArrayQueue2) {
            this.f38800g = true;
            spscLinkedArrayQueue.clear();
            spscLinkedArrayQueue2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class EqualObserver<T> implements Observer<T> {

        /* renamed from: a */
        public final EqualCoordinator<T> f38803a;

        /* renamed from: b */
        public final SpscLinkedArrayQueue<T> f38804b;

        /* renamed from: c */
        public final int f38805c;

        /* renamed from: d */
        public volatile boolean f38806d;

        /* renamed from: e */
        public Throwable f38807e;

        public EqualObserver(EqualCoordinator<T> equalCoordinator, int i, int i2) {
            this.f38803a = equalCoordinator;
            this.f38805c = i;
            this.f38804b = new SpscLinkedArrayQueue<>(i2);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            this.f38803a.m4939a(disposable, this.f38805c);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38806d = true;
            this.f38803a.m4937b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38804b.offer(t);
            this.f38803a.m4937b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38807e = th;
            this.f38806d = true;
            this.f38803a.m4937b();
        }
    }

    @Override // io.reactivex.Single
    /* renamed from: b */
    public void mo4474b(SingleObserver<? super Boolean> singleObserver) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(singleObserver, this.f38793d, this.f38790a, this.f38791b, this.f38792c);
        singleObserver.mo4477a(equalCoordinator);
        equalCoordinator.m4936c();
    }
}
