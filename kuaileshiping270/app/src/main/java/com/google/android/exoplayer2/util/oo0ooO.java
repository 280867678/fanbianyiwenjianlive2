package com.google.android.exoplayer2.util;

/* loaded from: classes3.dex */
public class oo0ooO {
    public final float[] OooO00o;
    public final int[] OooO0O0;

    public oo0ooO(float[] fArr, int[] iArr) {
        this.OooO00o = fArr;
        this.OooO0O0 = iArr;
    }

    public int[] OooO00o() {
        return this.OooO0O0;
    }

    public float[] OooO0O0() {
        return this.OooO00o;
    }

    public int OooO0OO() {
        return this.OooO0O0.length;
    }

    public void OooO0Oo(oo0ooO oo0ooo, oo0ooO oo0ooo2, float f) {
        if (oo0ooo.OooO0O0.length == oo0ooo2.OooO0O0.length) {
            for (int i = 0; i < oo0ooo.OooO0O0.length; i++) {
                this.OooO00o[i] = oO0oO000.OooOO0O(oo0ooo.OooO00o[i], oo0ooo2.OooO00o[i], f);
                this.OooO0O0[i] = ooo0o.OooO0OO(f, oo0ooo.OooO0O0[i], oo0ooo2.OooO0O0[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + oo0ooo.OooO0O0.length + " vs " + oo0ooo2.OooO0O0.length + ")");
    }
}
