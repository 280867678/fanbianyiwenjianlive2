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
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;

@SuppressLint({"NewApi"})
/* loaded from: classes2.dex */
public class FileUtil {

    /* renamed from: a */
    public static String f33737a = null;

    /* renamed from: b */
    public static final AbstractC4872a f33738b = new AbstractC4872a() { // from class: com.tencent.smtt.utils.FileUtil.2
        @Override // com.tencent.smtt.utils.FileUtil.AbstractC4872a
        /* renamed from: a */
        public boolean mo7619a(File file, File file2) {
            return file.length() == file2.length() && file.lastModified() == file2.lastModified();
        }
    };

    /* renamed from: c */
    public static final int f33739c = 4;

    /* renamed from: d */
    public static RandomAccessFile f33740d;

    /* renamed from: com.tencent.smtt.utils.FileUtil$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4872a {
        /* renamed from: a */
        boolean mo7619a(File file, File file2);
    }

    /* renamed from: com.tencent.smtt.utils.FileUtil$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4873b {
        /* renamed from: a */
        boolean mo7618a(InputStream inputStream, ZipEntry zipEntry, String str) throws Exception;
    }

    /* renamed from: a */
    public static long m7640a(InputStream inputStream, OutputStream outputStream) throws IOException, OutOfMemoryError {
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
    public static File m7650a(Context context, String str) {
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
        TbsLog.m7614e("FileHelper", str2);
        return null;
    }

    /* renamed from: a */
    public static File m7647a(Context context, boolean z, String str) {
        String d = z ? m7624d(context) : m7626c(context);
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
    public static String m7652a(Context context, int i) {
        return m7649a(context, context.getApplicationInfo().packageName, i, true);
    }

    /* renamed from: a */
    public static String m7649a(Context context, String str, int i, boolean z) {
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
                    return m7632b(context, "backup");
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
                    return m7632b(context, "backup");
                }
                file.mkdirs();
                return !file.canWrite() ? m7632b(context, "backup") : str3;
            case 5:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + "tencent" + File.separator + "tbs" + File.separator + str;
            case 6:
                String str4 = f33737a;
                if (str4 != null) {
                    return str4;
                }
                f33737a = m7632b(context, "tbslog");
                return f33737a;
            case 7:
                if (str2.equals("")) {
                    return str2;
                }
                return str2 + "tencent" + File.separator + "tbs" + File.separator + "backup" + File.separator + "core";
            case 8:
                return m7632b(context, "env");
            default:
                return "";
        }
    }

    /* renamed from: a */
    public static FileLock m7651a(Context context, FileOutputStream fileOutputStream) {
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
    public static synchronized void m7648a(Context context, FileLock fileLock) {
        synchronized (FileUtil.class) {
            TbsLog.m7612i("FileHelper", "releaseTbsCoreRenameFileLock -- lock: " + fileLock);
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
    public static void m7642a(File file, boolean z) {
        TbsLog.m7612i("FileUtils", "delete file,ignore=" + z + file + Log.getStackTraceString(new Throwable()));
        if (file != null && file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    m7642a(file2, z);
                }
                if (!z) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m7641a(File file, boolean z, String str) {
        TbsLog.m7612i("FileUtils", "delete file,ignore=" + z + "except" + str + file + Log.getStackTraceString(new Throwable()));
        if (file != null && file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (!file2.getName().equals(str)) {
                        m7642a(file2, z);
                    }
                }
                if (!z) {
                    file.delete();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m7634a(FileLock fileLock, FileOutputStream fileOutputStream) {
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
    public static boolean m7653a(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        return context != null && context.getApplicationContext().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /* renamed from: a */
    public static boolean m7646a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        m7630b(file);
        return file.mkdirs();
    }

    /* renamed from: a */
    public static boolean m7645a(File file, File file2) throws Exception {
        return m7637a(file.getPath(), file2.getPath());
    }

    /* renamed from: a */
    public static boolean m7644a(File file, File file2, FileFilter fileFilter) throws Exception {
        return m7643a(file, file2, fileFilter, f33738b);
    }

    /* renamed from: a */
    public static boolean m7643a(File file, File file2, FileFilter fileFilter, AbstractC4872a aVar) throws Exception {
        if (file == null || file2 == null || !file.exists()) {
            return false;
        }
        if (file.isFile()) {
            return m7628b(file, file2, fileFilter, aVar);
        }
        File[] listFiles = file.listFiles(fileFilter);
        if (listFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file3 : listFiles) {
            if (!m7644a(file3, new File(file2, file3.getName()), fileFilter)) {
                z = false;
            }
        }
        return z;
    }

    /* renamed from: a */
    public static boolean m7638a(String str, long j, long j2, long j3) throws Exception {
        Throwable th;
        File file = new File(str);
        if (file.length() != j) {
            TbsLog.m7614e("FileHelper", "file size doesn't match: " + file.length() + " vs " + j);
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
                TbsLog.m7612i("FileHelper", "" + file.getName() + ": crc = " + value + ", zipCrc = " + j3);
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
    public static boolean m7637a(String str, String str2) throws Exception {
        return m7635a(str, str2, Build.CPU_ABI, Build.VERSION.SDK_INT >= 8 ? Build.CPU_ABI2 : null, PropertyUtils.getQuickly("ro.product.cpu.upgradeabi", "armeabi"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
        if (r6.regionMatches(com.tencent.smtt.utils.FileUtil.f33739c, r14, 0, r14.length()) == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a2, code lost:
        if (r6.charAt(com.tencent.smtt.utils.FileUtil.f33739c + r14.length()) != '/') goto L93;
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
    public static boolean m7636a(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, com.tencent.smtt.utils.FileUtil.AbstractC4873b r15) throws java.lang.Exception {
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
            int r9 = com.tencent.smtt.utils.FileUtil.f33739c     // Catch: java.lang.Throwable -> Ld3
            int r10 = r12.length()     // Catch: java.lang.Throwable -> Ld3
            boolean r9 = r6.regionMatches(r9, r12, r2, r10)     // Catch: java.lang.Throwable -> Ld3
            if (r9 == 0) goto L68
            int r9 = com.tencent.smtt.utils.FileUtil.f33739c     // Catch: java.lang.Throwable -> Ld3
            int r10 = r12.length()     // Catch: java.lang.Throwable -> Ld3
            int r9 = r9 + r10
            char r9 = r6.charAt(r9)     // Catch: java.lang.Throwable -> Ld3
            if (r9 != r7) goto L68
            r3 = 1
            goto Laa
        L68:
            if (r13 == 0) goto L89
            int r9 = com.tencent.smtt.utils.FileUtil.f33739c     // Catch: java.lang.Throwable -> Ld3
            int r10 = r13.length()     // Catch: java.lang.Throwable -> Ld3
            boolean r9 = r6.regionMatches(r9, r13, r2, r10)     // Catch: java.lang.Throwable -> Ld3
            if (r9 == 0) goto L89
            int r9 = com.tencent.smtt.utils.FileUtil.f33739c     // Catch: java.lang.Throwable -> Ld3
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
            int r9 = com.tencent.smtt.utils.FileUtil.f33739c     // Catch: java.lang.Throwable -> Ld3
            int r10 = r14.length()     // Catch: java.lang.Throwable -> Ld3
            boolean r9 = r6.regionMatches(r9, r14, r2, r10)     // Catch: java.lang.Throwable -> Ld3
            if (r9 == 0) goto Le
            int r9 = com.tencent.smtt.utils.FileUtil.f33739c     // Catch: java.lang.Throwable -> Ld3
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
            boolean r5 = r15.mo7618a(r6, r5, r7)     // Catch: java.lang.Throwable -> Lc8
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
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.FileUtil.m7636a(java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.tencent.smtt.utils.FileUtil$b):boolean");
    }

    /* renamed from: a */
    public static boolean m7635a(String str, final String str2, String str3, String str4, String str5) throws Exception {
        return m7636a(str, str3, str4, str5, new AbstractC4873b() { // from class: com.tencent.smtt.utils.FileUtil.1
            @Override // com.tencent.smtt.utils.FileUtil.AbstractC4873b
            /* renamed from: a */
            public boolean mo7618a(InputStream inputStream, ZipEntry zipEntry, String str6) throws Exception {
                try {
                    return FileUtil.m7627b(inputStream, zipEntry, str2, str6);
                } catch (Exception e) {
                    throw new Exception("copyFileIfChanged Exception", e);
                }
            }
        });
    }

    /* renamed from: b */
    public static FileOutputStream m7631b(Context context, boolean z, String str) {
        File a = m7647a(context, z, str);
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
    public static String m7632b(Context context, String str) {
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
            th.printStackTrace();
            try {
                return Environment.getExternalStorageDirectory() + File.separator + "Android" + File.separator + "data" + File.separator + context.getApplicationInfo().packageName + File.separator + "files" + File.separator + str;
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    /* renamed from: b */
    public static void m7630b(File file) {
        m7642a(file, false);
    }

    /* renamed from: b */
    public static boolean m7633b(Context context) {
        long a = C4912p.m7473a();
        boolean z = a >= TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
        if (!z) {
            TbsLog.m7614e(TbsDownloader.LOGTAG, "[TbsApkDwonloader.hasEnoughFreeSpace] freeSpace too small,  freeSpace = " + a);
        }
        return z;
    }

    /* renamed from: b */
    public static boolean m7629b(File file, File file2) throws Exception {
        return m7644a(file, file2, (FileFilter) null);
    }

    /* renamed from: b */
    public static boolean m7628b(File file, File file2, FileFilter fileFilter, AbstractC4872a aVar) throws Exception {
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
                    if (aVar != null && aVar.mo7619a(file, file2)) {
                        return true;
                    }
                    m7630b(file2);
                }
                File parentFile = file2.getParentFile();
                if (parentFile.isFile()) {
                    m7630b(parentFile);
                }
                if (!parentFile.exists() && !parentFile.mkdirs()) {
                    return false;
                }
                FileChannel channel = new FileInputStream(file).getChannel();
                try {
                    fileChannel2 = new FileOutputStream(file2).getChannel();
                    long size = channel.size();
                    if (fileChannel2.transferFrom(channel, 0L, size) != size) {
                        m7630b(file2);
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

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static boolean m7627b(InputStream inputStream, ZipEntry zipEntry, String str, String str2) throws Exception {
        Throwable th;
        IOException e;
        FileOutputStream fileOutputStream;
        m7646a(new File(str));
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
            if (m7638a(str3, zipEntry.getSize(), zipEntry.getTime(), zipEntry.getCrc())) {
                TbsLog.m7614e("FileHelper", "file is different: " + str3);
                return false;
            } else if (file.setLastModified(zipEntry.getTime())) {
                return true;
            } else {
                TbsLog.m7614e("FileHelper", "Couldn't set time for dst file " + file);
                return true;
            }
        } catch (IOException e3) {
            e = e3;
            m7630b(file);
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
    public static String m7626c(Context context) {
        return Environment.getExternalStorageDirectory() + File.separator + "tbs" + File.separator + "file_locks";
    }

    /* renamed from: c */
    public static boolean m7625c(File file) {
        return file != null && file.exists() && file.isFile() && file.length() > 0;
    }

    public static int copy(InputStream inputStream, OutputStream outputStream) throws IOException, OutOfMemoryError {
        long a = m7640a(inputStream, outputStream);
        if (a > 2147483647L) {
            return -1;
        }
        return (int) a;
    }

    /* renamed from: d */
    public static FileOutputStream m7623d(File file) throws IOException {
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
    public static String m7624d(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_private");
        if (file.isDirectory() || file.mkdir()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    /* renamed from: e */
    public static FileLock m7622e(Context context) {
        boolean z;
        StringBuilder sb;
        String str;
        String str2;
        TbsLog.m7612i("FileHelper", "getTbsCoreLoadFileLock #1");
        try {
            z = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            z = true;
        }
        FileLock fileLock = null;
        if (!z) {
            FileOutputStream b = m7631b(context, true, "tbs_rename_lock");
            if (b == null) {
                str2 = "init -- failed to get rename fileLock#1!";
            } else {
                fileLock = m7651a(context, b);
                str2 = fileLock == null ? "init -- failed to get rename fileLock#2!" : "init -- get rename fileLock success!";
            }
            TbsLog.m7612i("FileHelper", str2);
            TbsLog.m7612i("FileHelper", "getTbsCoreLoadFileLock #2 renameFileLock is " + fileLock);
            return fileLock;
        }
        TbsLog.m7612i("FileHelper", "getTbsCoreLoadFileLock #3");
        File a = m7650a(context, "tbs_rename_lock");
        TbsLog.m7612i("FileHelper", "getTbsCoreLoadFileLock #4 " + a);
        try {
            f33740d = new RandomAccessFile(a.getAbsolutePath(), "r");
            fileLock = f33740d.getChannel().tryLock(0L, Long.MAX_VALUE, true);
        } catch (Throwable th) {
            TbsLog.m7614e("FileHelper", "getTbsCoreLoadFileLock -- exception: " + th);
        }
        if (fileLock == null) {
            fileLock = m7620g(context);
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
        TbsLog.m7612i("FileHelper", sb.toString());
        return fileLock;
    }

    /* renamed from: f */
    public static FileLock m7621f(Context context) {
        FileLock fileLock;
        String str;
        StringBuilder sb;
        File a = m7650a(context, "tbs_rename_lock");
        TbsLog.m7612i("FileHelper", "getTbsCoreRenameFileLock #1 " + a);
        try {
            f33740d = new RandomAccessFile(a.getAbsolutePath(), "rw");
            fileLock = f33740d.getChannel().tryLock(0L, Long.MAX_VALUE, false);
        } catch (Throwable unused) {
            TbsLog.m7614e("FileHelper", "getTbsCoreRenameFileLock -- excpetion: tbs_rename_lock");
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
        TbsLog.m7612i("FileHelper", sb.toString());
        return fileLock;
    }

    /* renamed from: g */
    public static FileLock m7620g(Context context) {
        try {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
            tbsLogInfo.setErrorCode(803);
            File a = m7650a(context, "tbs_rename_lock");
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
                    f33740d = new RandomAccessFile(a.getAbsolutePath(), "r");
                    fileLock = f33740d.getChannel().tryLock(0L, Long.MAX_VALUE, true);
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
            TbsLog.m7612i("FileHelper", sb.toString());
            return fileLock;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
