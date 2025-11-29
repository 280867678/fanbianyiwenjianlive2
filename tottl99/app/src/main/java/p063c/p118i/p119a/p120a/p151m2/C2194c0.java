package p063c.p118i.p119a.p120a.p151m2;

/* renamed from: c.i.a.a.m2.c0 */
/* loaded from: classes.dex */
public class C2194c0 {

    /* renamed from: a */
    public final Object f9413a;

    /* renamed from: b */
    public final int f9414b;

    /* renamed from: c */
    public final int f9415c;

    /* renamed from: d */
    public final long f9416d;

    /* renamed from: e */
    public final int f9417e;

    /* JADX INFO: Access modifiers changed from: protected */
    public C2194c0(C2194c0 c2194c0) {
        this.f9413a = c2194c0.f9413a;
        this.f9414b = c2194c0.f9414b;
        this.f9415c = c2194c0.f9415c;
        this.f9416d = c2194c0.f9416d;
        this.f9417e = c2194c0.f9417e;
    }

    public C2194c0(Object obj) {
        this(obj, -1L);
    }

    public C2194c0(Object obj, int i, int i2, long j) {
        this(obj, i, i2, j, -1);
    }

    private C2194c0(Object obj, int i, int i2, long j, int i3) {
        this.f9413a = obj;
        this.f9414b = i;
        this.f9415c = i2;
        this.f9416d = j;
        this.f9417e = i3;
    }

    public C2194c0(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public C2194c0(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    /* renamed from: a */
    public C2194c0 mo8294a(Object obj) {
        return this.f9413a.equals(obj) ? this : new C2194c0(obj, this.f9414b, this.f9415c, this.f9416d, this.f9417e);
    }

    /* renamed from: b */
    public boolean mo8295b() {
        return this.f9414b != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2194c0)) {
            return false;
        }
        C2194c0 c2194c0 = (C2194c0) obj;
        return this.f9413a.equals(c2194c0.f9413a) && this.f9414b == c2194c0.f9414b && this.f9415c == c2194c0.f9415c && this.f9416d == c2194c0.f9416d && this.f9417e == c2194c0.f9417e;
    }

    public int hashCode() {
        return ((((((((527 + this.f9413a.hashCode()) * 31) + this.f9414b) * 31) + this.f9415c) * 31) + ((int) this.f9416d)) * 31) + this.f9417e;
    }
}
