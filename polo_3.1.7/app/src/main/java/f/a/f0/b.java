package f.a.f0;

import f.a.b0.g.i;
import f.a.b0.g.j;
import f.a.s;
import java.util.concurrent.Callable;

/* compiled from: Schedulers.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final s f14518a = f.a.e0.a.b(new CallableC0178b());

    /* renamed from: b  reason: collision with root package name */
    public static final s f14519b = f.a.e0.a.c(new c());

    /* renamed from: c  reason: collision with root package name */
    public static final s f14520c = j.b();

    /* renamed from: d  reason: collision with root package name */
    public static final s f14521d = f.a.e0.a.d(new f());

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final s f14522a = new f.a.b0.g.a();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: f.a.f0.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class CallableC0178b implements Callable<s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public s call() throws Exception {
            return a.f14522a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class c implements Callable<s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public s call() throws Exception {
            return d.f14523a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public static final s f14523a = new f.a.b0.g.c();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public static final s f14524a = new f.a.b0.g.d();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class f implements Callable<s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public s call() throws Exception {
            return e.f14524a;
        }
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public static final s f14525a = new i();
    }

    /* compiled from: Schedulers.java */
    /* loaded from: classes2.dex */
    public static final class h implements Callable<s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public s call() throws Exception {
            return g.f14525a;
        }
    }

    static {
        f.a.e0.a.e(new h());
    }

    public static s a() {
        return f.a.e0.a.a(f14518a);
    }

    public static s b() {
        return f.a.e0.a.b(f14519b);
    }

    public static s c() {
        return f.a.e0.a.c(f14521d);
    }

    public static s d() {
        return f14520c;
    }
}
