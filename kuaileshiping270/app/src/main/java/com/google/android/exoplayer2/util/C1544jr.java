package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import android.view.View;

/* renamed from: com.google.android.exoplayer2.util.jr */
/* loaded from: classes3.dex */
public class C1544jr implements AbstractC1508ir {
    public PointF OooO00o;
    public AbstractC1508ir OooO0O0;
    public boolean OooO0OO = true;

    @Override // com.google.android.exoplayer2.util.AbstractC1508ir
    public boolean OooO00o(View view) {
        AbstractC1508ir irVar = this.OooO0O0;
        if (irVar != null) {
            return irVar.OooO00o(view);
        }
        return animationInterpolatorC1650mr.OooO0O0(view, this.OooO00o);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1508ir
    public boolean OooO0O0(View view) {
        AbstractC1508ir irVar = this.OooO0O0;
        if (irVar != null) {
            return irVar.OooO0O0(view);
        }
        return animationInterpolatorC1650mr.OooO00o(view, this.OooO00o, this.OooO0OO);
    }
}
