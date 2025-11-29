package io1.reactivex.p484b0.p486b;

import android.support.p004v7.widget.RecyclerView;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.Comparator;
import java.util.concurrent.Callable;
import io1.reactivex.functions.AbstractC6140j;
import io1.reactivex.functions.Action;
import io1.reactivex.functions.BiFunction;
import io1.reactivex.functions.Consumer;
import io1.reactivex.functions.Function;
import io1.reactivex.functions.Function4;
import io1.reactivex.functions.Function5;
import io1.reactivex.functions.LongConsumer;
import io1.reactivex.plugins.RxJavaPlugins;
import org1.p534b.AbstractC6273c;

/* renamed from: f.a.b0.b.a */
/* loaded from: classes2.dex */
public final class Functions {

    /* renamed from: a */
    public static final Function<Object, Object> f20526a = new C6152l();

    /* renamed from: b */
    public static final Runnable f20527b = new RunnableC6149i();

    /* renamed from: c */
    public static final Action f20528c = new C6146f();

    /* renamed from: d */
    public static final Consumer<Object> f20529d = new C6147g();

    /* renamed from: e */
    public static final Consumer<Throwable> f20530e = new C6157q();

    /* renamed from: f */
    public static final LongConsumer f20531f = new C6148h();

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C6141a<T1, T2, R> implements Function<Object[], R> {

        /* renamed from: b */
        public final BiFunction<? super T1, ? super T2, ? extends R> f20532b;

        public C6141a(BiFunction<? super T1, ? super T2, ? extends R> bVar) {
            this.f20532b = bVar;
        }

        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 2) {
                return (R) this.f20532b.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$b */
    /* loaded from: classes2.dex */
    public static final class C6142b<T1, T2, T3, T4, R> implements Function<Object[], R> {

        /* renamed from: b */
        public final Function4<T1, T2, T3, T4, R> f20533b;

        public C6142b(Function4<T1, T2, T3, T4, R> fVar) {
            this.f20533b = fVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 4) {
                return (R) this.f20533b.mo716a(objArr[0], objArr[1], objArr[2], objArr[3]);
            }
            throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$c */
    /* loaded from: classes2.dex */
    public static final class C6143c<T1, T2, T3, T4, T5, R> implements Function<Object[], R> {

        /* renamed from: b */
        public final Function5<T1, T2, T3, T4, T5, R> f20534b;

        public C6143c(Function5<T1, T2, T3, T4, T5, R> gVar) {
            this.f20534b = gVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 5) {
                return (R) this.f20534b.mo715a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$d */
    /* loaded from: classes2.dex */
    public static final class C6144d<T, U> implements Function<T, U> {

        /* renamed from: b */
        public final Class<U> f20535b;

        public C6144d(Class<U> cls) {
            this.f20535b = cls;
        }

        @Override // p481f.p482a.p483a0.Function
        public U apply(T t) throws Exception {
            return this.f20535b.cast(t);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$e */
    /* loaded from: classes2.dex */
    public static final class C6145e<T, U> implements AbstractC6140j<T> {

        /* renamed from: b */
        public final Class<U> f20536b;

        public C6145e(Class<U> cls) {
            this.f20536b = cls;
        }

        @Override // p481f.p482a.p483a0.AbstractC6140j
        public boolean test(T t) throws Exception {
            return this.f20536b.isInstance(t);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$f */
    /* loaded from: classes2.dex */
    public static final class C6146f implements Action {
        @Override // p481f.p482a.p483a0.Action
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$g */
    /* loaded from: classes2.dex */
    public static final class C6147g implements Consumer<Object> {
        @Override // p481f.p482a.p483a0.Consumer
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$h */
    /* loaded from: classes2.dex */
    public static final class C6148h implements LongConsumer {
        @Override // p481f.p482a.p483a0.LongConsumer
        /* renamed from: a */
        public void mo702a(long j) {
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$i */
    /* loaded from: classes2.dex */
    public static final class RunnableC6149i implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$j */
    /* loaded from: classes2.dex */
    public static final class C6150j implements Consumer<Throwable> {
        /* renamed from: a */
        public void accept(Throwable th) {
            RxJavaPlugins.m586b(th);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$k */
    /* loaded from: classes2.dex */
    public static final class C6151k implements AbstractC6140j<Object> {
        @Override // p481f.p482a.p483a0.AbstractC6140j
        public boolean test(Object obj) {
            return false;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$l */
    /* loaded from: classes2.dex */
    public static final class C6152l implements Function<Object, Object> {
        @Override // p481f.p482a.p483a0.Function
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$m */
    /* loaded from: classes2.dex */
    public static final class CallableC6153m<T, U> implements Callable<U>, Function<T, U> {

        /* renamed from: b */
        public final U f20537b;

        public CallableC6153m(U u) {
            this.f20537b = u;
        }

        @Override // p481f.p482a.p483a0.Function
        public U apply(T t) throws Exception {
            return this.f20537b;
        }

        @Override // java.util.concurrent.Callable
        public U call() throws Exception {
            return this.f20537b;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$n */
    /* loaded from: classes2.dex */
    public static final class C6154n implements Consumer<AbstractC6273c> {
        /* renamed from: a */
        public void accept(AbstractC6273c cVar) throws Exception {
            cVar.request(RecyclerView.FOREVER_NS);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$o */
    /* loaded from: classes2.dex */
    public static final class C6155o implements Comparator<Object> {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$p */
    /* loaded from: classes2.dex */
    public static final class CallableC6156p implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$q */
    /* loaded from: classes2.dex */
    public static final class C6157q implements Consumer<Throwable> {
        /* renamed from: a */
        public void accept(Throwable th) {
            RxJavaPlugins.m586b(new OnErrorNotImplementedException(th));
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: f.a.b0.b.a$r */
    /* loaded from: classes2.dex */
    public static final class C6158r implements AbstractC6140j<Object> {
        @Override // p481f.p482a.p483a0.AbstractC6140j
        public boolean test(Object obj) {
            return true;
        }
    }

    static {
        new C6150j();
        new C6158r();
        new C6151k();
        new CallableC6156p();
        new C6155o();
        new C6154n();
    }

    /* renamed from: a */
    public static <T1, T2, R> Function<Object[], R> m712a(BiFunction<? super T1, ? super T2, ? extends R> bVar) {
        ObjectHelper.m694a(bVar, "f is null");
        return new C6141a(bVar);
    }

    /* renamed from: b */
    public static <T> Function<T, T> m707b() {
        return (Function<T, T>) f20526a;
    }

    /* renamed from: b */
    public static <T, U> AbstractC6140j<T> m706b(Class<U> cls) {
        return new C6145e(cls);
    }

    /* renamed from: a */
    public static <T1, T2, T3, T4, R> Function<Object[], R> m711a(Function4<T1, T2, T3, T4, R> fVar) {
        ObjectHelper.m694a(fVar, "f is null");
        return new C6142b(fVar);
    }

    /* renamed from: a */
    public static <T1, T2, T3, T4, T5, R> Function<Object[], R> m710a(Function5<T1, T2, T3, T4, T5, R> gVar) {
        ObjectHelper.m694a(gVar, "f is null");
        return new C6143c(gVar);
    }

    /* renamed from: a */
    public static <T> Consumer<T> m713a() {
        return (Consumer<T>) f20529d;
    }

    /* renamed from: a */
    public static <T> Callable<T> m708a(T t) {
        return new CallableC6153m(t);
    }

    /* renamed from: a */
    public static <T, U> Function<T, U> m709a(Class<U> cls) {
        return new C6144d(cls);
    }
}
