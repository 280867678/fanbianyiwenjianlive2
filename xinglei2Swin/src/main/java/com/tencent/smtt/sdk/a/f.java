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

    public static f a(File file) {
        FileOutputStream fileOutputStream;
        String str;
        StringBuilder stringBuilder;
        IOException e;
        String str2;
        StringBuilder stringBuilder2;
        Throwable th;
        String str3 = "Failed to close: ";
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                FileLock tryLock = fileOutputStream.getChannel().tryLock();
                if (tryLock != null) {
                    str = a;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Created lock file: ");
                    stringBuilder.append(file.getAbsolutePath());
                    TbsLog.i(str, stringBuilder.toString());
                    f fVar = new f(file, fileOutputStream, tryLock);
                    try {
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        String str4 = a;
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(str3);
                        stringBuilder3.append(e2.getMessage());
                        TbsLog.e(str4, stringBuilder3.toString());
                    }
                    return fVar;
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e3) {
                    e2 = e3;
                    str2 = a;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str3);
                    stringBuilder2.append(e2.getMessage());
                    TbsLog.e(str2, stringBuilder2.toString());
                    return null;
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                try {
                    str = a;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to try to acquire lock: ");
                    stringBuilder.append(file.getAbsolutePath());
                    stringBuilder.append(" error: ");
                    stringBuilder.append(th.getMessage());
                    TbsLog.e(str, stringBuilder.toString());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e2 = e4;
                            str2 = a;
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str3);
                            stringBuilder2.append(e2.getMessage());
                            TbsLog.e(str2, stringBuilder2.toString());
                            return null;
                        }
                    }
                    return null;
                } catch (Throwable th3) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e5) {
                            str2 = a;
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str3);
                            stringBuilder2.append(e5.getMessage());
                            TbsLog.e(str2, stringBuilder2.toString());
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            str = a;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to try to acquire lock: ");
            stringBuilder.append(file.getAbsolutePath());
            stringBuilder.append(" error: ");
            stringBuilder.append(th.getMessage());
            TbsLog.e(str, stringBuilder.toString());
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            return null;
        }
    }

    public void a() throws IOException {
        String str = a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Deleting lock file: ");
        stringBuilder.append(this.b.getAbsolutePath());
        TbsLog.i(str, stringBuilder.toString());
        this.d.release();
        this.c.close();
        if (!this.b.delete()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to delete lock file: ");
            stringBuilder.append(this.b.getAbsolutePath());
            throw new IOException(stringBuilder.toString());
        }
    }

    public void b() {
        try {
            a();
        } catch (IOException e) {
            String str = a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to release process lock file: ");
            stringBuilder.append(this.b.getAbsolutePath());
            stringBuilder.append(" error: ");
            stringBuilder.append(e);
            TbsLog.e(str, stringBuilder.toString());
        }
    }
}
