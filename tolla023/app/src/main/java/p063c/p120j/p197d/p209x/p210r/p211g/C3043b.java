package p063c.p120j.p197d.p209x.p210r.p211g;

import p063c.p120j.p197d.p209x.p210r.C3037b;
import p063c.p120j.p197d.p209x.p210r.C3038c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.d.x.r.g.b */
/* loaded from: classes.dex */
public final class C3043b {

    /* renamed from: a */
    private final boolean f12707a;

    /* renamed from: b */
    private final C3037b f12708b;

    /* renamed from: c */
    private final C3037b f12709c;

    /* renamed from: d */
    private final C3038c f12710d;

    public C3043b(C3037b c3037b, C3037b c3037b2, C3038c c3038c, boolean z) {
        this.f12708b = c3037b;
        this.f12709c = c3037b2;
        this.f12710d = c3038c;
        this.f12707a = z;
    }

    /* renamed from: a */
    private static boolean m16447a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: e */
    private static int m16443e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: b */
    public C3038c m16446b() {
        return this.f12710d;
    }

    /* renamed from: c */
    public C3037b m16445c() {
        return this.f12708b;
    }

    /* renamed from: d */
    public C3037b m16444d() {
        return this.f12709c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3043b)) {
            return false;
        }
        C3043b c3043b = (C3043b) obj;
        return m16447a(this.f12708b, c3043b.f12708b) && m16447a(this.f12709c, c3043b.f12709c) && m16447a(this.f12710d, c3043b.f12710d);
    }

    /* renamed from: f */
    public boolean m16442f() {
        return this.f12709c == null;
    }

    public int hashCode() {
        return (m16443e(this.f12708b) ^ m16443e(this.f12709c)) ^ m16443e(this.f12710d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f12708b);
        sb.append(" , ");
        sb.append(this.f12709c);
        sb.append(" : ");
        C3038c c3038c = this.f12710d;
        sb.append(c3038c == null ? "null" : Integer.valueOf(c3038c.m16462c()));
        sb.append(" ]");
        return sb.toString();
    }
}
