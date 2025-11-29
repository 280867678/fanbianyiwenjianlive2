package com.google.android.exoplayer2.util;

import android.graphics.Path;
import androidx.annotation.Nullable;

/* loaded from: classes3.dex */
public class o0OOO00 implements oo0oO0 {
    public final boolean OooO00o;
    public final Path.FillType OooO0O0;
    public final String OooO0OO;
    @Nullable
    public final o0oO0O0o OooO0Oo;
    public final boolean OooO0o;
    @Nullable
    public final o0O0O0o0 OooO0o0;

    public o0OOO00(String str, boolean z, Path.FillType fillType, @Nullable o0oO0O0o o0oo0o0o, @Nullable o0O0O0o0 o0o0o0o0, boolean z2) {
        this.OooO0OO = str;
        this.OooO00o = z;
        this.OooO0O0 = fillType;
        this.OooO0Oo = o0oo0o0o;
        this.OooO0o0 = o0o0o0o0;
        this.OooO0o = z2;
    }

    @Override // com.google.android.exoplayer2.util.oo0oO0
    public o00O0O00 OooO00o(o000OO00 o000oo00, o0o0000 o0o0000Var) {
        return new oo0o0O0(o000oo00, o0o0000Var, this);
    }

    @Nullable
    public o0oO0O0o OooO0O0() {
        return this.OooO0Oo;
    }

    public Path.FillType OooO0OO() {
        return this.OooO0O0;
    }

    public String OooO0Oo() {
        return this.OooO0OO;
    }

    public boolean OooO0o() {
        return this.OooO0o;
    }

    @Nullable
    public o0O0O0o0 OooO0o0() {
        return this.OooO0o0;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.OooO00o + '}';
    }
}
