package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class oO00OO0O {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o("ch", "size", "w", "style", "fFamily", "data");
    public static final oO0O0Oo0.OooO00o OooO0O0 = oO0O0Oo0.OooO00o.OooO00o("shapes");

    public static o0O00OO OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        ArrayList arrayList = new ArrayList();
        oo0o0oo0.OooO0OO();
        String str = null;
        double d = 0.0d;
        String str2 = null;
        double d2 = 0.0d;
        char c = 0;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO00o);
            if (OooOOoo == 0) {
                c = oo0o0oo0.OooOOOO().charAt(0);
            } else if (OooOOoo == 1) {
                d = oo0o0oo0.OooOO0o();
            } else if (OooOOoo == 2) {
                d2 = oo0o0oo0.OooOO0o();
            } else if (OooOOoo == 3) {
                str = oo0o0oo0.OooOOOO();
            } else if (OooOOoo == 4) {
                str2 = oo0o0oo0.OooOOOO();
            } else if (OooOOoo != 5) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                oo0o0oo0.OooO0OO();
                while (oo0o0oo0.OooO0oo()) {
                    if (oo0o0oo0.OooOOoo(OooO0O0) != 0) {
                        oo0o0oo0.OooOo00();
                        oo0o0oo0.OooOo0();
                    } else {
                        oo0o0oo0.OooO0O0();
                        while (oo0o0oo0.OooO0oo()) {
                            arrayList.add((o0OOO0) oO0O0OoO.OooO00o(oo0o0oo0, o000o0o0));
                        }
                        oo0o0oo0.OooO0Oo();
                    }
                }
                oo0o0oo0.OooO0o0();
            }
        }
        oo0o0oo0.OooO0o0();
        return new o0O00OO(arrayList, c, d, d2, str, str2);
    }
}
