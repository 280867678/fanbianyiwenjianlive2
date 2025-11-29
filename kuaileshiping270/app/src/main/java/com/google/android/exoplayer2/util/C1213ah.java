package com.google.android.exoplayer2.util;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: com.google.android.exoplayer2.util.ah */
/* loaded from: classes6.dex */
public final class C1213ah {
    public static SimpleDateFormat OooO0OO = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US);
    public String OooO00o;
    public long OooO0O0;

    public C1213ah(String str, long j) {
        this.OooO00o = str;
        this.OooO0O0 = j;
    }

    public final String toString() {
        return OooO0OO.format(Long.valueOf(this.OooO0O0)) + ": " + this.OooO00o + "\n";
    }
}
