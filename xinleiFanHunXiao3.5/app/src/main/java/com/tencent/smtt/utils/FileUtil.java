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
import com.yanzhenjie.permission.runtime.Permission;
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
/* loaded from: classes9.dex */
public class FileUtil {

    /* renamed from: a */
    public static String f3970a = null;

    /* renamed from: b */
    public static final AbstractC8623a f3971b = new AbstractC8623a() { // from class: com.tencent.smtt.utils.FileUtil.2
        @Override // com.tencent.smtt.utils.FileUtil.AbstractC8623a
        /* renamed from: a */
        public boolean mo401a(File file, File file2) {
            return file.length() == file2.length() && file.lastModified() == file2.lastModified();
        }
    };

    /* renamed from: c */
    private static final int f3972c = 4;

    /* renamed from: d */
    private static RandomAccessFile f3973d;

    /* renamed from: com.tencent.smtt.utils.FileUtil$a */
    /* loaded from: classes9.dex */
    public interface AbstractC8623a {
        /* renamed from: a */
        boolean mo401a(File file, File file2);
    }

    /* renamed from: com.tencent.smtt.utils.FileUtil$b */
    /* loaded from: classes9.dex */
    public interface AbstractC8624b {
        /* renamed from: a */
        boolean mo400a(InputStream inputStream, ZipEntry zipEntry, String str) throws Exception;
    }

