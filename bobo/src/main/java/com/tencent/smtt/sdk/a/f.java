package com.tencent.smtt.sdk.a;

import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

public class f {
    private static String a = "EmergencyManager";
    private final File b;
    private final FileOutputStream c;
    private final FileLock d;

    private f(File file, FileOutputStream fileOutputStream, FileLock fileLock) {
        this.b = file;
        this.c = fileOutputStream;
        this.d = fileLock;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x009c A[SYNTHETIC, Splitter:B:25:0x009c] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ad A[SYNTHETIC, Splitter:B:32:0x00ad] */
    public static f a(File file) {
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        String str;
        StringBuilder sb;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                FileLock tryLock = fileOutputStream.getChannel().tryLock();
                if (tryLock != null) {
                    TbsLog.i(a, "Created lock file: " + file.getAbsolutePath());
                    f fVar = new f(file, fileOutputStream, tryLock);
                    try {
                        fileOutputStream.close();
                    } catch (IOException e) {
                        TbsLog.e(a, "Failed to close: " + e.getMessage());
                    }
                    return fVar;
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    e = e2;
                    str = a;
                    sb = new StringBuilder();
                }
                return null;
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    TbsLog.e(a, "Failed to try to acquire lock: " + file.getAbsolutePath() + " error: " + th2.getMessage());
                    if (fileOutputStream != null) {
                    }
                    return null;
                } catch (Throwable th4) {
                    th = th4;
                    if (fileOutputStream != null) {
                    }
                    throw th;
                }
            }
            sb.append("Failed to close: ");
            sb.append(e.getMessage());
            TbsLog.e(str, sb.toString());
            return null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e3) {
                    TbsLog.e(a, "Failed to close: " + e3.getMessage());
                }
            }
            throw th;
        }
    }

    public void a() throws IOException {
        String str = a;
        TbsLog.i(str, "Deleting lock file: " + this.b.getAbsolutePath());
        this.d.release();
        this.c.close();
        if (!this.b.delete()) {
            throw new IOException("Failed to delete lock file: " + this.b.getAbsolutePath());
        }
    }

    public void b() {
        try {
            a();
        } catch (IOException e) {
            String str = a;
            TbsLog.e(str, "Failed to release process lock file: " + this.b.getAbsolutePath() + " error: " + e);
        }
    }
}
