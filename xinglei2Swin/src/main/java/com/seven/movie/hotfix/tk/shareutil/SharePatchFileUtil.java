package com.seven.movie.hotfix.tk.shareutil;

import android.content.Context;
import android.os.Build;
import android.os.Build.VERSION;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.hotfix.tk.TinkerRuntimeException;
import com.youdao.sdk.app.LanguageUtils;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.zip.ZipFile;

public class SharePatchFileUtil {
    private static final String TAG = "Tinker.PatchFileUtil";
    private static char[] hexDigits = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static File getPatchDirectory(Context context) {
        context = context.getApplicationInfo();
        if (context == null) {
            return null;
        }
        String str = (LanguageUtils.OPPO_PROFILE.equalsIgnoreCase(Build.MANUFACTURER) && VERSION.SDK_INT == 22) ? ShareConstants.PATCH_DIRECTORY_NAME_SPEC : ShareConstants.PATCH_DIRECTORY_NAME;
        return new File(context.dataDir, str);
    }

    public static File getPatchTempDirectory(Context context) {
        context = context.getApplicationInfo();
        if (context == null) {
            return null;
        }
        return new File(context.dataDir, ShareConstants.PATCH_TEMP_DIRECTORY_NAME);
    }

    public static File getPatchLastCrashFile(Context context) {
        context = getPatchTempDirectory(context);
        if (context == null) {
            return null;
        }
        return new File(context, ShareConstants.PATCH_TEMP_LAST_CRASH_NAME);
    }

    public static File getPatchInfoFile(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("/");
        stringBuilder.append(ShareConstants.PATCH_INFO_NAME);
        return new File(stringBuilder.toString());
    }

    public static File getPatchInfoLockFile(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("/");
        stringBuilder.append(ShareConstants.PATCH_INFO_LOCK_NAME);
        return new File(stringBuilder.toString());
    }

