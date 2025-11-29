package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.logging.LogFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p067e.p068a.p073n.SdkInputStream;
import p067e.p068a.p075o.Log;

/* renamed from: e.a.u.a.d.l */
/* loaded from: classes.dex */
public class RepeatableFileInputStream extends SdkInputStream {

    /* renamed from: f */
    public static final Log f12028f = LogFactory.m21443a("RepeatableFIS");

    /* renamed from: b */
    public final File f12029b;

    /* renamed from: c */
    public FileInputStream f12030c;

    /* renamed from: d */
    public long f12031d = 0;

    /* renamed from: e */
    public long f12032e = 0;

    public RepeatableFileInputStream(File file) throws FileNotFoundException {
        this.f12030c = null;
        if (file != null) {
            this.f12030c = new FileInputStream(file);
            this.f12029b = file;
            return;
        }
        throw new IllegalArgumentException("File cannot be null");
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        m10810c();
        return this.f12030c.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f12030c.close();
        m10810c();
    }

    @Override // p067e.p068a.p073n.SdkInputStream
    /* renamed from: d */
    public InputStream mo10589d() {
        return this.f12030c;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        m10810c();
        this.f12032e += this.f12031d;
        this.f12031d = 0L;
        if (f12028f.mo10793a()) {
            f12028f.mo10792a("Input stream marked at " + this.f12032e + " bytes");
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        m10810c();
        int read = this.f12030c.read();
        if (read == -1) {
            return -1;
        }
        this.f12031d++;
        return read;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.f12030c.close();
        m10810c();
        this.f12030c = new FileInputStream(this.f12029b);
        long j = this.f12032e;
        while (j > 0) {
            j -= this.f12030c.skip(j);
        }
        if (f12028f.mo10793a()) {
            Log cVar = f12028f;
            cVar.mo10792a("Reset to mark point " + this.f12032e + " after returning " + this.f12031d + " bytes");
        }
        this.f12031d = 0L;
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        m10810c();
        long skip = this.f12030c.skip(j);
        this.f12031d += skip;
        return skip;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        m10810c();
        int read = this.f12030c.read(bArr, i, i2);
        this.f12031d += read;
        return read;
    }
}
