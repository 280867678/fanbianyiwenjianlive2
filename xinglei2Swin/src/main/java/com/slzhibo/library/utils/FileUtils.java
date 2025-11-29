package com.slzhibo.library.utils;

import android.text.TextUtils;
import com.blankj.utilcode.constant.RegexConstants;
import com.blankj.utilcode.util.FileIOUtils;
import com.blankj.utilcode.util.ZipUtils;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import org.apache.commons.compress.utils.CharsetNames;
import org.eclipse.jetty.http.HttpHeaders;

public class FileUtils {
    private static final char[] HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final String LINE_SEP = System.getProperty("line.separator");
    public static final int MODE_COVER = 1;
    public static final int MODE_UNCOVER = 0;
    private static final String TAG_KGMP3HASH = "kgmp3hash";
    private static final int TAG_KGMP3HASH_LENGTH = 41;
    private static final Charset UTF_8 = StandardCharsets.UTF_8;

    public interface OnReplaceListener {
        boolean onReplace();
    }

    private FileUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static File getFileByPath(String str) {
        return isSpace(str) ? null : new File(str);
    }

    public static boolean isFileExists(String str) {
        return isFileExists(getFileByPath(str));
    }

    public static boolean isFileExists(File file) {
        return (file == null || file.exists() == null) ? null : true;
    }

    public static boolean rename(String str, String str2) {
        return rename(getFileByPath(str), str2);
    }

