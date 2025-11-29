package io.reactivex.p471f;

import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.internal.schedulers.C18479a;
import io.reactivex.internal.schedulers.C18487e;
import io.reactivex.internal.schedulers.C18491f;
import io.reactivex.internal.schedulers.C18496j;
import io.reactivex.internal.schedulers.C18499k;
import io.reactivex.internal.schedulers.C18501l;
import io.reactivex.internal.schedulers.ExecutorScheduler;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: io.reactivex.f.b */
/* loaded from: classes3.dex */
public final class C17800b {
    @AbstractC17758e

    /* renamed from: a */
    static final AbstractC17743ah f56432a = C17793a.m17068d(new CallableC17808h());
    @AbstractC17758e

    /* renamed from: b */
    static final AbstractC17743ah f56433b = C17793a.m17089a(new CallableC17802b());
    @AbstractC17758e

    /* renamed from: c */
    static final AbstractC17743ah f56434c = C17793a.m17081b(new CallableC17803c());
    @AbstractC17758e

    /* renamed from: d */
    static final AbstractC17743ah f56435d = C18501l.m16607e();
    @AbstractC17758e

    /* renamed from: e */
    static final AbstractC17743ah f56436e = C17793a.m17074c(new CallableC17806f());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.f.b$g */
    /* loaded from: classes3.dex */
    public static final class C17807g {

        /* renamed from: a */
        static final AbstractC17743ah f56440a = new C18499k();

        C17807g() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.f.b$a */
    /* loaded from: classes3.dex */
    public static final class C17801a {

        /* renamed from: a */
        static final AbstractC17743ah f56437a = new C18479a();

        C17801a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.f.b$d */
    /* loaded from: classes3.dex */
    public static final class C17804d {

        /* renamed from: a */
        static final AbstractC17743ah f56438a = new C18487e();

        C17804d() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.f.b$e */
    /* loaded from: classes3.dex */
    public static final class C17805e {

        /* renamed from: a */
        static final AbstractC17743ah f56439a = new C18491f();

        C17805e() {
        }
    }

    private C17800b() {
        throw new IllegalStateException("No instances!");
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17743ah m17022a() {
        return C17793a.m17110a(f56433b);
    }

    @AbstractC17758e
    /* renamed from: b */
    public static AbstractC17743ah m17020b() {
        return C17793a.m17085b(f56434c);
    }

    @AbstractC17758e
    /* renamed from: c */
    public static AbstractC17743ah m17019c() {
        return f56435d;
    }

    @AbstractC17758e
    /* renamed from: d */
    public static AbstractC17743ah m17018d() {
        return C17793a.m17078c(f56436e);
    }

    @AbstractC17758e
    /* renamed from: e */
    public static AbstractC17743ah m17017e() {
        return C17793a.m17071d(f56432a);
    }

    @AbstractC17758e
    /* renamed from: a */
    public static AbstractC17743ah m17021a(@AbstractC17758e Executor executor) {
        return new ExecutorScheduler(executor);
    }

    /* renamed from: f */
    public static void m17016f() {
        m17022a().mo16611d();
        m17020b().mo16611d();
        m17018d().mo16611d();
        m17017e().mo16611d();
        m17019c().mo16611d();
        C18496j.m16616b();
    }

    /* renamed from: g */
    public static void m17015g() {
        m17022a().mo16612c();
        m17020b().mo16612c();
        m17018d().mo16612c();
        m17017e().mo16612c();
        m17019c().mo16612c();
        C18496j.m16620a();
    }

    /* renamed from: io.reactivex.f.b$c */
    /* loaded from: classes3.dex */
    static final class CallableC17803c implements Callable<AbstractC17743ah> {
        CallableC17803c() {
        }

        /* renamed from: a */
        public AbstractC17743ah call() throws Exception {
            return C17804d.f56438a;
        }
    }

    /* renamed from: io.reactivex.f.b$f */
    /* loaded from: classes3.dex */
    static final class CallableC17806f implements Callable<AbstractC17743ah> {
        CallableC17806f() {
        }

        /* renamed from: a */
        public AbstractC17743ah call() throws Exception {
            return C17805e.f56439a;
        }
    }

    /* renamed from: io.reactivex.f.b$h */
    /* loaded from: classes3.dex */
    static final class CallableC17808h implements Callable<AbstractC17743ah> {
        CallableC17808h() {
        }

        /* renamed from: a */
        public AbstractC17743ah call() throws Exception {
            return C17807g.f56440a;
        }
    }

    /* renamed from: io.reactivex.f.b$b */
    /* loaded from: classes3.dex */
    static final class CallableC17802b implements Callable<AbstractC17743ah> {
        CallableC17802b() {
        }

        /* renamed from: a */
        public AbstractC17743ah call() throws Exception {
            return C17801a.f56437a;
        }
    }
}
