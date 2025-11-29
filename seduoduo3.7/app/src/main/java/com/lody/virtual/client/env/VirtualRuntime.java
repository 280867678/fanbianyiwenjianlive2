package com.lody.virtual.client.env;

import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import mirror.android.ddm.DdmHandleAppName;
import mirror.android.ddm.DdmHandleAppNameJBMR1;
import mirror.android.p389os.Process;

/* loaded from: classes2.dex */
public class VirtualRuntime {
    public static String sInitialPackageName;
    public static String sProcessName;
    public static final Handler sUIHandler = new Handler(Looper.getMainLooper());

    public static <T> T crash(RemoteException remoteException) throws RuntimeException {
        remoteException.printStackTrace();
        return null;
    }

    public static String getInitialPackageName() {
        return sInitialPackageName;
    }

    public static String getProcessName() {
        return sProcessName;
    }

    public static Handler getUIHandler() {
        return sUIHandler;
    }

    public static boolean isArt() {
        try {
            return System.getProperty("java.vm.version").startsWith("2");
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    public static void setupRuntime(String str, ApplicationInfo applicationInfo) {
        if (sProcessName == null) {
            sInitialPackageName = applicationInfo.packageName;
            sProcessName = str;
            Process.setArgV0.call(str);
            if (Build.VERSION.SDK_INT >= 17) {
                DdmHandleAppNameJBMR1.setAppName.call(str, 0);
            } else {
                DdmHandleAppName.setAppName.call(str);
            }
        }
    }
}
