package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oOo000Oo implements oO0O0O00<PointF> {
    public static final oOo000Oo OooO00o = new oOo000Oo();

    /* renamed from: OooO0O0 */
    public PointF OooO00o(oO0O0Oo0 oo0o0oo0, float f) throws IOException {
        oO0O0Oo0.OooO0O0 OooOOo0 = oo0o0oo0.OooOOo0();
        if (OooOOo0 == oO0O0Oo0.OooO0O0.BEGIN_ARRAY) {
            return oOOoOOO0.OooO0o0(oo0o0oo0, f);
        }
        if (OooOOo0 == oO0O0Oo0.OooO0O0.BEGIN_OBJECT) {
            return oOOoOOO0.OooO0o0(oo0o0oo0, f);
        }
        if (OooOOo0 == oO0O0Oo0.OooO0O0.NUMBER) {
            PointF pointF = new PointF(((float) oo0o0oo0.OooOO0o()) * f, ((float) oo0o0oo0.OooOO0o()) * f);
            while (oo0o0oo0.OooO0oo()) {
                oo0o0oo0.OooOo0();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + OooOOo0);
    }
}
