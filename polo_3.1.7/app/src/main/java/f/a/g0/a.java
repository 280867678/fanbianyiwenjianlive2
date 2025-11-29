package f.a.g0;

import f.a.b0.b.b;
import f.a.b0.i.a;
import f.a.r;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: BehaviorSubject.java */
/* loaded from: classes2.dex */
public final class a<T> extends c<T> {

    /* renamed from: i  reason: collision with root package name */
    public static final C0179a[] f14526i = new C0179a[0];
    public static final C0179a[] j = new C0179a[0];

    /* renamed from: h  reason: collision with root package name */
    public long f14533h;

    /* renamed from: d  reason: collision with root package name */
    public final ReadWriteLock f14529d = new ReentrantReadWriteLock();

    /* renamed from: e  reason: collision with root package name */
    public final Lock f14530e = this.f14529d.readLock();

    /* renamed from: f  reason: collision with root package name */
    public final Lock f14531f = this.f14529d.writeLock();

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReference<C0179a<T>[]> f14528c = new AtomicReference<>(f14526i);

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReference<Object> f14527b = new AtomicReference<>();

    /* renamed from: g  reason: collision with root package name */
    public final AtomicReference<Throwable> f14532g = new AtomicReference<>();

    public static <T> a<T> m() {
        return new a<>();
    }

    public boolean a(C0179a<T> aVar) {
        C0179a<T>[] aVarArr;
        C0179a<T>[] aVarArr2;
        do {
            aVarArr = this.f14528c.get();
            if (aVarArr == j) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new C0179a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!this.f14528c.compareAndSet(aVarArr, aVarArr2));
        return true;
    }

    @Override // f.a.m
    public void b(r<? super T> rVar) {
        C0179a<T> aVar = new C0179a<>(rVar, this);
        rVar.onSubscribe(aVar);
        if (!a((C0179a) aVar)) {
            Throwable th = this.f14532g.get();
            if (th == ExceptionHelper.f14923a) {
                rVar.onComplete();
            } else {
                rVar.onError(th);
            }
        } else if (aVar.f14540h) {
            b((C0179a) aVar);
        } else {
            aVar.a();
        }
    }

    public C0179a<T>[] c(Object obj) {
        C0179a<T>[] andSet = this.f14528c.getAndSet(j);
        if (andSet != j) {
            b(obj);
        }
        return andSet;
    }

    @Override // f.a.r
    public void onComplete() {
        if (this.f14532g.compareAndSet(null, ExceptionHelper.f14923a)) {
            Object complete = NotificationLite.complete();
            for (C0179a<T> aVar : c(complete)) {
                aVar.a(complete, this.f14533h);
            }
        }
    }

    @Override // f.a.r
    public void onError(Throwable th) {
        b.a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f14532g.compareAndSet(null, th)) {
            f.a.e0.a.b(th);
            return;
        }
        Object error = NotificationLite.error(th);
        for (C0179a<T> aVar : c(error)) {
            aVar.a(error, this.f14533h);
        }
    }

    @Override // f.a.r
    public void onNext(T t) {
        b.a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f14532g.get() == null) {
            Object next = NotificationLite.next(t);
            b(next);
            for (C0179a<T> aVar : this.f14528c.get()) {
                aVar.a(next, this.f14533h);
            }
        }
    }

    @Override // f.a.r
    public void onSubscribe(f.a.y.b bVar) {
        if (this.f14532g.get() != null) {
            bVar.dispose();
        }
    }

    public void b(C0179a<T> aVar) {
        C0179a<T>[] aVarArr;
        C0179a<T>[] aVarArr2;
        do {
            aVarArr = this.f14528c.get();
            int length = aVarArr.length;
            if (length != 0) {
                int i2 = -1;
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        break;
                    } else if (aVarArr[i3] == aVar) {
                        i2 = i3;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i2 >= 0) {
                    if (length == 1) {
                        aVarArr2 = f14526i;
                    } else {
                        C0179a<T>[] aVarArr3 = new C0179a[length - 1];
                        System.arraycopy(aVarArr, 0, aVarArr3, 0, i2);
                        System.arraycopy(aVarArr, i2 + 1, aVarArr3, i2, (length - i2) - 1);
                        aVarArr2 = aVarArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f14528c.compareAndSet(aVarArr, aVarArr2));
    }

    /* compiled from: BehaviorSubject.java */
    /* renamed from: f.a.g0.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0179a<T> implements f.a.y.b, a.AbstractC0177a<Object> {

        /* renamed from: b  reason: collision with root package name */
        public final r<? super T> f14534b;

        /* renamed from: c  reason: collision with root package name */
        public final a<T> f14535c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f14536d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f14537e;

        /* renamed from: f  reason: collision with root package name */
        public f.a.b0.i.a<Object> f14538f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f14539g;

        /* renamed from: h  reason: collision with root package name */
        public volatile boolean f14540h;

        /* renamed from: i  reason: collision with root package name */
        public long f14541i;

        public C0179a(r<? super T> rVar, a<T> aVar) {
            this.f14534b = rVar;
            this.f14535c = aVar;
        }

        public void a() {
            if (!this.f14540h) {
                synchronized (this) {
                    if (!this.f14540h) {
                        if (!this.f14536d) {
                            a<T> aVar = this.f14535c;
                            Lock lock = aVar.f14530e;
                            lock.lock();
                            this.f14541i = aVar.f14533h;
                            Object obj = aVar.f14527b.get();
                            lock.unlock();
                            this.f14537e = obj != null;
                            this.f14536d = true;
                            if (obj != null && !test(obj)) {
                                b();
                            }
                        }
                    }
                }
            }
        }

        public void b() {
            f.a.b0.i.a<Object> aVar;
            while (!this.f14540h) {
                synchronized (this) {
                    aVar = this.f14538f;
                    if (aVar == null) {
                        this.f14537e = false;
                        return;
                    }
                    this.f14538f = null;
                }
                aVar.a((a.AbstractC0177a<? super Object>) this);
            }
        }

        @Override // f.a.y.b
        public void dispose() {
            if (!this.f14540h) {
                this.f14540h = true;
                this.f14535c.b((C0179a) this);
            }
        }

        @Override // f.a.y.b
        public boolean isDisposed() {
            return this.f14540h;
        }

        @Override // f.a.b0.i.a.AbstractC0177a, f.a.a0.j
        public boolean test(Object obj) {
            return this.f14540h || NotificationLite.accept(obj, this.f14534b);
        }

        public void a(Object obj, long j) {
            if (!this.f14540h) {
                if (!this.f14539g) {
                    synchronized (this) {
                        if (!this.f14540h) {
                            if (this.f14541i != j) {
                                if (this.f14537e) {
                                    f.a.b0.i.a<Object> aVar = this.f14538f;
                                    if (aVar == null) {
                                        aVar = new f.a.b0.i.a<>(4);
                                        this.f14538f = aVar;
                                    }
                                    aVar.a((f.a.b0.i.a<Object>) obj);
                                    return;
                                }
                                this.f14536d = true;
                                this.f14539g = true;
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

    public void b(Object obj) {
        this.f14531f.lock();
        this.f14533h++;
        this.f14527b.lazySet(obj);
        this.f14531f.unlock();
    }
}
