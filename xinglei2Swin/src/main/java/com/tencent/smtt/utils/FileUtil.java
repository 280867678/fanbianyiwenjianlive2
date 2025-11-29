package com.tencent.smtt.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Build.VERSION;
import android.os.Environment;
import android.util.Log;
import com.seven.movie.common.utils.IOUtils;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.sdk.TbsLogReport.EventType;
import com.tencent.smtt.sdk.TbsLogReport.TbsLogInfo;
import com.yanzhenjie.permission.Permission;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.Enumeration;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kbuild.autoconf;

@SuppressLint({"NewApi"})
public class FileUtil {
    public static String a = null;
    public static final a b = new a() {
        public boolean a(File file, File file2) {
            return file.length() == file2.length() && file.lastModified() == file2.lastModified();
        }
    };
    private static final int c = 4;
    private static RandomAccessFile d;

    public interface b {
        boolean a(InputStream inputStream, ZipEntry zipEntry, String str) throws Exception;
    }

    public interface a {
        boolean a(File file, File file2);
    }

    public static long a(InputStream inputStream, OutputStream outputStream) throws IOException, OutOfMemoryError {
        if (inputStream == null) {
            return -1;
        }
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                return j;
            }
            outputStream.write(bArr, 0, read);
            j += (long) read;
        }
    }

    public static File a(Context context, String str) {
        String stringBuilder;
        File file = new File(context.getFilesDir(), "tbs");
        if (!file.exists()) {
            file.mkdirs();
        }
        String str2 = "FileHelper";
        if (file.canWrite()) {
            File file2 = new File(file, str);
            if (!file2.exists()) {
                try {
                    file2.createNewFile();
                } catch (IOException e) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("getPermanentTbsFile -- exception: ");
                    stringBuilder2.append(e);
                    stringBuilder = stringBuilder2.toString();
                }
            }
            return file2;
        }
        stringBuilder = "getPermanentTbsFile -- no permission!";
        TbsLog.e(str2, stringBuilder);
        return null;
    }

    public static File a(Context context, boolean z, String str) {
        String d = z ? d(context) : c(context);
        if (d == null) {
            return null;
        }
        File file = new File(d);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!file.canWrite()) {
            return null;
        }
        File file2 = new File(file, str);
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        return file2;
    }

    public static String a(Context context, int i) {
        return a(context, context.getApplicationInfo().packageName, i, true);
    }

    public static String a(Context context, String str, int i, boolean z) {
        String str2 = "";
        if (context == null) {
            return str2;
        }
        String stringBuilder;
        try {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(Environment.getExternalStorageDirectory());
            stringBuilder2.append(File.separator);
            stringBuilder = stringBuilder2.toString();
        } catch (Exception e) {
            e.printStackTrace();
            stringBuilder = str2;
        }
        String str3 = "tencent";
        String str4 = "tbs";
        String str5 = "backup";
        StringBuilder stringBuilder3;
        switch (i) {
            case 1:
                if (!stringBuilder.equals(str2)) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(stringBuilder);
                    stringBuilder3.append(str3);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append(str4);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append(str);
                    stringBuilder = stringBuilder3.toString();
                }
                return stringBuilder;
            case 2:
                if (!stringBuilder.equals(str2)) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(stringBuilder);
                    stringBuilder3.append(str4);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append(str5);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append(str);
                    stringBuilder = stringBuilder3.toString();
                }
                return stringBuilder;
            case 3:
                if (!stringBuilder.equals(str2)) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(stringBuilder);
                    stringBuilder3.append(str3);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append(str4);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append(str5);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append(str);
                    stringBuilder = stringBuilder3.toString();
                }
                return stringBuilder;
            case 4:
                if (stringBuilder.equals(str2)) {
                    return b(context, str5);
                }
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append(stringBuilder);
                stringBuilder4.append(str3);
                stringBuilder4.append(File.separator);
                stringBuilder4.append(str4);
                stringBuilder4.append(File.separator);
                stringBuilder4.append(str5);
                stringBuilder4.append(File.separator);
                stringBuilder4.append(str);
                str = stringBuilder4.toString();
                if (z) {
                    File file = new File(str);
                    if (!(file.exists() && file.canWrite())) {
                        if (file.exists()) {
                            str = b(context, str5);
                        } else {
                            file.mkdirs();
                            if (!file.canWrite()) {
                                str = b(context, str5);
                            }
                        }
                    }
                }
                return str;
            case 5:
                if (!stringBuilder.equals(str2)) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(stringBuilder);
                    stringBuilder3.append(str3);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append(str4);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append(str);
                    stringBuilder = stringBuilder3.toString();
                }
                return stringBuilder;
            case 6:
                str = a;
                if (str != null) {
                    return str;
                }
                a = b(context, "tbslog");
                return a;
            case 7:
                if (!stringBuilder.equals(str2)) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(stringBuilder);
                    stringBuilder3.append(str3);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append(str4);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append(str5);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append("core");
                    stringBuilder = stringBuilder3.toString();
                }
                return stringBuilder;
            case 8:
                return b(context, "env");
            default:
                return str2;
        }
    }

    public static FileLock a(Context context, FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return null;
        }
        try {
            FileLock tryLock = fileOutputStream.getChannel().tryLock();
            return tryLock.isValid() ? tryLock : null;
        } catch (OverlappingFileLockException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static synchronized void a(Context context, FileLock fileLock) {
        synchronized (FileUtil.class) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("releaseTbsCoreRenameFileLock -- lock: ");
            stringBuilder.append(fileLock);
            TbsLog.i("FileHelper", stringBuilder.toString());
            FileChannel channel = fileLock.channel();
            if (channel != null && channel.isOpen()) {
                try {
                    fileLock.release();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return;
    }

    public static void a(File file, boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("delete file,ignore=");
        stringBuilder.append(z);
        stringBuilder.append(file);
        stringBuilder.append(Log.getStackTraceString(new Throwable()));
        TbsLog.i("FileUtils", stringBuilder.toString());
        if (file != null) {
            if (file.exists()) {
                if (file.isFile()) {
                    file.delete();
                    return;
                }
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (File a : listFiles) {
                        a(a, z);
                    }
                    if (!z) {
                        file.delete();
                    }
                }
            }
        }
    }

    public static void a(File file, boolean z, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("delete file,ignore=");
        stringBuilder.append(z);
        stringBuilder.append("except");
        stringBuilder.append(str);
        stringBuilder.append(file);
        stringBuilder.append(Log.getStackTraceString(new Throwable()));
        TbsLog.i("FileUtils", stringBuilder.toString());
        if (file != null) {
            if (file.exists()) {
                if (file.isFile()) {
                    file.delete();
                    return;
                }
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    for (File file2 : listFiles) {
                        if (!file2.getName().equals(str)) {
                            a(file2, z);
                        }
                    }
                    if (!z) {
                        file.delete();
                    }
                }
            }
        }
    }

    public static void a(FileLock fileLock, FileOutputStream fileOutputStream) {
        if (fileLock != null) {
            try {
                FileChannel channel = fileLock.channel();
                if (channel != null && channel.isOpen()) {
                    fileLock.release();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static boolean a(Context context) {
        if (VERSION.SDK_INT < 23) {
            return true;
        }
        boolean z = false;
        if (context != null && context.getApplicationContext().checkSelfPermission(Permission.WRITE_EXTERNAL_STORAGE) == 0) {
            z = true;
        }
        return z;
    }

    public static boolean a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        b(file);
        return file.mkdirs();
    }

    public static boolean a(File file, File file2) throws Exception {
        return a(file.getPath(), file2.getPath());
    }

    public static boolean a(File file, File file2, FileFilter fileFilter) throws Exception {
        return a(file, file2, fileFilter, b);
    }

    public static boolean a(File file, File file2, FileFilter fileFilter, a aVar) throws Exception {
        if (file != null) {
            if (file2 != null) {
                if (!file.exists()) {
                    return false;
                }
                if (file.isFile()) {
                    return b(file, file2, fileFilter, aVar);
                }
                File[] listFiles = file.listFiles(fileFilter);
                if (listFiles == null) {
                    return false;
                }
                boolean z = true;
                for (File file3 : listFiles) {
                    if (!a(file3, new File(file2, file3.getName()), fileFilter)) {
                        z = false;
                    }
                }
                return z;
            }
        }
        return false;
    }

    private static boolean a(String str, long j, long j2, long j3) throws Exception {
        Throwable th;
        File file = new File(str);
        String str2 = "FileHelper";
        if (file.length() != j) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("file size doesn't match: ");
            stringBuilder.append(file.length());
            stringBuilder.append(" vs ");
            stringBuilder.append(j);
            TbsLog.e(str2, stringBuilder.toString());
            return true;
        }
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                CRC32 crc32 = new CRC32();
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    crc32.update(bArr, 0, read);
                }
                long value = crc32.getValue();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("");
                stringBuilder2.append(file.getName());
                stringBuilder2.append(": crc = ");
                stringBuilder2.append(value);
                stringBuilder2.append(", zipCrc = ");
                stringBuilder2.append(j3);
                TbsLog.i(str2, stringBuilder2.toString());
                int i = (value > j3 ? 1 : (value == j3 ? 0 : -1));
                fileInputStream.close();
                return i != 0;
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            throw th;
        }
    }

    @SuppressLint({"InlinedApi"})
    public static boolean a(String str, String str2) throws Exception {
        return a(str, str2, Build.CPU_ABI, VERSION.SDK_INT >= 8 ? Build.CPU_ABI2 : null, PropertyUtils.getQuickly("ro.product.cpu.upgradeabi", "armeabi"));
    }

    private static boolean a(String str, String str2, String str3, String str4, b bVar) throws Exception {
        Throwable th;
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(str);
            Enumeration entries = zipFile.entries();
            Object obj = null;
            Object obj2 = null;
            while (entries.hasMoreElements()) {
                ZipEntry zipEntry = (ZipEntry) entries.nextElement();
                String name = zipEntry.getName();
                if (name != null) {
                    if (!name.contains("../")) {
                        if (name.startsWith("lib/") || name.startsWith("assets/")) {
                            String substring = name.substring(name.lastIndexOf(47));
                            if (substring.endsWith(".so")) {
                                if (name.regionMatches(c, str2, 0, str2.length()) && name.charAt(c + str2.length()) == IOUtils.DIR_SEPARATOR_UNIX) {
                                    obj = 1;
                                } else if (str3 != null && name.regionMatches(c, str3, 0, str3.length()) && name.charAt(c + str3.length()) == IOUtils.DIR_SEPARATOR_UNIX) {
                                    obj2 = 1;
                                    if (obj != null) {
                                    }
                                } else if (str4 != null && name.regionMatches(c, str4, 0, str4.length()) && name.charAt(c + str4.length()) == IOUtils.DIR_SEPARATOR_UNIX && obj == null) {
                                    if (obj2 != null) {
                                    }
                                }
                            }
                            InputStream inputStream = zipFile.getInputStream(zipEntry);
                            try {
                                if (!bVar.a(inputStream, zipEntry, substring.substring(1))) {
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    zipFile.close();
                                    return false;
                                } else if (inputStream != null) {
                                    inputStream.close();
                                } else {
                                    continue;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
            }
            zipFile.close();
            return true;
        } catch (Throwable th3) {
            th = th3;
            zipFile = null;
            if (zipFile != null) {
                zipFile.close();
            }
            throw th;
        }
    }

    private static boolean a(String str, final String str2, String str3, String str4, String str5) throws Exception {
        return a(str, str3, str4, str5, new b() {
            public boolean a(InputStream inputStream, ZipEntry zipEntry, String str) throws Exception {
                try {
                    return FileUtil.b(inputStream, zipEntry, str2, str);
                } catch (Throwable e) {
                    throw new Exception("copyFileIfChanged Exception", e);
                }
            }
        });
    }

    public static FileOutputStream b(Context context, boolean z, String str) {
        File a = a(context, z, str);
        if (a != null) {
            try {
                return new FileOutputStream(a);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private static String b(Context context, String str) {
        String str2 = "";
        if (context == null) {
            return str2;
        }
        String absolutePath;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        try {
            absolutePath = context.getExternalFilesDir(str).getAbsolutePath();
        } catch (Throwable th) {
            TbsLog.i(th);
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(Environment.getExternalStorageDirectory());
                stringBuilder.append(File.separator);
                stringBuilder.append(autoconf.CONFIG_USERLAND_NAME);
                stringBuilder.append(File.separator);
                stringBuilder.append("data");
                stringBuilder.append(File.separator);
                stringBuilder.append(context.getApplicationInfo().packageName);
                stringBuilder.append(File.separator);
                stringBuilder.append("files");
                stringBuilder.append(File.separator);
                stringBuilder.append(str);
                absolutePath = stringBuilder.toString();
            } catch (Exception e) {
                e.printStackTrace();
                return str2;
            }
        }
        return absolutePath;
    }

    public static void b(File file) {
        a(file, false);
    }

    public static boolean b(Context context) {
        long a = p.a();
        boolean z = a >= TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
        if (!z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[TbsApkDwonloader.hasEnoughFreeSpace] freeSpace too small,  freeSpace = ");
            stringBuilder.append(a);
            TbsLog.e(TbsDownloader.LOGTAG, stringBuilder.toString());
        }
        return z;
    }

    public static boolean b(File file, File file2) throws Exception {
        return a(file, file2, null);
    }

    private static boolean b(File file, File file2, FileFilter fileFilter, a aVar) throws Exception {
        Throwable th;
        FileChannel fileChannel;
        if (file != null) {
            if (file2 != null) {
                if (fileFilter != null && !fileFilter.accept(file)) {
                    return false;
                }
                FileChannel fileChannel2 = null;
                try {
                    if (file.exists()) {
                        if (file.isFile()) {
                            if (file2.exists()) {
                                if (aVar != null && aVar.a(file, file2)) {
                                    return true;
                                }
                                b(file2);
                            }
                            File parentFile = file2.getParentFile();
                            if (parentFile.isFile()) {
                                b(parentFile);
                            }
                            if (!parentFile.exists() && !parentFile.mkdirs()) {
                                return false;
                            }
                            FileChannel channel = new FileInputStream(file).getChannel();
                            try {
                                fileChannel2 = new FileOutputStream(file2).getChannel();
                                long size = channel.size();
                                if (fileChannel2.transferFrom(channel, 0, size) != size) {
                                    b(file2);
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    if (fileChannel2 != null) {
                                        fileChannel2.close();
                                    }
                                    return false;
                                }
                                if (channel != null) {
                                    channel.close();
                                }
                                if (fileChannel2 != null) {
                                    fileChannel2.close();
                                }
                                return true;
                            } catch (Throwable th2) {
                                fileChannel2 = channel;
                                th = th2;
                                fileChannel = null;
                                if (fileChannel2 != null) {
                                    fileChannel2.close();
                                }
                                if (fileChannel != null) {
                                    fileChannel.close();
                                }
                                throw th;
                            }
                        }
                    }
                    return false;
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel = null;
                    if (fileChannel2 != null) {
                        fileChannel2.close();
                    }
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    throw th;
                }
            }
        }
        return false;
    }

    @SuppressLint({"NewApi"})
    private static boolean b(InputStream inputStream, ZipEntry zipEntry, String str, String str2) throws Exception {
        Throwable e;
        StringBuilder stringBuilder;
        a(new File(str));
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str);
        stringBuilder2.append(File.separator);
        stringBuilder2.append(str2);
        str = stringBuilder2.toString();
        File file = new File(str);
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    fileOutputStream2.write(bArr, 0, read);
                }
                fileOutputStream2.close();
                String str3 = "FileHelper";
                StringBuilder stringBuilder3;
                if (a(str, zipEntry.getSize(), zipEntry.getTime(), zipEntry.getCrc())) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("file is different: ");
                    stringBuilder3.append(str);
                    TbsLog.e(str3, stringBuilder3.toString());
                    return false;
                }
                if (!file.setLastModified(zipEntry.getTime())) {
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Couldn't set time for dst file ");
                    stringBuilder3.append(file);
                    TbsLog.e(str3, stringBuilder3.toString());
                }
                return true;
            } catch (IOException e2) {
                e = e2;
                fileOutputStream = fileOutputStream2;
                try {
                    b(file);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Couldn't write dst file ");
                    stringBuilder.append(file);
                    throw new IOException(stringBuilder.toString(), e);
                } catch (Throwable th) {
                    e = th;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw e;
                }
            } catch (Throwable th2) {
                e = th2;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                throw e;
            }
        } catch (IOException e3) {
            e = e3;
            b(file);
            stringBuilder = new StringBuilder();
            stringBuilder.append("Couldn't write dst file ");
            stringBuilder.append(file);
            throw new IOException(stringBuilder.toString(), e);
        }
    }

    public static String c(Context context) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory());
        stringBuilder.append(File.separator);
        stringBuilder.append("tbs");
        stringBuilder.append(File.separator);
        stringBuilder.append("file_locks");
        return stringBuilder.toString();
    }

    public static boolean c(File file) {
        return file != null && file.exists() && file.isFile() && file.length() > 0;
    }

    public static int copy(InputStream inputStream, OutputStream outputStream) throws IOException, OutOfMemoryError {
        long a = a(inputStream, outputStream);
        return a > 2147483647L ? -1 : (int) a;
    }

    public static FileOutputStream d(File file) throws IOException {
        String str = "File '";
        StringBuilder stringBuilder;
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (!(parentFile == null || parentFile.exists())) {
                if (!parentFile.mkdirs()) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(file);
                    stringBuilder.append("' could not be created");
                    throw new IOException(stringBuilder.toString());
                }
            }
        } else if (file.isDirectory()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(file);
            stringBuilder.append("' exists but is a directory");
            throw new IOException(stringBuilder.toString());
        } else if (!file.canWrite()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(file);
            stringBuilder.append("' cannot be written to");
            throw new IOException(stringBuilder.toString());
        }
        return new FileOutputStream(file);
    }

    static String d(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_private");
        return (file.isDirectory() || file.mkdir()) ? file.getAbsolutePath() : null;
    }

    public static java.nio.channels.FileLock e(android.content.Context r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "FileHelper";
        r1 = "getTbsCoreLoadFileLock #1";
        com.tencent.smtt.utils.TbsLog.i(r0, r1);
        r1 = 1;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance();	 Catch:{ all -> 0x0011 }
        r2 = r2.getTbsCoreLoadRenameFileLockEnable();	 Catch:{ all -> 0x0011 }
        goto L_0x0012;
    L_0x0011:
        r2 = 1;
    L_0x0012:
        r3 = "tbs_rename_lock";
        r4 = 0;
        if (r2 != 0) goto L_0x0044;
    L_0x0017:
        r1 = b(r11, r1, r3);
        if (r1 != 0) goto L_0x0023;
    L_0x001d:
        r11 = "init -- failed to get rename fileLock#1!";
    L_0x001f:
        com.tencent.smtt.utils.TbsLog.i(r0, r11);
        goto L_0x002f;
    L_0x0023:
        r4 = a(r11, r1);
        if (r4 != 0) goto L_0x002c;
    L_0x0029:
        r11 = "init -- failed to get rename fileLock#2!";
        goto L_0x001f;
    L_0x002c:
        r11 = "init -- get rename fileLock success!";
        goto L_0x001f;
    L_0x002f:
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r1 = "getTbsCoreLoadFileLock #2 renameFileLock is ";
        r11.append(r1);
        r11.append(r4);
        r11 = r11.toString();
        com.tencent.smtt.utils.TbsLog.i(r0, r11);
        return r4;
    L_0x0044:
        r1 = "getTbsCoreLoadFileLock #3";
        com.tencent.smtt.utils.TbsLog.i(r0, r1);
        r1 = a(r11, r3);
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r5 = "getTbsCoreLoadFileLock #4 ";
        r2.append(r5);
        r2.append(r1);
        r2 = r2.toString();
        com.tencent.smtt.utils.TbsLog.i(r0, r2);
        r2 = new java.io.RandomAccessFile;	 Catch:{ all -> 0x0081 }
        r1 = r1.getAbsolutePath();	 Catch:{ all -> 0x0081 }
        r5 = "r";	 Catch:{ all -> 0x0081 }
        r2.<init>(r1, r5);	 Catch:{ all -> 0x0081 }
        d = r2;	 Catch:{ all -> 0x0081 }
        r1 = d;	 Catch:{ all -> 0x0081 }
        r5 = r1.getChannel();	 Catch:{ all -> 0x0081 }
        r6 = 0;	 Catch:{ all -> 0x0081 }
        r8 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;	 Catch:{ all -> 0x0081 }
        r10 = 1;	 Catch:{ all -> 0x0081 }
        r4 = r5.tryLock(r6, r8, r10);	 Catch:{ all -> 0x0081 }
        goto L_0x0096;
    L_0x0081:
        r1 = move-exception;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r5 = "getTbsCoreLoadFileLock -- exception: ";
        r2.append(r5);
        r2.append(r1);
        r1 = r2.toString();
        com.tencent.smtt.utils.TbsLog.e(r0, r1);
    L_0x0096:
        if (r4 != 0) goto L_0x009c;
    L_0x0098:
        r4 = g(r11);
    L_0x009c:
        r11 = new java.lang.StringBuilder;
        if (r4 != 0) goto L_0x00a6;
    L_0x00a0:
        r11.<init>();
        r1 = "getTbsCoreLoadFileLock -- failed: ";
        goto L_0x00ab;
    L_0x00a6:
        r11.<init>();
        r1 = "getTbsCoreLoadFileLock -- success: ";
    L_0x00ab:
        r11.append(r1);
        r11.append(r3);
        r11 = r11.toString();
        com.tencent.smtt.utils.TbsLog.i(r0, r11);
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.FileUtil.e(android.content.Context):java.nio.channels.FileLock");
    }

    public static java.nio.channels.FileLock f(android.content.Context r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "tbs_rename_lock";
        r9 = a(r9, r0);
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "getTbsCoreRenameFileLock #1 ";
        r1.append(r2);
        r1.append(r9);
        r1 = r1.toString();
        r2 = "FileHelper";
        com.tencent.smtt.utils.TbsLog.i(r2, r1);
        r1 = new java.io.RandomAccessFile;	 Catch:{ all -> 0x003c }
        r9 = r9.getAbsolutePath();	 Catch:{ all -> 0x003c }
        r3 = "rw";	 Catch:{ all -> 0x003c }
        r1.<init>(r9, r3);	 Catch:{ all -> 0x003c }
        d = r1;	 Catch:{ all -> 0x003c }
        r9 = d;	 Catch:{ all -> 0x003c }
        r3 = r9.getChannel();	 Catch:{ all -> 0x003c }
        r4 = 0;	 Catch:{ all -> 0x003c }
        r6 = 9223372036854775807; // 0x7fffffffffffffff float:NaN double:NaN;	 Catch:{ all -> 0x003c }
        r8 = 0;	 Catch:{ all -> 0x003c }
        r9 = r3.tryLock(r4, r6, r8);	 Catch:{ all -> 0x003c }
        goto L_0x0051;
    L_0x003c:
        r9 = new java.lang.StringBuilder;
        r9.<init>();
        r1 = "getTbsCoreRenameFileLock -- excpetion: ";
        r9.append(r1);
        r9.append(r0);
        r9 = r9.toString();
        com.tencent.smtt.utils.TbsLog.e(r2, r9);
        r9 = 0;
    L_0x0051:
        r1 = new java.lang.StringBuilder;
        if (r9 != 0) goto L_0x005b;
    L_0x0055:
        r1.<init>();
        r3 = "getTbsCoreRenameFileLock -- failed: ";
        goto L_0x0060;
    L_0x005b:
        r1.<init>();
        r3 = "getTbsCoreRenameFileLock -- success: ";
    L_0x0060:
        r1.append(r3);
        r1.append(r0);
        r0 = r1.toString();
        com.tencent.smtt.utils.TbsLog.i(r2, r0);
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.FileUtil.f(android.content.Context):java.nio.channels.FileLock");
    }

    private static FileLock g(Context context) {
        Exception e;
        FileLock fileLock = null;
        try {
            TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
            tbsLogInfo.setErrorCode(803);
            File a = a(context, "tbs_rename_lock");
            if (!TbsDownloadConfig.getInstance(context).getTbsCoreLoadRenameFileLockWaitEnable()) {
                return null;
            }
            boolean z = false;
            FileLock fileLock2 = null;
            int i = 0;
            while (i < 20 && fileLock2 == null) {
                try {
                    Thread.sleep(100);
                } catch (Exception e2) {
                    e2.printStackTrace();
                } catch (Throwable th) {
                    try {
                        TbsLog.i(th);
                    } catch (Exception e3) {
                        e = e3;
                        fileLock = fileLock2;
                    }
                }
                d = new RandomAccessFile(a.getAbsolutePath(), "r");
                fileLock2 = d.getChannel().tryLock(0, Long.MAX_VALUE, true);
                i++;
            }
            if (fileLock2 != null) {
                tbsLogInfo.setErrorCode(802);
            } else {
                tbsLogInfo.setErrorCode(801);
            }
            TbsLogReport.getInstance(context).eventReport(EventType.TYPE_SDK_REPORT_INFO, tbsLogInfo);
            String str = "FileHelper";
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("getTbsCoreLoadFileLock,retry num=");
            stringBuilder.append(i);
            stringBuilder.append("success=");
            if (fileLock2 == null) {
                z = true;
            }
            stringBuilder.append(z);
            TbsLog.i(str, stringBuilder.toString());
            return fileLock2;
        } catch (Exception e4) {
            e = e4;
            e.printStackTrace();
            return fileLock;
        }
    }
}
