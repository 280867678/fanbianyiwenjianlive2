package a.b.v.l;

import a.b.a.g0;
import a.b.a.h0;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: AtomicFile.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final File f591a;

    /* renamed from: b  reason: collision with root package name */
    private final File f592b;

    public c(@g0 File file) {
        this.f591a = file;
        this.f592b = new File(file.getPath() + ".bak");
    }

    public void a() {
        this.f591a.delete();
        this.f592b.delete();
    }

    @g0
    public File b() {
        return this.f591a;
    }

    @g0
    public FileInputStream c() throws FileNotFoundException {
        if (this.f592b.exists()) {
            this.f591a.delete();
            this.f592b.renameTo(this.f591a);
        }
        return new FileInputStream(this.f591a);
    }

    @g0
    public byte[] d() throws IOException {
        FileInputStream c2 = c();
        try {
            byte[] bArr = new byte[c2.available()];
            int i2 = 0;
            while (true) {
                int read = c2.read(bArr, i2, bArr.length - i2);
                if (read <= 0) {
                    return bArr;
                }
                i2 += read;
                int available = c2.available();
                if (available > bArr.length - i2) {
                    byte[] bArr2 = new byte[available + i2];
                    System.arraycopy(bArr, 0, bArr2, 0, i2);
                    bArr = bArr2;
                }
            }
        } finally {
            c2.close();
        }
    }

    @g0
    public FileOutputStream e() throws IOException {
        if (this.f591a.exists()) {
            if (this.f592b.exists()) {
                this.f591a.delete();
            } else if (!this.f591a.renameTo(this.f592b)) {
                Log.w("AtomicFile", "Couldn't rename file " + this.f591a + " to backup file " + this.f592b);
            }
        }
        try {
            return new FileOutputStream(this.f591a);
        } catch (FileNotFoundException unused) {
            if (this.f591a.getParentFile().mkdirs()) {
                try {
                    return new FileOutputStream(this.f591a);
                } catch (FileNotFoundException unused2) {
                    throw new IOException("Couldn't create " + this.f591a);
                }
            } else {
                throw new IOException("Couldn't create directory " + this.f591a);
            }
        }
    }

    public void b(@h0 FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            c(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f592b.delete();
            } catch (IOException e2) {
                Log.w("AtomicFile", "finishWrite: Got exception:", e2);
            }
        }
    }

    public void a(@h0 FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            c(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f591a.delete();
                this.f592b.renameTo(this.f591a);
            } catch (IOException e2) {
                Log.w("AtomicFile", "failWrite: Got exception:", e2);
            }
        }
    }

    private static boolean c(@g0 FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
