package tencent.p774y6;

import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: tencent.y6.g */
/* loaded from: classes.dex */
public final class AtomicFile {

    /* renamed from: a */
    public final File f26307a;

    /* renamed from: b */
    public final File f26308b;

    /* compiled from: AtomicFile.java */
    /* renamed from: tencent.y6.g$a */
    /* loaded from: classes.dex */
    public static final class C6948a extends OutputStream {

        /* renamed from: a */
        public final FileOutputStream f26309a;

        /* renamed from: b */
        public boolean f26310b = false;

        public C6948a(File file) {
            this.f26309a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.f26310b) {
                this.f26310b = true;
                this.f26309a.flush();
                try {
                    this.f26309a.getFD().sync();
                } catch (IOException e) {
                    Log.m583d("AtomicFile", "Failed to sync file descriptor:", e);
                }
                this.f26309a.close();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            this.f26309a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            this.f26309a.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            this.f26309a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            this.f26309a.write(bArr, i, i2);
        }
    }

    public AtomicFile(File file) {
        this.f26307a = file;
        this.f26308b = new File(String.valueOf(file.getPath()).concat(".bak"));
    }

    /* renamed from: a */
    public boolean m690a() {
        return this.f26307a.exists() || this.f26308b.exists();
    }

    /* renamed from: b */
    public InputStream m689b() {
        if (this.f26308b.exists()) {
            this.f26307a.delete();
            this.f26308b.renameTo(this.f26307a);
        }
        return new FileInputStream(this.f26307a);
    }

    /* renamed from: c */
    public OutputStream m688c() {
        if (this.f26307a.exists()) {
            if (this.f26308b.exists()) {
                this.f26307a.delete();
            } else if (!this.f26307a.renameTo(this.f26308b)) {
                String valueOf = String.valueOf(this.f26307a);
                String valueOf2 = String.valueOf(this.f26308b);
                StringBuilder sb = new StringBuilder(valueOf2.length() + valueOf.length() + 37);
                sb.append("Couldn't rename file ");
                sb.append(valueOf);
                sb.append(" to backup file ");
                sb.append(valueOf2);
                Log.w("AtomicFile", sb.toString());
            }
        }
        try {
            return new C6948a(this.f26307a);
        } catch (FileNotFoundException e) {
            File parentFile = this.f26307a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                String valueOf3 = String.valueOf(this.f26307a);
                StringBuilder sb2 = new StringBuilder(valueOf3.length() + 16);
                sb2.append("Couldn't create ");
                sb2.append(valueOf3);
                throw new IOException(sb2.toString(), e);
            }
            try {
                return new C6948a(this.f26307a);
            } catch (FileNotFoundException e2) {
                String valueOf4 = String.valueOf(this.f26307a);
                StringBuilder sb3 = new StringBuilder(valueOf4.length() + 16);
                sb3.append("Couldn't create ");
                sb3.append(valueOf4);
                throw new IOException(sb3.toString(), e2);
            }
        }
    }
}
