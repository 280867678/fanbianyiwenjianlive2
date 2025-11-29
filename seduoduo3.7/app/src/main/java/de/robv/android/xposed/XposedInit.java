package de.robv.android.xposed;

import android.util.Log;
import com.swift.sandhook.xposedcompat.utils.DexLog;
import dalvik.system.DexClassLoader;
import dalvik.system.DexFile;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.IXposedHookZygoteInit;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes2.dex */
public final class XposedInit {

    /* renamed from: a */
    public static boolean f35154a = true;

    /* renamed from: b */
    public static volatile AtomicBoolean f35155b = new AtomicBoolean(false);

    /* renamed from: c */
    public static volatile AtomicBoolean f35156c = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m6069a(String str, String str2, String str3, ClassLoader classLoader) {
        IOException e;
        if (!new File(str).exists()) {
            Log.e(DexLog.TAG, "  File does not exist");
            return;
        }
        try {
            DexFile dexFile = new DexFile(str);
            if (dexFile.loadClass("com.android.tools.fd.runtime.BootstrapApplication", classLoader) != null) {
                Log.e(DexLog.TAG, "  Cannot load module, please disable \"Instant Run\" in Android Studio.");
                XposedHelpers.m6100a(dexFile);
            } else if (dexFile.loadClass(XposedBridge.class.getName(), classLoader) != null) {
                Log.e(DexLog.TAG, "  Cannot load module:");
                Log.e(DexLog.TAG, "  The Xposed API classes are compiled into the module's APK.");
                Log.e(DexLog.TAG, "  This may cause strange issues and must be fixed by the module developer.");
                Log.e(DexLog.TAG, "  For details, see: http://api.xposed.info/using.html");
                XposedHelpers.m6100a(dexFile);
            } else {
                XposedHelpers.m6100a(dexFile);
                ZipFile zipFile = null;
                try {
                    zipFile = new ZipFile(str);
                } catch (IOException e2) {
                    e = e2;
                }
                try {
                    ZipEntry entry = zipFile.getEntry("assets/xposed_init");
                    if (entry == null) {
                        Log.e(DexLog.TAG, "  assets/xposed_init not found in the APK");
                        XposedHelpers.m6084a(zipFile);
                        return;
                    }
                    InputStream inputStream = zipFile.getInputStream(entry);
                    DexClassLoader dexClassLoader = new DexClassLoader(str, str2, str3, classLoader);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    while (true) {
                        try {
                            try {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                String trim = readLine.trim();
                                if (!trim.isEmpty() && !trim.startsWith("#")) {
                                    try {
                                        Log.i(DexLog.TAG, "  Loading class " + trim);
                                        Class<?> loadClass = dexClassLoader.loadClass(trim);
                                        if (!IXposedMod.class.isAssignableFrom(loadClass)) {
                                            Log.e(DexLog.TAG, "    This class doesn't implement any sub-interface of IXposedMod, skipping it");
                                        } else if (!f35154a || !IXposedHookInitPackageResources.class.isAssignableFrom(loadClass)) {
                                            Object newInstance = loadClass.newInstance();
                                            if (newInstance instanceof IXposedHookZygoteInit) {
                                                IXposedHookZygoteInit.StartupParam startupParam = new IXposedHookZygoteInit.StartupParam();
                                                startupParam.f35121a = str;
                                                startupParam.f35122b = false;
                                                ((IXposedHookZygoteInit) newInstance).m6122a(startupParam);
                                            }
                                            if (newInstance instanceof IXposedHookLoadPackage) {
                                                XposedBridge.m6108a(new IXposedHookLoadPackage.Wrapper((IXposedHookLoadPackage) newInstance));
                                            }
                                            if (newInstance instanceof IXposedHookInitPackageResources) {
                                                throw new UnsupportedOperationException("can not hook resource!");
                                                break;
                                            }
                                        } else {
                                            Log.e(DexLog.TAG, "    This class requires resource-related hooks (which are disabled), skipping it.");
                                        }
                                    } catch (Throwable th) {
                                        Log.e(DexLog.TAG, "    Failed to load class " + trim, th);
                                    }
                                }
                            } catch (IOException e3) {
                                Log.e(DexLog.TAG, "  Failed to load module from " + str, e3);
                                return;
                            }
                        } finally {
                            XposedHelpers.m6099a(inputStream);
                            XposedHelpers.m6084a(zipFile);
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                    Log.e(DexLog.TAG, "  Cannot read assets/xposed_init in the APK", e);
                    XposedHelpers.m6084a(zipFile);
                }
            }
        } catch (IOException e5) {
            Log.e(DexLog.TAG, "  Cannot load module", e5);
        }
    }
}
