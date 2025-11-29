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
import com.umeng.socialize.net.utils.C16443b;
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
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;

@SuppressLint({"NewApi"})
/* loaded from: classes3.dex */
public class FileUtil {

    /* renamed from: a */
    public static String f46427a = null;

    /* renamed from: b */
    public static final AbstractC13261a f46428b = new AbstractC13261a() { // from class: com.tencent.smtt.utils.FileUtil.2
        @Override // com.tencent.smtt.utils.FileUtil.AbstractC13261a
        /* renamed from: a */
        public boolean mo26602a(File file, File file2) {
            return file.length() == file2.length() && file.lastModified() == file2.lastModified();
        }
    };

    /* renamed from: c */
    private static final int f46429c = 4;

    /* renamed from: d */
    private static RandomAccessFile f46430d;

    /* renamed from: com.tencent.smtt.utils.FileUtil$a */
    /* loaded from: classes2.dex */
    public interface AbstractC13261a {
        /* renamed from: a */
        boolean mo26602a(File file, File file2);
    }

    /* renamed from: com.tencent.smtt.utils.FileUtil$b */
    /* loaded from: classes2.dex */
    public interface AbstractC13262b {
        /* renamed from: a */
        boolean mo26601a(InputStream inputStream, ZipEntry zipEntry, String str) throws Exception;
    }

