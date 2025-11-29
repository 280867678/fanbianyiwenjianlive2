package p448h.p449i0.p456i;

import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p462i.C7562i;

/* renamed from: h.i0.i.c */
/* loaded from: classes2.dex */
public final class C7396c {

    /* renamed from: a */
    public static final C7562i f26984a;

    /* renamed from: b */
    public static final C7562i f26985b;

    /* renamed from: c */
    public static final C7562i f26986c;

    /* renamed from: d */
    public static final C7562i f26987d;

    /* renamed from: e */
    public static final C7562i f26988e;

    /* renamed from: f */
    public static final C7562i f26989f;

    /* renamed from: g */
    public static final C7397a f26990g = new C7397a(null);

    /* renamed from: h */
    public final int f26991h;

    /* renamed from: i */
    public final C7562i f26992i;

    /* renamed from: j */
    public final C7562i f26993j;

    /* renamed from: h.i0.i.c$a */
    /* loaded from: classes2.dex */
    public static final class C7397a {
        private C7397a() {
        }

        public /* synthetic */ C7397a(C7229g c7229g) {
            this();
        }
    }

    static {
        C7562i.C7563a c7563a = C7562i.f27404b;
        f26984a = c7563a.mo26082d(":");
        f26985b = c7563a.mo26082d(":status");
        f26986c = c7563a.mo26082d(":method");
        f26987d = c7563a.mo26082d(":path");
        f26988e = c7563a.mo26082d(":scheme");
        f26989f = c7563a.mo26082d(":authority");
    }

    public C7396c(C7562i c7562i, C7562i c7562i2) {
        C7234l.m30617e(c7562i, "name");
        C7234l.m30617e(c7562i2, "value");
        this.f26992i = c7562i;
        this.f26993j = c7562i2;
        this.f26991h = c7562i.mo26073s() + 32 + c7562i2.mo26073s();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7396c(C7562i c7562i, String str) {
        this(c7562i, C7562i.f27404b.mo26082d(str));
        C7234l.m30617e(c7562i, "name");
        C7234l.m30617e(str, "value");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7396c(String str, String str2) {
        this(r0.mo26082d(str), r0.mo26082d(str2));
        C7234l.m30617e(str, "name");
        C7234l.m30617e(str2, "value");
        C7562i.C7563a c7563a = C7562i.f27404b;
    }

    /* renamed from: a */
    public final C7562i mo25554a() {
        return this.f26992i;
    }

    /* renamed from: b */
    public final C7562i mo25555b() {
        return this.f26993j;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7396c)) {
                return false;
            }
            C7396c c7396c = (C7396c) obj;
            return C7234l.m30613a(this.f26992i, c7396c.f26992i) && C7234l.m30613a(this.f26993j, c7396c.f26993j);
        }
        return true;
    }

    public int hashCode() {
        C7562i c7562i = this.f26992i;
        int i = 0;
        int hashCode = (c7562i != null ? c7562i.hashCode() : 0) * 31;
        C7562i c7562i2 = this.f26993j;
        if (c7562i2 != null) {
            i = c7562i2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return this.f26992i.mo26077v() + ": " + this.f26993j.mo26077v();
    }
}
