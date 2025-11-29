package p397d.p398a.p405r.p407b;

import java.util.Comparator;
import java.util.concurrent.Callable;
import p397d.p398a.p403p.C7280c;
import p397d.p398a.p404q.AbstractC7283a;
import p397d.p398a.p404q.AbstractC7284b;
import p397d.p398a.p404q.AbstractC7286d;
import p397d.p398a.p404q.AbstractC7287e;
import p397d.p398a.p404q.AbstractC7288f;
import p397d.p398a.p404q.AbstractC7289g;
import p397d.p398a.p418t.C7403a;
import p468j.p474b.AbstractC8014b;

/* renamed from: d.a.r.b.a */
/* loaded from: classes2.dex */
public final class C7296a {

    /* renamed from: a */
    static final AbstractC7287e<Object, Object> f29542a = new C7304h();

    /* renamed from: b */
    public static final Runnable f29543b = new RunnableC7301e();

    /* renamed from: c */
    public static final AbstractC7283a f29544c = new C7298b();

    /* renamed from: d */
    static final AbstractC7286d<Object> f29545d = new C7299c();

    /* renamed from: e */
    public static final AbstractC7286d<Throwable> f29546e = new C7302f();

    /* renamed from: f */
    public static final AbstractC7286d<Throwable> f29547f = new C7308l();

    /* renamed from: g */
    public static final AbstractC7288f f29548g = new C7300d();

    /* renamed from: h */
    static final AbstractC7289g<Object> f29549h = new C7309m();

    /* renamed from: i */
    static final AbstractC7289g<Object> f29550i = new C7303g();

    /* renamed from: j */
    static final Callable<Object> f29551j = new CallableC7307k();

    /* renamed from: k */
    static final Comparator<Object> f29552k = new C7306j();

    /* renamed from: l */
    public static final AbstractC7286d<AbstractC8014b> f29553l = new C7305i();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C7297a<T1, T2, R> implements AbstractC7287e<Object[], R> {

        /* renamed from: a */
        final AbstractC7284b<? super T1, ? super T2, ? extends R> f29554a;

        C7297a(AbstractC7284b<? super T1, ? super T2, ? extends R> abstractC7284b) {
            this.f29554a = abstractC7284b;
        }

        @Override // p397d.p398a.p404q.AbstractC7287e
        /* renamed from: a */
        public R apply(Object[] objArr) {
            if (objArr.length == 2) {
                return this.f29554a.mo2542a(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* renamed from: d.a.r.b.a$b */
    /* loaded from: classes2.dex */
    static final class C7298b implements AbstractC7283a {
        C7298b() {
        }

        @Override // p397d.p398a.p404q.AbstractC7283a
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    /* renamed from: d.a.r.b.a$c */
    /* loaded from: classes2.dex */
    static final class C7299c implements AbstractC7286d<Object> {
        C7299c() {
        }

        @Override // p397d.p398a.p404q.AbstractC7286d
        /* renamed from: a */
        public void mo2493a(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    /* renamed from: d.a.r.b.a$d */
    /* loaded from: classes2.dex */
    static final class C7300d implements AbstractC7288f {
        C7300d() {
        }
    }

    /* renamed from: d.a.r.b.a$e */
    /* loaded from: classes2.dex */
    static final class RunnableC7301e implements Runnable {
        RunnableC7301e() {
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
    static final class C7302f implements AbstractC7286d<Throwable> {
        C7302f() {
        }

        @Override // p397d.p398a.p404q.AbstractC7286d
        /* renamed from: b */
        public void mo2493a(Throwable th) {
            C7403a.m2403p(th);
        }
    }

    /* renamed from: d.a.r.b.a$g */
    /* loaded from: classes2.dex */
    static final class C7303g implements AbstractC7289g<Object> {
        C7303g() {
        }

        @Override // p397d.p398a.p404q.AbstractC7289g
        /* renamed from: a */
        public boolean mo2388a(Object obj) {
            return false;
        }
    }

    /* renamed from: d.a.r.b.a$h */
    /* loaded from: classes2.dex */
    static final class C7304h implements AbstractC7287e<Object, Object> {
        C7304h() {
        }

        @Override // p397d.p398a.p404q.AbstractC7287e
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    /* renamed from: d.a.r.b.a$i */
    /* loaded from: classes2.dex */
    static final class C7305i implements AbstractC7286d<AbstractC8014b> {
        C7305i() {
        }

        @Override // p397d.p398a.p404q.AbstractC7286d
        /* renamed from: b */
        public void mo2493a(AbstractC8014b abstractC8014b) {
            abstractC8014b.m405a(Long.MAX_VALUE);
        }
    }

    /* renamed from: d.a.r.b.a$j */
    /* loaded from: classes2.dex */
    static final class C7306j implements Comparator<Object> {
        C7306j() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* renamed from: d.a.r.b.a$k */
    /* loaded from: classes2.dex */
    static final class CallableC7307k implements Callable<Object> {
        CallableC7307k() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    /* renamed from: d.a.r.b.a$l */
    /* loaded from: classes2.dex */
    static final class C7308l implements AbstractC7286d<Throwable> {
        C7308l() {
        }

        @Override // p397d.p398a.p404q.AbstractC7286d
        /* renamed from: b */
        public void mo2493a(Throwable th) {
            C7403a.m2403p(new C7280c(th));
        }
    }

    /* renamed from: d.a.r.b.a$m */
    /* loaded from: classes2.dex */
    static final class C7309m implements AbstractC7289g<Object> {
        C7309m() {
        }

        @Override // p397d.p398a.p404q.AbstractC7289g
        /* renamed from: a */
        public boolean mo2388a(Object obj) {
            return true;
        }
    }

    /* renamed from: a */
    public static <T1, T2, R> AbstractC7287e<Object[], R> m2536a(AbstractC7284b<? super T1, ? super T2, ? extends R> abstractC7284b) {
        C7310b.m2528d(abstractC7284b, "f is null");
        return new C7297a(abstractC7284b);
    }
}
