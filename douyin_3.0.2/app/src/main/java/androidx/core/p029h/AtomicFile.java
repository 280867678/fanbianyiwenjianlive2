package androidx.core.p029h;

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
    private final File f3493a;

    /* renamed from: b */
    private final File f3494b;

    public AtomicFile(@NonNull File file) {
        this.f3493a = file;
        this.f3494b = new File(file.getPath() + ".bak");
    }

    @NonNull
    /* renamed from: a */
    public File m35583a() {
        return this.f3493a;
    }

    /* renamed from: b */
    public void m35581b() {
        this.f3493a.delete();
        this.f3494b.delete();
    }

    @NonNull
    /* renamed from: c */
    public FileOutputStream m35579c() throws IOException {
        if (this.f3493a.exists()) {
            if (this.f3494b.exists()) {
                this.f3493a.delete();
            } else if (!this.f3493a.renameTo(this.f3494b)) {
                Log.w("AtomicFile", "Couldn't rename file " + this.f3493a + " to backup file " + this.f3494b);
            }
        }
        try {
            return new FileOutputStream(this.f3493a);
        } catch (FileNotFoundException unused) {
            if (this.f3493a.getParentFile().mkdirs()) {
                try {
                    return new FileOutputStream(this.f3493a);
                } catch (FileNotFoundException unused2) {
                    throw new IOException("Couldn't create " + this.f3493a);
                }
            } else {
                throw new IOException("Couldn't create directory " + this.f3493a);
            }
        }
    }

    /* renamed from: a */
    public void m35582a(@Nullable FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            m35578c(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f3494b.delete();
            } catch (IOException e) {
                Log.w("AtomicFile", "finishWrite: Got exception:", e);
            }
        }
    }

    /* renamed from: b */
    public void m35580b(@Nullable FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            m35578c(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f3493a.delete();
                this.f3494b.renameTo(this.f3493a);
            } catch (IOException e) {
                Log.w("AtomicFile", "failWrite: Got exception:", e);
            }
        }
    }

    @NonNull
    /* renamed from: d */
    public FileInputStream m35577d() throws FileNotFoundException {
        if (this.f3494b.exists()) {
            this.f3493a.delete();
            this.f3494b.renameTo(this.f3493a);
        }
        return new FileInputStream(this.f3493a);
    }

    @NonNull
    /* renamed from: e */
    public byte[] m35576e() throws IOException {
        FileInputStream d = m35577d();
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
    private static boolean m35578c(@NonNull FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
