package com.google.android.exoplayer2.util;

import android.graphics.PointF;

/* loaded from: classes3.dex */
public class o0OO0o implements oo0oO0 {
    public final String OooO00o;
    public final o0O0oo00<PointF, PointF> OooO0O0;
    public final o0O0oo00<PointF, PointF> OooO0OO;
    public final o0O0oo0o OooO0Oo;
    public final boolean OooO0o0;

    public o0OO0o(String str, o0O0oo00<PointF, PointF> o0o0oo00, o0O0oo00<PointF, PointF> o0o0oo002, o0O0oo0o o0o0oo0o, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = o0o0oo00;
        this.OooO0OO = o0o0oo002;
        this.OooO0Oo = o0o0oo0o;
        this.OooO0o0 = z;
    }

    @Override // com.google.android.exoplayer2.util.oo0oO0
    public o00O0O00 OooO00o(o000OO00 o000oo00, o0o0000 o0o0000Var) {
        return new o00OO0OO(o000oo00, o0o0000Var, this);
    }

    public o0O0oo0o OooO0O0() {
        return this.OooO0Oo;
    }

    public String OooO0OO() {
        return this.OooO00o;
    }

    public o0O0oo00<PointF, PointF> OooO0Oo() {
        return this.OooO0O0;
    }

    public boolean OooO0o() {
        return this.OooO0o0;
    }

    public o0O0oo00<PointF, PointF> OooO0o0() {
        return this.OooO0OO;
    }

    public String toString() {
        return "RectangleShape{position=" + this.OooO0O0 + ", size=" + this.OooO0OO + '}';
    }
}
