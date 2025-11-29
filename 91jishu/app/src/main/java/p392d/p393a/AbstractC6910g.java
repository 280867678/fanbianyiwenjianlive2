package p392d.p393a;

import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p398p.C6937b;
import p392d.p393a.p399q.AbstractC6941a;
import p392d.p393a.p399q.AbstractC6942b;
import p392d.p393a.p399q.AbstractC6944d;
import p392d.p393a.p399q.AbstractC6945e;
import p392d.p393a.p399q.AbstractC6947g;
import p392d.p393a.p400r.p402b.C6954a;
import p392d.p393a.p400r.p402b.C6968b;
import p392d.p393a.p400r.p405e.p407b.C6978b;
import p392d.p393a.p400r.p405e.p407b.C6981e;
import p392d.p393a.p400r.p405e.p408c.C6984b;
import p392d.p393a.p400r.p405e.p408c.C6987c;
import p392d.p393a.p400r.p405e.p408c.C6989e;
import p392d.p393a.p400r.p405e.p408c.C6991f;
import p392d.p393a.p400r.p405e.p408c.C6992g;
import p392d.p393a.p400r.p405e.p408c.C6993h;
import p392d.p393a.p400r.p405e.p408c.C6995i;
import p392d.p393a.p400r.p405e.p408c.C6997j;
import p392d.p393a.p400r.p405e.p408c.C6999k;
import p392d.p393a.p400r.p405e.p408c.C7010o;
import p392d.p393a.p400r.p405e.p408c.C7011p;
import p392d.p393a.p400r.p405e.p408c.C7012q;
import p392d.p393a.p400r.p405e.p408c.C7014r;
import p392d.p393a.p400r.p405e.p408c.C7017s;
import p392d.p393a.p400r.p405e.p408c.C7019t;
import p392d.p393a.p400r.p405e.p408c.CallableC6988d;
import p392d.p393a.p412s.AbstractC7060a;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.g */
/* loaded from: classes2.dex */
public abstract class AbstractC6910g<T> implements AbstractC6912h<T> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.g$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C6911a {

        /* renamed from: a */
        static final /* synthetic */ int[] f28758a;

