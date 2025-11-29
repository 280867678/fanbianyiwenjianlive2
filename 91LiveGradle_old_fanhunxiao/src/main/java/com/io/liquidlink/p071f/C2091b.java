package com.io.liquidlink.p071f;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: com.io.liquidlink.f.b */
public class C2091b extends AbstractC2090a {
    public C2091b(Context context) {
        super(context);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002a, code lost:
        if (r2 != null) goto L_0x0019;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0025 A[SYNTHETIC, Splitter:B:12:0x0025] */
    /* renamed from: a */
    private String m1856a(File file) {
        RandomAccessFile randomAccessFile;
        Throwable th;
        byte[] bArr = new byte[0];
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                bArr = new byte[((int) randomAccessFile.length())];
                randomAccessFile.readFully(bArr);
                randomAccessFile.close();
            } catch (IOException unused) {
            } catch (Throwable th2) {
                th = th2;
                if (randomAccessFile != null) {
                }
                throw th;
            }
        } catch (IOException unused2) {
            randomAccessFile = null;
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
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

    /* JADX WARNING: Removed duplicated region for block: B:14:0x001a A[SYNTHETIC, Splitter:B:14:0x001a] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0020 A[SYNTHETIC, Splitter:B:20:0x0020] */
    /* renamed from: a */
    private boolean m1857a(File file, String str) {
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
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                }
                throw th;
            }
        } catch (IOException unused3) {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused4) {
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }

    @Override // com.p065io.liquidlink.p071f.AbstractC2090a
    /* renamed from: b */
    public boolean mo33451b(String str, String str2) {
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
            return m1857a(file, str2);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.p065io.liquidlink.p071f.AbstractC2090a
    /* renamed from: c */
    public String mo33452c(String str) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return null;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        try {
            return m1856a(new File(externalStorageDirectory.getAbsolutePath() + "/Installation", str));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.p065io.liquidlink.p071f.AbstractC2090a
    /* renamed from: d */
    public boolean mo33453d(String str) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return false;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        return new File(externalStorageDirectory.getAbsolutePath() + "/Installation", str).delete();
    }
}
