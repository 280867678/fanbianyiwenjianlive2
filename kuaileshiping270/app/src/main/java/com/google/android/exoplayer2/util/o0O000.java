package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.Collections;

/* loaded from: classes3.dex */
public class o0O000 extends o00OOO0O<PointF, PointF> {
    public final PointF OooO = new PointF();
    public final PointF OooOO0 = new PointF();
    public final o00OOO0O<Float, Float> OooOO0O;
    public final o00OOO0O<Float, Float> OooOO0o;
    @Nullable
    public oOO0000<Float> OooOOO;
    @Nullable
    public oOO0000<Float> OooOOO0;

    public o0O000(o00OOO0O<Float, Float> o00ooo0o, o00OOO0O<Float, Float> o00ooo0o2) {
        super(Collections.emptyList());
        this.OooOO0O = o00ooo0o;
        this.OooOO0o = o00ooo0o2;
        OooOOO0(OooO0o());
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O
    public void OooOOO0(float f) {
        this.OooOO0O.OooOOO0(f);
        this.OooOO0o.OooOOO0(f);
        this.OooO.set(this.OooOO0O.OooO0oo().floatValue(), this.OooOO0o.OooO0oo().floatValue());
        for (int i = 0; i < this.OooO00o.size(); i++) {
            this.OooO00o.get(i).OooO00o();
        }
    }

    /* renamed from: OooOOOo */
    public PointF OooO0oo() {
        return OooO(null, 0.0f);
    }

    public void OooOOo(@Nullable oOO0000<Float> ooo0000) {
        oOO0000<Float> ooo00002 = this.OooOOO0;
        if (ooo00002 != null) {
            ooo00002.OooO0OO(null);
        }
        this.OooOOO0 = ooo0000;
        if (ooo0000 != null) {
            ooo0000.OooO0OO(this);
        }
    }

    /* renamed from: OooOOo0 */
    public PointF OooO(C1706oO<PointF> oOVar, float f) {
        Float f2;
        C1706oO<Float> OooO0O0;
        C1706oO<Float> OooO0O02;
        Float f3 = null;
        if (this.OooOOO0 == null || (OooO0O02 = this.OooOO0O.OooO0O0()) == null) {
            f2 = null;
        } else {
            float OooO0Oo = this.OooOO0O.OooO0Oo();
            Float f4 = OooO0O02.OooO0oo;
            oOO0000<Float> ooo0000 = this.OooOOO0;
            float f5 = OooO0O02.OooO0oO;
            f2 = ooo0000.OooO0O0(f5, f4 == null ? f5 : f4.floatValue(), OooO0O02.OooO0O0, OooO0O02.OooO0OO, f, f, OooO0Oo);
        }
        if (!(this.OooOOO == null || (OooO0O0 = this.OooOO0o.OooO0O0()) == null)) {
            float OooO0Oo2 = this.OooOO0o.OooO0Oo();
            Float f6 = OooO0O0.OooO0oo;
            oOO0000<Float> ooo00002 = this.OooOOO;
            float f7 = OooO0O0.OooO0oO;
            f3 = ooo00002.OooO0O0(f7, f6 == null ? f7 : f6.floatValue(), OooO0O0.OooO0O0, OooO0O0.OooO0OO, f, f, OooO0Oo2);
        }
        if (f2 == null) {
            this.OooOO0.set(this.OooO.x, 0.0f);
        } else {
            this.OooOO0.set(f2.floatValue(), 0.0f);
        }
        if (f3 == null) {
            PointF pointF = this.OooOO0;
            pointF.set(pointF.x, this.OooO.y);
        } else {
            PointF pointF2 = this.OooOO0;
            pointF2.set(pointF2.x, f3.floatValue());
        }
        return this.OooOO0;
    }

    public void OooOOoo(@Nullable oOO0000<Float> ooo0000) {
        oOO0000<Float> ooo00002 = this.OooOOO;
        if (ooo00002 != null) {
            ooo00002.OooO0OO(null);
        }
        this.OooOOO = ooo0000;
        if (ooo0000 != null) {
            ooo0000.OooO0OO(this);
        }
    }
}
