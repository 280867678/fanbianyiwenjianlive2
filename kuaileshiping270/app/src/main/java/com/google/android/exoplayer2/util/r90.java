package com.google.android.exoplayer2.util;

/* loaded from: classes6.dex */
public class r90 {
    public int OooO00o;
    public String OooO0O0;

    public r90(int i, String str) {
        this.OooO00o = i;
        this.OooO0O0 = str;
    }

    public String toString() {
        return this.OooO00o + ": " + this.OooO0O0;
    }

    public r90(int i, String str, Object... objArr) {
        this.OooO0O0 = String.format(str, objArr);
        this.OooO00o = i;
    }
}
