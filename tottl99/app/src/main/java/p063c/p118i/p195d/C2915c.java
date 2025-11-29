package p063c.p118i.p195d;

import p063c.p118i.p195d.p199u.C2939a;
import p063c.p118i.p195d.p199u.C2940b;

/* renamed from: c.i.d.c */
/* loaded from: classes.dex */
public final class C2915c {

    /* renamed from: a */
    private final AbstractC2914b f12452a;

    /* renamed from: b */
    private C2940b f12453b;

    public C2915c(AbstractC2914b abstractC2914b) {
        if (abstractC2914b != null) {
            this.f12452a = abstractC2914b;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    /* renamed from: a */
    public C2940b mo10121a() {
        if (this.f12453b == null) {
            this.f12453b = this.f12452a.mo10116b();
        }
        return this.f12453b;
    }

    /* renamed from: b */
    public C2939a mo10122b(int i, C2939a c2939a) {
        return this.f12452a.mo10117c(i, c2939a);
    }

    /* renamed from: c */
    public int mo10123c() {
        return this.f12452a.mo10118d();
    }

    /* renamed from: d */
    public int mo10124d() {
        return this.f12452a.mo10120f();
    }

    /* renamed from: e */
    public boolean mo10125e() {
        return this.f12452a.mo10119e().mo10133e();
    }

    /* renamed from: f */
    public C2915c mo10126f() {
        return new C2915c(this.f12452a.mo10115a(this.f12452a.mo10119e().mo10134f()));
    }

    public String toString() {
        try {
            return mo10121a().toString();
        } catch (C2922j unused) {
            return "";
        }
    }
}
