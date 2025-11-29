package com.google.android.exoplayer2.util;

import androidx.versionedparcelable.ParcelUtils;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oO000OOo {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o(ParcelUtils.INNER_BUNDLE_KEY);
    public static final oO0O0Oo0.OooO00o OooO0O0 = oO0O0Oo0.OooO00o.OooO00o("fc", "sc", "sw", SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME);

    public static o0O0o0 OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        oo0o0oo0.OooO0OO();
        o0O0o0 o0o0o0 = null;
        while (oo0o0oo0.OooO0oo()) {
            if (oo0o0oo0.OooOOoo(OooO00o) != 0) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                o0o0o0 = OooO0O0(oo0o0oo0, o000o0o0);
            }
        }
        oo0o0oo0.OooO0o0();
        return o0o0o0 == null ? new o0O0o0(null, null, null, null) : o0o0o0;
    }

    public static o0O0o0 OooO0O0(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        oo0o0oo0.OooO0OO();
        o0oO0O0o o0oo0o0o = null;
        o0oO0O0o o0oo0o0o2 = null;
        o0O0oo0o o0o0oo0o = null;
        o0O0oo0o o0o0oo0o2 = null;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO0O0);
            if (OooOOoo == 0) {
                o0oo0o0o = oO0OOo0o.OooO0OO(oo0o0oo0, o000o0o0);
            } else if (OooOOoo == 1) {
                o0oo0o0o2 = oO0OOo0o.OooO0OO(oo0o0oo0, o000o0o0);
            } else if (OooOOoo == 2) {
                o0o0oo0o = oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0);
            } else if (OooOOoo != 3) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                o0o0oo0o2 = oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0);
            }
        }
        oo0o0oo0.OooO0o0();
        return new o0O0o0(o0oo0o0o, o0oo0o0o2, o0o0oo0o, o0o0oo0o2);
    }
}
