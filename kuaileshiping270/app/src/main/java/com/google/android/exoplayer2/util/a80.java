package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* loaded from: classes6.dex */
public final class a80 {
    public int OooO00o;
    public final int[] OooO0O0 = new int[10];

    public a80 OooO(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.OooO0O0;
            if (i < iArr.length) {
                this.OooO00o = (1 << i) | this.OooO00o;
                iArr[i] = i2;
            }
        }
        return this;
    }

    public void OooO00o() {
        this.OooO00o = 0;
        Arrays.fill(this.OooO0O0, 0);
    }

    public int OooO0O0(int i) {
        return this.OooO0O0[i];
    }

    public int OooO0OO() {
        if ((this.OooO00o & 2) != 0) {
            return this.OooO0O0[1];
        }
        return -1;
    }

    public int OooO0Oo() {
        if ((this.OooO00o & 128) != 0) {
            return this.OooO0O0[7];
        }
        return 65535;
    }

    public int OooO0o(int i) {
        return (this.OooO00o & 32) != 0 ? this.OooO0O0[5] : i;
    }

    public int OooO0o0(int i) {
        return (this.OooO00o & 16) != 0 ? this.OooO0O0[4] : i;
    }

    public boolean OooO0oO(int i) {
        return ((1 << i) & this.OooO00o) != 0;
    }

    public void OooO0oo(a80 a80Var) {
        for (int i = 0; i < 10; i++) {
            if (a80Var.OooO0oO(i)) {
                OooO(i, a80Var.OooO0O0(i));
            }
        }
    }

    public int OooOO0() {
        return Integer.bitCount(this.OooO00o);
    }
}
