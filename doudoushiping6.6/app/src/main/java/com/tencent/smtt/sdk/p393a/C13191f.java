package com.tencent.smtt.sdk.p393a;

import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* renamed from: com.tencent.smtt.sdk.a.f */
/* loaded from: classes3.dex */
public class C13191f {

    /* renamed from: a */
    private static String f46149a = "EmergencyManager";

    /* renamed from: b */
    private final File f46150b;

    /* renamed from: c */
    private final FileOutputStream f46151c;

    /* renamed from: d */
    private final FileLock f46152d;

    private C13191f(File file, FileOutputStream fileOutputStream, FileLock fileLock) {
        this.f46150b = file;
        this.f46151c = fileOutputStream;
        this.f46152d = fileLock;
    }

    /* renamed from: a */
    public static C13191f m27059a(File file) {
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
                    TbsLog.m26597e(f46149a, "Failed to try to acquire lock: " + file.getAbsolutePath() + " error: " + th.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e) {
                            e = e;
                            str = f46149a;
                            sb = new StringBuilder();
                            sb.append("Failed to close: ");
                            sb.append(e.getMessage());
                            TbsLog.m26597e(str, sb.toString());
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            TbsLog.m26597e(f46149a, "Failed to close: " + e2.getMessage());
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
            TbsLog.m26595i(f46149a, "Created lock file: " + file.getAbsolutePath());
            C13191f fVar = new C13191f(file, fileOutputStream, tryLock);
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                TbsLog.m26597e(f46149a, "Failed to close: " + e3.getMessage());
            }
            return fVar;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e4) {
            e = e4;
            str = f46149a;
            sb = new StringBuilder();
            sb.append("Failed to close: ");
            sb.append(e.getMessage());
            TbsLog.m26597e(str, sb.toString());
            return null;
        }
        return null;
    }

    /* renamed from: a */
    public void m27060a() throws IOException {
        String str = f46149a;
        TbsLog.m26595i(str, "Deleting lock file: " + this.f46150b.getAbsolutePath());
        this.f46152d.release();
        this.f46151c.close();
        if (!this.f46150b.delete()) {
            throw new IOException("Failed to delete lock file: " + this.f46150b.getAbsolutePath());
        }
    }

    /* renamed from: b */
    public void m27058b() {
        try {
            m27060a();
        } catch (IOException e) {
            String str = f46149a;
            TbsLog.m26597e(str, "Failed to release process lock file: " + this.f46150b.getAbsolutePath() + " error: " + e);
        }
    }
}
