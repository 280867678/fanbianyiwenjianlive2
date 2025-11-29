package com.google.android.exoplayer2.util;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public class o0oOOo extends C1706oO<PointF> {
    public final C1706oO<PointF> OooOOo;
    @Nullable
    public Path OooOOo0;

    public o0oOOo(o000O0O0 o000o0o0, C1706oO<PointF> oOVar) {
        super(o000o0o0, oOVar.OooO0O0, oOVar.OooO0OO, oOVar.OooO0Oo, oOVar.OooO0o0, oOVar.OooO0o, oOVar.OooO0oO, oOVar.OooO0oo);
        this.OooOOo = oOVar;
        OooO();
    }

    public void OooO() {
        T t;
        T t2;
        T t3 = this.OooO0OO;
        boolean z = (t3 == 0 || (t2 = this.OooO0O0) == 0 || !((PointF) t2).equals(((PointF) t3).x, ((PointF) t3).y)) ? false : true;
        T t4 = this.OooO0O0;
        if (t4 != 0 && (t = this.OooO0OO) != 0 && !z) {
            C1706oO<PointF> oOVar = this.OooOOo;
            this.OooOOo0 = oOo00o00.OooO0Oo((PointF) t4, (PointF) t, oOVar.OooOOOO, oOVar.OooOOOo);
        }
    }

    @Nullable
    public Path OooOO0() {
        return this.OooOOo0;
    }
}
