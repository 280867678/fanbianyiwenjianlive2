package p397d.p398a;

import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p403p.C7279b;
import p397d.p398a.p404q.AbstractC7283a;
import p397d.p398a.p404q.AbstractC7284b;
import p397d.p398a.p404q.AbstractC7286d;
import p397d.p398a.p404q.AbstractC7287e;
import p397d.p398a.p404q.AbstractC7289g;
import p397d.p398a.p405r.p407b.C7296a;
import p397d.p398a.p405r.p407b.C7310b;
import p397d.p398a.p405r.p410e.p412b.C7320b;
import p397d.p398a.p405r.p410e.p412b.C7323e;
import p397d.p398a.p405r.p410e.p413c.C7326b;
import p397d.p398a.p405r.p410e.p413c.C7329c;
import p397d.p398a.p405r.p410e.p413c.C7331e;
import p397d.p398a.p405r.p410e.p413c.C7333f;
import p397d.p398a.p405r.p410e.p413c.C7334g;
import p397d.p398a.p405r.p410e.p413c.C7335h;
import p397d.p398a.p405r.p410e.p413c.C7337i;
import p397d.p398a.p405r.p410e.p413c.C7339j;
import p397d.p398a.p405r.p410e.p413c.C7341k;
import p397d.p398a.p405r.p410e.p413c.C7352o;
import p397d.p398a.p405r.p410e.p413c.C7353p;
import p397d.p398a.p405r.p410e.p413c.C7354q;
import p397d.p398a.p405r.p410e.p413c.C7356r;
import p397d.p398a.p405r.p410e.p413c.C7359s;
import p397d.p398a.p405r.p410e.p413c.C7361t;
import p397d.p398a.p405r.p410e.p413c.CallableC7330d;
import p397d.p398a.p417s.AbstractC7402a;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.g */
/* loaded from: classes2.dex */
public abstract class AbstractC7252g<T> implements AbstractC7254h<T> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.g$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C7253a {

        /* renamed from: a */
        static final /* synthetic */ int[] f29516a;

