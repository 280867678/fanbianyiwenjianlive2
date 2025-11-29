package com.google.android.exoplayer2.util;

import android.graphics.Path;
import androidx.appcompat.widget.SearchView;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;
import java.util.Collections;

/* loaded from: classes3.dex */
public class oO0O00 {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o(SearchView.IME_OPTION_NO_MICROPHONE, "c", "o", "fillEnabled", SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT, "hd");

    public static o0OOO00 OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        o0O0O0o0 o0o0o0o0 = null;
        String str = null;
        o0oO0O0o o0oo0o0o = null;
        int i = 1;
        boolean z = false;
        boolean z2 = false;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO00o);
            if (OooOOoo == 0) {
                str = oo0o0oo0.OooOOOO();
            } else if (OooOOoo == 1) {
                o0oo0o0o = oO0OOo0o.OooO0OO(oo0o0oo0, o000o0o0);
            } else if (OooOOoo == 2) {
                o0o0o0o0 = oO0OOo0o.OooO0oo(oo0o0oo0, o000o0o0);
            } else if (OooOOoo == 3) {
                z = oo0o0oo0.OooOO0();
            } else if (OooOOoo == 4) {
                i = oo0o0oo0.OooOOO0();
            } else if (OooOOoo != 5) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                z2 = oo0o0oo0.OooOO0();
            }
        }
        return new o0OOO00(str, z, i == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, o0oo0o0o, o0o0o0o0 == null ? new o0O0O0o0(Collections.singletonList(new C1706oO(100))) : o0o0o0o0, z2);
    }
}
