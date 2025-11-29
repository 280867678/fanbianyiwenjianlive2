package e.a.u.a.d;

import com.amazonaws.AmazonClientException;
import e.a.n.b;
import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.util.Arrays;

/* compiled from: DigestValidationInputStream.java */
/* loaded from: classes.dex */
public class d extends b {

    /* renamed from: b  reason: collision with root package name */
    public byte[] f7769b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7770c = false;

    public d(InputStream inputStream, MessageDigest messageDigest, byte[] bArr) {
        super(inputStream, messageDigest);
        this.f7769b = bArr;
    }

    public final void b() {
        if (this.f7769b != null && !this.f7770c) {
            this.f7770c = true;
            if (!Arrays.equals(((DigestInputStream) this).digest.digest(), this.f7769b)) {
                throw new AmazonClientException("Unable to verify integrity of data download.  Client calculated content hash didn't match hash calculated by Amazon S3.  The data may be corrupt.");
            }
        }
    }

    @Override // java.security.DigestInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            b();
        }
        return read;
    }

    @Override // java.security.DigestInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int read = super.read(bArr, i2, i3);
        if (read == -1) {
            b();
        }
        return read;
    }
}
