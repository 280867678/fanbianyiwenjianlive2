package com.google.android.exoplayer2.util;

import java.util.Random;

/* renamed from: com.google.android.exoplayer2.util.f1 */
/* loaded from: classes3.dex */
public final class C1380f1 {
    public static final C1380f1 OooO0O0 = new C1380f1();
    public static final Random OooO00o = new Random();

    public final String OooO00o(int i) {
        char[] cArr = new char[i];
        for (int i2 = 0; i2 < i; i2++) {
            int random = (int) (Math.random() * 2);
            if (random == 0) {
                cArr[i2] = (char) (48 + (Math.random() * 10));
            } else if (random == 1) {
                cArr[i2] = (char) (97 + (Math.random() * 26));
            }
        }
        return new String(cArr);
    }

    public final String OooO0O0() {
        return String.valueOf(OooO00o.nextInt(255)) + "." + String.valueOf(OooO00o.nextInt(255)) + "." + String.valueOf(OooO00o.nextInt(255)) + "." + String.valueOf(OooO00o.nextInt(255));
    }
}
