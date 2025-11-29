package p063c.p120j.p197d;

import p063c.p120j.p197d.p201u.C2981a;
import p063c.p120j.p197d.p201u.C2982b;

/* renamed from: c.j.d.c */
/* loaded from: classes.dex */
public final class C2957c {

    /* renamed from: a */
    private final AbstractC2956b f12486a;

    /* renamed from: b */
    private C2982b f12487b;

    public C2957c(AbstractC2956b abstractC2956b) {
        if (abstractC2956b != null) {
            this.f12486a = abstractC2956b;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    /* renamed from: a */
    public C2982b m16772a() {
        if (this.f12487b == null) {
            this.f12487b = this.f12486a.mo16643b();
        }
        return this.f12487b;
    }

    /* renamed from: b */
    public C2981a m16771b(int i, C2981a c2981a) {
        return this.f12486a.mo16651c(i, c2981a);
    }

    /* renamed from: c */
    public int m16770c() {
        return this.f12486a.m16775d();
    }

    /* renamed from: d */
    public int m16769d() {
        return this.f12486a.m16773f();
    }

    /* renamed from: e */
    public boolean m16768e() {
        return this.f12486a.m16774e().m16761e();
    }

    /* renamed from: f */
    public C2957c m16767f() {
        return new C2957c(this.f12486a.mo16644a(this.f12486a.m16774e().m16760f()));
    }

    public String toString() {
        try {
            return m16772a().toString();
        } catch (C2964j unused) {
            return "";
        }
    }
}
