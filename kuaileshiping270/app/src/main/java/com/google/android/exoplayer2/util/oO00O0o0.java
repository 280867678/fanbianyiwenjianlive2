package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.o0O00O0o;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oO00O0o0 implements oO0O0O00<o0O00O0o> {
    public static final oO00O0o0 OooO00o = new oO00O0o0();
    public static final oO0O0Oo0.OooO00o OooO0O0 = oO0O0Oo0.OooO00o.OooO00o(SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME, "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of");

    /* renamed from: OooO0O0 */
    public o0O00O0o OooO00o(oO0O0Oo0 oo0o0oo0, float f) throws IOException {
        o0O00O0o.OooO00o oooO00o = o0O00O0o.OooO00o.CENTER;
        oo0o0oo0.OooO0OO();
        String str = null;
        o0O00O0o.OooO00o oooO00o2 = oooO00o;
        String str2 = null;
        float f2 = 0.0f;
        int i = 0;
        float f3 = 0.0f;
        float f4 = 0.0f;
        int i2 = 0;
        int i3 = 0;
        float f5 = 0.0f;
        boolean z = true;
        while (oo0o0oo0.OooO0oo()) {
            switch (oo0o0oo0.OooOOoo(OooO0O0)) {
                case 0:
                    str = oo0o0oo0.OooOOOO();
                    break;
                case 1:
                    str2 = oo0o0oo0.OooOOOO();
                    break;
                case 2:
                    f2 = (float) oo0o0oo0.OooOO0o();
                    break;
                case 3:
                    int OooOOO0 = oo0o0oo0.OooOOO0();
                    if (OooOOO0 <= o0O00O0o.OooO00o.CENTER.ordinal() && OooOOO0 >= 0) {
                        oooO00o2 = o0O00O0o.OooO00o.values()[OooOOO0];
                        break;
                    } else {
                        oooO00o2 = o0O00O0o.OooO00o.CENTER;
                        break;
                    }
                case 4:
                    i = oo0o0oo0.OooOOO0();
                    break;
                case 5:
                    f3 = (float) oo0o0oo0.OooOO0o();
                    break;
                case 6:
                    f4 = (float) oo0o0oo0.OooOO0o();
                    break;
                case 7:
                    i2 = oOOoOOO0.OooO0Oo(oo0o0oo0);
                    break;
                case 8:
                    i3 = oOOoOOO0.OooO0Oo(oo0o0oo0);
                    break;
                case 9:
                    f5 = (float) oo0o0oo0.OooOO0o();
                    break;
                case 10:
                    z = oo0o0oo0.OooOO0();
                    break;
                default:
                    oo0o0oo0.OooOo00();
                    oo0o0oo0.OooOo0();
                    break;
            }
        }
        oo0o0oo0.OooO0o0();
        return new o0O00O0o(str, str2, f2, oooO00o2, i, f3, f4, i2, i3, f5, z);
    }
}
