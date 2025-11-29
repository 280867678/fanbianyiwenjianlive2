package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.o0 */
/* loaded from: classes3.dex */
public class C1696o0 extends o0O00o0<PointF> {
    public final PointF OooO = new PointF();

    public C1696o0(List<C1706oO<PointF>> list) {
        super(list);
    }

    /* renamed from: OooOOOo */
    public PointF OooO(C1706oO<PointF> oOVar, float f) {
        return OooOO0(oOVar, f, f, f);
    }

    /* renamed from: OooOOo0 */
    public PointF OooOO0(C1706oO<PointF> oOVar, float f, float f2, float f3) {
        PointF pointF;
        PointF pointF2;
        PointF pointF3 = oOVar.OooO0O0;
        if (pointF3 == null || (pointF = oOVar.OooO0OO) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF4 = pointF3;
        PointF pointF5 = pointF;
        oOO0000<A> ooo0000 = this.OooO0o0;
        if (ooo0000 != 0 && (pointF2 = (PointF) ooo0000.OooO0O0(oOVar.OooO0oO, oOVar.OooO0oo.floatValue(), pointF4, pointF5, f, OooO0o0(), OooO0o())) != null) {
            return pointF2;
        }
        PointF pointF6 = this.OooO;
        float f4 = pointF4.x;
        float f5 = f4 + (f2 * (pointF5.x - f4));
        float f6 = pointF4.y;
        pointF6.set(f5, f6 + (f3 * (pointF5.y - f6)));
        return this.OooO;
    }
}