    public static boolean rename(File file, String str) {
        boolean z = false;
        if (file == null || !file.exists() || isSpace(str)) {
            return false;
        }
        if (str.equals(file.getName())) {
            return true;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(file.getParent());
        stringBuilder.append(File.separator);
        stringBuilder.append(str);
        File file2 = new File(stringBuilder.toString());
        if (file2.exists() == null && file.renameTo(file2) != null) {
            z = true;
        }
        return z;
    }

    public static boolean isDir(String str) {
        return isDir(getFileByPath(str));
    }

    public static boolean isDir(File file) {
        return (file == null || !file.exists() || file.isDirectory() == null) ? null : true;
    }

    public static boolean isFile(String str) {
        return isFile(getFileByPath(str));
    }

    public static boolean isFile(File file) {
        return (file == null || !file.exists() || file.isFile() == null) ? null : true;
    }

    public static boolean createOrExistsDir(String str) {
        return createOrExistsDir(getFileByPath(str));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean createOrExistsDir(java.io.File r1) {
        /*
        if (r1 == 0) goto L_0x0017;
    L_0x0002:
        r0 = r1.exists();
        if (r0 == 0) goto L_0x000f;
    L_0x0008:
        r1 = r1.isDirectory();
        if (r1 == 0) goto L_0x0017;
    L_0x000e:
        goto L_0x0015;
    L_0x000f:
        r1 = r1.mkdirs();
        if (r1 == 0) goto L_0x0017;
    L_0x0015:
        r1 = 1;
        goto L_0x0018;
    L_0x0017:
        r1 = 0;
    L_0x0018:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.FileUtils.createOrExistsDir(java.io.File):boolean");
    }

    public static boolean createOrExistsFile(String str) {
        return createOrExistsFile(getFileByPath(str));
    }

    public static boolean createOrExistsFile(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!createOrExistsDir(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (File file2) {
            file2.printStackTrace();
            return false;
        }
    }

    public static boolean createFileByDeleteOldFile(String str) {
        return createFileByDeleteOldFile(getFileByPath(str));
    }

    public static boolean createFileByDeleteOldFile(File file) {
        if (file == null) {
            return false;
        }
        if ((file.exists() && !file.delete()) || !createOrExistsDir(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (File file2) {
            file2.printStackTrace();
            return false;
        }
    }

    public static boolean copyDir(String str, String str2) {
        return copyDir(getFileByPath(str), getFileByPath(str2));
    }

    public static boolean copyDir(String str, String str2, OnReplaceListener onReplaceListener) {
        return copyDir(getFileByPath(str), getFileByPath(str2), onReplaceListener);
    }

    public static boolean copyDir(File file, File file2) {
        return copyOrMoveDir(file, file2, false);
    }

    public static boolean copyDir(File file, File file2, OnReplaceListener onReplaceListener) {
        return copyOrMoveDir(file, file2, onReplaceListener, false);
    }

    public static boolean copyFile(String str, String str2) {
        return copyFile(getFileByPath(str), getFileByPath(str2));
    }

    public static boolean copyFile(String str, String str2, OnReplaceListener onReplaceListener) {
        return copyFile(getFileByPath(str), getFileByPath(str2), onReplaceListener);
    }

    public static boolean copyFile(File file, File file2) {
        return copyOrMoveFile(file, file2, false);
    }

    public static boolean copyFile(File file, File file2, OnReplaceListener onReplaceListener) {
        return copyOrMoveFile(file, file2, onReplaceListener, false);
    }

    public static boolean moveDir(String str, String str2) {
        return moveDir(getFileByPath(str), getFileByPath(str2));
    }

    public static boolean moveDir(String str, String str2, OnReplaceListener onReplaceListener) {
        return moveDir(getFileByPath(str), getFileByPath(str2), onReplaceListener);
    }

    public static boolean moveDir(File file, File file2) {
        return copyOrMoveDir(file, file2, true);
    }

    public static boolean moveDir(File file, File file2, OnReplaceListener onReplaceListener) {
        return copyOrMoveDir(file, file2, onReplaceListener, true);
    }

    public static boolean moveFile(String str, String str2) {
        return moveFile(getFileByPath(str), getFileByPath(str2));
    }

    public static boolean moveFile(String str, String str2, OnReplaceListener onReplaceListener) {
        return moveFile(getFileByPath(str), getFileByPath(str2), onReplaceListener);
    }

    public static boolean moveFile(File file, File file2) {
        return copyOrMoveFile(file, file2, true);
    }

    public static boolean moveFile(File file, File file2, OnReplaceListener onReplaceListener) {
        return copyOrMoveFile(file, file2, onReplaceListener, true);
    }

    private static boolean copyOrMoveDir(File file, File file2, boolean z) {
        return copyOrMoveDir(file, file2, new OnReplaceListener() {
            public boolean onReplace() {
                return true;
            }
        }, z);
    }

    private static boolean copyOrMoveDir(File file, File file2, OnReplaceListener onReplaceListener, boolean z) {
        boolean z2 = false;
        if (file != null) {
            if (file2 != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(file.getPath());
                stringBuilder.append(File.separator);
                CharSequence stringBuilder2 = stringBuilder.toString();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(file2.getPath());
                stringBuilder3.append(File.separator);
                String stringBuilder4 = stringBuilder3.toString();
                if (stringBuilder4.contains(stringBuilder2)) {
                    return false;
                }
                if (file.exists()) {
                    if (file.isDirectory()) {
                        if (file2.exists()) {
                            if (onReplaceListener != null) {
                                if (!onReplaceListener.onReplace()) {
                                    return true;
                                }
                            }
                            if (!deleteAllInDir(file2)) {
                                return false;
                            }
                        }
                        if (createOrExistsDir(file2) == null) {
                            return false;
                        }
                        for (File file3 : file.listFiles()) {
                            StringBuilder stringBuilder5 = new StringBuilder();
                            stringBuilder5.append(stringBuilder4);
                            stringBuilder5.append(file3.getName());
                            File file4 = new File(stringBuilder5.toString());
                            if (file3.isFile()) {
                                if (!copyOrMoveFile(file3, file4, onReplaceListener, z)) {
                                    return false;
                                }
                            } else if (file3.isDirectory() && !copyOrMoveDir(file3, file4, onReplaceListener, z)) {
                                return false;
                            }
                        }
                        if (!(z && deleteDir(file) == null)) {
                            z2 = true;
                        }
                    }
                }
            }
        }
        return z2;
    }

    private static boolean copyOrMoveFile(File file, File file2, boolean z) {
        return copyOrMoveFile(file, file2, new OnReplaceListener() {
            public boolean onReplace() {
                return true;
            }
        }, z);
    }

    private static boolean copyOrMoveFile(File file, File file2, OnReplaceListener onReplaceListener, boolean z) {
        boolean z2 = false;
        if (file != null) {
            if (file2 != null) {
                if (!file.equals(file2) && file.exists()) {
                    if (file.isFile()) {
                        if (file2.exists()) {
                            if (onReplaceListener != null) {
                                if (onReplaceListener.onReplace() == null) {
                                    return true;
                                }
                            }
                            if (file2.delete() == null) {
                                return false;
                            }
                        }
                        if (createOrExistsDir(file2.getParentFile()) == null) {
                            return false;
                        }
                        try {
                            if (!(writeFileFromIS(file2, new FileInputStream(file)) == null || (z && deleteFile(file) == null))) {
                                z2 = true;
                            }
                            return z2;
                        } catch (File file3) {
                            file3.printStackTrace();
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean delete(String str) {
        return delete(getFileByPath(str));
    }

    public static boolean delete(File file) {
        if (file == null) {
            return null;
        }
        if (file.isDirectory()) {
            return deleteDir(file);
        }
        return deleteFile(file);
    }

    public static boolean deleteDir(String str) {
        return deleteDir(getFileByPath(str));
    }

    public static boolean deleteDir(File file) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        File[] listFiles = file.listFiles();
        if (!(listFiles == null || listFiles.length == 0)) {
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    if (!file2.delete()) {
                        return false;
                    }
                } else if (file2.isDirectory() && !deleteDir(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static boolean deleteFile(String str) {
        return deleteFile(getFileByPath(str));
    }

    public static boolean deleteFile(File file) {
        return (file == null || (file.exists() && (!file.isFile() || file.delete() == null))) ? null : true;
    }

    public static boolean deleteAllInDir(String str) {
        return deleteAllInDir(getFileByPath(str));
    }

    public static boolean deleteAllInDir(File file) {
        return deleteFilesInDirWithFilter(file, new FileFilter() {
            public boolean accept(File file) {
                return true;
            }
        });
    }

    public static boolean deleteFilesInDir(String str) {
        return deleteFilesInDir(getFileByPath(str));
    }

    public static boolean deleteFilesInDir(File file) {
        return deleteFilesInDirWithFilter(file, new FileFilter() {
            public boolean accept(File file) {
                return file.isFile();
            }
        });
    }

    public static boolean deleteFilesInDirWithFilter(String str, FileFilter fileFilter) {
        return deleteFilesInDirWithFilter(getFileByPath(str), fileFilter);
    }

    public static boolean deleteFilesInDirWithFilter(File file, FileFilter fileFilter) {
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            return false;
        }
        file = file.listFiles();
        if (!(file == null || file.length == 0)) {
            for (File file2 : file) {
                if (fileFilter.accept(file2)) {
                    if (file2.isFile()) {
                        if (!file2.delete()) {
                            return false;
                        }
                    } else if (file2.isDirectory() && !deleteDir(file2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static List<File> listFilesInDir(String str) {
        return listFilesInDir(str, false);
    }

    public static List<File> listFilesInDir(File file) {
        return listFilesInDir(file, false);
    }

    public static List<File> listFilesInDir(String str, boolean z) {
        return listFilesInDir(getFileByPath(str), z);
    }

    public static List<File> listFilesInDir(File file, boolean z) {
        return listFilesInDirWithFilter(file, new FileFilter() {
            public boolean accept(File file) {
                return true;
            }
        }, z);
    }

    public static List<File> listFilesInDirWithFilter(String str, FileFilter fileFilter) {
        return listFilesInDirWithFilter(getFileByPath(str), fileFilter, false);
    }

    public static List<File> listFilesInDirWithFilter(File file, FileFilter fileFilter) {
        return listFilesInDirWithFilter(file, fileFilter, false);
    }

    public static List<File> listFilesInDirWithFilter(String str, FileFilter fileFilter, boolean z) {
        return listFilesInDirWithFilter(getFileByPath(str), fileFilter, z);
    }

    public static List<File> listFilesInDirWithFilter(File file, FileFilter fileFilter, boolean z) {
        if (!isDir(file)) {
            return null;
        }
        List<File> arrayList = new ArrayList();
        file = file.listFiles();
        if (!(file == null || file.length == 0)) {
            for (File file2 : file) {
                if (fileFilter.accept(file2)) {
                    arrayList.add(file2);
                }
                if (z && file2.isDirectory()) {
                    arrayList.addAll(listFilesInDirWithFilter(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }

    public static long getFileLastModified(String str) {
        return getFileLastModified(getFileByPath(str));
    }

    public static long getFileLastModified(File file) {
        return file == null ? -1 : file.lastModified();
    }

    public static String getFileCharsetSimple(String str) {
        return getFileCharsetSimple(getFileByPath(str));
    }

    public static String getFileCharsetSimple(File file) {
        InputStream inputStream = null;
        try {
            InputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                file = (bufferedInputStream.read() << 8) + bufferedInputStream.read();
                try {
                    bufferedInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (IOException e2) {
                file = e2;
                inputStream = bufferedInputStream;
                try {
                    file.printStackTrace();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (File file2) {
                            file2.printStackTrace();
                        }
                    }
                    file2 = null;
                    if (file2 != 61371) {
                        return "UTF-8";
                    }
                    if (file2 == 65279) {
                        return file2 != 65534 ? "GBK" : "Unicode";
                    } else {
                        return CharsetNames.UTF_16BE;
                    }
                } catch (Throwable th) {
                    file2 = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    throw file2;
                }
            } catch (Throwable th2) {
                file2 = th2;
                inputStream = bufferedInputStream;
                if (inputStream != null) {
                    inputStream.close();
                }
                throw file2;
            }
        } catch (IOException e4) {
            file2 = e4;
            file2.printStackTrace();
            if (inputStream != null) {
                inputStream.close();
            }
            file2 = null;
            if (file2 != 61371) {
                return "UTF-8";
            }
            if (file2 == 65279) {
                return CharsetNames.UTF_16BE;
            }
            if (file2 != 65534) {
            }
        }
        if (file2 != 61371) {
            return "UTF-8";
        }
        if (file2 == 65279) {
            return CharsetNames.UTF_16BE;
        }
        if (file2 != 65534) {
        }
    }

    public static int getFileLines(String str) {
        return getFileLines(getFileByPath(str));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int getFileLines(java.io.File r9) {
        /*
        r0 = 1;
        r1 = 0;
        r2 = new java.io.BufferedInputStream;	 Catch:{ IOException -> 0x005f }
        r3 = new java.io.FileInputStream;	 Catch:{ IOException -> 0x005f }
        r3.<init>(r9);	 Catch:{ IOException -> 0x005f }
        r2.<init>(r3);	 Catch:{ IOException -> 0x005f }
        r9 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;
        r1 = new byte[r9];	 Catch:{ IOException -> 0x0059, all -> 0x0057 }
        r3 = LINE_SEP;	 Catch:{ IOException -> 0x0059, all -> 0x0057 }
        r4 = "\n";
        r3 = r3.endsWith(r4);	 Catch:{ IOException -> 0x0059, all -> 0x0057 }
        r4 = -1;
        r5 = 0;
        if (r3 == 0) goto L_0x0037;
    L_0x001c:
        r3 = r2.read(r1, r5, r9);	 Catch:{ IOException -> 0x0059, all -> 0x0057 }
        if (r3 == r4) goto L_0x004e;
    L_0x0022:
        r6 = r0;
        r0 = 0;
    L_0x0024:
        if (r0 >= r3) goto L_0x0035;
    L_0x0026:
        r7 = r1[r0];	 Catch:{ IOException -> 0x0031, all -> 0x0057 }
        r8 = 10;
        if (r7 != r8) goto L_0x002e;
    L_0x002c:
        r6 = r6 + 1;
    L_0x002e:
        r0 = r0 + 1;
        goto L_0x0024;
    L_0x0031:
        r9 = move-exception;
        r1 = r2;
        r0 = r6;
        goto L_0x0060;
    L_0x0035:
        r0 = r6;
        goto L_0x001c;
    L_0x0037:
        r3 = r2.read(r1, r5, r9);	 Catch:{ IOException -> 0x0059, all -> 0x0057 }
        if (r3 == r4) goto L_0x004e;
    L_0x003d:
        r6 = r0;
        r0 = 0;
    L_0x003f:
        if (r0 >= r3) goto L_0x004c;
    L_0x0041:
        r7 = r1[r0];	 Catch:{ IOException -> 0x0031, all -> 0x0057 }
        r8 = 13;
        if (r7 != r8) goto L_0x0049;
    L_0x0047:
        r6 = r6 + 1;
    L_0x0049:
        r0 = r0 + 1;
        goto L_0x003f;
    L_0x004c:
        r0 = r6;
        goto L_0x0037;
    L_0x004e:
        r2.close();	 Catch:{ IOException -> 0x0052 }
        goto L_0x0068;
    L_0x0052:
        r9 = move-exception;
        r9.printStackTrace();
        goto L_0x0068;
    L_0x0057:
        r9 = move-exception;
        goto L_0x0069;
    L_0x0059:
        r9 = move-exception;
        r1 = r2;
        goto L_0x0060;
    L_0x005c:
        r9 = move-exception;
        r2 = r1;
        goto L_0x0069;
    L_0x005f:
        r9 = move-exception;
    L_0x0060:
        r9.printStackTrace();	 Catch:{ all -> 0x005c }
        if (r1 == 0) goto L_0x0068;
    L_0x0065:
        r1.close();	 Catch:{ IOException -> 0x0052 }
    L_0x0068:
        return r0;
    L_0x0069:
        if (r2 == 0) goto L_0x0073;
    L_0x006b:
        r2.close();	 Catch:{ IOException -> 0x006f }
        goto L_0x0073;
    L_0x006f:
        r0 = move-exception;
        r0.printStackTrace();
    L_0x0073:
        goto L_0x0075;
    L_0x0074:
        throw r9;
    L_0x0075:
        goto L_0x0074;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.FileUtils.getFileLines(java.io.File):int");
    }

    public static String getDirSize(String str) {
        return getDirSize(getFileByPath(str));
    }

    public static String getDirSize(File file) {
        long dirLength = getDirLength(file);
        if (dirLength == -1) {
            return "";
        }
        return byte2FitMemorySize(dirLength);
    }

    public static String getFileSize(String str) {
        long fileLength = getFileLength(str);
        if (fileLength == -1) {
            return "";
        }
        return byte2FitMemorySize(fileLength);
    }

    public static String getFileSize(File file) {
        long fileLength = getFileLength(file);
        if (fileLength == -1) {
            return "";
        }
        return byte2FitMemorySize(fileLength);
    }

    public static long getDirLength(String str) {
        return getDirLength(getFileByPath(str));
    }

    public static long getDirLength(File file) {
        if (!isDir(file)) {
            return -1;
        }
        long j = 0;
        file = file.listFiles();
        if (!(file == null || file.length == 0)) {
            for (File file2 : file) {
                long dirLength;
                if (file2.isDirectory()) {
                    dirLength = getDirLength(file2);
                } else {
                    dirLength = file2.length();
                }
                j += dirLength;
            }
        }
        return j;
    }

    public static long getFileLength(String str) {
        if (str.matches(RegexConstants.REGEX_URL)) {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                httpsURLConnection.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, "identity");
                httpsURLConnection.connect();
                return httpsURLConnection.getResponseCode() == 200 ? (long) httpsURLConnection.getContentLength() : -1;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return getFileLength(getFileByPath(str));
    }

    public static long getFileLength(File file) {
        if (isFile(file)) {
            return file.length();
        }
        return -1;
    }

    public static String getFileMD5ToString(String str) {
        return getFileMD5ToString(isSpace(str) ? null : new File(str));
    }

    public static String getFileMD5ToString(File file) {
        return bytes2HexString(getFileMD5(file));
    }

    public static byte[] getFileMD5(String str) {
        return getFileMD5(getFileByPath(str));
    }

    public static byte[] getFileMD5(File file) {
        FileInputStream fileInputStream;
        DigestInputStream digestInputStream;
        DigestInputStream digestInputStream2 = null;
        if (file == null) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                digestInputStream = new DigestInputStream(fileInputStream, MessageDigest.getInstance("MD5"));
            } catch (NoSuchAlgorithmException e) {
                file = e;
                digestInputStream = null;
                try {
                    file.printStackTrace();
                    if (digestInputStream != null) {
                        try {
                            digestInputStream.close();
                        } catch (File file2) {
                            file2.printStackTrace();
                            return null;
                        }
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    return null;
                } catch (Throwable th) {
                    file2 = th;
                    digestInputStream2 = digestInputStream;
                    if (digestInputStream2 != null) {
                        try {
                            digestInputStream2.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            throw file2;
                        }
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    throw file2;
                }
            } catch (IOException e3) {
                file2 = e3;
                digestInputStream = null;
                file2.printStackTrace();
                if (digestInputStream != null) {
                    digestInputStream.close();
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return null;
            } catch (Throwable th2) {
                file2 = th2;
                if (digestInputStream2 != null) {
                    digestInputStream2.close();
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw file2;
            }
            try {
                do {
                } while (digestInputStream.read(new byte[262144]) > 0);
                file2 = digestInputStream.getMessageDigest().digest();
                try {
                    digestInputStream.close();
                    fileInputStream.close();
                } catch (IOException e22) {
                    e22.printStackTrace();
                }
                return file2;
            } catch (NoSuchAlgorithmException e4) {
                file2 = e4;
                file2.printStackTrace();
                if (digestInputStream != null) {
                    digestInputStream.close();
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return null;
            } catch (IOException e5) {
                file2 = e5;
                file2.printStackTrace();
                if (digestInputStream != null) {
                    digestInputStream.close();
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return null;
            }
        } catch (NoSuchAlgorithmException e6) {
            file2 = e6;
            fileInputStream = null;
            digestInputStream = fileInputStream;
            file2.printStackTrace();
            if (digestInputStream != null) {
                digestInputStream.close();
            }
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            return null;
        } catch (IOException e7) {
            file2 = e7;
            fileInputStream = null;
            digestInputStream = fileInputStream;
            file2.printStackTrace();
            if (digestInputStream != null) {
                digestInputStream.close();
            }
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            return null;
        } catch (Throwable th3) {
            file2 = th3;
            fileInputStream = null;
            if (digestInputStream2 != null) {
                digestInputStream2.close();
            }
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            throw file2;
        }
    }

    public static String getDirName(File file) {
        return file == null ? "" : getDirName(file.getAbsolutePath());
    }

    public static String getDirName(String str) {
        String str2 = "";
        if (isSpace(str)) {
            return str2;
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        if (lastIndexOf != -1) {
            str2 = str.substring(0, lastIndexOf + 1);
        }
        return str2;
    }

    public static String getFileName(File file) {
        return file == null ? "" : getFileName(file.getAbsolutePath());
    }

    public static String getFileName(String str) {
        if (isSpace(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(File.separator);
        if (lastIndexOf != -1) {
            str = str.substring(lastIndexOf + 1);
        }
        return str;
    }

    public static String getFileNameNoExtension(File file) {
        return file == null ? "" : getFileNameNoExtension(file.getPath());
    }

    public static String getFileNameNoExtension(String str) {
        if (isSpace(str)) {
            return "";
        }
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(File.separator);
        if (lastIndexOf2 == -1) {
            if (lastIndexOf != -1) {
                str = str.substring(0, lastIndexOf);
            }
            return str;
        }
        if (lastIndexOf != -1) {
            if (lastIndexOf2 <= lastIndexOf) {
                return str.substring(lastIndexOf2 + 1, lastIndexOf);
            }
        }
        return str.substring(lastIndexOf2 + 1);
    }

    public static String getFileExtension(File file) {
        return file == null ? "" : getFileExtension(file.getPath());
    }

    public static String getFileExtension(String str) {
        String str2 = "";
        if (isSpace(str)) {
            return str2;
        }
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(File.separator);
        if (lastIndexOf != -1) {
            if (lastIndexOf2 < lastIndexOf) {
                return str.substring(lastIndexOf + 1);
            }
        }
        return str2;
    }

    public static InputStream getSVGAFileInputStream(String str) throws FileNotFoundException {
        File file = new File(str);
        if (file.exists() == null) {
            return null;
        }
        return new FileInputStream(file);
    }

    private static String bytes2HexString(byte[] bArr) {
        String str = "";
        if (bArr == null) {
            return str;
        }
        int length = bArr.length;
        if (length <= 0) {
            return str;
        }
        char[] cArr = new char[(length << 1)];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = HEX_DIGITS;
            cArr[i] = cArr2[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & 15];
        }
        return new String(cArr);
    }

    private static String byte2FitMemorySize(long j) {
        if (j < 0) {
            return "shouldn't be less than zero!";
        }
        if (j < 1024) {
            return String.format(Locale.getDefault(), "%.3fB", new Object[]{Double.valueOf((double) j)});
        } else if (j < 1048576) {
            r0 = Locale.getDefault();
            r1 = new Object[1];
            j = (double) j;
            Double.isNaN(j);
            r1[0] = Double.valueOf(j / 4652218415073722368L);
            return String.format(r0, "%.3fKB", r1);
        } else if (j < 1073741824) {
            r0 = Locale.getDefault();
            r1 = new Object[1];
            j = (double) j;
            Double.isNaN(j);
            r1[0] = Double.valueOf(j / 4697254411347427328L);
            return String.format(r0, "%.3fMB", r1);
        } else {
            r0 = Locale.getDefault();
            r1 = new Object[1];
            j = (double) j;
            Double.isNaN(j);
            r1[0] = Double.valueOf(j / 4742290407621132288L);
            return String.format(r0, "%.3fGB", r1);
        }
    }

    private static boolean isSpace(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean writeFileFromIS(File file, InputStream inputStream) {
        OutputStream outputStream = null;
        try {
            OutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = inputStream.read(bArr, 0, 8192);
                    if (read == -1) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, read);
                }
                try {
                    inputStream.close();
                } catch (InputStream inputStream2) {
                    inputStream2.printStackTrace();
                }
                try {
                    bufferedOutputStream.close();
                } catch (InputStream inputStream22) {
                    inputStream22.printStackTrace();
                }
                return true;
            } catch (IOException e) {
                file = e;
                outputStream = bufferedOutputStream;
                try {
                    file.printStackTrace();
                    try {
                        inputStream22.close();
                    } catch (File file2) {
                        file2.printStackTrace();
                    }
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (File file22) {
                            file22.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    file22 = th;
                    try {
                        inputStream22.close();
                    } catch (InputStream inputStream222) {
                        inputStream222.printStackTrace();
                    }
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (InputStream inputStream2222) {
                            inputStream2222.printStackTrace();
                        }
                    }
                    throw file22;
                }
            } catch (Throwable th2) {
                file22 = th2;
                outputStream = bufferedOutputStream;
                inputStream2222.close();
                if (outputStream != null) {
                    outputStream.close();
                }
                throw file22;
            }
        } catch (IOException e2) {
            file22 = e2;
            file22.printStackTrace();
            inputStream2222.close();
            if (outputStream != null) {
                outputStream.close();
            }
            return false;
        }
    }

    public static boolean delAllFile(String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        File file = new File(str);
        boolean exists = file.exists();
        exists = file.isDirectory();
        boolean z = false;
        for (String str2 : file.list()) {
            File file2;
            StringBuilder stringBuilder;
            if (str.endsWith(File.separator)) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(str2);
                file2 = new File(stringBuilder.toString());
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(File.separator);
                stringBuilder.append(str2);
                file2 = new File(stringBuilder.toString());
            }
            if (file2.isFile()) {
                file2.delete();
            }
            if (file2.isDirectory()) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                String str3 = "/";
                stringBuilder2.append(str3);
                stringBuilder2.append(str2);
                delAllFile(stringBuilder2.toString());
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(str3);
                stringBuilder2.append(str2);
                delFolder(stringBuilder2.toString());
                z = true;
            }
        }
        return z;
    }

    public static boolean delFolder(String str) {
        try {
            delAllFile(str);
            return new File(str).delete();
        } catch (String str2) {
            str2.printStackTrace();
            return null;
        }
    }

    public static boolean isExist(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r2);
        r1 = 0;
        if (r0 == 0) goto L_0x0008;
    L_0x0007:
        return r1;
    L_0x0008:
        r0 = new java.io.File;	 Catch:{ Exception -> 0x0014 }
        r0.<init>(r2);	 Catch:{ Exception -> 0x0014 }
        r2 = r0.exists();	 Catch:{ Exception -> 0x0014 }
        if (r2 == 0) goto L_0x0014;
    L_0x0013:
        r1 = 1;
    L_0x0014:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.FileUtils.isExist(java.lang.String):boolean");
    }

    public static boolean isExist(File file) {
        return (file == null || file.exists() == null) ? null : true;
    }

    public static java.lang.String readMp3HashFromM4a(java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.text.TextUtils.isEmpty(r6);
        r1 = 0;
        if (r0 == 0) goto L_0x0008;
    L_0x0007:
        return r1;
    L_0x0008:
        r0 = new java.io.File;
        r0.<init>(r6);
        r6 = new java.io.RandomAccessFile;	 Catch:{ FileNotFoundException -> 0x005a, IOException -> 0x0055, all -> 0x004f }
        r2 = "r";	 Catch:{ FileNotFoundException -> 0x005a, IOException -> 0x0055, all -> 0x004f }
        r6.<init>(r0, r2);	 Catch:{ FileNotFoundException -> 0x005a, IOException -> 0x0055, all -> 0x004f }
        r2 = r0.length();	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r0 = TAG_KGMP3HASH_LENGTH;	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r4 = (long) r0;	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r2 = r2 - r4;	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r0 = (int) r2;	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r6.skipBytes(r0);	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r0 = TAG_KGMP3HASH_LENGTH;	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r0 = new byte[r0];	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r2 = r6.read(r0);	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r3 = TAG_KGMP3HASH_LENGTH;	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        if (r2 != r3) goto L_0x0049;	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
    L_0x002c:
        r2 = new java.lang.String;	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r2.<init>(r0);	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r0 = android.text.TextUtils.isEmpty(r2);	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        if (r0 != 0) goto L_0x0049;	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
    L_0x0037:
        r0 = "kgmp3hash";	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r0 = r2.startsWith(r0);	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        if (r0 == 0) goto L_0x0049;	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
    L_0x003f:
        r0 = 9;	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        r0 = r2.substring(r0);	 Catch:{ FileNotFoundException -> 0x005b, IOException -> 0x0056, all -> 0x004d }
        com.slzhibo.library.utils.IOUtils.closeQuietly(r6);
        return r0;
    L_0x0049:
        com.slzhibo.library.utils.IOUtils.closeQuietly(r6);
        return r1;
    L_0x004d:
        r0 = move-exception;
        goto L_0x0051;
    L_0x004f:
        r0 = move-exception;
        r6 = r1;
    L_0x0051:
        com.slzhibo.library.utils.IOUtils.closeQuietly(r6);
        throw r0;
    L_0x0055:
        r6 = r1;
    L_0x0056:
        com.slzhibo.library.utils.IOUtils.closeQuietly(r6);
        return r1;
    L_0x005a:
        r6 = r1;
    L_0x005b:
        com.slzhibo.library.utils.IOUtils.closeQuietly(r6);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.FileUtils.readMp3HashFromM4a(java.lang.String):java.lang.String");
    }

    public static String readerByEncrypt(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return str2;
        }
        try {
            return EncryptUtil.DESDecrypt(ConstantUtils.ENCRYPT_FILE_KEY, FileIOUtils.readFile2String(str, EncryptUtil.CHARSET));
        } catch (String str3) {
            str3.printStackTrace();
            return str2;
        }
    }

    public static boolean writByEncrypt(String str, String str2) {
        Writer writer = null;
        try {
            str = EncryptUtil.DESEncrypt(ConstantUtils.ENCRYPT_FILE_KEY, str);
            File parentFile = new File(str2).getParentFile();
            if (!parentFile.isDirectory()) {
                parentFile.mkdir();
            }
            Writer bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str2), StandardCharsets.UTF_8));
            try {
                bufferedWriter.write(str);
                try {
                    bufferedWriter.close();
                } catch (String str3) {
                    str3.printStackTrace();
                }
                return true;
            } catch (Exception e) {
                str3 = e;
                writer = bufferedWriter;
                try {
                    str3.printStackTrace();
                    if (writer != null) {
                        try {
                            writer.close();
                        } catch (String str22) {
                            str22.printStackTrace();
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    str3 = th;
                    if (writer != null) {
                        try {
                            writer.close();
                        } catch (String str222) {
                            str222.printStackTrace();
                        }
                    }
                    throw str3;
                }
            } catch (Throwable th2) {
                str3 = th2;
                writer = bufferedWriter;
                if (writer != null) {
                    writer.close();
                }
                throw str3;
            }
        } catch (Exception e2) {
            str3 = e2;
            str3.printStackTrace();
            if (writer != null) {
                writer.close();
            }
            return null;
        }
    }

    public static void clearDir(File file) {
        com.blankj.utilcode.util.FileUtils.deleteAllInDir(file);
    }

    public static boolean unZip(String str, String str2) {
        boolean z = false;
        try {
            str = ZipUtils.unzipFile(str, str2);
            if (str != null && str.isEmpty() == null) {
                z = true;
            }
            return z;
        } catch (String str3) {
            str3.printStackTrace();
            return false;
        } catch (String str32) {
            str32.printStackTrace();
            return false;
        }
    }

    public static String formatSVGAFileName(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(".svga");
        return stringBuffer.toString();
    }

    public static String getLocalAssetHtmlFilePath(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("file:///android_asset/html/");
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    public static java.io.File saveFile(okhttp3.ResponseBody r4, java.lang.String r5, java.lang.String r6) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r4 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r1 = new byte[r1];
        r4 = r4.byteStream();	 Catch:{ Exception -> 0x004f, all -> 0x0046 }
        r2 = new java.io.File;	 Catch:{ Exception -> 0x0044, all -> 0x0042 }
        r2.<init>(r5);	 Catch:{ Exception -> 0x0044, all -> 0x0042 }
        r5 = r2.exists();	 Catch:{ Exception -> 0x0044, all -> 0x0042 }
        if (r5 != 0) goto L_0x001a;	 Catch:{ Exception -> 0x0044, all -> 0x0042 }
    L_0x0017:
        r2.mkdirs();	 Catch:{ Exception -> 0x0044, all -> 0x0042 }
    L_0x001a:
        r5 = new java.io.File;	 Catch:{ Exception -> 0x0044, all -> 0x0042 }
        r5.<init>(r2, r6);	 Catch:{ Exception -> 0x0044, all -> 0x0042 }
        r6 = new java.io.BufferedOutputStream;	 Catch:{ Exception -> 0x0044, all -> 0x0042 }
        r2 = new java.io.FileOutputStream;	 Catch:{ Exception -> 0x0044, all -> 0x0042 }
        r2.<init>(r5);	 Catch:{ Exception -> 0x0044, all -> 0x0042 }
        r6.<init>(r2);	 Catch:{ Exception -> 0x0044, all -> 0x0042 }
    L_0x0029:
        r2 = r4.read(r1);	 Catch:{ Exception -> 0x0051, all -> 0x003f }
        r3 = -1;	 Catch:{ Exception -> 0x0051, all -> 0x003f }
        if (r2 == r3) goto L_0x0035;	 Catch:{ Exception -> 0x0051, all -> 0x003f }
    L_0x0030:
        r3 = 0;	 Catch:{ Exception -> 0x0051, all -> 0x003f }
        r6.write(r1, r3, r2);	 Catch:{ Exception -> 0x0051, all -> 0x003f }
        goto L_0x0029;	 Catch:{ Exception -> 0x0051, all -> 0x003f }
    L_0x0035:
        r6.flush();	 Catch:{ Exception -> 0x0051, all -> 0x003f }
        com.slzhibo.library.utils.IOUtils.closeQuietly(r4);
        com.slzhibo.library.utils.IOUtils.closeQuietly(r6);
        return r5;
    L_0x003f:
        r5 = move-exception;
        r0 = r6;
        goto L_0x0048;
    L_0x0042:
        r5 = move-exception;
        goto L_0x0048;
    L_0x0044:
        r6 = r0;
        goto L_0x0051;
    L_0x0046:
        r5 = move-exception;
        r4 = r0;
    L_0x0048:
        com.slzhibo.library.utils.IOUtils.closeQuietly(r4);
        com.slzhibo.library.utils.IOUtils.closeQuietly(r0);
        throw r5;
    L_0x004f:
        r4 = r0;
        r6 = r4;
    L_0x0051:
        com.slzhibo.library.utils.IOUtils.closeQuietly(r4);
        com.slzhibo.library.utils.IOUtils.closeQuietly(r6);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.FileUtils.saveFile(okhttp3.ResponseBody, java.lang.String, java.lang.String):java.io.File");
    }
}
