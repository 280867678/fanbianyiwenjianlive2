package com.google.android.exoplayer2.util;

import android.graphics.PointF;

/* loaded from: classes3.dex */
public class o0OO000o implements oo0oO0 {
    public final String OooO00o;
    public final o0O0oo00<PointF, PointF> OooO0O0;
    public final o0O0OOO0 OooO0OO;
    public final boolean OooO0Oo;
    public final boolean OooO0o0;

    public o0OO000o(String str, o0O0oo00<PointF, PointF> o0o0oo00, o0O0OOO0 o0o0ooo0, boolean z, boolean z2) {
        this.OooO00o = str;
        this.OooO0O0 = o0o0oo00;
        this.OooO0OO = o0o0ooo0;
        this.OooO0Oo = z;
        this.OooO0o0 = z2;
    }

    @Override // com.google.android.exoplayer2.util.oo0oO0
    public o00O0O00 OooO00o(o000OO00 o000oo00, o0o0000 o0o0000Var) {
        return new o00O0OO0(o000oo00, o0o0000Var, this);
    }

    public String OooO0O0() {
        return this.OooO00o;
    }

    public o0O0oo00<PointF, PointF> OooO0OO() {
        return this.OooO0O0;
    }

    public o0O0OOO0 OooO0Oo() {
        return this.OooO0OO;
    }

    public boolean OooO0o() {
        return this.OooO0Oo;
    }

    public boolean OooO0o0() {
        return this.OooO0o0;
    }
}
