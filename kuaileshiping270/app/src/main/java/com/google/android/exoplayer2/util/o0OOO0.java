package com.google.android.exoplayer2.util;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public class o0OOO0 implements oo0oO0 {
    public final String OooO00o;
    public final List<oo0oO0> OooO0O0;
    public final boolean OooO0OO;

    public o0OOO0(String str, List<oo0oO0> list, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = list;
        this.OooO0OO = z;
    }

    @Override // com.google.android.exoplayer2.util.oo0oO0
    public o00O0O00 OooO00o(o000OO00 o000oo00, o0o0000 o0o0000Var) {
        return new o00O0O0(o000oo00, o0o0000Var, this);
    }

    public List<oo0oO0> OooO0O0() {
        return this.OooO0O0;
    }

    public String OooO0OO() {
        return this.OooO00o;
    }

    public boolean OooO0Oo() {
        return this.OooO0OO;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.OooO00o + "' Shapes: " + Arrays.toString(this.OooO0O0.toArray()) + '}';
    }
}
