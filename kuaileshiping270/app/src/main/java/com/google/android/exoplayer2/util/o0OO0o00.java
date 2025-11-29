package com.google.android.exoplayer2.util;

import android.graphics.PointF;

/* loaded from: classes3.dex */
public class o0OO0o00 implements oo0oO0 {
    public final o0O0oo0o OooO;
    public final String OooO00o;
    public final OooO00o OooO0O0;
    public final o0O0oo0o OooO0OO;
    public final o0O0oo00<PointF, PointF> OooO0Oo;
    public final o0O0oo0o OooO0o;
    public final o0O0oo0o OooO0o0;
    public final o0O0oo0o OooO0oO;
    public final o0O0oo0o OooO0oo;
    public final boolean OooOO0;

    /* loaded from: classes3.dex */
    public enum OooO00o {
        STAR(1),
        POLYGON(2);
        
        public final int OooO0Oo;

        OooO00o(int i) {
            this.OooO0Oo = i;
        }

        public static OooO00o OooO00o(int i) {
            OooO00o[] values;
            for (OooO00o oooO00o : values()) {
                if (oooO00o.OooO0Oo == i) {
                    return oooO00o;
                }
            }
            return null;
        }
    }

    public o0OO0o00(String str, OooO00o oooO00o, o0O0oo0o o0o0oo0o, o0O0oo00<PointF, PointF> o0o0oo00, o0O0oo0o o0o0oo0o2, o0O0oo0o o0o0oo0o3, o0O0oo0o o0o0oo0o4, o0O0oo0o o0o0oo0o5, o0O0oo0o o0o0oo0o6, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = oooO00o;
        this.OooO0OO = o0o0oo0o;
        this.OooO0Oo = o0o0oo00;
        this.OooO0o0 = o0o0oo0o2;
        this.OooO0o = o0o0oo0o3;
        this.OooO0oO = o0o0oo0o4;
        this.OooO0oo = o0o0oo0o5;
        this.OooO = o0o0oo0o6;
        this.OooOO0 = z;
    }

    public o0O0oo0o OooO() {
        return this.OooO0o0;
    }

    @Override // com.google.android.exoplayer2.util.oo0oO0
    public o00O0O00 OooO00o(o000OO00 o000oo00, o0o0000 o0o0000Var) {
        return new o00OO0O0(o000oo00, o0o0000Var, this);
    }

    public o0O0oo0o OooO0O0() {
        return this.OooO0o;
    }

    public o0O0oo0o OooO0OO() {
        return this.OooO0oo;
    }

    public String OooO0Oo() {
        return this.OooO00o;
    }

    public o0O0oo0o OooO0o() {
        return this.OooO;
    }

    public o0O0oo0o OooO0o0() {
        return this.OooO0oO;
    }

    public o0O0oo0o OooO0oO() {
        return this.OooO0OO;
    }

    public o0O0oo00<PointF, PointF> OooO0oo() {
        return this.OooO0Oo;
    }

    public OooO00o OooOO0() {
        return this.OooO0O0;
    }

    public boolean OooOO0O() {
        return this.OooOO0;
    }
}
