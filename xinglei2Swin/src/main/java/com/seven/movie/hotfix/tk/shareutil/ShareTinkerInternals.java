package com.seven.movie.hotfix.tk.shareutil;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Build.VERSION;
import android.os.Process;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue.MetaData;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Properties;
import java.util.zip.ZipFile;

public class ShareTinkerInternals {
    private static final String PATCH_PROCESS_NAME = ":patch";
    private static final String SAFEMODE_COUNT_REC_PREFIX = "safemode_count_rec_";
    private static final String TAG = "Tinker.TinkerInternals";
    private static final boolean VM_IS_ART = isVmArt(System.getProperty("java.vm.version"));
    private static final boolean VM_IS_JIT = isVmJitInternal();
    private static String currentInstructionSet = null;
    private static Boolean isARKHotRunning = null;
    private static Boolean isPatchProcess = null;
    private static String processName = null;
    private static String tinkerID = null;

    public static String getTypeString(int i) {
        switch (i) {
            case 1:
                return "patch_file";
            case 2:
                return "patch_info";
            case 3:
                return ShareConstants.DEX_PATH;
            case 4:
                return "dex_opt";
            case 5:
                return "lib";
            case 6:
                return MetaData.RESOURCE;
            default:
                return "unknown";
        }
    }

    public static boolean isTinkerEnabled(int i) {
        return i != 0;
    }

    public static boolean isTinkerEnabledAll(int i) {
        return i == 15;
    }

    public static boolean isTinkerEnabledForArkHot(int i) {
        return (i & 8) != 0;
    }

    public static boolean isTinkerEnabledForDex(int i) {
        return (i & 1) != 0;
    }

    public static boolean isTinkerEnabledForNativeLib(int i) {
        return (i & 2) != 0;
    }

    public static boolean isTinkerEnabledForResource(int i) {
        return (i & 4) != 0;
    }

    public static boolean isVmArt() {
        if (!VM_IS_ART) {
            if (VERSION.SDK_INT < 21) {
                return false;
            }
        }
        return true;
    }

    public static boolean isVmJit() {
        return VM_IS_JIT && VERSION.SDK_INT < 24;
    }

