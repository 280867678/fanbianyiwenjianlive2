package e.j.a.a.w0;

import android.support.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: AtomicFile.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final File f10845a;

    /* renamed from: b  reason: collision with root package name */
    public final File f10846b;

    /* compiled from: AtomicFile.java */
    /* loaded from: classes.dex */
    public static final class a extends OutputStream {

        /* renamed from: b  reason: collision with root package name */
        public final FileOutputStream f10847b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f10848c = false;

        public a(File file) throws FileNotFoundException {
            this.f10847b = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f10848c) {
                this.f10848c = true;
                flush();
                try {
                    this.f10847b.getFD().sync();
                } catch (IOException e2) {
                    o.b("AtomicFile", "Failed to sync file descriptor:", e2);
                }
                this.f10847b.close();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f10847b.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i2) throws IOException {
            this.f10847b.write(i2);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] bArr) throws IOException {
            this.f10847b.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] bArr, int i2, int i3) throws IOException {
            this.f10847b.write(bArr, i2, i3);
        }
    }

    public f(File file) {
        this.f10845a = file;
        this.f10846b = new File(file.getPath() + ".bak");
    }

    public void a() {
        this.f10845a.delete();
        this.f10846b.delete();
    }

    public InputStream b() throws FileNotFoundException {
        c();
        return new FileInputStream(this.f10845a);
    }

    public final void c() {
        if (this.f10846b.exists()) {
            this.f10845a.delete();
            this.f10846b.renameTo(this.f10845a);
        }
    }

    public OutputStream d() throws IOException {
        if (this.f10845a.exists()) {
            if (this.f10846b.exists()) {
                this.f10845a.delete();
            } else if (!this.f10845a.renameTo(this.f10846b)) {
                o.d("AtomicFile", "Couldn't rename file " + this.f10845a + " to backup file " + this.f10846b);
            }
        }
        try {
            return new a(this.f10845a);
        } catch (FileNotFoundException e2) {
            File parentFile = this.f10845a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create directory " + this.f10845a, e2);
            }
            try {
                return new a(this.f10845a);
            } catch (FileNotFoundException e3) {
                throw new IOException("Couldn't create " + this.f10845a, e3);
            }
        }
    }

    public void a(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f10846b.delete();
    }
}
