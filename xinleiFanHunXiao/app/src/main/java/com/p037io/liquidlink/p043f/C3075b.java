package com.p037io.liquidlink.p043f;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.io.liquidlink.f.b */
/* loaded from: classes7.dex */
public class C3075b extends AbstractC3074a {
    public C3075b(Context context) {
        super(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        if (r2 == null) goto L15;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m1520a(java.io.File r6) {
        /*
            r5 = this;
            r0 = 0
            byte[] r0 = new byte[r0]
            r1 = 0
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L20 java.io.IOException -> L28
            java.lang.String r3 = "r"
            r2.<init>(r6, r3)     // Catch: java.lang.Throwable -> L20 java.io.IOException -> L28
            long r3 = r2.length()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L29
            int r6 = (int) r3     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L29
            byte[] r0 = new byte[r6]     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L29
            r2.readFully(r0)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L29
            r2.close()     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L29
        L18:
            r2.close()     // Catch: java.io.IOException -> L1c
            goto L2c
        L1c:
            goto L2c
        L1e:
            r6 = move-exception
            goto L22
        L20:
            r6 = move-exception
            r2 = r1
        L22:
            if (r2 == 0) goto L27
            r2.close()     // Catch: java.io.IOException -> L27
        L27:
            throw r6
        L28:
            r2 = r1
        L29:
            if (r2 == 0) goto L2c
            goto L18
        L2c:
            int r6 = r0.length
            if (r6 != 0) goto L30
            goto L35
        L30:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
        L35:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p037io.liquidlink.p043f.C3075b.m1520a(java.io.File):java.lang.String");
    }

    /* renamed from: a */
    private boolean m1519a(File file, String str) {
        Throwable th;
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(str.getBytes());
                try {
                    fileOutputStream2.close();
                    return true;
                } catch (IOException unused) {
                    return true;
                }
            } catch (IOException unused2) {
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3074a
    /* renamed from: b */
    public boolean mo1518b(String str, String str2) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return false;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        try {
            File file = new File(externalStorageDirectory.getAbsolutePath() + "/Installation", str);
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            return m1519a(file, str2);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3074a
    /* renamed from: c */
    public String mo1517c(String str) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return null;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        try {
            return m1520a(new File(externalStorageDirectory.getAbsolutePath() + "/Installation", str));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.p037io.liquidlink.p043f.AbstractC3074a
    /* renamed from: d */
    public boolean mo1516d(String str) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return false;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        return new File(externalStorageDirectory.getAbsolutePath() + "/Installation", str).delete();
    }
}
