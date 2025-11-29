package com.taobao.sophix.p380e;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.zip.ZipFile;

/* renamed from: com.taobao.sophix.e.c */
/* loaded from: classes.dex */
public class C6378c {
    /* renamed from: a */
    public static File m27469a(File file, String str) {
        File file2 = new File(file, str);
        if (!file2.exists() && !file2.mkdirs()) {
            C6380e.m27491d("FileUtils", "ensureDirCreated", "fail to mkdirs", file2.getAbsolutePath());
        }
        return file2;
    }

    /* renamed from: a */
    public static void m27470a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m27471a(File file) {
        m27473a(file, (File[]) null);
    }

    /* renamed from: a */
    public static void m27472a(File file, File file2) {
        FileChannel fileChannel;
        FileChannel fileChannel2 = null;
        try {
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                fileChannel2 = new FileOutputStream(file2).getChannel();
                channel.transferTo(0L, channel.size(), fileChannel2);
                m27470a(channel);
                m27470a(fileChannel2);
            } catch (IOException e) {
                FileChannel fileChannel3 = fileChannel2;
                fileChannel2 = channel;
                e = e;
                fileChannel = fileChannel3;
                try {
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    m27470a(fileChannel2);
                    m27470a(fileChannel);
                    throw th;
                }
            } catch (Throwable th2) {
                FileChannel fileChannel4 = fileChannel2;
                fileChannel2 = channel;
                th = th2;
                fileChannel = fileChannel4;
                m27470a(fileChannel2);
                m27470a(fileChannel);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            fileChannel = null;
        } catch (Throwable th3) {
            th = th3;
            fileChannel = null;
        }
    }

    /* renamed from: a */
    public static void m27473a(File file, File[] fileArr) {
        File[] listFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (listFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : listFiles) {
            if (fileArr == null || !Arrays.asList(fileArr).contains(file2)) {
                if (file2.isDirectory()) {
                    m27473a(file2, fileArr);
                }
                file2.delete();
            }
        }
    }

    /* renamed from: a */
    public static void m27474a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[4092];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m27475a(ZipFile zipFile) {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (IOException unused) {
            }
        }
    }
}
