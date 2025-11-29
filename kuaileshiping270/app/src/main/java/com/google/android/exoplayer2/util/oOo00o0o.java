package com.google.android.exoplayer2.util;

import androidx.appcompat.widget.SearchView;
import com.google.android.exoplayer2.util.o0OOooO0;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oOo00o0o {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o(SearchView.IME_OPTION_NO_MICROPHONE, "mm", "hd");

    public static o0OOooO0 OooO00o(oO0O0Oo0 oo0o0oo0) throws IOException {
        String str = null;
        o0OOooO0.OooO00o oooO00o = null;
        boolean z = false;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO00o);
            if (OooOOoo == 0) {
                str = oo0o0oo0.OooOOOO();
            } else if (OooOOoo == 1) {
                oooO00o = o0OOooO0.OooO00o.OooO00o(oo0o0oo0.OooOOO0());
            } else if (OooOOoo != 2) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                z = oo0o0oo0.OooOO0();
            }
        }
        return new o0OOooO0(str, oooO00o, z);
    }
}
