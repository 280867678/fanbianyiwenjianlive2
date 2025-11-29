package p393d.p394a;

import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p399p.C6910b;
import p393d.p394a.p400q.AbstractC6914a;
import p393d.p394a.p400q.AbstractC6915b;
import p393d.p394a.p400q.AbstractC6917d;
import p393d.p394a.p400q.AbstractC6918e;
import p393d.p394a.p400q.AbstractC6920g;
import p393d.p394a.p401r.p403b.C6927a;
import p393d.p394a.p401r.p403b.C6941b;
import p393d.p394a.p401r.p406e.p408b.C6951b;
import p393d.p394a.p401r.p406e.p408b.C6954e;
import p393d.p394a.p401r.p406e.p409c.C6957b;
import p393d.p394a.p401r.p406e.p409c.C6960c;
import p393d.p394a.p401r.p406e.p409c.C6962e;
import p393d.p394a.p401r.p406e.p409c.C6964f;
import p393d.p394a.p401r.p406e.p409c.C6965g;
import p393d.p394a.p401r.p406e.p409c.C6966h;
import p393d.p394a.p401r.p406e.p409c.C6968i;
import p393d.p394a.p401r.p406e.p409c.C6970j;
import p393d.p394a.p401r.p406e.p409c.C6972k;
import p393d.p394a.p401r.p406e.p409c.C6983o;
import p393d.p394a.p401r.p406e.p409c.C6984p;
import p393d.p394a.p401r.p406e.p409c.C6985q;
import p393d.p394a.p401r.p406e.p409c.C6987r;
import p393d.p394a.p401r.p406e.p409c.C6990s;
import p393d.p394a.p401r.p406e.p409c.C6992t;
import p393d.p394a.p401r.p406e.p409c.CallableC6961d;
import p393d.p394a.p413s.AbstractC7033a;
import p393d.p394a.p414t.C7034a;

/* renamed from: d.a.g */
/* loaded from: classes2.dex */
public abstract class AbstractC6883g<T> implements AbstractC6885h<T> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d.a.g$a */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C6884a {

        /* renamed from: a */
        static final /* synthetic */ int[] f25909a;

