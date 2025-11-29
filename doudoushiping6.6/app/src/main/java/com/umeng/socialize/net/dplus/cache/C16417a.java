package com.umeng.socialize.net.dplus.cache;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.umeng.socialize.net.dplus.cache.a */
/* loaded from: classes5.dex */
public class C16417a {

    /* renamed from: a */
    private final File f51406a;

    /* renamed from: b */
    private final File f51407b;

    public C16417a(File file) {
        this.f51406a = file;
        this.f51407b = new File(file.getPath() + ".bak");
    }

    /* renamed from: a */
    public File m22893a() {
        return this.f51406a;
    }

    /* renamed from: b */
    public void m22889b() {
        this.f51406a.delete();
        this.f51407b.delete();
    }

    /* renamed from: a */
    public FileOutputStream m22890a(boolean z) throws IOException {
        if (this.f51406a.exists()) {
            if (this.f51407b.exists()) {
                this.f51406a.delete();
            } else if (!this.f51406a.renameTo(this.f51407b)) {
                Log.w("AtomicFile", "Couldn't rename file " + this.f51406a + " to backup file " + this.f51407b);
            } else {
                m22892a(this.f51407b, this.f51406a);
            }
        }
        try {
            return new FileOutputStream(this.f51406a, z);
        } catch (FileNotFoundException unused) {
            if (this.f51406a.getParentFile().mkdirs()) {
                try {
                    return new FileOutputStream(this.f51406a, z);
                } catch (FileNotFoundException unused2) {
                    throw new IOException("Couldn't create " + this.f51406a);
                }
            } else {
                throw new IOException("Couldn't create directory " + this.f51406a);
            }
        }
    }

    /* renamed from: a */
    private static void m22892a(File file, File file2) throws IOException {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int read = fileInputStream.read(bArr);
                        if (read > 0) {
                            fileOutputStream.write(bArr, 0, read);
                            Log.d("AtomicFile", read + "");
                        } else {
                            fileInputStream.close();
                            fileOutputStream.close();
                            Log.d("AtomicFile", "comsum time:" + (System.currentTimeMillis() - currentTimeMillis));
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            fileInputStream = null;
        }
    }

    /* renamed from: a */
    public void m22891a(FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            m22886c(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f51407b.delete();
            } catch (IOException e) {
                Log.w("AtomicFile", "finishWrite: Got exception:", e);
            }
        }
    }

    /* renamed from: b */
    public void m22888b(FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            m22886c(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f51406a.delete();
                this.f51407b.renameTo(this.f51406a);
            } catch (IOException e) {
                Log.w("AtomicFile", "failWrite: Got exception:", e);
            }
        }
    }

    /* renamed from: c */
    public FileInputStream m22887c() throws FileNotFoundException {
        if (this.f51407b.exists()) {
            this.f51406a.delete();
            this.f51407b.renameTo(this.f51406a);
        }
        return new FileInputStream(this.f51406a);
    }

    /* renamed from: d */
    public byte[] m22885d() throws IOException {
        FileInputStream c = m22887c();
        try {
            byte[] bArr = new byte[c.available()];
            int i = 0;
            while (true) {
                int read = c.read(bArr, i, bArr.length - i);
                if (read <= 0) {
                    return bArr;
                }
                i += read;
                int available = c.available();
                if (available > bArr.length - i) {
                    byte[] bArr2 = new byte[available + i];
                    System.arraycopy(bArr, 0, bArr2, 0, i);
                    bArr = bArr2;
                }
            }
        } finally {
            c.close();
        }
    }

    /* renamed from: c */
    static boolean m22886c(FileOutputStream fileOutputStream) {
        if (fileOutputStream == null) {
            return true;
        }
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
