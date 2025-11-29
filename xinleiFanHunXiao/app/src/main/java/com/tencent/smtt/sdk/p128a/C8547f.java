package com.tencent.smtt.sdk.p128a;

import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* renamed from: com.tencent.smtt.sdk.a.f */
/* loaded from: classes12.dex */
public class C8547f {

    /* renamed from: a */
    private static String f3694a = "EmergencyManager";

    /* renamed from: b */
    private final File f3695b;

    /* renamed from: c */
    private final FileOutputStream f3696c;

    /* renamed from: d */
    private final FileLock f3697d;

    private C8547f(File file, FileOutputStream fileOutputStream, FileLock fileLock) {
        this.f3695b = file;
        this.f3696c = fileOutputStream;
        this.f3697d = fileLock;
    }

    /* renamed from: a */
    public static C8547f m985a(File file) {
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
                    TbsLog.m523e(f3694a, "Failed to try to acquire lock: " + file.getAbsolutePath() + " error: " + th.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e) {
                            e = e;
                            str = f3694a;
                            sb = new StringBuilder();
                            sb.append("Failed to close: ");
                            sb.append(e.getMessage());
                            TbsLog.m523e(str, sb.toString());
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            TbsLog.m523e(f3694a, "Failed to close: " + e2.getMessage());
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
            TbsLog.m521i(f3694a, "Created lock file: " + file.getAbsolutePath());
            C8547f fVar = new C8547f(file, fileOutputStream, tryLock);
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                TbsLog.m523e(f3694a, "Failed to close: " + e3.getMessage());
            }
            return fVar;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e4) {
            e = e4;
            str = f3694a;
            sb = new StringBuilder();
            sb.append("Failed to close: ");
            sb.append(e.getMessage());
            TbsLog.m523e(str, sb.toString());
            return null;
        }
        return null;
    }

    /* renamed from: a */
    public void m986a() throws IOException {
        String str = f3694a;
        TbsLog.m521i(str, "Deleting lock file: " + this.f3695b.getAbsolutePath());
        this.f3697d.release();
        this.f3696c.close();
        if (!this.f3695b.delete()) {
            throw new IOException("Failed to delete lock file: " + this.f3695b.getAbsolutePath());
        }
    }

    /* renamed from: b */
    public void m984b() {
        try {
            m986a();
        } catch (IOException e) {
            String str = f3694a;
            TbsLog.m523e(str, "Failed to release process lock file: " + this.f3695b.getAbsolutePath() + " error: " + e);
        }
    }
}
