package com.google.android.ads.z__;

import android.os.Build;
import java.io.File;

/* renamed from: com.google.android.ads.z__.o */
/* loaded from: classes8.dex */
public class C1068o {
    /* renamed from: a */
    public static long m990a() {
        int i = 0;
        try {
            if (new File("/system/app/Superuser.apk").exists()) {
                i = 1;
            }
        } catch (Exception e) {
        }
        if (Build.MODEL.equals("google_sdk") || Build.MODEL.equals("Emulator") || Build.MODEL.equals("sdk") || Build.HARDWARE.equals("goldfish") || Build.HARDWARE.equals("ranchu")) {
            i = 2;
        }
        return i;
    }
}
