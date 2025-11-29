package defpackage;

import java.util.List;

/* compiled from: ColorKeyframeAnimation.java */
/* renamed from: b0  reason: default package */
/* loaded from: classes.dex */
public class b0 extends f0<Integer> {
    public b0(List<e3<Integer>> list) {
        super(list);
    }

    @Override // defpackage.a0
    public Integer a(e3<Integer> e3Var, float f) {
        Integer num = e3Var.b;
        if (num == null || e3Var.c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int intValue = num.intValue();
        int intValue2 = e3Var.c.intValue();
        g3<A> g3Var = this.e;
        if (g3Var != 0) {
            return (Integer) g3Var.a(e3Var.e, e3Var.f.floatValue(), Integer.valueOf(intValue), Integer.valueOf(intValue2), f, b(), c());
        }
        return Integer.valueOf(z2.a(f, intValue, intValue2));
    }
}
