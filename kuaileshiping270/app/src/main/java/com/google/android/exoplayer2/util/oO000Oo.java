package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import androidx.appcompat.widget.SearchView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oO000Oo {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o(SearchView.IME_OPTION_NO_MICROPHONE, TtmlNode.TAG_P, "s", "hd", "d");

    public static o0OO000o OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0, int i) throws IOException {
        String str = null;
        boolean z = i == 3;
        o0O0oo00<PointF, PointF> o0o0oo00 = null;
        o0O0OOO0 o0o0ooo0 = null;
        boolean z2 = false;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO00o);
            if (OooOOoo == 0) {
                str = oo0o0oo0.OooOOOO();
            } else if (OooOOoo == 1) {
                o0o0oo00 = oO0Oo0oo.OooO0O0(oo0o0oo0, o000o0o0);
            } else if (OooOOoo == 2) {
                o0o0ooo0 = oO0OOo0o.OooO(oo0o0oo0, o000o0o0);
            } else if (OooOOoo == 3) {
                z2 = oo0o0oo0.OooOO0();
            } else if (OooOOoo != 4) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                z = oo0o0oo0.OooOOO0() == 3;
            }
        }
        return new o0OO000o(str, o0o0oo00, o0o0ooo0, z, z2);
    }
}
