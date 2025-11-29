package p063c.p089d.p090a.p093l;

import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.trello.rxlifecycle2.components.support.RxFragment;
import p063c.p089d.p090a.C1440g;
import p063c.p266p.p267a.p268e.EnumC3235a;
import p392d.p393a.AbstractC6910g;
import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6913i;
import p392d.p393a.p394n.p396b.C6921a;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p399q.AbstractC6944d;
import p392d.p393a.p414u.C7062a;

/* renamed from: c.d.a.l.v */
/* loaded from: classes.dex */
public class C1477v {
    /* renamed from: a */
    public static /* synthetic */ void m20626a(RxAppCompatActivity rxAppCompatActivity, AbstractC6928b abstractC6928b) {
        if (!C1473r.m20635a(rxAppCompatActivity)) {
            C1483z.m20581e(rxAppCompatActivity, rxAppCompatActivity.getString(C1440g.f6653a));
            abstractC6928b.dispose();
        }
    }

    /* renamed from: e */
    public static <T> AbstractC6913i<T, T> m20622e(final RxAppCompatActivity rxAppCompatActivity) {
        return new AbstractC6913i() { // from class: c.d.a.l.c
            @Override // p392d.p393a.AbstractC6913i
            /* renamed from: a */
            public final AbstractC6912h mo2439a(AbstractC6910g abstractC6910g) {
                AbstractC6912h m2454k;
                m2454k = abstractC6910g.m2463A(C7062a.m2269a()).m2447r(C7062a.m2269a()).m2454k(rxAppCompatActivity.m4581x0());
                return m2454k;
            }
        };
    }

    /* renamed from: f */
    public static <T> AbstractC6913i<T, T> m20621f(final RxAppCompatActivity rxAppCompatActivity) {
        return new AbstractC6913i() { // from class: c.d.a.l.b
            @Override // p392d.p393a.AbstractC6913i
            /* renamed from: a */
            public final AbstractC6912h mo2439a(AbstractC6910g abstractC6910g) {
                AbstractC6912h m2454k;
                m2454k = abstractC6910g.m2463A(C7062a.m2269a()).m2447r(C6921a.m2430a()).m2452m(new AbstractC6944d() { // from class: c.d.a.l.a
                    @Override // p392d.p393a.p399q.AbstractC6944d
                    /* renamed from: a */
                    public final void mo2364a(Object obj) {
                        C1477v.m20626a(r1, (AbstractC6928b) obj);
                    }
                }).m2454k(rxAppCompatActivity.m4580y0(EnumC3235a.DESTROY));
                return m2454k;
            }
        };
    }

    /* renamed from: g */
    public static <T> AbstractC6913i<T, T> m20620g(final RxFragment rxFragment) {
        return new AbstractC6913i() { // from class: c.d.a.l.d
            @Override // p392d.p393a.AbstractC6913i
            /* renamed from: a */
            public final AbstractC6912h mo2439a(AbstractC6910g abstractC6910g) {
                AbstractC6912h m2454k;
                m2454k = abstractC6910g.m2463A(C7062a.m2269a()).m2447r(C6921a.m2430a()).m2454k(rxFragment.m4579I());
                return m2454k;
            }
        };
    }
}
