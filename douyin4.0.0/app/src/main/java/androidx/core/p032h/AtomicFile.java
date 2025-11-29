package androidx.core.p032h;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: androidx.core.h.a */
/* loaded from: classes.dex */
public class AtomicFile {

    /* renamed from: a */
    private final File f4867a;

    /* renamed from: b */
    private final File f4868b;

    public AtomicFile(@NonNull File file) {
        this.f4867a = file;
        this.f4868b = new File(file.getPath() + ".bak");
    }

    @NonNull
    /* renamed from: a */
    public File m39358a() {
        return this.f4867a;
    }

    /* renamed from: b */
    public void m39356b() {
        this.f4867a.delete();
        this.f4868b.delete();
    }

    @NonNull
    /* renamed from: c */
    public FileOutputStream m39354c() throws IOException {
        if (this.f4867a.exists()) {
            if (this.f4868b.exists()) {
                this.f4867a.delete();
            } else if (!this.f4867a.renameTo(this.f4868b)) {
                Log.w("AtomicFile", "Couldn't rename file " + this.f4867a + " to backup file " + this.f4868b);
            }
        }
        try {
            return new FileOutputStream(this.f4867a);
        } catch (FileNotFoundException unused) {
            if (this.f4867a.getParentFile().mkdirs()) {
                try {
                    return new FileOutputStream(this.f4867a);
                } catch (FileNotFoundException unused2) {
                    throw new IOException("Couldn't create " + this.f4867a);
                }
            } else {
                throw new IOException("Couldn't create directory " + this.f4867a);
            }
        }
    }

    /* renamed from: a */
    public void m39357a(@Nullable FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            m39353c(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f4868b.delete();
            } catch (IOException e) {
                Log.w("AtomicFile", "finishWrite: Got exception:", e);
            }
        }
    }

    /* renamed from: b */
    public void m39355b(@Nullable FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            m39353c(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f4867a.delete();
                this.f4868b.renameTo(this.f4867a);
            } catch (IOException e) {
                Log.w("AtomicFile", "failWrite: Got exception:", e);
            }
        }
    }

    @NonNull
    /* renamed from: d */
    public FileInputStream m39352d() throws FileNotFoundException {
        if (this.f4868b.exists()) {
            this.f4867a.delete();
            this.f4868b.renameTo(this.f4867a);
        }
        return new FileInputStream(this.f4867a);
    }

    @NonNull
    /* renamed from: e */
    public byte[] m39351e() throws IOException {
        FileInputStream d = m39352d();
        try {
            byte[] bArr = new byte[d.available()];
            int i = 0;
            while (true) {
                int read = d.read(bArr, i, bArr.length - i);
                if (read <= 0) {
                    return bArr;
                }
                i += read;
                int available = d.available();
                if (available > bArr.length - i) {
                    byte[] bArr2 = new byte[available + i];
                    System.arraycopy(bArr, 0, bArr2, 0, i);
                    bArr = bArr2;
                }
            }
        } finally {
            d.close();
        }
    }

    /* renamed from: c */
    private static boolean m39353c(@NonNull FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
