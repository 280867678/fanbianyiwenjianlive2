package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes2.dex */
public final class BehaviorSubject<T> extends Subject<T> {

    /* renamed from: a */
    public static final Object[] f40034a = new Object[0];

    /* renamed from: b */
    public static final BehaviorDisposable[] f40035b = new BehaviorDisposable[0];

    /* renamed from: c */
    public static final BehaviorDisposable[] f40036c = new BehaviorDisposable[0];

    /* renamed from: j */
    public long f40043j;

    /* renamed from: f */
    public final ReadWriteLock f40039f = new ReentrantReadWriteLock();

    /* renamed from: g */
    public final Lock f40040g = this.f40039f.readLock();

    /* renamed from: h */
    public final Lock f40041h = this.f40039f.writeLock();

    /* renamed from: e */
    public final AtomicReference<BehaviorDisposable<T>[]> f40038e = new AtomicReference<>(f40035b);

    /* renamed from: d */
    public final AtomicReference<Object> f40037d = new AtomicReference<>();

    /* renamed from: i */
    public final AtomicReference<Throwable> f40042i = new AtomicReference<>();

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo119a(Disposable disposable) {
        if (this.f40042i.get() != null) {
            disposable.mo124a();
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        BehaviorDisposable<T> behaviorDisposable = new BehaviorDisposable<>(observer, this);
        observer.mo119a((Disposable) behaviorDisposable);
        if (!m4515a((BehaviorDisposable) behaviorDisposable)) {
            Throwable th = this.f40042i.get();
            if (th == ExceptionHelper.f39818a) {
                observer.mo115c();
            } else {
                observer.mo117a(th);
            }
        } else if (behaviorDisposable.f40050g) {
            m4514b((BehaviorDisposable) behaviorDisposable);
        } else {
            behaviorDisposable.m4510b();
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: c */
    public void mo115c() {
        if (this.f40042i.compareAndSet(null, ExceptionHelper.f39818a)) {
            Object c = NotificationLite.m4654c();
            for (BehaviorDisposable<T> behaviorDisposable : m4512e(c)) {
                behaviorDisposable.m4511a(c, this.f40043j);
            }
        }
    }

    /* renamed from: d */
    public void m4513d(Object obj) {
        this.f40041h.lock();
        this.f40043j++;
        this.f40037d.lazySet(obj);
        this.f40041h.unlock();
    }

    /* renamed from: e */
    public BehaviorDisposable<T>[] m4512e(Object obj) {
        BehaviorDisposable<T>[] andSet = this.f40038e.getAndSet(f40036c);
        if (andSet != f40036c) {
            m4513d(obj);
        }
        return andSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class BehaviorDisposable<T> implements Disposable, AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {

        /* renamed from: a */
        public final Observer<? super T> f40044a;

        /* renamed from: b */
        public final BehaviorSubject<T> f40045b;

        /* renamed from: c */
        public boolean f40046c;

        /* renamed from: d */
        public boolean f40047d;

        /* renamed from: e */
        public AppendOnlyLinkedArrayList<Object> f40048e;

        /* renamed from: f */
        public boolean f40049f;

        /* renamed from: g */
        public volatile boolean f40050g;

        /* renamed from: h */
        public long f40051h;

        public BehaviorDisposable(Observer<? super T> observer, BehaviorSubject<T> behaviorSubject) {
            this.f40044a = observer;
            this.f40045b = behaviorSubject;
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f40050g) {
                this.f40050g = true;
                this.f40045b.m4514b((BehaviorDisposable) this);
            }
        }

        /* renamed from: b */
        public void m4510b() {
            if (!this.f40050g) {
                synchronized (this) {
                    if (!this.f40050g) {
                        if (!this.f40046c) {
                            BehaviorSubject<T> behaviorSubject = this.f40045b;
                            Lock lock = behaviorSubject.f40040g;
                            lock.lock();
                            this.f40051h = behaviorSubject.f40043j;
                            Object obj = behaviorSubject.f40037d.get();
                            lock.unlock();
                            this.f40047d = obj != null;
                            this.f40046c = true;
                            if (obj != null && !test(obj)) {
                                m4509c();
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: c */
        public void m4509c() {
            AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList;
            while (!this.f40050g) {
                synchronized (this) {
                    appendOnlyLinkedArrayList = this.f40048e;
                    if (appendOnlyLinkedArrayList == null) {
                        this.f40047d = false;
                        return;
                    }
                    this.f40048e = null;
                }
                appendOnlyLinkedArrayList.m4700a((AppendOnlyLinkedArrayList.NonThrowingPredicate<? super Object>) this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f40050g;
        }

        @Override // io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate, io.reactivex.functions.Predicate
        public boolean test(Object obj) {
            return this.f40050g || NotificationLite.m4661a(obj, this.f40044a);
        }

        /* renamed from: a */
        public void m4511a(Object obj, long j) {
            if (!this.f40050g) {
                if (!this.f40049f) {
                    synchronized (this) {
                        if (!this.f40050g) {
                            if (this.f40051h != j) {
                                if (this.f40047d) {
                                    AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.f40048e;
                                    if (appendOnlyLinkedArrayList == null) {
                                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>(4);
                                        this.f40048e = appendOnlyLinkedArrayList;
                                    }
                                    appendOnlyLinkedArrayList.m4699a((AppendOnlyLinkedArrayList<Object>) obj);
                                    return;
                                }
                                this.f40046c = true;
                                this.f40049f = true;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
                test(obj);
            }
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo118a(T t) {
        ObjectHelper.m5573a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f40042i.get() == null) {
            NotificationLite.m4651e(t);
            m4513d(t);
            for (BehaviorDisposable<T> behaviorDisposable : this.f40038e.get()) {
                behaviorDisposable.m4511a(t, this.f40043j);
            }
        }
    }

    @Override // io.reactivex.Observer
    /* renamed from: a */
    public void mo117a(Throwable th) {
        ObjectHelper.m5573a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f40042i.compareAndSet(null, th)) {
            RxJavaPlugins.m4582b(th);
            return;
        }
        Object a = NotificationLite.m4659a(th);
        for (BehaviorDisposable<T> behaviorDisposable : m4512e(a)) {
            behaviorDisposable.m4511a(a, this.f40043j);
        }
    }

    /* renamed from: b */
    public void m4514b(BehaviorDisposable<T> behaviorDisposable) {
        BehaviorDisposable<T>[] behaviorDisposableArr;
        BehaviorDisposable<T>[] behaviorDisposableArr2;
        do {
            behaviorDisposableArr = this.f40038e.get();
            int length = behaviorDisposableArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (behaviorDisposableArr[i2] == behaviorDisposable) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        behaviorDisposableArr2 = f40035b;
                    } else {
                        BehaviorDisposable<T>[] behaviorDisposableArr3 = new BehaviorDisposable[length - 1];
                        System.arraycopy(behaviorDisposableArr, 0, behaviorDisposableArr3, 0, i);
                        System.arraycopy(behaviorDisposableArr, i + 1, behaviorDisposableArr3, i, (length - i) - 1);
                        behaviorDisposableArr2 = behaviorDisposableArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f40038e.compareAndSet(behaviorDisposableArr, behaviorDisposableArr2));
    }

    /* renamed from: a */
    public boolean m4515a(BehaviorDisposable<T> behaviorDisposable) {
        BehaviorDisposable<T>[] behaviorDisposableArr;
        BehaviorDisposable<T>[] behaviorDisposableArr2;
        do {
            behaviorDisposableArr = this.f40038e.get();
            if (behaviorDisposableArr == f40036c) {
                return false;
            }
            int length = behaviorDisposableArr.length;
            behaviorDisposableArr2 = new BehaviorDisposable[length + 1];
            System.arraycopy(behaviorDisposableArr, 0, behaviorDisposableArr2, 0, length);
            behaviorDisposableArr2[length] = behaviorDisposable;
        } while (!this.f40038e.compareAndSet(behaviorDisposableArr, behaviorDisposableArr2));
        return true;
    }
}
