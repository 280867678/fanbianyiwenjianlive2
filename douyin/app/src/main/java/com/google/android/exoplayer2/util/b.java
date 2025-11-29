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
/* loaded from: classes.dex */
public final class b {

    /* renamed from: c  reason: collision with root package name */
    private static final String f5634c = "AtomicFile";

    /* renamed from: a  reason: collision with root package name */
    private final File f5635a;

    /* renamed from: b  reason: collision with root package name */
    private final File f5636b;

    /* compiled from: AtomicFile.java */
    /* loaded from: classes.dex */
    private static final class a extends OutputStream {
        private final FileOutputStream o0;
        private boolean p0 = false;

        public a(File file) throws FileNotFoundException {
            this.o0 = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.p0) {
                this.p0 = true;
                flush();
                try {
                    this.o0.getFD().sync();
                } catch (IOException e) {
                    Log.w(b.f5634c, "Failed to sync file descriptor:", e);
                }
                this.o0.close();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.o0.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.o0.write(i);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] bArr) throws IOException {
            this.o0.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] bArr, int i, int i2) throws IOException {
            this.o0.write(bArr, i, i2);
        }
    }

    public b(File file) {
        this.f5635a = file;
        this.f5636b = new File(file.getPath() + ".bak");
    }

    private void d() {
        if (this.f5636b.exists()) {
            this.f5635a.delete();
            this.f5636b.renameTo(this.f5635a);
        }
    }

    public void a() {
        this.f5635a.delete();
        this.f5636b.delete();
    }

    public InputStream b() throws FileNotFoundException {
        d();
        return new FileInputStream(this.f5635a);
    }

    public OutputStream c() throws IOException {
        if (this.f5635a.exists()) {
            if (this.f5636b.exists()) {
                this.f5635a.delete();
            } else if (!this.f5635a.renameTo(this.f5636b)) {
                Log.w(f5634c, "Couldn't rename file " + this.f5635a + " to backup file " + this.f5636b);
            }
        }
        try {
            return new a(this.f5635a);
        } catch (FileNotFoundException e) {
            if (this.f5635a.getParentFile().mkdirs()) {
                try {
                    return new a(this.f5635a);
                } catch (FileNotFoundException e2) {
                    throw new IOException("Couldn't create " + this.f5635a, e2);
                }
            } else {
                throw new IOException("Couldn't create directory " + this.f5635a, e);
            }
        }
    }

    public void a(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f5636b.delete();
    }
}
