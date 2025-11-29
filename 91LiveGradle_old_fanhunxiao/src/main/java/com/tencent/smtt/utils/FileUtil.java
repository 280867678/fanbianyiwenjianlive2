package com.tencent.smtt.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsLogReport;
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

@SuppressLint({"NewApi"})
public class FileUtil {

    /* renamed from: a */
    public static String f2720a = null;

    /* renamed from: b */
    public static final AbstractC4722a f2721b = new AbstractC4722a() {
        /* class com.tencent.smtt.utils.FileUtil.C47212 */

        @Override // com.tencent.smtt.utils.FileUtil.AbstractC4722a
        /* renamed from: a */
        public boolean mo52584a(File file, File file2) {
            return file.length() == file2.length() && file.lastModified() == file2.lastModified();
        }
    };

    /* renamed from: c */
    private static final int f2722c = 4;

    /* renamed from: d */
    private static RandomAccessFile f2723d;

    /* renamed from: com.tencent.smtt.utils.FileUtil$a */
    public interface AbstractC4722a {
        /* renamed from: a */
        boolean mo52584a(File file, File file2);
    }

    /* renamed from: com.tencent.smtt.utils.FileUtil$b */
    public interface AbstractC4723b {
        /* renamed from: a */
        boolean mo52583a(InputStream inputStream, ZipEntry zipEntry, String str) throws Exception;
    }

    /* renamed from: a */
    public static long m2932a(InputStream inputStream, OutputStream outputStream) throws IOException, OutOfMemoryError {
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

    /* renamed from: a */
    public static File m2933a(Context context, String str) {
        String str2;
        File file = new File(context.getFilesDir(), "tbs");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!file.canWrite()) {
            str2 = "getPermanentTbsFile -- no permission!";
        } else {
            File file2 = new File(file, str);
            if (!file2.exists()) {
                try {
                    file2.createNewFile();
                } catch (IOException e) {
                    str2 = "getPermanentTbsFile -- exception: " + e;
                }
            }
            return file2;
        }
        TbsLog.m2973e("FileHelper", str2);
        return null;
    }

