package com.seven.movie.hotfix.tk.shareutil;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Process;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.UByte;

/* loaded from: classes12.dex */
public class ShareTinkerInternals {
    private static final String PATCH_PROCESS_NAME = ":patch";
    private static final String SAFEMODE_COUNT_REC_PREFIX = "safemode_count_rec_";
    private static final String TAG = "Tinker.TinkerInternals";
    private static final boolean VM_IS_ART = isVmArt(System.getProperty("java.vm.version"));
    private static final boolean VM_IS_JIT = isVmJitInternal();
    private static Boolean isPatchProcess = null;
    private static Boolean isARKHotRunning = null;
    private static String processName = null;
    private static String tinkerID = null;
    private static String currentInstructionSet = null;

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
                return NodeValue.MetaData.RESOURCE;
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
        return VM_IS_ART || Build.VERSION.SDK_INT >= 21;
    }

    public static boolean isVmJit() {
        return VM_IS_JIT && Build.VERSION.SDK_INT < 24;
    }

    public static boolean isArkHotRuning() {
        Boolean bool = isARKHotRunning;
        if (bool != null) {
            return bool.booleanValue();
        }
        isARKHotRunning = false;
        try {
            Method declaredMethod = ClassLoader.getSystemClassLoader().getParent().loadClass("com.huawei.ark.app.ArkApplicationInfo").getDeclaredMethod("isRunningInArk", new Class[0]);
            declaredMethod.setAccessible(true);
            isARKHotRunning = (Boolean) declaredMethod.invoke(null, new Object[0]);
        } catch (ClassNotFoundException unused) {
            ShareTinkerLog.i(TAG, "class not found exception", new Object[0]);
        } catch (IllegalAccessException unused2) {
            ShareTinkerLog.i(TAG, "illegal access exception", new Object[0]);
        } catch (IllegalArgumentException unused3) {
            ShareTinkerLog.i(TAG, "illegal argument exception", new Object[0]);
        } catch (NoSuchMethodException unused4) {
            ShareTinkerLog.i(TAG, "no such method exception", new Object[0]);
        } catch (SecurityException unused5) {
            ShareTinkerLog.i(TAG, "security exception", new Object[0]);
        } catch (InvocationTargetException unused6) {
            ShareTinkerLog.i(TAG, "invocation target exception", new Object[0]);
        }
        return isARKHotRunning.booleanValue();
    }

    public static boolean isAfterAndroidO() {
        return Build.VERSION.SDK_INT > 25;
    }

    public static String getCurrentInstructionSet() throws Exception {
        String str = currentInstructionSet;
        if (str != null) {
            return str;
        }
        currentInstructionSet = (String) Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("getCurrentInstructionSet", new Class[0]).invoke(null, new Object[0]);
        ShareTinkerLog.d(TAG, "getCurrentInstructionSet:" + currentInstructionSet, new Object[0]);
        return currentInstructionSet;
    }

    public static boolean isSystemOTA(String str) {
        String str2 = Build.FINGERPRINT;
        if (str == null || str.equals("") || str2 == null || str2.equals("")) {
            ShareTinkerLog.d(TAG, "fingerprint empty:" + str + ",current:" + str2, new Object[0]);
            return false;
        } else if (str.equals(str2)) {
            ShareTinkerLog.d(TAG, "same fingerprint:" + str2, new Object[0]);
            return false;
        } else {
            ShareTinkerLog.d(TAG, "system OTA,fingerprint not equal:" + str + "," + str2, new Object[0]);
            return true;
        }
    }

    public static boolean isNullOrNil(String str) {
        return str == null || str.length() <= 0;
    }

    public static int checkTinkerPackage(Context context, int i, File file, ShareSecurityCheck shareSecurityCheck) {
        int checkSignatureAndTinkerID = checkSignatureAndTinkerID(context, file, shareSecurityCheck);
        return checkSignatureAndTinkerID == 0 ? checkPackageAndTinkerFlag(shareSecurityCheck, i) : checkSignatureAndTinkerID;
    }

    public static int checkSignatureAndTinkerID(Context context, File file, ShareSecurityCheck shareSecurityCheck) {
        if (!shareSecurityCheck.verifyPatchMetaSignature(file)) {
            return -1;
        }
        String manifestTinkerID = getManifestTinkerID(context);
        if (manifestTinkerID == null) {
            return -5;
        }
        HashMap<String, String> packagePropertiesIfPresent = shareSecurityCheck.getPackagePropertiesIfPresent();
        if (packagePropertiesIfPresent == null) {
            return -2;
        }
        String str = packagePropertiesIfPresent.get(ShareConstants.TINKER_ID);
        if (str == null) {
            return -6;
        }
        if (manifestTinkerID.equals(str)) {
            return 0;
        }
        ShareTinkerLog.e(TAG, "tinkerId in patch is not matched with the one in base pack, base: %s, patch: %s.", manifestTinkerID, str);
        return -7;
    }

    public static int checkPackageAndTinkerFlag(ShareSecurityCheck shareSecurityCheck, int i) {
        if (isTinkerEnabledAll(i)) {
            return 0;
        }
        HashMap<String, String> metaContentMap = shareSecurityCheck.getMetaContentMap();
        if (!isTinkerEnabledForDex(i) && metaContentMap.containsKey(ShareConstants.DEX_META_FILE)) {
            return -9;
        }
        if (isTinkerEnabledForNativeLib(i) || !metaContentMap.containsKey(ShareConstants.SO_META_FILE)) {
            return (isTinkerEnabledForResource(i) || !metaContentMap.containsKey(ShareConstants.RES_META_FILE)) ? 0 : -9;
        }
        return -9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [long] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Properties fastGetPatchPackageMeta(java.io.File r8) {
        /*
            r0 = 0
            java.lang.String r1 = "Tinker.TinkerInternals"
            r2 = 0
            if (r8 == 0) goto L_0x0075
            boolean r3 = r8.isFile()
            if (r3 == 0) goto L_0x0075
            long r3 = r8.length()
            r5 = 0
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x0017
            goto L_0x0075
        L_0x0017:
            java.util.zip.ZipFile r3 = new java.util.zip.ZipFile     // Catch: all -> 0x004e, IOException -> 0x0051
            r3.<init>(r8)     // Catch: all -> 0x004e, IOException -> 0x0051
            java.lang.String r8 = "assets/package_meta.txt"
            java.util.zip.ZipEntry r8 = r3.getEntry(r8)     // Catch: all -> 0x004a, IOException -> 0x004c
            if (r8 != 0) goto L_0x002f
            java.lang.String r8 = "patch meta entry not found"
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch: all -> 0x004a, IOException -> 0x004c
            com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.e(r1, r8, r4)     // Catch: all -> 0x004a, IOException -> 0x004c
            com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeZip(r3)
            return r2
        L_0x002f:
            java.io.InputStream r8 = r3.getInputStream(r8)     // Catch: all -> 0x0044
            java.util.Properties r4 = new java.util.Properties     // Catch: all -> 0x0042
            r4.<init>()     // Catch: all -> 0x0042
            r4.load(r8)     // Catch: all -> 0x0042
            com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeQuietly(r8)     // Catch: all -> 0x004a, IOException -> 0x004c
            com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeZip(r3)
            return r4
        L_0x0042:
            r4 = move-exception
            goto L_0x0046
        L_0x0044:
            r4 = move-exception
            r8 = r2
        L_0x0046:
            com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeQuietly(r8)     // Catch: all -> 0x004a, IOException -> 0x004c
            throw r4     // Catch: all -> 0x004a, IOException -> 0x004c
        L_0x004a:
            r8 = move-exception
            goto L_0x0071
        L_0x004c:
            r8 = move-exception
            goto L_0x0053
        L_0x004e:
            r8 = move-exception
            r3 = r2
            goto L_0x0071
        L_0x0051:
            r8 = move-exception
            r3 = r2
        L_0x0053:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x004a
            r4.<init>()     // Catch: all -> 0x004a
            java.lang.String r5 = "fastGetPatchPackageMeta exception:"
            r4.append(r5)     // Catch: all -> 0x004a
            java.lang.String r8 = r8.getMessage()     // Catch: all -> 0x004a
            r4.append(r8)     // Catch: all -> 0x004a
            java.lang.String r8 = r4.toString()     // Catch: all -> 0x004a
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: all -> 0x004a
            com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.e(r1, r8, r0)     // Catch: all -> 0x004a
            com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeZip(r3)
            return r2
        L_0x0071:
            com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeZip(r3)
            throw r8
        L_0x0075:
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.String r0 = "patchFile is illegal"
            com.seven.movie.hotfix.tk.shareutil.ShareTinkerLog.e(r1, r0, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.tk.shareutil.ShareTinkerInternals.fastGetPatchPackageMeta(java.io.File):java.util.Properties");
    }

    public static String getManifestTinkerID(Context context) {
        String str = tinkerID;
        if (str != null) {
            return str;
        }
        try {
            Object obj = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(ShareConstants.TINKER_ID);
            if (obj != null) {
                tinkerID = String.valueOf(obj);
            } else {
                tinkerID = null;
            }
            return tinkerID;
        } catch (Exception e) {
            ShareTinkerLog.e(TAG, "getManifestTinkerID exception:" + e.getMessage(), new Object[0]);
            return null;
        }
    }

    public static void setTinkerDisableWithSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(ShareConstants.TINKER_SHARE_PREFERENCE_CONFIG, 4);
        sharedPreferences.edit().putBoolean(getTinkerSwitchSPKey(context), false).commit();
    }

    public static boolean isTinkerEnableWithSharedPreferences(Context context) {
        if (context == null) {
            return false;
        }
        return context.getSharedPreferences(ShareConstants.TINKER_SHARE_PREFERENCE_CONFIG, 4).getBoolean(getTinkerSwitchSPKey(context), true);
    }

    private static String getTinkerSwitchSPKey(Context context) {
        String manifestTinkerID = getManifestTinkerID(context);
        if (isNullOrNil(manifestTinkerID)) {
            manifestTinkerID = "@@";
        }
        return "tinker_enable_v2.0.0_" + manifestTinkerID;
    }

    public static int getSafeModeCount(Context context) {
        String str = SAFEMODE_COUNT_REC_PREFIX + getProcessName(context);
        DataInputStream dataInputStream = null;
        try {
            dataInputStream = new DataInputStream(new FileInputStream(new File(SharePatchFileUtil.getPatchDirectory(context), str)));
        } catch (Throwable unused) {
        }
        try {
            String readUTF = dataInputStream.readUTF();
            if (!"safe_mode_count_v2.0.0".equals(readUTF)) {
                ShareTinkerLog.w(TAG, "getSafeModeCount: key is not equal, expt: %s, actul: %s, return 0 instead.", "safe_mode_count_v2.0.0", readUTF);
                return 0;
            }
            int readInt = dataInputStream.readInt();
            ShareTinkerLog.i(TAG, "getSafeModeCount: count: %s", Integer.valueOf(readInt));
            return readInt;
        } catch (Throwable unused2) {
            try {
                ShareTinkerLog.w(TAG, "getSafeModeCount: recFileName:" + str + " failed, return 0 instead.", new Object[0]);
                return 0;
            } finally {
                SharePatchFileUtil.closeQuietly(dataInputStream);
            }
        }
    }

    public static void setSafeModeCount(Context context, int i) {
        String str = SAFEMODE_COUNT_REC_PREFIX + getProcessName(context);
        File file = new File(SharePatchFileUtil.getPatchDirectory(context), str);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        DataOutputStream dataOutputStream = null;
        try {
            dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        } catch (Throwable unused) {
        }
        try {
            dataOutputStream.writeUTF("safe_mode_count_v2.0.0");
            dataOutputStream.writeInt(i);
            ShareTinkerLog.i(TAG, "setSafeModeCount: count: %s", Integer.valueOf(i));
        } catch (Throwable unused2) {
            try {
                ShareTinkerLog.w(TAG, "setSafeModeCount: recFileName:" + str + " failed, return 0 instead.", new Object[0]);
            } finally {
                SharePatchFileUtil.closeQuietly(dataOutputStream);
            }
        }
    }

    public static boolean isInMainProcess(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String str = applicationInfo != null ? applicationInfo.processName : null;
        if (isNullOrNil(str)) {
            str = context.getPackageName();
        }
        String processName2 = getProcessName(context);
        if (processName2 == null || processName2.length() == 0) {
            processName2 = "";
        }
        return str.equals(processName2);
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
        return str.equals(ShareConstants.CHANING_DEX_OPTIMIZE_PATH) ? isInMainProcess(context) ? ShareConstants.DEFAULT_DEX_OPTIMIZE_PATH : ShareConstants.INTERPRET_DEX_OPTIMIZE_PATH : str;
    }

    public static void killAllOtherProcess(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null)) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.uid == Process.myUid() && runningAppProcessInfo.pid != Process.myPid()) {
                    Process.killProcess(runningAppProcessInfo.pid);
                }
            }
        }
    }

    public static void killProcessExceptMain(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (!(activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null)) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.uid == Process.myUid() && !runningAppProcessInfo.processName.equals(context.getPackageName())) {
                    Process.killProcess(runningAppProcessInfo.pid);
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

    private static String getProcessNameInternal(Context context) {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo;
        Exception e;
        FileInputStream fileInputStream;
        int read;
        int myPid = Process.myPid();
        if (context == null || myPid <= 0) {
            return "";
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        FileInputStream fileInputStream2 = null;
        if (activityManager != null) {
            try {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
                if (runningAppProcesses != null) {
                    Iterator<ActivityManager.RunningAppProcessInfo> it2 = runningAppProcesses.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            runningAppProcessInfo = null;
                            break;
                        }
                        runningAppProcessInfo = it2.next();
                        if (runningAppProcessInfo.pid == myPid) {
                            break;
                        }
                    }
                    if (runningAppProcessInfo != null) {
                        return runningAppProcessInfo.processName;
                    }
                }
            } catch (Exception e2) {
                ShareTinkerLog.e(TAG, "getProcessNameInternal exception:" + e2.getMessage(), new Object[0]);
            }
        }
        byte[] bArr = new byte[128];
        try {
            try {
                try {
                    fileInputStream = new FileInputStream("/proc/" + myPid + "/cmdline");
                } catch (Exception unused) {
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            read = fileInputStream.read(bArr);
        } catch (Exception e4) {
            e = e4;
            fileInputStream2 = fileInputStream;
            ShareTinkerLog.e(TAG, "getProcessNameInternal exception:" + e.getMessage(), new Object[0]);
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        if (read > 0) {
            for (int i = 0; i < read; i++) {
                if ((bArr[i] & UByte.MAX_VALUE) <= 128 && bArr[i] > 0) {
                }
                read = i;
                break;
            }
            String str = new String(bArr, 0, read);
            try {
                fileInputStream.close();
            } catch (Exception unused3) {
            }
            return str;
        }
        fileInputStream.close();
        return "";
    }

    private static boolean isVmArt(String str) {
        if (str == null) {
            return false;
        }
        Matcher matcher = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(str);
        if (!matcher.matches()) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt(matcher.group(1));
            return parseInt > 2 || (parseInt == 2 && Integer.parseInt(matcher.group(2)) >= 1);
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private static boolean isVmJitInternal() {
        try {
            Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class);
            String str = (String) declaredMethod.invoke(null, "dalvik.vm.usejit");
            String str2 = (String) declaredMethod.invoke(null, "dalvik.vm.usejitprofiles");
            if (!isNullOrNil(str) && isNullOrNil(str2)) {
                if (str.equals("true")) {
                    return true;
                }
            }
        } catch (Throwable th) {
            ShareTinkerLog.e(TAG, "isVmJitInternal ex:" + th, new Object[0]);
        }
        return false;
    }

    public static String getExceptionCauseString(Throwable th) {
        if (th == null) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(byteArrayOutputStream);
        while (true) {
            try {
                Throwable cause = th.getCause();
                if (cause == null) {
                    th.printStackTrace(printStream);
                    return toVisualString(byteArrayOutputStream.toString());
                }
                th = cause;
            } finally {
                SharePatchFileUtil.closeQuietly(printStream);
            }
        }
    }

    public static String toVisualString(String str) {
        char[] charArray;
        boolean z;
        if (str == null || (charArray = str.toCharArray()) == null) {
            return null;
        }
        int i = 0;
        while (true) {
            if (i >= charArray.length) {
                z = false;
                break;
            } else if (charArray[i] > 127) {
                charArray[i] = 0;
                z = true;
                break;
            } else {
                i++;
            }
        }
        return z ? new String(charArray, 0, i) : str;
    }
}