    /* renamed from: a */
    public static long m26623a(InputStream inputStream, OutputStream outputStream) throws IOException, OutOfMemoryError {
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
    public static File m26633a(Context context, String str) {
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
        TbsLog.m26597e("FileHelper", str2);
        return null;
    }

    /* renamed from: a */
    public static File m26630a(Context context, boolean z, String str) {
        String d = z ? m26607d(context) : m26609c(context);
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
    public static String m26635a(Context context, int i) {
        return m26632a(context, context.getApplicationInfo().packageName, i, true);
    }

    /* renamed from: a */
    public static String m26632a(Context context, String str, int i, boolean z) {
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
                return str2 + C16443b.f51483T + File.separator + "tbs" + File.separator + str;
            case 2:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + "tbs" + File.separator + "backup" + File.separator + str;
            case 3:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + C16443b.f51483T + File.separator + "tbs" + File.separator + "backup" + File.separator + str;
            case 4:
                if (str2.equals("")) {
                    return m26615b(context, "backup");
                }
                String str3 = str2 + C16443b.f51483T + File.separator + "tbs" + File.separator + "backup" + File.separator + str;
                if (!z) {
                    return str3;
                }
                File file = new File(str3);
                if (file.exists() && file.canWrite()) {
                    return str3;
                }
                if (file.exists()) {
                    return m26615b(context, "backup");
                }
                file.mkdirs();
                return !file.canWrite() ? m26615b(context, "backup") : str3;
            case 5:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + C16443b.f51483T + File.separator + "tbs" + File.separator + str;
            case 6:
                String str4 = f46427a;
                if (str4 != null) {
                    return str4;
                }
                f46427a = m26615b(context, "tbslog");
                return f46427a;
            case 7:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + C16443b.f51483T + File.separator + "tbs" + File.separator + "backup" + File.separator + "core";
            case 8:
                return m26615b(context, "env");
            default:
                return "";
        }
    }

    /* renamed from: a */
    public static FileLock m26634a(Context context, FileOutputStream fileOutputStream) {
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
    public static synchronized void m26631a(Context context, FileLock fileLock) {
        synchronized (FileUtil.class) {
            TbsLog.m26595i("FileHelper", "releaseTbsCoreRenameFileLock -- lock: " + fileLock);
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
    public static void m26625a(File file, boolean z) {
        TbsLog.m26595i("FileUtils", "delete file,ignore=" + z + file + Log.getStackTraceString(new Throwable()));
        if (file != null && file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    m26625a(file2, z);
                }
                if (!z) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m26624a(File file, boolean z, String str) {
        TbsLog.m26595i("FileUtils", "delete file,ignore=" + z + "except" + str + file + Log.getStackTraceString(new Throwable()));
        if (file != null && file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (!file2.getName().equals(str)) {
                        m26625a(file2, z);
                    }
                }
                if (!z) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m26617a(FileLock fileLock, FileOutputStream fileOutputStream) {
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
    public static boolean m26636a(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        return context != null && context.getApplicationContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /* renamed from: a */
    public static boolean m26629a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        m26613b(file);
        return file.mkdirs();
    }

    /* renamed from: a */
    public static boolean m26628a(File file, File file2) throws Exception {
        return m26620a(file.getPath(), file2.getPath());
    }

    /* renamed from: a */
    public static boolean m26627a(File file, File file2, FileFilter fileFilter) throws Exception {
        return m26626a(file, file2, fileFilter, f46428b);
    }

    /* renamed from: a */
    public static boolean m26626a(File file, File file2, FileFilter fileFilter, AbstractC13261a aVar) throws Exception {
        if (file == null || file2 == null || !file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return m26611b(file, file2, fileFilter, aVar);
        }
        File[] listFiles = file.listFiles(fileFilter);
        if (listFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file3 : listFiles) {
            if (!m26627a(file3, new File(file2, file3.getName()), fileFilter)) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: a */
    private static boolean m26621a(String str, long j, long j2, long j3) throws Exception {
        Throwable th;
        File file = new File(str);
        if (file.length() != j) {
            TbsLog.m26597e("FileHelper", "file size doesn't match: " + file.length() + " vs " + j);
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
                TbsLog.m26595i("FileHelper", "" + file.getName() + ": crc = " + value + ", zipCrc = " + j3);
                if (value != j3) {
                    fileInputStream.close();
                    return true;
                }
                fileInputStream.close();
                return false;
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
    public static boolean m26620a(String str, String str2) throws Exception {
        return m26618a(str, str2, Build.CPU_ABI, Build.VERSION.SDK_INT >= 8 ? Build.CPU_ABI2 : null, PropertyUtils.getQuickly("ro.product.cpu.upgradeabi", "armeabi"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
        if (r6.regionMatches(com.tencent.smtt.utils.FileUtil.f46429c, r14, 0, r14.length()) == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a2, code lost:
        if (r6.charAt(com.tencent.smtt.utils.FileUtil.f46429c + r14.length()) != '/') goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a4, code lost:
        if (r3 != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a6, code lost:
        if (r4 == false) goto L81;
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean m26619a(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, com.tencent.smtt.utils.FileUtil.AbstractC13262b r15) throws java.lang.Exception {
        /*
            r0 = 0
            java.util.zip.ZipFile r1 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> Ld5
            r1.<init>(r11)     // Catch: java.lang.Throwable -> Ld5
            java.util.Enumeration r11 = r1.entries()     // Catch: java.lang.Throwable -> Ld3
            r0 = 1
            r2 = 0
            r3 = 0
            r4 = 0
        Le:
            boolean r5 = r11.hasMoreElements()     // Catch: java.lang.Throwable -> Ld3
            if (r5 == 0) goto Lcf
            java.lang.Object r5 = r11.nextElement()     // Catch: java.lang.Throwable -> Ld3
            java.util.zip.ZipEntry r5 = (java.util.zip.ZipEntry) r5     // Catch: java.lang.Throwable -> Ld3
            java.lang.String r6 = r5.getName()     // Catch: java.lang.Throwable -> Ld3
            if (r6 != 0) goto L21
            goto Le
        L21:
            java.lang.String r7 = "../"
            boolean r7 = r6.contains(r7)     // Catch: java.lang.Throwable -> Ld3
            if (r7 == 0) goto L2a
            goto Le
        L2a:
            java.lang.String r7 = "lib/"
            boolean r7 = r6.startsWith(r7)     // Catch: java.lang.Throwable -> Ld3
            if (r7 != 0) goto L3b
            java.lang.String r7 = "assets/"
            boolean r7 = r6.startsWith(r7)     // Catch: java.lang.Throwable -> Ld3
            if (r7 != 0) goto L3b
            goto Le
        L3b:
            r7 = 47
            int r8 = r6.lastIndexOf(r7)     // Catch: java.lang.Throwable -> Ld3
            java.lang.String r8 = r6.substring(r8)     // Catch: java.lang.Throwable -> Ld3
            java.lang.String r9 = ".so"
            boolean r9 = r8.endsWith(r9)     // Catch: java.lang.Throwable -> Ld3
            if (r9 == 0) goto Laa
            int r9 = com.tencent.smtt.utils.FileUtil.f46429c     // Catch: java.lang.Throwable -> Ld3
            int r10 = r12.length()     // Catch: java.lang.Throwable -> Ld3
            boolean r9 = r6.regionMatches(r9, r12, r2, r10)     // Catch: java.lang.Throwable -> Ld3
            if (r9 == 0) goto L68
            int r9 = com.tencent.smtt.utils.FileUtil.f46429c     // Catch: java.lang.Throwable -> Ld3
            int r10 = r12.length()     // Catch: java.lang.Throwable -> Ld3
            int r9 = r9 + r10
            char r9 = r6.charAt(r9)     // Catch: java.lang.Throwable -> Ld3
            if (r9 != r7) goto L68
            r3 = 1
            goto Laa
        L68:
            if (r13 == 0) goto L89
            int r9 = com.tencent.smtt.utils.FileUtil.f46429c     // Catch: java.lang.Throwable -> Ld3
            int r10 = r13.length()     // Catch: java.lang.Throwable -> Ld3
            boolean r9 = r6.regionMatches(r9, r13, r2, r10)     // Catch: java.lang.Throwable -> Ld3
            if (r9 == 0) goto L89
            int r9 = com.tencent.smtt.utils.FileUtil.f46429c     // Catch: java.lang.Throwable -> Ld3
            int r10 = r13.length()     // Catch: java.lang.Throwable -> Ld3
            int r9 = r9 + r10
            char r9 = r6.charAt(r9)     // Catch: java.lang.Throwable -> Ld3
            if (r9 != r7) goto L89
            if (r3 == 0) goto L87
            r4 = 1
            goto Le
        L87:
            r4 = 1
            goto Laa
        L89:
            if (r14 == 0) goto Le
            int r9 = com.tencent.smtt.utils.FileUtil.f46429c     // Catch: java.lang.Throwable -> Ld3
            int r10 = r14.length()     // Catch: java.lang.Throwable -> Ld3
            boolean r9 = r6.regionMatches(r9, r14, r2, r10)     // Catch: java.lang.Throwable -> Ld3
            if (r9 == 0) goto Le
            int r9 = com.tencent.smtt.utils.FileUtil.f46429c     // Catch: java.lang.Throwable -> Ld3
            int r10 = r14.length()     // Catch: java.lang.Throwable -> Ld3
            int r9 = r9 + r10
            char r6 = r6.charAt(r9)     // Catch: java.lang.Throwable -> Ld3
            if (r6 != r7) goto Le
            if (r3 != 0) goto Le
            if (r4 == 0) goto Laa
            goto Le
        Laa:
            java.io.InputStream r6 = r1.getInputStream(r5)     // Catch: java.lang.Throwable -> Ld3
            java.lang.String r7 = r8.substring(r0)     // Catch: java.lang.Throwable -> Lc8
            boolean r5 = r15.mo26601a(r6, r5, r7)     // Catch: java.lang.Throwable -> Lc8
            if (r5 != 0) goto Lc1
            if (r6 == 0) goto Lbd
            r6.close()     // Catch: java.lang.Throwable -> Ld3
        Lbd:
            r1.close()
            return r2
        Lc1:
            if (r6 == 0) goto Le
            r6.close()     // Catch: java.lang.Throwable -> Ld3
            goto Le
        Lc8:
            r11 = move-exception
            if (r6 == 0) goto Lce
            r6.close()     // Catch: java.lang.Throwable -> Ld3
        Lce:
            throw r11     // Catch: java.lang.Throwable -> Ld3
        Lcf:
            r1.close()
            return r0
        Ld3:
            r11 = move-exception
            goto Ld7
        Ld5:
            r11 = move-exception
            r1 = r0
        Ld7:
            if (r1 == 0) goto Ldc
            r1.close()
        Ldc:
            goto Lde
        Ldd:
            throw r11
        Lde:
            goto Ldd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.FileUtil.m26619a(java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.tencent.smtt.utils.FileUtil$b):boolean");
    }

    /* renamed from: a */
    private static boolean m26618a(String str, final String str2, String str3, String str4, String str5) throws Exception {
        return m26619a(str, str3, str4, str5, new AbstractC13262b() { // from class: com.tencent.smtt.utils.FileUtil.1
            @Override // com.tencent.smtt.utils.FileUtil.AbstractC13262b
            /* renamed from: a */
            public boolean mo26601a(InputStream inputStream, ZipEntry zipEntry, String str6) throws Exception {
                try {
                    return FileUtil.m26610b(inputStream, zipEntry, str2, str6);
                } catch (Exception e) {
                    throw new Exception("copyFileIfChanged Exception", e);
                }
            }
        });
    }

    /* renamed from: b */
    public static FileOutputStream m26614b(Context context, boolean z, String str) {
        File a = m26630a(context, z, str);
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
    private static String m26615b(Context context, String str) {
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
            TbsLog.m26593i(th);
            try {
                return Environment.getExternalStorageDirectory() + File.separator + "Android" + File.separator + "data" + File.separator + context.getApplicationInfo().packageName + File.separator + "files" + File.separator + str;
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    /* renamed from: b */
    public static void m26613b(File file) {
        m26625a(file, false);
    }

    /* renamed from: b */
    public static boolean m26616b(Context context) {
        long a = C13301p.m26452a();
        boolean z = a >= TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
        if (!z) {
            TbsLog.m26597e(TbsDownloader.LOGTAG, "[TbsApkDwonloader.hasEnoughFreeSpace] freeSpace too small,  freeSpace = " + a);
        }
        return z;
    }

    /* renamed from: b */
    public static boolean m26612b(File file, File file2) throws Exception {
        return m26627a(file, file2, (FileFilter) null);
    }

    /* renamed from: b */
    private static boolean m26611b(File file, File file2, FileFilter fileFilter, AbstractC13261a aVar) throws Exception {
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
            if (file.exists() && file.isFile()) {
                if (file2.exists()) {
                    if (aVar != null && aVar.mo26602a(file, file2)) {
                        return true;
                    }
                    m26613b(file2);
                }
                File parentFile = file2.getParentFile();
                if (parentFile.isFile()) {
                    m26613b(parentFile);
                }
                if (!parentFile.exists() && !parentFile.mkdirs()) {
                    return false;
                }
                FileChannel channel = new FileInputStream(file).getChannel();
                try {
                    fileChannel2 = new FileOutputStream(file2).getChannel();
                    long size = channel.size();
                    if (fileChannel2.transferFrom(channel, 0L, size) != size) {
                        m26613b(file2);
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
                    th = th2;
                    fileChannel = fileChannel2;
                    fileChannel2 = channel;
                    if (fileChannel2 != null) {
                        fileChannel2.close();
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
    public static boolean m26610b(InputStream inputStream, ZipEntry zipEntry, String str, String str2) throws Exception {
        Throwable th;
        IOException e;
        FileOutputStream fileOutputStream;
        m26629a(new File(str));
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
            if (m26621a(str3, zipEntry.getSize(), zipEntry.getTime(), zipEntry.getCrc())) {
                TbsLog.m26597e("FileHelper", "file is different: " + str3);
                return false;
            } else if (file.setLastModified(zipEntry.getTime())) {
                return true;
            } else {
                TbsLog.m26597e("FileHelper", "Couldn't set time for dst file " + file);
                return true;
            }
        } catch (IOException e3) {
            e = e3;
            m26613b(file);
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
    public static String m26609c(Context context) {
        return Environment.getExternalStorageDirectory() + File.separator + "tbs" + File.separator + "file_locks";
    }

    /* renamed from: c */
    public static boolean m26608c(File file) {
        return file != null && file.exists() && file.isFile() && file.length() > 0;
    }

    public static int copy(InputStream inputStream, OutputStream outputStream) throws IOException, OutOfMemoryError {
        long a = m26623a(inputStream, outputStream);
        if (a > 2147483647L) {
            return -1;
        }
        return (int) a;
    }

    /* renamed from: d */
    public static FileOutputStream m26606d(File file) throws IOException {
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
    static String m26607d(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_private");
        if (file.isDirectory() || file.mkdir()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    /* renamed from: e */
    public static FileLock m26605e(Context context) {
        boolean z;
        StringBuilder sb;
        String str;
        String str2;
        TbsLog.m26595i("FileHelper", "getTbsCoreLoadFileLock #1");
        try {
            z = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            z = true;
        }
        FileLock fileLock = null;
        if (!z) {
            FileOutputStream b = m26614b(context, true, "tbs_rename_lock");
            if (b == null) {
                str2 = "init -- failed to get rename fileLock#1!";
            } else {
                fileLock = m26634a(context, b);
                str2 = fileLock == null ? "init -- failed to get rename fileLock#2!" : "init -- get rename fileLock success!";
            }
            TbsLog.m26595i("FileHelper", str2);
            TbsLog.m26595i("FileHelper", "getTbsCoreLoadFileLock #2 renameFileLock is " + fileLock);
            return fileLock;
        }
        TbsLog.m26595i("FileHelper", "getTbsCoreLoadFileLock #3");
        File a = m26633a(context, "tbs_rename_lock");
        TbsLog.m26595i("FileHelper", "getTbsCoreLoadFileLock #4 " + a);
        try {
            f46430d = new RandomAccessFile(a.getAbsolutePath(), "r");
            fileLock = f46430d.getChannel().tryLock(0L, Long.MAX_VALUE, true);
        } catch (Throwable th) {
            TbsLog.m26597e("FileHelper", "getTbsCoreLoadFileLock -- exception: " + th);
        }
        if (fileLock == null) {
            fileLock = m26603g(context);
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
        TbsLog.m26595i("FileHelper", sb.toString());
        return fileLock;
    }

    /* renamed from: f */
    public static FileLock m26604f(Context context) {
        FileLock fileLock;
        String str;
        StringBuilder sb;
        File a = m26633a(context, "tbs_rename_lock");
        TbsLog.m26595i("FileHelper", "getTbsCoreRenameFileLock #1 " + a);
        try {
            f46430d = new RandomAccessFile(a.getAbsolutePath(), "rw");
            fileLock = f46430d.getChannel().tryLock(0L, Long.MAX_VALUE, false);
        } catch (Throwable unused) {
            TbsLog.m26597e("FileHelper", "getTbsCoreRenameFileLock -- excpetion: tbs_rename_lock");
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
        TbsLog.m26595i("FileHelper", sb.toString());
        return fileLock;
    }

    /* renamed from: g */
    private static FileLock m26603g(Context context) {
        try {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
            tbsLogInfo.setErrorCode(803);
            File a = m26633a(context, "tbs_rename_lock");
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
                    f46430d = new RandomAccessFile(a.getAbsolutePath(), "r");
                    fileLock = f46430d.getChannel().tryLock(0L, Long.MAX_VALUE, true);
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
            TbsLog.m26595i("FileHelper", sb.toString());
            return fileLock;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
