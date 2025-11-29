package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableCache<T> extends AbstractObservableWithUpstream<T, T> implements Observer<T> {

    /* renamed from: b */
    public static final CacheDisposable[] f38057b = new CacheDisposable[0];

    /* renamed from: c */
    public static final CacheDisposable[] f38058c = new CacheDisposable[0];

    /* renamed from: d */
    public final AtomicBoolean f38059d;

    /* renamed from: e */
    public final int f38060e;

    /* renamed from: f */
    public final AtomicReference<CacheDisposable<T>[]> f38061f;

    /* renamed from: g */
    public volatile long f38062g;

    /* renamed from: h */
    public final Node<T> f38063h;

    /* renamed from: i */
    public Node<T> f38064i;

    /* renamed from: j */
    public int f38065j;

    /* renamed from: k */
    public Throwable f38066k;

    /* renamed from: l */
    public volatile boolean f38067l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class CacheDisposable<T> extends AtomicInteger implements Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38068a;

        /* renamed from: b */
        public final ObservableCache<T> f38069b;

        /* renamed from: c */
        public Node<T> f38070c;

        /* renamed from: d */
        public int f38071d;

        /* renamed from: e */
        public long f38072e;

        /* renamed from: f */
        public volatile boolean f38073f;

        public CacheDisposable(Observer<? super T> observer, ObservableCache<T> observableCache) {
            this.f38068a = observer;
            this.f38069b = observableCache;
            this.f38070c = observableCache.f38063h;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38073f) {
                this.f38073f = true;
                this.f38069b.m5111b((CacheDisposable) this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38073f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class Node<T> {

        /* renamed from: a */
        public final T[] f38074a;

        /* renamed from: b */
        public volatile Node<T> f38075b;

        public Node(int i) {
            this.f38074a = (T[]) new Object[i];
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
    }

    /* renamed from: a */
    public void m5112a(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f38061f.get();
            if (cacheDisposableArr != f38058c) {
                int length = cacheDisposableArr.length;
                cacheDisposableArr2 = new CacheDisposable[length + 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
                cacheDisposableArr2[length] = cacheDisposable;
            } else {
                return;
            }
        } while (!this.f38061f.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(observer, this);
        observer.mo119a((Disposable) cacheDisposable);
        m5112a((CacheDisposable) cacheDisposable);
        if (this.f38059d.get() || !this.f38059d.compareAndSet(false, true)) {
            m5110c((CacheDisposable) cacheDisposable);
        } else {
            this.f37911a.mo4970a(this);
        }
    }

    /* renamed from: c */
    public void m5110c(CacheDisposable<T> cacheDisposable) {
        if (cacheDisposable.getAndIncrement() == 0) {
            long j = cacheDisposable.f38072e;
            int i = cacheDisposable.f38071d;
            Node<T> node = cacheDisposable.f38070c;
            Observer<? super T> observer = cacheDisposable.f38068a;
            int i2 = this.f38060e;
            int i3 = 1;
            while (!cacheDisposable.f38073f) {
                boolean z = this.f38067l;
                boolean z2 = this.f38062g == j;
                if (z && z2) {
                    cacheDisposable.f38070c = null;
                    Throwable th = this.f38066k;
                    if (th != null) {
                        observer.mo117a(th);
                        return;
                    } else {
                        observer.mo115c();
                        return;
                    }
                } else if (!z2) {
                    if (i == i2) {
                        node = node.f38075b;
                        i = 0;
                    }
                    observer.mo118a((Observer<? super T>) node.f38074a[i]);
                    i++;
                    j++;
                } else {
                    cacheDisposable.f38072e = j;
                    cacheDisposable.f38071d = i;
                    cacheDisposable.f38070c = node;
                    i3 = cacheDisposable.addAndGet(-i3);
                    if (i3 == 0) {
                        return;
                    }
                }
            }
            cacheDisposable.f38070c = null;
        }
    }

    /* renamed from: b */
    public void m5111b(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable<T>[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.f38061f.get();
            int length = cacheDisposableArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (cacheDisposableArr[i2] == cacheDisposable) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        cacheDisposableArr2 = f38057b;
                    } else {
                        CacheDisposable<T>[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                        System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i);
                        System.arraycopy(cacheDisposableArr, i + 1, cacheDisposableArr3, i, (length - i) - 1);
                        cacheDisposableArr2 = cacheDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f38061f.compareAndSet(cacheDisposableArr, cacheDisposableArr2));
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        int i = this.f38065j;
        if (i == this.f38060e) {
            Node<T> node = new Node<>(i);
            node.f38074a[0] = t;
            this.f38065j = 1;
            this.f38064i.f38075b = node;
            this.f38064i = node;
        } else {
            this.f38064i.f38074a[i] = t;
            this.f38065j = i + 1;
        }
        this.f38062g++;
        for (CacheDisposable<T> cacheDisposable : this.f38061f.get()) {
            m5110c((CacheDisposable) cacheDisposable);
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        this.f38066k = th;
        this.f38067l = true;
        for (CacheDisposable<T> cacheDisposable : this.f38061f.getAndSet(f38058c)) {
            m5110c((CacheDisposable) cacheDisposable);
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        this.f38067l = true;
        for (CacheDisposable<T> cacheDisposable : this.f38061f.getAndSet(f38058c)) {
            m5110c((CacheDisposable) cacheDisposable);
        }
    }
}
