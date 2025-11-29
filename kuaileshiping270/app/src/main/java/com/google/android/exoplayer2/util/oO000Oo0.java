package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oO000Oo0 {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o("ef");
    public static final oO0O0Oo0.OooO00o OooO0O0 = oO0O0Oo0.OooO00o.OooO00o("ty", WebvttCueParser.TAG_VOICE);

    @Nullable
    public static o0OO000 OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        oo0o0oo0.OooO0OO();
        o0OO000 o0oo000 = null;
        while (true) {
            boolean z = false;
            while (oo0o0oo0.OooO0oo()) {
                int OooOOoo = oo0o0oo0.OooOOoo(OooO0O0);
                if (OooOOoo != 0) {
                    if (OooOOoo != 1) {
                        oo0o0oo0.OooOo00();
                        oo0o0oo0.OooOo0();
                    } else if (z) {
                        o0oo000 = new o0OO000(oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0));
                    } else {
                        oo0o0oo0.OooOo0();
                    }
                } else if (oo0o0oo0.OooOOO0() == 0) {
                    z = true;
                }
            }
            oo0o0oo0.OooO0o0();
            return o0oo000;
        }
    }

    @Nullable
    public static o0OO000 OooO0O0(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        o0OO000 o0oo000 = null;
        while (oo0o0oo0.OooO0oo()) {
            if (oo0o0oo0.OooOOoo(OooO00o) != 0) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                oo0o0oo0.OooO0O0();
                while (oo0o0oo0.OooO0oo()) {
                    o0OO000 OooO00o2 = OooO00o(oo0o0oo0, o000o0o0);
                    if (OooO00o2 != null) {
                        o0oo000 = OooO00o2;
                    }
                }
                oo0o0oo0.OooO0Oo();
            }
        }
        return o0oo000;
    }
}
