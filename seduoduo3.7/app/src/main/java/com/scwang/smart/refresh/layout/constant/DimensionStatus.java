package com.scwang.smart.refresh.layout.constant;

/* loaded from: classes2.dex */
public class DimensionStatus {

    /* renamed from: a */
    public static final DimensionStatus f32830a = new DimensionStatus(0, false);

    /* renamed from: b */
    public static final DimensionStatus f32831b = new DimensionStatus(1, true);

    /* renamed from: c */
    public static final DimensionStatus f32832c = new DimensionStatus(2, false);

    /* renamed from: d */
    public static final DimensionStatus f32833d = new DimensionStatus(3, true);

    /* renamed from: e */
    public static final DimensionStatus f32834e = new DimensionStatus(4, false);

    /* renamed from: f */
    public static final DimensionStatus f32835f = new DimensionStatus(5, true);

    /* renamed from: g */
    public static final DimensionStatus f32836g = new DimensionStatus(6, false);

    /* renamed from: h */
    public static final DimensionStatus f32837h = new DimensionStatus(7, true);

    /* renamed from: i */
    public static final DimensionStatus f32838i = new DimensionStatus(8, false);

    /* renamed from: j */
    public static final DimensionStatus f32839j = new DimensionStatus(9, true);

    /* renamed from: k */
    public static final DimensionStatus f32840k = new DimensionStatus(10, false);

    /* renamed from: l */
    public static final DimensionStatus f32841l = new DimensionStatus(10, true);

    /* renamed from: m */
    public static final DimensionStatus[] f32842m = {f32830a, f32831b, f32832c, f32833d, f32834e, f32835f, f32836g, f32837h, f32838i, f32839j, f32840k, f32841l};

    /* renamed from: n */
    public final int f32843n;

    /* renamed from: o */
    public final boolean f32844o;

    public DimensionStatus(int i, boolean z) {
        this.f32843n = i;
        this.f32844o = z;
    }

    /* renamed from: a */
    public DimensionStatus m8510a() {
        return !this.f32844o ? f32842m[this.f32843n + 1] : this;
    }

    /* renamed from: a */
    public boolean m8509a(DimensionStatus dimensionStatus) {
        return this.f32843n < dimensionStatus.f32843n || ((!this.f32844o || f32839j == this) && this.f32843n == dimensionStatus.f32843n);
    }
}