        static {
            int[] iArr = new int[EnumC7246a.values().length];
            f29516a = iArr;
            try {
                iArr[EnumC7246a.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29516a[EnumC7246a.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29516a[EnumC7246a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29516a[EnumC7246a.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: E */
    public static <T> AbstractC7252g<T> m2588E(AbstractC7254h<T> abstractC7254h) {
        C7310b.m2528d(abstractC7254h, "source is null");
        return abstractC7254h instanceof AbstractC7252g ? C7403a.m2406m((AbstractC7252g) abstractC7254h) : C7403a.m2406m(new C7333f(abstractC7254h));
    }

    /* renamed from: g */
    public static int m2587g() {
        return AbstractC7249d.m2599b();
    }

    /* renamed from: h */
    public static <T1, T2, R> AbstractC7252g<R> m2586h(AbstractC7254h<? extends T1> abstractC7254h, AbstractC7254h<? extends T2> abstractC7254h2, AbstractC7284b<? super T1, ? super T2, ? extends R> abstractC7284b) {
        C7310b.m2528d(abstractC7254h, "source1 is null");
        C7310b.m2528d(abstractC7254h2, "source2 is null");
        return m2585i(C7296a.m2536a(abstractC7284b), m2587g(), abstractC7254h, abstractC7254h2);
    }

    /* renamed from: i */
    public static <T, R> AbstractC7252g<R> m2585i(AbstractC7287e<? super Object[], ? extends R> abstractC7287e, int i, AbstractC7254h<? extends T>... abstractC7254hArr) {
        return m2584j(abstractC7254hArr, abstractC7287e, i);
    }

    /* renamed from: j */
    public static <T, R> AbstractC7252g<R> m2584j(AbstractC7254h<? extends T>[] abstractC7254hArr, AbstractC7287e<? super Object[], ? extends R> abstractC7287e, int i) {
        C7310b.m2528d(abstractC7254hArr, "sources is null");
        if (abstractC7254hArr.length == 0) {
            return m2580n();
        }
        C7310b.m2528d(abstractC7287e, "combiner is null");
        C7310b.m2527e(i, "bufferSize");
        return C7403a.m2406m(new C7326b(abstractC7254hArr, null, abstractC7287e, i << 1, false));
    }

    /* renamed from: n */
    public static <T> AbstractC7252g<T> m2580n() {
        return C7403a.m2406m(CallableC7330d.f29594a);
    }

    /* renamed from: A */
    public final AbstractC7252g<T> m2592A(AbstractC7257k abstractC7257k) {
        C7310b.m2528d(abstractC7257k, "scheduler is null");
        return C7403a.m2406m(new C7356r(this, abstractC7257k));
    }

    /* renamed from: B */
    public final AbstractC7252g<T> m2591B(long j) {
        if (j >= 0) {
            return C7403a.m2406m(new C7359s(this, j));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j);
    }

    /* renamed from: C */
    public final <U> AbstractC7252g<T> m2590C(AbstractC7254h<U> abstractC7254h) {
        C7310b.m2528d(abstractC7254h, "other is null");
        return C7403a.m2406m(new C7361t(this, abstractC7254h));
    }

    /* renamed from: D */
    public final AbstractC7249d<T> m2589D(EnumC7246a enumC7246a) {
        C7320b c7320b = new C7320b(this);
        int i = C7253a.f29516a[enumC7246a.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? c7320b.m2598c() : C7403a.m2408k(new C7323e(c7320b)) : c7320b : c7320b.m2595f() : c7320b.m2596e();
    }

    @Override // p397d.p398a.AbstractC7254h
    /* renamed from: d */
    public final void mo2505d(AbstractC7256j<? super T> abstractC7256j) {
        C7310b.m2528d(abstractC7256j, "observer is null");
        try {
            AbstractC7256j<? super T> m2400s = C7403a.m2400s(this, abstractC7256j);
            C7310b.m2528d(m2400s, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo249z(m2400s);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C7279b.m2543b(th);
            C7403a.m2403p(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* renamed from: k */
    public final <R> AbstractC7252g<R> m2583k(AbstractC7255i<? super T, ? extends R> abstractC7255i) {
        return m2588E(((AbstractC7255i) C7310b.m2528d(abstractC7255i, "composer is null")).mo2568a(this));
    }

    /* renamed from: l */
    public final AbstractC7252g<T> m2582l(AbstractC7286d<? super AbstractC7270b> abstractC7286d, AbstractC7283a abstractC7283a) {
        C7310b.m2528d(abstractC7286d, "onSubscribe is null");
        C7310b.m2528d(abstractC7283a, "onDispose is null");
        return C7403a.m2406m(new C7329c(this, abstractC7286d, abstractC7283a));
    }

    /* renamed from: m */
    public final AbstractC7252g<T> m2581m(AbstractC7286d<? super AbstractC7270b> abstractC7286d) {
        return m2582l(abstractC7286d, C7296a.f29544c);
    }

    /* renamed from: o */
    public final AbstractC7252g<T> m2579o(AbstractC7289g<? super T> abstractC7289g) {
        C7310b.m2528d(abstractC7289g, "predicate is null");
        return C7403a.m2406m(new C7331e(this, abstractC7289g));
    }

    /* renamed from: p */
    public final AbstractC7247b m2578p() {
        return C7403a.m2409j(new C7334g(this));
    }

    /* renamed from: q */
    public final <R> AbstractC7252g<R> m2577q(AbstractC7287e<? super T, ? extends R> abstractC7287e) {
        C7310b.m2528d(abstractC7287e, "mapper is null");
        return C7403a.m2406m(new C7335h(this, abstractC7287e));
    }

    /* renamed from: r */
    public final AbstractC7252g<T> m2576r(AbstractC7257k abstractC7257k) {
        return m2575s(abstractC7257k, false, m2587g());
    }

    /* renamed from: s */
    public final AbstractC7252g<T> m2575s(AbstractC7257k abstractC7257k, boolean z, int i) {
        C7310b.m2528d(abstractC7257k, "scheduler is null");
        C7310b.m2527e(i, "bufferSize");
        return C7403a.m2406m(new C7337i(this, abstractC7257k, z, i));
    }

    /* renamed from: t */
    public final AbstractC7252g<T> m2574t(AbstractC7287e<? super Throwable, ? extends T> abstractC7287e) {
        C7310b.m2528d(abstractC7287e, "valueSupplier is null");
        return C7403a.m2406m(new C7339j(this, abstractC7287e));
    }

    /* renamed from: u */
    public final AbstractC7402a<T> m2573u() {
        return C7341k.m2510I(this);
    }

    /* renamed from: v */
    public final AbstractC7252g<T> m2572v() {
        return m2573u().m2419H();
    }

    /* renamed from: w */
    public final AbstractC7250e<T> m2571w() {
        return C7403a.m2407l(new C7352o(this));
    }

    /* renamed from: x */
    public final AbstractC7260l<T> m2570x() {
        return C7403a.m2405n(new C7353p(this, null));
    }

    /* renamed from: y */
    public final AbstractC7252g<T> m2569y(long j) {
        return j <= 0 ? C7403a.m2406m(this) : C7403a.m2406m(new C7354q(this, j));
    }

    /* renamed from: z */
    protected abstract void mo249z(AbstractC7256j<? super T> abstractC7256j);
}
