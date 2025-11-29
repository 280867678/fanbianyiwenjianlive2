package io1.reactivex.subjects;

import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import io1.reactivex.Observer;
import io1.reactivex.p484b0.p486b.ObjectHelper;
import io1.reactivex.p484b0.p497i.AppendOnlyLinkedArrayList;
import io1.reactivex.plugins.RxJavaPlugins;
import io1.reactivex.disposables.Disposable;

/* renamed from: f.a.g0.a */
/* loaded from: classes2.dex */
public final class BehaviorSubject<T> extends Subject<T> {

    /* renamed from: i */
    public static final C6209a[] f20805i = new C6209a[0];

    /* renamed from: j */
    public static final C6209a[] f20806j = new C6209a[0];

    /* renamed from: h */
    public long f20813h;

    /* renamed from: d */
    public final ReadWriteLock f20809d = new ReentrantReadWriteLock();

    /* renamed from: e */
    public final Lock f20810e = this.f20809d.readLock();

    /* renamed from: f */
    public final Lock f20811f = this.f20809d.writeLock();

    /* renamed from: c */
    public final AtomicReference<C6209a<T>[]> f20808c = new AtomicReference<>(f20805i);

    /* renamed from: b */
    public final AtomicReference<Object> f20807b = new AtomicReference<>();

    /* renamed from: g */
    public final AtomicReference<Throwable> f20812g = new AtomicReference<>();

    /* renamed from: m */
    public static <T> BehaviorSubject<T> m542m() {
        return new BehaviorSubject<>();
    }

    /* renamed from: a */
    public boolean m546a(C6209a<T> aVar) {
        C6209a<T>[] aVarArr;
        C6209a<T>[] aVarArr2;
        do {
            aVarArr = this.f20808c.get();
            if (aVarArr == f20806j) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new C6209a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!this.f20808c.compareAndSet(aVarArr, aVarArr2));
        return true;
    }

    @Override // p481f.p482a.Observable
    /* renamed from: b */
    public void mo100b(Observer<? super T> rVar) {
        C6209a<T> aVar = new C6209a<>(rVar, this);
        rVar.onSubscribe(aVar);
        if (!m546a((C6209a) aVar)) {
            Throwable th = this.f20812g.get();
            if (th == ExceptionHelper.f21241a) {
                rVar.onComplete();
            } else {
                rVar.onError(th);
            }
        } else if (aVar.f20820h) {
            m545b((C6209a) aVar);
        } else {
            aVar.m541a();
        }
    }

    /* renamed from: c */
    public C6209a<T>[] m543c(Object obj) {
        C6209a<T>[] andSet = this.f20808c.getAndSet(f20806j);
        if (andSet != f20806j) {
            m544b(obj);
        }
        return andSet;
    }

    @Override // p481f.p482a.Observer
    public void onComplete() {
        if (this.f20812g.compareAndSet(null, ExceptionHelper.f21241a)) {
            Object complete = NotificationLite.complete();
            for (C6209a<T> aVar : m543c(complete)) {
                aVar.m540a(complete, this.f20813h);
            }
        }
    }

