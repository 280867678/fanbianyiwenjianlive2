package p063c.p120j.p121a.p122a.p128g2;

import android.os.Looper;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1865v;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;

/* renamed from: c.j.a.a.g2.y */
/* loaded from: classes.dex */
public interface AbstractC1871y {

    /* renamed from: a */
    public static final AbstractC1871y f7958a;
    @Deprecated

    /* renamed from: b */
    public static final AbstractC1871y f7959b;

    /* renamed from: c.j.a.a.g2.y$a */
    /* loaded from: classes.dex */
    class C1872a implements AbstractC1871y {
        C1872a() {
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1871y
        /* renamed from: a */
        public AbstractC1865v mo20622a(Looper looper, AbstractC1867w.C1868a c1868a, C2545v0 c2545v0) {
            if (c2545v0.f10699o == null) {
                return null;
            }
            return new C1814b0(new AbstractC1865v.C1866a(new C1836k0(1)));
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1871y
        /* renamed from: b */
        public Class<C1838l0> mo20621b(C2545v0 c2545v0) {
            if (c2545v0.f10699o != null) {
                return C1838l0.class;
            }
            return null;
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1871y
        /* renamed from: e */
        public /* synthetic */ void mo20620e() {
            C1870x.m20624a(this);
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1871y
        public /* synthetic */ void release() {
            C1870x.m20623b(this);
        }
    }

    static {
        C1872a c1872a = new C1872a();
        f7958a = c1872a;
        f7959b = c1872a;
    }

    /* renamed from: a */
    AbstractC1865v mo20622a(Looper looper, AbstractC1867w.C1868a c1868a, C2545v0 c2545v0);

    /* renamed from: b */
    Class<? extends AbstractC1816c0> mo20621b(C2545v0 c2545v0);

    /* renamed from: e */
    void mo20620e();

    void release();
}
