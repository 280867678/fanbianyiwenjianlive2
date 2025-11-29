package androidx.core.i;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: AtomicFile.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final File f970a;

    /* renamed from: b  reason: collision with root package name */
    private final File f971b;

    public a(@NonNull File file) {
        this.f970a = file;
        this.f971b = new File(file.getPath() + ".bak");
    }

    public void a() {
        this.f970a.delete();
        this.f971b.delete();
    }

    @NonNull
    public File b() {
        return this.f970a;
    }

    @NonNull
    public FileInputStream c() throws FileNotFoundException {
        if (this.f971b.exists()) {
            this.f970a.delete();
            this.f971b.renameTo(this.f970a);
        }
        return new FileInputStream(this.f970a);
    }

    @NonNull
    public byte[] d() throws IOException {
        FileInputStream c2 = c();
        try {
            byte[] bArr = new byte[c2.available()];
            int i = 0;
            while (true) {
                int read = c2.read(bArr, i, bArr.length - i);
                if (read <= 0) {
                    return bArr;
                }
                i += read;
                int available = c2.available();
                if (available > bArr.length - i) {
                    byte[] bArr2 = new byte[available + i];
                    System.arraycopy(bArr, 0, bArr2, 0, i);
                    bArr = bArr2;
                }
            }
        } finally {
            c2.close();
        }
    }

    @NonNull
    public FileOutputStream e() throws IOException {
        if (this.f970a.exists()) {
            if (this.f971b.exists()) {
                this.f970a.delete();
            } else if (!this.f970a.renameTo(this.f971b)) {
                Log.w("AtomicFile", "Couldn't rename file " + this.f970a + " to backup file " + this.f971b);
            }
        }
        try {
            return new FileOutputStream(this.f970a);
        } catch (FileNotFoundException unused) {
            if (this.f970a.getParentFile().mkdirs()) {
                try {
                    return new FileOutputStream(this.f970a);
                } catch (FileNotFoundException unused2) {
                    throw new IOException("Couldn't create " + this.f970a);
                }
            } else {
                throw new IOException("Couldn't create directory " + this.f970a);
            }
        }
    }

    public void b(@Nullable FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            c(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f971b.delete();
            } catch (IOException e) {
                Log.w("AtomicFile", "finishWrite: Got exception:", e);
            }
        }
    }

    public void a(@Nullable FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            c(fileOutputStream);
            try {
                fileOutputStream.close();
                this.f970a.delete();
                this.f971b.renameTo(this.f970a);
            } catch (IOException e) {
                Log.w("AtomicFile", "failWrite: Got exception:", e);
            }
        }
    }

    private static boolean c(@NonNull FileOutputStream fileOutputStream) {
        try {
            fileOutputStream.getFD().sync();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
