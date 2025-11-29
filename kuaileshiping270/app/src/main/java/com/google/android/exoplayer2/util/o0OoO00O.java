package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes3.dex */
public class o0OoO00O {
    public final PointF OooO00o;
    public final PointF OooO0O0;
    public final PointF OooO0OO;

    public o0OoO00O() {
        this.OooO00o = new PointF();
        this.OooO0O0 = new PointF();
        this.OooO0OO = new PointF();
    }

    public PointF OooO00o() {
        return this.OooO00o;
    }

    public PointF OooO0O0() {
        return this.OooO0O0;
    }

    public PointF OooO0OO() {
        return this.OooO0OO;
    }

    public void OooO0Oo(float f, float f2) {
        this.OooO00o.set(f, f2);
    }

    public void OooO0o(float f, float f2) {
        this.OooO0OO.set(f, f2);
    }

    public void OooO0o0(float f, float f2) {
        this.OooO0O0.set(f, f2);
    }

    public o0OoO00O(PointF pointF, PointF pointF2, PointF pointF3) {
        this.OooO00o = pointF;
        this.OooO0O0 = pointF2;
        this.OooO0OO = pointF3;
    }
}
