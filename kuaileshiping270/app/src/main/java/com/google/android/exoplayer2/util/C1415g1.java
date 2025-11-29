package com.google.android.exoplayer2.util;

import android.app.Application;
import android.os.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

/* renamed from: com.google.android.exoplayer2.util.g1 */
/* loaded from: classes3.dex */
public class C1415g1 {
    public static boolean OooO00o() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    public static boolean OooO0O0() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i = 0; i < 10; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }

    public static boolean OooO0OO() {
        boolean z = false;
        Process process = null;
        try {
            process = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", "su"});
            if (new BufferedReader(new InputStreamReader(process.getInputStream())).readLine() != null) {
                z = true;
            }
            if (process != null) {
                process.destroy();
            }
            return z;
        } catch (Throwable unused) {
            if (process != null) {
                process.destroy();
            }
            return false;
        }
    }

    public static boolean OooO0Oo(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        return OooO00o() || OooO0O0() || OooO0OO();
    }
}
