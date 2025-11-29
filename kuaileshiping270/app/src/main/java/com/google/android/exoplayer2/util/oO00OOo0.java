package com.google.android.exoplayer2.util;

import android.graphics.Path;
import androidx.appcompat.widget.SearchView;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;
import java.util.Collections;

/* loaded from: classes3.dex */
public class oO00OOo0 {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o(SearchView.IME_OPTION_NO_MICROPHONE, "g", "o", SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME, "s", "e", SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT, "hd");
    public static final oO0O0Oo0.OooO00o OooO0O0 = oO0O0Oo0.OooO00o.OooO00o(TtmlNode.TAG_P, "k");

    public static o0OO00OO OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        o0O0O0o0 o0o0o0o0 = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String str = null;
        o0OO0 o0oo0 = null;
        o0O0O0Oo o0o0o0oo = null;
        o0O0OOO0 o0o0ooo0 = null;
        o0O0OOO0 o0o0ooo02 = null;
        boolean z = false;
        while (oo0o0oo0.OooO0oo()) {
            switch (oo0o0oo0.OooOOoo(OooO00o)) {
                case 0:
                    str = oo0o0oo0.OooOOOO();
                    break;
                case 1:
                    int i = -1;
                    oo0o0oo0.OooO0OO();
                    while (oo0o0oo0.OooO0oo()) {
                        int OooOOoo = oo0o0oo0.OooOOoo(OooO0O0);
                        if (OooOOoo == 0) {
                            i = oo0o0oo0.OooOOO0();
                        } else if (OooOOoo != 1) {
                            oo0o0oo0.OooOo00();
                            oo0o0oo0.OooOo0();
                        } else {
                            o0o0o0oo = oO0OOo0o.OooO0oO(oo0o0oo0, o000o0o0, i);
                        }
                    }
                    oo0o0oo0.OooO0o0();
                    break;
                case 2:
                    o0o0o0o0 = oO0OOo0o.OooO0oo(oo0o0oo0, o000o0o0);
                    break;
                case 3:
                    o0oo0 = oo0o0oo0.OooOOO0() == 1 ? o0OO0.LINEAR : o0OO0.RADIAL;
                    break;
                case 4:
                    o0o0ooo0 = oO0OOo0o.OooO(oo0o0oo0, o000o0o0);
                    break;
                case 5:
                    o0o0ooo02 = oO0OOo0o.OooO(oo0o0oo0, o000o0o0);
                    break;
                case 6:
                    fillType = oo0o0oo0.OooOOO0() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    z = oo0o0oo0.OooOO0();
                    break;
                default:
                    oo0o0oo0.OooOo00();
                    oo0o0oo0.OooOo0();
                    break;
            }
        }
        return new o0OO00OO(str, o0oo0, fillType, o0o0o0oo, o0o0o0o0 == null ? new o0O0O0o0(Collections.singletonList(new C1706oO(100))) : o0o0o0o0, o0o0ooo0, o0o0ooo02, null, null, z);
    }
}
