package p451h.p452k0.p458h;

import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.C7914v;
import p466i.AbstractC7954h;

/* renamed from: h.k0.h.a */
/* loaded from: classes2.dex */
public final class C7758a {

    /* renamed from: a */
    public static final C7759a f30568a = new C7759a(null);

    /* renamed from: b */
    private long f30569b = 262144;

    /* renamed from: c */
    private final AbstractC7954h f30570c;

    /* renamed from: h.k0.h.a$a */
    /* loaded from: classes2.dex */
    public static final class C7759a {
        private C7759a() {
        }

        public /* synthetic */ C7759a(C7598g c7598g) {
            this();
        }
    }

    public C7758a(AbstractC7954h abstractC7954h) {
        C7603l.m1980e(abstractC7954h, "source");
        this.f30570c = abstractC7954h;
    }

    /* renamed from: a */
    public final C7914v m1311a() {
        C7914v.C7915a c7915a = new C7914v.C7915a();
        while (true) {
            String m1310b = m1310b();
            if (m1310b.length() == 0) {
                return c7915a.m838f();
            }
            c7915a.m841c(m1310b);
        }
    }

    /* renamed from: b */
    public final String m1310b() {
        String mo547m = this.f30570c.mo547m(this.f30569b);
        this.f30569b -= mo547m.length();
        return mo547m;
    }
}