    public static String getPatchVersionDirectory(String str) {
        if (str != null) {
            if (str.length() == 32) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(ShareConstants.PATCH_BASE_NAME);
                stringBuilder.append(str.substring(0, 8));
                return stringBuilder.toString();
            }
        }
        return null;
    }

    public static String getPatchVersionFile(String str) {
        if (str != null) {
            if (str.length() == 32) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(getPatchVersionDirectory(str));
                stringBuilder.append(".apk");
                return stringBuilder.toString();
            }
        }
        return null;
    }

    public static boolean checkIfMd5Valid(String str) {
        if (str != null) {
            if (str.length() == 32) {
                return true;
            }
        }
        return null;
    }

    public static String checkTinkerLastUncaughtCrash(Context context) {
        Object bufferedReader;
        context = getPatchLastCrashFile(context);
        if (!isLegalFile(context)) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(context)));
            while (true) {
                try {
                    context = bufferedReader.readLine();
                    if (context != null) {
                        stringBuffer.append(context);
                        stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
                    } else {
                        closeQuietly(bufferedReader);
                        return stringBuffer.toString();
                    }
                } catch (Exception e) {
                    context = e;
                }
            }
        } catch (Exception e2) {
            context = e2;
            bufferedReader = null;
            try {
                String str = TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("checkTinkerLastUncaughtCrash exception: ");
                stringBuilder.append(context);
                ShareTinkerLog.e(str, stringBuilder.toString(), new Object[0]);
                closeQuietly(bufferedReader);
                return null;
            } catch (Throwable th) {
                context = th;
                closeQuietly(bufferedReader);
                throw context;
            }
        } catch (Throwable th2) {
            context = th2;
            bufferedReader = null;
            closeQuietly(bufferedReader);
            throw context;
        }
    }

    @android.annotation.SuppressLint({"NewApi"})
    public static void closeQuietly(java.lang.Object r3) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        if (r3 != 0) goto L_0x0003;
    L_0x0002:
        return;
    L_0x0003:
        r0 = r3 instanceof java.io.Closeable;
        if (r0 == 0) goto L_0x000d;
    L_0x0007:
        r3 = (java.io.Closeable) r3;	 Catch:{ all -> 0x0026 }
        r3.close();	 Catch:{ all -> 0x0026 }
        goto L_0x0026;
    L_0x000d:
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 19;
        if (r0 < r1) goto L_0x001d;
    L_0x0013:
        r0 = r3 instanceof java.lang.AutoCloseable;
        if (r0 == 0) goto L_0x001d;
    L_0x0017:
        r3 = (java.lang.AutoCloseable) r3;	 Catch:{ all -> 0x0026 }
        r3.close();	 Catch:{ all -> 0x0026 }
        goto L_0x0026;
    L_0x001d:
        r0 = r3 instanceof java.util.zip.ZipFile;
        if (r0 == 0) goto L_0x0027;
    L_0x0021:
        r3 = (java.util.zip.ZipFile) r3;	 Catch:{ all -> 0x0026 }
        r3.close();	 Catch:{ all -> 0x0026 }
    L_0x0026:
        return;
    L_0x0027:
        r0 = new java.lang.IllegalArgumentException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "obj: ";
        r1.append(r2);
        r1.append(r3);
        r3 = " cannot be closed.";
        r1.append(r3);
        r3 = r1.toString();
        r0.<init>(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.closeQuietly(java.lang.Object):void");
    }

    public static final boolean isLegalFile(File file) {
        return (file != null && file.exists() && file.canRead() && file.isFile() && file.length() > 0) ? true : null;
    }

    public static final boolean shouldAcceptEvenIfIllegal(File file) {
        Object obj;
        int i;
        Object obj2;
        if (!"vivo".equalsIgnoreCase(Build.MANUFACTURER)) {
            if (!LanguageUtils.OPPO_PROFILE.equalsIgnoreCase(Build.MANUFACTURER)) {
                if (!"meizu".equalsIgnoreCase(Build.MANUFACTURER)) {
                    obj = null;
                    i = VERSION.SDK_INT;
                    if (i < 29 && (i < 28 || VERSION.PREVIEW_SDK_INT == 0)) {
                        if (ShareTinkerInternals.isArkHotRuning()) {
                            obj2 = null;
                            if (file.exists()) {
                                if (file.length() != 0) {
                                    file = null;
                                    if ((obj == null || r3 != null) && r8 != null) {
                                        return true;
                                    }
                                    return false;
                                }
                            }
                            file = true;
                            if (obj == null) {
                            }
                            return true;
                        }
                    }
                    obj2 = 1;
                    if (file.exists()) {
                        if (file.length() != 0) {
                            file = null;
                            if (obj == null) {
                            }
                            return true;
                        }
                    }
                    file = true;
                    if (obj == null) {
                    }
                    return true;
                }
            }
        }
        obj = 1;
        i = VERSION.SDK_INT;
        if (ShareTinkerInternals.isArkHotRuning()) {
            obj2 = null;
            if (file.exists()) {
                if (file.length() != 0) {
                    file = null;
                    if (obj == null) {
                    }
                    return true;
                }
            }
            file = true;
            if (obj == null) {
            }
            return true;
        }
        obj2 = 1;
        if (file.exists()) {
            if (file.length() != 0) {
                file = null;
                if (obj == null) {
                }
                return true;
            }
        }
        file = true;
        if (obj == null) {
        }
        return true;
    }

    public static long getFileOrDirectorySize(File file) {
        long j = 0;
        if (file != null) {
            if (file.exists()) {
                if (file.isFile()) {
                    return file.length();
                }
                file = file.listFiles();
                if (file != null) {
                    for (File file2 : file) {
                        long fileOrDirectorySize;
                        if (file2.isDirectory()) {
                            fileOrDirectorySize = getFileOrDirectorySize(file2);
                        } else {
                            fileOrDirectorySize = file2.length();
                        }
                        j += fileOrDirectorySize;
                    }
                }
            }
        }
        return j;
    }

    public static final boolean safeDeleteFile(File file) {
        boolean z = true;
        if (file == null) {
            return true;
        }
        if (file.exists()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("safeDeleteFile, try to delete path: ");
            stringBuilder.append(file.getPath());
            String stringBuilder2 = stringBuilder.toString();
            Object[] objArr = new Object[0];
            String str = TAG;
            ShareTinkerLog.i(str, stringBuilder2, objArr);
            z = file.delete();
            if (!z) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Failed to delete file, try to delete when exit. path: ");
                stringBuilder3.append(file.getPath());
                ShareTinkerLog.e(str, stringBuilder3.toString(), new Object[0]);
                file.deleteOnExit();
            }
        }
        return z;
    }

    public static final boolean deleteDir(String str) {
        return str == null ? null : deleteDir(new File(str));
    }

    public static final boolean deleteDir(File file) {
        int i = 0;
        if (file != null) {
            if (file.exists()) {
                if (file.isFile()) {
                    safeDeleteFile(file);
                } else if (file.isDirectory()) {
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        int length = listFiles.length;
                        while (i < length) {
                            deleteDir(listFiles[i]);
                            i++;
                        }
                        safeDeleteFile(file);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean verifyFileMd5(File file, String str) {
        if (str == null) {
            return false;
        }
        file = getMD5(file);
        if (file == null) {
            return false;
        }
        return str.equals(file);
    }

    public static boolean isRawDexFile(String str) {
        return str == null ? null : str.endsWith(ShareConstants.DEX_SUFFIX);
    }

    public static boolean verifyDexFileMd5(File file, String str) {
        return verifyDexFileMd5(file, ShareConstants.DEX_IN_JAR, str);
    }

    public static boolean verifyDexFileMd5(File file, String str, String str2) {
        String str3 = TAG;
        if (!(file == null || str2 == null)) {
            if (str != null) {
                if (isRawDexFile(file.getName())) {
                    file = getMD5(file);
                } else {
                    Object obj = null;
                    ZipFile zipFile;
                    try {
                        zipFile = new ZipFile(file);
                        try {
                            str = zipFile.getEntry(str);
                            if (str == null) {
                                str = new StringBuilder();
                                str.append("There's no entry named: classes.dex in ");
                                str.append(file.getAbsolutePath());
                                ShareTinkerLog.e(str3, str.toString(), new Object[0]);
                                closeZip(zipFile);
                                return false;
                            }
                            obj = zipFile.getInputStream(str);
                            str = getMD5((InputStream) obj);
                            closeQuietly(obj);
                            file = str;
                            closeZip(zipFile);
                        } catch (Throwable th) {
                            str = th;
                            try {
                                str2 = new StringBuilder();
                                str2.append("Bad dex jar file: ");
                                str2.append(file.getAbsolutePath());
                                ShareTinkerLog.e(str3, str2.toString(), new Object[]{str});
                                return false;
                            } finally {
                                closeZip(zipFile);
                            }
                        }
                    } catch (Throwable th2) {
                        str = th2;
                        zipFile = null;
                        str2 = new StringBuilder();
                        str2.append("Bad dex jar file: ");
                        str2.append(file.getAbsolutePath());
                        ShareTinkerLog.e(str3, str2.toString(), new Object[]{str});
                        return false;
                    }
                }
                return str2.equals(file);
            }
        }
        return false;
    }

    public static void copyFileUsingStream(File file, File file2) throws IOException {
        Object fileInputStream;
        if (isLegalFile(file)) {
            if (file2 != null) {
                if (!file.getAbsolutePath().equals(file2.getAbsolutePath())) {
                    File parentFile = file2.getParentFile();
                    if (!(parentFile == null || parentFile.exists())) {
                        parentFile.mkdirs();
                    }
                    Object obj = null;
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            file = new FileOutputStream(file2, false);
                        } catch (Throwable th) {
                            file2 = th;
                            closeQuietly(fileInputStream);
                            closeQuietly(obj);
                            throw file2;
                        }
                        try {
                            file2 = new byte[16384];
                            while (true) {
                                int read = fileInputStream.read(file2);
                                if (read > 0) {
                                    file.write(file2, 0, read);
                                } else {
                                    closeQuietly(fileInputStream);
                                    closeQuietly(file);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            file2 = th2;
                            obj = file;
                            closeQuietly(fileInputStream);
                            closeQuietly(obj);
                            throw file2;
                        }
                    } catch (Throwable th3) {
                        file2 = th3;
                        fileInputStream = null;
                        closeQuietly(fileInputStream);
                        closeQuietly(obj);
                        throw file2;
                    }
                }
            }
        }
    }

    public static String loadDigestes(JarFile jarFile, JarEntry jarEntry) throws Exception {
        StringBuilder stringBuilder = new StringBuilder();
        Object obj = null;
        try {
            jarFile = jarFile.getInputStream(jarEntry);
            jarEntry = new byte[16384];
            InputStream bufferedInputStream = new BufferedInputStream(jarFile);
            while (true) {
                try {
                    jarFile = bufferedInputStream.read(jarEntry);
                    if (jarFile > null) {
                        stringBuilder.append(new String(jarEntry, 0, jarFile));
                    } else {
                        closeQuietly(bufferedInputStream);
                        return stringBuilder.toString();
                    }
                } catch (Throwable th) {
                    jarFile = th;
                    obj = bufferedInputStream;
                }
            }
        } catch (Throwable th2) {
            jarFile = th2;
            closeQuietly(obj);
            throw jarFile;
        }
    }

    public static final java.lang.String getMD5(java.io.InputStream r7) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 0;
        if (r7 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = new java.io.BufferedInputStream;	 Catch:{ Exception -> 0x004a }
        r1.<init>(r7);	 Catch:{ Exception -> 0x004a }
        r7 = "MD5";	 Catch:{ Exception -> 0x004a }
        r7 = java.security.MessageDigest.getInstance(r7);	 Catch:{ Exception -> 0x004a }
        r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x004a }
        r3 = 32;	 Catch:{ Exception -> 0x004a }
        r2.<init>(r3);	 Catch:{ Exception -> 0x004a }
        r3 = 102400; // 0x19000 float:1.43493E-40 double:5.05923E-319;	 Catch:{ Exception -> 0x004a }
        r3 = new byte[r3];	 Catch:{ Exception -> 0x004a }
    L_0x001b:
        r4 = r1.read(r3);	 Catch:{ Exception -> 0x004a }
        r5 = -1;	 Catch:{ Exception -> 0x004a }
        r6 = 0;	 Catch:{ Exception -> 0x004a }
        if (r4 == r5) goto L_0x0027;	 Catch:{ Exception -> 0x004a }
    L_0x0023:
        r7.update(r3, r6, r4);	 Catch:{ Exception -> 0x004a }
        goto L_0x001b;	 Catch:{ Exception -> 0x004a }
    L_0x0027:
        r7 = r7.digest();	 Catch:{ Exception -> 0x004a }
    L_0x002b:
        r1 = r7.length;	 Catch:{ Exception -> 0x004a }
        if (r6 >= r1) goto L_0x0045;	 Catch:{ Exception -> 0x004a }
    L_0x002e:
        r1 = r7[r6];	 Catch:{ Exception -> 0x004a }
        r1 = r1 & 255;	 Catch:{ Exception -> 0x004a }
        r1 = r1 + 256;	 Catch:{ Exception -> 0x004a }
        r3 = 16;	 Catch:{ Exception -> 0x004a }
        r1 = java.lang.Integer.toString(r1, r3);	 Catch:{ Exception -> 0x004a }
        r3 = 1;	 Catch:{ Exception -> 0x004a }
        r1 = r1.substring(r3);	 Catch:{ Exception -> 0x004a }
        r2.append(r1);	 Catch:{ Exception -> 0x004a }
        r6 = r6 + 1;	 Catch:{ Exception -> 0x004a }
        goto L_0x002b;	 Catch:{ Exception -> 0x004a }
    L_0x0045:
        r7 = r2.toString();	 Catch:{ Exception -> 0x004a }
        return r7;
    L_0x004a:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.getMD5(java.io.InputStream):java.lang.String");
    }

    public static java.lang.String getMD5(byte[] r8) {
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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = "MD5";	 Catch:{ Exception -> 0x0037 }
        r0 = java.security.MessageDigest.getInstance(r0);	 Catch:{ Exception -> 0x0037 }
        r0.update(r8);	 Catch:{ Exception -> 0x0037 }
        r8 = r0.digest();	 Catch:{ Exception -> 0x0037 }
        r0 = r8.length;	 Catch:{ Exception -> 0x0037 }
        r1 = r0 * 2;	 Catch:{ Exception -> 0x0037 }
        r1 = new char[r1];	 Catch:{ Exception -> 0x0037 }
        r2 = 0;	 Catch:{ Exception -> 0x0037 }
        r3 = 0;	 Catch:{ Exception -> 0x0037 }
    L_0x0014:
        if (r2 >= r0) goto L_0x0031;	 Catch:{ Exception -> 0x0037 }
    L_0x0016:
        r4 = r8[r2];	 Catch:{ Exception -> 0x0037 }
        r5 = r3 + 1;	 Catch:{ Exception -> 0x0037 }
        r6 = hexDigits;	 Catch:{ Exception -> 0x0037 }
        r7 = r4 >>> 4;	 Catch:{ Exception -> 0x0037 }
        r7 = r7 & 15;	 Catch:{ Exception -> 0x0037 }
        r6 = r6[r7];	 Catch:{ Exception -> 0x0037 }
        r1[r3] = r6;	 Catch:{ Exception -> 0x0037 }
        r3 = r5 + 1;	 Catch:{ Exception -> 0x0037 }
        r6 = hexDigits;	 Catch:{ Exception -> 0x0037 }
        r4 = r4 & 15;	 Catch:{ Exception -> 0x0037 }
        r4 = r6[r4];	 Catch:{ Exception -> 0x0037 }
        r1[r5] = r4;	 Catch:{ Exception -> 0x0037 }
        r2 = r2 + 1;	 Catch:{ Exception -> 0x0037 }
        goto L_0x0014;	 Catch:{ Exception -> 0x0037 }
    L_0x0031:
        r8 = new java.lang.String;	 Catch:{ Exception -> 0x0037 }
        r8.<init>(r1);	 Catch:{ Exception -> 0x0037 }
        return r8;
    L_0x0037:
        r8 = 0;
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.hotfix.tk.shareutil.SharePatchFileUtil.getMD5(byte[]):java.lang.String");
    }

    public static String getMD5(File file) {
        Object fileInputStream;
        if (file != null) {
            if (file.exists()) {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        file = getMD5((InputStream) fileInputStream);
                        closeQuietly(fileInputStream);
                        return file;
                    } catch (Exception e) {
                        file = e;
                        try {
                            ShareTinkerLog.e(TAG, file.getMessage(), new Object[0]);
                            closeQuietly(fileInputStream);
                            return null;
                        } catch (Throwable th) {
                            file = th;
                            closeQuietly(fileInputStream);
                            throw file;
                        }
                    }
                } catch (Exception e2) {
                    file = e2;
                    fileInputStream = null;
                    ShareTinkerLog.e(TAG, file.getMessage(), new Object[0]);
                    closeQuietly(fileInputStream);
                    return null;
                } catch (Throwable th2) {
                    file = th2;
                    fileInputStream = null;
                    closeQuietly(fileInputStream);
                    throw file;
                }
            }
        }
        return null;
    }

    public static String optimizedPathFor(File file, File file2) {
        int lastIndexOf;
        if (ShareTinkerInternals.isAfterAndroidO()) {
            try {
                file2 = ShareTinkerInternals.getCurrentInstructionSet();
                File parentFile = file.getParentFile();
                file = file.getName();
                lastIndexOf = file.lastIndexOf(46);
                if (lastIndexOf > 0) {
                    file = file.substring(0, lastIndexOf);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(parentFile.getAbsolutePath());
                stringBuilder.append("/oat/");
                stringBuilder.append(file2);
                stringBuilder.append("/");
                stringBuilder.append(file);
                stringBuilder.append(ShareConstants.ODEX_SUFFIX);
                return stringBuilder.toString();
            } catch (File file3) {
                throw new TinkerRuntimeException("getCurrentInstructionSet fail:", file3);
            }
        }
        file3 = file3.getName();
        String str = ShareConstants.DEX_SUFFIX;
        if (!file3.endsWith(str)) {
            lastIndexOf = file3.lastIndexOf(".");
            if (lastIndexOf < 0) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(file3);
                stringBuilder.append(str);
                file3 = stringBuilder.toString();
            } else {
                StringBuilder stringBuilder2 = new StringBuilder(lastIndexOf + 4);
                stringBuilder2.append(file3, 0, lastIndexOf);
                stringBuilder2.append(str);
                file3 = stringBuilder2.toString();
            }
        }
        return new File(file2, file3).getPath();
    }

    public static void closeZip(ZipFile zipFile) {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (ZipFile zipFile2) {
                ShareTinkerLog.w(TAG, "Failed to close resource", zipFile2);
            }
        }
    }

    public static boolean checkResourceArscMd5(File file, String str) {
        ZipFile zipFile;
        String str2 = TAG;
        try {
            zipFile = new ZipFile(file);
            try {
                file = zipFile.getEntry(ShareConstants.RES_ARSC);
                if (file == null) {
                    ShareTinkerLog.i(str2, "checkResourceArscMd5 resources.arsc not found", new Object[0]);
                    closeZip(zipFile);
                    return false;
                }
                InputStream inputStream = zipFile.getInputStream(file);
                file = getMD5(inputStream);
                if (file == null || file.equals(str) == null) {
                    closeQuietly(inputStream);
                    closeZip(zipFile);
                    return false;
                }
                closeQuietly(inputStream);
                closeZip(zipFile);
                return true;
            } catch (Throwable th) {
                file = th;
                try {
                    str = new StringBuilder();
                    str.append("checkResourceArscMd5 throwable:");
                    str.append(file.getMessage());
                    ShareTinkerLog.i(str2, str.toString(), new Object[0]);
                    closeZip(zipFile);
                    return false;
                } catch (Throwable th2) {
                    closeZip(zipFile);
                }
            }
        } catch (Throwable th3) {
            file = th3;
            zipFile = null;
            str = new StringBuilder();
            str.append("checkResourceArscMd5 throwable:");
            str.append(file.getMessage());
            ShareTinkerLog.i(str2, str.toString(), new Object[0]);
            closeZip(zipFile);
            return false;
        }
    }

    public static void ensureFileDirectory(File file) {
        if (file != null) {
            file = file.getParentFile();
            if (!file.exists()) {
                file.mkdirs();
            }
        }
    }
}
