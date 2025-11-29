package e.r.a.a.b;

/* compiled from: DimensionStatus.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f11612c = new a(0, false);

    /* renamed from: d  reason: collision with root package name */
    public static final a f11613d = new a(1, true);

    /* renamed from: e  reason: collision with root package name */
    public static final a f11614e = new a(2, false);

    /* renamed from: f  reason: collision with root package name */
    public static final a f11615f = new a(3, true);

    /* renamed from: g  reason: collision with root package name */
    public static final a f11616g = new a(4, false);

    /* renamed from: h  reason: collision with root package name */
    public static final a f11617h = new a(5, true);

    /* renamed from: i  reason: collision with root package name */
    public static final a f11618i = new a(6, false);
    public static final a j = new a(7, true);
    public static final a k = new a(8, false);
    public static final a l = new a(9, true);
    public static final a m = new a(10, false);
    public static final a n = new a(10, true);
    public static final a[] o = {f11612c, f11613d, f11614e, f11615f, f11616g, f11617h, f11618i, j, k, l, m, n};

    /* renamed from: a  reason: collision with root package name */
    public final int f11619a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f11620b;

    public a(int i2, boolean z) {
        this.f11619a = i2;
        this.f11620b = z;
    }

    public a a() {
        return !this.f11620b ? o[this.f11619a + 1] : this;
    }

    public a b() {
        if (!this.f11620b) {
            return this;
        }
        a aVar = o[this.f11619a - 1];
        return !aVar.f11620b ? aVar : f11612c;
    }

    public boolean a(a aVar) {
        return this.f11619a < aVar.f11619a || ((!this.f11620b || l == this) && this.f11619a == aVar.f11619a);
    }
}
