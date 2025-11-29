package com.google.android.exoplayer2.util;

import androidx.appcompat.widget.SearchView;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oO0O00o0 {
    public static oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o(SearchView.IME_OPTION_NO_MICROPHONE, "ind", "ks", "hd");

    public static o0OOO0OO OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        int i = 0;
        String str = null;
        oo0OOoo oo0oooo = null;
        boolean z = false;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO00o);
            if (OooOOoo == 0) {
                str = oo0o0oo0.OooOOOO();
            } else if (OooOOoo == 1) {
                i = oo0o0oo0.OooOOO0();
            } else if (OooOOoo == 2) {
                oo0oooo = oO0OOo0o.OooOO0O(oo0o0oo0, o000o0o0);
            } else if (OooOOoo != 3) {
                oo0o0oo0.OooOo0();
            } else {
                z = oo0o0oo0.OooOO0();
            }
        }
        return new o0OOO0OO(str, i, oo0oooo, z);
    }
}
