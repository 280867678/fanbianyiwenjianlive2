package p448h.p449i0.p455h;

import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.C7523v;
import p462i.AbstractC7561h;

/* renamed from: h.i0.h.a */
/* loaded from: classes2.dex */
public final class C7383a {

    /* renamed from: a */
    public static final C7384a f26956a = new C7384a(null);

    /* renamed from: b */
    private long f26957b = 262144;

    /* renamed from: c */
    private final AbstractC7561h f26958c;

    /* renamed from: h.i0.h.a$a */
    /* loaded from: classes2.dex */
    public static final class C7384a {
        private C7384a() {
        }

        public /* synthetic */ C7384a(C7229g c7229g) {
            this();
        }
    }

    public C7383a(AbstractC7561h abstractC7561h) {
        C7234l.m30617e(abstractC7561h, "source");
        this.f26958c = abstractC7561h;
    }

    /* renamed from: a */
    public final C7523v mo25544a() {
        C7523v.C7524a c7524a = new C7523v.C7524a();
        while (true) {
            String mo25545b = mo25545b();
            if (mo25545b.length() == 0) {
                return c7524a.mo25879f();
            }
            c7524a.mo25876c(mo25545b);
        }
    }

    /* renamed from: b */
    public final String mo25545b() {
        String mo26012k = this.f26958c.mo26012k(this.f26957b);
        this.f26957b -= mo26012k.length();
        return mo26012k;
    }
}
