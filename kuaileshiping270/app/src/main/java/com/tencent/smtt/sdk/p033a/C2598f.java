package com.tencent.smtt.sdk.p033a;

import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* renamed from: com.tencent.smtt.sdk.a.f */
/* loaded from: classes4.dex */
public class C2598f {

    /* renamed from: a */
    public static String f1662a = "EmergencyManager";

    /* renamed from: b */
    public final File f1663b;

    /* renamed from: c */
    public final FileOutputStream f1664c;

    /* renamed from: d */
    public final FileLock f1665d;

    public C2598f(File file, FileOutputStream fileOutputStream, FileLock fileLock) {
        this.f1663b = file;
        this.f1664c = fileOutputStream;
        this.f1665d = fileLock;
    }

    /* renamed from: a */
    public static C2598f m694a(File file) {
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
                    TbsLog.m218e(f1662a, "Failed to try to acquire lock: " + file.getAbsolutePath() + " error: " + th.getMessage());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e) {
                            e = e;
                            str = f1662a;
                            sb = new StringBuilder();
                            sb.append("Failed to close: ");
                            sb.append(e.getMessage());
                            TbsLog.m218e(str, sb.toString());
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            TbsLog.m218e(f1662a, "Failed to close: " + e2.getMessage());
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
            TbsLog.m215i(f1662a, "Created lock file: " + file.getAbsolutePath());
            C2598f fVar = new C2598f(file, fileOutputStream, tryLock);
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                TbsLog.m218e(f1662a, "Failed to close: " + e3.getMessage());
            }
            return fVar;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e4) {
            e = e4;
            str = f1662a;
            sb = new StringBuilder();
            sb.append("Failed to close: ");
            sb.append(e.getMessage());
            TbsLog.m218e(str, sb.toString());
            return null;
        }
        return null;
    }

    /* renamed from: a */
    public void m695a() throws IOException {
        String str = f1662a;
        TbsLog.m215i(str, "Deleting lock file: " + this.f1663b.getAbsolutePath());
        this.f1665d.release();
        this.f1664c.close();
        if (!this.f1663b.delete()) {
            throw new IOException("Failed to delete lock file: " + this.f1663b.getAbsolutePath());
        }
    }

    /* renamed from: b */
    public void m693b() {
        try {
            m695a();
        } catch (IOException unused) {
        }
    }
}