    public static boolean isArkHotRuning() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "Tinker.TinkerInternals";
        r1 = isARKHotRunning;
        if (r1 == 0) goto L_0x000b;
    L_0x0006:
        r0 = r1.booleanValue();
        return r0;
    L_0x000b:
        r1 = 0;
        r2 = java.lang.Boolean.valueOf(r1);
        isARKHotRunning = r2;
        r2 = java.lang.ClassLoader.getSystemClassLoader();	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r2 = r2.getParent();	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r3 = "com.huawei.ark.app.ArkApplicationInfo";	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r2 = r2.loadClass(r3);	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r3 = "isRunningInArk";	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r4 = new java.lang.Class[r1];	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r2 = r2.getDeclaredMethod(r3, r4);	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r3 = 1;	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r2.setAccessible(r3);	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r3 = 0;	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r4 = new java.lang.Object[r1];	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r2 = r2.invoke(r3, r4);	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        r2 = (java.lang.Boolean) r2;	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        isARKHotRunning = r2;	 Catch:{ ClassNotFoundException -> 0x0060, NoSuchMethodException -> 0x0058, SecurityException -> 0x0050, IllegalAccessException -> 0x0048, InvocationTargetException -> 0x0040, IllegalArgumentException -> 0x0038 }
        goto L_0x0067;
    L_0x0038:
        r1 = new java.lang.Object[r1];
        r2 = "illegal argument exception";
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.i(r0, r2, r1);
        goto L_0x0067;
    L_0x0040:
        r1 = new java.lang.Object[r1];
        r2 = "invocation target exception";
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.i(r0, r2, r1);
        goto L_0x0067;
    L_0x0048:
        r1 = new java.lang.Object[r1];
        r2 = "illegal access exception";
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.i(r0, r2, r1);
        goto L_0x0067;
    L_0x0050:
        r1 = new java.lang.Object[r1];
        r2 = "security exception";
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.i(r0, r2, r1);
        goto L_0x0067;
    L_0x0058:
        r1 = new java.lang.Object[r1];
        r2 = "no such method exception";
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.i(r0, r2, r1);
        goto L_0x0067;
    L_0x0060:
        r1 = new java.lang.Object[r1];
        r2 = "class not found exception";
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.i(r0, r2, r1);
    L_0x0067:
        r0 = isARKHotRunning;
        r0 = r0.booleanValue();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.tk.shareutil.ShareTinkerInternals.isArkHotRuning():boolean");
    }

    public static boolean isAfterAndroidO() {
        return VERSION.SDK_INT > 25;
    }

    public static String getCurrentInstructionSet() throws Exception {
        String str = currentInstructionSet;
        if (str != null) {
            return str;
        }
        currentInstructionSet = (String) Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("getCurrentInstructionSet", new Class[0]).invoke(null, new Object[0]);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getCurrentInstructionSet:");
        stringBuilder.append(currentInstructionSet);
        ShareTinkerLog.d(TAG, stringBuilder.toString(), new Object[0]);
        return currentInstructionSet;
    }

    public static boolean isSystemOTA(String str) {
        StringBuilder stringBuilder;
        String str2 = Build.FINGERPRINT;
        String str3 = TAG;
        if (str != null) {
            String str4 = "";
            if (!(str.equals(str4) || str2 == null)) {
                if (!str2.equals(str4)) {
                    if (str.equals(str2)) {
                        str = new StringBuilder();
                        str.append("same fingerprint:");
                        str.append(str2);
                        ShareTinkerLog.d(str3, str.toString(), new Object[0]);
                        return false;
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("system OTA,fingerprint not equal:");
                    stringBuilder.append(str);
                    stringBuilder.append(",");
                    stringBuilder.append(str2);
                    ShareTinkerLog.d(str3, stringBuilder.toString(), new Object[0]);
                    return true;
                }
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("fingerprint empty:");
        stringBuilder.append(str);
        stringBuilder.append(",current:");
        stringBuilder.append(str2);
        ShareTinkerLog.d(str3, stringBuilder.toString(), new Object[0]);
        return false;
    }

    public static boolean isNullOrNil(String str) {
        if (str != null) {
            if (str.length() > null) {
                return null;
            }
        }
        return true;
    }

    public static int checkTinkerPackage(Context context, int i, File file, ShareSecurityCheck shareSecurityCheck) {
        context = checkSignatureAndTinkerID(context, file, shareSecurityCheck);
        return context == null ? checkPackageAndTinkerFlag(shareSecurityCheck, i) : context;
    }

    public static int checkSignatureAndTinkerID(Context context, File file, ShareSecurityCheck shareSecurityCheck) {
        if (shareSecurityCheck.verifyPatchMetaSignature(file) == null) {
            return -1;
        }
        context = getManifestTinkerID(context);
        if (context == null) {
            return -5;
        }
        file = shareSecurityCheck.getPackagePropertiesIfPresent();
        if (file == null) {
            return -2;
        }
        String str = (String) file.get(ShareConstants.TINKER_ID);
        if (str == null) {
            return -6;
        }
        if (context.equals(str) != null) {
            return 0;
        }
        ShareTinkerLog.e(TAG, "tinkerId in patch is not matched with the one in base pack, base: %s, patch: %s.", new Object[]{context, str});
        return -7;
    }

    public static int checkPackageAndTinkerFlag(ShareSecurityCheck shareSecurityCheck, int i) {
        if (isTinkerEnabledAll(i)) {
            return 0;
        }
        shareSecurityCheck = shareSecurityCheck.getMetaContentMap();
        if (!isTinkerEnabledForDex(i) && shareSecurityCheck.containsKey(ShareConstants.DEX_META_FILE)) {
            return -9;
        }
        if (!isTinkerEnabledForNativeLib(i) && shareSecurityCheck.containsKey(ShareConstants.SO_META_FILE)) {
            return -9;
        }
        if (isTinkerEnabledForResource(i) != 0 || shareSecurityCheck.containsKey(ShareConstants.RES_META_FILE) == null) {
            return 0;
        }
        return -9;
    }

    public static Properties fastGetPatchPackageMeta(File file) {
        ZipFile zipFile;
        Throwable th;
        StringBuilder stringBuilder;
        String str = TAG;
        if (file != null && file.isFile()) {
            if (file.length() != 0) {
                try {
                    zipFile = new ZipFile(file);
                    try {
                        file = zipFile.getEntry(ShareConstants.PACKAGE_META_FILE);
                        if (file == null) {
                            ShareTinkerLog.e(str, "patch meta entry not found", new Object[0]);
                            SharePatchFileUtil.closeZip(zipFile);
                            return null;
                        }
                        try {
                            file = zipFile.getInputStream(file);
                            try {
                                Properties properties = new Properties();
                                properties.load(file);
                                SharePatchFileUtil.closeQuietly(file);
                                SharePatchFileUtil.closeZip(zipFile);
                                return properties;
                            } catch (Throwable th2) {
                                th = th2;
                                SharePatchFileUtil.closeQuietly(file);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            file = null;
                            SharePatchFileUtil.closeQuietly(file);
                            throw th;
                        }
                    } catch (IOException e) {
                        file = e;
                        try {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("fastGetPatchPackageMeta exception:");
                            stringBuilder.append(file.getMessage());
                            ShareTinkerLog.e(str, stringBuilder.toString(), new Object[0]);
                            SharePatchFileUtil.closeZip(zipFile);
                            return null;
                        } catch (Throwable th4) {
                            file = th4;
                            SharePatchFileUtil.closeZip(zipFile);
                            throw file;
                        }
                    }
                } catch (IOException e2) {
                    file = e2;
                    zipFile = null;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("fastGetPatchPackageMeta exception:");
                    stringBuilder.append(file.getMessage());
                    ShareTinkerLog.e(str, stringBuilder.toString(), new Object[0]);
                    SharePatchFileUtil.closeZip(zipFile);
                    return null;
                } catch (Throwable th5) {
                    file = th5;
                    zipFile = null;
                    SharePatchFileUtil.closeZip(zipFile);
                    throw file;
                }
            }
        }
        ShareTinkerLog.e(str, "patchFile is illegal", new Object[0]);
        return null;
    }

    public static String getManifestTinkerID(Context context) {
        String str = tinkerID;
        if (str != null) {
            return str;
        }
        try {
            context = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(ShareConstants.TINKER_ID);
            if (context != null) {
                tinkerID = String.valueOf(context);
            } else {
                tinkerID = null;
            }
            return tinkerID;
        } catch (Context context2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getManifestTinkerID exception:");
            stringBuilder.append(context2.getMessage());
            ShareTinkerLog.e(TAG, stringBuilder.toString(), new Object[0]);
            return null;
        }
    }

    public static void setTinkerDisableWithSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(ShareConstants.TINKER_SHARE_PREFERENCE_CONFIG, 4);
        sharedPreferences.edit().putBoolean(getTinkerSwitchSPKey(context), false).commit();
    }

    public static boolean isTinkerEnableWithSharedPreferences(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(ShareConstants.TINKER_SHARE_PREFERENCE_CONFIG, 4).getBoolean(getTinkerSwitchSPKey(context), true);
    }

    private static String getTinkerSwitchSPKey(Context context) {
        context = getManifestTinkerID(context);
        if (isNullOrNil(context)) {
            context = "@@";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tinker_enable_v2.0.0_");
        stringBuilder.append(context);
        return stringBuilder.toString();
    }

    public static int getSafeModeCount(android.content.Context r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "safe_mode_count_v2.0.0";
        r1 = "Tinker.TinkerInternals";
        r2 = getProcessName(r8);
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "safemode_count_rec_";
        r3.append(r4);
        r3.append(r2);
        r2 = r3.toString();
        r3 = new java.io.File;
        r8 = com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.getPatchDirectory(r8);
        r3.<init>(r8, r2);
        r8 = 0;
        r4 = 0;
        r5 = new java.io.DataInputStream;	 Catch:{ all -> 0x005e }
        r6 = new java.io.FileInputStream;	 Catch:{ all -> 0x005e }
        r6.<init>(r3);	 Catch:{ all -> 0x005e }
        r5.<init>(r6);	 Catch:{ all -> 0x005e }
        r3 = r5.readUTF();	 Catch:{ all -> 0x005f }
        r4 = r0.equals(r3);	 Catch:{ all -> 0x005f }
        r6 = 1;	 Catch:{ all -> 0x005f }
        if (r4 != 0) goto L_0x0049;	 Catch:{ all -> 0x005f }
    L_0x0039:
        r4 = "getSafeModeCount: key is not equal, expt: %s, actul: %s, return 0 instead.";	 Catch:{ all -> 0x005f }
        r7 = 2;	 Catch:{ all -> 0x005f }
        r7 = new java.lang.Object[r7];	 Catch:{ all -> 0x005f }
        r7[r8] = r0;	 Catch:{ all -> 0x005f }
        r7[r6] = r3;	 Catch:{ all -> 0x005f }
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.w(r1, r4, r7);	 Catch:{ all -> 0x005f }
        com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeQuietly(r5);
        return r8;
    L_0x0049:
        r0 = r5.readInt();	 Catch:{ all -> 0x005f }
        r3 = "getSafeModeCount: count: %s";	 Catch:{ all -> 0x005f }
        r4 = new java.lang.Object[r6];	 Catch:{ all -> 0x005f }
        r6 = java.lang.Integer.valueOf(r0);	 Catch:{ all -> 0x005f }
        r4[r8] = r6;	 Catch:{ all -> 0x005f }
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.i(r1, r3, r4);	 Catch:{ all -> 0x005f }
        com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeQuietly(r5);
        return r0;
    L_0x005e:
        r5 = r4;
    L_0x005f:
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x007e }
        r0.<init>();	 Catch:{ all -> 0x007e }
        r3 = "getSafeModeCount: recFileName:";	 Catch:{ all -> 0x007e }
        r0.append(r3);	 Catch:{ all -> 0x007e }
        r0.append(r2);	 Catch:{ all -> 0x007e }
        r2 = " failed, return 0 instead.";	 Catch:{ all -> 0x007e }
        r0.append(r2);	 Catch:{ all -> 0x007e }
        r0 = r0.toString();	 Catch:{ all -> 0x007e }
        r2 = new java.lang.Object[r8];	 Catch:{ all -> 0x007e }
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.w(r1, r0, r2);	 Catch:{ all -> 0x007e }
        com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeQuietly(r5);
        return r8;
    L_0x007e:
        r8 = move-exception;
        com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeQuietly(r5);
        throw r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.tk.shareutil.ShareTinkerInternals.getSafeModeCount(android.content.Context):int");
    }

    public static void setSafeModeCount(android.content.Context r6, int r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "Tinker.TinkerInternals";
        r1 = getProcessName(r6);
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "safemode_count_rec_";
        r2.append(r3);
        r2.append(r1);
        r1 = r2.toString();
        r2 = new java.io.File;
        r6 = com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.getPatchDirectory(r6);
        r2.<init>(r6, r1);
        r6 = r2.exists();
        if (r6 != 0) goto L_0x002d;
    L_0x0026:
        r6 = r2.getParentFile();
        r6.mkdirs();
    L_0x002d:
        r6 = 0;
        r3 = 0;
        r4 = new java.io.DataOutputStream;	 Catch:{ all -> 0x0050 }
        r5 = new java.io.FileOutputStream;	 Catch:{ all -> 0x0050 }
        r5.<init>(r2);	 Catch:{ all -> 0x0050 }
        r4.<init>(r5);	 Catch:{ all -> 0x0050 }
        r6 = "safe_mode_count_v2.0.0";	 Catch:{ all -> 0x0051 }
        r4.writeUTF(r6);	 Catch:{ all -> 0x0051 }
        r4.writeInt(r7);	 Catch:{ all -> 0x0051 }
        r6 = "setSafeModeCount: count: %s";	 Catch:{ all -> 0x0051 }
        r2 = 1;	 Catch:{ all -> 0x0051 }
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x0051 }
        r7 = java.lang.Integer.valueOf(r7);	 Catch:{ all -> 0x0051 }
        r2[r3] = r7;	 Catch:{ all -> 0x0051 }
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.i(r0, r6, r2);	 Catch:{ all -> 0x0051 }
        goto L_0x006c;
    L_0x0050:
        r4 = r6;
    L_0x0051:
        r6 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0070 }
        r6.<init>();	 Catch:{ all -> 0x0070 }
        r7 = "setSafeModeCount: recFileName:";	 Catch:{ all -> 0x0070 }
        r6.append(r7);	 Catch:{ all -> 0x0070 }
        r6.append(r1);	 Catch:{ all -> 0x0070 }
        r7 = " failed, return 0 instead.";	 Catch:{ all -> 0x0070 }
        r6.append(r7);	 Catch:{ all -> 0x0070 }
        r6 = r6.toString();	 Catch:{ all -> 0x0070 }
        r7 = new java.lang.Object[r3];	 Catch:{ all -> 0x0070 }
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.w(r0, r6, r7);	 Catch:{ all -> 0x0070 }
    L_0x006c:
        com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeQuietly(r4);
        return;
    L_0x0070:
        r6 = move-exception;
        com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeQuietly(r4);
        throw r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.tk.shareutil.ShareTinkerInternals.setSafeModeCount(android.content.Context, int):void");
    }

    public static boolean isInMainProcess(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String str = applicationInfo != null ? applicationInfo.processName : null;
        if (isNullOrNil(str)) {
            str = context.getPackageName();
        }
        context = getProcessName(context);
        if (context == null || context.length() == 0) {
            context = "";
        }
        return str.equals(context);
    }

    public static boolean isInPatchProcess(Context context) {
        Boolean bool = isPatchProcess;
        if (bool != null) {
            return bool.booleanValue();
        }
        isPatchProcess = Boolean.valueOf(getProcessName(context).endsWith(PATCH_PROCESS_NAME));
        return isPatchProcess.booleanValue();
    }

    public static String getCurrentOatMode(Context context, String str) {
        if (str.equals(ShareConstants.CHANING_DEX_OPTIMIZE_PATH)) {
            return isInMainProcess(context) != null ? ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH : ShareConstants.INTERPRET_DEX_OPTIMIZE_PATH;
        } else {
            return str;
        }
    }

    public static void killAllOtherProcess(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            Context<RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.uid == Process.myUid() && runningAppProcessInfo.pid != Process.myPid()) {
                        Process.killProcess(runningAppProcessInfo.pid);
                    }
                }
            }
        }
    }

    public static void killProcessExceptMain(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            List<RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.uid == Process.myUid()) {
                        if (!runningAppProcessInfo.processName.equals(context.getPackageName())) {
                            Process.killProcess(runningAppProcessInfo.pid);
                        }
                    }
                }
            }
        }
    }

    public static String getProcessName(Context context) {
        String str = processName;
        if (str != null) {
            return str;
        }
        processName = getProcessNameInternal(context);
        return processName;
    }

    private static java.lang.String getProcessNameInternal(android.content.Context r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = android.os.Process.myPid();
        r1 = "";
        if (r10 == 0) goto L_0x00c7;
    L_0x0008:
        if (r0 > 0) goto L_0x000c;
    L_0x000a:
        goto L_0x00c7;
    L_0x000c:
        r2 = "activity";
        r10 = r10.getSystemService(r2);
        r10 = (android.app.ActivityManager) r10;
        r2 = "getProcessNameInternal exception:";
        r3 = "Tinker.TinkerInternals";
        r4 = 0;
        r5 = 0;
        if (r10 == 0) goto L_0x0056;
    L_0x001c:
        r10 = r10.getRunningAppProcesses();	 Catch:{ Exception -> 0x003d }
        if (r10 == 0) goto L_0x0056;	 Catch:{ Exception -> 0x003d }
    L_0x0022:
        r10 = r10.iterator();	 Catch:{ Exception -> 0x003d }
    L_0x0026:
        r6 = r10.hasNext();	 Catch:{ Exception -> 0x003d }
        if (r6 == 0) goto L_0x0037;	 Catch:{ Exception -> 0x003d }
    L_0x002c:
        r6 = r10.next();	 Catch:{ Exception -> 0x003d }
        r6 = (android.app.ActivityManager.RunningAppProcessInfo) r6;	 Catch:{ Exception -> 0x003d }
        r7 = r6.pid;	 Catch:{ Exception -> 0x003d }
        if (r7 != r0) goto L_0x0026;	 Catch:{ Exception -> 0x003d }
    L_0x0036:
        goto L_0x0038;	 Catch:{ Exception -> 0x003d }
    L_0x0037:
        r6 = r4;	 Catch:{ Exception -> 0x003d }
    L_0x0038:
        if (r6 == 0) goto L_0x0056;	 Catch:{ Exception -> 0x003d }
    L_0x003a:
        r10 = r6.processName;	 Catch:{ Exception -> 0x003d }
        return r10;
    L_0x003d:
        r10 = move-exception;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r6.append(r2);
        r10 = r10.getMessage();
        r6.append(r10);
        r10 = r6.toString();
        r6 = new java.lang.Object[r5];
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.e(r3, r10, r6);
    L_0x0056:
        r10 = 128; // 0x80 float:1.794E-43 double:6.32E-322;
        r6 = new byte[r10];
        r7 = new java.io.FileInputStream;	 Catch:{ Exception -> 0x00a2 }
        r8 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x00a2 }
        r8.<init>();	 Catch:{ Exception -> 0x00a2 }
        r9 = "/proc/";	 Catch:{ Exception -> 0x00a2 }
        r8.append(r9);	 Catch:{ Exception -> 0x00a2 }
        r8.append(r0);	 Catch:{ Exception -> 0x00a2 }
        r0 = "/cmdline";	 Catch:{ Exception -> 0x00a2 }
        r8.append(r0);	 Catch:{ Exception -> 0x00a2 }
        r0 = r8.toString();	 Catch:{ Exception -> 0x00a2 }
        r7.<init>(r0);	 Catch:{ Exception -> 0x00a2 }
        r0 = r7.read(r6);	 Catch:{ Exception -> 0x009d, all -> 0x009a }
        if (r0 <= 0) goto L_0x0096;	 Catch:{ Exception -> 0x009d, all -> 0x009a }
    L_0x007b:
        r4 = 0;	 Catch:{ Exception -> 0x009d, all -> 0x009a }
    L_0x007c:
        if (r4 >= r0) goto L_0x008d;	 Catch:{ Exception -> 0x009d, all -> 0x009a }
    L_0x007e:
        r8 = r6[r4];	 Catch:{ Exception -> 0x009d, all -> 0x009a }
        r8 = r8 & 255;	 Catch:{ Exception -> 0x009d, all -> 0x009a }
        if (r8 > r10) goto L_0x008c;	 Catch:{ Exception -> 0x009d, all -> 0x009a }
    L_0x0084:
        r8 = r6[r4];	 Catch:{ Exception -> 0x009d, all -> 0x009a }
        if (r8 > 0) goto L_0x0089;	 Catch:{ Exception -> 0x009d, all -> 0x009a }
    L_0x0088:
        goto L_0x008c;	 Catch:{ Exception -> 0x009d, all -> 0x009a }
    L_0x0089:
        r4 = r4 + 1;	 Catch:{ Exception -> 0x009d, all -> 0x009a }
        goto L_0x007c;	 Catch:{ Exception -> 0x009d, all -> 0x009a }
    L_0x008c:
        r0 = r4;	 Catch:{ Exception -> 0x009d, all -> 0x009a }
    L_0x008d:
        r10 = new java.lang.String;	 Catch:{ Exception -> 0x009d, all -> 0x009a }
        r10.<init>(r6, r5, r0);	 Catch:{ Exception -> 0x009d, all -> 0x009a }
        r7.close();	 Catch:{ Exception -> 0x0095 }
    L_0x0095:
        return r10;
    L_0x0096:
        r7.close();	 Catch:{ Exception -> 0x00c0 }
        goto L_0x00c0;
    L_0x009a:
        r10 = move-exception;
        r4 = r7;
        goto L_0x00c1;
    L_0x009d:
        r10 = move-exception;
        r4 = r7;
        goto L_0x00a3;
    L_0x00a0:
        r10 = move-exception;
        goto L_0x00c1;
    L_0x00a2:
        r10 = move-exception;
    L_0x00a3:
        r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x00a0 }
        r0.<init>();	 Catch:{ all -> 0x00a0 }
        r0.append(r2);	 Catch:{ all -> 0x00a0 }
        r10 = r10.getMessage();	 Catch:{ all -> 0x00a0 }
        r0.append(r10);	 Catch:{ all -> 0x00a0 }
        r10 = r0.toString();	 Catch:{ all -> 0x00a0 }
        r0 = new java.lang.Object[r5];	 Catch:{ all -> 0x00a0 }
        com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.e(r3, r10, r0);	 Catch:{ all -> 0x00a0 }
        if (r4 == 0) goto L_0x00c0;
    L_0x00bd:
        r4.close();	 Catch:{ Exception -> 0x00c0 }
    L_0x00c0:
        return r1;
    L_0x00c1:
        if (r4 == 0) goto L_0x00c6;
    L_0x00c3:
        r4.close();	 Catch:{ Exception -> 0x00c6 }
    L_0x00c6:
        throw r10;
    L_0x00c7:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.tk.shareutil.ShareTinkerInternals.getProcessNameInternal(android.content.Context):java.lang.String");
    }

    private static boolean isVmArt(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        if (r4 == 0) goto L_0x002c;
    L_0x0003:
        r1 = "(\\d+)\\.(\\d+)(\\.\\d+)?";
        r1 = java.util.regex.Pattern.compile(r1);
        r4 = r1.matcher(r4);
        r1 = r4.matches();
        if (r1 == 0) goto L_0x002c;
    L_0x0013:
        r1 = 1;
        r2 = r4.group(r1);	 Catch:{ NumberFormatException -> 0x002c }
        r2 = java.lang.Integer.parseInt(r2);	 Catch:{ NumberFormatException -> 0x002c }
        r3 = 2;	 Catch:{ NumberFormatException -> 0x002c }
        r4 = r4.group(r3);	 Catch:{ NumberFormatException -> 0x002c }
        r4 = java.lang.Integer.parseInt(r4);	 Catch:{ NumberFormatException -> 0x002c }
        if (r2 > r3) goto L_0x002b;
    L_0x0027:
        if (r2 != r3) goto L_0x002c;
    L_0x0029:
        if (r4 < r1) goto L_0x002c;
    L_0x002b:
        r0 = 1;
    L_0x002c:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.tk.shareutil.ShareTinkerInternals.isVmArt(java.lang.String):boolean");
    }

    private static boolean isVmJitInternal() {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", new Class[]{String.class});
            String str = (String) declaredMethod.invoke(null, new Object[]{"dalvik.vm.usejit"});
            return !isNullOrNil(str) && isNullOrNil((String) declaredMethod.invoke(null, new Object[]{"dalvik.vm.usejitprofiles"})) && str.equals("true");
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("isVmJitInternal ex:");
            stringBuilder.append(th);
            ShareTinkerLog.e(TAG, stringBuilder.toString(), new Object[0]);
        }
    }

    public static String getExceptionCauseString(Throwable th) {
        if (th == null) {
            return "";
        }
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(byteArrayOutputStream);
        while (true) {
            try {
                Throwable cause = th.getCause();
                if (cause == null) {
                    break;
                }
                th = cause;
            } finally {
                SharePatchFileUtil.closeQuietly(printStream);
            }
        }
        th.printStackTrace(printStream);
        th = toVisualString(byteArrayOutputStream.toString());
        return th;
    }

    public static String toVisualString(String str) {
        if (str == null) {
            return null;
        }
        char[] toCharArray = str.toCharArray();
        if (toCharArray == null) {
            return null;
        }
        Object obj;
        int i = 0;
        while (i < toCharArray.length) {
            if (toCharArray[i] > '') {
                toCharArray[i] = '\u0000';
                obj = 1;
                break;
            }
            i++;
        }
        obj = null;
        if (obj != null) {
            str = new String(toCharArray, 0, i);
        }
        return str;
    }
}
