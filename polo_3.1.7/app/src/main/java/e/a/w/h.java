package e.a.w;

import com.amazonaws.AmazonClientException;
import e.a.n.c;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: LengthCheckInputStream.java */
/* loaded from: classes.dex */
public class h extends c {

    /* renamed from: b  reason: collision with root package name */
    public final long f7846b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f7847c;

    /* renamed from: d  reason: collision with root package name */
    public long f7848d;

    /* renamed from: e  reason: collision with root package name */
    public long f7849e;

    public h(InputStream inputStream, long j, boolean z) {
        super(inputStream);
        if (j >= 0) {
            this.f7846b = j;
            this.f7847c = z;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final void a(boolean z) {
        if (z) {
            if (this.f7848d != this.f7846b) {
                throw new AmazonClientException("Data read (" + this.f7848d + ") has a different length than the expected (" + this.f7846b + ")");
            }
        } else if (this.f7848d > this.f7846b) {
            throw new AmazonClientException("More data read (" + this.f7848d + ") than expected (" + this.f7846b + ")");
        }
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i2) {
        super.mark(i2);
        this.f7849e = this.f7848d;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read >= 0) {
            this.f7848d++;
        }
        a(read == -1);
        return read;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        if (super.markSupported()) {
            this.f7848d = this.f7849e;
        }
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long skip = super.skip(j);
        if (this.f7847c && skip > 0) {
            this.f7848d += skip;
            a(false);
        }
        return skip;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int read = super.read(bArr, i2, i3);
        this.f7848d += read >= 0 ? read : 0L;
        a(read == -1);
        return read;
    }
}
