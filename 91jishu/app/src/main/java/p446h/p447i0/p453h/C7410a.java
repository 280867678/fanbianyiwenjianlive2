package p446h.p447i0.p453h;

import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.C7550v;
import p460i.AbstractC7588h;

/* renamed from: h.i0.h.a */
/* loaded from: classes2.dex */
public final class C7410a {

    /* renamed from: a */
    public static final C7411a f29805a = new C7411a(null);

    /* renamed from: b */
    private long f29806b = 262144;

    /* renamed from: c */
    private final AbstractC7588h f29807c;

    /* renamed from: h.i0.h.a$a */
    /* loaded from: classes2.dex */
    public static final class C7411a {
        private C7411a() {
        }

        public /* synthetic */ C7411a(C7256g c7256g) {
            this();
        }
    }

    public C7410a(AbstractC7588h abstractC7588h) {
        C7261l.m1863e(abstractC7588h, "source");
        this.f29807c = abstractC7588h;
    }

    /* renamed from: a */
    public final C7550v m1212a() {
        C7550v.C7551a c7551a = new C7550v.C7551a();
        while (true) {
            String m1211b = m1211b();
            if (m1211b.length() == 0) {
                return c7551a.m790f();
            }
            c7551a.m793c(m1211b);
        }
    }

    /* renamed from: b */
    public final String m1211b() {
        String mo518k = this.f29807c.mo518k(this.f29806b);
        this.f29806b -= mo518k.length();
        return mo518k;
    }
}
