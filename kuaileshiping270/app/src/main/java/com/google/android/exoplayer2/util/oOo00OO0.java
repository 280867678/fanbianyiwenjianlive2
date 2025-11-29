package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oOo00OO0 {
    public static final oO0O0Oo0.OooO00o OooO0o = oO0O0Oo0.OooO00o.OooO00o("ef");
    public static final oO0O0Oo0.OooO00o OooO0oO = oO0O0Oo0.OooO00o.OooO00o(SearchView.IME_OPTION_NO_MICROPHONE, WebvttCueParser.TAG_VOICE);
    public o0oO0O0o OooO00o;
    public o0O0oo0o OooO0O0;
    public o0O0oo0o OooO0OO;
    public o0O0oo0o OooO0Oo;
    public o0O0oo0o OooO0o0;

    public final void OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        oo0o0oo0.OooO0OO();
        String str = "";
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO0oO);
            if (OooOOoo == 0) {
                str = oo0o0oo0.OooOOOO();
            } else if (OooOOoo != 1) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                char c = 65535;
                switch (str.hashCode()) {
                    case 353103893:
                        if (str.equals("Distance")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 397447147:
                        if (str.equals("Opacity")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1041377119:
                        if (str.equals("Direction")) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1379387491:
                        if (str.equals("Shadow Color")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 1383710113:
                        if (str.equals("Softness")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                if (c == 0) {
                    this.OooO00o = oO0OOo0o.OooO0OO(oo0o0oo0, o000o0o0);
                } else if (c == 1) {
                    this.OooO0O0 = oO0OOo0o.OooO0o(oo0o0oo0, o000o0o0, false);
                } else if (c == 2) {
                    this.OooO0OO = oO0OOo0o.OooO0o(oo0o0oo0, o000o0o0, false);
                } else if (c == 3) {
                    this.OooO0Oo = oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0);
                } else if (c != 4) {
                    oo0o0oo0.OooOo0();
                } else {
                    this.OooO0o0 = oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0);
                }
            }
        }
        oo0o0oo0.OooO0o0();
    }

    @Nullable
    public oO00O0o OooO0O0(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        o0O0oo0o o0o0oo0o;
        o0O0oo0o o0o0oo0o2;
        o0O0oo0o o0o0oo0o3;
        o0O0oo0o o0o0oo0o4;
        while (oo0o0oo0.OooO0oo()) {
            if (oo0o0oo0.OooOOoo(OooO0o) != 0) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                oo0o0oo0.OooO0O0();
                while (oo0o0oo0.OooO0oo()) {
                    OooO00o(oo0o0oo0, o000o0o0);
                }
                oo0o0oo0.OooO0Oo();
            }
        }
        o0oO0O0o o0oo0o0o = this.OooO00o;
        if (o0oo0o0o == null || (o0o0oo0o = this.OooO0O0) == null || (o0o0oo0o2 = this.OooO0OO) == null || (o0o0oo0o3 = this.OooO0Oo) == null || (o0o0oo0o4 = this.OooO0o0) == null) {
            return null;
        }
        return new oO00O0o(o0oo0o0o, o0o0oo0o, o0o0oo0o2, o0o0oo0o3, o0o0oo0o4);
    }
}
