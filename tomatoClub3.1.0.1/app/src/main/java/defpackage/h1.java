package defpackage;

import android.graphics.PointF;

/* compiled from: AnimatableSplitDimensionPathValue.java */
/* renamed from: h1  reason: default package */
/* loaded from: classes.dex */
public class h1 implements l1<PointF, PointF> {
    private final a1 a;
    private final a1 b;

    public h1(a1 a1Var, a1 a1Var2) {
        this.a = a1Var;
        this.b = a1Var2;
    }

    @Override // defpackage.l1
    public a0<PointF, PointF> a() {
        return new m0(this.a.a(), this.b.a());
    }
}
