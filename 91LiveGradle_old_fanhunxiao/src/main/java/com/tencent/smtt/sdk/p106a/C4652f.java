package com.tencent.smtt.sdk.p106a;

import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* renamed from: com.tencent.smtt.sdk.a.f */
public class C4652f {

    /* renamed from: a */
    private static String f2442a = "EmergencyManager";

    /* renamed from: b */
    private final File f2443b;

    /* renamed from: c */
    private final FileOutputStream f2444c;

    /* renamed from: d */
    private final FileLock f2445d;

    private C4652f(File file, FileOutputStream fileOutputStream, FileLock fileLock) {
        this.f2443b = file;
        this.f2444c = fileOutputStream;
        this.f2445d = fileLock;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x009d A[SYNTHETIC, Splitter:B:23:0x009d] */
    /* renamed from: a */
    public static C4652f m2506a(File file) {
        Throwable th;
        FileOutputStream fileOutputStream;
        String str;
        StringBuilder sb;
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                FileLock tryLock = fileOutputStream.getChannel().tryLock();
                if (tryLock != null) {
                    TbsLog.m2975i(f2442a, "Created lock file: " + file.getAbsolutePath());
                    C4652f fVar = new C4652f(file, fileOutputStream, tryLock);
                    try {
                        fileOutputStream.close();
                    } catch (IOException e) {
                        TbsLog.m2973e(f2442a, "Failed to close: " + e.getMessage());
                    }
                    return fVar;
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    e = e2;
                    str = f2442a;
                    sb = new StringBuilder();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                try {
                    TbsLog.m2973e(f2442a, "Failed to try to acquire lock: " + file.getAbsolutePath() + " error: " + th.getMessage());
                    if (fileOutputStream != null) {
                    }
                    return null;
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            TbsLog.m2973e(f2442a, "Failed to close: " + e3.getMessage());
                        }
                    }
                    throw th3;
                }
            }
            sb.append("Failed to close: ");
            sb.append(e.getMessage());
            TbsLog.m2973e(str, sb.toString());
            return null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            TbsLog.m2973e(f2442a, "Failed to try to acquire lock: " + file.getAbsolutePath() + " error: " + th.getMessage());
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e4) {
                    e = e4;
                    str = f2442a;
                    sb = new StringBuilder();
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public void mo52287a() throws IOException {
        String str = f2442a;
        TbsLog.m2975i(str, "Deleting lock file: " + this.f2443b.getAbsolutePath());
        this.f2445d.release();
        this.f2444c.close();
        if (!this.f2443b.delete()) {
            throw new IOException("Failed to delete lock file: " + this.f2443b.getAbsolutePath());
        }
    }

    /* renamed from: b */
    public void mo52288b() {
        try {
            mo52287a();
        } catch (IOException e) {
            String str = f2442a;
            TbsLog.m2973e(str, "Failed to release process lock file: " + this.f2443b.getAbsolutePath() + " error: " + e);
        }
    }
}
