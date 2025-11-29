package com.google.android.exoplayer2.util;

/* loaded from: classes3.dex */
public class o0O00oO0 {
    public final String OooO00o;
    public final float OooO0O0;
    public final float OooO0OO;

    public o0O00oO0(String str, float f, float f2) {
        this.OooO00o = str;
        this.OooO0OO = f2;
        this.OooO0O0 = f;
    }

    public boolean OooO00o(String str) {
        if (this.OooO00o.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.OooO00o.endsWith("\r")) {
            String str2 = this.OooO00o;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
