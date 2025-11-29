package com.google.android.exoplayer2.util;

import android.graphics.Color;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oO000o00 implements oO0O0O00<Integer> {
    public static final oO000o00 OooO00o = new oO000o00();

    /* renamed from: OooO0O0 */
    public Integer OooO00o(oO0O0Oo0 oo0o0oo0, float f) throws IOException {
        boolean z = oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.BEGIN_ARRAY;
        if (z) {
            oo0o0oo0.OooO0O0();
        }
        double OooOO0o = oo0o0oo0.OooOO0o();
        double OooOO0o2 = oo0o0oo0.OooOO0o();
        double OooOO0o3 = oo0o0oo0.OooOO0o();
        double OooOO0o4 = oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.NUMBER ? oo0o0oo0.OooOO0o() : 1.0d;
        if (z) {
            oo0o0oo0.OooO0Oo();
        }
        if (OooOO0o <= 1.0d && OooOO0o2 <= 1.0d && OooOO0o3 <= 1.0d) {
            OooOO0o *= 255.0d;
            OooOO0o2 *= 255.0d;
            OooOO0o3 *= 255.0d;
            if (OooOO0o4 <= 1.0d) {
                OooOO0o4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) OooOO0o4, (int) OooOO0o, (int) OooOO0o2, (int) OooOO0o3));
    }
}
