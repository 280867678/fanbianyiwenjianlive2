package p063c.p089d.p090a.p093l;

import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.trello.rxlifecycle2.components.support.RxFragment;
import p063c.p089d.p090a.C1422g;
import p063c.p266p.p267a.p268e.EnumC3217a;
import p393d.p394a.AbstractC6883g;
import p393d.p394a.AbstractC6885h;
import p393d.p394a.AbstractC6886i;
import p393d.p394a.p395n.p397b.C6894a;
import p393d.p394a.p398o.AbstractC6901b;
import p393d.p394a.p400q.AbstractC6917d;
import p393d.p394a.p415u.C7035a;

/* renamed from: c.d.a.l.v */
/* loaded from: classes.dex */
public class C1459v {
    /* renamed from: a */
    public static /* synthetic */ void m7419a(RxAppCompatActivity rxAppCompatActivity, AbstractC6901b abstractC6901b) {
        if (!C1455r.m7410a(rxAppCompatActivity)) {
            C1465z.m7463e(rxAppCompatActivity, rxAppCompatActivity.getString(C1422g.f6647a));
            abstractC6901b.dispose();
        }
    }

    /* renamed from: e */
    public static <T> AbstractC6886i<T, T> m7423e(final RxAppCompatActivity rxAppCompatActivity) {
        return new AbstractC6886i() { // from class: c.d.a.l.c
            @Override // p393d.p394a.AbstractC6886i
            /* renamed from: a */
            public final AbstractC6885h mo6762a(AbstractC6883g abstractC6883g) {
                AbstractC6885h mo24599k;
                mo24599k = abstractC6883g.mo24594A(C7035a.m30184a()).mo24605r(C7035a.m30184a()).mo24599k(rxAppCompatActivity.mo23359x0());
                return mo24599k;
            }
        };
    }

    /* renamed from: f */
    public static <T> AbstractC6886i<T, T> m7424f(final RxAppCompatActivity rxAppCompatActivity) {
        return new AbstractC6886i() { // from class: c.d.a.l.b
            @Override // p393d.p394a.AbstractC6886i
            /* renamed from: a */
            public final AbstractC6885h mo6762a(AbstractC6883g abstractC6883g) {
                AbstractC6885h mo24599k;
                mo24599k = abstractC6883g.mo24594A(C7035a.m30184a()).mo24605r(C6894a.m29930a()).mo24601m(new AbstractC6917d() { // from class: c.d.a.l.a
                    @Override // p393d.p394a.p400q.AbstractC6917d
                    /* renamed from: a */
                    public final void mo6760a(Object obj) {
                        C1459v.m7419a(r1, (AbstractC6901b) obj);
                    }
                }).mo24599k(rxAppCompatActivity.mo23360y0(EnumC3217a.DESTROY));
                return mo24599k;
            }
        };
    }

    /* renamed from: g */
    public static <T> AbstractC6886i<T, T> m7425g(final RxFragment rxFragment) {
        return new AbstractC6886i() { // from class: c.d.a.l.d
            @Override // p393d.p394a.AbstractC6886i
            /* renamed from: a */
            public final AbstractC6885h mo6762a(AbstractC6883g abstractC6883g) {
                AbstractC6885h mo24599k;
                mo24599k = abstractC6883g.mo24594A(C7035a.m30184a()).mo24605r(C6894a.m29930a()).mo24599k(rxFragment.mo23361I());
                return mo24599k;
            }
        };
    }
}
