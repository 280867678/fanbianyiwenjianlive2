package p393d.p394a.p401r.p403b;

import java.util.Comparator;
import java.util.concurrent.Callable;
import p393d.p394a.p399p.C6911c;
import p393d.p394a.p400q.AbstractC6914a;
import p393d.p394a.p400q.AbstractC6915b;
import p393d.p394a.p400q.AbstractC6917d;
import p393d.p394a.p400q.AbstractC6918e;
import p393d.p394a.p400q.AbstractC6919f;
import p393d.p394a.p400q.AbstractC6920g;
import p393d.p394a.p414t.C7034a;
import p465j.p471b.AbstractC7621b;

/* renamed from: d.a.r.b.a */
/* loaded from: classes2.dex */
public final class C6927a {

    /* renamed from: a */
    static final AbstractC6918e<Object, Object> f25935a = new C6935h();

    /* renamed from: b */
    public static final Runnable f25936b = new RunnableC6932e();

    /* renamed from: c */
    public static final AbstractC6914a f25937c = new C6929b();

    /* renamed from: d */
    static final AbstractC6917d<Object> f25938d = new C6930c();

    /* renamed from: e */
    public static final AbstractC6917d<Throwable> f25939e = new C6933f();

    /* renamed from: f */
    public static final AbstractC6917d<Throwable> f25940f = new C6939l();

    /* renamed from: g */
    public static final AbstractC6919f f25941g = new C6931d();

    /* renamed from: h */
    static final AbstractC6920g<Object> f25942h = new C6940m();

    /* renamed from: i */
    static final AbstractC6920g<Object> f25943i = new C6934g();

    /* renamed from: j */
    static final Callable<Object> f25944j = new CallableC6938k();

    /* renamed from: k */
    static final Comparator<Object> f25945k = new C6937j();

    /* renamed from: l */
    public static final AbstractC6917d<AbstractC7621b> f25946l = new C6936i();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.r.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C6928a<T1, T2, R> implements AbstractC6918e<Object[], R> {

        /* renamed from: a */
        final AbstractC6915b<? super T1, ? super T2, ? extends R> f25947a;

        C6928a(AbstractC6915b<? super T1, ? super T2, ? extends R> abstractC6915b) {
            this.f25947a = abstractC6915b;
        }

        @Override // p393d.p394a.p400q.AbstractC6918e
        /* renamed from: a */
        public R apply(Object[] objArr) {
            if (objArr.length == 2) {
                return this.f25947a.mo10725a(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* renamed from: d.a.r.b.a$b */
    /* loaded from: classes2.dex */
    static final class C6929b implements AbstractC6914a {
        C6929b() {
        }

        @Override // p393d.p394a.p400q.AbstractC6914a
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    /* renamed from: d.a.r.b.a$c */
    /* loaded from: classes2.dex */
    static final class C6930c implements AbstractC6917d<Object> {
        C6930c() {
        }

        @Override // p393d.p394a.p400q.AbstractC6917d
        /* renamed from: a */
        public void mo6760a(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    /* renamed from: d.a.r.b.a$d */
    /* loaded from: classes2.dex */
    static final class C6931d implements AbstractC6919f {
        C6931d() {
        }
    }

    /* renamed from: d.a.r.b.a$e */
    /* loaded from: classes2.dex */
    static final class RunnableC6932e implements Runnable {
        RunnableC6932e() {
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
    static final class C6933f implements AbstractC6917d<Throwable> {
        C6933f() {
        }

        @Override // p393d.p394a.p400q.AbstractC6917d
        /* renamed from: b */
        public void mo6760a(Throwable th) {
            C7034a.m30179p(th);
        }
    }

    /* renamed from: d.a.r.b.a$g */
    /* loaded from: classes2.dex */
    static final class C6934g implements AbstractC6920g<Object> {
        C6934g() {
        }

        @Override // p393d.p394a.p400q.AbstractC6920g
        /* renamed from: a */
        public boolean mo10719a(Object obj) {
            return false;
        }
    }

    /* renamed from: d.a.r.b.a$h */
    /* loaded from: classes2.dex */
    static final class C6935h implements AbstractC6918e<Object, Object> {
        C6935h() {
        }

        @Override // p393d.p394a.p400q.AbstractC6918e
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    /* renamed from: d.a.r.b.a$i */
    /* loaded from: classes2.dex */
    static final class C6936i implements AbstractC6917d<AbstractC7621b> {
        C6936i() {
        }

        @Override // p393d.p394a.p400q.AbstractC6917d
        /* renamed from: b */
        public void mo6760a(AbstractC7621b abstractC7621b) {
            abstractC7621b.mo26247a(Long.MAX_VALUE);
        }
    }

    /* renamed from: d.a.r.b.a$j */
    /* loaded from: classes2.dex */
    static final class C6937j implements Comparator<Object> {
        C6937j() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* renamed from: d.a.r.b.a$k */
    /* loaded from: classes2.dex */
    static final class CallableC6938k implements Callable<Object> {
        CallableC6938k() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    /* renamed from: d.a.r.b.a$l */
    /* loaded from: classes2.dex */
    static final class C6939l implements AbstractC6917d<Throwable> {
        C6939l() {
        }

        @Override // p393d.p394a.p400q.AbstractC6917d
        /* renamed from: b */
        public void mo6760a(Throwable th) {
            C7034a.m30179p(new C6911c(th));
        }
    }

    /* renamed from: d.a.r.b.a$m */
    /* loaded from: classes2.dex */
    static final class C6940m implements AbstractC6920g<Object> {
        C6940m() {
        }

        @Override // p393d.p394a.p400q.AbstractC6920g
        /* renamed from: a */
        public boolean mo10719a(Object obj) {
            return true;
        }
    }

    /* renamed from: a */
    public static <T1, T2, R> AbstractC6918e<Object[], R> m29968a(AbstractC6915b<? super T1, ? super T2, ? extends R> abstractC6915b) {
        C6941b.m29982d(abstractC6915b, "f is null");
        return new C6928a(abstractC6915b);
    }
}
