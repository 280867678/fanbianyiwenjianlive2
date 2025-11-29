package com.lody.virtual.sandxposed;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.helper.utils.OSUtils;
import com.swift.sandhook.HookLog;
import com.swift.sandhook.PendingHookHandler;
import com.swift.sandhook.SandHookConfig;
import com.swift.sandhook.utils.ReflectionUtils;
import com.swift.sandhook.xposedcompat.XposedCompat;
import com.swift.sandhook.xposedcompat.utils.DexMakerUtils;
import de.robv.android.xposed.XposedBridge;
import java.io.File;
import mirror.RefMethod;
import mirror.dalvik.system.VMRuntime;

/* loaded from: classes2.dex */
public class SandXposed {
    public static void init() {
        if (Build.VERSION.SDK_INT >= 28) {
            ReflectionUtils.passApiCheck();
        }
        RefMethod<Boolean> refMethod = VMRuntime.isJavaDebuggable;
        boolean z = false;
        SandHookConfig.DEBUG = refMethod == null ? false : refMethod.call(VMRuntime.getRuntime.call(new Object[0]), new Object[0]).booleanValue();
        HookLog.DEBUG = SandHookConfig.DEBUG;
        SandHookConfig.SDK_INT = OSUtils.getInstance().isAndroidQ() ? 29 : Build.VERSION.SDK_INT;
        if (SandHookConfig.SDK_INT < 26) {
            z = true;
        }
        SandHookConfig.compiler = z;
        if (PendingHookHandler.canWork()) {
            Log.e(HookLog.TAG, "Pending Hook Mode!");
        }
    }

    public static void injectXposedModule(Context context, String str, String str2) {
        if (!BlackList.canNotInject(str, str2)) {
            VirtualCore.get().getInstalledApps(1342177280);
            ClassLoader classLoader = context.getClassLoader();
            XposedCompat.context = context;
            XposedCompat.packageName = str;
            XposedCompat.processName = str2;
            XposedCompat.cacheDir = new File(context.getCacheDir(), DexMakerUtils.MD5(str2));
            XposedCompat.classLoader = XposedCompat.getSandHookXposedClassLoader(classLoader, XposedBridge.class.getClassLoader());
            XposedCompat.isFirstApplication = true;
            SandHookHelper.initHookPolicy();
            EnvironmentSetup.init(context, str, str2);
        }
    }
}
