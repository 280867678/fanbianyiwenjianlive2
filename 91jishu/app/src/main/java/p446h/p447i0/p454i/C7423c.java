package p446h.p447i0.p454i;

import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p460i.C7589i;

/* renamed from: h.i0.i.c */
/* loaded from: classes2.dex */
public final class C7423c {

    /* renamed from: a */
    public static final C7589i f29833a;

    /* renamed from: b */
    public static final C7589i f29834b;

    /* renamed from: c */
    public static final C7589i f29835c;

    /* renamed from: d */
    public static final C7589i f29836d;

    /* renamed from: e */
    public static final C7589i f29837e;

    /* renamed from: f */
    public static final C7589i f29838f;

    /* renamed from: g */
    public static final C7424a f29839g = new C7424a(null);

    /* renamed from: h */
    public final int f29840h;

    /* renamed from: i */
    public final C7589i f29841i;

    /* renamed from: j */
    public final C7589i f29842j;

    /* renamed from: h.i0.i.c$a */
    /* loaded from: classes2.dex */
    public static final class C7424a {
        private C7424a() {
        }

        public /* synthetic */ C7424a(C7256g c7256g) {
            this();
        }
    }

    static {
        C7589i.C7590a c7590a = C7589i.f30253b;
        f29833a = c7590a.m591d(":");
        f29834b = c7590a.m591d(":status");
        f29835c = c7590a.m591d(":method");
        f29836d = c7590a.m591d(":path");
        f29837e = c7590a.m591d(":scheme");
        f29838f = c7590a.m591d(":authority");
    }

    public C7423c(C7589i c7589i, C7589i c7589i2) {
        C7261l.m1863e(c7589i, "name");
        C7261l.m1863e(c7589i2, "value");
        this.f29841i = c7589i;
        this.f29842j = c7589i2;
        this.f29840h = c7589i.m597s() + 32 + c7589i2.m597s();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7423c(C7589i c7589i, String str) {
        this(c7589i, C7589i.f30253b.m591d(str));
        C7261l.m1863e(c7589i, "name");
        C7261l.m1863e(str, "value");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7423c(String str, String str2) {
        this(r0.m591d(str), r0.m591d(str2));
        C7261l.m1863e(str, "name");
        C7261l.m1863e(str2, "value");
        C7589i.C7590a c7590a = C7589i.f30253b;
    }

    /* renamed from: a */
    public final C7589i m1186a() {
        return this.f29841i;
    }

    /* renamed from: b */
    public final C7589i m1185b() {
        return this.f29842j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7423c)) {
                return false;
            }
            C7423c c7423c = (C7423c) obj;
            return C7261l.m1867a(this.f29841i, c7423c.f29841i) && C7261l.m1867a(this.f29842j, c7423c.f29842j);
        }
        return true;
    }

    public int hashCode() {
        C7589i c7589i = this.f29841i;
        int i = 0;
        int hashCode = (c7589i != null ? c7589i.hashCode() : 0) * 31;
        C7589i c7589i2 = this.f29842j;
        if (c7589i2 != null) {
            i = c7589i2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return this.f29841i.m595v() + ": " + this.f29842j.m595v();
    }
}
