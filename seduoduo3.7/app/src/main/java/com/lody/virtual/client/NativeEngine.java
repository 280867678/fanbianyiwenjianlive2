package com.lody.virtual.client;

import android.os.Binder;
import android.os.Build;
import android.os.Process;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.env.VirtualRuntime;
import com.lody.virtual.client.ipc.VActivityManager;
import com.lody.virtual.client.natives.NativeMethods;
import com.lody.virtual.helper.utils.VLog;
import com.lody.virtual.p369os.VUserHandle;
import com.lody.virtual.remote.InstalledAppInfo;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class NativeEngine {
    public static final String SAGACIOUS = "/ar89n034h89sanka934f";
    public static final String TAG = "NativeEngine";
    public static boolean isInit;
    public static Map<String, InstalledAppInfo> sDexOverrideMap;
    public static boolean sFlag;

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a A[Catch: Throwable -> 0x001d, TryCatch #0 {Throwable -> 0x001d, blocks: (B:4:0x0006, B:6:0x000c, B:9:0x001f, B:10:0x002f, B:12:0x003a, B:13:0x004b, B:14:0x0052), top: B:17:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004b A[Catch: Throwable -> 0x001d, TryCatch #0 {Throwable -> 0x001d, blocks: (B:4:0x0006, B:6:0x000c, B:9:0x001f, B:10:0x002f, B:12:0x003a, B:13:0x004b, B:14:0x0052), top: B:17:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void enableIORedirect(boolean r3) {
        /*
            r0 = 1
            java.lang.String r1 = "/data/data/%s/lib/libqiancenglang.so"
            r2 = 0
            if (r3 == 0) goto L1f
            boolean r3 = is64BitImpl()     // Catch: java.lang.Throwable -> L1d
            if (r3 == 0) goto L1f
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L1d
            com.lody.virtual.client.core.VirtualCore r0 = com.lody.virtual.client.core.VirtualCore.get()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r0 = r0.getHostPkg()     // Catch: java.lang.Throwable -> L1d
            r3[r2] = r0     // Catch: java.lang.Throwable -> L1d
            java.lang.String r3 = java.lang.String.format(r1, r3)     // Catch: java.lang.Throwable -> L1d
            goto L2f
        L1d:
            r3 = move-exception
            goto L53
        L1f:
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L1d
            com.lody.virtual.client.core.VirtualCore r0 = com.lody.virtual.client.core.VirtualCore.get()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r0 = r0.getHostPkg()     // Catch: java.lang.Throwable -> L1d
            r3[r2] = r0     // Catch: java.lang.Throwable -> L1d
            java.lang.String r3 = java.lang.String.format(r1, r3)     // Catch: java.lang.Throwable -> L1d
        L2f:
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L1d
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L1d
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L4b
            java.lang.String r0 = "/ar89n034h89sanka934f"
            java.lang.String r1 = "/"
            redirectDirectory(r0, r1)     // Catch: java.lang.Throwable -> L1d
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L1d
            int r1 = com.lody.virtual.helper.compat.BuildCompat.getPreviewSDKInt()     // Catch: java.lang.Throwable -> L1d
            nativeEnableIORedirect(r3, r0, r1)     // Catch: java.lang.Throwable -> L1d
            goto L5e
        L4b:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L1d
            java.lang.String r0 = "Unable to find the so."
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L1d
            throw r3     // Catch: java.lang.Throwable -> L1d
        L53:
            java.lang.String r0 = com.lody.virtual.client.NativeEngine.TAG
            java.lang.String r3 = com.lody.virtual.helper.utils.VLog.getStackTraceString(r3)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            com.lody.virtual.helper.utils.VLog.m8613e(r0, r3, r1)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lody.virtual.client.NativeEngine.enableIORedirect(boolean):void");
    }

    public static void forbid(String str) {
        if (!str.endsWith("/")) {
            str = str + "/";
        }
        try {
            nativeIOForbid(str);
        } catch (Throwable th) {
            VLog.m8613e(TAG, VLog.getStackTraceString(th), new Object[0]);
        }
    }

    public static String getEscapePath(String str) {
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (file.exists()) {
            return file.getAbsolutePath();
        }
        return new File(SAGACIOUS, str).getAbsolutePath();
    }

    public static String getRedirectedPath(String str) {
        try {
            return nativeGetRedirectedPath(str);
        } catch (Throwable th) {
            VLog.m8613e(TAG, VLog.getStackTraceString(th), new Object[0]);
            return str;
        }
    }

    public static void init(boolean z) {
        isInit = true;
        try {
            System.loadLibrary("qiancenglang");
        } catch (Throwable th) {
            VLog.m8613e(TAG, VLog.getStackTraceString(th), new Object[0]);
        }
        NativeMethods.init();
    }

    public static boolean is64BitImpl() {
        Class<?> cls;
        Method declaredMethod;
        Object invoke;
        Method declaredMethod2;
        try {
            if (Build.VERSION.SDK_INT < 21 || (cls = Class.forName("dalvik.system.VMRuntime")) == null || (declaredMethod = cls.getDeclaredMethod("getRuntime", new Class[0])) == null || (invoke = declaredMethod.invoke(null, new Object[0])) == null || (declaredMethod2 = cls.getDeclaredMethod("is64Bit", new Class[0])) == null) {
                return false;
            }
            Object invoke2 = declaredMethod2.invoke(invoke, new Object[0]);
            if (invoke2 instanceof Boolean) {
                return ((Boolean) invoke2).booleanValue();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void launchEngine() {
        if (!sFlag) {
            try {
                nativeLaunchEngine(new Method[]{NativeMethods.gOpenDexFileNative, NativeMethods.gCameraNativeSetup, NativeMethods.gAudioRecordNativeCheckPermission}, VirtualCore.get().getHostPkg(), VirtualRuntime.isArt(), Build.VERSION.SDK_INT, NativeMethods.gCameraMethodType);
            } catch (Throwable th) {
                VLog.m8613e(TAG, VLog.getStackTraceString(th), new Object[0]);
            }
            sFlag = true;
        }
    }

    public static native void nativeEnableIORedirect(String str, int i, int i2);

    public static native String nativeGetRedirectedPath(String str);

    public static native void nativeIOForbid(String str);

    public static native void nativeIORedirect(String str, String str2);

    public static native void nativeIOWhitelist(String str);

    public static native void nativeLaunchEngine(Object[] objArr, String str, boolean z, int i, int i2);

    public static native void nativeMark();

    public static native String nativeReverseRedirectedPath(String str);

    public static int onGetCallingUid(int i) {
        int callingPid = Binder.getCallingPid();
        if (callingPid == Process.myPid()) {
            return VClientImpl.get().getBaseVUid();
        }
        if (callingPid == VirtualCore.get().getSystemPid()) {
            return 1000;
        }
        int uidByPid = VActivityManager.get().getUidByPid(callingPid);
        if (uidByPid != -1) {
            return VUserHandle.getAppId(uidByPid);
        }
        String str = TAG;
        VLog.m8614d(str, "Unknown uid: " + callingPid, new Object[0]);
        return VClientImpl.get().getBaseVUid();
    }

    public static int onGetUid(int i) {
        return VClientImpl.get().getBaseVUid();
    }

    public static void onKillProcess(int i, int i2) {
        VLog.m8613e(TAG, "killProcess: pid = %d, signal = %d.", Integer.valueOf(i), Integer.valueOf(i2));
        if (i == Process.myPid()) {
            VLog.m8613e(TAG, VLog.getStackTraceString(new Throwable()), new Object[0]);
        }
    }

    public static void onOpenDexFileNative(String[] strArr) {
        String str = strArr[0];
        VLog.m8614d(TAG, "DexOrJarPath = %s, OutputPath = %s.", str, strArr[1]);
        try {
            InstalledAppInfo installedAppInfo = sDexOverrideMap.get(new File(str).getCanonicalPath());
            if (installedAppInfo != null && !installedAppInfo.dependSystem) {
                strArr[1] = installedAppInfo.getOdexFile().getPath();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void redirectDirectory(String str, String str2) {
        if (!str.endsWith("/")) {
            str = str + "/";
        }
        if (!str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        try {
            nativeIORedirect(str, str2);
        } catch (Throwable th) {
            VLog.m8613e(TAG, VLog.getStackTraceString(th), new Object[0]);
        }
    }

    public static void redirectFile(String str, String str2) {
        if (str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        if (str2.endsWith("/")) {
            str2 = str2.substring(0, str2.length() - 1);
        }
        try {
            nativeIORedirect(str, str2);
        } catch (Throwable th) {
            VLog.m8613e(TAG, VLog.getStackTraceString(th), new Object[0]);
        }
    }

    public static String resverseRedirectedPath(String str) {
        try {
            return nativeReverseRedirectedPath(str);
        } catch (Throwable th) {
            VLog.m8613e(TAG, VLog.getStackTraceString(th), new Object[0]);
            return str;
        }
    }

    public static void startDexOverride() {
        List<InstalledAppInfo> installedApps = VirtualCore.get().getInstalledApps(0);
        sDexOverrideMap = new HashMap(installedApps.size());
        for (InstalledAppInfo installedAppInfo : installedApps) {
            try {
                sDexOverrideMap.put(new File(installedAppInfo.apkPath).getCanonicalPath(), installedAppInfo);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void whitelist(String str) {
        try {
            nativeIOWhitelist(str);
        } catch (Throwable th) {
            VLog.m8613e(TAG, VLog.getStackTraceString(th), new Object[0]);
        }
    }
}
