package p067e.p068a.p089u.p090a.p091d;

import com.amazonaws.AmazonClientException;
import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import p067e.p068a.p073n.SdkDigestInputStream;

/* renamed from: e.a.u.a.d.d */
/* loaded from: classes.dex */
public class DigestValidationInputStream extends SdkDigestInputStream {

    /* renamed from: b */
    public byte[] f12011b;

    /* renamed from: c */
    public boolean f12012c = false;

    public DigestValidationInputStream(InputStream inputStream, MessageDigest messageDigest, byte[] bArr) {
        super(inputStream, messageDigest);
        this.f12011b = bArr;
    }

    /* renamed from: b */
    public final void m10611b() {
        if (this.f12011b != null && !this.f12012c) {
            this.f12012c = true;
            if (!Arrays.equals(((DigestInputStream) this).digest.digest(), this.f12011b)) {
                throw new AmazonClientException("Unable to verify integrity of data download.  Client calculated content hash didn't match hash calculated by Amazon S3.  The data may be corrupt.");
            }
        }
    }

    @Override // java.security.DigestInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            m10611b();
        }
        return read;
    }

    @Override // java.security.DigestInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = super.read(bArr, i, i2);
        if (read == -1) {
            m10611b();
        }
        return read;
    }
}
