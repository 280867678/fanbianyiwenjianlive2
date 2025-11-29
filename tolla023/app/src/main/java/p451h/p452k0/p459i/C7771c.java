package p451h.p452k0.p459i;

import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p466i.C7955i;

/* renamed from: h.k0.i.c */
/* loaded from: classes2.dex */
public final class C7771c {

    /* renamed from: a */
    public static final C7955i f30596a;

    /* renamed from: b */
    public static final C7955i f30597b;

    /* renamed from: c */
    public static final C7955i f30598c;

    /* renamed from: d */
    public static final C7955i f30599d;

    /* renamed from: e */
    public static final C7955i f30600e;

    /* renamed from: f */
    public static final C7955i f30601f;

    /* renamed from: g */
    public static final C7772a f30602g = new C7772a(null);

    /* renamed from: h */
    public final int f30603h;

    /* renamed from: i */
    public final C7955i f30604i;

    /* renamed from: j */
    public final C7955i f30605j;

    /* renamed from: h.k0.i.c$a */
    /* loaded from: classes2.dex */
    public static final class C7772a {
        private C7772a() {
        }

        public /* synthetic */ C7772a(C7598g c7598g) {
            this();
        }
    }

    static {
        C7955i.C7956a c7956a = C7955i.f31122b;
        f30596a = c7956a.m629d(":");
        f30597b = c7956a.m629d(":status");
        f30598c = c7956a.m629d(":method");
        f30599d = c7956a.m629d(":path");
        f30600e = c7956a.m629d(":scheme");
        f30601f = c7956a.m629d(":authority");
    }

    public C7771c(C7955i c7955i, C7955i c7955i2) {
        C7603l.m1980e(c7955i, "name");
        C7603l.m1980e(c7955i2, "value");
        this.f30604i = c7955i;
        this.f30605j = c7955i2;
        this.f30603h = c7955i.m635s() + 32 + c7955i2.m635s();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7771c(C7955i c7955i, String str) {
        this(c7955i, C7955i.f31122b.m629d(str));
        C7603l.m1980e(c7955i, "name");
        C7603l.m1980e(str, "value");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7771c(String str, String str2) {
        this(r0.m629d(str), r0.m629d(str2));
        C7603l.m1980e(str, "name");
        C7603l.m1980e(str2, "value");
        C7955i.C7956a c7956a = C7955i.f31122b;
    }

    /* renamed from: a */
    public final C7955i m1285a() {
        return this.f30604i;
    }

    /* renamed from: b */
    public final C7955i m1284b() {
        return this.f30605j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7771c)) {
                return false;
            }
            C7771c c7771c = (C7771c) obj;
            return C7603l.m1984a(this.f30604i, c7771c.f30604i) && C7603l.m1984a(this.f30605j, c7771c.f30605j);
        }
        return true;
    }

    public int hashCode() {
        C7955i c7955i = this.f30604i;
        int i = 0;
        int hashCode = (c7955i != null ? c7955i.hashCode() : 0) * 31;
        C7955i c7955i2 = this.f30605j;
        if (c7955i2 != null) {
            i = c7955i2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return this.f30604i.m633v() + ": " + this.f30605j.m633v();
    }
}
