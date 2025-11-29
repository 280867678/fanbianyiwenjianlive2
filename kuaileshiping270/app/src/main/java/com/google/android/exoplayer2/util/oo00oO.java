package com.google.android.exoplayer2.util;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class oo00oO {
    public final List<o00OOO0O<o0OO, Path>> OooO00o;
    public final List<o00OOO0O<Integer, Integer>> OooO0O0;
    public final List<o0OO0O0> OooO0OO;

    public oo00oO(List<o0OO0O0> list) {
        this.OooO0OO = list;
        this.OooO00o = new ArrayList(list.size());
        this.OooO0O0 = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.OooO00o.add(list.get(i).OooO0O0().OooO00o());
            this.OooO0O0.add(list.get(i).OooO0OO().OooO00o());
        }
    }

    public List<o00OOO0O<o0OO, Path>> OooO00o() {
        return this.OooO00o;
    }

    public List<o0OO0O0> OooO0O0() {
        return this.OooO0OO;
    }

    public List<o00OOO0O<Integer, Integer>> OooO0OO() {
        return this.OooO0O0;
    }
}
