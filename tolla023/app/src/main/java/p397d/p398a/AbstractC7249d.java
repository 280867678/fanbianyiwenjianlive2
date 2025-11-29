package p397d.p398a;

import p397d.p398a.p405r.p407b.C7296a;
import p397d.p398a.p405r.p407b.C7310b;
import p397d.p398a.p405r.p410e.p412b.C7321c;
import p397d.p398a.p405r.p410e.p412b.C7322d;
import p397d.p398a.p405r.p410e.p412b.C7324f;
import p397d.p398a.p418t.C7403a;

/* renamed from: d.a.d */
/* loaded from: classes2.dex */
public abstract class AbstractC7249d<T> {

    /* renamed from: a */
    static final int f29515a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    /* renamed from: b */
    public static int m2599b() {
        return f29515a;
    }

    /* renamed from: c */
    public final AbstractC7249d<T> m2598c() {
        return m2597d(m2599b(), false, true);
    }

    /* renamed from: d */
    public final AbstractC7249d<T> m2597d(int i, boolean z, boolean z2) {
        C7310b.m2527e(i, "capacity");
        return C7403a.m2408k(new C7321c(this, i, z2, z, C7296a.f29544c));
    }

    /* renamed from: e */
    public final AbstractC7249d<T> m2596e() {
        return C7403a.m2408k(new C7322d(this));
    }

    /* renamed from: f */
    public final AbstractC7249d<T> m2595f() {
        return C7403a.m2408k(new C7324f(this));
    }
}
