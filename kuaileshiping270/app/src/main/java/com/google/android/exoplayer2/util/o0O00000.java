package com.google.android.exoplayer2.util;

import java.util.List;

/* loaded from: classes3.dex */
public class o0O00000 extends o0O00o0<oOO000> {
    public final oOO000 OooO = new oOO000();

    public o0O00000(List<C1706oO<oOO000>> list) {
        super(list);
    }

    /* renamed from: OooOOOo */
    public oOO000 OooO(C1706oO<oOO000> oOVar, float f) {
        oOO000 ooo000;
        oOO000 ooo0002;
        oOO000 ooo0003 = oOVar.OooO0O0;
        if (ooo0003 == null || (ooo000 = oOVar.OooO0OO) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        oOO000 ooo0004 = ooo0003;
        oOO000 ooo0005 = ooo000;
        oOO0000<A> ooo0000 = this.OooO0o0;
        if (ooo0000 != 0 && (ooo0002 = (oOO000) ooo0000.OooO0O0(oOVar.OooO0oO, oOVar.OooO0oo.floatValue(), ooo0004, ooo0005, f, OooO0o0(), OooO0o())) != null) {
            return ooo0002;
        }
        this.OooO.OooO0Oo(oO0oO000.OooOO0O(ooo0004.OooO0O0(), ooo0005.OooO0O0(), f), oO0oO000.OooOO0O(ooo0004.OooO0OO(), ooo0005.OooO0OO(), f));
        return this.OooO;
    }
}
