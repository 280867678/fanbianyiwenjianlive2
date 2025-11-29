package e.a.u.a.d;

import com.amazonaws.logging.LogFactory;
import e.a.n.d;
import e.a.o.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: RepeatableFileInputStream.java */
/* loaded from: classes.dex */
public class l extends d {

    /* renamed from: f  reason: collision with root package name */
    public static final c f7786f = LogFactory.a("RepeatableFIS");

    /* renamed from: b  reason: collision with root package name */
    public final File f7787b;

    /* renamed from: c  reason: collision with root package name */
    public FileInputStream f7788c;

    /* renamed from: d  reason: collision with root package name */
    public long f7789d = 0;

    /* renamed from: e  reason: collision with root package name */
    public long f7790e = 0;

    public l(File file) throws FileNotFoundException {
        this.f7788c = null;
        if (file != null) {
            this.f7788c = new FileInputStream(file);
            this.f7787b = file;
            return;
        }
        throw new IllegalArgumentException("File cannot be null");
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        c();
        return this.f7788c.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f7788c.close();
        c();
    }

    @Override // e.a.n.d
    public InputStream d() {
        return this.f7788c;
    }

    @Override // java.io.InputStream
    public void mark(int i2) {
        c();
        this.f7790e += this.f7789d;
        this.f7789d = 0L;
        if (f7786f.a()) {
            f7786f.a("Input stream marked at " + this.f7790e + " bytes");
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        c();
        int read = this.f7788c.read();
        if (read == -1) {
            return -1;
        }
        this.f7789d++;
        return read;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.f7788c.close();
        c();
        this.f7788c = new FileInputStream(this.f7787b);
        long j = this.f7790e;
        while (j > 0) {
            j -= this.f7788c.skip(j);
        }
        if (f7786f.a()) {
            c cVar = f7786f;
            cVar.a("Reset to mark point " + this.f7790e + " after returning " + this.f7789d + " bytes");
        }
        this.f7789d = 0L;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        c();
        long skip = this.f7788c.skip(j);
        this.f7789d += skip;
        return skip;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        c();
        int read = this.f7788c.read(bArr, i2, i3);
        this.f7789d += read;
        return read;
    }
}
