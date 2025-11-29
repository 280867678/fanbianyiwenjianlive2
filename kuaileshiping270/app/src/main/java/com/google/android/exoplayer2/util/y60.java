package com.google.android.exoplayer2.util;

import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes5.dex */
public final class y60 {
    public final Set<d60> OooO00o = new LinkedHashSet();

    public synchronized void OooO00o(d60 d60Var) {
        this.OooO00o.remove(d60Var);
    }

    public synchronized void OooO0O0(d60 d60Var) {
        this.OooO00o.add(d60Var);
    }

    public synchronized boolean OooO0OO(d60 d60Var) {
        return this.OooO00o.contains(d60Var);
    }
}
