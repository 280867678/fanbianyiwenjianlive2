package tencent.p484oq;

/* renamed from: tencent.oq.a */
/* loaded from: classes.dex */
public class DimensionStatus {

    /* renamed from: c */
    public static final DimensionStatus f16547c;

    /* renamed from: d */
    public static final DimensionStatus f16548d;

    /* renamed from: e */
    public static final DimensionStatus f16549e;

    /* renamed from: f */
    public static final DimensionStatus f16550f;

    /* renamed from: g */
    public static final DimensionStatus f16551g;

    /* renamed from: h */
    public static final DimensionStatus f16552h;

    /* renamed from: i */
    public static final DimensionStatus f16553i;

    /* renamed from: j */
    public static final DimensionStatus f16554j;

    /* renamed from: k */
    public static final DimensionStatus f16555k;

    /* renamed from: l */
    public static final DimensionStatus f16556l;

    /* renamed from: m */
    public static final DimensionStatus f16557m;

    /* renamed from: n */
    public static final DimensionStatus f16558n;

    /* renamed from: o */
    public static final DimensionStatus[] f16559o;

    /* renamed from: a */
    public final int f16560a;

    /* renamed from: b */
    public final boolean f16561b;

    static {
        DimensionStatus aVar = new DimensionStatus(0, false);
        f16547c = aVar;
        DimensionStatus aVar2 = new DimensionStatus(1, true);
        f16548d = aVar2;
        DimensionStatus aVar3 = new DimensionStatus(2, false);
        f16549e = aVar3;
        DimensionStatus aVar4 = new DimensionStatus(3, true);
        f16550f = aVar4;
        DimensionStatus aVar5 = new DimensionStatus(4, false);
        f16551g = aVar5;
        DimensionStatus aVar6 = new DimensionStatus(5, true);
        f16552h = aVar6;
        DimensionStatus aVar7 = new DimensionStatus(6, false);
        f16553i = aVar7;
        DimensionStatus aVar8 = new DimensionStatus(7, true);
        f16554j = aVar8;
        DimensionStatus aVar9 = new DimensionStatus(8, false);
        f16555k = aVar9;
        DimensionStatus aVar10 = new DimensionStatus(9, true);
        f16556l = aVar10;
        DimensionStatus aVar11 = new DimensionStatus(10, false);
        f16557m = aVar11;
        DimensionStatus aVar12 = new DimensionStatus(10, true);
        f16558n = aVar12;
        f16559o = new DimensionStatus[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12};
    }

    public DimensionStatus(int i, boolean z) {
        this.f16560a = i;
        this.f16561b = z;
    }

    /* renamed from: a */
    public boolean m5289a(DimensionStatus aVar) {
        int i = this.f16560a;
        int i2 = aVar.f16560a;
        return i < i2 || ((!this.f16561b || f16556l == this) && i == i2);
    }
}
