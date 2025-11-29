package com.google.android.exoplayer2.util;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class o00O0 {
    public final List<o00OOO0> OooO00o = new ArrayList();

    public void OooO00o(o00OOO0 o00ooo0) {
        this.OooO00o.add(o00ooo0);
    }

    public void OooO0O0(Path path) {
        for (int size = this.OooO00o.size() - 1; size >= 0; size--) {
            oOo00o00.OooO0O0(path, this.OooO00o.get(size));
        }
    }
}
