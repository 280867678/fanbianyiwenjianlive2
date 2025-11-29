package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oO00OOO {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o("fFamily", "fName", "fStyle", "ascent");

    public static o0O00O OooO00o(oO0O0Oo0 oo0o0oo0) throws IOException {
        oo0o0oo0.OooO0OO();
        String str = null;
        String str2 = null;
        String str3 = null;
        float f = 0.0f;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO00o);
            if (OooOOoo == 0) {
                str = oo0o0oo0.OooOOOO();
            } else if (OooOOoo == 1) {
                str2 = oo0o0oo0.OooOOOO();
            } else if (OooOOoo == 2) {
                str3 = oo0o0oo0.OooOOOO();
            } else if (OooOOoo != 3) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                f = (float) oo0o0oo0.OooOO0o();
            }
        }
        oo0o0oo0.OooO0o0();
        return new o0O00O(str, str2, str3, f);
    }
}
