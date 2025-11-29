package tencent.p362ks;

import java.util.concurrent.Callable;
import tencent.p207fs.ComputationScheduler;
import tencent.p207fs.IoScheduler;
import tencent.p207fs.NewThreadScheduler;
import tencent.p207fs.SingleScheduler;
import tencent.p207fs.TrampolineScheduler;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5237j;

/* renamed from: tencent.ks.a */
/* loaded from: classes.dex */
public final class Schedulers {

    /* renamed from: a */
    public static final AbstractC5237j f12964a = RxJavaPlugins.m7690a(new CallableC2993b());

    /* renamed from: b */
    public static final AbstractC5237j f12965b = RxJavaPlugins.m7690a(new CallableC2994c());

    /* compiled from: Schedulers.java */
    /* renamed from: tencent.ks.a$a */
    /* loaded from: classes.dex */
    public static final class C2992a {

        /* renamed from: a */
        public static final AbstractC5237j f12966a = new ComputationScheduler();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: tencent.ks.a$b */
    /* loaded from: classes.dex */
    public static final class CallableC2993b implements Callable<AbstractC5237j> {
        @Override // java.util.concurrent.Callable
        public AbstractC5237j call() {
            return C2992a.f12966a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: tencent.ks.a$c */
    /* loaded from: classes.dex */
    public static final class CallableC2994c implements Callable<AbstractC5237j> {
        @Override // java.util.concurrent.Callable
        public AbstractC5237j call() {
            return C2995d.f12967a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: tencent.ks.a$d */
    /* loaded from: classes.dex */
    public static final class C2995d {

        /* renamed from: a */
        public static final AbstractC5237j f12967a = new IoScheduler();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: tencent.ks.a$e */
    /* loaded from: classes.dex */
    public static final class C2996e {

        /* renamed from: a */
        public static final AbstractC5237j f12968a = new NewThreadScheduler();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: tencent.ks.a$f */
    /* loaded from: classes.dex */
    public static final class CallableC2997f implements Callable<AbstractC5237j> {
        @Override // java.util.concurrent.Callable
        public AbstractC5237j call() {
            return C2996e.f12968a;
        }
    }

    /* compiled from: Schedulers.java */
    /* renamed from: tencent.ks.a$g */
    /* loaded from: classes.dex */
    public static final class C2998g {

        /* renamed from: a */
        public static final AbstractC5237j f12969a = new SingleScheduler();
    }

    /* compiled from: Schedulers.java */
    /* renamed from: tencent.ks.a$h */
    /* loaded from: classes.dex */
    public static final class CallableC2999h implements Callable<AbstractC5237j> {
        @Override // java.util.concurrent.Callable
        public AbstractC5237j call() {
            return C2998g.f12969a;
        }
    }

    static {
        RxJavaPlugins.m7690a(new CallableC2999h());
        TrampolineScheduler kVar = TrampolineScheduler.f9453a;
        TrampolineScheduler kVar2 = TrampolineScheduler.f9453a;
        RxJavaPlugins.m7690a(new CallableC2997f());
    }
}
