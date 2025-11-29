package p063c.p089d.p090a.p093l;

import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.trello.rxlifecycle2.components.support.RxFragment;
import p063c.p089d.p090a.C1449g;
import p063c.p270q.p271a.p272e.EnumC3264a;
import p397d.p398a.AbstractC7252g;
import p397d.p398a.AbstractC7254h;
import p397d.p398a.AbstractC7255i;
import p397d.p398a.p399n.p401b.C7263a;
import p397d.p398a.p402o.AbstractC7270b;
import p397d.p398a.p404q.AbstractC7286d;
import p397d.p398a.p419u.C7404a;

/* renamed from: c.d.a.l.w */
/* loaded from: classes.dex */
public class C1493w {
    /* renamed from: a */
    public static /* synthetic */ void m21639a(RxAppCompatActivity rxAppCompatActivity, AbstractC7270b abstractC7270b) {
        if (!C1489s.m21649a(rxAppCompatActivity)) {
            C1467b0.m21713e(rxAppCompatActivity, rxAppCompatActivity.getString(C1449g.f6645a));
            abstractC7270b.dispose();
        }
    }

    /* renamed from: e */
    public static <T> AbstractC7255i<T, T> m21635e(final RxAppCompatActivity rxAppCompatActivity) {
        return new AbstractC7255i() { // from class: c.d.a.l.c
            @Override // p397d.p398a.AbstractC7255i
            /* renamed from: a */
            public final AbstractC7254h mo2568a(AbstractC7252g abstractC7252g) {
                AbstractC7254h m2583k;
                m2583k = abstractC7252g.m2592A(C7404a.m2398a()).m2576r(C7404a.m2398a()).m2583k(rxAppCompatActivity.m4710H0());
                return m2583k;
            }
        };
    }

    /* renamed from: f */
    public static <T> AbstractC7255i<T, T> m21634f(final RxAppCompatActivity rxAppCompatActivity) {
        return new AbstractC7255i() { // from class: c.d.a.l.b
            @Override // p397d.p398a.AbstractC7255i
            /* renamed from: a */
            public final AbstractC7254h mo2568a(AbstractC7252g abstractC7252g) {
                AbstractC7254h m2583k;
                m2583k = abstractC7252g.m2592A(C7404a.m2398a()).m2576r(C7263a.m2559a()).m2581m(new AbstractC7286d() { // from class: c.d.a.l.a
                    @Override // p397d.p398a.p404q.AbstractC7286d
                    /* renamed from: a */
                    public final void mo2493a(Object obj) {
                        C1493w.m21639a(r1, (AbstractC7270b) obj);
                    }
                }).m2583k(rxAppCompatActivity.m4709I0(EnumC3264a.DESTROY));
                return m2583k;
            }
        };
    }

    /* renamed from: g */
    public static <T> AbstractC7255i<T, T> m21633g(final RxFragment rxFragment) {
        return new AbstractC7255i() { // from class: c.d.a.l.d
            @Override // p397d.p398a.AbstractC7255i
            /* renamed from: a */
            public final AbstractC7254h mo2568a(AbstractC7252g abstractC7252g) {
                AbstractC7254h m2583k;
                m2583k = abstractC7252g.m2592A(C7404a.m2398a()).m2576r(C7263a.m2559a()).m2583k(rxFragment.m4708L());
                return m2583k;
            }
        };
    }
}
