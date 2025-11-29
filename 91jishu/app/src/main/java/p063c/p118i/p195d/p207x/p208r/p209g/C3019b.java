package p063c.p118i.p195d.p207x.p208r.p209g;

import p063c.p118i.p195d.p207x.p208r.C3013b;
import p063c.p118i.p195d.p207x.p208r.C3014c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.d.x.r.g.b */
/* loaded from: classes.dex */
public final class C3019b {

    /* renamed from: a */
    private final boolean f12679a;

    /* renamed from: b */
    private final C3013b f12680b;

    /* renamed from: c */
    private final C3013b f12681c;

    /* renamed from: d */
    private final C3014c f12682d;

    public C3019b(C3013b c3013b, C3013b c3013b2, C3014c c3014c, boolean z) {
        this.f12680b = c3013b;
        this.f12681c = c3013b2;
        this.f12682d = c3014c;
        this.f12679a = z;
    }

    /* renamed from: a */
    private static boolean m15440a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: e */
    private static int m15436e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: b */
    public C3014c m15439b() {
        return this.f12682d;
    }

    /* renamed from: c */
    public C3013b m15438c() {
        return this.f12680b;
    }

    /* renamed from: d */
    public C3013b m15437d() {
        return this.f12681c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3019b)) {
            return false;
        }
        C3019b c3019b = (C3019b) obj;
        return m15440a(this.f12680b, c3019b.f12680b) && m15440a(this.f12681c, c3019b.f12681c) && m15440a(this.f12682d, c3019b.f12682d);
    }

    /* renamed from: f */
    public boolean m15435f() {
        return this.f12681c == null;
    }

    public int hashCode() {
        return (m15436e(this.f12680b) ^ m15436e(this.f12681c)) ^ m15436e(this.f12682d);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f12680b);
        sb.append(" , ");
        sb.append(this.f12681c);
        sb.append(" : ");
        C3014c c3014c = this.f12682d;
        sb.append(c3014c == null ? "null" : Integer.valueOf(c3014c.m15455c()));
        sb.append(" ]");
        return sb.toString();
    }
}
