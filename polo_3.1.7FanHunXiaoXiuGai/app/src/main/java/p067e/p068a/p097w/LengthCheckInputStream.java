package p067e.p068a.p097w;

import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.InputStream;
import p067e.p068a.p073n.SdkFilterInputStream;

/* renamed from: e.a.w.h */
/* loaded from: classes.dex */
public class LengthCheckInputStream extends SdkFilterInputStream {

    /* renamed from: b */
    public final long f12088b;

    /* renamed from: c */
    public final boolean f12089c;

    /* renamed from: d */
    public long f12090d;

    /* renamed from: e */
    public long f12091e;

    public LengthCheckInputStream(InputStream inputStream, long j, boolean z) {
        super(inputStream);
        if (j >= 0) {
            this.f12088b = j;
            this.f12089c = z;
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public final void m10479a(boolean z) {
        if (z) {
            if (this.f12090d != this.f12088b) {
                throw new AmazonClientException("Data read (" + this.f12090d + ") has a different length than the expected (" + this.f12088b + ")");
            }
        } else if (this.f12090d > this.f12088b) {
            throw new AmazonClientException("More data read (" + this.f12090d + ") than expected (" + this.f12088b + ")");
        }
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void mark(int i) {
        super.mark(i);
        this.f12091e = this.f12090d;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read >= 0) {
            this.f12090d++;
        }
        m10479a(read == -1);
        return read;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        if (super.markSupported()) {
            this.f12090d = this.f12091e;
        }
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        long skip = super.skip(j);
        if (this.f12089c && skip > 0) {
            this.f12090d += skip;
            m10479a(false);
        }
        return skip;
    }

    @Override // p067e.p068a.p073n.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        this.f12090d += read >= 0 ? read : 0L;
        m10479a(read == -1);
        return read;
    }
}
