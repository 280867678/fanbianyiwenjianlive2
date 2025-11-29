package com.google.android.exoplayer2.util;

import androidx.appcompat.widget.SearchView;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class oO0O00O {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o(SearchView.IME_OPTION_NO_MICROPHONE, "hd", "it");

    public static o0OOO0 OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        ArrayList arrayList = new ArrayList();
        String str = null;
        boolean z = false;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO00o);
            if (OooOOoo == 0) {
                str = oo0o0oo0.OooOOOO();
            } else if (OooOOoo == 1) {
                z = oo0o0oo0.OooOO0();
            } else if (OooOOoo != 2) {
                oo0o0oo0.OooOo0();
            } else {
                oo0o0oo0.OooO0O0();
                while (oo0o0oo0.OooO0oo()) {
                    oo0oO0 OooO00o2 = oO0O0OoO.OooO00o(oo0o0oo0, o000o0o0);
                    if (OooO00o2 != null) {
                        arrayList.add(OooO00o2);
                    }
                }
                oo0o0oo0.OooO0Oo();
            }
        }
        return new o0OOO0(str, arrayList, z);
    }
}
