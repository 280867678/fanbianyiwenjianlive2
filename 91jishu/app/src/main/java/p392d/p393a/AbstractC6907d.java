package p392d.p393a;

import p392d.p393a.p400r.p402b.C6954a;
import p392d.p393a.p400r.p402b.C6968b;
import p392d.p393a.p400r.p405e.p407b.C6979c;
import p392d.p393a.p400r.p405e.p407b.C6980d;
import p392d.p393a.p400r.p405e.p407b.C6982f;
import p392d.p393a.p413t.C7061a;

/* renamed from: d.a.d */
/* loaded from: classes2.dex */
public abstract class AbstractC6907d<T> {

    /* renamed from: a */
    static final int f28757a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    /* renamed from: b */
    public static int m2470b() {
        return f28757a;
    }

    /* renamed from: c */
    public final AbstractC6907d<T> m2469c() {
        return m2468d(m2470b(), false, true);
    }

    /* renamed from: d */
    public final AbstractC6907d<T> m2468d(int i, boolean z, boolean z2) {
        C6968b.m2398e(i, "capacity");
        return C7061a.m2279k(new C6979c(this, i, z2, z, C6954a.f28786c));
    }

    /* renamed from: e */
    public final AbstractC6907d<T> m2467e() {
        return C7061a.m2279k(new C6980d(this));
    }

    /* renamed from: f */
    public final AbstractC6907d<T> m2466f() {
        return C7061a.m2279k(new C6982f(this));
    }
}
