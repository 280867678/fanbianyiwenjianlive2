package com.google.android.exoplayer2.util;

/* loaded from: classes3.dex */
public class o0OOO0OO implements oo0oO0 {
    public final String OooO00o;
    public final int OooO0O0;
    public final oo0OOoo OooO0OO;
    public final boolean OooO0Oo;

    public o0OOO0OO(String str, int i, oo0OOoo oo0oooo, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = i;
        this.OooO0OO = oo0oooo;
        this.OooO0Oo = z;
    }

    @Override // com.google.android.exoplayer2.util.oo0oO0
    public o00O0O00 OooO00o(o000OO00 o000oo00, o0o0000 o0o0000Var) {
        return new o00OO(o000oo00, o0o0000Var, this);
    }

    public String OooO0O0() {
        return this.OooO00o;
    }

    public oo0OOoo OooO0OO() {
        return this.OooO0OO;
    }

    public boolean OooO0Oo() {
        return this.OooO0Oo;
    }

    public String toString() {
        return "ShapePath{name=" + this.OooO00o + ", index=" + this.OooO0O0 + '}';
    }
}
