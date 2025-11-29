package com.google.android.exoplayer2.util;

import java.util.List;

/* loaded from: classes3.dex */
public class o0oOO extends o0O00o0<Integer> {
    public o0oOO(List<C1706oO<Integer>> list) {
        super(list);
    }

    public int OooOOOo() {
        return OooOOo0(OooO0O0(), OooO0Oo());
    }

    /* renamed from: OooOOo */
    public Integer OooO(C1706oO<Integer> oOVar, float f) {
        return Integer.valueOf(OooOOo0(oOVar, f));
    }

    public int OooOOo0(C1706oO<Integer> oOVar, float f) {
        Integer num;
        if (oOVar.OooO0O0 == null || oOVar.OooO0OO == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        oOO0000<A> ooo0000 = this.OooO0o0;
        if (ooo0000 == 0 || (num = (Integer) ooo0000.OooO0O0(oOVar.OooO0oO, oOVar.OooO0oo.floatValue(), oOVar.OooO0O0, oOVar.OooO0OO, f, OooO0o0(), OooO0o())) == null) {
            return oO0oO000.OooOO0o(oOVar.OooO0oO(), oOVar.OooO0Oo(), f);
        }
        return num.intValue();
    }
}
