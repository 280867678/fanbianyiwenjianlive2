package com.google.android.exoplayer2.util;

import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.PaintCompat;
import com.google.android.exoplayer2.util.o0OOOO0o;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oO0O0 {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o("s", "e", "o", SearchView.IME_OPTION_NO_MICROPHONE, PaintCompat.EM_STRING, "hd");

    public static o0OOOO0o OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        String str = null;
        o0OOOO0o.OooO00o oooO00o = null;
        o0O0oo0o o0o0oo0o = null;
        o0O0oo0o o0o0oo0o2 = null;
        o0O0oo0o o0o0oo0o3 = null;
        boolean z = false;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO00o);
            if (OooOOoo == 0) {
                o0o0oo0o = oO0OOo0o.OooO0o(oo0o0oo0, o000o0o0, false);
            } else if (OooOOoo == 1) {
                o0o0oo0o2 = oO0OOo0o.OooO0o(oo0o0oo0, o000o0o0, false);
            } else if (OooOOoo == 2) {
                o0o0oo0o3 = oO0OOo0o.OooO0o(oo0o0oo0, o000o0o0, false);
            } else if (OooOOoo == 3) {
                str = oo0o0oo0.OooOOOO();
            } else if (OooOOoo == 4) {
                oooO00o = o0OOOO0o.OooO00o.OooO00o(oo0o0oo0.OooOOO0());
            } else if (OooOOoo != 5) {
                oo0o0oo0.OooOo0();
            } else {
                z = oo0o0oo0.OooOO0();
            }
        }
        return new o0OOOO0o(str, oooO00o, o0o0oo0o, o0o0oo0o2, o0o0oo0o3, z);
    }
}
