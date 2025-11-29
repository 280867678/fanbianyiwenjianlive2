package io.reactivex.subjects;

import io.reactivex.AbstractC17742ag;
import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.util.C18519a;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p470e.C17793a;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: io.reactivex.subjects.a */
/* loaded from: classes.dex */
public final class C18575a<T> extends AbstractC18578c<T> {

    /* renamed from: a */
    final AtomicReference<Object> f59170a;

    /* renamed from: b */
    final AtomicReference<C18576a<T>[]> f59171b;

    /* renamed from: e */
    final ReadWriteLock f59172e;

    /* renamed from: f */
    final Lock f59173f;

    /* renamed from: g */
    final Lock f59174g;

    /* renamed from: h */
    final AtomicReference<Throwable> f59175h;

    /* renamed from: i */
    long f59176i;

    /* renamed from: j */
    private static final Object[] f59169j = new Object[0];

    /* renamed from: c */
    static final C18576a[] f59167c = new C18576a[0];

    /* renamed from: d */
    static final C18576a[] f59168d = new C18576a[0];

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: a */
    public static <T> C18575a<T> m15585a() {
        return new C18575a<>();
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: m */
    public static <T> C18575a<T> m15581m(T t) {
        return new C18575a<>(t);
    }

    C18575a() {
        this.f59172e = new ReentrantReadWriteLock();
        this.f59173f = this.f59172e.readLock();
        this.f59174g = this.f59172e.writeLock();
        this.f59171b = new AtomicReference<>(f59167c);
        this.f59170a = new AtomicReference<>();
        this.f59175h = new AtomicReference<>();
    }

    C18575a(T t) {
        this();
        this.f59170a.lazySet(C17871a.m16931a((Object) t, "defaultValue is null"));
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super T> agVar) {
        C18576a<T> aVar = new C18576a<>(agVar, this);
        agVar.onSubscribe(aVar);
        if (!m15584a((C18576a) aVar)) {
            Throwable th = this.f59175h.get();
            if (th == ExceptionHelper.f58984a) {
                agVar.onComplete();
            } else {
                agVar.onError(th);
            }
        } else if (aVar.f59183g) {
            m15583b((C18576a) aVar);
        } else {
            aVar.m15578a();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        if (this.f59175h.get() != null) {
            bVar.dispose();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        C17871a.m16931a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59175h.get() == null) {
            Object next = NotificationLite.next(t);
            m15579o(next);
            for (C18576a<T> aVar : this.f59171b.get()) {
                aVar.m15577a(next, this.f59176i);
            }
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f59175h.compareAndSet(null, th)) {
            C17793a.m17090a(th);
            return;
        }
        Object error = NotificationLite.error(th);
        for (C18576a<T> aVar : m15580n(error)) {
            aVar.m15577a(error, this.f59176i);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        if (this.f59175h.compareAndSet(null, ExceptionHelper.f58984a)) {
            Object complete = NotificationLite.complete();
            for (C18576a<T> aVar : m15580n(complete)) {
                aVar.m15577a(complete, this.f59176i);
            }
        }
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: b */
    public boolean mo15571b() {
        return this.f59171b.get().length != 0;
    }

    /* renamed from: T */
    int m15589T() {
        return this.f59171b.get().length;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    @AbstractC17759f
    /* renamed from: S */
    public Throwable mo15573S() {
        Object obj = this.f59170a.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    @AbstractC17759f
    /* renamed from: U */
    public T m15588U() {
        Object obj = this.f59170a.get();
        if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            return null;
        }
        return (T) NotificationLite.getValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* renamed from: V */
    public Object[] m15587V() {
        Object[] c = m15582c(f59169j);
        return c == f59169j ? new Object[0] : c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* renamed from: c */
    public T[] m15582c(T[] tArr) {
        Object obj = this.f59170a.get();
        if (obj == null || NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            if (tArr.length != 0) {
                tArr[0] = 0;
            }
            return tArr;
        }
        Object value = NotificationLite.getValue(obj);
        if (tArr.length != 0) {
            tArr[0] = value;
            if (tArr.length == 1) {
                return tArr;
            }
            tArr[1] = 0;
            return tArr;
        }
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
        tArr2[0] = value;
        return tArr2;
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: R */
    public boolean mo15574R() {
        return NotificationLite.isComplete(this.f59170a.get());
    }

    @Override // io.reactivex.subjects.AbstractC18578c
    /* renamed from: c */
    public boolean mo15570c() {
        return NotificationLite.isError(this.f59170a.get());
    }

    /* renamed from: W */
    public boolean m15586W() {
        Object obj = this.f59170a.get();
        return obj != null && !NotificationLite.isComplete(obj) && !NotificationLite.isError(obj);
    }

    /* renamed from: a */
    boolean m15584a(C18576a<T> aVar) {
        C18576a<T>[] aVarArr;
        C18576a<T>[] aVarArr2;
        do {
            aVarArr = this.f59171b.get();
            if (aVarArr == f59168d) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new C18576a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!this.f59171b.compareAndSet(aVarArr, aVarArr2));
        return true;
    }

    /* renamed from: b */
    void m15583b(C18576a<T> aVar) {
        C18576a<T>[] aVarArr;
        C18576a<T>[] aVarArr2;
        do {
            aVarArr = this.f59171b.get();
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
                        aVarArr2 = f59167c;
                    } else {
                        C18576a<T>[] aVarArr3 = new C18576a[length - 1];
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
        } while (!this.f59171b.compareAndSet(aVarArr, aVarArr2));
    }

    /* renamed from: n */
    C18576a<T>[] m15580n(Object obj) {
        C18576a<T>[] andSet = this.f59171b.getAndSet(f59168d);
        if (andSet != f59168d) {
            m15579o(obj);
        }
        return andSet;
    }

    /* renamed from: o */
    void m15579o(Object obj) {
        this.f59174g.lock();
        this.f59176i++;
        this.f59170a.lazySet(obj);
        this.f59174g.unlock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.subjects.a$a */
    /* loaded from: classes.dex */
    public static final class C18576a<T> implements AbstractC17789b, C18519a.AbstractC18520a<Object> {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f59177a;

        /* renamed from: b */
        final C18575a<T> f59178b;

        /* renamed from: c */
        boolean f59179c;

        /* renamed from: d */
        boolean f59180d;

        /* renamed from: e */
        C18519a<Object> f59181e;

        /* renamed from: f */
        boolean f59182f;

        /* renamed from: g */
        volatile boolean f59183g;

        /* renamed from: h */
        long f59184h;

        C18576a(AbstractC17742ag<? super T> agVar, C18575a<T> aVar) {
            this.f59177a = agVar;
            this.f59178b = aVar;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.f59183g) {
                this.f59183g = true;
                this.f59178b.m15583b((C18576a) this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f59183g;
        }

        /* renamed from: a */
        void m15578a() {
            if (!this.f59183g) {
                synchronized (this) {
                    if (!this.f59183g) {
                        if (!this.f59179c) {
                            C18575a<T> aVar = this.f59178b;
                            Lock lock = aVar.f59173f;
                            lock.lock();
                            this.f59184h = aVar.f59176i;
                            Object obj = aVar.f59170a.get();
                            lock.unlock();
                            this.f59180d = obj != null;
                            this.f59179c = true;
                            if (obj != null && !test(obj)) {
                                m15576b();
                            }
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        void m15577a(Object obj, long j) {
            if (!this.f59183g) {
                if (!this.f59182f) {
                    synchronized (this) {
                        if (!this.f59183g) {
                            if (this.f59184h != j) {
                                if (this.f59180d) {
                                    C18519a<Object> aVar = this.f59181e;
                                    if (aVar == null) {
                                        aVar = new C18519a<>(4);
                                        this.f59181e = aVar;
                                    }
                                    aVar.m16582a((C18519a<Object>) obj);
                                    return;
                                }
                                this.f59179c = true;
                                this.f59182f = true;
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

        @Override // io.reactivex.internal.util.C18519a.AbstractC18520a, io.reactivex.p468c.AbstractC17784r
        public boolean test(Object obj) {
            return this.f59183g || NotificationLite.accept(obj, this.f59177a);
        }

        /* renamed from: b */
        void m15576b() {
            C18519a<Object> aVar;
            while (!this.f59183g) {
                synchronized (this) {
                    aVar = this.f59181e;
                    if (aVar == null) {
                        this.f59180d = false;
                        return;
                    }
                    this.f59181e = null;
                }
                aVar.m16583a((C18519a.AbstractC18520a<? super Object>) this);
            }
        }
    }
}
