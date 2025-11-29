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
public final class C2495b {

    /* renamed from: a */
    private static final String f18345a = "AtomicFile";

    /* renamed from: b */
    private final File f18346b;

    /* renamed from: c */
    private final File f18347c;

    public C2495b(File file) {
        this.f18346b = file;
        this.f18347c = new File(file.getPath() + ".bak");
    }

    /* renamed from: a */
    public void m20307a() {
        this.f18346b.delete();
        this.f18347c.delete();
    }

    /* renamed from: b */
    public OutputStream m20305b() throws IOException {
        if (this.f18346b.exists()) {
            if (this.f18347c.exists()) {
                this.f18346b.delete();
            } else if (!this.f18346b.renameTo(this.f18347c)) {
                Log.w(f18345a, "Couldn't rename file " + this.f18346b + " to backup file " + this.f18347c);
            }
        }
        try {
            return new C2496a(this.f18346b);
        } catch (FileNotFoundException e) {
            if (this.f18346b.getParentFile().mkdirs()) {
                try {
                    return new C2496a(this.f18346b);
                } catch (FileNotFoundException e2) {
                    throw new IOException("Couldn't create " + this.f18346b, e2);
                }
            } else {
                throw new IOException("Couldn't create directory " + this.f18346b, e);
            }
        }
    }

    /* renamed from: a */
    public void m20306a(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f18347c.delete();
    }

    /* renamed from: c */
    public InputStream m20304c() throws FileNotFoundException {
        m20303d();
        return new FileInputStream(this.f18346b);
    }

    /* renamed from: d */
    private void m20303d() {
        if (this.f18347c.exists()) {
            this.f18346b.delete();
            this.f18347c.renameTo(this.f18346b);
        }
    }

    /* compiled from: AtomicFile.java */
    /* renamed from: com.google.android.exoplayer2.util.b$a */
    /* loaded from: classes.dex */
    private static final class C2496a extends OutputStream {

        /* renamed from: a */
        private final FileOutputStream f18348a;

        /* renamed from: b */
        private boolean f18349b = false;

        public C2496a(File file) throws FileNotFoundException {
            this.f18348a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f18349b) {
                this.f18349b = true;
                flush();
                try {
                    this.f18348a.getFD().sync();
                } catch (IOException e) {
                    Log.w(C2495b.f18345a, "Failed to sync file descriptor:", e);
                }
                this.f18348a.close();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f18348a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.f18348a.write(i);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] bArr) throws IOException {
            this.f18348a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(@NonNull byte[] bArr, int i, int i2) throws IOException {
            this.f18348a.write(bArr, i, i2);
        }
    }
}
