package com.google.android.exoplayer2.util;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActivityChooserModel;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: com.google.android.exoplayer2.util.g8 */
/* loaded from: classes6.dex */
public class C1422g8 {
    public static Application OooO00o;
    public static String OooO0O0;

    public static Application OooO00o() {
        return OooO00o;
    }

    public static String OooO0O0() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (!TextUtils.isEmpty(OooO0O0)) {
            return OooO0O0;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            OooO0O0 = Application.getProcessName();
        } else {
            try {
                OooO0O0 = (String) Class.forName("android.app.ActivityThread").getDeclaredMethod(Build.VERSION.SDK_INT >= 18 ? "currentProcessName" : "currentPackageName", new Class[0]).invoke(null, new Object[0]);
            } catch (Exception e) {
                String str = "getProcessName exception: " + e.getMessage();
            }
        }
        if (!TextUtils.isEmpty(OooO0O0)) {
            return OooO0O0;
        }
        try {
            Application OooO0OO = C1810r6.OooO0OO();
            ActivityManager activityManager = (ActivityManager) OooO0OO.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
            if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null)) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == Process.myPid()) {
                        String str2 = runningAppProcessInfo.processName;
                        OooO0O0 = str2;
                        return str2;
                    }
                }
            }
            OooO0O0 = OooO0OO.getPackageName();
        } catch (Exception e2) {
            String str3 = "getProcessName exception: " + e2.getMessage();
        }
        return OooO0O0;
    }

    public static void OooO0OO(Application application) {
        if (application != null) {
            OooO00o = application;
        }
    }
}
