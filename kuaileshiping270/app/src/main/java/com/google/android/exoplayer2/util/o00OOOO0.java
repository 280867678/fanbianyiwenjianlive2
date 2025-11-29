package com.google.android.exoplayer2.util;

import android.graphics.Color;
import android.graphics.Paint;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.o00OOO0O;

/* loaded from: classes3.dex */
public class o00OOOO0 implements o00OOO0O.OooO0O0 {
    public final o00OOO0O.OooO0O0 OooO00o;
    public final o00OOO0O<Integer, Integer> OooO0O0;
    public final o00OOO0O<Float, Float> OooO0OO;
    public final o00OOO0O<Float, Float> OooO0Oo;
    public final o00OOO0O<Float, Float> OooO0o;
    public final o00OOO0O<Float, Float> OooO0o0;
    public boolean OooO0oO = true;

    /* loaded from: classes3.dex */
    public class OooO00o extends oOO0000<Float> {
        public final /* synthetic */ oOO0000 OooO0OO;

        public OooO00o(o00OOOO0 o00oooo0, oOO0000 ooo0000) {
            this.OooO0OO = ooo0000;
        }

        @Nullable
        /* renamed from: OooO0Oo */
        public Float OooO00o(oOO00000<Float> ooo00000) {
            Float f = (Float) this.OooO0OO.OooO00o(ooo00000);
            if (f == null) {
                return null;
            }
            return Float.valueOf(f.floatValue() * 2.55f);
        }
    }

    public o00OOOO0(o00OOO0O.OooO0O0 oooO0O0, o0o0000 o0o0000Var, oO00O0o oo00o0o) {
        this.OooO00o = oooO0O0;
        o00OOO0O<Integer, Integer> OooO00o2 = oo00o0o.OooO00o().OooO00o();
        this.OooO0O0 = OooO00o2;
        OooO00o2.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooO0O0);
        o00OOO0O<Float, Float> OooO00o3 = oo00o0o.OooO0Oo().OooO00o();
        this.OooO0OO = OooO00o3;
        OooO00o3.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooO0OO);
        o00OOO0O<Float, Float> OooO00o4 = oo00o0o.OooO0O0().OooO00o();
        this.OooO0Oo = OooO00o4;
        OooO00o4.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooO0Oo);
        o00OOO0O<Float, Float> OooO00o5 = oo00o0o.OooO0OO().OooO00o();
        this.OooO0o0 = OooO00o5;
        OooO00o5.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooO0o0);
        o00OOO0O<Float, Float> OooO00o6 = oo00o0o.OooO0o0().OooO00o();
        this.OooO0o = OooO00o6;
        OooO00o6.OooO00o(this);
        o0o0000Var.OooO0o0(this.OooO0o);
    }

    @Override // com.google.android.exoplayer2.util.o00OOO0O.OooO0O0
    public void OooO00o() {
        this.OooO0oO = true;
        this.OooO00o.OooO00o();
    }

    public void OooO0O0(Paint paint) {
        if (this.OooO0oO) {
            this.OooO0oO = false;
            double floatValue = this.OooO0Oo.OooO0oo().floatValue() * 0.017453292519943295d;
            float floatValue2 = this.OooO0o0.OooO0oo().floatValue();
            float sin = ((float) Math.sin(floatValue)) * floatValue2;
            float cos = ((float) Math.cos(floatValue + 3.141592653589793d)) * floatValue2;
            int intValue = this.OooO0O0.OooO0oo().intValue();
            paint.setShadowLayer(this.OooO0o.OooO0oo().floatValue(), sin, cos, Color.argb(Math.round(this.OooO0OO.OooO0oo().floatValue()), Color.red(intValue), Color.green(intValue), Color.blue(intValue)));
        }
    }

    public void OooO0OO(@Nullable oOO0000<Integer> ooo0000) {
        this.OooO0O0.OooOOO(ooo0000);
    }

    public void OooO0Oo(@Nullable oOO0000<Float> ooo0000) {
        this.OooO0Oo.OooOOO(ooo0000);
    }

    public void OooO0o(@Nullable oOO0000<Float> ooo0000) {
        if (ooo0000 == null) {
            this.OooO0OO.OooOOO(null);
        } else {
            this.OooO0OO.OooOOO(new OooO00o(this, ooo0000));
        }
    }

    public void OooO0o0(@Nullable oOO0000<Float> ooo0000) {
        this.OooO0o0.OooOOO(ooo0000);
    }

    public void OooO0oO(@Nullable oOO0000<Float> ooo0000) {
        this.OooO0o.OooOOO(ooo0000);
    }
}
