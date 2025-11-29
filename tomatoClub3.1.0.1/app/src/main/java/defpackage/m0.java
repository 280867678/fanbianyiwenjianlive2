package defpackage;

import android.graphics.PointF;
import java.util.Collections;

/* compiled from: SplitDimensionPathKeyframeAnimation.java */
/* renamed from: m0  reason: default package */
/* loaded from: classes.dex */
public class m0 extends a0<PointF, PointF> {
    private final PointF g = new PointF();
    private final a0<Float, Float> h;
    private final a0<Float, Float> i;

    public m0(a0<Float, Float> a0Var, a0<Float, Float> a0Var2) {
        super(Collections.emptyList());
        this.h = a0Var;
        this.i = a0Var2;
        a(c());
    }

    @Override // defpackage.a0
    public void a(float f) {
        this.h.a(f);
        this.i.a(f);
        this.g.set(this.h.d().floatValue(), this.i.d().floatValue());
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).a();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.a0
    public PointF d() {
        return a((e3<PointF>) null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.a0
    public PointF a(e3<PointF> e3Var, float f) {
        return this.g;
    }
}
