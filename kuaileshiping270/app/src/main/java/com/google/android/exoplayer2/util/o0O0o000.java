package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import java.util.List;

/* loaded from: classes3.dex */
public class o0O0o000 implements o0O0oo00<PointF, PointF> {
    public final o0O0oo0o OooO00o;
    public final o0O0oo0o OooO0O0;

    public o0O0o000(o0O0oo0o o0o0oo0o, o0O0oo0o o0o0oo0o2) {
        this.OooO00o = o0o0oo0o;
        this.OooO0O0 = o0o0oo0o2;
    }

    @Override // com.google.android.exoplayer2.util.o0O0oo00
    public o00OOO0O<PointF, PointF> OooO00o() {
        return new o0O000(this.OooO00o.OooO00o(), this.OooO0O0.OooO00o());
    }

    @Override // com.google.android.exoplayer2.util.o0O0oo00
    public List<C1706oO<PointF>> OooO0O0() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.google.android.exoplayer2.util.o0O0oo00
    public boolean OooO0OO() {
        return this.OooO00o.OooO0OO() && this.OooO0O0.OooO0OO();
    }
}
