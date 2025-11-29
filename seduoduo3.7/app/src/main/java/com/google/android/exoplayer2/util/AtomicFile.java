package com.google.android.exoplayer2.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class AtomicFile {

    /* renamed from: a */
    public final File f19432a;

    /* renamed from: b */
    public final File f19433b;

    /* loaded from: classes.dex */
    private static final class AtomicFileOutputStream extends OutputStream {

        /* renamed from: a */
        public final FileOutputStream f19434a;

        /* renamed from: b */
        public boolean f19435b = false;

        public AtomicFileOutputStream(File file) throws FileNotFoundException {
            this.f19434a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f19435b) {
                this.f19435b = true;
                flush();
                try {
                    this.f19434a.getFD().sync();
                } catch (IOException e) {
                    Log.m25595b("AtomicFile", "Failed to sync file descriptor:", e);
                }
                this.f19434a.close();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f19434a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.f19434a.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f19434a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.f19434a.write(bArr, i, i2);
        }
    }

    public AtomicFile(File file) {
        this.f19432a = file;
        this.f19433b = new File(String.valueOf(file.getPath()).concat(".bak"));
    }

    /* renamed from: a */
    public void m25708a() {
        this.f19432a.delete();
        this.f19433b.delete();
    }

    /* renamed from: b */
    public boolean m25706b() {
        return this.f19432a.exists() || this.f19433b.exists();
    }

    /* renamed from: c */
    public InputStream m25705c() throws FileNotFoundException {
        m25704d();
        return new FileInputStream(this.f19432a);
    }

    /* renamed from: d */
    public final void m25704d() {
        if (this.f19433b.exists()) {
            this.f19432a.delete();
            this.f19433b.renameTo(this.f19432a);
        }
    }

    /* renamed from: e */
    public OutputStream m25703e() throws IOException {
        if (this.f19432a.exists()) {
            if (this.f19433b.exists()) {
                this.f19432a.delete();
            } else if (!this.f19432a.renameTo(this.f19433b)) {
                String valueOf = String.valueOf(this.f19432a);
                String valueOf2 = String.valueOf(this.f19433b);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37 + String.valueOf(valueOf2).length());
                sb.append("Couldn't rename file ");
                sb.append(valueOf);
                sb.append(" to backup file ");
                sb.append(valueOf2);
                Log.m25592d("AtomicFile", sb.toString());
            }
        }
        try {
            return new AtomicFileOutputStream(this.f19432a);
        } catch (FileNotFoundException e) {
            File parentFile = this.f19432a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                String valueOf3 = String.valueOf(this.f19432a);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf3).length() + 16);
                sb2.append("Couldn't create ");
                sb2.append(valueOf3);
                throw new IOException(sb2.toString(), e);
            }
            try {
                return new AtomicFileOutputStream(this.f19432a);
            } catch (FileNotFoundException e2) {
                String valueOf4 = String.valueOf(this.f19432a);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf4).length() + 16);
                sb3.append("Couldn't create ");
                sb3.append(valueOf4);
                throw new IOException(sb3.toString(), e2);
            }
        }
    }

    /* renamed from: a */
    public void m25707a(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f19433b.delete();
    }
}
