package com.tencent.smtt.sdk.a;

import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static String f1798a = "EmergencyManager";

    /* renamed from: b  reason: collision with root package name */
    private final File f1799b;
    private final FileOutputStream c;
    private final FileLock d;

    private f(File file, FileOutputStream fileOutputStream, FileLock fileLock) {
        this.f1799b = file;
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
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            tryLock = fileOutputStream.getChannel().tryLock();
        } catch (Throwable th3) {
            th = th3;
            try {
                TbsLog.e(f1798a, "Failed to try to acquire lock: " + file.getAbsolutePath() + " error: " + th.getMessage());
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e) {
                        e = e;
                        str = f1798a;
                        sb = new StringBuilder();
                        sb.append("Failed to close: ");
                        sb.append(e.getMessage());
                        TbsLog.e(str, sb.toString());
                        return null;
                    }
                }
                return null;
            } catch (Throwable th4) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        TbsLog.e(f1798a, "Failed to close: " + e2.getMessage());
                    }
                }
                throw th4;
            }
        }
        if (tryLock != null) {
            TbsLog.i(f1798a, "Created lock file: " + file.getAbsolutePath());
            f fVar = new f(file, fileOutputStream, tryLock);
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                TbsLog.e(f1798a, "Failed to close: " + e3.getMessage());
            }
            return fVar;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e4) {
            e = e4;
            str = f1798a;
            sb = new StringBuilder();
            sb.append("Failed to close: ");
            sb.append(e.getMessage());
            TbsLog.e(str, sb.toString());
            return null;
        }
        return null;
    }

    public void a() throws IOException {
        String str = f1798a;
        TbsLog.i(str, "Deleting lock file: " + this.f1799b.getAbsolutePath());
        this.d.release();
        this.c.close();
        if (!this.f1799b.delete()) {
            throw new IOException("Failed to delete lock file: " + this.f1799b.getAbsolutePath());
        }
    }

    public void b() {
        try {
            a();
        } catch (IOException e) {
            String str = f1798a;
            TbsLog.e(str, "Failed to release process lock file: " + this.f1799b.getAbsolutePath() + " error: " + e);
        }
    }
}
