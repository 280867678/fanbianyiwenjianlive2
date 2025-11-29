package f.a.b0.b;

import android.support.v7.widget.RecyclerView;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.Comparator;
import java.util.concurrent.Callable;

/* compiled from: Functions.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final f.a.a0.h<Object, Object> f14263a = new l();

    /* renamed from: b  reason: collision with root package name */
    public static final Runnable f14264b = new i();

    /* renamed from: c  reason: collision with root package name */
    public static final f.a.a0.a f14265c = new f();

    /* renamed from: d  reason: collision with root package name */
    public static final f.a.a0.e<Object> f14266d = new g();

    /* renamed from: e  reason: collision with root package name */
    public static final f.a.a0.e<Throwable> f14267e = new q();

    /* renamed from: f  reason: collision with root package name */
    public static final f.a.a0.i f14268f = new h();

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0170a<T1, T2, R> implements f.a.a0.h<Object[], R> {

        /* renamed from: b  reason: collision with root package name */
        public final f.a.a0.b<? super T1, ? super T2, ? extends R> f14269b;

        public C0170a(f.a.a0.b<? super T1, ? super T2, ? extends R> bVar) {
            this.f14269b = bVar;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 2) {
                return (R) this.f14269b.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class b<T1, T2, T3, T4, R> implements f.a.a0.h<Object[], R> {

        /* renamed from: b  reason: collision with root package name */
        public final f.a.a0.f<T1, T2, T3, T4, R> f14270b;

        public b(f.a.a0.f<T1, T2, T3, T4, R> fVar) {
            this.f14270b = fVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 4) {
                return (R) this.f14270b.a(objArr[0], objArr[1], objArr[2], objArr[3]);
            }
            throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class c<T1, T2, T3, T4, T5, R> implements f.a.a0.h<Object[], R> {

        /* renamed from: b  reason: collision with root package name */
        public final f.a.a0.g<T1, T2, T3, T4, T5, R> f14271b;

        public c(f.a.a0.g<T1, T2, T3, T4, T5, R> gVar) {
            this.f14271b = gVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 5) {
                return (R) this.f14271b.a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class d<T, U> implements f.a.a0.h<T, U> {

        /* renamed from: b  reason: collision with root package name */
        public final Class<U> f14272b;

        public d(Class<U> cls) {
            this.f14272b = cls;
        }

        @Override // f.a.a0.h
        public U apply(T t) throws Exception {
            return this.f14272b.cast(t);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class e<T, U> implements f.a.a0.j<T> {

        /* renamed from: b  reason: collision with root package name */
        public final Class<U> f14273b;

        public e(Class<U> cls) {
            this.f14273b = cls;
        }

        @Override // f.a.a0.j
        public boolean test(T t) throws Exception {
            return this.f14273b.isInstance(t);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class f implements f.a.a0.a {
        @Override // f.a.a0.a
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class g implements f.a.a0.e<Object> {
        @Override // f.a.a0.e
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class h implements f.a.a0.i {
        @Override // f.a.a0.i
        public void a(long j) {
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class i implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class j implements f.a.a0.e<Throwable> {
        /* renamed from: a */
        public void accept(Throwable th) {
            f.a.e0.a.b(th);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class k implements f.a.a0.j<Object> {
        @Override // f.a.a0.j
        public boolean test(Object obj) {
            return false;
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class l implements f.a.a0.h<Object, Object> {
        @Override // f.a.a0.h
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class m<T, U> implements Callable<U>, f.a.a0.h<T, U> {

        /* renamed from: b  reason: collision with root package name */
        public final U f14274b;

        public m(U u) {
            this.f14274b = u;
        }

        @Override // f.a.a0.h
        public U apply(T t) throws Exception {
            return this.f14274b;
        }

        @Override // java.util.concurrent.Callable
        public U call() throws Exception {
            return this.f14274b;
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class n implements f.a.a0.e<h.b.c> {
        /* renamed from: a */
        public void accept(h.b.c cVar) throws Exception {
            cVar.request(RecyclerView.FOREVER_NS);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class o implements Comparator<Object> {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class p implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class q implements f.a.a0.e<Throwable> {
        /* renamed from: a */
        public void accept(Throwable th) {
            f.a.e0.a.b(new OnErrorNotImplementedException(th));
        }
    }

    /* compiled from: Functions.java */
    /* loaded from: classes2.dex */
    public static final class r implements f.a.a0.j<Object> {
        @Override // f.a.a0.j
        public boolean test(Object obj) {
            return true;
        }
    }

    static {
        new j();
        new r();
        new k();
        new p();
        new o();
        new n();
    }

    public static <T1, T2, R> f.a.a0.h<Object[], R> a(f.a.a0.b<? super T1, ? super T2, ? extends R> bVar) {
        f.a.b0.b.b.a(bVar, "f is null");
        return new C0170a(bVar);
    }

    public static <T> f.a.a0.h<T, T> b() {
        return (f.a.a0.h<T, T>) f14263a;
    }

    public static <T, U> f.a.a0.j<T> b(Class<U> cls) {
        return new e(cls);
    }

    public static <T1, T2, T3, T4, R> f.a.a0.h<Object[], R> a(f.a.a0.f<T1, T2, T3, T4, R> fVar) {
        f.a.b0.b.b.a(fVar, "f is null");
        return new b(fVar);
    }

    public static <T1, T2, T3, T4, T5, R> f.a.a0.h<Object[], R> a(f.a.a0.g<T1, T2, T3, T4, T5, R> gVar) {
        f.a.b0.b.b.a(gVar, "f is null");
        return new c(gVar);
    }

    public static <T> f.a.a0.e<T> a() {
        return (f.a.a0.e<T>) f14266d;
    }

    public static <T> Callable<T> a(T t) {
        return new m(t);
    }

    public static <T, U> f.a.a0.h<T, U> a(Class<U> cls) {
        return new d(cls);
    }
}
