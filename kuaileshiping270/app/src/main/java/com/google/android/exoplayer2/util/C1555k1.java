package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import java.text.SimpleDateFormat;
import java.util.Date;

/* renamed from: com.google.android.exoplayer2.util.k1 */
/* loaded from: classes3.dex */
public final class C1555k1 {
    public static final C1555k1 OooO00o = new C1555k1();

    @SuppressLint({"SimpleDateFormat"})
    public final String OooO00o(long j, String str) {
        C1907tw.OooO0o0(str, "dateStyle");
        String format = new SimpleDateFormat(str).format(new Date(j));
        C1907tw.OooO0Oo(format, "simpleDateFormat.format(Date(msTime))");
        return format;
    }
}
