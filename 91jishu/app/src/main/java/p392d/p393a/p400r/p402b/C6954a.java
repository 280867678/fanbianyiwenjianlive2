package p392d.p393a.p400r.p402b;

import java.util.Comparator;
import java.util.concurrent.Callable;
import p392d.p393a.p398p.C6938c;
import p392d.p393a.p399q.AbstractC6941a;
import p392d.p393a.p399q.AbstractC6942b;
import p392d.p393a.p399q.AbstractC6944d;
import p392d.p393a.p399q.AbstractC6945e;
import p392d.p393a.p399q.AbstractC6946f;
import p392d.p393a.p399q.AbstractC6947g;
import p392d.p393a.p413t.C7061a;
import p462j.p468b.AbstractC7648b;

/* renamed from: d.a.r.b.a */
/* loaded from: classes2.dex */
public final class C6954a {

    /* renamed from: a */
    static final AbstractC6945e<Object, Object> f28784a = new C6962h();

    /* renamed from: b */
    public static final Runnable f28785b = new RunnableC6959e();

    /* renamed from: c */
    public static final AbstractC6941a f28786c = new C6956b();

    /* renamed from: d */
    static final AbstractC6944d<Object> f28787d = new C6957c();

    /* renamed from: e */
    public static final AbstractC6944d<Throwable> f28788e = new C6960f();

    /* renamed from: f */
    public static final AbstractC6944d<Throwable> f28789f = new C6966l();

    /* renamed from: g */
    public static final AbstractC6946f f28790g = new C6958d();

    /* renamed from: h */
    static final AbstractC6947g<Object> f28791h = new C6967m();

    /* renamed from: i */
    static final AbstractC6947g<Object> f28792i = new C6961g();

    /* renamed from: j */
    static final Callable<Object> f28793j = new CallableC6965k();

    /* renamed from: k */
    static final Comparator<Object> f28794k = new C6964j();

    /* renamed from: l */
    public static final AbstractC6944d<AbstractC7648b> f28795l = new C6963i();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C6955a<T1, T2, R> implements AbstractC6945e<Object[], R> {

        /* renamed from: a */
        final AbstractC6942b<? super T1, ? super T2, ? extends R> f28796a;

        C6955a(AbstractC6942b<? super T1, ? super T2, ? extends R> abstractC6942b) {
            this.f28796a = abstractC6942b;
        }

        @Override // p392d.p393a.p399q.AbstractC6945e
        /* renamed from: a */
        public R apply(Object[] objArr) {
            if (objArr.length == 2) {
                return this.f28796a.mo2413a(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* renamed from: d.a.r.b.a$b */
    /* loaded from: classes2.dex */
    static final class C6956b implements AbstractC6941a {
        C6956b() {
        }

        @Override // p392d.p393a.p399q.AbstractC6941a
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    /* renamed from: d.a.r.b.a$c */
    /* loaded from: classes2.dex */
    static final class C6957c implements AbstractC6944d<Object> {
        C6957c() {
        }

        @Override // p392d.p393a.p399q.AbstractC6944d
        /* renamed from: a */
        public void mo2364a(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    /* renamed from: d.a.r.b.a$d */
    /* loaded from: classes2.dex */
    static final class C6958d implements AbstractC6946f {
        C6958d() {
        }
    }

    /* renamed from: d.a.r.b.a$e */
    /* loaded from: classes2.dex */
    static final class RunnableC6959e implements Runnable {
        RunnableC6959e() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    /* renamed from: d.a.r.b.a$f */
    /* loaded from: classes2.dex */
    static final class C6960f implements AbstractC6944d<Throwable> {
        C6960f() {
        }

        @Override // p392d.p393a.p399q.AbstractC6944d
        /* renamed from: b */
        public void mo2364a(Throwable th) {
            C7061a.m2274p(th);
        }
    }

    /* renamed from: d.a.r.b.a$g */
    /* loaded from: classes2.dex */
    static final class C6961g implements AbstractC6947g<Object> {
        C6961g() {
        }

        @Override // p392d.p393a.p399q.AbstractC6947g
        /* renamed from: a */
        public boolean mo2259a(Object obj) {
            return false;
        }
    }

    /* renamed from: d.a.r.b.a$h */
    /* loaded from: classes2.dex */
    static final class C6962h implements AbstractC6945e<Object, Object> {
        C6962h() {
        }

        @Override // p392d.p393a.p399q.AbstractC6945e
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    /* renamed from: d.a.r.b.a$i */
    /* loaded from: classes2.dex */
    static final class C6963i implements AbstractC6944d<AbstractC7648b> {
        C6963i() {
        }

        @Override // p392d.p393a.p399q.AbstractC6944d
        /* renamed from: b */
        public void mo2364a(AbstractC7648b abstractC7648b) {
            abstractC7648b.m373a(Long.MAX_VALUE);
        }
    }

    /* renamed from: d.a.r.b.a$j */
    /* loaded from: classes2.dex */
    static final class C6964j implements Comparator<Object> {
        C6964j() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* renamed from: d.a.r.b.a$k */
    /* loaded from: classes2.dex */
    static final class CallableC6965k implements Callable<Object> {
        CallableC6965k() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    /* renamed from: d.a.r.b.a$l */
    /* loaded from: classes2.dex */
    static final class C6966l implements AbstractC6944d<Throwable> {
        C6966l() {
        }

        @Override // p392d.p393a.p399q.AbstractC6944d
        /* renamed from: b */
        public void mo2364a(Throwable th) {
            C7061a.m2274p(new C6938c(th));
        }
    }

    /* renamed from: d.a.r.b.a$m */
    /* loaded from: classes2.dex */
    static final class C6967m implements AbstractC6947g<Object> {
        C6967m() {
        }

        @Override // p392d.p393a.p399q.AbstractC6947g
        /* renamed from: a */
        public boolean mo2259a(Object obj) {
            return true;
        }
    }

    /* renamed from: a */
    public static <T1, T2, R> AbstractC6945e<Object[], R> m2407a(AbstractC6942b<? super T1, ? super T2, ? extends R> abstractC6942b) {
        C6968b.m2399d(abstractC6942b, "f is null");
        return new C6955a(abstractC6942b);
    }
}
