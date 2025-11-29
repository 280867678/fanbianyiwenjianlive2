package com.google.android.exoplayer2.util;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class o0O<V, O> implements o0O0oo00<V, O> {
    public final List<C1706oO<V>> OooO00o;

    public o0O(List<C1706oO<V>> list) {
        this.OooO00o = list;
    }

    @Override // com.google.android.exoplayer2.util.o0O0oo00
    public List<C1706oO<V>> OooO0O0() {
        return this.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.o0O0oo00
    public boolean OooO0OO() {
        return this.OooO00o.isEmpty() || (this.OooO00o.size() == 1 && this.OooO00o.get(0).OooO0oo());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.OooO00o.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.OooO00o.toArray()));
        }
        return sb.toString();
    }
}
