package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableWindow<T> extends AbstractObservableWithUpstream<T, Observable<T>> {

    /* renamed from: b */
    public final long f39026b;

    /* renamed from: c */
    public final long f39027c;

    /* renamed from: d */
    public final int f39028d;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super Observable<T>> observer) {
        long j = this.f39026b;
        long j2 = this.f39027c;
        if (j == j2) {
            this.f37911a.mo4970a(new WindowExactObserver(observer, j, this.f39028d));
        } else {
            this.f37911a.mo4970a(new WindowSkipObserver(observer, j, j2, this.f39028d));
        }
    }

    /* loaded from: classes2.dex */
    static final class WindowExactObserver<T> extends AtomicInteger implements Observer<T>, Disposable, Runnable {

        /* renamed from: a */
        public final Observer<? super Observable<T>> f39029a;

        /* renamed from: b */
        public final long f39030b;

        /* renamed from: c */
        public final int f39031c;

        /* renamed from: d */
        public long f39032d;

        /* renamed from: e */
        public Disposable f39033e;

        /* renamed from: f */
        public UnicastSubject<T> f39034f;

        /* renamed from: g */
        public volatile boolean f39035g;

        public WindowExactObserver(Observer<? super Observable<T>> observer, long j, int i) {
            this.f39029a = observer;
            this.f39030b = j;
            this.f39031c = i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39033e, disposable)) {
                this.f39033e = disposable;
                this.f39029a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            UnicastSubject<T> unicastSubject = this.f39034f;
            if (unicastSubject != null) {
                this.f39034f = null;
                unicastSubject.mo115c();
            }
            this.f39029a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39035g;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f39035g) {
                this.f39033e.mo124a();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            UnicastSubject<T> unicastSubject = this.f39034f;
            if (unicastSubject == null && !this.f39035g) {
                unicastSubject = UnicastSubject.m4470a(this.f39031c, this);
                this.f39034f = unicastSubject;
                this.f39029a.mo118a(unicastSubject);
            }
            if (unicastSubject != null) {
                unicastSubject.mo118a((UnicastSubject<T>) t);
                long j = this.f39032d + 1;
                this.f39032d = j;
                if (j >= this.f39030b) {
                    this.f39032d = 0L;
                    this.f39034f = null;
                    unicastSubject.mo115c();
                    if (this.f39035g) {
                        this.f39033e.mo124a();
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            UnicastSubject<T> unicastSubject = this.f39034f;
            if (unicastSubject != null) {
                this.f39034f = null;
                unicastSubject.mo117a(th);
            }
            this.f39029a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39035g = true;
        }
    }

    /* loaded from: classes2.dex */
    static final class WindowSkipObserver<T> extends AtomicBoolean implements Observer<T>, Disposable, Runnable {

        /* renamed from: a */
        public final Observer<? super Observable<T>> f39036a;

        /* renamed from: b */
        public final long f39037b;

        /* renamed from: c */
        public final long f39038c;

        /* renamed from: d */
        public final int f39039d;

        /* renamed from: f */
        public long f39041f;

        /* renamed from: g */
        public volatile boolean f39042g;

        /* renamed from: h */
        public long f39043h;

        /* renamed from: i */
        public Disposable f39044i;

        /* renamed from: j */
        public final AtomicInteger f39045j = new AtomicInteger();

        /* renamed from: e */
        public final ArrayDeque<UnicastSubject<T>> f39040e = new ArrayDeque<>();

        public WindowSkipObserver(Observer<? super Observable<T>> observer, long j, long j2, int i) {
            this.f39036a = observer;
            this.f39037b = j;
            this.f39038c = j2;
            this.f39039d = i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f39044i, disposable)) {
                this.f39044i = disposable;
                this.f39036a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.f39040e;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().mo115c();
            }
            this.f39036a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f39042g;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f39045j.decrementAndGet() == 0 && this.f39042g) {
                this.f39044i.mo124a();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.f39040e;
            long j = this.f39041f;
            long j2 = this.f39038c;
            if (j % j2 == 0 && !this.f39042g) {
                this.f39045j.getAndIncrement();
                UnicastSubject<T> a = UnicastSubject.m4470a(this.f39039d, this);
                arrayDeque.offer(a);
                this.f39036a.mo118a(a);
            }
            long j3 = this.f39043h + 1;
            Iterator<UnicastSubject<T>> it = arrayDeque.iterator();
            while (it.hasNext()) {
                it.next().mo118a((UnicastSubject<T>) t);
            }
            if (j3 >= this.f39037b) {
                arrayDeque.poll().mo115c();
                if (!arrayDeque.isEmpty() || !this.f39042g) {
                    this.f39043h = j3 - j2;
                } else {
                    this.f39044i.mo124a();
                    return;
                }
            } else {
                this.f39043h = j3;
            }
            this.f39041f = j + 1;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.f39040e;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().mo117a(th);
            }
            this.f39036a.mo117a(th);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f39042g = true;
        }
    }
}
