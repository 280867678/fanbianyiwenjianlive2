package com.tencent.smtt.sdk.p058a;

import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* renamed from: com.tencent.smtt.sdk.a.f */
/* loaded from: classes2.dex */
public class C3715f {

    /* renamed from: a */
    public static String f11097a = "EmergencyManager";

    /* renamed from: b */
    public final File f11098b;

    /* renamed from: c */
    public final FileOutputStream f11099c;

    /* renamed from: d */
    public final FileLock f11100d;

    public C3715f(File file, FileOutputStream fileOutputStream, FileLock fileLock) {
        this.f11098b = file;
        this.f11099c = fileOutputStream;
        this.f11100d = fileLock;
    }

    /* renamed from: a */
    public static C3715f m11798a(File file) {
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
                    TbsLog.m11336e(f11097a, "Failed to try to acquire lock: " + file.getAbsolutePath() + " error: " + th.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e) {
                            e = e;
                            str = f11097a;
                            sb = new StringBuilder();
                            sb.append("Failed to close: ");
                            sb.append(e.getMessage());
                            TbsLog.m11336e(str, sb.toString());
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            TbsLog.m11336e(f11097a, "Failed to close: " + e2.getMessage());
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
            TbsLog.m11334i(f11097a, "Created lock file: " + file.getAbsolutePath());
            C3715f fVar = new C3715f(file, fileOutputStream, tryLock);
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                TbsLog.m11336e(f11097a, "Failed to close: " + e3.getMessage());
            }
            return fVar;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e4) {
            e = e4;
            str = f11097a;
            sb = new StringBuilder();
            sb.append("Failed to close: ");
            sb.append(e.getMessage());
            TbsLog.m11336e(str, sb.toString());
            return null;
        }
        return null;
    }

    /* renamed from: a */
    public void m11799a() throws IOException {
        String str = f11097a;
        TbsLog.m11334i(str, "Deleting lock file: " + this.f11098b.getAbsolutePath());
        this.f11100d.release();
        this.f11099c.close();
        if (!this.f11098b.delete()) {
            throw new IOException("Failed to delete lock file: " + this.f11098b.getAbsolutePath());
        }
    }

    /* renamed from: b */
    public void m11797b() {
        try {
            m11799a();
        } catch (IOException e) {
            String str = f11097a;
            TbsLog.m11336e(str, "Failed to release process lock file: " + this.f11098b.getAbsolutePath() + " error: " + e);
        }
    }
}
