package com.io.liquidlink.f;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes7.dex */
public class b extends a {
    public b(Context context) {
        super(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        if (r2 == null) goto L_0x002c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(java.io.File r6) {
        /*
            r5 = this;
            r0 = 0
            byte[] r0 = new byte[r0]
            r1 = 0
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: all -> 0x0020, IOException -> 0x0028
            java.lang.String r3 = "r"
            r2.<init>(r6, r3)     // Catch: all -> 0x0020, IOException -> 0x0028
            long r3 = r2.length()     // Catch: all -> 0x001e, IOException -> 0x0029
            int r6 = (int) r3     // Catch: all -> 0x001e, IOException -> 0x0029
            byte[] r0 = new byte[r6]     // Catch: all -> 0x001e, IOException -> 0x0029
            r2.readFully(r0)     // Catch: all -> 0x001e, IOException -> 0x0029
            r2.close()     // Catch: all -> 0x001e, IOException -> 0x0029
        L_0x0018:
            r2.close()     // Catch: IOException -> 0x001c
            goto L_0x002c
        L_0x001c:
            goto L_0x002c
        L_0x001e:
            r6 = move-exception
            goto L_0x0022
        L_0x0020:
            r6 = move-exception
            r2 = r1
        L_0x0022:
            if (r2 == 0) goto L_0x0027
            r2.close()     // Catch: IOException -> 0x0027
        L_0x0027:
            throw r6
        L_0x0028:
            r2 = r1
        L_0x0029:
            if (r2 == 0) goto L_0x002c
            goto L_0x0018
        L_0x002c:
            int r6 = r0.length
            if (r6 != 0) goto L_0x0030
            goto L_0x0035
        L_0x0030:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
        L_0x0035:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.io.liquidlink.f.b.a(java.io.File):java.lang.String");
    }

    private boolean a(File file, String str) {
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

    @Override // com.io.liquidlink.f.a
    public boolean b(String str, String str2) {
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
            return a(file, str2);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.io.liquidlink.f.a
    public String c(String str) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return null;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        try {
            return a(new File(externalStorageDirectory.getAbsolutePath() + "/Installation", str));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.io.liquidlink.f.a
    public boolean d(String str) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return false;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        return new File(externalStorageDirectory.getAbsolutePath() + "/Installation", str).delete();
    }
}
