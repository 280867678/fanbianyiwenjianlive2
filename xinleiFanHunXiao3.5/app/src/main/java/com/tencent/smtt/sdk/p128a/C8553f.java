package com.tencent.smtt.sdk.p128a;

import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* renamed from: com.tencent.smtt.sdk.a.f */
/* loaded from: classes9.dex */
public class C8553f {

    /* renamed from: a */
    private static String f3692a = "EmergencyManager";

    /* renamed from: b */
    private final File f3693b;

    /* renamed from: c */
    private final FileOutputStream f3694c;

    /* renamed from: d */
    private final FileLock f3695d;

    private C8553f(File file, FileOutputStream fileOutputStream, FileLock fileLock) {
        this.f3693b = file;
        this.f3694c = fileOutputStream;
        this.f3695d = fileLock;
    }

    /* renamed from: a */
    public static C8553f m858a(File file) {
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
                    TbsLog.m396e(f3692a, "Failed to try to acquire lock: " + file.getAbsolutePath() + " error: " + th.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e) {
                            e = e;
                            str = f3692a;
                            sb = new StringBuilder();
                            sb.append("Failed to close: ");
                            sb.append(e.getMessage());
                            TbsLog.m396e(str, sb.toString());
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            TbsLog.m396e(f3692a, "Failed to close: " + e2.getMessage());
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
            TbsLog.m394i(f3692a, "Created lock file: " + file.getAbsolutePath());
            C8553f fVar = new C8553f(file, fileOutputStream, tryLock);
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                TbsLog.m396e(f3692a, "Failed to close: " + e3.getMessage());
            }
            return fVar;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e4) {
            e = e4;
            str = f3692a;
            sb = new StringBuilder();
            sb.append("Failed to close: ");
            sb.append(e.getMessage());
            TbsLog.m396e(str, sb.toString());
            return null;
        }
        return null;
    }

    /* renamed from: a */
    public void m859a() throws IOException {
        String str = f3692a;
        TbsLog.m394i(str, "Deleting lock file: " + this.f3693b.getAbsolutePath());
        this.f3695d.release();
        this.f3694c.close();
        if (!this.f3693b.delete()) {
            throw new IOException("Failed to delete lock file: " + this.f3693b.getAbsolutePath());
        }
    }

    /* renamed from: b */
    public void m857b() {
        try {
            m859a();
        } catch (IOException e) {
            String str = f3692a;
            TbsLog.m396e(str, "Failed to release process lock file: " + this.f3693b.getAbsolutePath() + " error: " + e);
        }
    }
}
