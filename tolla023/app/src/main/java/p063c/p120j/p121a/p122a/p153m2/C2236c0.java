package p063c.p120j.p121a.p122a.p153m2;

/* renamed from: c.j.a.a.m2.c0 */
/* loaded from: classes.dex */
public class C2236c0 {

    /* renamed from: a */
    public final Object f9447a;

    /* renamed from: b */
    public final int f9448b;

    /* renamed from: c */
    public final int f9449c;

    /* renamed from: d */
    public final long f9450d;

    /* renamed from: e */
    public final int f9451e;

    /* JADX INFO: Access modifiers changed from: protected */
    public C2236c0(C2236c0 c2236c0) {
        this.f9447a = c2236c0.f9447a;
        this.f9448b = c2236c0.f9448b;
        this.f9449c = c2236c0.f9449c;
        this.f9450d = c2236c0.f9450d;
        this.f9451e = c2236c0.f9451e;
    }

    public C2236c0(Object obj) {
        this(obj, -1L);
    }

    public C2236c0(Object obj, int i, int i2, long j) {
        this(obj, i, i2, j, -1);
    }

    private C2236c0(Object obj, int i, int i2, long j, int i3) {
        this.f9447a = obj;
        this.f9448b = i;
        this.f9449c = i2;
        this.f9450d = j;
        this.f9451e = i3;
    }

    public C2236c0(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public C2236c0(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    /* renamed from: a */
    public C2236c0 m19485a(Object obj) {
        return this.f9447a.equals(obj) ? this : new C2236c0(obj, this.f9448b, this.f9449c, this.f9450d, this.f9451e);
    }

    /* renamed from: b */
    public boolean m19484b() {
        return this.f9448b != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2236c0)) {
            return false;
        }
        C2236c0 c2236c0 = (C2236c0) obj;
        return this.f9447a.equals(c2236c0.f9447a) && this.f9448b == c2236c0.f9448b && this.f9449c == c2236c0.f9449c && this.f9450d == c2236c0.f9450d && this.f9451e == c2236c0.f9451e;
    }

    public int hashCode() {
        return ((((((((527 + this.f9447a.hashCode()) * 31) + this.f9448b) * 31) + this.f9449c) * 31) + ((int) this.f9450d)) * 31) + this.f9451e;
    }
}
