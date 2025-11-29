package io1.reactivex.schedulers;

import java.util.concurrent.Callable;
import io1.reactivex.AbstractC6211s;
import io1.reactivex.p484b0.p495g.ComputationScheduler;
import io1.reactivex.p484b0.p495g.IoScheduler;
import io1.reactivex.p484b0.p495g.NewThreadScheduler;
import io1.reactivex.p484b0.p495g.SingleScheduler;
import io1.reactivex.p484b0.p495g.TrampolineScheduler;
import io1.reactivex.plugins.RxJavaPlugins;

/* renamed from: f.a.f0.b */
/* loaded from: classes2.dex */
public final class Schedulers {

    /* renamed from: a */
    public static final AbstractC6211s f20797a = RxJavaPlugins.m585b(new CallableC6202b());

    /* renamed from: b */
    public static final AbstractC6211s f20798b = RxJavaPlugins.m582c(new CallableC6203c());

    /* renamed from: c */
    public static final AbstractC6211s f20799c = TrampolineScheduler.m644b();

    /* renamed from: d */
    public static final AbstractC6211s f20800d = RxJavaPlugins.m581d(new CallableC6206f());

    /* compiled from: Schedulers.java */
    /* renamed from: f.a.f0.b$a */
    /* loaded from: classes2.dex */
    public static final class C6201a {

        /* renamed from: a */
        public static final AbstractC6211s f20801a = new ComputationScheduler();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: f.a.f0.b$b */
    /* loaded from: classes2.dex */
    public static final class CallableC6202b implements Callable<AbstractC6211s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public AbstractC6211s call() throws Exception {
            return C6201a.f20801a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: f.a.f0.b$c */
    /* loaded from: classes2.dex */
    public static final class CallableC6203c implements Callable<AbstractC6211s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public AbstractC6211s call() throws Exception {
            return C6204d.f20802a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: f.a.f0.b$d */
    /* loaded from: classes2.dex */
    public static final class C6204d {

        /* renamed from: a */
        public static final AbstractC6211s f20802a = new IoScheduler();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: f.a.f0.b$e */
    /* loaded from: classes2.dex */
    public static final class C6205e {

        /* renamed from: a */
        public static final AbstractC6211s f20803a = new NewThreadScheduler();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: f.a.f0.b$f */
    /* loaded from: classes2.dex */
    public static final class CallableC6206f implements Callable<AbstractC6211s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public AbstractC6211s call() throws Exception {
            return C6205e.f20803a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: f.a.f0.b$g */
    /* loaded from: classes2.dex */
    public static final class C6207g {

        /* renamed from: a */
        public static final AbstractC6211s f20804a = new SingleScheduler();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: f.a.f0.b$h */
    /* loaded from: classes2.dex */
    public static final class CallableC6208h implements Callable<AbstractC6211s> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public AbstractC6211s call() throws Exception {
            return C6207g.f20804a;
        }
    }

    static {
        RxJavaPlugins.m580e(new CallableC6208h());
    }

    /* renamed from: a */
    public static AbstractC6211s m550a() {
        return RxJavaPlugins.m593a(f20797a);
    }

    /* renamed from: b */
    public static AbstractC6211s m549b() {
        return RxJavaPlugins.m587b(f20798b);
    }

    /* renamed from: c */
    public static AbstractC6211s m548c() {
        return RxJavaPlugins.m584c(f20800d);
    }

    /* renamed from: d */
    public static AbstractC6211s m547d() {
        return f20799c;
    }
}
