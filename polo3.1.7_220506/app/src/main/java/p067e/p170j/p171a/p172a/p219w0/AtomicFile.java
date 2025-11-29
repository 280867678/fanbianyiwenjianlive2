package p067e.p170j.p171a.p172a.p219w0;

import android.support.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: e.j.a.a.w0.f */
/* loaded from: classes.dex */
public final class AtomicFile {

    /* renamed from: a */
    public final File f16408a;

    /* renamed from: b */
    public final File f16409b;

    /* compiled from: AtomicFile.java */
    /* renamed from: e.j.a.a.w0.f$a */
    /* loaded from: classes.dex */
    public static final class C4642a extends OutputStream {

        /* renamed from: b */
        public final FileOutputStream f16410b;

        /* renamed from: c */
        public boolean f16411c = false;

        public C4642a(File file) throws FileNotFoundException {
            this.f16410b = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f16411c) {
                this.f16411c = true;
                flush();
                try {
                    this.f16410b.getFD().sync();
                } catch (IOException e) {
                    C4646o.m6184b("AtomicFile", "Failed to sync file descriptor:", e);
                }
                this.f16410b.close();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f16410b.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.f16410b.write(i);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] bArr) throws IOException {
            this.f16410b.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] bArr, int i, int i2) throws IOException {
            this.f16410b.write(bArr, i, i2);
        }
    }

    public AtomicFile(File file) {
        this.f16408a = file;
        this.f16409b = new File(file.getPath() + ".bak");
    }

    /* renamed from: a */
    public void m6330a() {
        this.f16408a.delete();
        this.f16409b.delete();
    }

    /* renamed from: b */
    public InputStream m6328b() throws FileNotFoundException {
        m6327c();
        return new FileInputStream(this.f16408a);
    }

    /* renamed from: c */
    public final void m6327c() {
        if (this.f16409b.exists()) {
            this.f16408a.delete();
            this.f16409b.renameTo(this.f16408a);
        }
    }

    /* renamed from: d */
    public OutputStream m6326d() throws IOException {
        if (this.f16408a.exists()) {
            if (this.f16409b.exists()) {
                this.f16408a.delete();
            } else if (!this.f16408a.renameTo(this.f16409b)) {
                C4646o.m6182d("AtomicFile", "Couldn't rename file " + this.f16408a + " to backup file " + this.f16409b);
            }
        }
        try {
            return new C4642a(this.f16408a);
        } catch (FileNotFoundException e) {
            File parentFile = this.f16408a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create directory " + this.f16408a, e);
            }
            try {
                return new C4642a(this.f16408a);
            } catch (FileNotFoundException e2) {
                throw new IOException("Couldn't create " + this.f16408a, e2);
            }
        }
    }

    /* renamed from: a */
    public void m6329a(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f16409b.delete();
    }
}
