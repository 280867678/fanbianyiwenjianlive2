package com.google.android.exoplayer2.util;

import java.util.List;

/* loaded from: classes3.dex */
public class o0o0Oo extends o0O00o0<Integer> {
    public o0o0Oo(List<C1706oO<Integer>> list) {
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
            return ooo0o.OooO0OO(oO0oO000.OooO0OO(f, 0.0f, 1.0f), oOVar.OooO0O0.intValue(), oOVar.OooO0OO.intValue());
        }
        return num.intValue();
    }
}
