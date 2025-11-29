package com.zzhoujay.richtext.ext;

import com.zzhoujay.richtext.RichText;

public class Debug {
    /* renamed from: e */
    public static void m3266e(Throwable th) {
        if (RichText.debugMode) {
            th.printStackTrace();
        }
    }
}
