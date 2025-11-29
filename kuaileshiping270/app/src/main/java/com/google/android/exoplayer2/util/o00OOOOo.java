package com.google.android.exoplayer2.util;

import java.util.List;

/* loaded from: classes3.dex */
public class o00OOOOo extends o0O00o0<Float> {
    public o00OOOOo(List<C1706oO<Float>> list) {
        super(list);
    }

    public float OooOOOo() {
        return OooOOo0(OooO0O0(), OooO0Oo());
    }

    /* renamed from: OooOOo */
    public Float OooO(C1706oO<Float> oOVar, float f) {
        return Float.valueOf(OooOOo0(oOVar, f));
    }

    public float OooOOo0(C1706oO<Float> oOVar, float f) {
        Float f2;
        if (oOVar.OooO0O0 == null || oOVar.OooO0OO == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        oOO0000<A> ooo0000 = this.OooO0o0;
        if (ooo0000 == 0 || (f2 = (Float) ooo0000.OooO0O0(oOVar.OooO0oO, oOVar.OooO0oo.floatValue(), oOVar.OooO0O0, oOVar.OooO0OO, f, OooO0o0(), OooO0o())) == null) {
            return oO0oO000.OooOO0O(oOVar.OooO0o(), oOVar.OooO0OO(), f);
        }
        return f2.floatValue();
    }
}