    /* renamed from: a */
    public static File m2934a(Context context, boolean z, String str) {
        String d = z ? m2962d(context) : m2959c(context);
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

    /* renamed from: a */
    public static String m2935a(Context context, int i) {
        return m2936a(context, context.getApplicationInfo().packageName, i, true);
    }

    /* renamed from: a */
    public static String m2936a(Context context, String str, int i, boolean z) {
        String str2;
        if (context == null) {
            return "";
        }
        try {
            str2 = Environment.getExternalStorageDirectory() + File.separator;
        } catch (Exception e) {
            e.printStackTrace();
            str2 = "";
        }
        switch (i) {
            case 1:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + "tencent" + File.separator + "tbs" + File.separator + str;
            case 2:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + "tbs" + File.separator + "backup" + File.separator + str;
            case 3:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + "tencent" + File.separator + "tbs" + File.separator + "backup" + File.separator + str;
            case 4:
                if (str2.equals("")) {
                    return m2953b(context, "backup");
                }
                String str3 = str2 + "tencent" + File.separator + "tbs" + File.separator + "backup" + File.separator + str;
                if (!z) {
                    return str3;
                }
                File file = new File(str3);
                if (file.exists() && file.canWrite()) {
                    return str3;
                }
                if (file.exists()) {
                    return m2953b(context, "backup");
                }
                file.mkdirs();
                return !file.canWrite() ? m2953b(context, "backup") : str3;
            case 5:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + "tencent" + File.separator + "tbs" + File.separator + str;
            case 6:
                String str4 = f2720a;
                if (str4 != null) {
                    return str4;
                }
                f2720a = m2953b(context, "tbslog");
                return f2720a;
            case 7:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + "tencent" + File.separator + "tbs" + File.separator + "backup" + File.separator + "core";
            case 8:
                return m2953b(context, "env");
            default:
                return "";
        }
    }

    /* renamed from: a */
    public static FileLock m2937a(Context context, FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return null;
        }
        try {
            FileLock tryLock = fileOutputStream.getChannel().tryLock();
            if (tryLock.isValid()) {
                return tryLock;
            }
            return null;
        } catch (OverlappingFileLockException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static synchronized void m2938a(Context context, FileLock fileLock) {
        synchronized (FileUtil.class) {
            TbsLog.m2975i("FileHelper", "releaseTbsCoreRenameFileLock -- lock: " + fileLock);
            FileChannel channel = fileLock.channel();
            if (channel != null && channel.isOpen()) {
                try {
                    fileLock.release();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m2939a(File file, boolean z) {
        TbsLog.m2975i("FileUtils", "delete file,ignore=" + z + file + Log.getStackTraceString(new Throwable()));
        if (file != null && file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    m2939a(file2, z);
                }
                if (!z) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m2940a(File file, boolean z, String str) {
        TbsLog.m2975i("FileUtils", "delete file,ignore=" + z + "except" + str + file + Log.getStackTraceString(new Throwable()));
        if (file != null && file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (!file2.getName().equals(str)) {
                        m2939a(file2, z);
                    }
                }
                if (!z) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m2941a(FileLock fileLock, FileOutputStream fileOutputStream) {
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

    /* renamed from: a */
    public static boolean m2942a(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        return context != null && context.getApplicationContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /* renamed from: a */
    public static boolean m2943a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        m2954b(file);
        return file.mkdirs();
    }

    /* renamed from: a */
    public static boolean m2944a(File file, File file2) throws Exception {
        return m2949a(file.getPath(), file2.getPath());
    }

    /* renamed from: a */
    public static boolean m2945a(File file, File file2, FileFilter fileFilter) throws Exception {
        return m2946a(file, file2, fileFilter, f2721b);
    }

    /* renamed from: a */
    public static boolean m2946a(File file, File file2, FileFilter fileFilter, AbstractC4722a aVar) throws Exception {
        if (file == null || file2 == null || !file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return m2957b(file, file2, fileFilter, aVar);
        }
        File[] listFiles = file.listFiles(fileFilter);
        if (listFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file3 : listFiles) {
            if (!m2945a(file3, new File(file2, file3.getName()), fileFilter)) {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x008c  */
    /* renamed from: a */
    private static boolean m2948a(String str, long j, long j2, long j3) throws Exception {
        FileInputStream fileInputStream;
        Throwable th;
        File file = new File(str);
        if (file.length() != j) {
            TbsLog.m2973e("FileHelper", "file size doesn't match: " + file.length() + " vs " + j);
            return true;
        }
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
                TbsLog.m2975i("FileHelper", "" + file.getName() + ": crc = " + value + ", zipCrc = " + j3);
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
            }
            throw th;
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public static boolean m2949a(String str, String str2) throws Exception {
        return m2951a(str, str2, Build.CPU_ABI, Build.VERSION.SDK_INT >= 8 ? Build.CPU_ABI2 : null, PropertyUtils.getQuickly("ro.product.cpu.upgradeabi", "armeabi"));
    }

    /* JADX WARNING: Removed duplicated region for block: B:61:0x00db  */
    /* renamed from: a */
    private static boolean m2950a(String str, String str2, String str3, String str4, AbstractC4723b bVar) throws Exception {
        Throwable th;
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(str);
            try {
                Enumeration<? extends ZipEntry> entries = zipFile.entries();
                boolean z = false;
                boolean z2 = false;
                while (entries.hasMoreElements()) {
                    ZipEntry zipEntry = (ZipEntry) entries.nextElement();
                    String name = zipEntry.getName();
                    if (name != null) {
                        if (!name.contains("../")) {
                            if (name.startsWith("lib/") || name.startsWith("assets/")) {
                                String substring = name.substring(name.lastIndexOf(47));
                                if (substring.endsWith(".so")) {
                                    if (name.regionMatches(f2722c, str2, 0, str2.length()) && name.charAt(f2722c + str2.length()) == '/') {
                                        z = true;
                                    } else if (str3 != null && name.regionMatches(f2722c, str3, 0, str3.length()) && name.charAt(f2722c + str3.length()) == '/') {
                                        z2 = true;
                                        if (z) {
                                        }
                                    } else if (str4 != null && name.regionMatches(f2722c, str4, 0, str4.length()) && name.charAt(f2722c + str4.length()) == '/' && !z) {
                                        if (z2) {
                                        }
                                    }
                                }
                                InputStream inputStream = zipFile.getInputStream(zipEntry);
                                try {
                                    if (!bVar.mo52583a(inputStream, zipEntry, substring.substring(1))) {
                                        if (inputStream != null) {
                                            inputStream.close();
                                        }
                                        zipFile.close();
                                        return false;
                                    }
                                } finally {
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                }
                            }
                        }
                    }
                }
                zipFile.close();
                return true;
            } catch (Throwable th2) {
                th = th2;
                if (zipFile != null) {
                    zipFile.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            zipFile = null;
            if (zipFile != null) {
            }
            throw th;
        }
    }

    /* renamed from: a */
    private static boolean m2951a(String str, final String str2, String str3, String str4, String str5) throws Exception {
        return m2950a(str, str3, str4, str5, new AbstractC4723b() {
            /* class com.tencent.smtt.utils.FileUtil.C47201 */

            @Override // com.tencent.smtt.utils.FileUtil.AbstractC4723b
            /* renamed from: a */
            public boolean mo52583a(InputStream inputStream, ZipEntry zipEntry, String str) throws Exception {
                try {
                    return FileUtil.m2958b(inputStream, zipEntry, str2, str);
                } catch (Exception e) {
                    throw new Exception("copyFileIfChanged Exception", e);
                }
            }
        });
    }

    /* renamed from: b */
    public static FileOutputStream m2952b(Context context, boolean z, String str) {
        File a = m2934a(context, z, str);
        if (a == null) {
            return null;
        }
        try {
            return new FileOutputStream(a);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private static String m2953b(Context context, String str) {
        if (context == null) {
            return "";
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        try {
            return context.getExternalFilesDir(str).getAbsolutePath();
        } catch (Throwable th) {
            TbsLog.m2977i(th);
            try {
                return Environment.getExternalStorageDirectory() + File.separator + "Android" + File.separator + "data" + File.separator + context.getApplicationInfo().packageName + File.separator + "files" + File.separator + str;
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    /* renamed from: b */
    public static void m2954b(File file) {
        m2939a(file, false);
    }

    /* renamed from: b */
    public static boolean m2955b(Context context) {
        long a = C4762p.m3129a();
        boolean z = a >= TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
        if (!z) {
            TbsLog.m2973e(TbsDownloader.LOGTAG, "[TbsApkDwonloader.hasEnoughFreeSpace] freeSpace too small,  freeSpace = " + a);
        }
        return z;
    }

    /* renamed from: b */
    public static boolean m2956b(File file, File file2) throws Exception {
        return m2945a(file, file2, (FileFilter) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0098  */
    /* renamed from: b */
    private static boolean m2957b(File file, File file2, FileFilter fileFilter, AbstractC4722a aVar) throws Exception {
        FileChannel fileChannel;
        Throwable th;
        if (file == null || file2 == null) {
            return false;
        }
        if (fileFilter != null && !fileFilter.accept(file)) {
            return false;
        }
        FileChannel fileChannel2 = null;
        try {
            if (file.exists()) {
                if (file.isFile()) {
                    if (file2.exists()) {
                        if (aVar != null && aVar.mo52584a(file, file2)) {
                            return true;
                        }
                        m2954b(file2);
                    }
                    File parentFile = file2.getParentFile();
                    if (parentFile.isFile()) {
                        m2954b(parentFile);
                    }
                    if (!parentFile.exists() && !parentFile.mkdirs()) {
                        return false;
                    }
                    FileChannel channel = new FileInputStream(file).getChannel();
                    try {
                        FileChannel channel2 = new FileOutputStream(file2).getChannel();
                        long size = channel.size();
                        if (channel2.transferFrom(channel, 0, size) != size) {
                            m2954b(file2);
                            if (channel != null) {
                                channel.close();
                            }
                            if (channel2 != null) {
                                channel2.close();
                            }
                            return false;
                        }
                        if (channel != null) {
                            channel.close();
                        }
                        if (channel2 != null) {
                            channel2.close();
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
            }
            if (fileChannel != null) {
            }
            throw th;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00ac  */
    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static boolean m2958b(InputStream inputStream, ZipEntry zipEntry, String str, String str2) throws Exception {
        Throwable th;
        IOException e;
        m2943a(new File(str));
        String str3 = str + File.separator + str2;
        File file = new File(str3);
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
                if (m2948a(str3, zipEntry.getSize(), zipEntry.getTime(), zipEntry.getCrc())) {
                    TbsLog.m2973e("FileHelper", "file is different: " + str3);
                    return false;
                } else if (file.setLastModified(zipEntry.getTime())) {
                    return true;
                } else {
                    TbsLog.m2973e("FileHelper", "Couldn't set time for dst file " + file);
                    return true;
                }
            } catch (IOException e2) {
                e = e2;
                fileOutputStream = fileOutputStream2;
                try {
                    m2954b(file);
                    throw new IOException("Couldn't write dst file " + file, e);
                } catch (Throwable th2) {
                    th = th2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                }
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            m2954b(file);
            throw new IOException("Couldn't write dst file " + file, e);
        }
    }

    /* renamed from: c */
    public static String m2959c(Context context) {
        return Environment.getExternalStorageDirectory() + File.separator + "tbs" + File.separator + "file_locks";
    }

    /* renamed from: c */
    public static boolean m2960c(File file) {
        return file != null && file.exists() && file.isFile() && file.length() > 0;
    }

    public static int copy(InputStream inputStream, OutputStream outputStream) throws IOException, OutOfMemoryError {
        long a = m2932a(inputStream, outputStream);
        if (a > 2147483647L) {
            return -1;
        }
        return (int) a;
    }

    /* renamed from: d */
    public static FileOutputStream m2961d(File file) throws IOException {
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                throw new IOException("File '" + file + "' could not be created");
            }
        } else if (file.isDirectory()) {
            throw new IOException("File '" + file + "' exists but is a directory");
        } else if (!file.canWrite()) {
            throw new IOException("File '" + file + "' cannot be written to");
        }
        return new FileOutputStream(file);
    }

    /* renamed from: d */
    static String m2962d(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_private");
        if (file.isDirectory() || file.mkdir()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    /* renamed from: e */
    public static FileLock m2963e(Context context) {
        boolean z;
        StringBuilder sb;
        String str;
        String str2;
        TbsLog.m2975i("FileHelper", "getTbsCoreLoadFileLock #1");
        try {
            z = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            z = true;
        }
        FileLock fileLock = null;
        if (!z) {
            FileOutputStream b = m2952b(context, true, "tbs_rename_lock");
            if (b == null) {
                str2 = "init -- failed to get rename fileLock#1!";
            } else {
                fileLock = m2937a(context, b);
                str2 = fileLock == null ? "init -- failed to get rename fileLock#2!" : "init -- get rename fileLock success!";
            }
            TbsLog.m2975i("FileHelper", str2);
            TbsLog.m2975i("FileHelper", "getTbsCoreLoadFileLock #2 renameFileLock is " + fileLock);
            return fileLock;
        }
        TbsLog.m2975i("FileHelper", "getTbsCoreLoadFileLock #3");
        File a = m2933a(context, "tbs_rename_lock");
        TbsLog.m2975i("FileHelper", "getTbsCoreLoadFileLock #4 " + a);
        try {
            f2723d = new RandomAccessFile(a.getAbsolutePath(), "r");
            fileLock = f2723d.getChannel().tryLock(0, Long.MAX_VALUE, true);
        } catch (Throwable th) {
            TbsLog.m2973e("FileHelper", "getTbsCoreLoadFileLock -- exception: " + th);
        }
        if (fileLock == null) {
            fileLock = m2965g(context);
        }
        if (fileLock == null) {
            str = "getTbsCoreLoadFileLock -- failed: ";
        } else {
            sb = new StringBuilder();
            str = "getTbsCoreLoadFileLock -- success: ";
        }
        sb.append(str);
        sb.append("tbs_rename_lock");
        TbsLog.m2975i("FileHelper", sb.toString());
        return fileLock;
    }

    /* renamed from: f */
    public static FileLock m2964f(Context context) {
        FileLock fileLock;
        StringBuilder sb;
        String str;
        File a = m2933a(context, "tbs_rename_lock");
        TbsLog.m2975i("FileHelper", "getTbsCoreRenameFileLock #1 " + a);
        try {
            f2723d = new RandomAccessFile(a.getAbsolutePath(), "rw");
            fileLock = f2723d.getChannel().tryLock(0, Long.MAX_VALUE, false);
        } catch (Throwable unused) {
            TbsLog.m2973e("FileHelper", "getTbsCoreRenameFileLock -- excpetion: " + "tbs_rename_lock");
            fileLock = null;
        }
        if (fileLock == null) {
            str = "getTbsCoreRenameFileLock -- failed: ";
        } else {
            sb = new StringBuilder();
            str = "getTbsCoreRenameFileLock -- success: ";
        }
        sb.append(str);
        sb.append("tbs_rename_lock");
        TbsLog.m2975i("FileHelper", sb.toString());
        return fileLock;
    }

    /* renamed from: g */
    private static FileLock m2965g(Context context) {
        Exception e;
        FileLock fileLock = null;
        try {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
            tbsLogInfo.setErrorCode(803);
            File a = m2933a(context, "tbs_rename_lock");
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
                        TbsLog.m2977i(th);
                    } catch (Exception e3) {
                        e = e3;
                        fileLock = fileLock2;
                        e.printStackTrace();
                        return fileLock;
                    }
                }
                f2723d = new RandomAccessFile(a.getAbsolutePath(), "r");
                fileLock2 = f2723d.getChannel().tryLock(0, Long.MAX_VALUE, true);
                i++;
            }
            if (fileLock2 != null) {
                tbsLogInfo.setErrorCode(802);
            } else {
                tbsLogInfo.setErrorCode(801);
            }
            TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_SDK_REPORT_INFO, tbsLogInfo);
            StringBuilder sb = new StringBuilder();
            sb.append("getTbsCoreLoadFileLock,retry num=");
            sb.append(i);
            sb.append("success=");
            if (fileLock2 == null) {
                z = true;
            }
            sb.append(z);
            TbsLog.m2975i("FileHelper", sb.toString());
            return fileLock2;
        } catch (Exception e4) {
            e = e4;
            e.printStackTrace();
            return fileLock;
        }
    }
}