    @Override // p481f.p482a.Observer
    public void onError(Throwable th) {
        ObjectHelper.m694a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f20812g.compareAndSet(null, th)) {
            RxJavaPlugins.m586b(th);
            return;
        }
        Object error = NotificationLite.error(th);
        for (C6209a<T> aVar : m543c(error)) {
            aVar.m540a(error, this.f20813h);
        }
    }

    @Override // p481f.p482a.Observer
    public void onNext(T t) {
        ObjectHelper.m694a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f20812g.get() == null) {
            Object next = NotificationLite.next(t);
            m544b(next);
            for (C6209a<T> aVar : this.f20808c.get()) {
                aVar.m540a(next, this.f20813h);
            }
        }
    }

    @Override // p481f.p482a.Observer
    public void onSubscribe(Disposable bVar) {
        if (this.f20812g.get() != null) {
            bVar.dispose();
        }
    }

    /* renamed from: b */
    public void m545b(C6209a<T> aVar) {
        C6209a<T>[] aVarArr;
        C6209a<T>[] aVarArr2;
        do {
            aVarArr = this.f20808c.get();
            int length = aVarArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (aVarArr[i2] == aVar) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        aVarArr2 = f20805i;
                    } else {
                        C6209a<T>[] aVarArr3 = new C6209a[length - 1];
                        System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                        System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                        aVarArr2 = aVarArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f20808c.compareAndSet(aVarArr, aVarArr2));
    }

    /* compiled from: BehaviorSubject.java */
    /* renamed from: f.a.g0.a$a */
    /* loaded from: classes2.dex */
    public static final class C6209a<T> implements Disposable, AppendOnlyLinkedArrayList.AbstractC6200a<Object> {

        /* renamed from: b */
        public final Observer<? super T> f20814b;

        /* renamed from: c */
        public final BehaviorSubject<T> f20815c;

        /* renamed from: d */
        public boolean f20816d;

        /* renamed from: e */
        public boolean f20817e;

        /* renamed from: f */
        public AppendOnlyLinkedArrayList<Object> f20818f;

        /* renamed from: g */
        public boolean f20819g;

        /* renamed from: h */
        public volatile boolean f20820h;

        /* renamed from: i */
        public long f20821i;

        public C6209a(Observer<? super T> rVar, BehaviorSubject<T> aVar) {
            this.f20814b = rVar;
            this.f20815c = aVar;
        }

        /* renamed from: a */
        public void m541a() {
            if (!this.f20820h) {
                synchronized (this) {
                    if (!this.f20820h) {
                        if (!this.f20816d) {
                            BehaviorSubject<T> aVar = this.f20815c;
                            Lock lock = aVar.f20810e;
                            lock.lock();
                            this.f20821i = aVar.f20813h;
                            Object obj = aVar.f20807b.get();
                            lock.unlock();
                            this.f20817e = obj != null;
                            this.f20816d = true;
                            if (obj != null && !test(obj)) {
                                m539b();
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        public void m539b() {
            AppendOnlyLinkedArrayList<Object> aVar;
            while (!this.f20820h) {
                synchronized (this) {
                    aVar = this.f20818f;
                    if (aVar == null) {
                        this.f20817e = false;
                        return;
                    }
                    this.f20818f = null;
                }
                aVar.m633a((AppendOnlyLinkedArrayList.AbstractC6200a<? super Object>) this);
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public void dispose() {
            if (!this.f20820h) {
                this.f20820h = true;
                this.f20815c.m545b((C6209a) this);
            }
        }

        @Override // p481f.p482a.p507y.Disposable
        public boolean isDisposed() {
            return this.f20820h;
        }

        @Override // p481f.p482a.p484b0.p497i.AppendOnlyLinkedArrayList.AbstractC6200a, p481f.p482a.p483a0.AbstractC6140j
        public boolean test(Object obj) {
            return this.f20820h || NotificationLite.accept(obj, this.f20814b);
        }

        /* renamed from: a */
        public void m540a(Object obj, long j) {
            if (!this.f20820h) {
                if (!this.f20819g) {
                    synchronized (this) {
                        if (!this.f20820h) {
                            if (this.f20821i != j) {
                                if (this.f20817e) {
                                    AppendOnlyLinkedArrayList<Object> aVar = this.f20818f;
                                    if (aVar == null) {
                                        aVar = new AppendOnlyLinkedArrayList<>(4);
                                        this.f20818f = aVar;
                                    }
                                    aVar.m630a((AppendOnlyLinkedArrayList<Object>) obj);
                                    return;
                                }
                                this.f20816d = true;
                                this.f20819g = true;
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

    /* renamed from: b */
    public void m544b(Object obj) {
        this.f20811f.lock();
        this.f20813h++;
        this.f20807b.lazySet(obj);
        this.f20811f.unlock();
    }
}
