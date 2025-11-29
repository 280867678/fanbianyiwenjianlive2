package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import androidx.appcompat.widget.SearchView;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oOo000o0 {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o(SearchView.IME_OPTION_NO_MICROPHONE, TtmlNode.TAG_P, "s", SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT, "hd");

    public static o0OO0o OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        String str = null;
        o0O0oo00<PointF, PointF> o0o0oo00 = null;
        o0O0OOO0 o0o0ooo0 = null;
        o0O0oo0o o0o0oo0o = null;
        boolean z = false;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO00o);
            if (OooOOoo == 0) {
                str = oo0o0oo0.OooOOOO();
            } else if (OooOOoo == 1) {
                o0o0oo00 = oO0Oo0oo.OooO0O0(oo0o0oo0, o000o0o0);
            } else if (OooOOoo == 2) {
                o0o0ooo0 = oO0OOo0o.OooO(oo0o0oo0, o000o0o0);
            } else if (OooOOoo == 3) {
                o0o0oo0o = oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0);
            } else if (OooOOoo != 4) {
                oo0o0oo0.OooOo0();
            } else {
                z = oo0o0oo0.OooOO0();
            }
        }
        return new o0OO0o(str, o0o0oo00, o0o0ooo0, o0o0oo0o, z);
    }
}
