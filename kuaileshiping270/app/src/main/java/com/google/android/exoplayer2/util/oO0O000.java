package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;

/* loaded from: classes3.dex */
public class oO0O000 implements oO0O0O00<oOO000> {
    public static final oO0O000 OooO00o = new oO0O000();

    /* renamed from: OooO0O0 */
    public oOO000 OooO00o(oO0O0Oo0 oo0o0oo0, float f) throws IOException {
        boolean z = oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.BEGIN_ARRAY;
        if (z) {
            oo0o0oo0.OooO0O0();
        }
        float OooOO0o = (float) oo0o0oo0.OooOO0o();
        float OooOO0o2 = (float) oo0o0oo0.OooOO0o();
        while (oo0o0oo0.OooO0oo()) {
            oo0o0oo0.OooOo0();
        }
        if (z) {
            oo0o0oo0.OooO0Oo();
        }
        return new oOO000((OooOO0o / 100.0f) * f, (OooOO0o2 / 100.0f) * f);
    }
}
