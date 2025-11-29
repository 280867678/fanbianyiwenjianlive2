package com.tencent.smtt.sdk.a;

import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* loaded from: classes12.dex */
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

    public static f a(File file) {
        Throwable th;
        FileOutputStream fileOutputStream;
        String str;
        StringBuilder sb;
        FileLock tryLock;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                tryLock = fileOutputStream.getChannel().tryLock();
            } catch (Throwable th2) {
                th = th2;
                try {
                    TbsLog.e(a, "Failed to try to acquire lock: " + file.getAbsolutePath() + " error: " + th.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e) {
                            e = e;
                            str = a;
                            sb = new StringBuilder();
                            sb.append("Failed to close: ");
                            sb.append(e.getMessage());
                            TbsLog.e(str, sb.toString());
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            TbsLog.e(a, "Failed to close: " + e2.getMessage());
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
        if (tryLock != null) {
            TbsLog.i(a, "Created lock file: " + file.getAbsolutePath());
            f fVar = new f(file, fileOutputStream, tryLock);
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                TbsLog.e(a, "Failed to close: " + e3.getMessage());
            }
            return fVar;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e4) {
            e = e4;
            str = a;
            sb = new StringBuilder();
            sb.append("Failed to close: ");
            sb.append(e.getMessage());
            TbsLog.e(str, sb.toString());
            return null;
        }
        return null;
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
