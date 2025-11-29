package com.google.android.exoplayer2.util;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: AtomicFile.java */
/* renamed from: com.google.android.exoplayer2.util.b */
/* loaded from: classes.dex */
public final class C2857b {

    /* renamed from: a */
    private static final String f20371a = "AtomicFile";

    /* renamed from: b */
    private final File f20372b;

    /* renamed from: c */
    private final File f20373c;

    public C2857b(File file) {
        this.f20372b = file;
        this.f20373c = new File(file.getPath() + ".bak");
    }

    /* renamed from: a */
    public void m22892a() {
        this.f20372b.delete();
        this.f20373c.delete();
    }

    /* renamed from: b */
    public OutputStream m22890b() throws IOException {
        if (this.f20372b.exists()) {
            if (this.f20373c.exists()) {
                this.f20372b.delete();
            } else if (!this.f20372b.renameTo(this.f20373c)) {
                Log.w(f20371a, "Couldn't rename file " + this.f20372b + " to backup file " + this.f20373c);
            }
        }
        try {
            return new C2858a(this.f20372b);
        } catch (FileNotFoundException e) {
            if (this.f20372b.getParentFile().mkdirs()) {
                try {
                    return new C2858a(this.f20372b);
                } catch (FileNotFoundException e2) {
                    throw new IOException("Couldn't create " + this.f20372b, e2);
                }
            } else {
                throw new IOException("Couldn't create directory " + this.f20372b, e);
            }
        }
    }

    /* renamed from: a */
    public void m22891a(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f20373c.delete();
    }

    /* renamed from: c */
    public InputStream m22889c() throws FileNotFoundException {
        m22888d();
        return new FileInputStream(this.f20372b);
    }

    /* renamed from: d */
    private void m22888d() {
        if (this.f20373c.exists()) {
            this.f20372b.delete();
            this.f20373c.renameTo(this.f20372b);
        }
    }

    /* compiled from: AtomicFile.java */
    /* renamed from: com.google.android.exoplayer2.util.b$a */
    /* loaded from: classes.dex */
    private static final class C2858a extends OutputStream {

        /* renamed from: a */
        private final FileOutputStream f20374a;

        /* renamed from: b */
        private boolean f20375b = false;

        public C2858a(File file) throws FileNotFoundException {
            this.f20374a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f20375b) {
                this.f20375b = true;
                flush();
                try {
                    this.f20374a.getFD().sync();
                } catch (IOException e) {
                    Log.w(C2857b.f20371a, "Failed to sync file descriptor:", e);
                }
                this.f20374a.close();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f20374a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.f20374a.write(i);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] bArr) throws IOException {
            this.f20374a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] bArr, int i, int i2) throws IOException {
            this.f20374a.write(bArr, i, i2);
        }
    }
}
