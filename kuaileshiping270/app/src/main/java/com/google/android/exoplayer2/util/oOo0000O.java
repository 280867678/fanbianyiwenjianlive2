package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import androidx.appcompat.widget.SearchView;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.o0OO0o00;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oOo0000O {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o(SearchView.IME_OPTION_NO_MICROPHONE, "sy", "pt", TtmlNode.TAG_P, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT, "or", "os", "ir", "is", "hd");

    public static o0OO0o00 OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        String str = null;
        o0OO0o00.OooO00o oooO00o = null;
        o0O0oo0o o0o0oo0o = null;
        o0O0oo00<PointF, PointF> o0o0oo00 = null;
        o0O0oo0o o0o0oo0o2 = null;
        o0O0oo0o o0o0oo0o3 = null;
        o0O0oo0o o0o0oo0o4 = null;
        o0O0oo0o o0o0oo0o5 = null;
        o0O0oo0o o0o0oo0o6 = null;
        boolean z = false;
        while (oo0o0oo0.OooO0oo()) {
            switch (oo0o0oo0.OooOOoo(OooO00o)) {
                case 0:
                    str = oo0o0oo0.OooOOOO();
                    break;
                case 1:
                    oooO00o = o0OO0o00.OooO00o.OooO00o(oo0o0oo0.OooOOO0());
                    break;
                case 2:
                    o0o0oo0o = oO0OOo0o.OooO0o(oo0o0oo0, o000o0o0, false);
                    break;
                case 3:
                    o0o0oo00 = oO0Oo0oo.OooO0O0(oo0o0oo0, o000o0o0);
                    break;
                case 4:
                    o0o0oo0o2 = oO0OOo0o.OooO0o(oo0o0oo0, o000o0o0, false);
                    break;
                case 5:
                    o0o0oo0o4 = oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0);
                    break;
                case 6:
                    o0o0oo0o6 = oO0OOo0o.OooO0o(oo0o0oo0, o000o0o0, false);
                    break;
                case 7:
                    o0o0oo0o3 = oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0);
                    break;
                case 8:
                    o0o0oo0o5 = oO0OOo0o.OooO0o(oo0o0oo0, o000o0o0, false);
                    break;
                case 9:
                    z = oo0o0oo0.OooOO0();
                    break;
                default:
                    oo0o0oo0.OooOo00();
                    oo0o0oo0.OooOo0();
                    break;
            }
        }
        return new o0OO0o00(str, oooO00o, o0o0oo0o, o0o0oo00, o0o0oo0o2, o0o0oo0o3, o0o0oo0o4, o0o0oo0o5, o0o0oo0o6, z);
    }
}