        static {
            int[] iArr = new int[EnumC6877a.values().length];
            f25909a = iArr;
            try {
                iArr[EnumC6877a.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25909a[EnumC6877a.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25909a[EnumC6877a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25909a[EnumC6877a.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: E */
    public static <T> AbstractC6883g<T> m29886E(AbstractC6885h<T> abstractC6885h) {
        C6941b.m29982d(abstractC6885h, "source is null");
        return abstractC6885h instanceof AbstractC6883g ? C7034a.m30176m((AbstractC6883g) abstractC6885h) : C7034a.m30176m(new C6964f(abstractC6885h));
    }

    /* renamed from: g */
    public static int m29887g() {
        return AbstractC6880d.m29879b();
    }

    /* renamed from: h */
    public static <T1, T2, R> AbstractC6883g<R> m29888h(AbstractC6885h<? extends T1> abstractC6885h, AbstractC6885h<? extends T2> abstractC6885h2, AbstractC6915b<? super T1, ? super T2, ? extends R> abstractC6915b) {
        C6941b.m29982d(abstractC6885h, "source1 is null");
        C6941b.m29982d(abstractC6885h2, "source2 is null");
        return m29889i(C6927a.m29968a(abstractC6915b), m29887g(), abstractC6885h, abstractC6885h2);
    }

    /* renamed from: i */
    public static <T, R> AbstractC6883g<R> m29889i(AbstractC6918e<? super Object[], ? extends R> abstractC6918e, int i, AbstractC6885h<? extends T>... abstractC6885hArr) {
        return m29890j(abstractC6885hArr, abstractC6918e, i);
    }

    /* renamed from: j */
    public static <T, R> AbstractC6883g<R> m29890j(AbstractC6885h<? extends T>[] abstractC6885hArr, AbstractC6918e<? super Object[], ? extends R> abstractC6918e, int i) {
        C6941b.m29982d(abstractC6885hArr, "sources is null");
        if (abstractC6885hArr.length == 0) {
            return m29891n();
        }
        C6941b.m29982d(abstractC6918e, "combiner is null");
        C6941b.m29983e(i, "bufferSize");
        return C7034a.m30176m(new C6957b(abstractC6885hArr, null, abstractC6918e, i << 1, false));
    }

    /* renamed from: n */
    public static <T> AbstractC6883g<T> m29891n() {
        return C7034a.m30176m(CallableC6961d.f25987a);
    }

    /* renamed from: A */
    public final AbstractC6883g<T> mo24594A(AbstractC6888k abstractC6888k) {
        C6941b.m29982d(abstractC6888k, "scheduler is null");
        return C7034a.m30176m(new C6987r(this, abstractC6888k));
    }

    /* renamed from: B */
    public final AbstractC6883g<T> mo24595B(long j) {
        if (j >= 0) {
            return C7034a.m30176m(new C6990s(this, j));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j);
    }

    /* renamed from: C */
    public final <U> AbstractC6883g<T> mo24596C(AbstractC6885h<U> abstractC6885h) {
        C6941b.m29982d(abstractC6885h, "other is null");
        return C7034a.m30176m(new C6992t(this, abstractC6885h));
    }

    /* renamed from: D */
    public final AbstractC6880d<T> mo24597D(EnumC6877a enumC6877a) {
        C6951b c6951b = new C6951b(this);
        int i = C6884a.f25909a[enumC6877a.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? c6951b.mo24587c() : C7034a.m30174k(new C6954e(c6951b)) : c6951b : c6951b.mo24590f() : c6951b.mo24589e();
    }

    @Override // p393d.p394a.AbstractC6885h
    /* renamed from: d */
    public final void mo24598d(AbstractC6887j<? super T> abstractC6887j) {
        C6941b.m29982d(abstractC6887j, "observer is null");
        try {
            AbstractC6887j<? super T> m30182s = C7034a.m30182s(this, abstractC6887j);
            C6941b.m29982d(m30182s, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo24613z(m30182s);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C6910b.m29955b(th);
            C7034a.m30179p(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* renamed from: k */
    public final <R> AbstractC6883g<R> mo24599k(AbstractC6886i<? super T, ? extends R> abstractC6886i) {
        return m29886E(((AbstractC6886i) C6941b.m29982d(abstractC6886i, "composer is null")).mo6762a(this));
    }

    /* renamed from: l */
    public final AbstractC6883g<T> mo24600l(AbstractC6917d<? super AbstractC6901b> abstractC6917d, AbstractC6914a abstractC6914a) {
        C6941b.m29982d(abstractC6917d, "onSubscribe is null");
        C6941b.m29982d(abstractC6914a, "onDispose is null");
        return C7034a.m30176m(new C6960c(this, abstractC6917d, abstractC6914a));
    }

    /* renamed from: m */
    public final AbstractC6883g<T> mo24601m(AbstractC6917d<? super AbstractC6901b> abstractC6917d) {
        return mo24600l(abstractC6917d, C6927a.f25937c);
    }

    /* renamed from: o */
    public final AbstractC6883g<T> mo24602o(AbstractC6920g<? super T> abstractC6920g) {
        C6941b.m29982d(abstractC6920g, "predicate is null");
        return C7034a.m30176m(new C6962e(this, abstractC6920g));
    }

    /* renamed from: p */
    public final AbstractC6878b mo24603p() {
        return C7034a.m30173j(new C6965g(this));
    }

    /* renamed from: q */
    public final <R> AbstractC6883g<R> mo24604q(AbstractC6918e<? super T, ? extends R> abstractC6918e) {
        C6941b.m29982d(abstractC6918e, "mapper is null");
        return C7034a.m30176m(new C6966h(this, abstractC6918e));
    }

    /* renamed from: r */
    public final AbstractC6883g<T> mo24605r(AbstractC6888k abstractC6888k) {
        return mo24606s(abstractC6888k, false, m29887g());
    }

    /* renamed from: s */
    public final AbstractC6883g<T> mo24606s(AbstractC6888k abstractC6888k, boolean z, int i) {
        C6941b.m29982d(abstractC6888k, "scheduler is null");
        C6941b.m29983e(i, "bufferSize");
        return C7034a.m30176m(new C6968i(this, abstractC6888k, z, i));
    }

    /* renamed from: t */
    public final AbstractC6883g<T> mo24607t(AbstractC6918e<? super Throwable, ? extends T> abstractC6918e) {
        C6941b.m29982d(abstractC6918e, "valueSupplier is null");
        return C7034a.m30176m(new C6970j(this, abstractC6918e));
    }

    /* renamed from: u */
    public final AbstractC7033a<T> mo24608u() {
        return C6972k.m30025I(this);
    }

    /* renamed from: v */
    public final AbstractC6883g<T> mo24609v() {
        return mo24608u().mo24753H();
    }

    /* renamed from: w */
    public final AbstractC6881e<T> mo24610w() {
        return C7034a.m30175l(new C6983o(this));
    }

    /* renamed from: x */
    public final AbstractC6891l<T> mo24611x() {
        return C7034a.m30177n(new C6984p(this, null));
    }

    /* renamed from: y */
    public final AbstractC6883g<T> mo24612y(long j) {
        return j <= 0 ? C7034a.m30176m(this) : C7034a.m30176m(new C6985q(this, j));
    }

    /* renamed from: z */
    protected abstract void mo24613z(AbstractC6887j<? super T> abstractC6887j);
}