    /* renamed from: a */
    public static long m422a(InputStream inputStream, OutputStream outputStream) throws IOException, OutOfMemoryError {
        if (inputStream == null) {
            return -1L;
        }
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                return j;
            }
            outputStream.write(bArr, 0, read);
            j += read;
        }
    }

    /* renamed from: a */
    public static File m432a(Context context, String str) {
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
        TbsLog.m396e("FileHelper", str2);
        return null;
    }

    /* renamed from: a */
    public static File m429a(Context context, boolean z, String str) {
        String d = z ? m406d(context) : m408c(context);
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
    public static String m434a(Context context, int i) {
        return m431a(context, context.getApplicationInfo().packageName, i, true);
    }

    /* renamed from: a */
    public static String m431a(Context context, String str, int i, boolean z) {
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
                    return m414b(context, "backup");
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
                    return m414b(context, "backup");
                }
                file.mkdirs();
                return !file.canWrite() ? m414b(context, "backup") : str3;
            case 5:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + "tencent" + File.separator + "tbs" + File.separator + str;
            case 6:
                String str4 = f3970a;
                if (str4 != null) {
                    return str4;
                }
                f3970a = m414b(context, "tbslog");
                return f3970a;
            case 7:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + "tencent" + File.separator + "tbs" + File.separator + "backup" + File.separator + "core";
            case 8:
                return m414b(context, "env");
            default:
                return "";
        }
    }

    /* renamed from: a */
    public static FileLock m433a(Context context, FileOutputStream fileOutputStream) {
        FileLock tryLock;
        if (fileOutputStream == null) {
            return null;
        }
        try {
            tryLock = fileOutputStream.getChannel().tryLock();
        } catch (OverlappingFileLockException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (tryLock.isValid()) {
            return tryLock;
        }
        return null;
    }

    /* renamed from: a */
    public static synchronized void m430a(Context context, FileLock fileLock) {
        synchronized (FileUtil.class) {
            TbsLog.m394i("FileHelper", "releaseTbsCoreRenameFileLock -- lock: " + fileLock);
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
    public static void m424a(File file, boolean z) {
        TbsLog.m394i("FileUtils", "delete file,ignore=" + z + file + Log.getStackTraceString(new Throwable()));
        if (file != null && file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    m424a(file2, z);
                }
                if (!z) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m423a(File file, boolean z, String str) {
        TbsLog.m394i("FileUtils", "delete file,ignore=" + z + "except" + str + file + Log.getStackTraceString(new Throwable()));
        if (file != null && file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (!file2.getName().equals(str)) {
                        m424a(file2, z);
                    }
                }
                if (!z) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m416a(FileLock fileLock, FileOutputStream fileOutputStream) {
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
    public static boolean m435a(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        return context != null && context.getApplicationContext().checkSelfPermission(Permission.WRITE_EXTERNAL_STORAGE) == 0;
    }

    /* renamed from: a */
    public static boolean m428a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        m412b(file);
        return file.mkdirs();
    }

    /* renamed from: a */
    public static boolean m427a(File file, File file2) throws Exception {
        return m419a(file.getPath(), file2.getPath());
    }

    /* renamed from: a */
    public static boolean m426a(File file, File file2, FileFilter fileFilter) throws Exception {
        return m425a(file, file2, fileFilter, f3971b);
    }

    /* renamed from: a */
    public static boolean m425a(File file, File file2, FileFilter fileFilter, AbstractC8623a aVar) throws Exception {
        if (file == null || file2 == null || !file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return m410b(file, file2, fileFilter, aVar);
        }
        File[] listFiles = file.listFiles(fileFilter);
        if (listFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file3 : listFiles) {
            if (!m426a(file3, new File(file2, file3.getName()), fileFilter)) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: a */
    private static boolean m420a(String str, long j, long j2, long j3) throws Exception {
        Throwable th;
        File file = new File(str);
        if (file.length() != j) {
            TbsLog.m396e("FileHelper", "file size doesn't match: " + file.length() + " vs " + j);
            return true;
        }
        FileInputStream fileInputStream = null;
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
                TbsLog.m394i("FileHelper", "" + file.getName() + ": crc = " + value + ", zipCrc = " + j3);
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
        }
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public static boolean m419a(String str, String str2) throws Exception {
        return m417a(str, str2, Build.CPU_ABI, Build.VERSION.SDK_INT >= 8 ? Build.CPU_ABI2 : null, PropertyUtils.getQuickly("ro.product.cpu.upgradeabi", "armeabi"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0093, code lost:
        if (r6.regionMatches(com.tencent.smtt.utils.FileUtil.f3972c, r14, 0, r14.length()) == false) goto L_0x000e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a0, code lost:
        if (r6.charAt(com.tencent.smtt.utils.FileUtil.f3972c + r14.length()) != '/') goto L_0x000e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a2, code lost:
        if (r3 != false) goto L_0x000e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a4, code lost:
        if (r4 == false) goto L_0x00a8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x000e, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x000e, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x000e, code lost:
        continue;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m418a(String str, String str2, String str3, String str4, AbstractC8624b bVar) throws Exception {
        Throwable th;
        Enumeration<? extends ZipEntry> entries;
        boolean z;
        boolean z2;
        ZipFile zipFile = null;
        try {
            zipFile = new ZipFile(str);
            try {
                entries = zipFile.entries();
                z = false;
                z2 = false;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        while (entries.hasMoreElements()) {
            ZipEntry zipEntry = (ZipEntry) entries.nextElement();
            String name = zipEntry.getName();
            if (name != null && !name.contains("../") && (name.startsWith("lib/") || name.startsWith("assets/"))) {
                String substring = name.substring(name.lastIndexOf(47));
                if (substring.endsWith(".so")) {
                    if (!name.regionMatches(f3972c, str2, 0, str2.length()) || name.charAt(f3972c + str2.length()) != '/') {
                        if (str3 != null && name.regionMatches(f3972c, str3, 0, str3.length()) && name.charAt(f3972c + str3.length()) == '/') {
                            z2 = true;
                            if (z) {
                            }
                        }
                        th = th2;
                        if (zipFile != null) {
                            zipFile.close();
                        }
                        throw th;
                    }
                    z = true;
                }
                InputStream inputStream = zipFile.getInputStream(zipEntry);
                if (!bVar.mo400a(inputStream, zipEntry, substring.substring(1))) {
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    zipFile.close();
                    return false;
                } else if (inputStream != null) {
                    inputStream.close();
                }
            }
        }
        zipFile.close();
        return true;
    }

    /* renamed from: a */
    private static boolean m417a(String str, final String str2, String str3, String str4, String str5) throws Exception {
        return m418a(str, str3, str4, str5, new AbstractC8624b() { // from class: com.tencent.smtt.utils.FileUtil.1
            @Override // com.tencent.smtt.utils.FileUtil.AbstractC8624b
            /* renamed from: a */
            public boolean mo400a(InputStream inputStream, ZipEntry zipEntry, String str6) throws Exception {
                try {
                    return FileUtil.m409b(inputStream, zipEntry, str2, str6);
                } catch (Exception e) {
                    throw new Exception("copyFileIfChanged Exception", e);
                }
            }
        });
    }

    /* renamed from: b */
    public static FileOutputStream m413b(Context context, boolean z, String str) {
        File a = m429a(context, z, str);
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
    private static String m414b(Context context, String str) {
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
            TbsLog.m392i(th);
            try {
                return Environment.getExternalStorageDirectory() + File.separator + autoconf.CONFIG_USERLAND_NAME + File.separator + "data" + File.separator + context.getApplicationInfo().packageName + File.separator + "files" + File.separator + str;
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    /* renamed from: b */
    public static void m412b(File file) {
        m424a(file, false);
    }

    /* renamed from: b */
    public static boolean m415b(Context context) {
        long a = C8663p.m251a();
        boolean z = a >= TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
        if (!z) {
            TbsLog.m396e(TbsDownloader.LOGTAG, "[TbsApkDwonloader.hasEnoughFreeSpace] freeSpace too small,  freeSpace = " + a);
        }
        return z;
    }

    /* renamed from: b */
    public static boolean m411b(File file, File file2) throws Exception {
        return m426a(file, file2, (FileFilter) null);
    }

    /* renamed from: b */
    private static boolean m410b(File file, File file2, FileFilter fileFilter, AbstractC8623a aVar) throws Exception {
        Throwable th;
        if (file == null || file2 == null) {
            return false;
        }
        if (fileFilter != null && !fileFilter.accept(file)) {
            return false;
        }
        FileChannel fileChannel = 0;
        try {
            if (file.exists() && file.isFile()) {
                if (file2.exists()) {
                    if (aVar != null && aVar.mo401a(file, file2)) {
                        return true;
                    }
                    m412b(file2);
                }
                File parentFile = file2.getParentFile();
                if (parentFile.isFile()) {
                    m412b(parentFile);
                }
                if (!parentFile.exists() && !parentFile.mkdirs()) {
                    return false;
                }
                FileChannel channel = new FileInputStream(file).getChannel();
                try {
                    fileChannel = new FileOutputStream(file2).getChannel();
                    long size = channel.size();
                    if (fileChannel.transferFrom(channel, 0L, size) != size) {
                        m412b(file2);
                        if (channel != null) {
                            channel.close();
                        }
                        if (fileChannel != null) {
                            fileChannel.close();
                        }
                        return false;
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel = channel;
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    throw th;
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileChannel = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static boolean m409b(InputStream inputStream, ZipEntry zipEntry, String str, String str2) throws Exception {
        Throwable th;
        IOException e;
        FileOutputStream fileOutputStream;
        m428a(new File(str));
        String str3 = str + File.separator + str2;
        File file = new File(str3);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int read = inputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            }
            fileOutputStream.close();
            if (m420a(str3, zipEntry.getSize(), zipEntry.getTime(), zipEntry.getCrc())) {
                TbsLog.m396e("FileHelper", "file is different: " + str3);
                return false;
            } else if (file.setLastModified(zipEntry.getTime())) {
                return true;
            } else {
                TbsLog.m396e("FileHelper", "Couldn't set time for dst file " + file);
                return true;
            }
        } catch (IOException e3) {
            e = e3;
            m412b(file);
            throw new IOException("Couldn't write dst file " + file, e);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            throw th;
        }
    }

    /* renamed from: c */
    public static String m408c(Context context) {
        return Environment.getExternalStorageDirectory() + File.separator + "tbs" + File.separator + "file_locks";
    }

    /* renamed from: c */
    public static boolean m407c(File file) {
        return file != null && file.exists() && file.isFile() && file.length() > 0;
    }

    public static int copy(InputStream inputStream, OutputStream outputStream) throws IOException, OutOfMemoryError {
        long a = m422a(inputStream, outputStream);
        if (a > 2147483647L) {
            return -1;
        }
        return (int) a;
    }

    /* renamed from: d */
    public static FileOutputStream m405d(File file) throws IOException {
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
    static String m406d(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_private");
        if (file.isDirectory() || file.mkdir()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    /* renamed from: e */
    public static FileLock m404e(Context context) {
        boolean z;
        StringBuilder sb;
        String str;
        String str2;
        TbsLog.m394i("FileHelper", "getTbsCoreLoadFileLock #1");
        try {
            z = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            z = true;
        }
        FileLock fileLock = null;
        if (!z) {
            FileOutputStream b = m413b(context, true, "tbs_rename_lock");
            if (b == null) {
                str2 = "init -- failed to get rename fileLock#1!";
            } else {
                fileLock = m433a(context, b);
                str2 = fileLock == null ? "init -- failed to get rename fileLock#2!" : "init -- get rename fileLock success!";
            }
            TbsLog.m394i("FileHelper", str2);
            TbsLog.m394i("FileHelper", "getTbsCoreLoadFileLock #2 renameFileLock is " + fileLock);
            return fileLock;
        }
        TbsLog.m394i("FileHelper", "getTbsCoreLoadFileLock #3");
        File a = m432a(context, "tbs_rename_lock");
        TbsLog.m394i("FileHelper", "getTbsCoreLoadFileLock #4 " + a);
        try {
            f3973d = new RandomAccessFile(a.getAbsolutePath(), "r");
            fileLock = f3973d.getChannel().tryLock(0L, Long.MAX_VALUE, true);
        } catch (Throwable th) {
            TbsLog.m396e("FileHelper", "getTbsCoreLoadFileLock -- exception: " + th);
        }
        if (fileLock == null) {
            fileLock = m402g(context);
        }
        if (fileLock == null) {
            sb = new StringBuilder();
            str = "getTbsCoreLoadFileLock -- failed: ";
        } else {
            sb = new StringBuilder();
            str = "getTbsCoreLoadFileLock -- success: ";
        }
        sb.append(str);
        sb.append("tbs_rename_lock");
        TbsLog.m394i("FileHelper", sb.toString());
        return fileLock;
    }

    /* renamed from: f */
    public static FileLock m403f(Context context) {
        FileLock fileLock;
        String str;
        StringBuilder sb;
        File a = m432a(context, "tbs_rename_lock");
        TbsLog.m394i("FileHelper", "getTbsCoreRenameFileLock #1 " + a);
        try {
            f3973d = new RandomAccessFile(a.getAbsolutePath(), "rw");
            fileLock = f3973d.getChannel().tryLock(0L, Long.MAX_VALUE, false);
        } catch (Throwable unused) {
            TbsLog.m396e("FileHelper", "getTbsCoreRenameFileLock -- excpetion: tbs_rename_lock");
            fileLock = null;
        }
        if (fileLock == null) {
            sb = new StringBuilder();
            str = "getTbsCoreRenameFileLock -- failed: ";
        } else {
            sb = new StringBuilder();
            str = "getTbsCoreRenameFileLock -- success: ";
        }
        sb.append(str);
        sb.append("tbs_rename_lock");
        TbsLog.m394i("FileHelper", sb.toString());
        return fileLock;
    }

    /* renamed from: g */
    private static FileLock m402g(Context context) {
        try {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
            tbsLogInfo.setErrorCode(803);
            File a = m432a(context, "tbs_rename_lock");
            if (!TbsDownloadConfig.getInstance(context).getTbsCoreLoadRenameFileLockWaitEnable()) {
                return null;
            }
            boolean z = false;
            FileLock fileLock = null;
            int i = 0;
            while (i < 20 && fileLock == null) {
                try {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    f3973d = new RandomAccessFile(a.getAbsolutePath(), "r");
                    fileLock = f3973d.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                    i++;
                }
            }
            if (fileLock != null) {
                tbsLogInfo.setErrorCode(802);
            } else {
                tbsLogInfo.setErrorCode(801);
            }
            TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_SDK_REPORT_INFO, tbsLogInfo);
            StringBuilder sb = new StringBuilder();
            sb.append("getTbsCoreLoadFileLock,retry num=");
            sb.append(i);
            sb.append("success=");
            if (fileLock == null) {
                z = true;
            }
            sb.append(z);
            TbsLog.m394i("FileHelper", sb.toString());
            return fileLock;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
