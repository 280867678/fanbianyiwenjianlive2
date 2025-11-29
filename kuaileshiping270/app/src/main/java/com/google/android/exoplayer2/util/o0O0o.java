package com.google.android.exoplayer2.util;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* loaded from: classes3.dex */
public class o0O0o extends o0O00o0<PointF> {
    public final PointF OooO = new PointF();
    public final float[] OooOO0 = new float[2];
    public final PathMeasure OooOO0O = new PathMeasure();
    public o0oOOo OooOO0o;

    public o0O0o(List<? extends C1706oO<PointF>> list) {
        super(list);
    }

    /* renamed from: OooOOOo */
    public PointF OooO(C1706oO<PointF> oOVar, float f) {
        PointF pointF;
        o0oOOo o0oooo = (o0oOOo) oOVar;
        Path OooOO0 = o0oooo.OooOO0();
        if (OooOO0 == null) {
            return oOVar.OooO0O0;
        }
        oOO0000<A> ooo0000 = this.OooO0o0;
        if (ooo0000 != 0 && (pointF = (PointF) ooo0000.OooO0O0(o0oooo.OooO0oO, o0oooo.OooO0oo.floatValue(), (PointF) o0oooo.OooO0O0, (PointF) o0oooo.OooO0OO, OooO0o0(), f, OooO0o())) != null) {
            return pointF;
        }
        if (this.OooOO0o != o0oooo) {
            this.OooOO0O.setPath(OooOO0, false);
            this.OooOO0o = o0oooo;
        }
        PathMeasure pathMeasure = this.OooOO0O;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.OooOO0, null);
        PointF pointF2 = this.OooO;
        float[] fArr = this.OooOO0;
        pointF2.set(fArr[0], fArr[1]);
        return this.OooO;
    }
}
