package com.tencent.smtt.sdk.a;

import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static String f7020a = "EmergencyManager";

    /* renamed from: b  reason: collision with root package name */
    public final File f7021b;

    /* renamed from: c  reason: collision with root package name */
    public final FileOutputStream f7022c;

    /* renamed from: d  reason: collision with root package name */
    public final FileLock f7023d;

    public f(File file, FileOutputStream fileOutputStream, FileLock fileLock) {
        this.f7021b = file;
        this.f7022c = fileOutputStream;
        this.f7023d = fileLock;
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
                    TbsLog.e(f7020a, "Failed to try to acquire lock: " + file.getAbsolutePath() + " error: " + th.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            e = e2;
                            str = f7020a;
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
                        } catch (IOException e3) {
                            TbsLog.e(f7020a, "Failed to close: " + e3.getMessage());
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
            TbsLog.i(f7020a, "Created lock file: " + file.getAbsolutePath());
            f fVar = new f(file, fileOutputStream, tryLock);
            try {
                fileOutputStream.close();
            } catch (IOException e4) {
                TbsLog.e(f7020a, "Failed to close: " + e4.getMessage());
            }
            return fVar;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e5) {
            e = e5;
            str = f7020a;
            sb = new StringBuilder();
            sb.append("Failed to close: ");
            sb.append(e.getMessage());
            TbsLog.e(str, sb.toString());
            return null;
        }
        return null;
    }

    public void a() throws IOException {
        String str = f7020a;
        TbsLog.i(str, "Deleting lock file: " + this.f7021b.getAbsolutePath());
        this.f7023d.release();
        this.f7022c.close();
        if (!this.f7021b.delete()) {
            throw new IOException("Failed to delete lock file: " + this.f7021b.getAbsolutePath());
        }
    }

    public void b() {
        try {
            a();
        } catch (IOException e2) {
            String str = f7020a;
            TbsLog.e(str, "Failed to release process lock file: " + this.f7021b.getAbsolutePath() + " error: " + e2);
        }
    }
}
