package com.google.android.exoplayer2.util;

import androidx.annotation.ColorInt;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes3.dex */
public class o0O00O0o {
    @ColorInt
    public final int OooO;
    public final String OooO00o;
    public final String OooO0O0;
    public final float OooO0OO;
    public final OooO00o OooO0Oo;
    public final float OooO0o;
    public final int OooO0o0;
    public final float OooO0oO;
    @ColorInt
    public final int OooO0oo;
    public final float OooOO0;
    public final boolean OooOO0O;

    /* loaded from: classes3.dex */
    public enum OooO00o {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public o0O00O0o(String str, String str2, float f, OooO00o oooO00o, int i, float f2, float f3, @ColorInt int i2, @ColorInt int i3, float f4, boolean z) {
        this.OooO00o = str;
        this.OooO0O0 = str2;
        this.OooO0OO = f;
        this.OooO0Oo = oooO00o;
        this.OooO0o0 = i;
        this.OooO0o = f2;
        this.OooO0oO = f3;
        this.OooO0oo = i2;
        this.OooO = i3;
        this.OooOO0 = f4;
        this.OooOO0O = z;
    }

    public int hashCode() {
        int hashCode = (((((int) ((((this.OooO00o.hashCode() * 31) + this.OooO0O0.hashCode()) * 31) + this.OooO0OO)) * 31) + this.OooO0Oo.ordinal()) * 31) + this.OooO0o0;
        long floatToRawIntBits = Float.floatToRawIntBits(this.OooO0o);
        return (((hashCode * 31) + ((int) (floatToRawIntBits ^ (floatToRawIntBits >>> 32)))) * 31) + this.OooO0oo;
    }
}
