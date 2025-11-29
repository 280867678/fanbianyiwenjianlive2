package p063c.p118i.p119a.p120a.p126g2;

import android.os.Looper;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1823v;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;

/* renamed from: c.i.a.a.g2.y */
/* loaded from: classes.dex */
public interface AbstractC1829y {

    /* renamed from: a */
    public static final AbstractC1829y f7924a;
    @Deprecated

    /* renamed from: b */
    public static final AbstractC1829y f7925b;

    /* renamed from: c.i.a.a.g2.y$a */
    /* loaded from: classes.dex */
    class C1830a implements AbstractC1829y {
        C1830a() {
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1829y
        /* renamed from: a */
        public AbstractC1823v mo7508a(Looper looper, AbstractC1825w.C1826a c1826a, C2503v0 c2503v0) {
            if (c2503v0.f10665o == null) {
                return null;
            }
            return new C1772b0(new AbstractC1823v.C1824a(new C1794k0(1)));
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1829y
        /* renamed from: b */
        public Class<C1796l0> mo7509b(C2503v0 c2503v0) {
            if (c2503v0.f10665o != null) {
                return C1796l0.class;
            }
            return null;
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1829y
        /* renamed from: e */
        public /* synthetic */ void mo7510e() {
            C1828x.m8769a(this);
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1829y
        public /* synthetic */ void release() {
            C1828x.m8770b(this);
        }
    }

    static {
        C1830a c1830a = new C1830a();
        f7924a = c1830a;
        f7925b = c1830a;
    }

    /* renamed from: a */
    AbstractC1823v mo7508a(Looper looper, AbstractC1825w.C1826a c1826a, C2503v0 c2503v0);

    /* renamed from: b */
    Class<? extends AbstractC1774c0> mo7509b(C2503v0 c2503v0);

    /* renamed from: e */
    void mo7510e();

    void release();
}
