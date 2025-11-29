package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class oO0Oo0oo {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o("k", "x", "y");

    public static o0O0OO0 OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.BEGIN_ARRAY) {
            oo0o0oo0.OooO0O0();
            while (oo0o0oo0.OooO0oo()) {
                arrayList.add(oOo00ooO.OooO00o(oo0o0oo0, o000o0o0));
            }
            oo0o0oo0.OooO0Oo();
            oO00o00.OooO0O0(arrayList);
        } else {
            arrayList.add(new C1706oO(oOOoOOO0.OooO0o0(oo0o0oo0, oOo00o00.OooO0o0())));
        }
        return new o0O0OO0(arrayList);
    }

    public static o0O0oo00<PointF, PointF> OooO0O0(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        oo0o0oo0.OooO0OO();
        o0O0OO0 o0o0oo0 = null;
        o0O0oo0o o0o0oo0o = null;
        o0O0oo0o o0o0oo0o2 = null;
        boolean z = false;
        while (oo0o0oo0.OooOOo0() != oO0O0Oo0.OooO0O0.END_OBJECT) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO00o);
            if (OooOOoo == 0) {
                o0o0oo0 = OooO00o(oo0o0oo0, o000o0o0);
            } else if (OooOOoo != 1) {
                if (OooOOoo != 2) {
                    oo0o0oo0.OooOo00();
                    oo0o0oo0.OooOo0();
                } else if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.STRING) {
                    oo0o0oo0.OooOo0();
                    z = true;
                } else {
                    o0o0oo0o2 = oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0);
                }
            } else if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.STRING) {
                oo0o0oo0.OooOo0();
                z = true;
            } else {
                o0o0oo0o = oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0);
            }
        }
        oo0o0oo0.OooO0o0();
        if (z) {
            o000o0o0.OooO00o("Lottie doesn't support expressions.");
        }
        return o0o0oo0 != null ? o0o0oo0 : new o0O0o000(o0o0oo0o, o0o0oo0o2);
    }
}
