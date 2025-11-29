package p067e.p282r.p283a.p284a.p286b;

/* renamed from: e.r.a.a.b.a */
/* loaded from: classes.dex */
public class DimensionStatus {

    /* renamed from: c */
    public static final DimensionStatus f17360c = new DimensionStatus(0, false);

    /* renamed from: d */
    public static final DimensionStatus f17361d = new DimensionStatus(1, true);

    /* renamed from: e */
    public static final DimensionStatus f17362e = new DimensionStatus(2, false);

    /* renamed from: f */
    public static final DimensionStatus f17363f = new DimensionStatus(3, true);

    /* renamed from: g */
    public static final DimensionStatus f17364g = new DimensionStatus(4, false);

    /* renamed from: h */
    public static final DimensionStatus f17365h = new DimensionStatus(5, true);

    /* renamed from: i */
    public static final DimensionStatus f17366i = new DimensionStatus(6, false);

    /* renamed from: j */
    public static final DimensionStatus f17367j = new DimensionStatus(7, true);

    /* renamed from: k */
    public static final DimensionStatus f17368k = new DimensionStatus(8, false);

    /* renamed from: l */
    public static final DimensionStatus f17369l = new DimensionStatus(9, true);

    /* renamed from: m */
    public static final DimensionStatus f17370m = new DimensionStatus(10, false);

    /* renamed from: n */
    public static final DimensionStatus f17371n = new DimensionStatus(10, true);

    /* renamed from: o */
    public static final DimensionStatus[] f17372o = {f17360c, f17361d, f17362e, f17363f, f17364g, f17365h, f17366i, f17367j, f17368k, f17369l, f17370m, f17371n};

    /* renamed from: a */
    public final int f17373a;

    /* renamed from: b */
    public final boolean f17374b;

    public DimensionStatus(int i, boolean z) {
        this.f17373a = i;
        this.f17374b = z;
    }

    /* renamed from: a */
    public DimensionStatus m4739a() {
        return !this.f17374b ? f17372o[this.f17373a + 1] : this;
    }

    /* renamed from: b */
    public DimensionStatus m4737b() {
        if (!this.f17374b) {
            return this;
        }
        DimensionStatus aVar = f17372o[this.f17373a - 1];
        return !aVar.f17374b ? aVar : f17360c;
    }

    /* renamed from: a */
    public boolean m4738a(DimensionStatus aVar) {
        return this.f17373a < aVar.f17373a || ((!this.f17374b || f17369l == this) && this.f17373a == aVar.f17373a);
    }
}
