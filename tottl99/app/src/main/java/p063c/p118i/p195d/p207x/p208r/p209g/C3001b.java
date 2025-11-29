package p063c.p118i.p195d.p207x.p208r.p209g;

import p063c.p118i.p195d.p207x.p208r.C2995b;
import p063c.p118i.p195d.p207x.p208r.C2996c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.x.r.g.b */
/* loaded from: classes.dex */
public final class C3001b {

    /* renamed from: a */
    private final boolean f12673a;

    /* renamed from: b */
    private final C2995b f12674b;

    /* renamed from: c */
    private final C2995b f12675c;

    /* renamed from: d */
    private final C2996c f12676d;

    public C3001b(C2995b c2995b, C2995b c2995b2, C2996c c2996c, boolean z) {
        this.f12674b = c2995b;
        this.f12675c = c2995b2;
        this.f12676d = c2996c;
        this.f12673a = z;
    }

    /* renamed from: a */
    private static boolean m14306a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: e */
    private static int m14307e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: b */
    public C2996c mo10308b() {
        return this.f12676d;
    }

    /* renamed from: c */
    public C2995b mo10309c() {
        return this.f12674b;
    }

    /* renamed from: d */
    public C2995b mo10310d() {
        return this.f12675c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3001b)) {
            return false;
        }
        C3001b c3001b = (C3001b) obj;
        return m14306a(this.f12674b, c3001b.f12674b) && m14306a(this.f12675c, c3001b.f12675c) && m14306a(this.f12676d, c3001b.f12676d);
    }

    /* renamed from: f */
    public boolean mo10312f() {
        return this.f12675c == null;
    }

    public int hashCode() {
        return (m14307e(this.f12674b) ^ m14307e(this.f12675c)) ^ m14307e(this.f12676d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f12674b);
        sb.append(" , ");
        sb.append(this.f12675c);
        sb.append(" : ");
        C2996c c2996c = this.f12676d;
        sb.append(c2996c == null ? "null" : Integer.valueOf(c2996c.mo10302c()));
        sb.append(" ]");
        return sb.toString();
    }
}
