package p063c.p118i.p119a.p120a.p151m2;

/* renamed from: c.i.a.a.m2.c0 */
/* loaded from: classes.dex */
public class C2212c0 {

    /* renamed from: a */
    public final Object f9419a;

    /* renamed from: b */
    public final int f9420b;

    /* renamed from: c */
    public final int f9421c;

    /* renamed from: d */
    public final long f9422d;

    /* renamed from: e */
    public final int f9423e;

    /* JADX INFO: Access modifiers changed from: protected */
    public C2212c0(C2212c0 c2212c0) {
        this.f9419a = c2212c0.f9419a;
        this.f9420b = c2212c0.f9420b;
        this.f9421c = c2212c0.f9421c;
        this.f9422d = c2212c0.f9422d;
        this.f9423e = c2212c0.f9423e;
    }

    public C2212c0(Object obj) {
        this(obj, -1L);
    }

    public C2212c0(Object obj, int i, int i2, long j) {
        this(obj, i, i2, j, -1);
    }

    private C2212c0(Object obj, int i, int i2, long j, int i3) {
        this.f9419a = obj;
        this.f9420b = i;
        this.f9421c = i2;
        this.f9422d = j;
        this.f9423e = i3;
    }

    public C2212c0(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public C2212c0(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    /* renamed from: a */
    public C2212c0 m18478a(Object obj) {
        return this.f9419a.equals(obj) ? this : new C2212c0(obj, this.f9420b, this.f9421c, this.f9422d, this.f9423e);
    }

    /* renamed from: b */
    public boolean m18477b() {
        return this.f9420b != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2212c0)) {
            return false;
        }
        C2212c0 c2212c0 = (C2212c0) obj;
        return this.f9419a.equals(c2212c0.f9419a) && this.f9420b == c2212c0.f9420b && this.f9421c == c2212c0.f9421c && this.f9422d == c2212c0.f9422d && this.f9423e == c2212c0.f9423e;
    }

    public int hashCode() {
        return ((((((((527 + this.f9419a.hashCode()) * 31) + this.f9420b) * 31) + this.f9421c) * 31) + ((int) this.f9422d)) * 31) + this.f9423e;
    }
}
