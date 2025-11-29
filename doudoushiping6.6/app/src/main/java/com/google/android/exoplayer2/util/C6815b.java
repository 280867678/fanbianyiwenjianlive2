package com.google.android.exoplayer2.util;

import android.support.annotation.AbstractC0208af;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: com.google.android.exoplayer2.util.b */
/* loaded from: classes4.dex */
public final class C6815b {

    /* renamed from: a */
    private static final String f22490a = "AtomicFile";

    /* renamed from: b */
    private final File f22491b;

    /* renamed from: c */
    private final File f22492c;

    public C6815b(File file) {
        this.f22491b = file;
        this.f22492c = new File(file.getPath() + ".bak");
    }

    /* renamed from: a */
    public void m47715a() {
        this.f22491b.delete();
        this.f22492c.delete();
    }

    /* renamed from: b */
    public OutputStream m47713b() throws IOException {
        if (this.f22491b.exists()) {
            if (this.f22492c.exists()) {
                this.f22491b.delete();
            } else if (!this.f22491b.renameTo(this.f22492c)) {
                Log.w(f22490a, "Couldn't rename file " + this.f22491b + " to backup file " + this.f22492c);
            }
        }
        try {
            return new C6816a(this.f22491b);
        } catch (FileNotFoundException e) {
            if (this.f22491b.getParentFile().mkdirs()) {
                try {
                    return new C6816a(this.f22491b);
                } catch (FileNotFoundException e2) {
                    throw new IOException("Couldn't create " + this.f22491b, e2);
                }
            } else {
                throw new IOException("Couldn't create directory " + this.f22491b, e);
            }
        }
    }

    /* renamed from: a */
    public void m47714a(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f22492c.delete();
    }

    /* renamed from: c */
    public InputStream m47712c() throws FileNotFoundException {
        m47711d();
        return new FileInputStream(this.f22491b);
    }

    /* renamed from: d */
    private void m47711d() {
        if (this.f22492c.exists()) {
            this.f22491b.delete();
            this.f22492c.renameTo(this.f22491b);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.b$a */
    /* loaded from: classes4.dex */
    private static final class C6816a extends OutputStream {

        /* renamed from: a */
        private final FileOutputStream f22493a;

        /* renamed from: b */
        private boolean f22494b = false;

        public C6816a(File file) throws FileNotFoundException {
            this.f22493a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f22494b) {
                this.f22494b = true;
                flush();
                try {
                    this.f22493a.getFD().sync();
                } catch (IOException e) {
                    Log.w(C6815b.f22490a, "Failed to sync file descriptor:", e);
                }
                this.f22493a.close();
            }
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f22493a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.f22493a.write(i);
        }

        @Override // java.io.OutputStream
        public void write(@AbstractC0208af byte[] bArr) throws IOException {
            this.f22493a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(@AbstractC0208af byte[] bArr, int i, int i2) throws IOException {
            this.f22493a.write(bArr, i, i2);
        }
    }
}
