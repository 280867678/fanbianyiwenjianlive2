package e.a.n;

import java.io.IOException;
import java.io.InputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;

/* compiled from: SdkDigestInputStream.java */
/* loaded from: classes.dex */
public class b extends DigestInputStream implements a {
    public b(InputStream inputStream, MessageDigest messageDigest) {
        super(inputStream, messageDigest);
    }

    @Override // e.a.n.a
    @Deprecated
    public final boolean a() {
        if (((DigestInputStream) this).in instanceof a) {
            return ((a) ((DigestInputStream) this).in).a();
        }
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        if (j <= 0) {
            return j;
        }
        byte[] bArr = new byte[(int) Math.min(2048L, j)];
        long j2 = j;
        while (j2 > 0) {
            int read = read(bArr, 0, (int) Math.min(j2, bArr.length));
            if (read != -1) {
                j2 -= read;
            } else if (j2 == j) {
                return -1L;
            } else {
                return j - j2;
            }
        }
        return j;
    }
}
