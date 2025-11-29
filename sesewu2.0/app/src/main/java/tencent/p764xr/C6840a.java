package tencent.p764xr;

import java.util.concurrent.Callable;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;
import tencent.p671ur.OnErrorNotImplementedException;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p702vr.Action;
import tencent.p702vr.BiFunction;

/* compiled from: Functions.java */
/* renamed from: tencent.xr.a */
/* loaded from: classes.dex */
public final class C6840a {

    /* renamed from: a */
    public static final Runnable f25594a = new RunnableC6844d();

    /* renamed from: b */
    public static final Action f25595b = new C6842b();

    /* renamed from: c */
    public static final AbstractC5960c<Object> f25596c = new C6843c();

    /* renamed from: d */
    public static final AbstractC5960c<Throwable> f25597d = new C6846f();

    /* compiled from: Functions.java */
    /* renamed from: tencent.xr.a$a */
    /* loaded from: classes.dex */
    public static final class C6841a<T1, T2, R> implements AbstractC5961d<Object[], R> {

        /* renamed from: a */
        public final BiFunction<? super T1, ? super T2, ? extends R> f25598a;

        public C6841a(BiFunction<? super T1, ? super T2, ? extends R> bVar) {
            this.f25598a = bVar;
        }

        @Override // tencent.p702vr.AbstractC5961d
        public Object apply(Object[] objArr) {
            Object[] objArr2 = objArr;
            if (objArr2.length == 2) {
                return this.f25598a.mo2164a(objArr2[0], objArr2[1]);
            }
            StringBuilder T = outline.m3646T("Array of size 2 expected but got ");
            T.append(objArr2.length);
            throw new IllegalArgumentException(T.toString());
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: tencent.xr.a$b */
    /* loaded from: classes.dex */
    public static final class C6842b implements Action {
        @Override // tencent.p702vr.Action
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: tencent.xr.a$c */
    /* loaded from: classes.dex */
    public static final class C6843c implements AbstractC5960c<Object> {
        @Override // tencent.p702vr.AbstractC5960c
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: tencent.xr.a$d */
    /* loaded from: classes.dex */
    public static final class RunnableC6844d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: tencent.xr.a$e */
    /* loaded from: classes.dex */
    public static final class CallableC6845e<T, U> implements Callable<U>, AbstractC5961d<T, U> {

        /* renamed from: a */
        public final U f25599a;

        public CallableC6845e(U u) {
            this.f25599a = u;
        }

        @Override // tencent.p702vr.AbstractC5961d
        public U apply(T t) {
            return this.f25599a;
        }

        @Override // java.util.concurrent.Callable
        public U call() {
            return this.f25599a;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: tencent.xr.a$f */
    /* loaded from: classes.dex */
    public static final class C6846f implements AbstractC5960c<Throwable> {
        @Override // tencent.p702vr.AbstractC5960c
        public void accept(Throwable th) {
            RxJavaPlugins.m7678m(new OnErrorNotImplementedException(th));
        }
    }
}
