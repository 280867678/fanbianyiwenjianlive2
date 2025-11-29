package p063c.p118i.p119a.p120a.p126g2;

import android.os.Looper;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1841v;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;

/* renamed from: c.i.a.a.g2.y */
/* loaded from: classes.dex */
public interface AbstractC1847y {

    /* renamed from: a */
    public static final AbstractC1847y f7930a;
    @Deprecated

    /* renamed from: b */
    public static final AbstractC1847y f7931b;

    /* renamed from: c.i.a.a.g2.y$a */
    /* loaded from: classes.dex */
    class C1848a implements AbstractC1847y {
        C1848a() {
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1847y
        /* renamed from: a */
        public AbstractC1841v mo19615a(Looper looper, AbstractC1843w.C1844a c1844a, C2521v0 c2521v0) {
            if (c2521v0.f10671o == null) {
                return null;
            }
            return new C1790b0(new AbstractC1841v.C1842a(new C1812k0(1)));
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1847y
        /* renamed from: b */
        public Class<C1814l0> mo19614b(C2521v0 c2521v0) {
            if (c2521v0.f10671o != null) {
                return C1814l0.class;
            }
            return null;
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1847y
        /* renamed from: e */
        public /* synthetic */ void mo19613e() {
            C1846x.m19617a(this);
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1847y
        public /* synthetic */ void release() {
            C1846x.m19616b(this);
        }
    }

    static {
        C1848a c1848a = new C1848a();
        f7930a = c1848a;
        f7931b = c1848a;
    }

    /* renamed from: a */
    AbstractC1841v mo19615a(Looper looper, AbstractC1843w.C1844a c1844a, C2521v0 c2521v0);

    /* renamed from: b */
    Class<? extends AbstractC1792c0> mo19614b(C2521v0 c2521v0);

    /* renamed from: e */
    void mo19613e();

    void release();
}
