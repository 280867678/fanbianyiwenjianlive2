package defpackage;

import android.os.Environment;
import android.os.StrictMode;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: l6  reason: default package */
/* loaded from: classes.dex */
public class l6 {
    private static String a;

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        if (r2 == null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(File file) {
        RandomAccessFile randomAccessFile;
        Throwable th;
        byte[] bArr = new byte[0];
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                bArr = new byte[(int) randomAccessFile.length()];
                randomAccessFile.readFully(bArr);
                randomAccessFile.close();
            } catch (IOException unused) {
            } catch (Throwable th2) {
                th = th2;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (IOException unused3) {
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
        try {
            randomAccessFile.close();
        } catch (IOException unused4) {
        }
        if (bArr.length == 0) {
            return null;
        }
        return new String(bArr);
    }

    public static synchronized String a(String str) {
        String str2;
        synchronized (l6.class) {
            if (a == null) {
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().permitDiskReads().build());
                if (Environment.getExternalStorageState().equals("mounted")) {
                    File externalStorageDirectory = Environment.getExternalStorageDirectory();
                    try {
                        a = a(new File(externalStorageDirectory.getAbsolutePath() + "/Installation", str));
                    } catch (Exception unused) {
                        return null;
                    }
                }
                StrictMode.setThreadPolicy(threadPolicy);
            }
            str2 = a;
        }
        return str2;
    }

    private static void a(File file, String str) {
        Throwable th;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(str.getBytes());
                    fileOutputStream2.close();
                } catch (IOException unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
            }
        } catch (IOException unused4) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static synchronized void a(String str, String str2) {
        synchronized (l6.class) {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().permitDiskReads().build());
            if (Environment.getExternalStorageState().equals("mounted")) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                File file = new File(externalStorageDirectory.getAbsolutePath() + "/Installation", str);
                if (a(file) == null) {
                    File parentFile = file.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    a(file, str2);
                }
            }
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static synchronized void b(String str, String str2) {
        synchronized (l6.class) {
            a = str2;
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().permitDiskReads().build());
            if (Environment.getExternalStorageState().equals("mounted")) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                try {
                    File file = new File(externalStorageDirectory.getAbsolutePath() + "/Installation", str);
                    File parentFile = file.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    a(file, str2);
                } catch (Exception unused) {
                }
            }
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }
}
