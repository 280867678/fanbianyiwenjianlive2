package com.google.android.exoplayer2.util;

import androidx.collection.ArraySet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class o00O00 {
    public boolean OooO00o = false;
    public final Set<OooO00o> OooO0O0 = new ArraySet();
    public final Map<String, oO0o0000> OooO0OO = new HashMap();

    /* loaded from: classes3.dex */
    public interface OooO00o {
        void OooO00o(float f);
    }

    public void OooO00o(String str, float f) {
        if (this.OooO00o) {
            oO0o0000 oo0o0000 = this.OooO0OO.get(str);
            if (oo0o0000 == null) {
                oo0o0000 = new oO0o0000();
                this.OooO0OO.put(str, oo0o0000);
            }
            oo0o0000.OooO00o(f);
            if (str.equals("__container")) {
                for (OooO00o oooO00o : this.OooO0O0) {
                    oooO00o.OooO00o(f);
                }
            }
        }
    }

    public void OooO0O0(boolean z) {
        this.OooO00o = z;
    }
}
