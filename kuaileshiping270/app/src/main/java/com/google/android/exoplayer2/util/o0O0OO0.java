package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes3.dex */
public class o0O0OO0 implements o0O0oo00<PointF, PointF> {
    public final List<C1706oO<PointF>> OooO00o;

    public o0O0OO0(List<C1706oO<PointF>> list) {
        this.OooO00o = list;
    }

    @Override // com.google.android.exoplayer2.util.o0O0oo00
    public o00OOO0O<PointF, PointF> OooO00o() {
        if (this.OooO00o.get(0).OooO0oo()) {
            return new C1696o0(this.OooO00o);
        }
        return new o0O0o(this.OooO00o);
    }

    @Override // com.google.android.exoplayer2.util.o0O0oo00
    public List<C1706oO<PointF>> OooO0O0() {
        return this.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.o0O0oo00
    public boolean OooO0OO() {
        return this.OooO00o.size() == 1 && this.OooO00o.get(0).OooO0oo();
    }
}
