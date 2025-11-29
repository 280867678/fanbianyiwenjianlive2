package com.swift.sandhook.xposedcompat;

import android.app.Application;
import android.content.Context;
import com.swift.sandhook.xposedcompat.classloaders.ComposeClassLoader;
import com.swift.sandhook.xposedcompat.methodgen.DynamicBridge;
import com.swift.sandhook.xposedcompat.utils.ApplicationUtils;
import com.swift.sandhook.xposedcompat.utils.DexMakerUtils;
import com.swift.sandhook.xposedcompat.utils.FileUtils;
import com.swift.sandhook.xposedcompat.utils.ProcessUtils;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedInit;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import de.robv.android.xposed.callbacks.XCallback;
import java.io.File;

/* loaded from: classes2.dex */
public class XposedCompat {
    public static File cacheDir = null;
    public static volatile ClassLoader classLoader = null;
    public static Context context = null;
    public static boolean isFirstApplication = false;
    public static String packageName = null;
    public static String processName = null;
    public static volatile boolean retryWhenCallOriginError = false;
    public static ClassLoader sandHookXposedClassLoader = null;
    public static volatile boolean useInternalStub = true;
    public static volatile boolean useNewCallBackup = true;

    public static void addXposedModuleCallback(IXposedHookLoadPackage iXposedHookLoadPackage) {
        XposedBridge.m6108a(new IXposedHookLoadPackage.Wrapper(iXposedHookLoadPackage));
    }

    public static void callXposedModuleInit() throws Throwable {
        XC_LoadPackage.LoadPackageParam loadPackageParam = new XC_LoadPackage.LoadPackageParam(XposedBridge.f35143g);
        Application currentApplication = ApplicationUtils.currentApplication();
        if (currentApplication != null) {
            if (loadPackageParam.f35157b == null) {
                loadPackageParam.f35157b = currentApplication.getPackageName();
            }
            if (loadPackageParam.f35158c == null) {
                loadPackageParam.f35158c = ProcessUtils.getProcessName(currentApplication);
            }
            if (loadPackageParam.f35159d == null) {
                loadPackageParam.f35159d = currentApplication.getClassLoader();
            }
            if (loadPackageParam.f35160e == null) {
                loadPackageParam.f35160e = currentApplication.getApplicationInfo();
            }
            if (cacheDir == null) {
                currentApplication.getCacheDir();
            }
        }
        XCallback.callAll(loadPackageParam);
    }

    public static boolean clearCache() {
        try {
            FileUtils.delete(getCacheDir());
            getCacheDir().mkdirs();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void clearOatCache() {
        DynamicBridge.clearOatFile();
    }

    public static File getCacheDir() {
        if (cacheDir == null) {
            if (context == null) {
                context = ApplicationUtils.currentApplication();
            }
            Context context2 = context;
            if (context2 != null) {
                File cacheDir2 = context2.getCacheDir();
                String str = processName;
                if (str == null) {
                    str = ProcessUtils.getProcessName(context);
                }
                cacheDir = new File(cacheDir2, DexMakerUtils.MD5(str));
            }
        }
        return cacheDir;
    }

    public static ClassLoader getSandHookXposedClassLoader(ClassLoader classLoader2, ClassLoader classLoader3) {
        ClassLoader classLoader4 = sandHookXposedClassLoader;
        if (classLoader4 != null) {
            return classLoader4;
        }
        sandHookXposedClassLoader = new ComposeClassLoader(classLoader3, classLoader2);
        return sandHookXposedClassLoader;
    }

    public static void loadModule(String str, String str2, String str3, ClassLoader classLoader2) {
        XposedInit.m6069a(str, str2, str3, classLoader2);
    }
}