        static {
            int[] iArr = new int[EnumC6904a.values().length];
            f28758a = iArr;
            try {
                iArr[EnumC6904a.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28758a[EnumC6904a.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28758a[EnumC6904a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28758a[EnumC6904a.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: E */
    public static <T> AbstractC6910g<T> m2459E(AbstractC6912h<T> abstractC6912h) {
        C6968b.m2399d(abstractC6912h, "source is null");
        return abstractC6912h instanceof AbstractC6910g ? C7061a.m2277m((AbstractC6910g) abstractC6912h) : C7061a.m2277m(new C6991f(abstractC6912h));
    }

    /* renamed from: g */
    public static int m2458g() {
        return AbstractC6907d.m2470b();
    }

    /* renamed from: h */
    public static <T1, T2, R> AbstractC6910g<R> m2457h(AbstractC6912h<? extends T1> abstractC6912h, AbstractC6912h<? extends T2> abstractC6912h2, AbstractC6942b<? super T1, ? super T2, ? extends R> abstractC6942b) {
        C6968b.m2399d(abstractC6912h, "source1 is null");
        C6968b.m2399d(abstractC6912h2, "source2 is null");
        return m2456i(C6954a.m2407a(abstractC6942b), m2458g(), abstractC6912h, abstractC6912h2);
    }

    /* renamed from: i */
    public static <T, R> AbstractC6910g<R> m2456i(AbstractC6945e<? super Object[], ? extends R> abstractC6945e, int i, AbstractC6912h<? extends T>... abstractC6912hArr) {
        return m2455j(abstractC6912hArr, abstractC6945e, i);
    }

    /* renamed from: j */
    public static <T, R> AbstractC6910g<R> m2455j(AbstractC6912h<? extends T>[] abstractC6912hArr, AbstractC6945e<? super Object[], ? extends R> abstractC6945e, int i) {
        C6968b.m2399d(abstractC6912hArr, "sources is null");
        if (abstractC6912hArr.length == 0) {
            return m2451n();
        }
        C6968b.m2399d(abstractC6945e, "combiner is null");
        C6968b.m2398e(i, "bufferSize");
        return C7061a.m2277m(new C6984b(abstractC6912hArr, null, abstractC6945e, i << 1, false));
    }

    /* renamed from: n */
    public static <T> AbstractC6910g<T> m2451n() {
        return C7061a.m2277m(CallableC6988d.f28836a);
    }

    /* renamed from: A */
    public final AbstractC6910g<T> m2463A(AbstractC6915k abstractC6915k) {
        C6968b.m2399d(abstractC6915k, "scheduler is null");
        return C7061a.m2277m(new C7014r(this, abstractC6915k));
    }

    /* renamed from: B */
    public final AbstractC6910g<T> m2462B(long j) {
        if (j >= 0) {
            return C7061a.m2277m(new C7017s(this, j));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j);
    }

    /* renamed from: C */
    public final <U> AbstractC6910g<T> m2461C(AbstractC6912h<U> abstractC6912h) {
        C6968b.m2399d(abstractC6912h, "other is null");
        return C7061a.m2277m(new C7019t(this, abstractC6912h));
    }

    /* renamed from: D */
    public final AbstractC6907d<T> m2460D(EnumC6904a enumC6904a) {
        C6978b c6978b = new C6978b(this);
        int i = C6911a.f28758a[enumC6904a.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? c6978b.m2469c() : C7061a.m2279k(new C6981e(c6978b)) : c6978b : c6978b.m2466f() : c6978b.m2467e();
    }

    @Override // p392d.p393a.AbstractC6912h
    /* renamed from: d */
    public final void mo2376d(AbstractC6914j<? super T> abstractC6914j) {
        C6968b.m2399d(abstractC6914j, "observer is null");
        try {
            AbstractC6914j<? super T> m2271s = C7061a.m2271s(this, abstractC6914j);
            C6968b.m2399d(m2271s, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo217z(m2271s);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C6937b.m2414b(th);
            C7061a.m2274p(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* renamed from: k */
    public final <R> AbstractC6910g<R> m2454k(AbstractC6913i<? super T, ? extends R> abstractC6913i) {
        return m2459E(((AbstractC6913i) C6968b.m2399d(abstractC6913i, "composer is null")).mo2439a(this));
    }

    /* renamed from: l */
    public final AbstractC6910g<T> m2453l(AbstractC6944d<? super AbstractC6928b> abstractC6944d, AbstractC6941a abstractC6941a) {
        C6968b.m2399d(abstractC6944d, "onSubscribe is null");
        C6968b.m2399d(abstractC6941a, "onDispose is null");
        return C7061a.m2277m(new C6987c(this, abstractC6944d, abstractC6941a));
    }

    /* renamed from: m */
    public final AbstractC6910g<T> m2452m(AbstractC6944d<? super AbstractC6928b> abstractC6944d) {
        return m2453l(abstractC6944d, C6954a.f28786c);
    }

    /* renamed from: o */
    public final AbstractC6910g<T> m2450o(AbstractC6947g<? super T> abstractC6947g) {
        C6968b.m2399d(abstractC6947g, "predicate is null");
        return C7061a.m2277m(new C6989e(this, abstractC6947g));
    }

    /* renamed from: p */
    public final AbstractC6905b m2449p() {
        return C7061a.m2280j(new C6992g(this));
    }

    /* renamed from: q */
    public final <R> AbstractC6910g<R> m2448q(AbstractC6945e<? super T, ? extends R> abstractC6945e) {
        C6968b.m2399d(abstractC6945e, "mapper is null");
        return C7061a.m2277m(new C6993h(this, abstractC6945e));
    }

    /* renamed from: r */
    public final AbstractC6910g<T> m2447r(AbstractC6915k abstractC6915k) {
        return m2446s(abstractC6915k, false, m2458g());
    }

    /* renamed from: s */
    public final AbstractC6910g<T> m2446s(AbstractC6915k abstractC6915k, boolean z, int i) {
        C6968b.m2399d(abstractC6915k, "scheduler is null");
        C6968b.m2398e(i, "bufferSize");
        return C7061a.m2277m(new C6995i(this, abstractC6915k, z, i));
    }

    /* renamed from: t */
    public final AbstractC6910g<T> m2445t(AbstractC6945e<? super Throwable, ? extends T> abstractC6945e) {
        C6968b.m2399d(abstractC6945e, "valueSupplier is null");
        return C7061a.m2277m(new C6997j(this, abstractC6945e));
    }

    /* renamed from: u */
    public final AbstractC7060a<T> m2444u() {
        return C6999k.m2381I(this);
    }

    /* renamed from: v */
    public final AbstractC6910g<T> m2443v() {
        return m2444u().m2290H();
    }

    /* renamed from: w */
    public final AbstractC6908e<T> m2442w() {
        return C7061a.m2278l(new C7010o(this));
    }

    /* renamed from: x */
    public final AbstractC6918l<T> m2441x() {
        return C7061a.m2276n(new C7011p(this, null));
    }

    /* renamed from: y */
    public final AbstractC6910g<T> m2440y(long j) {
        return j <= 0 ? C7061a.m2277m(this) : C7061a.m2277m(new C7012q(this, j));
    }

    /* renamed from: z */
    protected abstract void mo217z(AbstractC6914j<? super T> abstractC6914j);
}
